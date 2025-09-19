package com.libranet.util;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.libranet.items.LibraryItem;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FileStorage {
    private static final String FILE_PATH = "library_data.json";
    private static final ObjectMapper mapper = new ObjectMapper();

    public static void saveItems(List<LibraryItem> items) {
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(FILE_PATH), items);
        } catch (IOException e) {
            System.err.println("❌ Error saving items: " + e.getMessage());
        }
    }

    public static List<LibraryItem> loadItems() {
        try {
            File file = new File(FILE_PATH);
            if (!file.exists()) {
                return new ArrayList<>();
            }
            return mapper.readValue(file, new TypeReference<List<LibraryItem>>() {});
        } catch (IOException e) {
            System.err.println("❌ Error loading items: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
