package com.pastevault.core.service.impl;

import com.pastevault.core.service.StorageService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

@Component
@Profile("local")
public class StorageServiceImpl implements StorageService {
    private final Path storageDir= Paths.get("/tmp/pastevault_storage");

    @Override
    public void store(String key, byte[] content) {
        try
        {
            Files.write(storageDir.resolve(key), content, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        }
        catch (IOException e)
        {
            throw new RuntimeException("Failed to store content for key: " + key, e);
        }
    }

    @Override
    public byte[] retrieve(String key) {
        try
        {
            return Files.readAllBytes(storageDir.resolve(key));
        }
        catch (IOException e)
        {
            throw new RuntimeException("Failed to retrieve content for key: " + key, e);
        }
    }

    @Override
    public void delete(String key) {
        try
        {
            Files.deleteIfExists(storageDir.resolve(key));
        }
        catch (IOException e)
        {
            throw new RuntimeException("Failed to delete content for key: " + key, e);
        }
    }
}
