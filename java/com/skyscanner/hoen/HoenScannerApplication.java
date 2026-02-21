package com.skyscanner.hoen;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.io.Resources;
import com.skyscanner.hoen.core.SearchResult;
import com.skyscanner.hoen.resources.SearchResource;
import io.dropwizard.Application;
import io.dropwizard.setup.Environment;

import java.util.ArrayList;
import java.util.List;

public class HoenScannerApplication extends Application<HoenScannerConfiguration> {

    public static void main(String[] args) throws Exception {
        new HoenScannerApplication().run(args);
    }

    @Override
    public void run(HoenScannerConfiguration configuration, Environment environment)
            throws Exception {

        ObjectMapper mapper = new ObjectMapper();
        List<SearchResult> searchResults = new ArrayList<>();

        searchResults.addAll(
                mapper.readValue(
                        Resources.getResource("hotels.json"),
                        new TypeReference<List<SearchResult>>() {}
                )
        );

        searchResults.addAll(
                mapper.readValue(
                        Resources.getResource("rental_cars.json"),
                        new TypeReference<List<SearchResult>>() {}
                )
        );

        environment.jersey().register(new SearchResource(searchResults));
    }
}