package com.project.loggingmiddleware;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Log {
    private String stack;

    @JsonProperty("package")
    private String packageName; // renamed from package1 to be more clear
    private String level;
    private String message;

    public String getStack() {
        return stack;
    }

    public void setStack(String stack) {
        this.stack = stack;
    }

    public String getPackageName() {  // renamed getter
        return packageName;
    }

    public void setPackageName(String packageName) {  // renamed setter
        this.packageName = packageName;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}