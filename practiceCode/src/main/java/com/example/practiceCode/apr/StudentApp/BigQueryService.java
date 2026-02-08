package com.example.practiceCode.apr.StudentApp;

import com.google.auth.oauth2.ServiceAccountCredentials;
import com.google.cloud.bigquery.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;

@Service
public class BigQueryService {
    @Value("${google.cloud.project-id}")
    private String projectId;

    @Value("${google.cloud.credentials.location}")
    private String credentialsPath;

    @Value("${google.cloud.dataset-id}")
    private String datasetId;

    public TableResult fetchData(String tableName) throws IOException, InterruptedException {
        BigQuery bigQuery = BigQueryOptions.newBuilder()
                .setProjectId(projectId)
                .setCredentials(ServiceAccountCredentials.fromStream(new FileInputStream(credentialsPath)))
                .build()
                .getService();

        String query = String.format("SELECT * FROM `%s.%s.%s` LIMIT 10", projectId, datasetId, tableName);
        QueryJobConfiguration queryConfig = QueryJobConfiguration.newBuilder(query).build();

        JobId jobId = JobId.of(projectId, "job_" + System.currentTimeMillis());
        Job queryJob = bigQuery.create(JobInfo.newBuilder(queryConfig).setJobId(jobId).build());

        queryJob = queryJob.waitFor();
        if (queryJob == null || queryJob.getStatus().getError() != null) {
            throw new RuntimeException("Query failed: " + queryJob.getStatus().getError());
        }

        return queryJob.getQueryResults();
    }
    public boolean insertData(String tableName, Map<String, Object> rowData) throws IOException {
        BigQuery bigQuery = BigQueryOptions.newBuilder()
                .setProjectId(projectId)
                .setCredentials(ServiceAccountCredentials.fromStream(new FileInputStream(credentialsPath)))
                .build()
                .getService();

        TableId tableId = TableId.of(projectId, datasetId, tableName);
        InsertAllRequest.RowToInsert row = InsertAllRequest.RowToInsert.of(rowData);

        InsertAllResponse response = bigQuery.insertAll(
                InsertAllRequest.newBuilder(tableId).addRow(row).build()
        );

        return !response.hasErrors();
    }
}
