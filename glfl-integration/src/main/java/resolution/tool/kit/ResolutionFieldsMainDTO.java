package resolution.tool.kit;
import java.util.List;
import java.util.Map;

public class ResolutionFieldsMainDTO {
	  private Map<String, RuleMainDTO> resolutionRules;

	    public Map<String, RuleMainDTO> getResolutionRules() {
	        return resolutionRules;
	    }

	    public void setResolutionRules(Map<String, RuleMainDTO> resolutionRules) {
	        this.resolutionRules = resolutionRules;
	    }

	    public static class RuleMainDTO {
	        private List<String> reasons;
	        private boolean remarkRequired;
	        private boolean reasonRequired;
	        private List<String> risks;

	        public List<String> getReasons() {
	            return reasons;
	        }

	        public void setReasons(List<String> reasons) {
	            this.reasons = reasons;
	        }

	        public boolean isRemarkRequired() {
	            return remarkRequired;
	        }

	        public void setRemarkRequired(boolean remarkRequired) {
	            this.remarkRequired = remarkRequired;
	        }

	        public boolean isReasonRequired() {
	            return reasonRequired;
	        }

	        public void setReasonRequired(boolean reasonRequired) {
	            this.reasonRequired = reasonRequired;
	        }

	        public List<String> getRisks() {
	            return risks;
	        }

	        public void setRisks(List<String> risks) {
	            this.risks = risks;
	        }
	    }
	}
