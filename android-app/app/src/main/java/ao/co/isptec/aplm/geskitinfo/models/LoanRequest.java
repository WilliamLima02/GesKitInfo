package ao.co.isptec.aplm.geskitinfo.models;

import java.util.List;

public class LoanRequest {

    private String code;
    private String requestDate;
    private User requester;
    private User technician;
    private List<Equipment> equipments;
    private LoanStatus status;

    public LoanRequest() {
    }

    public LoanRequest(
            String code,
            String requestDate,
            User requester,
            User technician,
            List<Equipment> equipments,
            LoanStatus status
    ) {
        this.code = code;
        this.requestDate = requestDate;
        this.requester = requester;
        this.technician = technician;
        this.equipments = equipments;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(String requestDate) {
        this.requestDate = requestDate;
    }

    public User getRequester() {
        return requester;
    }

    public void setRequester(User requester) {
        this.requester = requester;
    }

    public User getTechnician() {
        return technician;
    }

    public void setTechnician(User technician) {
        this.technician = technician;
    }

    public List<Equipment> getEquipments() {
        return equipments;
    }

    public void setEquipments(List<Equipment> equipments) {
        this.equipments = equipments;
    }

    public LoanStatus getStatus() {
        return status;
    }

    public void setStatus(LoanStatus status) {
        this.status = status;
    }
}