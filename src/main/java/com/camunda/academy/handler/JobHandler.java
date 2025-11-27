package com.camunda.academy.handler;

import io.camunda.client.api.response.ActivatedJob;
import io.camunda.client.api.worker.JobClient;

public interface JobHandler {
    void handle(JobClient client, ActivatedJob job) throws Exception;
}
