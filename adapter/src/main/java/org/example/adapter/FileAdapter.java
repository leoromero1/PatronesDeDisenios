package org.example.adapter;

import org.example.model.Person;

import java.io.InputStream;
import java.util.List;

public class FileAdapter {
    private final IInputFile InputFile;

    public FileAdapter(IInputFile inputFile){
        InputFile = inputFile;
    }

    public List<Person> readFile(InputStream inputStream){
        return this.InputFile.readFile(inputStream);
    }
}
