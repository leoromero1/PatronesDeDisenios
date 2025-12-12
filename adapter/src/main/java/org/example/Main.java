package org.example;

import org.example.adapter.CsvFileAdapter;
import org.example.adapter.ExcelFileAdapter;
import org.example.adapter.FileAdapter;
import org.example.adapter.IInputFile;
import org.example.model.Person;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.List;

public class Main {
    private static final String path =
            "src" + File.separator +
                    "main" + File.separator +
                    "resources" + File.separator +
                    "files" + File.separator;

    public static void main(String[] args) throws FileNotFoundException {
//        System.out.println("Archivo leído de Excel");
//        IInputFile excelAdapter = new ExcelFileAdapter();
//        FileAdapter fileAdapter = new FileAdapter(excelAdapter);
//        InputStream inputStream = new FileInputStream(path + "archivoExcel.xlsx");
//        List<Person> personList = fileAdapter.readFile(inputStream);
//        System.out.println(personList);

        System.out.println("Archivo leído de archiv TXT");
        IInputFile csvAdapter = new CsvFileAdapter();
        FileAdapter fileAdapter1 = new FileAdapter(csvAdapter);
        InputStream inputStream1 = new FileInputStream(path + "archivo2.txt");
        List<Person> personList1 = fileAdapter1.readFile(inputStream1);
        System.out.println(personList1);

    }


}
