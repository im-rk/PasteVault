package com.pastevault.core.service;


public interface StorageService {
    void store(String key, byte[] content);
    byte[] retrieve(String key);
    void delete(String key);
}
