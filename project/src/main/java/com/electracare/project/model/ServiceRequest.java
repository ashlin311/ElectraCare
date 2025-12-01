package com.electracare.project.model;

import org.springframework.stereotype.Component;

@Component
public class ServiceRequest {

	private int requestId;
    private Integer customerId;
    private String requestType;
    private String status;
    
	public ServiceRequest() {
		super();
	}

	public ServiceRequest(int requestId, int customerId, String requestType, String status) {
		super();
		this.requestId = requestId;
		this.customerId = customerId;
		this.requestType = requestType;
		this.status = status;
	}

	public int getRequestId() {
		return requestId;
	}

	public void setRequestId(int requestId) {
		this.requestId = requestId;
	}

	public Integer getCustomerId() {
		return customerId;
	}

	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
	}

	public String getRequestType() {
		return requestType;
	}

	public void setRequestType(String requestType) {
		this.requestType = requestType;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "ServiceRequest [requestId=" + requestId + ", customerId=" + customerId + ", requestType=" + requestType
				+ ", status=" + status + "]";
	}
    
}
