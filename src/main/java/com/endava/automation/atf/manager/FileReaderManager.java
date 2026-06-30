package com.endava.automation.atf.manager;

import com.endava.automation.atf.configreader.ConfigFileReader;

public class FileReaderManager {

    private static final FileReaderManager FILE_READER_MANAGER = new FileReaderManager();
    private static volatile ConfigFileReader configFileReader;

    private FileReaderManager() {
    }

    public static FileReaderManager getInstance() {
        return FILE_READER_MANAGER;
    }

    //Thread-safe double-checked locking pattern for ConfigFileReader singleton.
    //Ensures only one instance is created even in parallel execution.
    public ConfigFileReader getConfigFileReader() {
        ConfigFileReader result = configFileReader;
        if (result == null) {
            synchronized (FileReaderManager.class) {
                result = configFileReader;
                if (result == null) {
                    configFileReader = result = new ConfigFileReader();
                }
            }
        }
        return result;
    }
}

