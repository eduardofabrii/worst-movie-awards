package com.outsera.goldenraspberry.importer;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;

public class CsvImporter {

    public CsvImporter() throws IOException {
        CSVFormat format = CSVFormat.Builder.create()
                .setDelimiter(';')
                .setHeader("year", "title", "studios", "producers", "winner")
                .get();

        ClassPathResource path = new ClassPathResource("Movielist.csv");

        try (
            Reader reader = new InputStreamReader(path.getInputStream(), StandardCharsets.UTF_8);
            CSVParser parser = format.parse(reader))
        {
            for (CSVRecord record : parser) {
                String year = record.get("year");
                String title = record.get("title");
                String studios = record.get("studios");
                String producers = record.get("producers");
                String winner = record.get("winner");
            }
        }
    }
}
