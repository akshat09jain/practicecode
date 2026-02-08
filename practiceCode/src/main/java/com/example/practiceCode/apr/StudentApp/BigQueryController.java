package com.example.practiceCode.apr.StudentApp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.google.cloud.bigquery.FieldValueList;
import com.google.cloud.bigquery.TableResult;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.*;

import java.util.List;

@RestController
@RequestMapping("/bigquery")
public class BigQueryController {

    @Autowired
    private BigQueryService bigQueryService;

    // 🔹 GET API to fetch data
    @GetMapping("/fetch")
    public List<String> fetchFromTable(@RequestParam String table) throws IOException, InterruptedException {
        TableResult result = bigQueryService.fetchData(table);
        List<String> response = new ArrayList<>();
        for (FieldValueList row : result.iterateAll()) {
            response.add(row.toString());
        }
        return response;
    }

    // 🔹 POST API to insert data
    @PostMapping("/insert")
    public String insertIntoTable(@RequestParam String table,
                                  @RequestBody Map<String, Object> rowData) throws IOException {
        boolean success = bigQueryService.insertData(table, rowData);
        return success ? "Inserted successfully into " + table : "Insert failed";
    }
}
