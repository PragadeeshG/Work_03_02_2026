package com.test1;

public class DigitalDocumentsScanInfo {
	private long scanInfoId;
	private String documentId;
	private String scannerDeviceId;
	private String scannerModel;
	private long scanResolutionDpi;
	private String colorMode;
	private String fileFormat;
	private long pageCount;
	private String ocrEnabled;
	private String ocrLanguage;
	private String scanOperator;
	private String qualityScore;
	private String storageLocation;
	private String status;

	public DigitalDocumentsScanInfo() {

	}

	public DigitalDocumentsScanInfo(long scanInfoId, String documentId, String scannerDeviceId, String scannerModel,
			long scanResolutionDpi, String colorMode, String fileFormat, long pageCount, String ocrEnabled,
			String ocrLanguage, String scanOperator, String qualityScore, String storageLocation, String status) {
		super();
		this.scanInfoId = scanInfoId;
		this.documentId = documentId;
		this.scannerDeviceId = scannerDeviceId;
		this.scannerModel = scannerModel;
		this.scanResolutionDpi = scanResolutionDpi;
		this.colorMode = colorMode;
		this.fileFormat = fileFormat;
		this.pageCount = pageCount;
		this.ocrEnabled = ocrEnabled;
		this.ocrLanguage = ocrLanguage;
		this.scanOperator = scanOperator;
		this.qualityScore = qualityScore;
		this.storageLocation = storageLocation;
		this.status = status;
	}

	public long getScanInfoId() {
		return scanInfoId;
	}

	public void setScanInfoId(long scanInfoId) {
		this.scanInfoId = scanInfoId;
	}

	public String getDocumentId() {
		return documentId;
	}

	public void setDocumentId(String documentId) {
		this.documentId = documentId;
	}

	public String getScannerDeviceId() {
		return scannerDeviceId;
	}

	public void setScannerDeviceId(String scannerDeviceId) {
		this.scannerDeviceId = scannerDeviceId;
	}

	public String getScannerModel() {
		return scannerModel;
	}

	public void setScannerModel(String scannerModel) {
		this.scannerModel = scannerModel;
	}

	public long getScanResolutionDpi() {
		return scanResolutionDpi;
	}

	public void setScanResolutionDpi(long scanResolutionDpi) {
		this.scanResolutionDpi = scanResolutionDpi;
	}

	public String getColorMode() {
		return colorMode;
	}

	public void setColorMode(String colorMode) {
		this.colorMode = colorMode;
	}

	public String getFileFormat() {
		return fileFormat;
	}

	public void setFileFormat(String fileFormat) {
		this.fileFormat = fileFormat;
	}

	public long getPageCount() {
		return pageCount;
	}

	public void setPageCount(long pageCount) {
		this.pageCount = pageCount;
	}

	public String getOcrEnabled() {
		return ocrEnabled;
	}

	public void setOcrEnabled(String ocrEnabled) {
		this.ocrEnabled = ocrEnabled;
	}

	public String getOcrLanguage() {
		return ocrLanguage;
	}

	public void setOcrLanguage(String ocrLanguage) {
		this.ocrLanguage = ocrLanguage;
	}

	public String getScanOperator() {
		return scanOperator;
	}

	public void setScanOperator(String scanOperator) {
		this.scanOperator = scanOperator;
	}

	public String getQualityScore() {
		return qualityScore;
	}

	public void setQualityScore(String qualityScore) {
		this.qualityScore = qualityScore;
	}

	public String getStorageLocation() {
		return storageLocation;
	}

	public void setStorageLocation(String storageLocation) {
		this.storageLocation = storageLocation;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}
