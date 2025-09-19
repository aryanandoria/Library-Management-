package com.libranet.manager;

import com.libranet.items.LibraryItem;
import com.libranet.model.BorrowRecord;
import com.libranet.model.ReturnResult;
import com.libranet.util.FileStorage;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class LibraryManager {
    private List<LibraryItem> items;
    private Map<Integer, BorrowRecord> borrowedItems = new HashMap<>();

    private static final int ALLOWED_DAYS = 7;
    private static final int FINE_PER_DAY = 10;

    public LibraryManager() {
        this.items = FileStorage.loadItems();
    }

    public void addItem(LibraryItem item) {
            int newId = items.stream()
                     .mapToInt(LibraryItem::getId)
                     .max()
                     .orElse(0) + 1;
                    item.setId(newId);

                    items.add(item);
                    FileStorage.saveItems(items);
    }

    public void listAvailableItems() {
        if (items.isEmpty()) {
            System.out.println("⚠️ No items found.");
            return;
        }
        for (LibraryItem item : items) {
            if (item.isAvailable()) {
                System.out.println(item);
            }
        }
    }

    //chnages
    public void listBorrowedItems() {
        for (LibraryItem item : items) {
            if (!item.isAvailable()) {
                System.out.println(item);
            }
        }
    }

    public void borrowItem(int id) {
        for (LibraryItem item : items) {
            if (item.getId() == id && item.isAvailable()) {
                item.borrowItem();
                borrowedItems.put(id, new BorrowRecord(id));
                FileStorage.saveItems(items);
                System.out.println("✅ Borrowed: " + item.getTitle());
                return;
            }
        }
        System.out.println("❌ Item not available or not found.");
    }

    public ReturnResult returnItem(int id) {
        for (LibraryItem item : items) {
            if (item.getId() == id && !item.isAvailable()) {
                item.returnItem();
                BorrowRecord record = borrowedItems.remove(id);

                int fine = 0;
                if (record != null) {
                    long days = ChronoUnit.DAYS.between(record.getBorrowDate(), LocalDate.now());
                    if (days > ALLOWED_DAYS) {
                        fine = (int) ((days - ALLOWED_DAYS) * FINE_PER_DAY);
                    }
                }

                FileStorage.saveItems(items);
                return new ReturnResult(true, fine);
            }
        }
        return new ReturnResult(false, 0);
    }

}
