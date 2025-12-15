package com.worldcheck.automation.service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import org.json.JSONArray;
import org.json.JSONObject;

import com.worldcheck.automation.dto.*;

import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.MediaType;

public class Automation {
	
	public void worldCheckAutomation() throws Exception {
		//Non Automated CIFs along with their ShareHolders and Managers
		List<CIFDTO> cifDTOList =getNotAutomatedCIF();
		for(CIFDTO cifDTO : cifDTOList){
			//CIF Screening
			ScreeningResponseDTO screeningResponseDTO = performScreening(cifDTO,"44");
			//Get Result
			//Validate Result and Store Them
			//Share and Managers
			//Response to client or automatic approve
			//Update Details on MainInfo(SQL or APIs)
		
			
			
			
		
		}
		
	}
	
	//Function to Get a list of Non Automated CIFs
	public List<CIFDTO> getNotAutomatedCIF(){
		List<CIFDTO> cifDTOList =new ArrayList();
		return cifDTOList;
	}
	
	//Prepare Payload For CIF Screening
	public JSONObject preparePayloadForCIFScreening(CIFDTO cifDTO) {
	    // Create the caseScreeningState object
        JSONObject caseScreeningState = new JSONObject();
        caseScreeningState.put("WATCHLIST", "INITIAL");
        // Create the providerTypes array
        JSONArray providerTypes = new JSONArray();
        providerTypes.put("WATCHLIST");
        // Create the main payload object
        JSONObject payload = new JSONObject();
        payload.put("caseScreeningState", caseScreeningState);
        payload.put("entityType", "ORGANISATION");
        payload.put("providerTypes", providerTypes);
        payload.put("name", cifDTO.getCommercialName());
        payload.put("nameTransposition", true);
		
		
		return payload;
		
	}
	
	//Prepare General Method to call API
	public static String postRequest(String url, Map<String, String> queryParams, JSONObject jsonBody) throws IOException {
		  OkHttpClient client = new OkHttpClient(); 
		  // Build query parameters
	        HttpUrl.Builder httpBuilder = HttpUrl.parse(url).newBuilder();
	        if (queryParams != null) {
	            queryParams.forEach(httpBuilder::addQueryParameter);
	        }

	        // Create request body
	        RequestBody body = RequestBody.create(
	        		MediaType.parse("application/json; charset=utf-8"),
	                jsonBody.toString()
	             
	        );

	        // Build request
	        Request request = new Request.Builder()
	                .url(httpBuilder.build())
	                .post(body)
	                .build();

	        // Execute request
	        try (Response response = client.newCall(request).execute()) {
	            if (!response.isSuccessful()) {
	                throw new IOException("Unexpected code " + response);
	            }
	            return response.body() != null ? response.body().string() : null;
	        }
	    }

	//Get Values from properties files
	private String getValue(String key) throws Exception {

	    Properties properties = new Properties();

	    try {

	        properties.load(getClass().getClassLoader().getResourceAsStream("application.properties"));

	    } catch (Exception e) {

	        throw new Exception("Error loading properties file", e);
	    }
	    return properties.getProperty(key);
	}
	 
	public ScreeningResponseDTO performScreening(CIFDTO cifDTO, String type)  throws Exception{
		ScreeningResponseDTO screeningResponseDTO = new ScreeningResponseDTO();
		JSONObject payload = null;
		if("44".equals(type)) {
		 payload = preparePayloadForCIFScreening(cifDTO);
		}else if("45".equals(type)) {
			//share
		}else {
			//manager
		}
		Map<String, String> queryParams = new HashMap<>();
		queryParams.put("serviceKey", "screeningRequest");
		//Perform Screening
		String performScreeningResponse = postRequest(getValue("worldCheck.auto.baseURL"),queryParams, payload);
		//Opting Out required Fields
		JSONObject response = new JSONObject(performScreeningResponse);
		screeningResponseDTO.caseId = response.optString("caseId");
		return screeningResponseDTO;
	}
	
	//Get Result
}
