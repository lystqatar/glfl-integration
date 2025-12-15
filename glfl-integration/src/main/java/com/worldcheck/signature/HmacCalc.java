package com.worldcheck.signature;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Map;
public class HmacCalc {
	public Map<String, String> calculateHMAC(String apiKey, String apiSecret, String method, String url, String payload) throws URISyntaxException{
		AuthHeadersBuilder authHeadersBuilder = new AuthHeadersBuilder();
		System.out.println(apiKey);
		System.out.println(apiSecret);
		System.out.println(method);
		System.out.println(url);
		System.out.println(payload);
        Map<String, String> result = authHeadersBuilder.generateAuthHeaders(apiKey, apiSecret,method, new URI(url), payload);
        return result;
	}
}
