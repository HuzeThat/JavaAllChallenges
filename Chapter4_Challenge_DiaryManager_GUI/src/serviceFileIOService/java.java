package com.yourcompany.diarymanager.service;

import com.yourcompany.diarymanager.model.DiaryEntry;
import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.*;

public class FileIOService {

    private static final Path SAVE_DIR = Paths.get("entries");
    private static final ExecutorService executor = Executors.newCachedThreadPool();

    static {
        try {
            Files.createDirectories(SAVE_DIR);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void saveEntry(DiaryEntry entry) throws IOException {
        executor.submit(() -> {
            try (ObjectOutputStream out = new ObjectOutputStream(
                    Files.newOutputStream(SAVE_DIR.resolve(entry.getTitle() + ".dat")))) {
                out.writeObject(entry);
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            }
        });
    }

    public static List<DiaryEntry> loadEntries() throws IOException {
        List<DiaryEntry> entries = new ArrayList<>();
        if (!Files.exists(SAVE_DIR)) return entries;

        try (DirectoryStream<Path> stream = Files.newDirectoryStream(SAVE_DIR, "*.dat")) {
            for (Path file : stream) {
                try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(file))) {
                    entries.add((DiaryEntry) in.readObject());
                } catch (ClassNotFoundException e) {
                    e.printStackTrace();
                }
            }
        }
        return entries;
    }
}
