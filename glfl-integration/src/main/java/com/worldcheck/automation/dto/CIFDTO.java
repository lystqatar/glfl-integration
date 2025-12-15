package com.worldcheck.automation.dto;

import java.util.List;

public class CIFDTO {

    private String cif;
    private String commercialName;
    private String tradingName;
    private String dateOfIssue;
    private String countryOfIssueFullName;
    private String commercialRegistrationNumber;
    private String unifiedNumberTest;
    private String cifId;
    private String commNameAr;
    private boolean isApproved;
    private String lastScreenedDatesByProviderType;
    private String caseCreationDate;
    private String caseId;
    private String caseSystemId;
    private String reportId;


    private List<Manager> managers;
    private List<Shareholder> shareholders;

    public static class Manager {
        private String name;
        private String phone;
        private String email;
        private String dob;
        private String nationality;
        private String managementPosition;
        private String parentCIFId;
        private String managerId;
        private String lastScreenedDatesByProviderType;
        private String caseId;
        private String caseCreationDate;
        private String caseSystemId;
        private String reportId;


        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        
        public String getPhone() { return phone; }
        public void setPhone(String phone) { this.phone = phone; }
        
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        
        public String getDob() { return dob; }
        public void setDob(String dob) { this.dob = dob; }
        
        public String getNationality() { return nationality; }
        public void setNationality(String nationality) { this.nationality = nationality; }
        
        public String getManagementPosition() { return managementPosition; }
        public void setManagementPosition(String managementPosition) { this.managementPosition = managementPosition; }
        
        public String getParentCIFId() { return parentCIFId; }
        public void setParentCIFId(String parentCIFId) { this.parentCIFId = parentCIFId; }
        
        public String getManagerId() { return managerId; }
        public void setManagerId(String managerId) { this.managerId = managerId; }
        
        public String getLastScreenedDatesByProviderType() { return lastScreenedDatesByProviderType; }
        public void setLastScreenedDatesByProviderType(String lastScreenedDatesByProviderType) { 
            this.lastScreenedDatesByProviderType = lastScreenedDatesByProviderType; 
        }
        
        public String getCaseId() { return caseId; }
        public void setCaseId(String caseId) { this.caseId = caseId; }
        
        public String getCaseCreationDate() { return caseCreationDate; }
        public void setCaseCreationDate(String caseCreationDate) { this.caseCreationDate = caseCreationDate; }
        
        public String getCaseSystemId() { return caseSystemId; }
        public void setCaseSystemId(String caseSystemId) { this.caseSystemId = caseSystemId; }
        
        public String getReportId() { return reportId; }
        public void setReportId(String reportId) { this.reportId = reportId; }
    }

    public static class Shareholder {
        private String name;
        private String phone;
        private String email;
        private String cifType;
        private String dob;
        private Double percShip; 
        private String country;
        private String reportId;
        private String nationality;
        private String parentCIFId;
        private String nameArabic;
        private String shareHolderId;
        private String caseSystemId;
        private String caseCreationDate;
        private String caseId;
        private String lastScreenedDatesByProviderType;

 
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        
        public String getPhone() { return phone; }
        public void setPhone(String phone) { this.phone = phone; }
        
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        
        public String getCifType() { return cifType; }
        public void setCifType(String cifType) { this.cifType = cifType; }
        
        public String getDob() { return dob; }
        public void setDob(String dob) { this.dob = dob; }
        
        public Double getPercShip() { return percShip; }
        public void setPercShip(Double percShip) { this.percShip = percShip; }
        
        public String getCountry() { return country; }
        public void setCountry(String country) { this.country = country; }
        
        public String getReportId() { return reportId; }
        public void setReportId(String reportId) { this.reportId = reportId; }
        
        public String getNationality() { return nationality; }
        public void setNationality(String nationality) { this.nationality = nationality; }
        
