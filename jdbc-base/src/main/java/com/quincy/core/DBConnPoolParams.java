package com.quincy.core;

import java.util.Collection;

public class DBConnPoolParams {
	private boolean poolingStatements;
	private int maxOpenPreparedStatements;
	private int initialSize;
	private Integer defaultQueryTimeoutSeconds;
	private String validationQuery;
	private int validationQueryTimeoutSeconds;
	private long maxConnLifetimeMillis;
	private Collection<String> connectionInitSqls;
	private boolean logExpiredConnections;
	private boolean cacheState;
	private int defaultTransactionIsolation;
	private String connectionProperties;
	private boolean fastFailValidation;
	private Collection<String> disconnectionSqlCodes;
	private String defaultCatalog;
	private boolean accessToUnderlyingConnectionAllowed;

	public boolean isPoolingStatements() {
		return poolingStatements;
	}
	public void setPoolingStatements(boolean poolingStatements) {
		this.poolingStatements = poolingStatements;
	}
	public int getMaxOpenPreparedStatements() {
		return maxOpenPreparedStatements;
	}
	public void setMaxOpenPreparedStatements(int maxOpenPreparedStatements) {
		this.maxOpenPreparedStatements = maxOpenPreparedStatements;
	}
	public int getInitialSize() {
		return initialSize;
	}
	public void setInitialSize(int initialSize) {
		this.initialSize = initialSize;
	}
	public Integer getDefaultQueryTimeoutSeconds() {
		return defaultQueryTimeoutSeconds;
	}
	public void setDefaultQueryTimeoutSeconds(Integer defaultQueryTimeoutSeconds) {
		this.defaultQueryTimeoutSeconds = defaultQueryTimeoutSeconds;
	}
	public String getValidationQuery() {
		return validationQuery;
	}
	public void setValidationQuery(String validationQuery) {
		this.validationQuery = validationQuery;
	}
	public int getValidationQueryTimeoutSeconds() {
		return validationQueryTimeoutSeconds;
	}
	public void setValidationQueryTimeoutSeconds(int validationQueryTimeoutSeconds) {
		this.validationQueryTimeoutSeconds = validationQueryTimeoutSeconds;
	}
	public long getMaxConnLifetimeMillis() {
		return maxConnLifetimeMillis;
	}
	public void setMaxConnLifetimeMillis(long maxConnLifetimeMillis) {
		this.maxConnLifetimeMillis = maxConnLifetimeMillis;
	}
	public Collection<String> getConnectionInitSqls() {
		return connectionInitSqls;
	}
	public void setConnectionInitSqls(Collection<String> connectionInitSqls) {
		this.connectionInitSqls = connectionInitSqls;
	}
	public boolean isLogExpiredConnections() {
		return logExpiredConnections;
	}
	public void setLogExpiredConnections(boolean logExpiredConnections) {
		this.logExpiredConnections = logExpiredConnections;
	}
	public boolean isCacheState() {
		return cacheState;
	}
	public void setCacheState(boolean cacheState) {
		this.cacheState = cacheState;
	}
	public int getDefaultTransactionIsolation() {
		return defaultTransactionIsolation;
	}
	public void setDefaultTransactionIsolation(int defaultTransactionIsolation) {
		this.defaultTransactionIsolation = defaultTransactionIsolation;
	}
	public String getConnectionProperties() {
		return connectionProperties;
	}
	public void setConnectionProperties(String connectionProperties) {
		this.connectionProperties = connectionProperties;
	}
	public boolean isFastFailValidation() {
		return fastFailValidation;
	}
	public void setFastFailValidation(boolean fastFailValidation) {
		this.fastFailValidation = fastFailValidation;
	}
	public Collection<String> getDisconnectionSqlCodes() {
		return disconnectionSqlCodes;
	}
	public void setDisconnectionSqlCodes(Collection<String> disconnectionSqlCodes) {
		this.disconnectionSqlCodes = disconnectionSqlCodes;
	}
	public String getDefaultCatalog() {
		return defaultCatalog;
	}
	public void setDefaultCatalog(String defaultCatalog) {
		this.defaultCatalog = defaultCatalog;
	}
	public boolean isAccessToUnderlyingConnectionAllowed() {
		return accessToUnderlyingConnectionAllowed;
	}
	public void setAccessToUnderlyingConnectionAllowed(boolean accessToUnderlyingConnectionAllowed) {
		this.accessToUnderlyingConnectionAllowed = accessToUnderlyingConnectionAllowed;
	}
}