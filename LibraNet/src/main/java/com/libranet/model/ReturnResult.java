package com.libranet.model;

public class ReturnResult {
    private boolean success;
    private int fine;

    public ReturnResult(boolean success, int fine) {
        this.success = success;
        this.fine = fine;
    }

    public boolean isSuccess() {
        return success;
    }

    public int getFine() {
        return fine;
    }
}