        public String getParentCIFId() { return parentCIFId; }
        public void setParentCIFId(String parentCIFId) { this.parentCIFId = parentCIFId; }
        
        public String getNameArabic() { return nameArabic; }
        public void setNameArabic(String nameArabic) { this.nameArabic = nameArabic; }
        
        public String getShareHolderId() { return shareHolderId; }
        public void setShareHolderId(String shareHolderId) { this.shareHolderId = shareHolderId; }
        
        public String getCaseSystemId() { return caseSystemId; }
        public void setCaseSystemId(String caseSystemId) { this.caseSystemId = caseSystemId; }
        
        public String getCaseCreationDate() { return caseCreationDate; }
        public void setCaseCreationDate(String caseCreationDate) { this.caseCreationDate = caseCreationDate; }
        
        public String getCaseId() { return caseId; }
        public void setCaseId(String caseId) { this.caseId = caseId; }
        
        public String getLastScreenedDatesByProviderType() { return lastScreenedDatesByProviderType; }
        public void setLastScreenedDatesByProviderType(String lastScreenedDatesByProviderType) { 
            this.lastScreenedDatesByProviderType = lastScreenedDatesByProviderType; 
        }
    }

    public String getCif() { return cif; }
    public void setCif(String cif) { this.cif = cif; }
    
    public String getCommercialName() { return commercialName; }
    public void setCommercialName(String commercialName) { this.commercialName = commercialName; }
    
    public String getTradingName() { return tradingName; }
    public void setTradingName(String tradingName) { this.tradingName = tradingName; }
    
    public String getDateOfIssue() { return dateOfIssue; }
    public void setDateOfIssue(String dateOfIssue) { this.dateOfIssue = dateOfIssue; }
    
    public String getCountryOfIssueFullName() { return countryOfIssueFullName; }
    public void setCountryOfIssueFullName(String countryOfIssueFullName) { 
        this.countryOfIssueFullName = countryOfIssueFullName; 
    }
    
    public String getCommercialRegistrationNumber() { return commercialRegistrationNumber; }
    public void setCommercialRegistrationNumber(String commercialRegistrationNumber) { 
        this.commercialRegistrationNumber = commercialRegistrationNumber; 
    }
    
    public String getUnifiedNumberTest() { return unifiedNumberTest; }
    public void setUnifiedNumberTest(String unifiedNumberTest) { this.unifiedNumberTest = unifiedNumberTest; }
    
    public String getCifId() { return cifId; }
    public void setCifId(String cifId) { this.cifId = cifId; }
    
    public String getCommNameAr() { return commNameAr; }
    public void setCommNameAr(String commNameAr) { this.commNameAr = commNameAr; }
    
    public boolean isApproved() { return isApproved; }
    public void setApproved(boolean approved) { isApproved = approved; }
    
    public String getLastScreenedDatesByProviderType() { return lastScreenedDatesByProviderType; }
    public void setLastScreenedDatesByProviderType(String lastScreenedDatesByProviderType) { 
        this.lastScreenedDatesByProviderType = lastScreenedDatesByProviderType; 
    }
    
    public String getCaseCreationDate() { return caseCreationDate; }
    public void setCaseCreationDate(String caseCreationDate) { this.caseCreationDate = caseCreationDate; }
    
    public String getCaseId() { return caseId; }
    public void setCaseId(String caseId) { this.caseId = caseId; }
    
    public String getCaseSystemId() { return caseSystemId; }
    public void setCaseSystemId(String caseSystemId) { this.caseSystemId = caseSystemId; }
    
    public String getReportId() { return reportId; }
    public void setReportId(String reportId) { this.reportId = reportId; }
    
    public List<Manager> getManagers() { return managers; }
    public void setManagers(List<Manager> managers) { this.managers = managers; }
    
    public List<Shareholder> getShareholders() { return shareholders; }
    public void setShareholders(List<Shareholder> shareholders) { this.shareholders = shareholders; }
}
