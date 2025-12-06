package com.schoolproject.backend.service;

import com.schoolproject.backend.entity.Code;
import com.schoolproject.backend.entity.CodePen;
import com.schoolproject.backend.entity.User;
import com.schoolproject.backend.repository.CodePenRepository;
import com.schoolproject.backend.repository.CodeRepository;
import com.schoolproject.backend.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.bson.Document;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class MigrationService {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(MigrationService.class);

    private final MongoTemplate mongoTemplate;
    private final UserRepository userRepository;
    private final CodeRepository codeRepository;
    private final CodePenRepository codePenRepository;

    // Map to store Mongo ObjectId -> MySQL Long ID
    private final Map<String, User> userMap = new HashMap<>();

    public MigrationService(MongoTemplate mongoTemplate, UserRepository userRepository, CodeRepository codeRepository,
            CodePenRepository codePenRepository) {
        this.mongoTemplate = mongoTemplate;
        this.userRepository = userRepository;
        this.codeRepository = codeRepository;
        this.codePenRepository = codePenRepository;
    }

    @PostConstruct
    @Transactional
    public void migrateData() {
        if (userRepository.count() > 0) {
            log.info("MySQL database is not empty. Skipping migration.");
            return;
        }

        log.info("Starting migration from MongoDB to MySQL...");

        try {
            migrateUsers();
            migrateCodePens();
            migrateCodes();
            log.info("Migration completed successfully!");
        } catch (Exception e) {
            log.error("Migration failed", e);
        }
    }

    private void migrateUsers() {
        log.info("Migrating Users...");
        List<Document> mongoUsers = mongoTemplate.findAll(Document.class, "users");

        for (Document doc : mongoUsers) {
            try {
                User user = new User();
                user.setName(doc.getString("name"));
                user.setEmail(doc.getString("email"));
                user.setPassword(doc.getString("password")); // Assuming already hashed

                User savedUser = userRepository.save(user);
                userMap.put(doc.getObjectId("_id").toString(), savedUser);
            } catch (Exception e) {
                log.error("Failed to migrate user: {}", doc.getString("email"), e);
            }
        }
        log.info("Migrated {} users.", userMap.size());
    }

    private void migrateCodePens() {
        log.info("Migrating CodePens...");
        List<Document> mongoCodePens = mongoTemplate.findAll(Document.class, "codepens");
        int count = 0;

        for (Document doc : mongoCodePens) {
            try {
                String userId = doc.get("user").toString();
                User user = userMap.get(userId);

                if (user != null) {
                    CodePen codePen = new CodePen();
                    codePen.setUser(user);
                    codePen.setHtml(doc.getString("html"));
                    codePen.setCss(doc.getString("css"));
                    codePen.setJs(doc.getString("js"));

                    codePenRepository.save(codePen);
                    count++;
                } else {
                    log.warn("User not found for CodePen: {}", doc.getObjectId("_id"));
                }
            } catch (Exception e) {
                log.error("Failed to migrate CodePen", e);
            }
        }
        log.info("Migrated {} CodePens.", count);
    }

    private void migrateCodes() {
        log.info("Migrating Codes...");
        List<Document> mongoCodes = mongoTemplate.findAll(Document.class, "codes");
        int count = 0;

        for (Document doc : mongoCodes) {
            try {
                String userId = doc.get("user").toString();
                User user = userMap.get(userId);

                if (user != null) {
                    Code code = new Code();
                    code.setUser(user);
                    code.setLanguage(doc.getString("language"));
                    code.setCode(doc.getString("code"));

                    codeRepository.save(code);
                    count++;
                } else {
                    log.warn("User not found for Code: {}", doc.getObjectId("_id"));
                }
            } catch (Exception e) {
                log.error("Failed to migrate Code", e);
            }
        }
        log.info("Migrated {} Codes.", count);
    }
}
