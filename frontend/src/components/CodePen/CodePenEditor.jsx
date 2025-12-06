/* eslint-disable no-unused-vars */
import React from 'react'
import Header from './Header'
import Code from './Code'
import DataProvider from '../../context/DataContext'
import Result from './Result'
import styled from 'styled-components';

function CodePenEditor() {
    return (
        <DataProvider>
            <Container>
                <Header />
                <EditorContainer>
                    <Code />
                </EditorContainer>
                <ResultContainer>
                    <Result />
                </ResultContainer>
            </Container>
        </DataProvider>
    )
}

export default CodePenEditor

const Container = styled.div`
    display: flex;
    flex-direction: column;
    min-height: 200vh;
    background-color: #060606;
`

const EditorContainer = styled.div`
    height: calc(100vh - 9vh - 10px);
    margin: 10px 10px 0 10px;
    border-radius: 8px 8px 0 0;
    overflow: hidden;
`

const ResultContainer = styled.div`
    height: 100vh;
    margin: 0 10px 10px 10px;
    background-color: white;
    border-radius: 0 0 8px 8px;
    overflow: hidden;
`
