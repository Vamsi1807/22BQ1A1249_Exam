package com.project.loggingmiddleware;

public class Log {
    private String stack;
    private String package1;
    private String level;
    private String message;

    public String getStack() {
        return stack;
    }

    public void setStack(String stack) {
        this.stack = stack;
    }

    public String getPackage1() {
        return package1;
    }

    public void setPackage1(String _package) {
        this.package1 = _package;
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
