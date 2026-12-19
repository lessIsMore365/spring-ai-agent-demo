package org.example.springaiagentdemo.prompt;

public enum PromptType {

    JAVA_EXPERT("java-expert.md"),
    SQL_EXPERT("sql-expert.md"),
    CODE_REVIEW("code-review.md"),
    SPRING_EXPERT("spring-expert.md")
    ;

    private final String fileName;

    PromptType(String fileName) {
        this.fileName = fileName;
    }

    public String getFileName() {
        return fileName;
    }
}