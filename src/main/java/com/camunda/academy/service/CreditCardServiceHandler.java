package com.camunda.academy.service;

import com.camunda.academy.handler.JobHandler;
import io.camunda.client.api.response.ActivatedJob;
import io.camunda.client.api.worker.JobClient;

import java.util.HashMap;
import java.util.Map;

public class CreditCardServiceHandler implements JobHandler, io.camunda.client.api.worker.JobHandler {

    CreditCardService creditCardService = new CreditCardService();


    @Override
    public void handle(JobClient client, ActivatedJob job) throws Exception {
        final Map<String, Object> inputVariables = job.getVariablesAsMap();
        final String reference = (String) inputVariables.get("reference");
        final Double amount = (Double) inputVariables.get("amount");
        final String cardNumber = (String) inputVariables.get("cardNumber");
        final String cardExpiry = (String) inputVariables.get("cardExpiry");
        final String cardCVC =  (String) inputVariables.get("cardCVC");

        final String confirmation =
                creditCardService.chargeCreditCard(reference, amount, cardNumber, cardExpiry, cardCVC);
        final Map<String, Object> outputVariables = new HashMap<String, Object>();
        outputVariables.put("confirmation", confirmation);

        client.newCompleteCommand(job.getKey()).send().join();
    }
}
