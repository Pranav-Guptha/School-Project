package com.schoolproject.backend.controller;

import com.schoolproject.backend.dto.Dto;
import com.schoolproject.backend.entity.Code;
import com.schoolproject.backend.entity.CodePen;
import com.schoolproject.backend.entity.User;
import com.schoolproject.backend.repository.CodePenRepository;
import com.schoolproject.backend.repository.CodeRepository;
import com.schoolproject.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/user")
public class CodeController {

    private final CodePenRepository codePenRepository;
    private final CodeRepository codeRepository;
    private final UserRepository userRepository;

    public CodeController(CodePenRepository codePenRepository, CodeRepository codeRepository,
            UserRepository userRepository) {
        this.codePenRepository = codePenRepository;
        this.codeRepository = codeRepository;
        this.userRepository = userRepository;
    }

    private User getAuthenticatedUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        return userRepository.findByEmail(email).orElseThrow();
    }

    // CodePen Routes
    @PostMapping("/save-code")
    public ResponseEntity<?> saveCode(@RequestBody Dto.CodePenRequest request) {
        User user = getAuthenticatedUser();
        Optional<CodePen> existingCodePen = codePenRepository.findByUser(user);

        CodePen codePen;
        if (existingCodePen.isPresent()) {
            codePen = existingCodePen.get();
            codePen.setHtml(request.getHtml());
            codePen.setCss(request.getCss());
            codePen.setJs(request.getJs());
        } else {
            codePen = new CodePen();
            codePen.setUser(user);
            codePen.setHtml(request.getHtml());
            codePen.setCss(request.getCss());
            codePen.setJs(request.getJs());
        }
        codePenRepository.save(codePen);

        return ResponseEntity.ok(Map.of("message", "Code saved successfully"));
    }

    @GetMapping("/get-code")
    public ResponseEntity<?> getCode() {
        User user = getAuthenticatedUser();
        Optional<CodePen> codePen = codePenRepository.findByUser(user);

        if (codePen.isPresent()) {
            return ResponseEntity.ok(Map.of(
                    "html", codePen.get().getHtml(),
                    "css", codePen.get().getCss(),
                    "js", codePen.get().getJs()));
        } else {
            return ResponseEntity.ok(Map.of("html", "", "css", "", "js", ""));
        }
    }

    // CodeForge Routes
    @PostMapping("/save-codes")
    public ResponseEntity<?> saveCCode(@RequestBody Dto.CodeRequest request) {
        User user = getAuthenticatedUser();
        List<Code> codes = codeRepository.findByUserAndLanguage(user, request.getLanguage());

        Code code;
        if (!codes.isEmpty()) {
            code = codes.get(0);
            code.setCode(request.getCode());
        } else {
            code = new Code();
            code.setUser(user);
            code.setLanguage(request.getLanguage());
            code.setCode(request.getCode());
        }
        codeRepository.save(code);

        return ResponseEntity.ok(Map.of("message", "Code saved successfully"));
    }

    @GetMapping("/get-codes/{language}")
    public ResponseEntity<?> getCCode(@PathVariable String language) {
        User user = getAuthenticatedUser();
        List<Code> codes = codeRepository.findByUserAndLanguage(user, language);

        if (!codes.isEmpty()) {
            return ResponseEntity.ok(Map.of("code", codes.get(0).getCode()));
        } else {
            return ResponseEntity.status(404).body(Map.of("error", "No code found for this language"));
        }
    }
}
