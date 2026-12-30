package com.outsera.goldenraspberry.importer;

import com.outsera.goldenraspberry.entity.Movie;
import com.outsera.goldenraspberry.entity.Producer;
import com.outsera.goldenraspberry.entity.Studio;
import com.outsera.goldenraspberry.repository.MovieRepository;
import com.outsera.goldenraspberry.repository.ProducerRepository;
import com.outsera.goldenraspberry.repository.StudioRepository;
import lombok.RequiredArgsConstructor;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class CsvImporter implements CommandLineRunner {

    private final MovieRepository movieRepository;
    private final ProducerRepository producerRepository;
    private final StudioRepository studioRepository;

    @Override
    public void run(String... args) throws Exception {
        CSVFormat format = CSVFormat.Builder.create()
                .setDelimiter(';')
                .setHeader("year", "title", "studios", "producers", "winner")
                .setSkipHeaderRecord(true)
                .setTrim(true)
                .get();

        ClassPathResource path = new ClassPathResource("Movielist.csv");
        long line = 0;

        try (
                Reader reader = new InputStreamReader(path.getInputStream(), StandardCharsets.UTF_8);
                CSVParser parser = format.parse(reader);

        ) {
            for (CSVRecord record : parser) {
                line = record.getRecordNumber() + 1;
                int year = Integer.parseInt(record.get("year"));
                String title = record.get("title");
                Set<Studio> studios = findStudios(record.get("studios"));
                Set<Producer> producer = findProducers(record.get("producers"));
                boolean winner = record.get("winner").equalsIgnoreCase("yes");

                Movie movie = new Movie(year, title, studios, producer, winner);
                movieRepository.save(movie);
            }
        } catch (IllegalArgumentException e) {
            throw new IllegalStateException("Erro ao importar o CSV na linha " + line, e);
        }
    }

    private Set<Producer> findProducers(String text) {
        Set<Producer> producers = new HashSet<>();

        String[] names = text
                .replace(", and ", ", ")
                .replace(" and ", ", ")
                .split(",");

        for (String name : names) {
            String clearName = name.trim();
            if (clearName.isBlank()) { continue; }
            Producer producer = producerRepository.findByNameIgnoreCase(clearName);

            if (producer == null) {
                producer = producerRepository.save(new Producer(clearName));
            }

            producers.add(producer);
        }

        return producers;
    }

    private Set<Studio> findStudios(String text) {
        Set<Studio> studios = new HashSet<>();

        String[] names = text
                .replace(", and ", ", ")
                .split(",");

        for (String name : names) {
            String clearName = name.trim();
            if (clearName.isBlank()) { continue; }
            Studio studio = studioRepository.findByNameIgnoreCase(clearName);

            if (studio == null) {
                studio = studioRepository.save(new Studio(clearName));
            }

            studios.add(studio);
        }

        return studios;
    }

}
