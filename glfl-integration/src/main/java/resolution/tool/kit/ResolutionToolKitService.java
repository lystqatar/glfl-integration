package resolution.tool.kit;
import com.fasterxml.jackson.core.type.TypeReference; 
import com.fasterxml.jackson.databind.ObjectMapper;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class ResolutionToolKitService {
	public String listResolutionToolKitFormmatted(String response) throws IOException {
	    

        //Transfer the reponse into JsonObject
        JSONObject responseAsJson = new JSONObject(response.toString());
        System.out.println(responseAsJson);
        //Opt Required Data from the JSON Object
        JSONObject resolutionFields = responseAsJson.optJSONObject("resolutionFields");
        JSONArray status = resolutionFields.optJSONArray("statuses");
        ObjectMapper objectMapper = new ObjectMapper();
        List<Status> statusDTO = objectMapper.readValue(status.toString(), new TypeReference<List<Status>>() {
        });
        JSONArray risk = resolutionFields.optJSONArray("risks");
        List<Risk> riskDTO = objectMapper.readValue(risk.toString(), new TypeReference<List<Risk>>() {
        });
        JSONArray reason = resolutionFields.optJSONArray("reasons");
        List<Reason> reasonDTO = objectMapper.readValue(reason.toString(), new TypeReference<List<Reason>>() {
        });
        ResolutionFields resolutionFieldsDTO = new ResolutionFields();
        resolutionFieldsDTO.statusList = statusDTO;
        resolutionFieldsDTO.riskList = riskDTO;
        resolutionFieldsDTO.reasonList = reasonDTO;

        //Opt Each Object and Start Preparing the Resolution rule required for the front End
        JSONObject resolutionRuleJSON = responseAsJson.optJSONObject("resolutionRules");

        ObjectMapper mapper = new ObjectMapper();

        // Directly map to a Map
        Map<String, ResolutionFieldsMainDTO.RuleMainDTO> rulesMap =
                mapper.readValue(resolutionRuleJSON.toString(),
                        mapper.getTypeFactory().constructMapType(Map.class, String.class, ResolutionFieldsMainDTO.RuleMainDTO.class));

        // Iterate over rules
        //Create the Response Body
        ResolutionRules resolutionRules = new ResolutionRules();
        List<Map<String, ResolutionRules.RuleDTO>> mapList = new ArrayList<>();
        rulesMap.forEach((id, rule) -> {
            System.out.println("Rule ID: " + id);
            System.out.println(" - Reasons: " + rule.getReasons());
            System.out.println(" - Risks: " + rule.getRisks());
            Map<String, ResolutionRules.RuleDTO> resolutionRulesResponse = new HashMap<>();

            //Inside the loop we need to construct the final result
            String statusLabel = getStatusLabelById(statusDTO,id);
            Status status1 = new Status();
            status1.id = id;
            status1.label = statusLabel;
            //Get the Risks
            List<Risk> riskList = new ArrayList<>();
            for(String riskId: rule.getRisks()){
                Risk risk1 = new Risk();
                String riskLabel = getRiskLabelById(riskDTO, riskId);
                risk1.id= riskId;
                risk1.label = riskLabel;
                riskList.add(risk1);

            }
            List<Reason> reasonList = new ArrayList<>();
            for(String reasonId : rule.getReasons()){
                Reason reason1 = new Reason();
                String reasonLabel = getReasonLabelById(reasonDTO, reasonId);
                reason1.id= reasonId;
                reason1.label = reasonLabel;
                reasonList.add(reason1);

            }
            ResolutionRules.RuleDTO ruleDTO = new ResolutionRules.RuleDTO();
            ruleDTO.status = status1;
            ruleDTO.riskList = riskList;
            ruleDTO.reasonList = reasonList;
            ruleDTO.reasonRequired =rule.isReasonRequired();
            ruleDTO.remarkRequired = rule.isRemarkRequired();
            resolutionRulesResponse.put(statusLabel, ruleDTO);
            mapList.add(resolutionRulesResponse);
        });

        resolutionRules.resolutionRules=mapList;


        String json = mapper.writerWithDefaultPrettyPrinter()
                .writeValueAsString(resolutionRules);

        return json;
    }



    public static String getStatusLabelById(List<Status> statuses, String id) {
        return statuses.stream()
                .filter(s -> s.id.equals(id))
                .map(s -> s.label)
                .findFirst()
                .orElse(null); // or throw exception if not found
    }


    public static String getRiskLabelById(List<Risk> statuses, String id) {
        return statuses.stream()
                .filter(s -> s.id.equals(id))
                .map(s -> s.label)
                .findFirst()
                .orElse(null); // or throw exception if not found
    }

    public static String getReasonLabelById(List<Reason> statuses, String id) {
        return statuses.stream()
                .filter(s -> s.id.equals(id))
                .map(s -> s.label)
                .findFirst()
                .orElse(null); // or throw exception if not found
    }

}
