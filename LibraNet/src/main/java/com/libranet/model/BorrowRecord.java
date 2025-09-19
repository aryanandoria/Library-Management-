package com.libranet.model;

import java.time.LocalDate;

public class BorrowRecord {
    private int itemId;
    private LocalDate borrowDate;

    public BorrowRecord(int itemId) {
        this.itemId = itemId;
        this.borrowDate = LocalDate.now(); // when borrowed
    }

    public int getItemId() {
        return itemId;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }
}
