package com.test1;

public class DigitalDocumentsPreservation {
	private long preservationId;
	private String documentId;
	private String preservationType;
	private String preservationMethod;
	private String preservationStartString;
	private String preservationEndString;
	private String storageEnvironment;
	private String temperatureRange;
	private String humidityRange;
	private String integrityCheckFrequency;
	private String lastIntegrityCheckString;
	private String preservationStatus;
	private String responsibleTeam;

	public DigitalDocumentsPreservation() {

	}

	public DigitalDocumentsPreservation(long preservationId, String documentId, String preservationType,
			String preservationMethod, String preservationStartString, String preservationEndString,
			String storageEnvironment, String temperatureRange, String humidityRange, String integrityCheckFrequency,
			String lastIntegrityCheckString, String preservationStatus, String responsibleTeam) {
		super();
		this.preservationId = preservationId;
		this.documentId = documentId;
		this.preservationType = preservationType;
		this.preservationMethod = preservationMethod;
		this.preservationStartString = preservationStartString;
		this.preservationEndString = preservationEndString;
		this.storageEnvironment = storageEnvironment;
		this.temperatureRange = temperatureRange;
		this.humidityRange = humidityRange;
		this.integrityCheckFrequency = integrityCheckFrequency;
		this.lastIntegrityCheckString = lastIntegrityCheckString;
		this.preservationStatus = preservationStatus;
		this.responsibleTeam = responsibleTeam;
	}

	public long getPreservationId() {
		return preservationId;
	}

	public void setPreservationId(long preservationId) {
		this.preservationId = preservationId;
	}

	public String getDocumentId() {
		return documentId;
	}

	public void setDocumentId(String documentId) {
		this.documentId = documentId;
	}

	public String getPreservationType() {
		return preservationType;
	}

	public void setPreservationType(String preservationType) {
		this.preservationType = preservationType;
	}

	public String getPreservationMethod() {
		return preservationMethod;
	}

	public void setPreservationMethod(String preservationMethod) {
		this.preservationMethod = preservationMethod;
	}

	public String getPreservationStartString() {
		return preservationStartString;
	}

	public void setPreservationStartString(String preservationStartString) {
		this.preservationStartString = preservationStartString;
	}

	public String getPreservationEndString() {
		return preservationEndString;
	}

	public void setPreservationEndString(String preservationEndString) {
		this.preservationEndString = preservationEndString;
	}

	public String getStorageEnvironment() {
		return storageEnvironment;
	}

	public void setStorageEnvironment(String storageEnvironment) {
		this.storageEnvironment = storageEnvironment;
	}

	public String getTemperatureRange() {
		return temperatureRange;
	}

	public void setTemperatureRange(String temperatureRange) {
		this.temperatureRange = temperatureRange;
	}

	public String getHumidityRange() {
		return humidityRange;
	}

	public void setHumidityRange(String humidityRange) {
		this.humidityRange = humidityRange;
	}

	public String getIntegrityCheckFrequency() {
		return integrityCheckFrequency;
	}

	public void setIntegrityCheckFrequency(String integrityCheckFrequency) {
		this.integrityCheckFrequency = integrityCheckFrequency;
	}

	public String getLastIntegrityCheckString() {
		return lastIntegrityCheckString;
	}

	public void setLastIntegrityCheckString(String lastIntegrityCheckString) {
		this.lastIntegrityCheckString = lastIntegrityCheckString;
	}

	public String getPreservationStatus() {
		return preservationStatus;
	}

	public void setPreservationStatus(String preservationStatus) {
		this.preservationStatus = preservationStatus;
	}

	public String getResponsibleTeam() {
		return responsibleTeam;
	}

	public void setResponsibleTeam(String responsibleTeam) {
		this.responsibleTeam = responsibleTeam;
	}

}
