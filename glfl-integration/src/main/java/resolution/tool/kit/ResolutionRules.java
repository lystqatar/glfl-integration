package resolution.tool.kit;
import java.util.List;  
import java.util.Map;

public class ResolutionRules {
	 public List<Map<String, RuleDTO>> resolutionRules;

	    public static class RuleDTO {
	        public Status status;  // Keep full status info inside object if needed
	        public List<Reason> reasonList;
	        public boolean remarkRequired;
	        public boolean reasonRequired;
	        public List<Risk> riskList;
	    }

	}
