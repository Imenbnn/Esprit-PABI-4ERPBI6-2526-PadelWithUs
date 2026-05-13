// ============================================================================
//
// Copyright (c) 2006-2015, Talend SA
//
// Ce code source a été automatiquement généré par_Talend Open Studio for Data Integration
// / Soumis à la Licence Apache, Version 2.0 (la "Licence") ;
// votre utilisation de ce fichier doit respecter les termes de la Licence.
// Vous pouvez obtenir une copie de la Licence sur
// http://www.apache.org/licenses/LICENSE-2.0
// 
// Sauf lorsqu'explicitement prévu par la loi en vigueur ou accepté par écrit, le logiciel
// distribué sous la Licence est distribué "TEL QUEL",
// SANS GARANTIE OU CONDITION D'AUCUNE SORTE, expresse ou implicite.
// Consultez la Licence pour connaître la terminologie spécifique régissant les autorisations et
// les limites prévues par la Licence.

package padel_bi.copy_of_fact_performance_0_1;

import routines.Numeric;
import routines.DataOperation;
import routines.TalendDataGenerator;
import routines.TalendStringUtil;
import routines.TalendString;
import routines.StringHandling;
import routines.Relational;
import routines.TalendDate;
import routines.Mathematical;
import routines.system.*;
import routines.system.api.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.math.BigDecimal;
import java.io.ByteArrayOutputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.util.Comparator;

//the import part of tJavaRow_1
//import java.util.List;
// Ajouter cet import tout en haut de ton tJavaRow
import java.text.Normalizer;

//the import part of tJavaRow_6
//import java.util.List;

//the import part of tJavaRow_3
//import java.util.List;

//the import part of tJavaRow_8
//import java.util.List;

//the import part of tJavaRow_10

//the import part of tJavaRow_9
//import java.util.List;

//the import part of tJavaRow_2
//import java.util.List;

//the import part of tJavaRow_5
//import java.util.List;

//the import part of tJavaRow_7
//import java.util.List;

@SuppressWarnings("unused")

/**
 * Job: Copy_of_Fact_performance Purpose: <br>
 * Description: <br>
 * 
 * @author user@talend.com
 * @version 8.0.1.20211109_1610
 * @status
 */
public class Copy_of_Fact_performance implements TalendJob {

	protected static void logIgnoredError(String message, Throwable cause) {
		System.err.println(message);
		if (cause != null) {
			cause.printStackTrace();
		}

	}

	public final Object obj = new Object();

	// for transmiting parameters purpose
	private Object valueObject = null;

	public Object getValueObject() {
		return this.valueObject;
	}

	public void setValueObject(Object valueObject) {
		this.valueObject = valueObject;
	}

	private final static String defaultCharset = java.nio.charset.Charset.defaultCharset().name();

	private final static String utf8Charset = "UTF-8";

	// contains type for every context property
	public class PropertiesWithType extends java.util.Properties {
		private static final long serialVersionUID = 1L;
		private java.util.Map<String, String> propertyTypes = new java.util.HashMap<>();

		public PropertiesWithType(java.util.Properties properties) {
			super(properties);
		}

		public PropertiesWithType() {
			super();
		}

		public void setContextType(String key, String type) {
			propertyTypes.put(key, type);
		}

		public String getContextType(String key) {
			return propertyTypes.get(key);
		}
	}

	// create and load default properties
	private java.util.Properties defaultProps = new java.util.Properties();

	// create application properties with default
	public class ContextProperties extends PropertiesWithType {

		private static final long serialVersionUID = 1L;

		public ContextProperties(java.util.Properties properties) {
			super(properties);
		}

		public ContextProperties() {
			super();
		}

		public void synchronizeContext() {

		}

		// if the stored or passed value is "<TALEND_NULL>" string, it mean null
		public String getStringValue(String key) {
			String origin_value = this.getProperty(key);
			if (NULL_VALUE_EXPRESSION_IN_COMMAND_STRING_FOR_CHILD_JOB_ONLY.equals(origin_value)) {
				return null;
			}
			return origin_value;
		}

	}

	protected ContextProperties context = new ContextProperties(); // will be instanciated by MS.

	public ContextProperties getContext() {
		return this.context;
	}

	private final String jobVersion = "0.1";
	private final String jobName = "Copy_of_Fact_performance";
	private final String projectName = "PADEL_BI";
	public Integer errorCode = null;
	private String currentComponent = "";

	private final java.util.Map<String, Object> globalMap = new java.util.HashMap<String, Object>();
	private final static java.util.Map<String, Object> junitGlobalMap = new java.util.HashMap<String, Object>();

	private final java.util.Map<String, Long> start_Hash = new java.util.HashMap<String, Long>();
	private final java.util.Map<String, Long> end_Hash = new java.util.HashMap<String, Long>();
	private final java.util.Map<String, Boolean> ok_Hash = new java.util.HashMap<String, Boolean>();
	public final java.util.List<String[]> globalBuffer = new java.util.ArrayList<String[]>();

	private RunStat runStat = new RunStat();

	// OSGi DataSource
	private final static String KEY_DB_DATASOURCES = "KEY_DB_DATASOURCES";

	private final static String KEY_DB_DATASOURCES_RAW = "KEY_DB_DATASOURCES_RAW";

	public void setDataSources(java.util.Map<String, javax.sql.DataSource> dataSources) {
		java.util.Map<String, routines.system.TalendDataSource> talendDataSources = new java.util.HashMap<String, routines.system.TalendDataSource>();
		for (java.util.Map.Entry<String, javax.sql.DataSource> dataSourceEntry : dataSources.entrySet()) {
			talendDataSources.put(dataSourceEntry.getKey(),
					new routines.system.TalendDataSource(dataSourceEntry.getValue()));
		}
		globalMap.put(KEY_DB_DATASOURCES, talendDataSources);
		globalMap.put(KEY_DB_DATASOURCES_RAW, new java.util.HashMap<String, javax.sql.DataSource>(dataSources));
	}

	public void setDataSourceReferences(List serviceReferences) throws Exception {

		java.util.Map<String, routines.system.TalendDataSource> talendDataSources = new java.util.HashMap<String, routines.system.TalendDataSource>();
		java.util.Map<String, javax.sql.DataSource> dataSources = new java.util.HashMap<String, javax.sql.DataSource>();

		for (java.util.Map.Entry<String, javax.sql.DataSource> entry : BundleUtils
				.getServices(serviceReferences, javax.sql.DataSource.class).entrySet()) {
			dataSources.put(entry.getKey(), entry.getValue());
			talendDataSources.put(entry.getKey(), new routines.system.TalendDataSource(entry.getValue()));
		}

		globalMap.put(KEY_DB_DATASOURCES, talendDataSources);
		globalMap.put(KEY_DB_DATASOURCES_RAW, new java.util.HashMap<String, javax.sql.DataSource>(dataSources));
	}

	private final java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
	private final java.io.PrintStream errorMessagePS = new java.io.PrintStream(new java.io.BufferedOutputStream(baos));

	public String getExceptionStackTrace() {
		if ("failure".equals(this.getStatus())) {
			errorMessagePS.flush();
			return baos.toString();
		}
		return null;
	}

	private Exception exception;

	public Exception getException() {
		if ("failure".equals(this.getStatus())) {
			return this.exception;
		}
		return null;
	}

	private class TalendException extends Exception {

		private static final long serialVersionUID = 1L;

		private java.util.Map<String, Object> globalMap = null;
		private Exception e = null;
		private String currentComponent = null;
		private String virtualComponentName = null;

		public void setVirtualComponentName(String virtualComponentName) {
			this.virtualComponentName = virtualComponentName;
		}

		private TalendException(Exception e, String errorComponent, final java.util.Map<String, Object> globalMap) {
			this.currentComponent = errorComponent;
			this.globalMap = globalMap;
			this.e = e;
		}

		public Exception getException() {
			return this.e;
		}

		public String getCurrentComponent() {
			return this.currentComponent;
		}

		public String getExceptionCauseMessage(Exception e) {
			Throwable cause = e;
			String message = null;
			int i = 10;
			while (null != cause && 0 < i--) {
				message = cause.getMessage();
				if (null == message) {
					cause = cause.getCause();
				} else {
					break;
				}
			}
			if (null == message) {
				message = e.getClass().getName();
			}
			return message;
		}

		@Override
		public void printStackTrace() {
			if (!(e instanceof TalendException || e instanceof TDieException)) {
				if (virtualComponentName != null && currentComponent.indexOf(virtualComponentName + "_") == 0) {
					globalMap.put(virtualComponentName + "_ERROR_MESSAGE", getExceptionCauseMessage(e));
				}
				globalMap.put(currentComponent + "_ERROR_MESSAGE", getExceptionCauseMessage(e));
				System.err.println("Exception in component " + currentComponent + " (" + jobName + ")");
			}
			if (!(e instanceof TDieException)) {
				if (e instanceof TalendException) {
					e.printStackTrace();
				} else {
					e.printStackTrace();
					e.printStackTrace(errorMessagePS);
					Copy_of_Fact_performance.this.exception = e;
				}
			}
			if (!(e instanceof TalendException)) {
				try {
					for (java.lang.reflect.Method m : this.getClass().getEnclosingClass().getMethods()) {
						if (m.getName().compareTo(currentComponent + "_error") == 0) {
							m.invoke(Copy_of_Fact_performance.this, new Object[] { e, currentComponent, globalMap });
							break;
						}
					}

					if (!(e instanceof TDieException)) {
					}
				} catch (Exception e) {
					this.e.printStackTrace();
				}
			}
		}
	}

	public void tDBInput_1_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_1_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tJavaRow_1_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_1_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tMap_2_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap)
			throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_9_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tDBOutput_1_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_9_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tDBInput_2_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_9_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tDBInput_3_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_3_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tJavaRow_6_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_3_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tDBInput_4_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_9_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tDBInput_5_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_5_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tJavaRow_3_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_5_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tDBInput_6_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_9_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tDBInput_7_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_7_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tJavaRow_8_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_7_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tDBInput_8_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_9_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tDBInput_9_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_9_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tMap_1_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap)
			throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_9_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tUnite_1_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_9_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tJavaRow_10_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_9_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tDBInput_11_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_9_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tMap_3_error(Exception exception, String errorComponent, final java.util.Map<String, Object> globalMap)
			throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_9_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tDBInput_12_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_12_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tJavaRow_9_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_12_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tDBInput_13_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_13_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tJavaRow_2_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_13_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tDBInput_14_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_14_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tJavaRow_5_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_14_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tDBInput_15_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_9_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tDBInput_16_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_9_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tDBInput_17_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_17_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tJavaRow_7_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_17_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tLogRow_2_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_17_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tAdvancedHash_row21_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_1_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tAdvancedHash_row18_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_9_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tAdvancedHash_row9_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_3_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tAdvancedHash_row23_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_9_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tAdvancedHash_row22_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_5_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tAdvancedHash_row26_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_9_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tAdvancedHash_row19_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_7_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tAdvancedHash_row24_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_9_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tAdvancedHash_row25_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_12_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tAdvancedHash_row20_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_13_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tAdvancedHash_row12_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_14_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tAdvancedHash_row16_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_9_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tAdvancedHash_row27_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_9_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tAdvancedHash_row30_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_17_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tSortRow_1_SortOut_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		tSortRow_1_SortIn_error(exception, errorComponent, globalMap);

	}

	public void tSortRow_1_SortIn_error(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		end_Hash.put(errorComponent, System.currentTimeMillis());

		status = "failure";

		tDBInput_1_onSubJobError(exception, errorComponent, globalMap);
	}

	public void tDBInput_1_onSubJobError(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		resumeUtil.addLog("SYSTEM_LOG", "NODE:" + errorComponent, "", Thread.currentThread().getId() + "", "FATAL", "",
				exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception), "");

	}

	public void tDBInput_3_onSubJobError(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		resumeUtil.addLog("SYSTEM_LOG", "NODE:" + errorComponent, "", Thread.currentThread().getId() + "", "FATAL", "",
				exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception), "");

	}

	public void tDBInput_5_onSubJobError(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		resumeUtil.addLog("SYSTEM_LOG", "NODE:" + errorComponent, "", Thread.currentThread().getId() + "", "FATAL", "",
				exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception), "");

	}

	public void tDBInput_7_onSubJobError(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		resumeUtil.addLog("SYSTEM_LOG", "NODE:" + errorComponent, "", Thread.currentThread().getId() + "", "FATAL", "",
				exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception), "");

	}

	public void tDBInput_9_onSubJobError(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		resumeUtil.addLog("SYSTEM_LOG", "NODE:" + errorComponent, "", Thread.currentThread().getId() + "", "FATAL", "",
				exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception), "");

	}

	public void tDBInput_12_onSubJobError(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		resumeUtil.addLog("SYSTEM_LOG", "NODE:" + errorComponent, "", Thread.currentThread().getId() + "", "FATAL", "",
				exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception), "");

	}

	public void tDBInput_13_onSubJobError(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		resumeUtil.addLog("SYSTEM_LOG", "NODE:" + errorComponent, "", Thread.currentThread().getId() + "", "FATAL", "",
				exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception), "");

	}

	public void tDBInput_14_onSubJobError(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		resumeUtil.addLog("SYSTEM_LOG", "NODE:" + errorComponent, "", Thread.currentThread().getId() + "", "FATAL", "",
				exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception), "");

	}

	public void tDBInput_17_onSubJobError(Exception exception, String errorComponent,
			final java.util.Map<String, Object> globalMap) throws TalendException {

		resumeUtil.addLog("SYSTEM_LOG", "NODE:" + errorComponent, "", Thread.currentThread().getId() + "", "FATAL", "",
				exception.getMessage(), ResumeUtil.getExceptionStackTrace(exception), "");

	}

	public static class row21Struct implements routines.system.IPersistableComparableLookupRow<row21Struct> {
		final static byte[] commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		static byte[] commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		protected static final int DEFAULT_HASHCODE = 1;
		protected static final int PRIME = 31;
		protected int hashCode = DEFAULT_HASHCODE;
		public boolean hashCodeDirty = true;

		public String loopKey;

		public int id;

		public int getId() {
			return this.id;
		}

		public String joueur;

		public String getJoueur() {
			return this.joueur;
		}

		public Integer annee;

		public Integer getAnnee() {
			return this.annee;
		}

		public Integer matchs_joues;

		public Integer getMatchs_joues() {
			return this.matchs_joues;
		}

		public Integer victoires;

		public Integer getVictoires() {
			return this.victoires;
		}

		public Integer classement_mondial;

		public Integer getClassement_mondial() {
			return this.classement_mondial;
		}

		public String source;

		public String getSource() {
			return this.source;
		}

		@Override
		public int hashCode() {
			if (this.hashCodeDirty) {
				final int prime = PRIME;
				int result = DEFAULT_HASHCODE;

				result = prime * result + ((this.joueur == null) ? 0 : this.joueur.hashCode());

				this.hashCode = result;
				this.hashCodeDirty = false;
			}
			return this.hashCode;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			final row21Struct other = (row21Struct) obj;

			if (this.joueur == null) {
				if (other.joueur != null)
					return false;

			} else if (!this.joueur.equals(other.joueur))

				return false;

			return true;
		}

		public void copyDataTo(row21Struct other) {

			other.id = this.id;
			other.joueur = this.joueur;
			other.annee = this.annee;
			other.matchs_joues = this.matchs_joues;
			other.victoires = this.victoires;
			other.classement_mondial = this.classement_mondial;
			other.source = this.source;

		}

		public void copyKeysDataTo(row21Struct other) {

			other.joueur = this.joueur;

		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private Integer readInteger(DataInputStream dis, ObjectInputStream ois) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(DataInputStream dis, org.jboss.marshalling.Unmarshaller unmarshaller)
				throws IOException {
			Integer intReturn;
			int length = 0;
			length = unmarshaller.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = unmarshaller.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, DataOutputStream dos, ObjectOutputStream oos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, DataOutputStream dos, org.jboss.marshalling.Marshaller marshaller)
				throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		private String readString(DataInputStream dis, ObjectInputStream ois) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				byte[] byteArray = new byte[length];
				dis.read(byteArray);
				strReturn = new String(byteArray, utf8Charset);
			}
			return strReturn;
		}

		private String readString(DataInputStream dis, org.jboss.marshalling.Unmarshaller unmarshaller)
				throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				byte[] byteArray = new byte[length];
				unmarshaller.read(byteArray);
				strReturn = new String(byteArray, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, DataOutputStream dos, org.jboss.marshalling.Marshaller marshaller)
				throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private void writeString(String str, DataOutputStream dos, ObjectOutputStream oos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		public void readKeysData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.joueur = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readKeysData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.joueur = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeKeysData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.joueur, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeKeysData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.joueur, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		/**
		 * Fill Values data by reading ObjectInputStream.
		 */
		public void readValuesData(DataInputStream dis, ObjectInputStream ois) {
			try {

				int length = 0;

				this.id = dis.readInt();

				this.annee = readInteger(dis, ois);

				this.matchs_joues = readInteger(dis, ois);

				this.victoires = readInteger(dis, ois);

				this.classement_mondial = readInteger(dis, ois);

				this.source = readString(dis, ois);

			} catch (IOException e) {
				throw new RuntimeException(e);

			}

		}

		public void readValuesData(DataInputStream dis, org.jboss.marshalling.Unmarshaller objectIn) {
			try {
				int length = 0;

				this.id = objectIn.readInt();

				this.annee = readInteger(dis, objectIn);

				this.matchs_joues = readInteger(dis, objectIn);

				this.victoires = readInteger(dis, objectIn);

				this.classement_mondial = readInteger(dis, objectIn);

				this.source = readString(dis, objectIn);

			} catch (IOException e) {
				throw new RuntimeException(e);

			}

		}

		/**
		 * Return a byte array which represents Values data.
		 */
		public void writeValuesData(DataOutputStream dos, ObjectOutputStream oos) {
			try {

				dos.writeInt(this.id);

				writeInteger(this.annee, dos, oos);

				writeInteger(this.matchs_joues, dos, oos);

				writeInteger(this.victoires, dos, oos);

				writeInteger(this.classement_mondial, dos, oos);

				writeString(this.source, dos, oos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeValuesData(DataOutputStream dos, org.jboss.marshalling.Marshaller objectOut) {
			try {

				objectOut.writeInt(this.id);

				writeInteger(this.annee, dos, objectOut);

				writeInteger(this.matchs_joues, dos, objectOut);

				writeInteger(this.victoires, dos, objectOut);

				writeInteger(this.classement_mondial, dos, objectOut);

				writeString(this.source, dos, objectOut);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}

		public boolean supportMarshaller() {
			return true;
		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("id=" + String.valueOf(id));
			sb.append(",joueur=" + joueur);
			sb.append(",annee=" + String.valueOf(annee));
			sb.append(",matchs_joues=" + String.valueOf(matchs_joues));
			sb.append(",victoires=" + String.valueOf(victoires));
			sb.append(",classement_mondial=" + String.valueOf(classement_mondial));
			sb.append(",source=" + source);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row21Struct other) {

			int returnValue = -1;

			returnValue = checkNullsAndCompare(this.joueur, other.joueur);
			if (returnValue != 0) {
				return returnValue;
			}

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class OnRowsEndStructtSortRow_1
			implements routines.system.IPersistableRow<OnRowsEndStructtSortRow_1> {
		final static byte[] commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		static byte[] commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		protected static final int DEFAULT_HASHCODE = 1;
		protected static final int PRIME = 31;
		protected int hashCode = DEFAULT_HASHCODE;
		public boolean hashCodeDirty = true;

		public String loopKey;

		public int id;

		public int getId() {
			return this.id;
		}

		public String joueur;

		public String getJoueur() {
			return this.joueur;
		}

		public Integer annee;

		public Integer getAnnee() {
			return this.annee;
		}

		public Integer matchs_joues;

		public Integer getMatchs_joues() {
			return this.matchs_joues;
		}

		public Integer victoires;

		public Integer getVictoires() {
			return this.victoires;
		}

		public Integer classement_mondial;

		public Integer getClassement_mondial() {
			return this.classement_mondial;
		}

		public String source;

		public String getSource() {
			return this.source;
		}

		@Override
		public int hashCode() {
			if (this.hashCodeDirty) {
				final int prime = PRIME;
				int result = DEFAULT_HASHCODE;

				result = prime * result + (int) this.id;

				this.hashCode = result;
				this.hashCodeDirty = false;
			}
			return this.hashCode;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			final OnRowsEndStructtSortRow_1 other = (OnRowsEndStructtSortRow_1) obj;

			if (this.id != other.id)
				return false;

			return true;
		}

		public void copyDataTo(OnRowsEndStructtSortRow_1 other) {

			other.id = this.id;
			other.joueur = this.joueur;
			other.annee = this.annee;
			other.matchs_joues = this.matchs_joues;
			other.victoires = this.victoires;
			other.classement_mondial = this.classement_mondial;
			other.source = this.source;

		}

		public void copyKeysDataTo(OnRowsEndStructtSortRow_1 other) {

			other.id = this.id;

		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private Integer readInteger(ObjectInputStream dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(org.jboss.marshalling.Unmarshaller dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, ObjectOutputStream dos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.id = dis.readInt();

					this.joueur = readString(dis);

					this.annee = readInteger(dis);

					this.matchs_joues = readInteger(dis);

					this.victoires = readInteger(dis);

					this.classement_mondial = readInteger(dis);

					this.source = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.id = dis.readInt();

					this.joueur = readString(dis);

					this.annee = readInteger(dis);

					this.matchs_joues = readInteger(dis);

					this.victoires = readInteger(dis);

					this.classement_mondial = readInteger(dis);

					this.source = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// int

				dos.writeInt(this.id);

				// String

				writeString(this.joueur, dos);

				// Integer

				writeInteger(this.annee, dos);

				// Integer

				writeInteger(this.matchs_joues, dos);

				// Integer

				writeInteger(this.victoires, dos);

				// Integer

				writeInteger(this.classement_mondial, dos);

				// String

				writeString(this.source, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// int

				dos.writeInt(this.id);

				// String

				writeString(this.joueur, dos);

				// Integer

				writeInteger(this.annee, dos);

				// Integer

				writeInteger(this.matchs_joues, dos);

				// Integer

				writeInteger(this.victoires, dos);

				// Integer

				writeInteger(this.classement_mondial, dos);

				// String

				writeString(this.source, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("id=" + String.valueOf(id));
			sb.append(",joueur=" + joueur);
			sb.append(",annee=" + String.valueOf(annee));
			sb.append(",matchs_joues=" + String.valueOf(matchs_joues));
			sb.append(",victoires=" + String.valueOf(victoires));
			sb.append(",classement_mondial=" + String.valueOf(classement_mondial));
			sb.append(",source=" + source);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(OnRowsEndStructtSortRow_1 other) {

			int returnValue = -1;

			returnValue = checkNullsAndCompare(this.id, other.id);
			if (returnValue != 0) {
				return returnValue;
			}

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class row3Struct implements routines.system.IPersistableRow<row3Struct> {
		final static byte[] commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		static byte[] commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		protected static final int DEFAULT_HASHCODE = 1;
		protected static final int PRIME = 31;
		protected int hashCode = DEFAULT_HASHCODE;
		public boolean hashCodeDirty = true;

		public String loopKey;

		public int id;

		public int getId() {
			return this.id;
		}

		public String joueur;

		public String getJoueur() {
			return this.joueur;
		}

		public Integer annee;

		public Integer getAnnee() {
			return this.annee;
		}

		public Integer matchs_joues;

		public Integer getMatchs_joues() {
			return this.matchs_joues;
		}

		public Integer victoires;

		public Integer getVictoires() {
			return this.victoires;
		}

		public Integer classement_mondial;

		public Integer getClassement_mondial() {
			return this.classement_mondial;
		}

		public String source;

		public String getSource() {
			return this.source;
		}

		@Override
		public int hashCode() {
			if (this.hashCodeDirty) {
				final int prime = PRIME;
				int result = DEFAULT_HASHCODE;

				result = prime * result + (int) this.id;

				this.hashCode = result;
				this.hashCodeDirty = false;
			}
			return this.hashCode;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			final row3Struct other = (row3Struct) obj;

			if (this.id != other.id)
				return false;

			return true;
		}

		public void copyDataTo(row3Struct other) {

			other.id = this.id;
			other.joueur = this.joueur;
			other.annee = this.annee;
			other.matchs_joues = this.matchs_joues;
			other.victoires = this.victoires;
			other.classement_mondial = this.classement_mondial;
			other.source = this.source;

		}

		public void copyKeysDataTo(row3Struct other) {

			other.id = this.id;

		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private Integer readInteger(ObjectInputStream dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(org.jboss.marshalling.Unmarshaller dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, ObjectOutputStream dos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.id = dis.readInt();

					this.joueur = readString(dis);

					this.annee = readInteger(dis);

					this.matchs_joues = readInteger(dis);

					this.victoires = readInteger(dis);

					this.classement_mondial = readInteger(dis);

					this.source = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.id = dis.readInt();

					this.joueur = readString(dis);

					this.annee = readInteger(dis);

					this.matchs_joues = readInteger(dis);

					this.victoires = readInteger(dis);

					this.classement_mondial = readInteger(dis);

					this.source = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// int

				dos.writeInt(this.id);

				// String

				writeString(this.joueur, dos);

				// Integer

				writeInteger(this.annee, dos);

				// Integer

				writeInteger(this.matchs_joues, dos);

				// Integer

				writeInteger(this.victoires, dos);

				// Integer

				writeInteger(this.classement_mondial, dos);

				// String

				writeString(this.source, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// int

				dos.writeInt(this.id);

				// String

				writeString(this.joueur, dos);

				// Integer

				writeInteger(this.annee, dos);

				// Integer

				writeInteger(this.matchs_joues, dos);

				// Integer

				writeInteger(this.victoires, dos);

				// Integer

				writeInteger(this.classement_mondial, dos);

				// String

				writeString(this.source, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("id=" + String.valueOf(id));
			sb.append(",joueur=" + joueur);
			sb.append(",annee=" + String.valueOf(annee));
			sb.append(",matchs_joues=" + String.valueOf(matchs_joues));
			sb.append(",victoires=" + String.valueOf(victoires));
			sb.append(",classement_mondial=" + String.valueOf(classement_mondial));
			sb.append(",source=" + source);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row3Struct other) {

			int returnValue = -1;

			returnValue = checkNullsAndCompare(this.id, other.id);
			if (returnValue != 0) {
				return returnValue;
			}

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class row2Struct implements routines.system.IPersistableRow<row2Struct> {
		final static byte[] commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		static byte[] commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		protected static final int DEFAULT_HASHCODE = 1;
		protected static final int PRIME = 31;
		protected int hashCode = DEFAULT_HASHCODE;
		public boolean hashCodeDirty = true;

		public String loopKey;

		public int id;

		public int getId() {
			return this.id;
		}

		public String joueur;

		public String getJoueur() {
			return this.joueur;
		}

		public Integer annee;

		public Integer getAnnee() {
			return this.annee;
		}

		public Integer matchs_joues;

		public Integer getMatchs_joues() {
			return this.matchs_joues;
		}

		public Integer victoires;

		public Integer getVictoires() {
			return this.victoires;
		}

		public Integer classement_mondial;

		public Integer getClassement_mondial() {
			return this.classement_mondial;
		}

		public String source;

		public String getSource() {
			return this.source;
		}

		@Override
		public int hashCode() {
			if (this.hashCodeDirty) {
				final int prime = PRIME;
				int result = DEFAULT_HASHCODE;

				result = prime * result + (int) this.id;

				this.hashCode = result;
				this.hashCodeDirty = false;
			}
			return this.hashCode;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			final row2Struct other = (row2Struct) obj;

			if (this.id != other.id)
				return false;

			return true;
		}

		public void copyDataTo(row2Struct other) {

			other.id = this.id;
			other.joueur = this.joueur;
			other.annee = this.annee;
			other.matchs_joues = this.matchs_joues;
			other.victoires = this.victoires;
			other.classement_mondial = this.classement_mondial;
			other.source = this.source;

		}

		public void copyKeysDataTo(row2Struct other) {

			other.id = this.id;

		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private Integer readInteger(ObjectInputStream dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(org.jboss.marshalling.Unmarshaller dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, ObjectOutputStream dos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.id = dis.readInt();

					this.joueur = readString(dis);

					this.annee = readInteger(dis);

					this.matchs_joues = readInteger(dis);

					this.victoires = readInteger(dis);

					this.classement_mondial = readInteger(dis);

					this.source = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.id = dis.readInt();

					this.joueur = readString(dis);

					this.annee = readInteger(dis);

					this.matchs_joues = readInteger(dis);

					this.victoires = readInteger(dis);

					this.classement_mondial = readInteger(dis);

					this.source = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// int

				dos.writeInt(this.id);

				// String

				writeString(this.joueur, dos);

				// Integer

				writeInteger(this.annee, dos);

				// Integer

				writeInteger(this.matchs_joues, dos);

				// Integer

				writeInteger(this.victoires, dos);

				// Integer

				writeInteger(this.classement_mondial, dos);

				// String

				writeString(this.source, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// int

				dos.writeInt(this.id);

				// String

				writeString(this.joueur, dos);

				// Integer

				writeInteger(this.annee, dos);

				// Integer

				writeInteger(this.matchs_joues, dos);

				// Integer

				writeInteger(this.victoires, dos);

				// Integer

				writeInteger(this.classement_mondial, dos);

				// String

				writeString(this.source, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("id=" + String.valueOf(id));
			sb.append(",joueur=" + joueur);
			sb.append(",annee=" + String.valueOf(annee));
			sb.append(",matchs_joues=" + String.valueOf(matchs_joues));
			sb.append(",victoires=" + String.valueOf(victoires));
			sb.append(",classement_mondial=" + String.valueOf(classement_mondial));
			sb.append(",source=" + source);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row2Struct other) {

			int returnValue = -1;

			returnValue = checkNullsAndCompare(this.id, other.id);
			if (returnValue != 0) {
				return returnValue;
			}

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public void tDBInput_1Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tDBInput_1_SUBPROCESS_STATE", 0);

		final boolean execStat = this.execStat;
		String currentVirtualComponent = null;

		String iterateId = "";

		String currentComponent = "";
		java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

		try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { // start the resume
				globalResumeTicket = true;

				row2Struct row2 = new row2Struct();
				row3Struct row3 = new row3Struct();
				row21Struct row21 = new row21Struct();

				/**
				 * [tSortRow_1_SortOut begin ] start
				 */

				ok_Hash.put("tSortRow_1_SortOut", false);
				start_Hash.put("tSortRow_1_SortOut", System.currentTimeMillis());

				currentVirtualComponent = "tSortRow_1";

				currentComponent = "tSortRow_1_SortOut";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row3");
				}

				int tos_count_tSortRow_1_SortOut = 0;

				class Comparablerow3Struct extends row3Struct implements Comparable<Comparablerow3Struct> {

					public int compareTo(Comparablerow3Struct other) {

						if (this.matchs_joues == null && other.matchs_joues != null) {
							return 1;

						} else if (this.matchs_joues != null && other.matchs_joues == null) {
							return -1;

						} else if (this.matchs_joues != null && other.matchs_joues != null) {
							if (!this.matchs_joues.equals(other.matchs_joues)) {
								return other.matchs_joues.compareTo(this.matchs_joues);
							}
						}
						if (this.id != other.id) {

							return this.id > other.id ? 1 : -1;

						}
						return 0;
					}
				}

				java.util.List<Comparablerow3Struct> list_tSortRow_1_SortOut = new java.util.ArrayList<Comparablerow3Struct>();

				/**
				 * [tSortRow_1_SortOut begin ] stop
				 */

				/**
				 * [tJavaRow_1 begin ] start
				 */

				ok_Hash.put("tJavaRow_1", false);
				start_Hash.put("tJavaRow_1", System.currentTimeMillis());

				currentComponent = "tJavaRow_1";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row2");
				}

				int tos_count_tJavaRow_1 = 0;

				int nb_line_tJavaRow_1 = 0;

				/**
				 * [tJavaRow_1 begin ] stop
				 */

				/**
				 * [tDBInput_1 begin ] start
				 */

				ok_Hash.put("tDBInput_1", false);
				start_Hash.put("tDBInput_1", System.currentTimeMillis());

				currentComponent = "tDBInput_1";

				int tos_count_tDBInput_1 = 0;

				java.util.Calendar calendar_tDBInput_1 = java.util.Calendar.getInstance();
				calendar_tDBInput_1.set(0, 0, 0, 0, 0, 0);
				java.util.Date year0_tDBInput_1 = calendar_tDBInput_1.getTime();
				int nb_line_tDBInput_1 = 0;
				java.sql.Connection conn_tDBInput_1 = null;
				String driverClass_tDBInput_1 = "com.mysql.cj.jdbc.Driver";
				java.lang.Class jdbcclazz_tDBInput_1 = java.lang.Class.forName(driverClass_tDBInput_1);
				String dbUser_tDBInput_1 = "root";

				final String decryptedPassword_tDBInput_1 = routines.system.PasswordEncryptUtil
						.decryptPassword("enc:routine.encryption.key.v1:gmCdWRm1K5llfZOKIYq8i+TIrhB2rmTbJFMlyw==");

				String dbPwd_tDBInput_1 = decryptedPassword_tDBInput_1;

				String properties_tDBInput_1 = "noDatetimeStringSync=true&enabledTLSProtocols=TLSv1.2,TLSv1.1,TLSv1";
				if (properties_tDBInput_1 == null || properties_tDBInput_1.trim().length() == 0) {
					properties_tDBInput_1 = "";
				}
				String url_tDBInput_1 = "jdbc:mysql://" + "localhost" + ":" + "4306" + "/" + "DB_PADEL" + "?"
						+ properties_tDBInput_1;

				conn_tDBInput_1 = java.sql.DriverManager.getConnection(url_tDBInput_1, dbUser_tDBInput_1,
						dbPwd_tDBInput_1);

				java.sql.Statement stmt_tDBInput_1 = conn_tDBInput_1.createStatement();

				String dbquery_tDBInput_1 = "SELECT \n  `padel_performance`.`id`, \n  `padel_performance`.`joueur`, \n  `padel_performance`.`annee`, \n  `padel_performa"
						+ "nce`.`matchs_joues`, \n  `padel_performance`.`victoires`, \n  `padel_performance`.`classement_mondial`, \n  `padel_performa"
						+ "nce`.`source`\nFROM `padel_performance`";

				globalMap.put("tDBInput_1_QUERY", dbquery_tDBInput_1);
				java.sql.ResultSet rs_tDBInput_1 = null;

				try {
					rs_tDBInput_1 = stmt_tDBInput_1.executeQuery(dbquery_tDBInput_1);
					java.sql.ResultSetMetaData rsmd_tDBInput_1 = rs_tDBInput_1.getMetaData();
					int colQtyInRs_tDBInput_1 = rsmd_tDBInput_1.getColumnCount();

					String tmpContent_tDBInput_1 = null;

					while (rs_tDBInput_1.next()) {
						nb_line_tDBInput_1++;

						if (colQtyInRs_tDBInput_1 < 1) {
							row2.id = 0;
						} else {

							row2.id = rs_tDBInput_1.getInt(1);
							if (rs_tDBInput_1.wasNull()) {
								throw new RuntimeException("Null value in non-Nullable column");
							}
						}
						if (colQtyInRs_tDBInput_1 < 2) {
							row2.joueur = null;
						} else {

							row2.joueur = routines.system.JDBCUtil.getString(rs_tDBInput_1, 2, false);
						}
						if (colQtyInRs_tDBInput_1 < 3) {
							row2.annee = null;
						} else {

							row2.annee = rs_tDBInput_1.getInt(3);
							if (rs_tDBInput_1.wasNull()) {
								row2.annee = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 4) {
							row2.matchs_joues = null;
						} else {

							row2.matchs_joues = rs_tDBInput_1.getInt(4);
							if (rs_tDBInput_1.wasNull()) {
								row2.matchs_joues = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 5) {
							row2.victoires = null;
						} else {

							row2.victoires = rs_tDBInput_1.getInt(5);
							if (rs_tDBInput_1.wasNull()) {
								row2.victoires = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 6) {
							row2.classement_mondial = null;
						} else {

							row2.classement_mondial = rs_tDBInput_1.getInt(6);
							if (rs_tDBInput_1.wasNull()) {
								row2.classement_mondial = null;
							}
						}
						if (colQtyInRs_tDBInput_1 < 7) {
							row2.source = null;
						} else {

							row2.source = routines.system.JDBCUtil.getString(rs_tDBInput_1, 7, false);
						}

						/**
						 * [tDBInput_1 begin ] stop
						 */

						/**
						 * [tDBInput_1 main ] start
						 */

						currentComponent = "tDBInput_1";

						tos_count_tDBInput_1++;

						/**
						 * [tDBInput_1 main ] stop
						 */

						/**
						 * [tDBInput_1 process_data_begin ] start
						 */

						currentComponent = "tDBInput_1";

						/**
						 * [tDBInput_1 process_data_begin ] stop
						 */

						/**
						 * [tJavaRow_1 main ] start
						 */

						currentComponent = "tJavaRow_1";

						if (execStat) {
							runStat.updateStatOnConnection(iterateId, 1, 1

									, "row2"

							);
						}

// Vérifie si la colonne "joueur" n'est pas null
						if (row2.joueur != null) {
							// Supprime les accents et met le nom en majuscules
							String cleanName = Normalizer.normalize(row2.joueur, Normalizer.Form.NFD)
									.replaceAll("\\p{M}", ""); // supprime les accents
							row3.joueur = cleanName.toUpperCase();
						} else {
							row3.joueur = null;
						}

// Copie les autres colonnes sans modifier
						row3.id = row2.id;
						row3.annee = row2.annee;
						row3.matchs_joues = row2.matchs_joues;
						row3.victoires = row2.victoires;
						row3.classement_mondial = row2.classement_mondial;
						row3.source = row2.source;
						nb_line_tJavaRow_1++;

						tos_count_tJavaRow_1++;

						/**
						 * [tJavaRow_1 main ] stop
						 */

						/**
						 * [tJavaRow_1 process_data_begin ] start
						 */

						currentComponent = "tJavaRow_1";

						/**
						 * [tJavaRow_1 process_data_begin ] stop
						 */

						/**
						 * [tSortRow_1_SortOut main ] start
						 */

						currentVirtualComponent = "tSortRow_1";

						currentComponent = "tSortRow_1_SortOut";

						if (execStat) {
							runStat.updateStatOnConnection(iterateId, 1, 1

									, "row3"

							);
						}

						Comparablerow3Struct arrayRowtSortRow_1_SortOut = new Comparablerow3Struct();

						arrayRowtSortRow_1_SortOut.id = row3.id;
						arrayRowtSortRow_1_SortOut.joueur = row3.joueur;
						arrayRowtSortRow_1_SortOut.annee = row3.annee;
						arrayRowtSortRow_1_SortOut.matchs_joues = row3.matchs_joues;
						arrayRowtSortRow_1_SortOut.victoires = row3.victoires;
						arrayRowtSortRow_1_SortOut.classement_mondial = row3.classement_mondial;
						arrayRowtSortRow_1_SortOut.source = row3.source;
						list_tSortRow_1_SortOut.add(arrayRowtSortRow_1_SortOut);

						tos_count_tSortRow_1_SortOut++;

						/**
						 * [tSortRow_1_SortOut main ] stop
						 */

						/**
						 * [tSortRow_1_SortOut process_data_begin ] start
						 */

						currentVirtualComponent = "tSortRow_1";

						currentComponent = "tSortRow_1_SortOut";

						/**
						 * [tSortRow_1_SortOut process_data_begin ] stop
						 */

						/**
						 * [tSortRow_1_SortOut process_data_end ] start
						 */

						currentVirtualComponent = "tSortRow_1";

						currentComponent = "tSortRow_1_SortOut";

						/**
						 * [tSortRow_1_SortOut process_data_end ] stop
						 */

						/**
						 * [tJavaRow_1 process_data_end ] start
						 */

						currentComponent = "tJavaRow_1";

						/**
						 * [tJavaRow_1 process_data_end ] stop
						 */

						/**
						 * [tDBInput_1 process_data_end ] start
						 */

						currentComponent = "tDBInput_1";

						/**
						 * [tDBInput_1 process_data_end ] stop
						 */

						/**
						 * [tDBInput_1 end ] start
						 */

						currentComponent = "tDBInput_1";

					}
				} finally {
					if (rs_tDBInput_1 != null) {
						rs_tDBInput_1.close();
					}
					if (stmt_tDBInput_1 != null) {
						stmt_tDBInput_1.close();
					}
					if (conn_tDBInput_1 != null && !conn_tDBInput_1.isClosed()) {

						conn_tDBInput_1.close();

						if ("com.mysql.cj.jdbc.Driver".equals((String) globalMap.get("driverClass_"))
								&& routines.system.BundleUtils.inOSGi()) {
							Class.forName("com.mysql.cj.jdbc.AbandonedConnectionCleanupThread")
									.getMethod("checkedShutdown").invoke(null, (Object[]) null);
						}

					}

				}

				globalMap.put("tDBInput_1_NB_LINE", nb_line_tDBInput_1);

				ok_Hash.put("tDBInput_1", true);
				end_Hash.put("tDBInput_1", System.currentTimeMillis());

				/**
				 * [tDBInput_1 end ] stop
				 */

				/**
				 * [tJavaRow_1 end ] start
				 */

				currentComponent = "tJavaRow_1";

				globalMap.put("tJavaRow_1_NB_LINE", nb_line_tJavaRow_1);
				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row2");
				}

				ok_Hash.put("tJavaRow_1", true);
				end_Hash.put("tJavaRow_1", System.currentTimeMillis());

				/**
				 * [tJavaRow_1 end ] stop
				 */

				/**
				 * [tSortRow_1_SortOut end ] start
				 */

				currentVirtualComponent = "tSortRow_1";

				currentComponent = "tSortRow_1_SortOut";

				row3Struct[] array_tSortRow_1_SortOut = list_tSortRow_1_SortOut.toArray(new Comparablerow3Struct[0]);

				java.util.Arrays.sort(array_tSortRow_1_SortOut);

				globalMap.put("tSortRow_1", array_tSortRow_1_SortOut);

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row3");
				}

				ok_Hash.put("tSortRow_1_SortOut", true);
				end_Hash.put("tSortRow_1_SortOut", System.currentTimeMillis());

				/**
				 * [tSortRow_1_SortOut end ] stop
				 */

				/**
				 * [tAdvancedHash_row21 begin ] start
				 */

				ok_Hash.put("tAdvancedHash_row21", false);
				start_Hash.put("tAdvancedHash_row21", System.currentTimeMillis());

				currentComponent = "tAdvancedHash_row21";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row21");
				}

				int tos_count_tAdvancedHash_row21 = 0;

				// connection name:row21
				// source node:tSortRow_1_SortIn - inputs:(OnRowsEnd) outputs:(row21,row21) |
				// target node:tAdvancedHash_row21 - inputs:(row21) outputs:()
				// linked node: tMap_2 -
				// inputs:(row21,row18,row9,row23,row22,row26,row19,row24,row6,row25,row20,row12,row16,row27,row30)
				// outputs:(out3)

				org.talend.designer.components.lookup.common.ICommonLookup.MATCHING_MODE matchingModeEnum_row21 = org.talend.designer.components.lookup.common.ICommonLookup.MATCHING_MODE.FIRST_MATCH;

				org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row21Struct> tHash_Lookup_row21 = org.talend.designer.components.lookup.memory.AdvancedMemoryLookup
						.<row21Struct>getLookup(matchingModeEnum_row21);

				globalMap.put("tHash_Lookup_row21", tHash_Lookup_row21);

				/**
				 * [tAdvancedHash_row21 begin ] stop
				 */

				/**
				 * [tSortRow_1_SortIn begin ] start
				 */

				ok_Hash.put("tSortRow_1_SortIn", false);
				start_Hash.put("tSortRow_1_SortIn", System.currentTimeMillis());

				currentVirtualComponent = "tSortRow_1";

				currentComponent = "tSortRow_1_SortIn";

				int tos_count_tSortRow_1_SortIn = 0;

				row3Struct[] array_tSortRow_1_SortIn = (row3Struct[]) globalMap.remove("tSortRow_1");

				int nb_line_tSortRow_1_SortIn = 0;

				row3Struct current_tSortRow_1_SortIn = null;

				for (int i_tSortRow_1_SortIn = 0; i_tSortRow_1_SortIn < array_tSortRow_1_SortIn.length; i_tSortRow_1_SortIn++) {
					current_tSortRow_1_SortIn = array_tSortRow_1_SortIn[i_tSortRow_1_SortIn];
					row21.id = current_tSortRow_1_SortIn.id;
					row21.joueur = current_tSortRow_1_SortIn.joueur;
					row21.annee = current_tSortRow_1_SortIn.annee;
					row21.matchs_joues = current_tSortRow_1_SortIn.matchs_joues;
					row21.victoires = current_tSortRow_1_SortIn.victoires;
					row21.classement_mondial = current_tSortRow_1_SortIn.classement_mondial;
					row21.source = current_tSortRow_1_SortIn.source;
					// increase number of line sorted
					nb_line_tSortRow_1_SortIn++;

					/**
					 * [tSortRow_1_SortIn begin ] stop
					 */

					/**
					 * [tSortRow_1_SortIn main ] start
					 */

					currentVirtualComponent = "tSortRow_1";

					currentComponent = "tSortRow_1_SortIn";

					tos_count_tSortRow_1_SortIn++;

					/**
					 * [tSortRow_1_SortIn main ] stop
					 */

					/**
					 * [tSortRow_1_SortIn process_data_begin ] start
					 */

					currentVirtualComponent = "tSortRow_1";

					currentComponent = "tSortRow_1_SortIn";

					/**
					 * [tSortRow_1_SortIn process_data_begin ] stop
					 */

					/**
					 * [tAdvancedHash_row21 main ] start
					 */

					currentComponent = "tAdvancedHash_row21";

					if (execStat) {
						runStat.updateStatOnConnection(iterateId, 1, 1

								, "row21"

						);
					}

					row21Struct row21_HashRow = new row21Struct();

					row21_HashRow.id = row21.id;

					row21_HashRow.joueur = row21.joueur;

					row21_HashRow.annee = row21.annee;

					row21_HashRow.matchs_joues = row21.matchs_joues;

					row21_HashRow.victoires = row21.victoires;

					row21_HashRow.classement_mondial = row21.classement_mondial;

					row21_HashRow.source = row21.source;

					tHash_Lookup_row21.put(row21_HashRow);

					tos_count_tAdvancedHash_row21++;

					/**
					 * [tAdvancedHash_row21 main ] stop
					 */

					/**
					 * [tAdvancedHash_row21 process_data_begin ] start
					 */

					currentComponent = "tAdvancedHash_row21";

					/**
					 * [tAdvancedHash_row21 process_data_begin ] stop
					 */

					/**
					 * [tAdvancedHash_row21 process_data_end ] start
					 */

					currentComponent = "tAdvancedHash_row21";

					/**
					 * [tAdvancedHash_row21 process_data_end ] stop
					 */

					/**
					 * [tSortRow_1_SortIn process_data_end ] start
					 */

					currentVirtualComponent = "tSortRow_1";

					currentComponent = "tSortRow_1_SortIn";

					/**
					 * [tSortRow_1_SortIn process_data_end ] stop
					 */

					/**
					 * [tSortRow_1_SortIn end ] start
					 */

					currentVirtualComponent = "tSortRow_1";

					currentComponent = "tSortRow_1_SortIn";

				}

				globalMap.put("tSortRow_1_SortIn_NB_LINE", nb_line_tSortRow_1_SortIn);

				ok_Hash.put("tSortRow_1_SortIn", true);
				end_Hash.put("tSortRow_1_SortIn", System.currentTimeMillis());

				/**
				 * [tSortRow_1_SortIn end ] stop
				 */

				/**
				 * [tAdvancedHash_row21 end ] start
				 */

				currentComponent = "tAdvancedHash_row21";

				tHash_Lookup_row21.endPut();

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row21");
				}

				ok_Hash.put("tAdvancedHash_row21", true);
				end_Hash.put("tAdvancedHash_row21", System.currentTimeMillis());

				/**
				 * [tAdvancedHash_row21 end ] stop
				 */

			} // end the resume

		} catch (java.lang.Exception e) {

			TalendException te = new TalendException(e, currentComponent, globalMap);

			te.setVirtualComponentName(currentVirtualComponent);

			throw te;
		} catch (java.lang.Error error) {

			runStat.stopThreadStat();

			throw error;
		} finally {

			// free memory for "tSortRow_1_SortIn"
			globalMap.remove("tSortRow_1");

			try {

				/**
				 * [tDBInput_1 finally ] start
				 */

				currentComponent = "tDBInput_1";

				/**
				 * [tDBInput_1 finally ] stop
				 */

				/**
				 * [tJavaRow_1 finally ] start
				 */

				currentComponent = "tJavaRow_1";

				/**
				 * [tJavaRow_1 finally ] stop
				 */

				/**
				 * [tSortRow_1_SortOut finally ] start
				 */

				currentVirtualComponent = "tSortRow_1";

				currentComponent = "tSortRow_1_SortOut";

				/**
				 * [tSortRow_1_SortOut finally ] stop
				 */

				/**
				 * [tSortRow_1_SortIn finally ] start
				 */

				currentVirtualComponent = "tSortRow_1";

				currentComponent = "tSortRow_1_SortIn";

				/**
				 * [tSortRow_1_SortIn finally ] stop
				 */

				/**
				 * [tAdvancedHash_row21 finally ] start
				 */

				currentComponent = "tAdvancedHash_row21";

				/**
				 * [tAdvancedHash_row21 finally ] stop
				 */

			} catch (java.lang.Exception e) {
				// ignore
			} catch (java.lang.Error error) {
				// ignore
			}
			resourceMap = null;
		}

		globalMap.put("tDBInput_1_SUBPROCESS_STATE", 1);
	}

	public static class row18Struct implements routines.system.IPersistableComparableLookupRow<row18Struct> {
		final static byte[] commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		static byte[] commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		protected static final int DEFAULT_HASHCODE = 1;
		protected static final int PRIME = 31;
		protected int hashCode = DEFAULT_HASHCODE;
		public boolean hashCodeDirty = true;

		public String loopKey;

		public int id_cost;

		public int getId_cost() {
			return this.id_cost;
		}

		public String category;

		public String getCategory() {
			return this.category;
		}

		public String source_prize;

		public String getSource_prize() {
			return this.source_prize;
		}

		public String source_cost;

		public String getSource_cost() {
			return this.source_cost;
		}

		@Override
		public int hashCode() {
			if (this.hashCodeDirty) {
				final int prime = PRIME;
				int result = DEFAULT_HASHCODE;

				result = prime * result + ((this.category == null) ? 0 : this.category.hashCode());

				this.hashCode = result;
				this.hashCodeDirty = false;
			}
			return this.hashCode;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			final row18Struct other = (row18Struct) obj;

			if (this.category == null) {
				if (other.category != null)
					return false;

			} else if (!this.category.equals(other.category))

				return false;

			return true;
		}

		public void copyDataTo(row18Struct other) {

			other.id_cost = this.id_cost;
			other.category = this.category;
			other.source_prize = this.source_prize;
			other.source_cost = this.source_cost;

		}

		public void copyKeysDataTo(row18Struct other) {

			other.category = this.category;

		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private String readString(DataInputStream dis, ObjectInputStream ois) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				byte[] byteArray = new byte[length];
				dis.read(byteArray);
				strReturn = new String(byteArray, utf8Charset);
			}
			return strReturn;
		}

		private String readString(DataInputStream dis, org.jboss.marshalling.Unmarshaller unmarshaller)
				throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				byte[] byteArray = new byte[length];
				unmarshaller.read(byteArray);
				strReturn = new String(byteArray, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, DataOutputStream dos, org.jboss.marshalling.Marshaller marshaller)
				throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private void writeString(String str, DataOutputStream dos, ObjectOutputStream oos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		public void readKeysData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.category = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readKeysData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.category = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeKeysData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.category, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeKeysData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.category, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		/**
		 * Fill Values data by reading ObjectInputStream.
		 */
		public void readValuesData(DataInputStream dis, ObjectInputStream ois) {
			try {

				int length = 0;

				this.id_cost = dis.readInt();

				this.source_prize = readString(dis, ois);

				this.source_cost = readString(dis, ois);

			} catch (IOException e) {
				throw new RuntimeException(e);

			}

		}

		public void readValuesData(DataInputStream dis, org.jboss.marshalling.Unmarshaller objectIn) {
			try {
				int length = 0;

				this.id_cost = objectIn.readInt();

				this.source_prize = readString(dis, objectIn);

				this.source_cost = readString(dis, objectIn);

			} catch (IOException e) {
				throw new RuntimeException(e);

			}

		}

		/**
		 * Return a byte array which represents Values data.
		 */
		public void writeValuesData(DataOutputStream dos, ObjectOutputStream oos) {
			try {

				dos.writeInt(this.id_cost);

				writeString(this.source_prize, dos, oos);

				writeString(this.source_cost, dos, oos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeValuesData(DataOutputStream dos, org.jboss.marshalling.Marshaller objectOut) {
			try {

				objectOut.writeInt(this.id_cost);

				writeString(this.source_prize, dos, objectOut);

				writeString(this.source_cost, dos, objectOut);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}

		public boolean supportMarshaller() {
			return true;
		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("id_cost=" + String.valueOf(id_cost));
			sb.append(",category=" + category);
			sb.append(",source_prize=" + source_prize);
			sb.append(",source_cost=" + source_cost);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row18Struct other) {

			int returnValue = -1;

			returnValue = checkNullsAndCompare(this.category, other.category);
			if (returnValue != 0) {
				return returnValue;
			}

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public void tDBInput_2Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tDBInput_2_SUBPROCESS_STATE", 0);

		final boolean execStat = this.execStat;

		String iterateId = "";

		String currentComponent = "";
		java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

		try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { // start the resume
				globalResumeTicket = true;

				row18Struct row18 = new row18Struct();

				/**
				 * [tAdvancedHash_row18 begin ] start
				 */

				ok_Hash.put("tAdvancedHash_row18", false);
				start_Hash.put("tAdvancedHash_row18", System.currentTimeMillis());

				currentComponent = "tAdvancedHash_row18";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row18");
				}

				int tos_count_tAdvancedHash_row18 = 0;

				// connection name:row18
				// source node:tDBInput_2 - inputs:(after_tDBInput_9) outputs:(row18,row18) |
				// target node:tAdvancedHash_row18 - inputs:(row18) outputs:()
				// linked node: tMap_2 -
				// inputs:(row21,row18,row9,row23,row22,row26,row19,row24,row6,row25,row20,row12,row16,row27,row30)
				// outputs:(out3)

				org.talend.designer.components.lookup.common.ICommonLookup.MATCHING_MODE matchingModeEnum_row18 = org.talend.designer.components.lookup.common.ICommonLookup.MATCHING_MODE.FIRST_MATCH;

				org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row18Struct> tHash_Lookup_row18 = org.talend.designer.components.lookup.memory.AdvancedMemoryLookup
						.<row18Struct>getLookup(matchingModeEnum_row18);

				globalMap.put("tHash_Lookup_row18", tHash_Lookup_row18);

				/**
				 * [tAdvancedHash_row18 begin ] stop
				 */

				/**
				 * [tDBInput_2 begin ] start
				 */

				ok_Hash.put("tDBInput_2", false);
				start_Hash.put("tDBInput_2", System.currentTimeMillis());

				currentComponent = "tDBInput_2";

				int tos_count_tDBInput_2 = 0;

				java.util.Calendar calendar_tDBInput_2 = java.util.Calendar.getInstance();
				calendar_tDBInput_2.set(0, 0, 0, 0, 0, 0);
				java.util.Date year0_tDBInput_2 = calendar_tDBInput_2.getTime();
				int nb_line_tDBInput_2 = 0;
				java.sql.Connection conn_tDBInput_2 = null;
				String driverClass_tDBInput_2 = "com.mysql.cj.jdbc.Driver";
				java.lang.Class jdbcclazz_tDBInput_2 = java.lang.Class.forName(driverClass_tDBInput_2);
				String dbUser_tDBInput_2 = "root";

				final String decryptedPassword_tDBInput_2 = routines.system.PasswordEncryptUtil
						.decryptPassword("enc:routine.encryption.key.v1:WZt/otFQe0CzGqzPFLdKQwudoKnsW8fg2Fqowg==");

				String dbPwd_tDBInput_2 = decryptedPassword_tDBInput_2;

				String properties_tDBInput_2 = "noDatetimeStringSync=true&enabledTLSProtocols=TLSv1.2,TLSv1.1,TLSv1";
				if (properties_tDBInput_2 == null || properties_tDBInput_2.trim().length() == 0) {
					properties_tDBInput_2 = "";
				}
				String url_tDBInput_2 = "jdbc:mysql://" + "localhost" + ":" + "4306" + "/" + "dw_padel" + "?"
						+ properties_tDBInput_2;

				conn_tDBInput_2 = java.sql.DriverManager.getConnection(url_tDBInput_2, dbUser_tDBInput_2,
						dbPwd_tDBInput_2);

				java.sql.Statement stmt_tDBInput_2 = conn_tDBInput_2.createStatement();

				String dbquery_tDBInput_2 = "SELECT \n  `dim_budget`.`id_cost`, \n  `dim_budget`.`category`, \n  `dim_budget`.`source_prize`, \n  `dim_budget`.`source_c"
						+ "ost`\nFROM `dim_budget`";

				globalMap.put("tDBInput_2_QUERY", dbquery_tDBInput_2);
				java.sql.ResultSet rs_tDBInput_2 = null;

				try {
					rs_tDBInput_2 = stmt_tDBInput_2.executeQuery(dbquery_tDBInput_2);
					java.sql.ResultSetMetaData rsmd_tDBInput_2 = rs_tDBInput_2.getMetaData();
					int colQtyInRs_tDBInput_2 = rsmd_tDBInput_2.getColumnCount();

					String tmpContent_tDBInput_2 = null;

					while (rs_tDBInput_2.next()) {
						nb_line_tDBInput_2++;

						if (colQtyInRs_tDBInput_2 < 1) {
							row18.id_cost = 0;
						} else {

							row18.id_cost = rs_tDBInput_2.getInt(1);
							if (rs_tDBInput_2.wasNull()) {
								throw new RuntimeException("Null value in non-Nullable column");
							}
						}
						if (colQtyInRs_tDBInput_2 < 2) {
							row18.category = null;
						} else {

							row18.category = routines.system.JDBCUtil.getString(rs_tDBInput_2, 2, false);
						}
						if (colQtyInRs_tDBInput_2 < 3) {
							row18.source_prize = null;
						} else {

							row18.source_prize = routines.system.JDBCUtil.getString(rs_tDBInput_2, 3, false);
						}
						if (colQtyInRs_tDBInput_2 < 4) {
							row18.source_cost = null;
						} else {

							row18.source_cost = routines.system.JDBCUtil.getString(rs_tDBInput_2, 4, false);
						}

						/**
						 * [tDBInput_2 begin ] stop
						 */

						/**
						 * [tDBInput_2 main ] start
						 */

						currentComponent = "tDBInput_2";

						tos_count_tDBInput_2++;

						/**
						 * [tDBInput_2 main ] stop
						 */

						/**
						 * [tDBInput_2 process_data_begin ] start
						 */

						currentComponent = "tDBInput_2";

						/**
						 * [tDBInput_2 process_data_begin ] stop
						 */

						/**
						 * [tAdvancedHash_row18 main ] start
						 */

						currentComponent = "tAdvancedHash_row18";

						if (execStat) {
							runStat.updateStatOnConnection(iterateId, 1, 1

									, "row18"

							);
						}

						row18Struct row18_HashRow = new row18Struct();

						row18_HashRow.id_cost = row18.id_cost;

						row18_HashRow.category = row18.category;

						row18_HashRow.source_prize = row18.source_prize;

						row18_HashRow.source_cost = row18.source_cost;

						tHash_Lookup_row18.put(row18_HashRow);

						tos_count_tAdvancedHash_row18++;

						/**
						 * [tAdvancedHash_row18 main ] stop
						 */

						/**
						 * [tAdvancedHash_row18 process_data_begin ] start
						 */

						currentComponent = "tAdvancedHash_row18";

						/**
						 * [tAdvancedHash_row18 process_data_begin ] stop
						 */

						/**
						 * [tAdvancedHash_row18 process_data_end ] start
						 */

						currentComponent = "tAdvancedHash_row18";

						/**
						 * [tAdvancedHash_row18 process_data_end ] stop
						 */

						/**
						 * [tDBInput_2 process_data_end ] start
						 */

						currentComponent = "tDBInput_2";

						/**
						 * [tDBInput_2 process_data_end ] stop
						 */

						/**
						 * [tDBInput_2 end ] start
						 */

						currentComponent = "tDBInput_2";

					}
				} finally {
					if (rs_tDBInput_2 != null) {
						rs_tDBInput_2.close();
					}
					if (stmt_tDBInput_2 != null) {
						stmt_tDBInput_2.close();
					}
					if (conn_tDBInput_2 != null && !conn_tDBInput_2.isClosed()) {

						conn_tDBInput_2.close();

						if ("com.mysql.cj.jdbc.Driver".equals((String) globalMap.get("driverClass_"))
								&& routines.system.BundleUtils.inOSGi()) {
							Class.forName("com.mysql.cj.jdbc.AbandonedConnectionCleanupThread")
									.getMethod("checkedShutdown").invoke(null, (Object[]) null);
						}

					}

				}

				globalMap.put("tDBInput_2_NB_LINE", nb_line_tDBInput_2);

				ok_Hash.put("tDBInput_2", true);
				end_Hash.put("tDBInput_2", System.currentTimeMillis());

				/**
				 * [tDBInput_2 end ] stop
				 */

				/**
				 * [tAdvancedHash_row18 end ] start
				 */

				currentComponent = "tAdvancedHash_row18";

				tHash_Lookup_row18.endPut();

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row18");
				}

				ok_Hash.put("tAdvancedHash_row18", true);
				end_Hash.put("tAdvancedHash_row18", System.currentTimeMillis());

				/**
				 * [tAdvancedHash_row18 end ] stop
				 */

			} // end the resume

		} catch (java.lang.Exception e) {

			TalendException te = new TalendException(e, currentComponent, globalMap);

			throw te;
		} catch (java.lang.Error error) {

			runStat.stopThreadStat();

			throw error;
		} finally {

			try {

				/**
				 * [tDBInput_2 finally ] start
				 */

				currentComponent = "tDBInput_2";

				/**
				 * [tDBInput_2 finally ] stop
				 */

				/**
				 * [tAdvancedHash_row18 finally ] start
				 */

				currentComponent = "tAdvancedHash_row18";

				/**
				 * [tAdvancedHash_row18 finally ] stop
				 */

			} catch (java.lang.Exception e) {
				// ignore
			} catch (java.lang.Error error) {
				// ignore
			}
			resourceMap = null;
		}

		globalMap.put("tDBInput_2_SUBPROCESS_STATE", 1);
	}

	public static class row9Struct implements routines.system.IPersistableComparableLookupRow<row9Struct> {
		final static byte[] commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		static byte[] commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		protected static final int DEFAULT_HASHCODE = 1;
		protected static final int PRIME = 31;
		protected int hashCode = DEFAULT_HASHCODE;
		public boolean hashCodeDirty = true;

		public String loopKey;

		public int ID_equipement;

		public int getID_equipement() {
			return this.ID_equipement;
		}

		public int equipement_sk;

		public int getEquipement_sk() {
			return this.equipement_sk;
		}

		public String title;

		public String getTitle() {
			return this.title;
		}

		public String handle;

		public String getHandle() {
			return this.handle;
		}

		public String vendor;

		public String getVendor() {
			return this.vendor;
		}

		public String tags;

		public String getTags() {
			return this.tags;
		}

		public String collection;

		public String getCollection() {
			return this.collection;
		}

		public String racket_type;

		public String getRacket_type() {
			return this.racket_type;
		}

		public String frame;

		public String getFrame() {
			return this.frame;
		}

		public String foam;

		public String getFoam() {
			return this.foam;
		}

		public String shape;

		public String getShape() {
			return this.shape;
		}

		public String racket_cover;

		public String getRacket_cover() {
			return this.racket_cover;
		}

		public String segment_prix;

		public String getSegment_prix() {
			return this.segment_prix;
		}

		public String Join_Title;

		public String getJoin_Title() {
			return this.Join_Title;
		}

		@Override
		public int hashCode() {
			if (this.hashCodeDirty) {
				final int prime = PRIME;
				int result = DEFAULT_HASHCODE;

				result = prime * result + ((this.Join_Title == null) ? 0 : this.Join_Title.hashCode());

				this.hashCode = result;
				this.hashCodeDirty = false;
			}
			return this.hashCode;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			final row9Struct other = (row9Struct) obj;

			if (this.Join_Title == null) {
				if (other.Join_Title != null)
					return false;

			} else if (!this.Join_Title.equals(other.Join_Title))

				return false;

			return true;
		}

		public void copyDataTo(row9Struct other) {

			other.ID_equipement = this.ID_equipement;
			other.equipement_sk = this.equipement_sk;
			other.title = this.title;
			other.handle = this.handle;
			other.vendor = this.vendor;
			other.tags = this.tags;
			other.collection = this.collection;
			other.racket_type = this.racket_type;
			other.frame = this.frame;
			other.foam = this.foam;
			other.shape = this.shape;
			other.racket_cover = this.racket_cover;
			other.segment_prix = this.segment_prix;
			other.Join_Title = this.Join_Title;

		}

		public void copyKeysDataTo(row9Struct other) {

			other.Join_Title = this.Join_Title;

		}

		private String readString(DataInputStream dis, ObjectInputStream ois) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				byte[] byteArray = new byte[length];
				dis.read(byteArray);
				strReturn = new String(byteArray, utf8Charset);
			}
			return strReturn;
		}

		private String readString(DataInputStream dis, org.jboss.marshalling.Unmarshaller unmarshaller)
				throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				byte[] byteArray = new byte[length];
				unmarshaller.read(byteArray);
				strReturn = new String(byteArray, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, DataOutputStream dos, org.jboss.marshalling.Marshaller marshaller)
				throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private void writeString(String str, DataOutputStream dos, ObjectOutputStream oos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		public void readKeysData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.Join_Title = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readKeysData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.Join_Title = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeKeysData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.Join_Title, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeKeysData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.Join_Title, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		/**
		 * Fill Values data by reading ObjectInputStream.
		 */
		public void readValuesData(DataInputStream dis, ObjectInputStream ois) {
			try {

				int length = 0;

				this.ID_equipement = dis.readInt();

				this.equipement_sk = dis.readInt();

				this.title = readString(dis, ois);

				this.handle = readString(dis, ois);

				this.vendor = readString(dis, ois);

				this.tags = readString(dis, ois);

				this.collection = readString(dis, ois);

				this.racket_type = readString(dis, ois);

				this.frame = readString(dis, ois);

				this.foam = readString(dis, ois);

				this.shape = readString(dis, ois);

				this.racket_cover = readString(dis, ois);

				this.segment_prix = readString(dis, ois);

			} catch (IOException e) {
				throw new RuntimeException(e);

			}

		}

		public void readValuesData(DataInputStream dis, org.jboss.marshalling.Unmarshaller objectIn) {
			try {
				int length = 0;

				this.ID_equipement = objectIn.readInt();

				this.equipement_sk = objectIn.readInt();

				this.title = readString(dis, objectIn);

				this.handle = readString(dis, objectIn);

				this.vendor = readString(dis, objectIn);

				this.tags = readString(dis, objectIn);

				this.collection = readString(dis, objectIn);

				this.racket_type = readString(dis, objectIn);

				this.frame = readString(dis, objectIn);

				this.foam = readString(dis, objectIn);

				this.shape = readString(dis, objectIn);

				this.racket_cover = readString(dis, objectIn);

				this.segment_prix = readString(dis, objectIn);

			} catch (IOException e) {
				throw new RuntimeException(e);

			}

		}

		/**
		 * Return a byte array which represents Values data.
		 */
		public void writeValuesData(DataOutputStream dos, ObjectOutputStream oos) {
			try {

				dos.writeInt(this.ID_equipement);

				dos.writeInt(this.equipement_sk);

				writeString(this.title, dos, oos);

				writeString(this.handle, dos, oos);

				writeString(this.vendor, dos, oos);

				writeString(this.tags, dos, oos);

				writeString(this.collection, dos, oos);

				writeString(this.racket_type, dos, oos);

				writeString(this.frame, dos, oos);

				writeString(this.foam, dos, oos);

				writeString(this.shape, dos, oos);

				writeString(this.racket_cover, dos, oos);

				writeString(this.segment_prix, dos, oos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeValuesData(DataOutputStream dos, org.jboss.marshalling.Marshaller objectOut) {
			try {

				objectOut.writeInt(this.ID_equipement);

				objectOut.writeInt(this.equipement_sk);

				writeString(this.title, dos, objectOut);

				writeString(this.handle, dos, objectOut);

				writeString(this.vendor, dos, objectOut);

				writeString(this.tags, dos, objectOut);

				writeString(this.collection, dos, objectOut);

				writeString(this.racket_type, dos, objectOut);

				writeString(this.frame, dos, objectOut);

				writeString(this.foam, dos, objectOut);

				writeString(this.shape, dos, objectOut);

				writeString(this.racket_cover, dos, objectOut);

				writeString(this.segment_prix, dos, objectOut);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}

		public boolean supportMarshaller() {
			return true;
		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("ID_equipement=" + String.valueOf(ID_equipement));
			sb.append(",equipement_sk=" + String.valueOf(equipement_sk));
			sb.append(",title=" + title);
			sb.append(",handle=" + handle);
			sb.append(",vendor=" + vendor);
			sb.append(",tags=" + tags);
			sb.append(",collection=" + collection);
			sb.append(",racket_type=" + racket_type);
			sb.append(",frame=" + frame);
			sb.append(",foam=" + foam);
			sb.append(",shape=" + shape);
			sb.append(",racket_cover=" + racket_cover);
			sb.append(",segment_prix=" + segment_prix);
			sb.append(",Join_Title=" + Join_Title);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row9Struct other) {

			int returnValue = -1;

			returnValue = checkNullsAndCompare(this.Join_Title, other.Join_Title);
			if (returnValue != 0) {
				return returnValue;
			}

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class row17Struct implements routines.system.IPersistableRow<row17Struct> {
		final static byte[] commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		static byte[] commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[0];

		public int ID_equipement;

		public int getID_equipement() {
			return this.ID_equipement;
		}

		public int equipement_sk;

		public int getEquipement_sk() {
			return this.equipement_sk;
		}

		public String title;

		public String getTitle() {
			return this.title;
		}

		public String handle;

		public String getHandle() {
			return this.handle;
		}

		public String vendor;

		public String getVendor() {
			return this.vendor;
		}

		public String tags;

		public String getTags() {
			return this.tags;
		}

		public String collection;

		public String getCollection() {
			return this.collection;
		}

		public String racket_type;

		public String getRacket_type() {
			return this.racket_type;
		}

		public String frame;

		public String getFrame() {
			return this.frame;
		}

		public String foam;

		public String getFoam() {
			return this.foam;
		}

		public String shape;

		public String getShape() {
			return this.shape;
		}

		public String racket_cover;

		public String getRacket_cover() {
			return this.racket_cover;
		}

		public String segment_prix;

		public String getSegment_prix() {
			return this.segment_prix;
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.ID_equipement = dis.readInt();

					this.equipement_sk = dis.readInt();

					this.title = readString(dis);

					this.handle = readString(dis);

					this.vendor = readString(dis);

					this.tags = readString(dis);

					this.collection = readString(dis);

					this.racket_type = readString(dis);

					this.frame = readString(dis);

					this.foam = readString(dis);

					this.shape = readString(dis);

					this.racket_cover = readString(dis);

					this.segment_prix = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.ID_equipement = dis.readInt();

					this.equipement_sk = dis.readInt();

					this.title = readString(dis);

					this.handle = readString(dis);

					this.vendor = readString(dis);

					this.tags = readString(dis);

					this.collection = readString(dis);

					this.racket_type = readString(dis);

					this.frame = readString(dis);

					this.foam = readString(dis);

					this.shape = readString(dis);

					this.racket_cover = readString(dis);

					this.segment_prix = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// int

				dos.writeInt(this.ID_equipement);

				// int

				dos.writeInt(this.equipement_sk);

				// String

				writeString(this.title, dos);

				// String

				writeString(this.handle, dos);

				// String

				writeString(this.vendor, dos);

				// String

				writeString(this.tags, dos);

				// String

				writeString(this.collection, dos);

				// String

				writeString(this.racket_type, dos);

				// String

				writeString(this.frame, dos);

				// String

				writeString(this.foam, dos);

				// String

				writeString(this.shape, dos);

				// String

				writeString(this.racket_cover, dos);

				// String

				writeString(this.segment_prix, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// int

				dos.writeInt(this.ID_equipement);

				// int

				dos.writeInt(this.equipement_sk);

				// String

				writeString(this.title, dos);

				// String

				writeString(this.handle, dos);

				// String

				writeString(this.vendor, dos);

				// String

				writeString(this.tags, dos);

				// String

				writeString(this.collection, dos);

				// String

				writeString(this.racket_type, dos);

				// String

				writeString(this.frame, dos);

				// String

				writeString(this.foam, dos);

				// String

				writeString(this.shape, dos);

				// String

				writeString(this.racket_cover, dos);

				// String

				writeString(this.segment_prix, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("ID_equipement=" + String.valueOf(ID_equipement));
			sb.append(",equipement_sk=" + String.valueOf(equipement_sk));
			sb.append(",title=" + title);
			sb.append(",handle=" + handle);
			sb.append(",vendor=" + vendor);
			sb.append(",tags=" + tags);
			sb.append(",collection=" + collection);
			sb.append(",racket_type=" + racket_type);
			sb.append(",frame=" + frame);
			sb.append(",foam=" + foam);
			sb.append(",shape=" + shape);
			sb.append(",racket_cover=" + racket_cover);
			sb.append(",segment_prix=" + segment_prix);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row17Struct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public void tDBInput_3Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tDBInput_3_SUBPROCESS_STATE", 0);

		final boolean execStat = this.execStat;

		String iterateId = "";

		String currentComponent = "";
		java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

		try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { // start the resume
				globalResumeTicket = true;

				row17Struct row17 = new row17Struct();
				row9Struct row9 = new row9Struct();

				/**
				 * [tAdvancedHash_row9 begin ] start
				 */

				ok_Hash.put("tAdvancedHash_row9", false);
				start_Hash.put("tAdvancedHash_row9", System.currentTimeMillis());

				currentComponent = "tAdvancedHash_row9";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row9");
				}

				int tos_count_tAdvancedHash_row9 = 0;

				// connection name:row9
				// source node:tJavaRow_6 - inputs:(row17) outputs:(row9,row9) | target
				// node:tAdvancedHash_row9 - inputs:(row9) outputs:()
				// linked node: tMap_2 -
				// inputs:(row21,row18,row9,row23,row22,row26,row19,row24,row6,row25,row20,row12,row16,row27,row30)
				// outputs:(out3)

				org.talend.designer.components.lookup.common.ICommonLookup.MATCHING_MODE matchingModeEnum_row9 = org.talend.designer.components.lookup.common.ICommonLookup.MATCHING_MODE.FIRST_MATCH;

				org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row9Struct> tHash_Lookup_row9 = org.talend.designer.components.lookup.memory.AdvancedMemoryLookup
						.<row9Struct>getLookup(matchingModeEnum_row9);

				globalMap.put("tHash_Lookup_row9", tHash_Lookup_row9);

				/**
				 * [tAdvancedHash_row9 begin ] stop
				 */

				/**
				 * [tJavaRow_6 begin ] start
				 */

				ok_Hash.put("tJavaRow_6", false);
				start_Hash.put("tJavaRow_6", System.currentTimeMillis());

				currentComponent = "tJavaRow_6";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row17");
				}

				int tos_count_tJavaRow_6 = 0;

				int nb_line_tJavaRow_6 = 0;

				/**
				 * [tJavaRow_6 begin ] stop
				 */

				/**
				 * [tDBInput_3 begin ] start
				 */

				ok_Hash.put("tDBInput_3", false);
				start_Hash.put("tDBInput_3", System.currentTimeMillis());

				currentComponent = "tDBInput_3";

				int tos_count_tDBInput_3 = 0;

				java.util.Calendar calendar_tDBInput_3 = java.util.Calendar.getInstance();
				calendar_tDBInput_3.set(0, 0, 0, 0, 0, 0);
				java.util.Date year0_tDBInput_3 = calendar_tDBInput_3.getTime();
				int nb_line_tDBInput_3 = 0;
				java.sql.Connection conn_tDBInput_3 = null;
				String driverClass_tDBInput_3 = "com.mysql.cj.jdbc.Driver";
				java.lang.Class jdbcclazz_tDBInput_3 = java.lang.Class.forName(driverClass_tDBInput_3);
				String dbUser_tDBInput_3 = "root";

				final String decryptedPassword_tDBInput_3 = routines.system.PasswordEncryptUtil
						.decryptPassword("enc:routine.encryption.key.v1:0W9UIrQV9r9SVuoT+m2R7LRmBa84rOxOjvWScA==");

				String dbPwd_tDBInput_3 = decryptedPassword_tDBInput_3;

				String properties_tDBInput_3 = "noDatetimeStringSync=true&enabledTLSProtocols=TLSv1.2,TLSv1.1,TLSv1";
				if (properties_tDBInput_3 == null || properties_tDBInput_3.trim().length() == 0) {
					properties_tDBInput_3 = "";
				}
				String url_tDBInput_3 = "jdbc:mysql://" + "localhost" + ":" + "4306" + "/" + "dw_padel" + "?"
						+ properties_tDBInput_3;

				conn_tDBInput_3 = java.sql.DriverManager.getConnection(url_tDBInput_3, dbUser_tDBInput_3,
						dbPwd_tDBInput_3);

				java.sql.Statement stmt_tDBInput_3 = conn_tDBInput_3.createStatement();

				String dbquery_tDBInput_3 = "SELECT \n  `dim_equipement`.`ID_equipement`, \n  `dim_equipement`.`equipement_sk`, \n  `dim_equipement`.`title`, \n  `dim_e"
						+ "quipement`.`handle`, \n  `dim_equipement`.`vendor`, \n  `dim_equipement`.`tags`, \n  `dim_equipement`.`collection`, \n  `dim"
						+ "_equipement`.`racket_type`, \n  `dim_equipement`.`frame`, \n  `dim_equipement`.`foam`, \n  `dim_equipement`.`shape`, \n  `di"
						+ "m_equipement`.`racket_cover`, \n  `dim_equipement`.`segment_prix`\nFROM `dim_equipement`";

				globalMap.put("tDBInput_3_QUERY", dbquery_tDBInput_3);
				java.sql.ResultSet rs_tDBInput_3 = null;

				try {
					rs_tDBInput_3 = stmt_tDBInput_3.executeQuery(dbquery_tDBInput_3);
					java.sql.ResultSetMetaData rsmd_tDBInput_3 = rs_tDBInput_3.getMetaData();
					int colQtyInRs_tDBInput_3 = rsmd_tDBInput_3.getColumnCount();

					String tmpContent_tDBInput_3 = null;

					while (rs_tDBInput_3.next()) {
						nb_line_tDBInput_3++;

						if (colQtyInRs_tDBInput_3 < 1) {
							row17.ID_equipement = 0;
						} else {

							row17.ID_equipement = rs_tDBInput_3.getInt(1);
							if (rs_tDBInput_3.wasNull()) {
								throw new RuntimeException("Null value in non-Nullable column");
							}
						}
						if (colQtyInRs_tDBInput_3 < 2) {
							row17.equipement_sk = 0;
						} else {

							row17.equipement_sk = rs_tDBInput_3.getInt(2);
							if (rs_tDBInput_3.wasNull()) {
								throw new RuntimeException("Null value in non-Nullable column");
							}
						}
						if (colQtyInRs_tDBInput_3 < 3) {
							row17.title = null;
						} else {

							row17.title = routines.system.JDBCUtil.getString(rs_tDBInput_3, 3, false);
						}
						if (colQtyInRs_tDBInput_3 < 4) {
							row17.handle = null;
						} else {

							row17.handle = routines.system.JDBCUtil.getString(rs_tDBInput_3, 4, false);
						}
						if (colQtyInRs_tDBInput_3 < 5) {
							row17.vendor = null;
						} else {

							row17.vendor = routines.system.JDBCUtil.getString(rs_tDBInput_3, 5, false);
						}
						if (colQtyInRs_tDBInput_3 < 6) {
							row17.tags = null;
						} else {

							row17.tags = routines.system.JDBCUtil.getString(rs_tDBInput_3, 6, false);
						}
						if (colQtyInRs_tDBInput_3 < 7) {
							row17.collection = null;
						} else {

							row17.collection = routines.system.JDBCUtil.getString(rs_tDBInput_3, 7, false);
						}
						if (colQtyInRs_tDBInput_3 < 8) {
							row17.racket_type = null;
						} else {

							row17.racket_type = routines.system.JDBCUtil.getString(rs_tDBInput_3, 8, false);
						}
						if (colQtyInRs_tDBInput_3 < 9) {
							row17.frame = null;
						} else {

							row17.frame = routines.system.JDBCUtil.getString(rs_tDBInput_3, 9, false);
						}
						if (colQtyInRs_tDBInput_3 < 10) {
							row17.foam = null;
						} else {

							row17.foam = routines.system.JDBCUtil.getString(rs_tDBInput_3, 10, false);
						}
						if (colQtyInRs_tDBInput_3 < 11) {
							row17.shape = null;
						} else {

							row17.shape = routines.system.JDBCUtil.getString(rs_tDBInput_3, 11, false);
						}
						if (colQtyInRs_tDBInput_3 < 12) {
							row17.racket_cover = null;
						} else {

							row17.racket_cover = routines.system.JDBCUtil.getString(rs_tDBInput_3, 12, false);
						}
						if (colQtyInRs_tDBInput_3 < 13) {
							row17.segment_prix = null;
						} else {

							row17.segment_prix = routines.system.JDBCUtil.getString(rs_tDBInput_3, 13, false);
						}

						/**
						 * [tDBInput_3 begin ] stop
						 */

						/**
						 * [tDBInput_3 main ] start
						 */

						currentComponent = "tDBInput_3";

						tos_count_tDBInput_3++;

						/**
						 * [tDBInput_3 main ] stop
						 */

						/**
						 * [tDBInput_3 process_data_begin ] start
						 */

						currentComponent = "tDBInput_3";

						/**
						 * [tDBInput_3 process_data_begin ] stop
						 */

						/**
						 * [tJavaRow_6 main ] start
						 */

						currentComponent = "tJavaRow_6";

						if (execStat) {
							runStat.updateStatOnConnection(iterateId, 1, 1

									, "row17"

							);
						}

						// =======================
// 🔑 NORMALISATION TITLE (POUR JOINTURE)
// =======================
						String t = row17.title;

						if (t != null) {

							// 🔹 majuscules + trim
							t = t.toUpperCase().trim();

							// 🔹 enlever accents
							t = java.text.Normalizer.normalize(t, java.text.Normalizer.Form.NFD);
							t = t.replaceAll("\\p{M}", "");

							// 🔹 supprimer mots inutiles (léger)
							t = t.replace("RAQUETTE DE PADEL", "").replace("RAQUETTE", "").replace("PADEL", "");

							// 🔹 supprimer vendor (⚠️ seulement pour jointure)
							if (row17.vendor != null) {
								String v = row17.vendor.toUpperCase();
								v = java.text.Normalizer.normalize(v, java.text.Normalizer.Form.NFD);
								v = v.replaceAll("\\p{M}", "");
								t = t.replace(v, "");
							}

							// 🔹 supprimer année (ex: 2025, 2026)
							t = t.replaceAll("\\b20\\d{2}\\b", "");

							// 🔹 mots marketing (⚠️ minimal volontaire)
							t = t.replaceAll("EDITION|TEST", "");

							// 🔹 supprimer caractères spéciaux
							t = t.replaceAll("[^A-Z0-9 ]", "");

							// 🔹 nettoyer espaces
							t = t.replaceAll("\\s+", " ").trim();

							// 🔹 clé de jointure
							row9.Join_Title = t;

						} else {
							row9.Join_Title = "UNKNOWN";
						}

// =======================
// 🔹 CONSERVER VALEUR ORIGINALE
// =======================
						row9.title = (row17.title != null) ? row17.title : "UNKNOWN";

// =======================
// 🔹 COPIE DES AUTRES COLONNES
// =======================
						row9.ID_equipement = row17.ID_equipement;
						row9.equipement_sk = row17.equipement_sk;
						row9.handle = row17.handle;
						row9.vendor = row17.vendor;
						row9.tags = row17.tags;
						row9.collection = row17.collection;
						row9.racket_type = row17.racket_type;
						row9.frame = row17.frame;
						row9.foam = row17.foam;
						row9.shape = row17.shape;
						row9.racket_cover = row17.racket_cover;
						row9.segment_prix = row17.segment_prix;
						nb_line_tJavaRow_6++;

						tos_count_tJavaRow_6++;

						/**
						 * [tJavaRow_6 main ] stop
						 */

						/**
						 * [tJavaRow_6 process_data_begin ] start
						 */

						currentComponent = "tJavaRow_6";

						/**
						 * [tJavaRow_6 process_data_begin ] stop
						 */

						/**
						 * [tAdvancedHash_row9 main ] start
						 */

						currentComponent = "tAdvancedHash_row9";

						if (execStat) {
							runStat.updateStatOnConnection(iterateId, 1, 1

									, "row9"

							);
						}

						row9Struct row9_HashRow = new row9Struct();

						row9_HashRow.ID_equipement = row9.ID_equipement;

						row9_HashRow.equipement_sk = row9.equipement_sk;

						row9_HashRow.title = row9.title;

						row9_HashRow.handle = row9.handle;

						row9_HashRow.vendor = row9.vendor;

						row9_HashRow.tags = row9.tags;

						row9_HashRow.collection = row9.collection;

						row9_HashRow.racket_type = row9.racket_type;

						row9_HashRow.frame = row9.frame;

						row9_HashRow.foam = row9.foam;

						row9_HashRow.shape = row9.shape;

						row9_HashRow.racket_cover = row9.racket_cover;

						row9_HashRow.segment_prix = row9.segment_prix;

						row9_HashRow.Join_Title = row9.Join_Title;

						tHash_Lookup_row9.put(row9_HashRow);

						tos_count_tAdvancedHash_row9++;

						/**
						 * [tAdvancedHash_row9 main ] stop
						 */

						/**
						 * [tAdvancedHash_row9 process_data_begin ] start
						 */

						currentComponent = "tAdvancedHash_row9";

						/**
						 * [tAdvancedHash_row9 process_data_begin ] stop
						 */

						/**
						 * [tAdvancedHash_row9 process_data_end ] start
						 */

						currentComponent = "tAdvancedHash_row9";

						/**
						 * [tAdvancedHash_row9 process_data_end ] stop
						 */

						/**
						 * [tJavaRow_6 process_data_end ] start
						 */

						currentComponent = "tJavaRow_6";

						/**
						 * [tJavaRow_6 process_data_end ] stop
						 */

						/**
						 * [tDBInput_3 process_data_end ] start
						 */

						currentComponent = "tDBInput_3";

						/**
						 * [tDBInput_3 process_data_end ] stop
						 */

						/**
						 * [tDBInput_3 end ] start
						 */

						currentComponent = "tDBInput_3";

					}
				} finally {
					if (rs_tDBInput_3 != null) {
						rs_tDBInput_3.close();
					}
					if (stmt_tDBInput_3 != null) {
						stmt_tDBInput_3.close();
					}
					if (conn_tDBInput_3 != null && !conn_tDBInput_3.isClosed()) {

						conn_tDBInput_3.close();

						if ("com.mysql.cj.jdbc.Driver".equals((String) globalMap.get("driverClass_"))
								&& routines.system.BundleUtils.inOSGi()) {
							Class.forName("com.mysql.cj.jdbc.AbandonedConnectionCleanupThread")
									.getMethod("checkedShutdown").invoke(null, (Object[]) null);
						}

					}

				}

				globalMap.put("tDBInput_3_NB_LINE", nb_line_tDBInput_3);

				ok_Hash.put("tDBInput_3", true);
				end_Hash.put("tDBInput_3", System.currentTimeMillis());

				/**
				 * [tDBInput_3 end ] stop
				 */

				/**
				 * [tJavaRow_6 end ] start
				 */

				currentComponent = "tJavaRow_6";

				globalMap.put("tJavaRow_6_NB_LINE", nb_line_tJavaRow_6);
				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row17");
				}

				ok_Hash.put("tJavaRow_6", true);
				end_Hash.put("tJavaRow_6", System.currentTimeMillis());

				/**
				 * [tJavaRow_6 end ] stop
				 */

				/**
				 * [tAdvancedHash_row9 end ] start
				 */

				currentComponent = "tAdvancedHash_row9";

				tHash_Lookup_row9.endPut();

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row9");
				}

				ok_Hash.put("tAdvancedHash_row9", true);
				end_Hash.put("tAdvancedHash_row9", System.currentTimeMillis());

				/**
				 * [tAdvancedHash_row9 end ] stop
				 */

			} // end the resume

		} catch (java.lang.Exception e) {

			TalendException te = new TalendException(e, currentComponent, globalMap);

			throw te;
		} catch (java.lang.Error error) {

			runStat.stopThreadStat();

			throw error;
		} finally {

			try {

				/**
				 * [tDBInput_3 finally ] start
				 */

				currentComponent = "tDBInput_3";

				/**
				 * [tDBInput_3 finally ] stop
				 */

				/**
				 * [tJavaRow_6 finally ] start
				 */

				currentComponent = "tJavaRow_6";

				/**
				 * [tJavaRow_6 finally ] stop
				 */

				/**
				 * [tAdvancedHash_row9 finally ] start
				 */

				currentComponent = "tAdvancedHash_row9";

				/**
				 * [tAdvancedHash_row9 finally ] stop
				 */

			} catch (java.lang.Exception e) {
				// ignore
			} catch (java.lang.Error error) {
				// ignore
			}
			resourceMap = null;
		}

		globalMap.put("tDBInput_3_SUBPROCESS_STATE", 1);
	}

	public static class row23Struct implements routines.system.IPersistableComparableLookupRow<row23Struct> {
		final static byte[] commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		static byte[] commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		protected static final int DEFAULT_HASHCODE = 1;
		protected static final int PRIME = 31;
		protected int hashCode = DEFAULT_HASHCODE;
		public boolean hashCodeDirty = true;

		public String loopKey;

		public int ID_location;

		public int getID_location() {
			return this.ID_location;
		}

		public String Venue;

		public String getVenue() {
			return this.Venue;
		}

		public String City;

		public String getCity() {
			return this.City;
		}

		public String Surface_Type;

		public String getSurface_Type() {
			return this.Surface_Type;
		}

		public String Indoor_Outdoor;

		public String getIndoor_Outdoor() {
			return this.Indoor_Outdoor;
		}

		@Override
		public int hashCode() {
			if (this.hashCodeDirty) {
				final int prime = PRIME;
				int result = DEFAULT_HASHCODE;

				result = prime * result + (int) this.ID_location;

				this.hashCode = result;
				this.hashCodeDirty = false;
			}
			return this.hashCode;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			final row23Struct other = (row23Struct) obj;

			if (this.ID_location != other.ID_location)
				return false;

			return true;
		}

		public void copyDataTo(row23Struct other) {

			other.ID_location = this.ID_location;
			other.Venue = this.Venue;
			other.City = this.City;
			other.Surface_Type = this.Surface_Type;
			other.Indoor_Outdoor = this.Indoor_Outdoor;

		}

		public void copyKeysDataTo(row23Struct other) {

			other.ID_location = this.ID_location;

		}

		private String readString(DataInputStream dis, ObjectInputStream ois) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				byte[] byteArray = new byte[length];
				dis.read(byteArray);
				strReturn = new String(byteArray, utf8Charset);
			}
			return strReturn;
		}

		private String readString(DataInputStream dis, org.jboss.marshalling.Unmarshaller unmarshaller)
				throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				byte[] byteArray = new byte[length];
				unmarshaller.read(byteArray);
				strReturn = new String(byteArray, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, DataOutputStream dos, org.jboss.marshalling.Marshaller marshaller)
				throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private void writeString(String str, DataOutputStream dos, ObjectOutputStream oos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		public void readKeysData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.ID_location = dis.readInt();

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readKeysData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.ID_location = dis.readInt();

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeKeysData(ObjectOutputStream dos) {
			try {

				// int

				dos.writeInt(this.ID_location);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeKeysData(org.jboss.marshalling.Marshaller dos) {
			try {

				// int

				dos.writeInt(this.ID_location);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		/**
		 * Fill Values data by reading ObjectInputStream.
		 */
		public void readValuesData(DataInputStream dis, ObjectInputStream ois) {
			try {

				int length = 0;

				this.Venue = readString(dis, ois);

				this.City = readString(dis, ois);

				this.Surface_Type = readString(dis, ois);

				this.Indoor_Outdoor = readString(dis, ois);

			} catch (IOException e) {
				throw new RuntimeException(e);

			}

		}

		public void readValuesData(DataInputStream dis, org.jboss.marshalling.Unmarshaller objectIn) {
			try {
				int length = 0;

				this.Venue = readString(dis, objectIn);

				this.City = readString(dis, objectIn);

				this.Surface_Type = readString(dis, objectIn);

				this.Indoor_Outdoor = readString(dis, objectIn);

			} catch (IOException e) {
				throw new RuntimeException(e);

			}

		}

		/**
		 * Return a byte array which represents Values data.
		 */
		public void writeValuesData(DataOutputStream dos, ObjectOutputStream oos) {
			try {

				writeString(this.Venue, dos, oos);

				writeString(this.City, dos, oos);

				writeString(this.Surface_Type, dos, oos);

				writeString(this.Indoor_Outdoor, dos, oos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeValuesData(DataOutputStream dos, org.jboss.marshalling.Marshaller objectOut) {
			try {

				writeString(this.Venue, dos, objectOut);

				writeString(this.City, dos, objectOut);

				writeString(this.Surface_Type, dos, objectOut);

				writeString(this.Indoor_Outdoor, dos, objectOut);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}

		public boolean supportMarshaller() {
			return true;
		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("ID_location=" + String.valueOf(ID_location));
			sb.append(",Venue=" + Venue);
			sb.append(",City=" + City);
			sb.append(",Surface_Type=" + Surface_Type);
			sb.append(",Indoor_Outdoor=" + Indoor_Outdoor);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row23Struct other) {

			int returnValue = -1;

			returnValue = checkNullsAndCompare(this.ID_location, other.ID_location);
			if (returnValue != 0) {
				return returnValue;
			}

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public void tDBInput_4Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tDBInput_4_SUBPROCESS_STATE", 0);

		final boolean execStat = this.execStat;

		String iterateId = "";

		String currentComponent = "";
		java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

		try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { // start the resume
				globalResumeTicket = true;

				row23Struct row23 = new row23Struct();

				/**
				 * [tAdvancedHash_row23 begin ] start
				 */

				ok_Hash.put("tAdvancedHash_row23", false);
				start_Hash.put("tAdvancedHash_row23", System.currentTimeMillis());

				currentComponent = "tAdvancedHash_row23";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row23");
				}

				int tos_count_tAdvancedHash_row23 = 0;

				// connection name:row23
				// source node:tDBInput_4 - inputs:(after_tDBInput_9) outputs:(row23,row23) |
				// target node:tAdvancedHash_row23 - inputs:(row23) outputs:()
				// linked node: tMap_2 -
				// inputs:(row21,row18,row9,row23,row22,row26,row19,row24,row6,row25,row20,row12,row16,row27,row30)
				// outputs:(out3)

				org.talend.designer.components.lookup.common.ICommonLookup.MATCHING_MODE matchingModeEnum_row23 = org.talend.designer.components.lookup.common.ICommonLookup.MATCHING_MODE.ALL_MATCHES;

				org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row23Struct> tHash_Lookup_row23 = org.talend.designer.components.lookup.memory.AdvancedMemoryLookup
						.<row23Struct>getLookup(matchingModeEnum_row23);

				globalMap.put("tHash_Lookup_row23", tHash_Lookup_row23);

				/**
				 * [tAdvancedHash_row23 begin ] stop
				 */

				/**
				 * [tDBInput_4 begin ] start
				 */

				ok_Hash.put("tDBInput_4", false);
				start_Hash.put("tDBInput_4", System.currentTimeMillis());

				currentComponent = "tDBInput_4";

				int tos_count_tDBInput_4 = 0;

				java.util.Calendar calendar_tDBInput_4 = java.util.Calendar.getInstance();
				calendar_tDBInput_4.set(0, 0, 0, 0, 0, 0);
				java.util.Date year0_tDBInput_4 = calendar_tDBInput_4.getTime();
				int nb_line_tDBInput_4 = 0;
				java.sql.Connection conn_tDBInput_4 = null;
				String driverClass_tDBInput_4 = "com.mysql.cj.jdbc.Driver";
				java.lang.Class jdbcclazz_tDBInput_4 = java.lang.Class.forName(driverClass_tDBInput_4);
				String dbUser_tDBInput_4 = "root";

				final String decryptedPassword_tDBInput_4 = routines.system.PasswordEncryptUtil
						.decryptPassword("enc:routine.encryption.key.v1:g09VZCcjb8SXv6u7VwSAl8w7PQzHjT9/6T5HCw==");

				String dbPwd_tDBInput_4 = decryptedPassword_tDBInput_4;

				String properties_tDBInput_4 = "noDatetimeStringSync=true&enabledTLSProtocols=TLSv1.2,TLSv1.1,TLSv1";
				if (properties_tDBInput_4 == null || properties_tDBInput_4.trim().length() == 0) {
					properties_tDBInput_4 = "";
				}
				String url_tDBInput_4 = "jdbc:mysql://" + "localhost" + ":" + "4306" + "/" + "dw_padel" + "?"
						+ properties_tDBInput_4;

				conn_tDBInput_4 = java.sql.DriverManager.getConnection(url_tDBInput_4, dbUser_tDBInput_4,
						dbPwd_tDBInput_4);

				java.sql.Statement stmt_tDBInput_4 = conn_tDBInput_4.createStatement();

				String dbquery_tDBInput_4 = "SELECT \n  `dim_locationn`.`ID_location`, \n  `dim_locationn`.`Venue`, \n  `dim_locationn`.`City`, \n  `dim_locationn`.`Sur"
						+ "face_Type`, \n  `dim_locationn`.`Indoor_Outdoor`\nFROM `dim_locationn`";

				globalMap.put("tDBInput_4_QUERY", dbquery_tDBInput_4);
				java.sql.ResultSet rs_tDBInput_4 = null;

				try {
					rs_tDBInput_4 = stmt_tDBInput_4.executeQuery(dbquery_tDBInput_4);
					java.sql.ResultSetMetaData rsmd_tDBInput_4 = rs_tDBInput_4.getMetaData();
					int colQtyInRs_tDBInput_4 = rsmd_tDBInput_4.getColumnCount();

					String tmpContent_tDBInput_4 = null;

					while (rs_tDBInput_4.next()) {
						nb_line_tDBInput_4++;

						if (colQtyInRs_tDBInput_4 < 1) {
							row23.ID_location = 0;
						} else {

							row23.ID_location = rs_tDBInput_4.getInt(1);
							if (rs_tDBInput_4.wasNull()) {
								throw new RuntimeException("Null value in non-Nullable column");
							}
						}
						if (colQtyInRs_tDBInput_4 < 2) {
							row23.Venue = null;
						} else {

							row23.Venue = routines.system.JDBCUtil.getString(rs_tDBInput_4, 2, false);
						}
						if (colQtyInRs_tDBInput_4 < 3) {
							row23.City = null;
						} else {

							row23.City = routines.system.JDBCUtil.getString(rs_tDBInput_4, 3, false);
						}
						if (colQtyInRs_tDBInput_4 < 4) {
							row23.Surface_Type = null;
						} else {

							row23.Surface_Type = routines.system.JDBCUtil.getString(rs_tDBInput_4, 4, false);
						}
						if (colQtyInRs_tDBInput_4 < 5) {
							row23.Indoor_Outdoor = null;
						} else {

							row23.Indoor_Outdoor = routines.system.JDBCUtil.getString(rs_tDBInput_4, 5, false);
						}

						/**
						 * [tDBInput_4 begin ] stop
						 */

						/**
						 * [tDBInput_4 main ] start
						 */

						currentComponent = "tDBInput_4";

						tos_count_tDBInput_4++;

						/**
						 * [tDBInput_4 main ] stop
						 */

						/**
						 * [tDBInput_4 process_data_begin ] start
						 */

						currentComponent = "tDBInput_4";

						/**
						 * [tDBInput_4 process_data_begin ] stop
						 */

						/**
						 * [tAdvancedHash_row23 main ] start
						 */

						currentComponent = "tAdvancedHash_row23";

						if (execStat) {
							runStat.updateStatOnConnection(iterateId, 1, 1

									, "row23"

							);
						}

						row23Struct row23_HashRow = new row23Struct();

						row23_HashRow.ID_location = row23.ID_location;

						row23_HashRow.Venue = row23.Venue;

						row23_HashRow.City = row23.City;

						row23_HashRow.Surface_Type = row23.Surface_Type;

						row23_HashRow.Indoor_Outdoor = row23.Indoor_Outdoor;

						tHash_Lookup_row23.put(row23_HashRow);

						tos_count_tAdvancedHash_row23++;

						/**
						 * [tAdvancedHash_row23 main ] stop
						 */

						/**
						 * [tAdvancedHash_row23 process_data_begin ] start
						 */

						currentComponent = "tAdvancedHash_row23";

						/**
						 * [tAdvancedHash_row23 process_data_begin ] stop
						 */

						/**
						 * [tAdvancedHash_row23 process_data_end ] start
						 */

						currentComponent = "tAdvancedHash_row23";

						/**
						 * [tAdvancedHash_row23 process_data_end ] stop
						 */

						/**
						 * [tDBInput_4 process_data_end ] start
						 */

						currentComponent = "tDBInput_4";

						/**
						 * [tDBInput_4 process_data_end ] stop
						 */

						/**
						 * [tDBInput_4 end ] start
						 */

						currentComponent = "tDBInput_4";

					}
				} finally {
					if (rs_tDBInput_4 != null) {
						rs_tDBInput_4.close();
					}
					if (stmt_tDBInput_4 != null) {
						stmt_tDBInput_4.close();
					}
					if (conn_tDBInput_4 != null && !conn_tDBInput_4.isClosed()) {

						conn_tDBInput_4.close();

						if ("com.mysql.cj.jdbc.Driver".equals((String) globalMap.get("driverClass_"))
								&& routines.system.BundleUtils.inOSGi()) {
							Class.forName("com.mysql.cj.jdbc.AbandonedConnectionCleanupThread")
									.getMethod("checkedShutdown").invoke(null, (Object[]) null);
						}

					}

				}

				globalMap.put("tDBInput_4_NB_LINE", nb_line_tDBInput_4);

				ok_Hash.put("tDBInput_4", true);
				end_Hash.put("tDBInput_4", System.currentTimeMillis());

				/**
				 * [tDBInput_4 end ] stop
				 */

				/**
				 * [tAdvancedHash_row23 end ] start
				 */

				currentComponent = "tAdvancedHash_row23";

				tHash_Lookup_row23.endPut();

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row23");
				}

				ok_Hash.put("tAdvancedHash_row23", true);
				end_Hash.put("tAdvancedHash_row23", System.currentTimeMillis());

				/**
				 * [tAdvancedHash_row23 end ] stop
				 */

			} // end the resume

		} catch (java.lang.Exception e) {

			TalendException te = new TalendException(e, currentComponent, globalMap);

			throw te;
		} catch (java.lang.Error error) {

			runStat.stopThreadStat();

			throw error;
		} finally {

			try {

				/**
				 * [tDBInput_4 finally ] start
				 */

				currentComponent = "tDBInput_4";

				/**
				 * [tDBInput_4 finally ] stop
				 */

				/**
				 * [tAdvancedHash_row23 finally ] start
				 */

				currentComponent = "tAdvancedHash_row23";

				/**
				 * [tAdvancedHash_row23 finally ] stop
				 */

			} catch (java.lang.Exception e) {
				// ignore
			} catch (java.lang.Error error) {
				// ignore
			}
			resourceMap = null;
		}

		globalMap.put("tDBInput_4_SUBPROCESS_STATE", 1);
	}

	public static class row22Struct implements routines.system.IPersistableComparableLookupRow<row22Struct> {
		final static byte[] commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		static byte[] commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		protected static final int DEFAULT_HASHCODE = 1;
		protected static final int PRIME = 31;
		protected int hashCode = DEFAULT_HASHCODE;
		public boolean hashCodeDirty = true;

		public String loopKey;

		public int id;

		public int getId() {
			return this.id;
		}

		public String Nom;

		public String getNom() {
			return this.Nom;
		}

		public String Abonnes_Instagram_Novembre_2025;

		public String getAbonnes_Instagram_Novembre_2025() {
			return this.Abonnes_Instagram_Novembre_2025;
		}

		public String Pays;

		public String getPays() {
			return this.Pays;
		}

		public String Genre;

		public String getGenre() {
			return this.Genre;
		}

		public String Metier;

		public String getMetier() {
			return this.Metier;
		}

		public String Profil_Instagram;

		public String getProfil_Instagram() {
			return this.Profil_Instagram;
		}

		@Override
		public int hashCode() {
			if (this.hashCodeDirty) {
				final int prime = PRIME;
				int result = DEFAULT_HASHCODE;

				result = prime * result + ((this.Nom == null) ? 0 : this.Nom.hashCode());

				this.hashCode = result;
				this.hashCodeDirty = false;
			}
			return this.hashCode;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			final row22Struct other = (row22Struct) obj;

			if (this.Nom == null) {
				if (other.Nom != null)
					return false;

			} else if (!this.Nom.equals(other.Nom))

				return false;

			return true;
		}

		public void copyDataTo(row22Struct other) {

			other.id = this.id;
			other.Nom = this.Nom;
			other.Abonnes_Instagram_Novembre_2025 = this.Abonnes_Instagram_Novembre_2025;
			other.Pays = this.Pays;
			other.Genre = this.Genre;
			other.Metier = this.Metier;
			other.Profil_Instagram = this.Profil_Instagram;

		}

		public void copyKeysDataTo(row22Struct other) {

			other.Nom = this.Nom;

		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private String readString(DataInputStream dis, ObjectInputStream ois) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				byte[] byteArray = new byte[length];
				dis.read(byteArray);
				strReturn = new String(byteArray, utf8Charset);
			}
			return strReturn;
		}

		private String readString(DataInputStream dis, org.jboss.marshalling.Unmarshaller unmarshaller)
				throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				byte[] byteArray = new byte[length];
				unmarshaller.read(byteArray);
				strReturn = new String(byteArray, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, DataOutputStream dos, org.jboss.marshalling.Marshaller marshaller)
				throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private void writeString(String str, DataOutputStream dos, ObjectOutputStream oos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		public void readKeysData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.Nom = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readKeysData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.Nom = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeKeysData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.Nom, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeKeysData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.Nom, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		/**
		 * Fill Values data by reading ObjectInputStream.
		 */
		public void readValuesData(DataInputStream dis, ObjectInputStream ois) {
			try {

				int length = 0;

				this.id = dis.readInt();

				this.Abonnes_Instagram_Novembre_2025 = readString(dis, ois);

				this.Pays = readString(dis, ois);

				this.Genre = readString(dis, ois);

				this.Metier = readString(dis, ois);

				this.Profil_Instagram = readString(dis, ois);

			} catch (IOException e) {
				throw new RuntimeException(e);

			}

		}

		public void readValuesData(DataInputStream dis, org.jboss.marshalling.Unmarshaller objectIn) {
			try {
				int length = 0;

				this.id = objectIn.readInt();

				this.Abonnes_Instagram_Novembre_2025 = readString(dis, objectIn);

				this.Pays = readString(dis, objectIn);

				this.Genre = readString(dis, objectIn);

				this.Metier = readString(dis, objectIn);

				this.Profil_Instagram = readString(dis, objectIn);

			} catch (IOException e) {
				throw new RuntimeException(e);

			}

		}

		/**
		 * Return a byte array which represents Values data.
		 */
		public void writeValuesData(DataOutputStream dos, ObjectOutputStream oos) {
			try {

				dos.writeInt(this.id);

				writeString(this.Abonnes_Instagram_Novembre_2025, dos, oos);

				writeString(this.Pays, dos, oos);

				writeString(this.Genre, dos, oos);

				writeString(this.Metier, dos, oos);

				writeString(this.Profil_Instagram, dos, oos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeValuesData(DataOutputStream dos, org.jboss.marshalling.Marshaller objectOut) {
			try {

				objectOut.writeInt(this.id);

				writeString(this.Abonnes_Instagram_Novembre_2025, dos, objectOut);

				writeString(this.Pays, dos, objectOut);

				writeString(this.Genre, dos, objectOut);

				writeString(this.Metier, dos, objectOut);

				writeString(this.Profil_Instagram, dos, objectOut);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}

		public boolean supportMarshaller() {
			return true;
		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("id=" + String.valueOf(id));
			sb.append(",Nom=" + Nom);
			sb.append(",Abonnes_Instagram_Novembre_2025=" + Abonnes_Instagram_Novembre_2025);
			sb.append(",Pays=" + Pays);
			sb.append(",Genre=" + Genre);
			sb.append(",Metier=" + Metier);
			sb.append(",Profil_Instagram=" + Profil_Instagram);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row22Struct other) {

			int returnValue = -1;

			returnValue = checkNullsAndCompare(this.Nom, other.Nom);
			if (returnValue != 0) {
				return returnValue;
			}

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class row11Struct implements routines.system.IPersistableRow<row11Struct> {
		final static byte[] commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		static byte[] commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[0];

		public int id;

		public int getId() {
			return this.id;
		}

		public String Nom;

		public String getNom() {
			return this.Nom;
		}

		public String Abonnes_Instagram_Novembre_2025;

		public String getAbonnes_Instagram_Novembre_2025() {
			return this.Abonnes_Instagram_Novembre_2025;
		}

		public String Pays;

		public String getPays() {
			return this.Pays;
		}

		public String Genre;

		public String getGenre() {
			return this.Genre;
		}

		public String Metier;

		public String getMetier() {
			return this.Metier;
		}

		public String Profil_Instagram;

		public String getProfil_Instagram() {
			return this.Profil_Instagram;
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.id = dis.readInt();

					this.Nom = readString(dis);

					this.Abonnes_Instagram_Novembre_2025 = readString(dis);

					this.Pays = readString(dis);

					this.Genre = readString(dis);

					this.Metier = readString(dis);

					this.Profil_Instagram = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.id = dis.readInt();

					this.Nom = readString(dis);

					this.Abonnes_Instagram_Novembre_2025 = readString(dis);

					this.Pays = readString(dis);

					this.Genre = readString(dis);

					this.Metier = readString(dis);

					this.Profil_Instagram = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// int

				dos.writeInt(this.id);

				// String

				writeString(this.Nom, dos);

				// String

				writeString(this.Abonnes_Instagram_Novembre_2025, dos);

				// String

				writeString(this.Pays, dos);

				// String

				writeString(this.Genre, dos);

				// String

				writeString(this.Metier, dos);

				// String

				writeString(this.Profil_Instagram, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// int

				dos.writeInt(this.id);

				// String

				writeString(this.Nom, dos);

				// String

				writeString(this.Abonnes_Instagram_Novembre_2025, dos);

				// String

				writeString(this.Pays, dos);

				// String

				writeString(this.Genre, dos);

				// String

				writeString(this.Metier, dos);

				// String

				writeString(this.Profil_Instagram, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("id=" + String.valueOf(id));
			sb.append(",Nom=" + Nom);
			sb.append(",Abonnes_Instagram_Novembre_2025=" + Abonnes_Instagram_Novembre_2025);
			sb.append(",Pays=" + Pays);
			sb.append(",Genre=" + Genre);
			sb.append(",Metier=" + Metier);
			sb.append(",Profil_Instagram=" + Profil_Instagram);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row11Struct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public void tDBInput_5Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tDBInput_5_SUBPROCESS_STATE", 0);

		final boolean execStat = this.execStat;

		String iterateId = "";

		String currentComponent = "";
		java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

		try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { // start the resume
				globalResumeTicket = true;

				row11Struct row11 = new row11Struct();
				row22Struct row22 = new row22Struct();

				/**
				 * [tAdvancedHash_row22 begin ] start
				 */

				ok_Hash.put("tAdvancedHash_row22", false);
				start_Hash.put("tAdvancedHash_row22", System.currentTimeMillis());

				currentComponent = "tAdvancedHash_row22";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row22");
				}

				int tos_count_tAdvancedHash_row22 = 0;

				// connection name:row22
				// source node:tJavaRow_3 - inputs:(row11) outputs:(row22,row22) | target
				// node:tAdvancedHash_row22 - inputs:(row22) outputs:()
				// linked node: tMap_2 -
				// inputs:(row21,row18,row9,row23,row22,row26,row19,row24,row6,row25,row20,row12,row16,row27,row30)
				// outputs:(out3)

				org.talend.designer.components.lookup.common.ICommonLookup.MATCHING_MODE matchingModeEnum_row22 = org.talend.designer.components.lookup.common.ICommonLookup.MATCHING_MODE.FIRST_MATCH;

				org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row22Struct> tHash_Lookup_row22 = org.talend.designer.components.lookup.memory.AdvancedMemoryLookup
						.<row22Struct>getLookup(matchingModeEnum_row22);

				globalMap.put("tHash_Lookup_row22", tHash_Lookup_row22);

				/**
				 * [tAdvancedHash_row22 begin ] stop
				 */

				/**
				 * [tJavaRow_3 begin ] start
				 */

				ok_Hash.put("tJavaRow_3", false);
				start_Hash.put("tJavaRow_3", System.currentTimeMillis());

				currentComponent = "tJavaRow_3";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row11");
				}

				int tos_count_tJavaRow_3 = 0;

				int nb_line_tJavaRow_3 = 0;

				/**
				 * [tJavaRow_3 begin ] stop
				 */

				/**
				 * [tDBInput_5 begin ] start
				 */

				ok_Hash.put("tDBInput_5", false);
				start_Hash.put("tDBInput_5", System.currentTimeMillis());

				currentComponent = "tDBInput_5";

				int tos_count_tDBInput_5 = 0;

				java.util.Calendar calendar_tDBInput_5 = java.util.Calendar.getInstance();
				calendar_tDBInput_5.set(0, 0, 0, 0, 0, 0);
				java.util.Date year0_tDBInput_5 = calendar_tDBInput_5.getTime();
				int nb_line_tDBInput_5 = 0;
				java.sql.Connection conn_tDBInput_5 = null;
				String driverClass_tDBInput_5 = "com.mysql.cj.jdbc.Driver";
				java.lang.Class jdbcclazz_tDBInput_5 = java.lang.Class.forName(driverClass_tDBInput_5);
				String dbUser_tDBInput_5 = "root";

				final String decryptedPassword_tDBInput_5 = routines.system.PasswordEncryptUtil
						.decryptPassword("enc:routine.encryption.key.v1:ox7wrhcJBW8TvtHPTCyUMJ23iUr9HgK8XKzxZg==");

				String dbPwd_tDBInput_5 = decryptedPassword_tDBInput_5;

				String properties_tDBInput_5 = "noDatetimeStringSync=true&enabledTLSProtocols=TLSv1.2,TLSv1.1,TLSv1";
				if (properties_tDBInput_5 == null || properties_tDBInput_5.trim().length() == 0) {
					properties_tDBInput_5 = "";
				}
				String url_tDBInput_5 = "jdbc:mysql://" + "localhost" + ":" + "4306" + "/" + "DB_PADEL" + "?"
						+ properties_tDBInput_5;

				conn_tDBInput_5 = java.sql.DriverManager.getConnection(url_tDBInput_5, dbUser_tDBInput_5,
						dbPwd_tDBInput_5);

				java.sql.Statement stmt_tDBInput_5 = conn_tDBInput_5.createStatement();

				String dbquery_tDBInput_5 = "SELECT \n  `padel_influencers`.`id`, \n  `padel_influencers`.`Nom`, \n  `padel_influencers`.`Abonnes_Instagram_Novembre_20"
						+ "25`, \n  `padel_influencers`.`Pays`, \n  `padel_influencers`.`Genre`, \n  `padel_influencers`.`Metier`, \n  `padel_influence"
						+ "rs`.`Profil_Instagram`\nFROM `padel_influencers`";

				globalMap.put("tDBInput_5_QUERY", dbquery_tDBInput_5);
				java.sql.ResultSet rs_tDBInput_5 = null;

				try {
					rs_tDBInput_5 = stmt_tDBInput_5.executeQuery(dbquery_tDBInput_5);
					java.sql.ResultSetMetaData rsmd_tDBInput_5 = rs_tDBInput_5.getMetaData();
					int colQtyInRs_tDBInput_5 = rsmd_tDBInput_5.getColumnCount();

					String tmpContent_tDBInput_5 = null;

					while (rs_tDBInput_5.next()) {
						nb_line_tDBInput_5++;

						if (colQtyInRs_tDBInput_5 < 1) {
							row11.id = 0;
						} else {

							row11.id = rs_tDBInput_5.getInt(1);
							if (rs_tDBInput_5.wasNull()) {
								throw new RuntimeException("Null value in non-Nullable column");
							}
						}
						if (colQtyInRs_tDBInput_5 < 2) {
							row11.Nom = null;
						} else {

							row11.Nom = routines.system.JDBCUtil.getString(rs_tDBInput_5, 2, false);
						}
						if (colQtyInRs_tDBInput_5 < 3) {
							row11.Abonnes_Instagram_Novembre_2025 = null;
						} else {

							row11.Abonnes_Instagram_Novembre_2025 = routines.system.JDBCUtil.getString(rs_tDBInput_5, 3,
									false);
						}
						if (colQtyInRs_tDBInput_5 < 4) {
							row11.Pays = null;
						} else {

							row11.Pays = routines.system.JDBCUtil.getString(rs_tDBInput_5, 4, false);
						}
						if (colQtyInRs_tDBInput_5 < 5) {
							row11.Genre = null;
						} else {

							row11.Genre = routines.system.JDBCUtil.getString(rs_tDBInput_5, 5, false);
						}
						if (colQtyInRs_tDBInput_5 < 6) {
							row11.Metier = null;
						} else {

							row11.Metier = routines.system.JDBCUtil.getString(rs_tDBInput_5, 6, false);
						}
						if (colQtyInRs_tDBInput_5 < 7) {
							row11.Profil_Instagram = null;
						} else {

							row11.Profil_Instagram = routines.system.JDBCUtil.getString(rs_tDBInput_5, 7, false);
						}

						/**
						 * [tDBInput_5 begin ] stop
						 */

						/**
						 * [tDBInput_5 main ] start
						 */

						currentComponent = "tDBInput_5";

						tos_count_tDBInput_5++;

						/**
						 * [tDBInput_5 main ] stop
						 */

						/**
						 * [tDBInput_5 process_data_begin ] start
						 */

						currentComponent = "tDBInput_5";

						/**
						 * [tDBInput_5 process_data_begin ] stop
						 */

						/**
						 * [tJavaRow_3 main ] start
						 */

						currentComponent = "tJavaRow_3";

						if (execStat) {
							runStat.updateStatOnConnection(iterateId, 1, 1

									, "row11"

							);
						}

						// Vérifie que la colonne "Nom" n'est pas null
						if (row11.Nom != null) {
							// Supprime les accents
							String normalized = java.text.Normalizer.normalize(row11.Nom, java.text.Normalizer.Form.NFD)
									.replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
							// Mets en majuscules
							row22.Nom = normalized.toUpperCase();
						} else {
							row22.Nom = null;
						}

// Copie les autres colonnes
						row22.id = row11.id;

						row22.Abonnes_Instagram_Novembre_2025 = row11.Abonnes_Instagram_Novembre_2025;
						row22.Genre = row11.Genre;
						row22.Metier = row11.Metier;
						row22.Profil_Instagram = row11.Profil_Instagram;
						nb_line_tJavaRow_3++;

						tos_count_tJavaRow_3++;

						/**
						 * [tJavaRow_3 main ] stop
						 */

						/**
						 * [tJavaRow_3 process_data_begin ] start
						 */

						currentComponent = "tJavaRow_3";

						/**
						 * [tJavaRow_3 process_data_begin ] stop
						 */

						/**
						 * [tAdvancedHash_row22 main ] start
						 */

						currentComponent = "tAdvancedHash_row22";

						if (execStat) {
							runStat.updateStatOnConnection(iterateId, 1, 1

									, "row22"

							);
						}

						row22Struct row22_HashRow = new row22Struct();

						row22_HashRow.id = row22.id;

						row22_HashRow.Nom = row22.Nom;

						row22_HashRow.Abonnes_Instagram_Novembre_2025 = row22.Abonnes_Instagram_Novembre_2025;

						row22_HashRow.Pays = row22.Pays;

						row22_HashRow.Genre = row22.Genre;

						row22_HashRow.Metier = row22.Metier;

						row22_HashRow.Profil_Instagram = row22.Profil_Instagram;

						tHash_Lookup_row22.put(row22_HashRow);

						tos_count_tAdvancedHash_row22++;

						/**
						 * [tAdvancedHash_row22 main ] stop
						 */

						/**
						 * [tAdvancedHash_row22 process_data_begin ] start
						 */

						currentComponent = "tAdvancedHash_row22";

						/**
						 * [tAdvancedHash_row22 process_data_begin ] stop
						 */

						/**
						 * [tAdvancedHash_row22 process_data_end ] start
						 */

						currentComponent = "tAdvancedHash_row22";

						/**
						 * [tAdvancedHash_row22 process_data_end ] stop
						 */

						/**
						 * [tJavaRow_3 process_data_end ] start
						 */

						currentComponent = "tJavaRow_3";

						/**
						 * [tJavaRow_3 process_data_end ] stop
						 */

						/**
						 * [tDBInput_5 process_data_end ] start
						 */

						currentComponent = "tDBInput_5";

						/**
						 * [tDBInput_5 process_data_end ] stop
						 */

						/**
						 * [tDBInput_5 end ] start
						 */

						currentComponent = "tDBInput_5";

					}
				} finally {
					if (rs_tDBInput_5 != null) {
						rs_tDBInput_5.close();
					}
					if (stmt_tDBInput_5 != null) {
						stmt_tDBInput_5.close();
					}
					if (conn_tDBInput_5 != null && !conn_tDBInput_5.isClosed()) {

						conn_tDBInput_5.close();

						if ("com.mysql.cj.jdbc.Driver".equals((String) globalMap.get("driverClass_"))
								&& routines.system.BundleUtils.inOSGi()) {
							Class.forName("com.mysql.cj.jdbc.AbandonedConnectionCleanupThread")
									.getMethod("checkedShutdown").invoke(null, (Object[]) null);
						}

					}

				}

				globalMap.put("tDBInput_5_NB_LINE", nb_line_tDBInput_5);

				ok_Hash.put("tDBInput_5", true);
				end_Hash.put("tDBInput_5", System.currentTimeMillis());

				/**
				 * [tDBInput_5 end ] stop
				 */

				/**
				 * [tJavaRow_3 end ] start
				 */

				currentComponent = "tJavaRow_3";

				globalMap.put("tJavaRow_3_NB_LINE", nb_line_tJavaRow_3);
				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row11");
				}

				ok_Hash.put("tJavaRow_3", true);
				end_Hash.put("tJavaRow_3", System.currentTimeMillis());

				/**
				 * [tJavaRow_3 end ] stop
				 */

				/**
				 * [tAdvancedHash_row22 end ] start
				 */

				currentComponent = "tAdvancedHash_row22";

				tHash_Lookup_row22.endPut();

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row22");
				}

				ok_Hash.put("tAdvancedHash_row22", true);
				end_Hash.put("tAdvancedHash_row22", System.currentTimeMillis());

				/**
				 * [tAdvancedHash_row22 end ] stop
				 */

			} // end the resume

		} catch (java.lang.Exception e) {

			TalendException te = new TalendException(e, currentComponent, globalMap);

			throw te;
		} catch (java.lang.Error error) {

			runStat.stopThreadStat();

			throw error;
		} finally {

			try {

				/**
				 * [tDBInput_5 finally ] start
				 */

				currentComponent = "tDBInput_5";

				/**
				 * [tDBInput_5 finally ] stop
				 */

				/**
				 * [tJavaRow_3 finally ] start
				 */

				currentComponent = "tJavaRow_3";

				/**
				 * [tJavaRow_3 finally ] stop
				 */

				/**
				 * [tAdvancedHash_row22 finally ] start
				 */

				currentComponent = "tAdvancedHash_row22";

				/**
				 * [tAdvancedHash_row22 finally ] stop
				 */

			} catch (java.lang.Exception e) {
				// ignore
			} catch (java.lang.Error error) {
				// ignore
			}
			resourceMap = null;
		}

		globalMap.put("tDBInput_5_SUBPROCESS_STATE", 1);
	}

	public static class row26Struct implements routines.system.IPersistableComparableLookupRow<row26Struct> {
		final static byte[] commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		static byte[] commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		protected static final int DEFAULT_HASHCODE = 1;
		protected static final int PRIME = 31;
		protected int hashCode = DEFAULT_HASHCODE;
		public boolean hashCodeDirty = true;

		public String loopKey;

		public String bk_season;

		public String getBk_season() {
			return this.bk_season;
		}

		public int ID_saison;

		public int getID_saison() {
			return this.ID_saison;
		}

		public int year_season;

		public int getYear_season() {
			return this.year_season;
		}

		public String climate_type;

		public String getClimate_type() {
			return this.climate_type;
		}

		public String sport_season;

		public String getSport_season() {
			return this.sport_season;
		}

		@Override
		public int hashCode() {
			if (this.hashCodeDirty) {
				final int prime = PRIME;
				int result = DEFAULT_HASHCODE;

				result = prime * result + (int) this.year_season;

				result = prime * result + ((this.sport_season == null) ? 0 : this.sport_season.hashCode());

				this.hashCode = result;
				this.hashCodeDirty = false;
			}
			return this.hashCode;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			final row26Struct other = (row26Struct) obj;

			if (this.year_season != other.year_season)
				return false;

			if (this.sport_season == null) {
				if (other.sport_season != null)
					return false;

			} else if (!this.sport_season.equals(other.sport_season))

				return false;

			return true;
		}

		public void copyDataTo(row26Struct other) {

			other.bk_season = this.bk_season;
			other.ID_saison = this.ID_saison;
			other.year_season = this.year_season;
			other.climate_type = this.climate_type;
			other.sport_season = this.sport_season;

		}

		public void copyKeysDataTo(row26Struct other) {

			other.year_season = this.year_season;
			other.sport_season = this.sport_season;

		}

		private String readString(DataInputStream dis, ObjectInputStream ois) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				byte[] byteArray = new byte[length];
				dis.read(byteArray);
				strReturn = new String(byteArray, utf8Charset);
			}
			return strReturn;
		}

		private String readString(DataInputStream dis, org.jboss.marshalling.Unmarshaller unmarshaller)
				throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				byte[] byteArray = new byte[length];
				unmarshaller.read(byteArray);
				strReturn = new String(byteArray, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, DataOutputStream dos, org.jboss.marshalling.Marshaller marshaller)
				throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private void writeString(String str, DataOutputStream dos, ObjectOutputStream oos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		public void readKeysData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.year_season = dis.readInt();

					this.sport_season = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readKeysData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.year_season = dis.readInt();

					this.sport_season = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeKeysData(ObjectOutputStream dos) {
			try {

				// int

				dos.writeInt(this.year_season);

				// String

				writeString(this.sport_season, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeKeysData(org.jboss.marshalling.Marshaller dos) {
			try {

				// int

				dos.writeInt(this.year_season);

				// String

				writeString(this.sport_season, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		/**
		 * Fill Values data by reading ObjectInputStream.
		 */
		public void readValuesData(DataInputStream dis, ObjectInputStream ois) {
			try {

				int length = 0;

				this.bk_season = readString(dis, ois);

				this.ID_saison = dis.readInt();

				this.climate_type = readString(dis, ois);

			} catch (IOException e) {
				throw new RuntimeException(e);

			}

		}

		public void readValuesData(DataInputStream dis, org.jboss.marshalling.Unmarshaller objectIn) {
			try {
				int length = 0;

				this.bk_season = readString(dis, objectIn);

				this.ID_saison = objectIn.readInt();

				this.climate_type = readString(dis, objectIn);

			} catch (IOException e) {
				throw new RuntimeException(e);

			}

		}

		/**
		 * Return a byte array which represents Values data.
		 */
		public void writeValuesData(DataOutputStream dos, ObjectOutputStream oos) {
			try {

				writeString(this.bk_season, dos, oos);

				dos.writeInt(this.ID_saison);

				writeString(this.climate_type, dos, oos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeValuesData(DataOutputStream dos, org.jboss.marshalling.Marshaller objectOut) {
			try {

				writeString(this.bk_season, dos, objectOut);

				objectOut.writeInt(this.ID_saison);

				writeString(this.climate_type, dos, objectOut);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}

		public boolean supportMarshaller() {
			return true;
		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("bk_season=" + bk_season);
			sb.append(",ID_saison=" + String.valueOf(ID_saison));
			sb.append(",year_season=" + String.valueOf(year_season));
			sb.append(",climate_type=" + climate_type);
			sb.append(",sport_season=" + sport_season);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row26Struct other) {

			int returnValue = -1;

			returnValue = checkNullsAndCompare(this.year_season, other.year_season);
			if (returnValue != 0) {
				return returnValue;
			}

			returnValue = checkNullsAndCompare(this.sport_season, other.sport_season);
			if (returnValue != 0) {
				return returnValue;
			}

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public void tDBInput_6Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tDBInput_6_SUBPROCESS_STATE", 0);

		final boolean execStat = this.execStat;

		String iterateId = "";

		String currentComponent = "";
		java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

		try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { // start the resume
				globalResumeTicket = true;

				row26Struct row26 = new row26Struct();

				/**
				 * [tAdvancedHash_row26 begin ] start
				 */

				ok_Hash.put("tAdvancedHash_row26", false);
				start_Hash.put("tAdvancedHash_row26", System.currentTimeMillis());

				currentComponent = "tAdvancedHash_row26";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row26");
				}

				int tos_count_tAdvancedHash_row26 = 0;

				// connection name:row26
				// source node:tDBInput_6 - inputs:(after_tDBInput_9) outputs:(row26,row26) |
				// target node:tAdvancedHash_row26 - inputs:(row26) outputs:()
				// linked node: tMap_2 -
				// inputs:(row21,row18,row9,row23,row22,row26,row19,row24,row6,row25,row20,row12,row16,row27,row30)
				// outputs:(out3)

				org.talend.designer.components.lookup.common.ICommonLookup.MATCHING_MODE matchingModeEnum_row26 = org.talend.designer.components.lookup.common.ICommonLookup.MATCHING_MODE.FIRST_MATCH;

				org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row26Struct> tHash_Lookup_row26 = org.talend.designer.components.lookup.memory.AdvancedMemoryLookup
						.<row26Struct>getLookup(matchingModeEnum_row26);

				globalMap.put("tHash_Lookup_row26", tHash_Lookup_row26);

				/**
				 * [tAdvancedHash_row26 begin ] stop
				 */

				/**
				 * [tDBInput_6 begin ] start
				 */

				ok_Hash.put("tDBInput_6", false);
				start_Hash.put("tDBInput_6", System.currentTimeMillis());

				currentComponent = "tDBInput_6";

				int tos_count_tDBInput_6 = 0;

				java.util.Calendar calendar_tDBInput_6 = java.util.Calendar.getInstance();
				calendar_tDBInput_6.set(0, 0, 0, 0, 0, 0);
				java.util.Date year0_tDBInput_6 = calendar_tDBInput_6.getTime();
				int nb_line_tDBInput_6 = 0;
				java.sql.Connection conn_tDBInput_6 = null;
				String driverClass_tDBInput_6 = "com.mysql.cj.jdbc.Driver";
				java.lang.Class jdbcclazz_tDBInput_6 = java.lang.Class.forName(driverClass_tDBInput_6);
				String dbUser_tDBInput_6 = "root";

				final String decryptedPassword_tDBInput_6 = routines.system.PasswordEncryptUtil
						.decryptPassword("enc:routine.encryption.key.v1:RrAp8ZmLs8tb5dx7J8FoCN0Qmb4pNf65TesQ9g==");

				String dbPwd_tDBInput_6 = decryptedPassword_tDBInput_6;

				String properties_tDBInput_6 = "noDatetimeStringSync=true&enabledTLSProtocols=TLSv1.2,TLSv1.1,TLSv1";
				if (properties_tDBInput_6 == null || properties_tDBInput_6.trim().length() == 0) {
					properties_tDBInput_6 = "";
				}
				String url_tDBInput_6 = "jdbc:mysql://" + "localhost" + ":" + "4306" + "/" + "dw_padel" + "?"
						+ properties_tDBInput_6;

				conn_tDBInput_6 = java.sql.DriverManager.getConnection(url_tDBInput_6, dbUser_tDBInput_6,
						dbPwd_tDBInput_6);

				java.sql.Statement stmt_tDBInput_6 = conn_tDBInput_6.createStatement();

				String dbquery_tDBInput_6 = "SELECT \n  `dim_saison`.`bk_season`, \n  `dim_saison`.`ID_saison`, \n  `dim_saison`.`year_season`, \n  `dim_saison`.`climat"
						+ "e_type`, \n  `dim_saison`.`sport_season`\nFROM `dim_saison`";

				globalMap.put("tDBInput_6_QUERY", dbquery_tDBInput_6);
				java.sql.ResultSet rs_tDBInput_6 = null;

				try {
					rs_tDBInput_6 = stmt_tDBInput_6.executeQuery(dbquery_tDBInput_6);
					java.sql.ResultSetMetaData rsmd_tDBInput_6 = rs_tDBInput_6.getMetaData();
					int colQtyInRs_tDBInput_6 = rsmd_tDBInput_6.getColumnCount();

					String tmpContent_tDBInput_6 = null;

					while (rs_tDBInput_6.next()) {
						nb_line_tDBInput_6++;

						if (colQtyInRs_tDBInput_6 < 1) {
							row26.bk_season = null;
						} else {

							row26.bk_season = routines.system.JDBCUtil.getString(rs_tDBInput_6, 1, false);
						}
						if (colQtyInRs_tDBInput_6 < 2) {
							row26.ID_saison = 0;
						} else {

							row26.ID_saison = rs_tDBInput_6.getInt(2);
							if (rs_tDBInput_6.wasNull()) {
								throw new RuntimeException("Null value in non-Nullable column");
							}
						}
						if (colQtyInRs_tDBInput_6 < 3) {
							row26.year_season = 0;
						} else {

							row26.year_season = rs_tDBInput_6.getInt(3);
							if (rs_tDBInput_6.wasNull()) {
								throw new RuntimeException("Null value in non-Nullable column");
							}
						}
						if (colQtyInRs_tDBInput_6 < 4) {
							row26.climate_type = null;
						} else {

							row26.climate_type = routines.system.JDBCUtil.getString(rs_tDBInput_6, 4, false);
						}
						if (colQtyInRs_tDBInput_6 < 5) {
							row26.sport_season = null;
						} else {

							row26.sport_season = routines.system.JDBCUtil.getString(rs_tDBInput_6, 5, false);
						}

						/**
						 * [tDBInput_6 begin ] stop
						 */

						/**
						 * [tDBInput_6 main ] start
						 */

						currentComponent = "tDBInput_6";

						tos_count_tDBInput_6++;

						/**
						 * [tDBInput_6 main ] stop
						 */

						/**
						 * [tDBInput_6 process_data_begin ] start
						 */

						currentComponent = "tDBInput_6";

						/**
						 * [tDBInput_6 process_data_begin ] stop
						 */

						/**
						 * [tAdvancedHash_row26 main ] start
						 */

						currentComponent = "tAdvancedHash_row26";

						if (execStat) {
							runStat.updateStatOnConnection(iterateId, 1, 1

									, "row26"

							);
						}

						row26Struct row26_HashRow = new row26Struct();

						row26_HashRow.bk_season = row26.bk_season;

						row26_HashRow.ID_saison = row26.ID_saison;

						row26_HashRow.year_season = row26.year_season;

						row26_HashRow.climate_type = row26.climate_type;

						row26_HashRow.sport_season = row26.sport_season;

						tHash_Lookup_row26.put(row26_HashRow);

						tos_count_tAdvancedHash_row26++;

						/**
						 * [tAdvancedHash_row26 main ] stop
						 */

						/**
						 * [tAdvancedHash_row26 process_data_begin ] start
						 */

						currentComponent = "tAdvancedHash_row26";

						/**
						 * [tAdvancedHash_row26 process_data_begin ] stop
						 */

						/**
						 * [tAdvancedHash_row26 process_data_end ] start
						 */

						currentComponent = "tAdvancedHash_row26";

						/**
						 * [tAdvancedHash_row26 process_data_end ] stop
						 */

						/**
						 * [tDBInput_6 process_data_end ] start
						 */

						currentComponent = "tDBInput_6";

						/**
						 * [tDBInput_6 process_data_end ] stop
						 */

						/**
						 * [tDBInput_6 end ] start
						 */

						currentComponent = "tDBInput_6";

					}
				} finally {
					if (rs_tDBInput_6 != null) {
						rs_tDBInput_6.close();
					}
					if (stmt_tDBInput_6 != null) {
						stmt_tDBInput_6.close();
					}
					if (conn_tDBInput_6 != null && !conn_tDBInput_6.isClosed()) {

						conn_tDBInput_6.close();

						if ("com.mysql.cj.jdbc.Driver".equals((String) globalMap.get("driverClass_"))
								&& routines.system.BundleUtils.inOSGi()) {
							Class.forName("com.mysql.cj.jdbc.AbandonedConnectionCleanupThread")
									.getMethod("checkedShutdown").invoke(null, (Object[]) null);
						}

					}

				}

				globalMap.put("tDBInput_6_NB_LINE", nb_line_tDBInput_6);

				ok_Hash.put("tDBInput_6", true);
				end_Hash.put("tDBInput_6", System.currentTimeMillis());

				/**
				 * [tDBInput_6 end ] stop
				 */

				/**
				 * [tAdvancedHash_row26 end ] start
				 */

				currentComponent = "tAdvancedHash_row26";

				tHash_Lookup_row26.endPut();

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row26");
				}

				ok_Hash.put("tAdvancedHash_row26", true);
				end_Hash.put("tAdvancedHash_row26", System.currentTimeMillis());

				/**
				 * [tAdvancedHash_row26 end ] stop
				 */

			} // end the resume

		} catch (java.lang.Exception e) {

			TalendException te = new TalendException(e, currentComponent, globalMap);

			throw te;
		} catch (java.lang.Error error) {

			runStat.stopThreadStat();

			throw error;
		} finally {

			try {

				/**
				 * [tDBInput_6 finally ] start
				 */

				currentComponent = "tDBInput_6";

				/**
				 * [tDBInput_6 finally ] stop
				 */

				/**
				 * [tAdvancedHash_row26 finally ] start
				 */

				currentComponent = "tAdvancedHash_row26";

				/**
				 * [tAdvancedHash_row26 finally ] stop
				 */

			} catch (java.lang.Exception e) {
				// ignore
			} catch (java.lang.Error error) {
				// ignore
			}
			resourceMap = null;
		}

		globalMap.put("tDBInput_6_SUBPROCESS_STATE", 1);
	}

	public static class row19Struct implements routines.system.IPersistableComparableLookupRow<row19Struct> {
		final static byte[] commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		static byte[] commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		protected static final int DEFAULT_HASHCODE = 1;
		protected static final int PRIME = 31;
		protected int hashCode = DEFAULT_HASHCODE;
		public boolean hashCodeDirty = true;

		public String loopKey;

		public int id_tournament;

		public int getId_tournament() {
			return this.id_tournament;
		}

		public String Tournament_Name;

		public String getTournament_Name() {
			return this.Tournament_Name;
		}

		public String Category;

		public String getCategory() {
			return this.Category;
		}

		public Integer Year;

		public Integer getYear() {
			return this.Year;
		}

		public String Season;

		public String getSeason() {
			return this.Season;
		}

		public String TourKey;

		public String getTourKey() {
			return this.TourKey;
		}

		@Override
		public int hashCode() {
			if (this.hashCodeDirty) {
				final int prime = PRIME;
				int result = DEFAULT_HASHCODE;

				result = prime * result + ((this.Tournament_Name == null) ? 0 : this.Tournament_Name.hashCode());

				this.hashCode = result;
				this.hashCodeDirty = false;
			}
			return this.hashCode;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			final row19Struct other = (row19Struct) obj;

			if (this.Tournament_Name == null) {
				if (other.Tournament_Name != null)
					return false;

			} else if (!this.Tournament_Name.equals(other.Tournament_Name))

				return false;

			return true;
		}

		public void copyDataTo(row19Struct other) {

			other.id_tournament = this.id_tournament;
			other.Tournament_Name = this.Tournament_Name;
			other.Category = this.Category;
			other.Year = this.Year;
			other.Season = this.Season;
			other.TourKey = this.TourKey;

		}

		public void copyKeysDataTo(row19Struct other) {

			other.Tournament_Name = this.Tournament_Name;

		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private String readString(DataInputStream dis, ObjectInputStream ois) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				byte[] byteArray = new byte[length];
				dis.read(byteArray);
				strReturn = new String(byteArray, utf8Charset);
			}
			return strReturn;
		}

		private String readString(DataInputStream dis, org.jboss.marshalling.Unmarshaller unmarshaller)
				throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				byte[] byteArray = new byte[length];
				unmarshaller.read(byteArray);
				strReturn = new String(byteArray, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, DataOutputStream dos, org.jboss.marshalling.Marshaller marshaller)
				throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private void writeString(String str, DataOutputStream dos, ObjectOutputStream oos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private Integer readInteger(DataInputStream dis, ObjectInputStream ois) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(DataInputStream dis, org.jboss.marshalling.Unmarshaller unmarshaller)
				throws IOException {
			Integer intReturn;
			int length = 0;
			length = unmarshaller.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = unmarshaller.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, DataOutputStream dos, ObjectOutputStream oos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, DataOutputStream dos, org.jboss.marshalling.Marshaller marshaller)
				throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		public void readKeysData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.Tournament_Name = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readKeysData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.Tournament_Name = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeKeysData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.Tournament_Name, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeKeysData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.Tournament_Name, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		/**
		 * Fill Values data by reading ObjectInputStream.
		 */
		public void readValuesData(DataInputStream dis, ObjectInputStream ois) {
			try {

				int length = 0;

				this.id_tournament = dis.readInt();

				this.Category = readString(dis, ois);

				this.Year = readInteger(dis, ois);

				this.Season = readString(dis, ois);

				this.TourKey = readString(dis, ois);

			} catch (IOException e) {
				throw new RuntimeException(e);

			}

		}

		public void readValuesData(DataInputStream dis, org.jboss.marshalling.Unmarshaller objectIn) {
			try {
				int length = 0;

				this.id_tournament = objectIn.readInt();

				this.Category = readString(dis, objectIn);

				this.Year = readInteger(dis, objectIn);

				this.Season = readString(dis, objectIn);

				this.TourKey = readString(dis, objectIn);

			} catch (IOException e) {
				throw new RuntimeException(e);

			}

		}

		/**
		 * Return a byte array which represents Values data.
		 */
		public void writeValuesData(DataOutputStream dos, ObjectOutputStream oos) {
			try {

				dos.writeInt(this.id_tournament);

				writeString(this.Category, dos, oos);

				writeInteger(this.Year, dos, oos);

				writeString(this.Season, dos, oos);

				writeString(this.TourKey, dos, oos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeValuesData(DataOutputStream dos, org.jboss.marshalling.Marshaller objectOut) {
			try {

				objectOut.writeInt(this.id_tournament);

				writeString(this.Category, dos, objectOut);

				writeInteger(this.Year, dos, objectOut);

				writeString(this.Season, dos, objectOut);

				writeString(this.TourKey, dos, objectOut);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}

		public boolean supportMarshaller() {
			return true;
		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("id_tournament=" + String.valueOf(id_tournament));
			sb.append(",Tournament_Name=" + Tournament_Name);
			sb.append(",Category=" + Category);
			sb.append(",Year=" + String.valueOf(Year));
			sb.append(",Season=" + Season);
			sb.append(",TourKey=" + TourKey);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row19Struct other) {

			int returnValue = -1;

			returnValue = checkNullsAndCompare(this.Tournament_Name, other.Tournament_Name);
			if (returnValue != 0) {
				return returnValue;
			}

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class row10Struct implements routines.system.IPersistableRow<row10Struct> {
		final static byte[] commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		static byte[] commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[0];

		public int id_tournament;

		public int getId_tournament() {
			return this.id_tournament;
		}

		public String Tournament_Name;

		public String getTournament_Name() {
			return this.Tournament_Name;
		}

		public String Category;

		public String getCategory() {
			return this.Category;
		}

		public Integer Year;

		public Integer getYear() {
			return this.Year;
		}

		public String Season;

		public String getSeason() {
			return this.Season;
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private Integer readInteger(ObjectInputStream dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(org.jboss.marshalling.Unmarshaller dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, ObjectOutputStream dos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.id_tournament = dis.readInt();

					this.Tournament_Name = readString(dis);

					this.Category = readString(dis);

					this.Year = readInteger(dis);

					this.Season = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.id_tournament = dis.readInt();

					this.Tournament_Name = readString(dis);

					this.Category = readString(dis);

					this.Year = readInteger(dis);

					this.Season = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// int

				dos.writeInt(this.id_tournament);

				// String

				writeString(this.Tournament_Name, dos);

				// String

				writeString(this.Category, dos);

				// Integer

				writeInteger(this.Year, dos);

				// String

				writeString(this.Season, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// int

				dos.writeInt(this.id_tournament);

				// String

				writeString(this.Tournament_Name, dos);

				// String

				writeString(this.Category, dos);

				// Integer

				writeInteger(this.Year, dos);

				// String

				writeString(this.Season, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("id_tournament=" + String.valueOf(id_tournament));
			sb.append(",Tournament_Name=" + Tournament_Name);
			sb.append(",Category=" + Category);
			sb.append(",Year=" + String.valueOf(Year));
			sb.append(",Season=" + Season);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row10Struct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public void tDBInput_7Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tDBInput_7_SUBPROCESS_STATE", 0);

		final boolean execStat = this.execStat;

		String iterateId = "";

		String currentComponent = "";
		java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

		try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { // start the resume
				globalResumeTicket = true;

				row10Struct row10 = new row10Struct();
				row19Struct row19 = new row19Struct();

				/**
				 * [tAdvancedHash_row19 begin ] start
				 */

				ok_Hash.put("tAdvancedHash_row19", false);
				start_Hash.put("tAdvancedHash_row19", System.currentTimeMillis());

				currentComponent = "tAdvancedHash_row19";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row19");
				}

				int tos_count_tAdvancedHash_row19 = 0;

				// connection name:row19
				// source node:tJavaRow_8 - inputs:(row10) outputs:(row19,row19) | target
				// node:tAdvancedHash_row19 - inputs:(row19) outputs:()
				// linked node: tMap_2 -
				// inputs:(row21,row18,row9,row23,row22,row26,row19,row24,row6,row25,row20,row12,row16,row27,row30)
				// outputs:(out3)

				org.talend.designer.components.lookup.common.ICommonLookup.MATCHING_MODE matchingModeEnum_row19 = org.talend.designer.components.lookup.common.ICommonLookup.MATCHING_MODE.FIRST_MATCH;

				org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row19Struct> tHash_Lookup_row19 = org.talend.designer.components.lookup.memory.AdvancedMemoryLookup
						.<row19Struct>getLookup(matchingModeEnum_row19);

				globalMap.put("tHash_Lookup_row19", tHash_Lookup_row19);

				/**
				 * [tAdvancedHash_row19 begin ] stop
				 */

				/**
				 * [tJavaRow_8 begin ] start
				 */

				ok_Hash.put("tJavaRow_8", false);
				start_Hash.put("tJavaRow_8", System.currentTimeMillis());

				currentComponent = "tJavaRow_8";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row10");
				}

				int tos_count_tJavaRow_8 = 0;

				int nb_line_tJavaRow_8 = 0;

				/**
				 * [tJavaRow_8 begin ] stop
				 */

				/**
				 * [tDBInput_7 begin ] start
				 */

				ok_Hash.put("tDBInput_7", false);
				start_Hash.put("tDBInput_7", System.currentTimeMillis());

				currentComponent = "tDBInput_7";

				int tos_count_tDBInput_7 = 0;

				java.util.Calendar calendar_tDBInput_7 = java.util.Calendar.getInstance();
				calendar_tDBInput_7.set(0, 0, 0, 0, 0, 0);
				java.util.Date year0_tDBInput_7 = calendar_tDBInput_7.getTime();
				int nb_line_tDBInput_7 = 0;
				java.sql.Connection conn_tDBInput_7 = null;
				String driverClass_tDBInput_7 = "com.mysql.cj.jdbc.Driver";
				java.lang.Class jdbcclazz_tDBInput_7 = java.lang.Class.forName(driverClass_tDBInput_7);
				String dbUser_tDBInput_7 = "root";

				final String decryptedPassword_tDBInput_7 = routines.system.PasswordEncryptUtil
						.decryptPassword("enc:routine.encryption.key.v1:XpVLnlNdW1NoEe/M5z4EpEq5EpaOihGa/dSDjg==");

				String dbPwd_tDBInput_7 = decryptedPassword_tDBInput_7;

				String properties_tDBInput_7 = "noDatetimeStringSync=true&enabledTLSProtocols=TLSv1.2,TLSv1.1,TLSv1";
				if (properties_tDBInput_7 == null || properties_tDBInput_7.trim().length() == 0) {
					properties_tDBInput_7 = "";
				}
				String url_tDBInput_7 = "jdbc:mysql://" + "localhost" + ":" + "4306" + "/" + "dw_padel" + "?"
						+ properties_tDBInput_7;

				conn_tDBInput_7 = java.sql.DriverManager.getConnection(url_tDBInput_7, dbUser_tDBInput_7,
						dbPwd_tDBInput_7);

				java.sql.Statement stmt_tDBInput_7 = conn_tDBInput_7.createStatement();

				String dbquery_tDBInput_7 = "SELECT \n  `dim_tournamentt`.`id_tournament`, \n  `dim_tournamentt`.`Tournament_Name`, \n  `dim_tournamentt`.`Category`, \n"
						+ "  `dim_tournamentt`.`Year`, \n  `dim_tournamentt`.`Season`\nFROM `dim_tournamentt`";

				globalMap.put("tDBInput_7_QUERY", dbquery_tDBInput_7);
				java.sql.ResultSet rs_tDBInput_7 = null;

				try {
					rs_tDBInput_7 = stmt_tDBInput_7.executeQuery(dbquery_tDBInput_7);
					java.sql.ResultSetMetaData rsmd_tDBInput_7 = rs_tDBInput_7.getMetaData();
					int colQtyInRs_tDBInput_7 = rsmd_tDBInput_7.getColumnCount();

					String tmpContent_tDBInput_7 = null;

					while (rs_tDBInput_7.next()) {
						nb_line_tDBInput_7++;

						if (colQtyInRs_tDBInput_7 < 1) {
							row10.id_tournament = 0;
						} else {

							row10.id_tournament = rs_tDBInput_7.getInt(1);
							if (rs_tDBInput_7.wasNull()) {
								throw new RuntimeException("Null value in non-Nullable column");
							}
						}
						if (colQtyInRs_tDBInput_7 < 2) {
							row10.Tournament_Name = null;
						} else {

							row10.Tournament_Name = routines.system.JDBCUtil.getString(rs_tDBInput_7, 2, false);
						}
						if (colQtyInRs_tDBInput_7 < 3) {
							row10.Category = null;
						} else {

							row10.Category = routines.system.JDBCUtil.getString(rs_tDBInput_7, 3, false);
						}
						if (colQtyInRs_tDBInput_7 < 4) {
							row10.Year = null;
						} else {

							row10.Year = rs_tDBInput_7.getInt(4);
							if (rs_tDBInput_7.wasNull()) {
								row10.Year = null;
							}
						}
						if (colQtyInRs_tDBInput_7 < 5) {
							row10.Season = null;
						} else {

							row10.Season = routines.system.JDBCUtil.getString(rs_tDBInput_7, 5, false);
						}

						/**
						 * [tDBInput_7 begin ] stop
						 */

						/**
						 * [tDBInput_7 main ] start
						 */

						currentComponent = "tDBInput_7";

						tos_count_tDBInput_7++;

						/**
						 * [tDBInput_7 main ] stop
						 */

						/**
						 * [tDBInput_7 process_data_begin ] start
						 */

						currentComponent = "tDBInput_7";

						/**
						 * [tDBInput_7 process_data_begin ] stop
						 */

						/**
						 * [tJavaRow_8 main ] start
						 */

						currentComponent = "tJavaRow_8";

						if (execStat) {
							runStat.updateStatOnConnection(iterateId, 1, 1

									, "row10"

							);
						}

						// Copier les colonnes de base
						row19.id_tournament = row10.id_tournament;
						row19.Category = row10.Category;
						row19.Season = row10.Season;
						row19.Year = row10.Year;

// Normalisation du nom du tournoi
						String tournoi = row10.Tournament_Name;

						if (tournoi != null) {
							// 1. Retirer les accents
							tournoi = java.text.Normalizer.normalize(tournoi, java.text.Normalizer.Form.NFD);
							tournoi = tournoi.replaceAll("\\p{InCombiningDiacriticalMarks}+", "");

							// 2. Tout en majuscule
							tournoi = tournoi.toUpperCase();

							// 3. Supprimer les espaces multiples et trim
							tournoi = tournoi.trim().replaceAll("\\s+", " ");

							// 4. Supprimer l'année à la fin si présente
							tournoi = tournoi.replaceAll("\\s\\d{4}$", "");
						}

// Mettre dans la colonne normalisée
						row19.Tournament_Name = tournoi;

// --- Clé temporaire pour jointure ---
						String[] mots = tournoi.split(" ");
						StringBuilder key = new StringBuilder();
						for (String m : mots) {
							// exclure les mots communs qui ne servent pas à identifier le tournoi
							if (!m.matches("MAJOR|OPEN|ROLAND|GARROS|FINALS|SEASON|P1|P2"))
								key.append(m).append(" ");
						}
						row19.TourKey = key.toString().trim(); // juste pour jointure, pas à garder dans DW
						nb_line_tJavaRow_8++;

						tos_count_tJavaRow_8++;

						/**
						 * [tJavaRow_8 main ] stop
						 */

						/**
						 * [tJavaRow_8 process_data_begin ] start
						 */

						currentComponent = "tJavaRow_8";

						/**
						 * [tJavaRow_8 process_data_begin ] stop
						 */

						/**
						 * [tAdvancedHash_row19 main ] start
						 */

						currentComponent = "tAdvancedHash_row19";

						if (execStat) {
							runStat.updateStatOnConnection(iterateId, 1, 1

									, "row19"

							);
						}

						row19Struct row19_HashRow = new row19Struct();

						row19_HashRow.id_tournament = row19.id_tournament;

						row19_HashRow.Tournament_Name = row19.Tournament_Name;

						row19_HashRow.Category = row19.Category;

						row19_HashRow.Year = row19.Year;

						row19_HashRow.Season = row19.Season;

						row19_HashRow.TourKey = row19.TourKey;

						tHash_Lookup_row19.put(row19_HashRow);

						tos_count_tAdvancedHash_row19++;

						/**
						 * [tAdvancedHash_row19 main ] stop
						 */

						/**
						 * [tAdvancedHash_row19 process_data_begin ] start
						 */

						currentComponent = "tAdvancedHash_row19";

						/**
						 * [tAdvancedHash_row19 process_data_begin ] stop
						 */

						/**
						 * [tAdvancedHash_row19 process_data_end ] start
						 */

						currentComponent = "tAdvancedHash_row19";

						/**
						 * [tAdvancedHash_row19 process_data_end ] stop
						 */

						/**
						 * [tJavaRow_8 process_data_end ] start
						 */

						currentComponent = "tJavaRow_8";

						/**
						 * [tJavaRow_8 process_data_end ] stop
						 */

						/**
						 * [tDBInput_7 process_data_end ] start
						 */

						currentComponent = "tDBInput_7";

						/**
						 * [tDBInput_7 process_data_end ] stop
						 */

						/**
						 * [tDBInput_7 end ] start
						 */

						currentComponent = "tDBInput_7";

					}
				} finally {
					if (rs_tDBInput_7 != null) {
						rs_tDBInput_7.close();
					}
					if (stmt_tDBInput_7 != null) {
						stmt_tDBInput_7.close();
					}
					if (conn_tDBInput_7 != null && !conn_tDBInput_7.isClosed()) {

						conn_tDBInput_7.close();

						if ("com.mysql.cj.jdbc.Driver".equals((String) globalMap.get("driverClass_"))
								&& routines.system.BundleUtils.inOSGi()) {
							Class.forName("com.mysql.cj.jdbc.AbandonedConnectionCleanupThread")
									.getMethod("checkedShutdown").invoke(null, (Object[]) null);
						}

					}

				}

				globalMap.put("tDBInput_7_NB_LINE", nb_line_tDBInput_7);

				ok_Hash.put("tDBInput_7", true);
				end_Hash.put("tDBInput_7", System.currentTimeMillis());

				/**
				 * [tDBInput_7 end ] stop
				 */

				/**
				 * [tJavaRow_8 end ] start
				 */

				currentComponent = "tJavaRow_8";

				globalMap.put("tJavaRow_8_NB_LINE", nb_line_tJavaRow_8);
				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row10");
				}

				ok_Hash.put("tJavaRow_8", true);
				end_Hash.put("tJavaRow_8", System.currentTimeMillis());

				/**
				 * [tJavaRow_8 end ] stop
				 */

				/**
				 * [tAdvancedHash_row19 end ] start
				 */

				currentComponent = "tAdvancedHash_row19";

				tHash_Lookup_row19.endPut();

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row19");
				}

				ok_Hash.put("tAdvancedHash_row19", true);
				end_Hash.put("tAdvancedHash_row19", System.currentTimeMillis());

				/**
				 * [tAdvancedHash_row19 end ] stop
				 */

			} // end the resume

		} catch (java.lang.Exception e) {

			TalendException te = new TalendException(e, currentComponent, globalMap);

			throw te;
		} catch (java.lang.Error error) {

			runStat.stopThreadStat();

			throw error;
		} finally {

			try {

				/**
				 * [tDBInput_7 finally ] start
				 */

				currentComponent = "tDBInput_7";

				/**
				 * [tDBInput_7 finally ] stop
				 */

				/**
				 * [tJavaRow_8 finally ] start
				 */

				currentComponent = "tJavaRow_8";

				/**
				 * [tJavaRow_8 finally ] stop
				 */

				/**
				 * [tAdvancedHash_row19 finally ] start
				 */

				currentComponent = "tAdvancedHash_row19";

				/**
				 * [tAdvancedHash_row19 finally ] stop
				 */

			} catch (java.lang.Exception e) {
				// ignore
			} catch (java.lang.Error error) {
				// ignore
			}
			resourceMap = null;
		}

		globalMap.put("tDBInput_7_SUBPROCESS_STATE", 1);
	}

	public static class row24Struct implements routines.system.IPersistableComparableLookupRow<row24Struct> {
		final static byte[] commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		static byte[] commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		protected static final int DEFAULT_HASHCODE = 1;
		protected static final int PRIME = 31;
		protected int hashCode = DEFAULT_HASHCODE;
		public boolean hashCodeDirty = true;

		public String loopKey;

		public int ID_temps;

		public int getID_temps() {
			return this.ID_temps;
		}

		public int year;

		public int getYear() {
			return this.year;
		}

		public String date_complete;

		public String getDate_complete() {
			return this.date_complete;
		}

		public String month;

		public String getMonth() {
			return this.month;
		}

		public int month_number;

		public int getMonth_number() {
			return this.month_number;
		}

		@Override
		public int hashCode() {
			if (this.hashCodeDirty) {
				final int prime = PRIME;
				int result = DEFAULT_HASHCODE;

				result = prime * result + (int) this.year;

				this.hashCode = result;
				this.hashCodeDirty = false;
			}
			return this.hashCode;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			final row24Struct other = (row24Struct) obj;

			if (this.year != other.year)
				return false;

			return true;
		}

		public void copyDataTo(row24Struct other) {

			other.ID_temps = this.ID_temps;
			other.year = this.year;
			other.date_complete = this.date_complete;
			other.month = this.month;
			other.month_number = this.month_number;

		}

		public void copyKeysDataTo(row24Struct other) {

			other.year = this.year;

		}

		private String readString(DataInputStream dis, ObjectInputStream ois) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				byte[] byteArray = new byte[length];
				dis.read(byteArray);
				strReturn = new String(byteArray, utf8Charset);
			}
			return strReturn;
		}

		private String readString(DataInputStream dis, org.jboss.marshalling.Unmarshaller unmarshaller)
				throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				byte[] byteArray = new byte[length];
				unmarshaller.read(byteArray);
				strReturn = new String(byteArray, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, DataOutputStream dos, org.jboss.marshalling.Marshaller marshaller)
				throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private void writeString(String str, DataOutputStream dos, ObjectOutputStream oos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		public void readKeysData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.year = dis.readInt();

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readKeysData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.year = dis.readInt();

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeKeysData(ObjectOutputStream dos) {
			try {

				// int

				dos.writeInt(this.year);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeKeysData(org.jboss.marshalling.Marshaller dos) {
			try {

				// int

				dos.writeInt(this.year);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		/**
		 * Fill Values data by reading ObjectInputStream.
		 */
		public void readValuesData(DataInputStream dis, ObjectInputStream ois) {
			try {

				int length = 0;

				this.ID_temps = dis.readInt();

				this.date_complete = readString(dis, ois);

				this.month = readString(dis, ois);

				this.month_number = dis.readInt();

			} catch (IOException e) {
				throw new RuntimeException(e);

			}

		}

		public void readValuesData(DataInputStream dis, org.jboss.marshalling.Unmarshaller objectIn) {
			try {
				int length = 0;

				this.ID_temps = objectIn.readInt();

				this.date_complete = readString(dis, objectIn);

				this.month = readString(dis, objectIn);

				this.month_number = objectIn.readInt();

			} catch (IOException e) {
				throw new RuntimeException(e);

			}

		}

		/**
		 * Return a byte array which represents Values data.
		 */
		public void writeValuesData(DataOutputStream dos, ObjectOutputStream oos) {
			try {

				dos.writeInt(this.ID_temps);

				writeString(this.date_complete, dos, oos);

				writeString(this.month, dos, oos);

				dos.writeInt(this.month_number);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeValuesData(DataOutputStream dos, org.jboss.marshalling.Marshaller objectOut) {
			try {

				objectOut.writeInt(this.ID_temps);

				writeString(this.date_complete, dos, objectOut);

				writeString(this.month, dos, objectOut);

				objectOut.writeInt(this.month_number);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}

		public boolean supportMarshaller() {
			return true;
		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("ID_temps=" + String.valueOf(ID_temps));
			sb.append(",year=" + String.valueOf(year));
			sb.append(",date_complete=" + date_complete);
			sb.append(",month=" + month);
			sb.append(",month_number=" + String.valueOf(month_number));
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row24Struct other) {

			int returnValue = -1;

			returnValue = checkNullsAndCompare(this.year, other.year);
			if (returnValue != 0) {
				return returnValue;
			}

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public void tDBInput_8Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tDBInput_8_SUBPROCESS_STATE", 0);

		final boolean execStat = this.execStat;

		String iterateId = "";

		String currentComponent = "";
		java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

		try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { // start the resume
				globalResumeTicket = true;

				row24Struct row24 = new row24Struct();

				/**
				 * [tAdvancedHash_row24 begin ] start
				 */

				ok_Hash.put("tAdvancedHash_row24", false);
				start_Hash.put("tAdvancedHash_row24", System.currentTimeMillis());

				currentComponent = "tAdvancedHash_row24";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row24");
				}

				int tos_count_tAdvancedHash_row24 = 0;

				// connection name:row24
				// source node:tDBInput_8 - inputs:(after_tDBInput_9) outputs:(row24,row24) |
				// target node:tAdvancedHash_row24 - inputs:(row24) outputs:()
				// linked node: tMap_2 -
				// inputs:(row21,row18,row9,row23,row22,row26,row19,row24,row6,row25,row20,row12,row16,row27,row30)
				// outputs:(out3)

				org.talend.designer.components.lookup.common.ICommonLookup.MATCHING_MODE matchingModeEnum_row24 = org.talend.designer.components.lookup.common.ICommonLookup.MATCHING_MODE.FIRST_MATCH;

				org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row24Struct> tHash_Lookup_row24 = org.talend.designer.components.lookup.memory.AdvancedMemoryLookup
						.<row24Struct>getLookup(matchingModeEnum_row24);

				globalMap.put("tHash_Lookup_row24", tHash_Lookup_row24);

				/**
				 * [tAdvancedHash_row24 begin ] stop
				 */

				/**
				 * [tDBInput_8 begin ] start
				 */

				ok_Hash.put("tDBInput_8", false);
				start_Hash.put("tDBInput_8", System.currentTimeMillis());

				currentComponent = "tDBInput_8";

				int tos_count_tDBInput_8 = 0;

				java.util.Calendar calendar_tDBInput_8 = java.util.Calendar.getInstance();
				calendar_tDBInput_8.set(0, 0, 0, 0, 0, 0);
				java.util.Date year0_tDBInput_8 = calendar_tDBInput_8.getTime();
				int nb_line_tDBInput_8 = 0;
				java.sql.Connection conn_tDBInput_8 = null;
				String driverClass_tDBInput_8 = "com.mysql.cj.jdbc.Driver";
				java.lang.Class jdbcclazz_tDBInput_8 = java.lang.Class.forName(driverClass_tDBInput_8);
				String dbUser_tDBInput_8 = "root";

				final String decryptedPassword_tDBInput_8 = routines.system.PasswordEncryptUtil
						.decryptPassword("enc:routine.encryption.key.v1:dC44bq2RR01HVlWpRR1wbgqtCa1eL8BDOmYiHw==");

				String dbPwd_tDBInput_8 = decryptedPassword_tDBInput_8;

				String properties_tDBInput_8 = "noDatetimeStringSync=true&enabledTLSProtocols=TLSv1.2,TLSv1.1,TLSv1";
				if (properties_tDBInput_8 == null || properties_tDBInput_8.trim().length() == 0) {
					properties_tDBInput_8 = "";
				}
				String url_tDBInput_8 = "jdbc:mysql://" + "localhost" + ":" + "4306" + "/" + "dw_padel" + "?"
						+ properties_tDBInput_8;

				conn_tDBInput_8 = java.sql.DriverManager.getConnection(url_tDBInput_8, dbUser_tDBInput_8,
						dbPwd_tDBInput_8);

				java.sql.Statement stmt_tDBInput_8 = conn_tDBInput_8.createStatement();

				String dbquery_tDBInput_8 = "SELECT \n  `dim_temps`.`ID_temps`, \n  `dim_temps`.`year`, \n  `dim_temps`.`date_complete`, \n  `dim_temps`.`month`, \n  `di"
						+ "m_temps`.`month_number`\nFROM `dim_temps`";

				globalMap.put("tDBInput_8_QUERY", dbquery_tDBInput_8);
				java.sql.ResultSet rs_tDBInput_8 = null;

				try {
					rs_tDBInput_8 = stmt_tDBInput_8.executeQuery(dbquery_tDBInput_8);
					java.sql.ResultSetMetaData rsmd_tDBInput_8 = rs_tDBInput_8.getMetaData();
					int colQtyInRs_tDBInput_8 = rsmd_tDBInput_8.getColumnCount();

					String tmpContent_tDBInput_8 = null;

					while (rs_tDBInput_8.next()) {
						nb_line_tDBInput_8++;

						if (colQtyInRs_tDBInput_8 < 1) {
							row24.ID_temps = 0;
						} else {

							row24.ID_temps = rs_tDBInput_8.getInt(1);
							if (rs_tDBInput_8.wasNull()) {
								throw new RuntimeException("Null value in non-Nullable column");
							}
						}
						if (colQtyInRs_tDBInput_8 < 2) {
							row24.year = 0;
						} else {

							row24.year = rs_tDBInput_8.getInt(2);
							if (rs_tDBInput_8.wasNull()) {
								throw new RuntimeException("Null value in non-Nullable column");
							}
						}
						if (colQtyInRs_tDBInput_8 < 3) {
							row24.date_complete = null;
						} else {

							row24.date_complete = routines.system.JDBCUtil.getString(rs_tDBInput_8, 3, false);
						}
						if (colQtyInRs_tDBInput_8 < 4) {
							row24.month = null;
						} else {

							row24.month = routines.system.JDBCUtil.getString(rs_tDBInput_8, 4, false);
						}
						if (colQtyInRs_tDBInput_8 < 5) {
							row24.month_number = 0;
						} else {

							row24.month_number = rs_tDBInput_8.getInt(5);
							if (rs_tDBInput_8.wasNull()) {
								throw new RuntimeException("Null value in non-Nullable column");
							}
						}

						/**
						 * [tDBInput_8 begin ] stop
						 */

						/**
						 * [tDBInput_8 main ] start
						 */

						currentComponent = "tDBInput_8";

						tos_count_tDBInput_8++;

						/**
						 * [tDBInput_8 main ] stop
						 */

						/**
						 * [tDBInput_8 process_data_begin ] start
						 */

						currentComponent = "tDBInput_8";

						/**
						 * [tDBInput_8 process_data_begin ] stop
						 */

						/**
						 * [tAdvancedHash_row24 main ] start
						 */

						currentComponent = "tAdvancedHash_row24";

						if (execStat) {
							runStat.updateStatOnConnection(iterateId, 1, 1

									, "row24"

							);
						}

						row24Struct row24_HashRow = new row24Struct();

						row24_HashRow.ID_temps = row24.ID_temps;

						row24_HashRow.year = row24.year;

						row24_HashRow.date_complete = row24.date_complete;

						row24_HashRow.month = row24.month;

						row24_HashRow.month_number = row24.month_number;

						tHash_Lookup_row24.put(row24_HashRow);

						tos_count_tAdvancedHash_row24++;

						/**
						 * [tAdvancedHash_row24 main ] stop
						 */

						/**
						 * [tAdvancedHash_row24 process_data_begin ] start
						 */

						currentComponent = "tAdvancedHash_row24";

						/**
						 * [tAdvancedHash_row24 process_data_begin ] stop
						 */

						/**
						 * [tAdvancedHash_row24 process_data_end ] start
						 */

						currentComponent = "tAdvancedHash_row24";

						/**
						 * [tAdvancedHash_row24 process_data_end ] stop
						 */

						/**
						 * [tDBInput_8 process_data_end ] start
						 */

						currentComponent = "tDBInput_8";

						/**
						 * [tDBInput_8 process_data_end ] stop
						 */

						/**
						 * [tDBInput_8 end ] start
						 */

						currentComponent = "tDBInput_8";

					}
				} finally {
					if (rs_tDBInput_8 != null) {
						rs_tDBInput_8.close();
					}
					if (stmt_tDBInput_8 != null) {
						stmt_tDBInput_8.close();
					}
					if (conn_tDBInput_8 != null && !conn_tDBInput_8.isClosed()) {

						conn_tDBInput_8.close();

						if ("com.mysql.cj.jdbc.Driver".equals((String) globalMap.get("driverClass_"))
								&& routines.system.BundleUtils.inOSGi()) {
							Class.forName("com.mysql.cj.jdbc.AbandonedConnectionCleanupThread")
									.getMethod("checkedShutdown").invoke(null, (Object[]) null);
						}

					}

				}

				globalMap.put("tDBInput_8_NB_LINE", nb_line_tDBInput_8);

				ok_Hash.put("tDBInput_8", true);
				end_Hash.put("tDBInput_8", System.currentTimeMillis());

				/**
				 * [tDBInput_8 end ] stop
				 */

				/**
				 * [tAdvancedHash_row24 end ] start
				 */

				currentComponent = "tAdvancedHash_row24";

				tHash_Lookup_row24.endPut();

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row24");
				}

				ok_Hash.put("tAdvancedHash_row24", true);
				end_Hash.put("tAdvancedHash_row24", System.currentTimeMillis());

				/**
				 * [tAdvancedHash_row24 end ] stop
				 */

			} // end the resume

		} catch (java.lang.Exception e) {

			TalendException te = new TalendException(e, currentComponent, globalMap);

			throw te;
		} catch (java.lang.Error error) {

			runStat.stopThreadStat();

			throw error;
		} finally {

			try {

				/**
				 * [tDBInput_8 finally ] start
				 */

				currentComponent = "tDBInput_8";

				/**
				 * [tDBInput_8 finally ] stop
				 */

				/**
				 * [tAdvancedHash_row24 finally ] start
				 */

				currentComponent = "tAdvancedHash_row24";

				/**
				 * [tAdvancedHash_row24 finally ] stop
				 */

			} catch (java.lang.Exception e) {
				// ignore
			} catch (java.lang.Error error) {
				// ignore
			}
			resourceMap = null;
		}

		globalMap.put("tDBInput_8_SUBPROCESS_STATE", 1);
	}

	public static class out3Struct implements routines.system.IPersistableRow<out3Struct> {
		final static byte[] commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		static byte[] commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[0];

		public Integer id_Fact;

		public Integer getId_Fact() {
			return this.id_Fact;
		}

		public int ID_player;

		public int getID_player() {
			return this.ID_player;
		}

		public int id_budget;

		public int getId_budget() {
			return this.id_budget;
		}

		public int ID_equipement;

		public int getID_equipement() {
			return this.ID_equipement;
		}

		public int id_saison;

		public int getId_saison() {
			return this.id_saison;
		}

		public int ID_temps;

		public int getID_temps() {
			return this.ID_temps;
		}

		public int id_tournament;

		public int getId_tournament() {
			return this.id_tournament;
		}

		public BigDecimal points;

		public BigDecimal getPoints() {
			return this.points;
		}

		public Integer Year;

		public Integer getYear() {
			return this.Year;
		}

		public BigDecimal WINS_per_match;

		public BigDecimal getWINS_per_match() {
			return this.WINS_per_match;
		}

		public String Tier;

		public String getTier() {
			return this.Tier;
		}

		public Integer matchs_joues;

		public Integer getMatchs_joues() {
			return this.matchs_joues;
		}

		public Integer victoires;

		public Integer getVictoires() {
			return this.victoires;
		}

		public Integer classement_mondial;

		public Integer getClassement_mondial() {
			return this.classement_mondial;
		}

		public String Abonnes_Instagram_Novembre_2025;

		public String getAbonnes_Instagram_Novembre_2025() {
			return this.Abonnes_Instagram_Novembre_2025;
		}

		public int ID_location;

		public int getID_location() {
			return this.ID_location;
		}

		public int ID_Sponsor;

		public int getID_Sponsor() {
			return this.ID_Sponsor;
		}

		public BigDecimal price;

		public BigDecimal getPrice() {
			return this.price;
		}

		public BigDecimal real_cost_min;

		public BigDecimal getReal_cost_min() {
			return this.real_cost_min;
		}

		public BigDecimal real_cost_max;

		public BigDecimal getReal_cost_max() {
			return this.real_cost_max;
		}

		public BigDecimal prize_money_min;

		public BigDecimal getPrize_money_min() {
			return this.prize_money_min;
		}

		public BigDecimal prize_money_max;

		public BigDecimal getPrize_money_max() {
			return this.prize_money_max;
		}

		public Integer Nombre_de_spectateurs;

		public Integer getNombre_de_spectateurs() {
			return this.Nombre_de_spectateurs;
		}

		private Integer readInteger(ObjectInputStream dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(org.jboss.marshalling.Unmarshaller dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, ObjectOutputStream dos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.id_Fact = readInteger(dis);

					this.ID_player = dis.readInt();

					this.id_budget = dis.readInt();

					this.ID_equipement = dis.readInt();

					this.id_saison = dis.readInt();

					this.ID_temps = dis.readInt();

					this.id_tournament = dis.readInt();

					this.points = (BigDecimal) dis.readObject();

					this.Year = readInteger(dis);

					this.WINS_per_match = (BigDecimal) dis.readObject();

					this.Tier = readString(dis);

					this.matchs_joues = readInteger(dis);

					this.victoires = readInteger(dis);

					this.classement_mondial = readInteger(dis);

					this.Abonnes_Instagram_Novembre_2025 = readString(dis);

					this.ID_location = dis.readInt();

					this.ID_Sponsor = dis.readInt();

					this.price = (BigDecimal) dis.readObject();

					this.real_cost_min = (BigDecimal) dis.readObject();

					this.real_cost_max = (BigDecimal) dis.readObject();

					this.prize_money_min = (BigDecimal) dis.readObject();

					this.prize_money_max = (BigDecimal) dis.readObject();

					this.Nombre_de_spectateurs = readInteger(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				} catch (ClassNotFoundException eCNFE) {
					throw new RuntimeException(eCNFE);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.id_Fact = readInteger(dis);

					this.ID_player = dis.readInt();

					this.id_budget = dis.readInt();

					this.ID_equipement = dis.readInt();

					this.id_saison = dis.readInt();

					this.ID_temps = dis.readInt();

					this.id_tournament = dis.readInt();

					this.points = (BigDecimal) dis.readObject();

					this.Year = readInteger(dis);

					this.WINS_per_match = (BigDecimal) dis.readObject();

					this.Tier = readString(dis);

					this.matchs_joues = readInteger(dis);

					this.victoires = readInteger(dis);

					this.classement_mondial = readInteger(dis);

					this.Abonnes_Instagram_Novembre_2025 = readString(dis);

					this.ID_location = dis.readInt();

					this.ID_Sponsor = dis.readInt();

					this.price = (BigDecimal) dis.readObject();

					this.real_cost_min = (BigDecimal) dis.readObject();

					this.real_cost_max = (BigDecimal) dis.readObject();

					this.prize_money_min = (BigDecimal) dis.readObject();

					this.prize_money_max = (BigDecimal) dis.readObject();

					this.Nombre_de_spectateurs = readInteger(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				} catch (ClassNotFoundException eCNFE) {
					throw new RuntimeException(eCNFE);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// Integer

				writeInteger(this.id_Fact, dos);

				// int

				dos.writeInt(this.ID_player);

				// int

				dos.writeInt(this.id_budget);

				// int

				dos.writeInt(this.ID_equipement);

				// int

				dos.writeInt(this.id_saison);

				// int

				dos.writeInt(this.ID_temps);

				// int

				dos.writeInt(this.id_tournament);

				// BigDecimal

				dos.writeObject(this.points);

				// Integer

				writeInteger(this.Year, dos);

				// BigDecimal

				dos.writeObject(this.WINS_per_match);

				// String

				writeString(this.Tier, dos);

				// Integer

				writeInteger(this.matchs_joues, dos);

				// Integer

				writeInteger(this.victoires, dos);

				// Integer

				writeInteger(this.classement_mondial, dos);

				// String

				writeString(this.Abonnes_Instagram_Novembre_2025, dos);

				// int

				dos.writeInt(this.ID_location);

				// int

				dos.writeInt(this.ID_Sponsor);

				// BigDecimal

				dos.writeObject(this.price);

				// BigDecimal

				dos.writeObject(this.real_cost_min);

				// BigDecimal

				dos.writeObject(this.real_cost_max);

				// BigDecimal

				dos.writeObject(this.prize_money_min);

				// BigDecimal

				dos.writeObject(this.prize_money_max);

				// Integer

				writeInteger(this.Nombre_de_spectateurs, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// Integer

				writeInteger(this.id_Fact, dos);

				// int

				dos.writeInt(this.ID_player);

				// int

				dos.writeInt(this.id_budget);

				// int

				dos.writeInt(this.ID_equipement);

				// int

				dos.writeInt(this.id_saison);

				// int

				dos.writeInt(this.ID_temps);

				// int

				dos.writeInt(this.id_tournament);

				// BigDecimal

				dos.writeObject(this.points);

				// Integer

				writeInteger(this.Year, dos);

				// BigDecimal

				dos.writeObject(this.WINS_per_match);

				// String

				writeString(this.Tier, dos);

				// Integer

				writeInteger(this.matchs_joues, dos);

				// Integer

				writeInteger(this.victoires, dos);

				// Integer

				writeInteger(this.classement_mondial, dos);

				// String

				writeString(this.Abonnes_Instagram_Novembre_2025, dos);

				// int

				dos.writeInt(this.ID_location);

				// int

				dos.writeInt(this.ID_Sponsor);

				// BigDecimal

				dos.writeObject(this.price);

				// BigDecimal

				dos.writeObject(this.real_cost_min);

				// BigDecimal

				dos.writeObject(this.real_cost_max);

				// BigDecimal

				dos.writeObject(this.prize_money_min);

				// BigDecimal

				dos.writeObject(this.prize_money_max);

				// Integer

				writeInteger(this.Nombre_de_spectateurs, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("id_Fact=" + String.valueOf(id_Fact));
			sb.append(",ID_player=" + String.valueOf(ID_player));
			sb.append(",id_budget=" + String.valueOf(id_budget));
			sb.append(",ID_equipement=" + String.valueOf(ID_equipement));
			sb.append(",id_saison=" + String.valueOf(id_saison));
			sb.append(",ID_temps=" + String.valueOf(ID_temps));
			sb.append(",id_tournament=" + String.valueOf(id_tournament));
			sb.append(",points=" + String.valueOf(points));
			sb.append(",Year=" + String.valueOf(Year));
			sb.append(",WINS_per_match=" + String.valueOf(WINS_per_match));
			sb.append(",Tier=" + Tier);
			sb.append(",matchs_joues=" + String.valueOf(matchs_joues));
			sb.append(",victoires=" + String.valueOf(victoires));
			sb.append(",classement_mondial=" + String.valueOf(classement_mondial));
			sb.append(",Abonnes_Instagram_Novembre_2025=" + Abonnes_Instagram_Novembre_2025);
			sb.append(",ID_location=" + String.valueOf(ID_location));
			sb.append(",ID_Sponsor=" + String.valueOf(ID_Sponsor));
			sb.append(",price=" + String.valueOf(price));
			sb.append(",real_cost_min=" + String.valueOf(real_cost_min));
			sb.append(",real_cost_max=" + String.valueOf(real_cost_max));
			sb.append(",prize_money_min=" + String.valueOf(prize_money_min));
			sb.append(",prize_money_max=" + String.valueOf(prize_money_max));
			sb.append(",Nombre_de_spectateurs=" + String.valueOf(Nombre_de_spectateurs));
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(out3Struct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class row6Struct implements routines.system.IPersistableRow<row6Struct> {
		final static byte[] commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		static byte[] commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[0];

		public Integer position;

		public Integer getPosition() {
			return this.position;
		}

		public BigDecimal seed;

		public BigDecimal getSeed() {
			return this.seed;
		}

		public String player;

		public String getPlayer() {
			return this.player;
		}

		public String nat;

		public String getNat() {
			return this.nat;
		}

		public String round_search;

		public String getRound_search() {
			return this.round_search;
		}

		public String last_score;

		public String getLast_score() {
			return this.last_score;
		}

		public BigDecimal points;

		public BigDecimal getPoints() {
			return this.points;
		}

		public String status;

		public String getStatus() {
			return this.status;
		}

		public String main_draw;

		public String getMain_draw() {
			return this.main_draw;
		}

		public String date;

		public String getDate() {
			return this.date;
		}

		public String tournament_name;

		public String getTournament_name() {
			return this.tournament_name;
		}

		public String location;

		public String getLocation() {
			return this.location;
		}

		public BigDecimal prize;

		public BigDecimal getPrize() {
			return this.prize;
		}

		private Integer readInteger(ObjectInputStream dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(org.jboss.marshalling.Unmarshaller dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, ObjectOutputStream dos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.position = readInteger(dis);

					this.seed = (BigDecimal) dis.readObject();

					this.player = readString(dis);

					this.nat = readString(dis);

					this.round_search = readString(dis);

					this.last_score = readString(dis);

					this.points = (BigDecimal) dis.readObject();

					this.status = readString(dis);

					this.main_draw = readString(dis);

					this.date = readString(dis);

					this.tournament_name = readString(dis);

					this.location = readString(dis);

					this.prize = (BigDecimal) dis.readObject();

				} catch (IOException e) {
					throw new RuntimeException(e);

				} catch (ClassNotFoundException eCNFE) {
					throw new RuntimeException(eCNFE);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.position = readInteger(dis);

					this.seed = (BigDecimal) dis.readObject();

					this.player = readString(dis);

					this.nat = readString(dis);

					this.round_search = readString(dis);

					this.last_score = readString(dis);

					this.points = (BigDecimal) dis.readObject();

					this.status = readString(dis);

					this.main_draw = readString(dis);

					this.date = readString(dis);

					this.tournament_name = readString(dis);

					this.location = readString(dis);

					this.prize = (BigDecimal) dis.readObject();

				} catch (IOException e) {
					throw new RuntimeException(e);

				} catch (ClassNotFoundException eCNFE) {
					throw new RuntimeException(eCNFE);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// Integer

				writeInteger(this.position, dos);

				// BigDecimal

				dos.writeObject(this.seed);

				// String

				writeString(this.player, dos);

				// String

				writeString(this.nat, dos);

				// String

				writeString(this.round_search, dos);

				// String

				writeString(this.last_score, dos);

				// BigDecimal

				dos.writeObject(this.points);

				// String

				writeString(this.status, dos);

				// String

				writeString(this.main_draw, dos);

				// String

				writeString(this.date, dos);

				// String

				writeString(this.tournament_name, dos);

				// String

				writeString(this.location, dos);

				// BigDecimal

				dos.writeObject(this.prize);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// Integer

				writeInteger(this.position, dos);

				// BigDecimal

				dos.writeObject(this.seed);

				// String

				writeString(this.player, dos);

				// String

				writeString(this.nat, dos);

				// String

				writeString(this.round_search, dos);

				// String

				writeString(this.last_score, dos);

				// BigDecimal

				dos.writeObject(this.points);

				// String

				writeString(this.status, dos);

				// String

				writeString(this.main_draw, dos);

				// String

				writeString(this.date, dos);

				// String

				writeString(this.tournament_name, dos);

				// String

				writeString(this.location, dos);

				// BigDecimal

				dos.writeObject(this.prize);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("position=" + String.valueOf(position));
			sb.append(",seed=" + String.valueOf(seed));
			sb.append(",player=" + player);
			sb.append(",nat=" + nat);
			sb.append(",round_search=" + round_search);
			sb.append(",last_score=" + last_score);
			sb.append(",points=" + String.valueOf(points));
			sb.append(",status=" + status);
			sb.append(",main_draw=" + main_draw);
			sb.append(",date=" + date);
			sb.append(",tournament_name=" + tournament_name);
			sb.append(",location=" + location);
			sb.append(",prize=" + String.valueOf(prize));
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row6Struct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class row5Struct implements routines.system.IPersistableRow<row5Struct> {
		final static byte[] commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		static byte[] commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[0];

		public Integer position;

		public Integer getPosition() {
			return this.position;
		}

		public BigDecimal seed;

		public BigDecimal getSeed() {
			return this.seed;
		}

		public String player;

		public String getPlayer() {
			return this.player;
		}

		public String nat;

		public String getNat() {
			return this.nat;
		}

		public String round_search;

		public String getRound_search() {
			return this.round_search;
		}

		public String last_score;

		public String getLast_score() {
			return this.last_score;
		}

		public BigDecimal points;

		public BigDecimal getPoints() {
			return this.points;
		}

		public String status;

		public String getStatus() {
			return this.status;
		}

		public String main_draw;

		public String getMain_draw() {
			return this.main_draw;
		}

		public String date;

		public String getDate() {
			return this.date;
		}

		public String tournament_name;

		public String getTournament_name() {
			return this.tournament_name;
		}

		public String location;

		public String getLocation() {
			return this.location;
		}

		public BigDecimal prize;

		public BigDecimal getPrize() {
			return this.prize;
		}

		private Integer readInteger(ObjectInputStream dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(org.jboss.marshalling.Unmarshaller dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, ObjectOutputStream dos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.position = readInteger(dis);

					this.seed = (BigDecimal) dis.readObject();

					this.player = readString(dis);

					this.nat = readString(dis);

					this.round_search = readString(dis);

					this.last_score = readString(dis);

					this.points = (BigDecimal) dis.readObject();

					this.status = readString(dis);

					this.main_draw = readString(dis);

					this.date = readString(dis);

					this.tournament_name = readString(dis);

					this.location = readString(dis);

					this.prize = (BigDecimal) dis.readObject();

				} catch (IOException e) {
					throw new RuntimeException(e);

				} catch (ClassNotFoundException eCNFE) {
					throw new RuntimeException(eCNFE);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.position = readInteger(dis);

					this.seed = (BigDecimal) dis.readObject();

					this.player = readString(dis);

					this.nat = readString(dis);

					this.round_search = readString(dis);

					this.last_score = readString(dis);

					this.points = (BigDecimal) dis.readObject();

					this.status = readString(dis);

					this.main_draw = readString(dis);

					this.date = readString(dis);

					this.tournament_name = readString(dis);

					this.location = readString(dis);

					this.prize = (BigDecimal) dis.readObject();

				} catch (IOException e) {
					throw new RuntimeException(e);

				} catch (ClassNotFoundException eCNFE) {
					throw new RuntimeException(eCNFE);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// Integer

				writeInteger(this.position, dos);

				// BigDecimal

				dos.writeObject(this.seed);

				// String

				writeString(this.player, dos);

				// String

				writeString(this.nat, dos);

				// String

				writeString(this.round_search, dos);

				// String

				writeString(this.last_score, dos);

				// BigDecimal

				dos.writeObject(this.points);

				// String

				writeString(this.status, dos);

				// String

				writeString(this.main_draw, dos);

				// String

				writeString(this.date, dos);

				// String

				writeString(this.tournament_name, dos);

				// String

				writeString(this.location, dos);

				// BigDecimal

				dos.writeObject(this.prize);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// Integer

				writeInteger(this.position, dos);

				// BigDecimal

				dos.writeObject(this.seed);

				// String

				writeString(this.player, dos);

				// String

				writeString(this.nat, dos);

				// String

				writeString(this.round_search, dos);

				// String

				writeString(this.last_score, dos);

				// BigDecimal

				dos.writeObject(this.points);

				// String

				writeString(this.status, dos);

				// String

				writeString(this.main_draw, dos);

				// String

				writeString(this.date, dos);

				// String

				writeString(this.tournament_name, dos);

				// String

				writeString(this.location, dos);

				// BigDecimal

				dos.writeObject(this.prize);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("position=" + String.valueOf(position));
			sb.append(",seed=" + String.valueOf(seed));
			sb.append(",player=" + player);
			sb.append(",nat=" + nat);
			sb.append(",round_search=" + round_search);
			sb.append(",last_score=" + last_score);
			sb.append(",points=" + String.valueOf(points));
			sb.append(",status=" + status);
			sb.append(",main_draw=" + main_draw);
			sb.append(",date=" + date);
			sb.append(",tournament_name=" + tournament_name);
			sb.append(",location=" + location);
			sb.append(",prize=" + String.valueOf(prize));
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row5Struct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class out1Struct implements routines.system.IPersistableRow<out1Struct> {
		final static byte[] commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		static byte[] commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[0];

		public Integer position;

		public Integer getPosition() {
			return this.position;
		}

		public BigDecimal seed;

		public BigDecimal getSeed() {
			return this.seed;
		}

		public String player;

		public String getPlayer() {
			return this.player;
		}

		public String nat;

		public String getNat() {
			return this.nat;
		}

		public String round_search;

		public String getRound_search() {
			return this.round_search;
		}

		public String last_score;

		public String getLast_score() {
			return this.last_score;
		}

		public BigDecimal points;

		public BigDecimal getPoints() {
			return this.points;
		}

		public String status;

		public String getStatus() {
			return this.status;
		}

		public String main_draw;

		public String getMain_draw() {
			return this.main_draw;
		}

		public String date;

		public String getDate() {
			return this.date;
		}

		public String tournament_name;

		public String getTournament_name() {
			return this.tournament_name;
		}

		public String location;

		public String getLocation() {
			return this.location;
		}

		public BigDecimal prize;

		public BigDecimal getPrize() {
			return this.prize;
		}

		private Integer readInteger(ObjectInputStream dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(org.jboss.marshalling.Unmarshaller dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, ObjectOutputStream dos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.position = readInteger(dis);

					this.seed = (BigDecimal) dis.readObject();

					this.player = readString(dis);

					this.nat = readString(dis);

					this.round_search = readString(dis);

					this.last_score = readString(dis);

					this.points = (BigDecimal) dis.readObject();

					this.status = readString(dis);

					this.main_draw = readString(dis);

					this.date = readString(dis);

					this.tournament_name = readString(dis);

					this.location = readString(dis);

					this.prize = (BigDecimal) dis.readObject();

				} catch (IOException e) {
					throw new RuntimeException(e);

				} catch (ClassNotFoundException eCNFE) {
					throw new RuntimeException(eCNFE);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.position = readInteger(dis);

					this.seed = (BigDecimal) dis.readObject();

					this.player = readString(dis);

					this.nat = readString(dis);

					this.round_search = readString(dis);

					this.last_score = readString(dis);

					this.points = (BigDecimal) dis.readObject();

					this.status = readString(dis);

					this.main_draw = readString(dis);

					this.date = readString(dis);

					this.tournament_name = readString(dis);

					this.location = readString(dis);

					this.prize = (BigDecimal) dis.readObject();

				} catch (IOException e) {
					throw new RuntimeException(e);

				} catch (ClassNotFoundException eCNFE) {
					throw new RuntimeException(eCNFE);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// Integer

				writeInteger(this.position, dos);

				// BigDecimal

				dos.writeObject(this.seed);

				// String

				writeString(this.player, dos);

				// String

				writeString(this.nat, dos);

				// String

				writeString(this.round_search, dos);

				// String

				writeString(this.last_score, dos);

				// BigDecimal

				dos.writeObject(this.points);

				// String

				writeString(this.status, dos);

				// String

				writeString(this.main_draw, dos);

				// String

				writeString(this.date, dos);

				// String

				writeString(this.tournament_name, dos);

				// String

				writeString(this.location, dos);

				// BigDecimal

				dos.writeObject(this.prize);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// Integer

				writeInteger(this.position, dos);

				// BigDecimal

				dos.writeObject(this.seed);

				// String

				writeString(this.player, dos);

				// String

				writeString(this.nat, dos);

				// String

				writeString(this.round_search, dos);

				// String

				writeString(this.last_score, dos);

				// BigDecimal

				dos.writeObject(this.points);

				// String

				writeString(this.status, dos);

				// String

				writeString(this.main_draw, dos);

				// String

				writeString(this.date, dos);

				// String

				writeString(this.tournament_name, dos);

				// String

				writeString(this.location, dos);

				// BigDecimal

				dos.writeObject(this.prize);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("position=" + String.valueOf(position));
			sb.append(",seed=" + String.valueOf(seed));
			sb.append(",player=" + player);
			sb.append(",nat=" + nat);
			sb.append(",round_search=" + round_search);
			sb.append(",last_score=" + last_score);
			sb.append(",points=" + String.valueOf(points));
			sb.append(",status=" + status);
			sb.append(",main_draw=" + main_draw);
			sb.append(",date=" + date);
			sb.append(",tournament_name=" + tournament_name);
			sb.append(",location=" + location);
			sb.append(",prize=" + String.valueOf(prize));
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(out1Struct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class row1Struct implements routines.system.IPersistableRow<row1Struct> {
		final static byte[] commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		static byte[] commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[0];

		public Integer position;

		public Integer getPosition() {
			return this.position;
		}

		public BigDecimal seed;

		public BigDecimal getSeed() {
			return this.seed;
		}

		public String player_1;

		public String getPlayer_1() {
			return this.player_1;
		}

		public String player_2;

		public String getPlayer_2() {
			return this.player_2;
		}

		public String nat;

		public String getNat() {
			return this.nat;
		}

		public String round_reach;

		public String getRound_reach() {
			return this.round_reach;
		}

		public String last_score;

		public String getLast_score() {
			return this.last_score;
		}

		public BigDecimal points;

		public BigDecimal getPoints() {
			return this.points;
		}

		public String status;

		public String getStatus() {
			return this.status;
		}

		public String main_draw;

		public String getMain_draw() {
			return this.main_draw;
		}

		public String date;

		public String getDate() {
			return this.date;
		}

		public String tournament_name;

		public String getTournament_name() {
			return this.tournament_name;
		}

		public String location;

		public String getLocation() {
			return this.location;
		}

		public BigDecimal prize;

		public BigDecimal getPrize() {
			return this.prize;
		}

		private Integer readInteger(ObjectInputStream dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(org.jboss.marshalling.Unmarshaller dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, ObjectOutputStream dos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.position = readInteger(dis);

					this.seed = (BigDecimal) dis.readObject();

					this.player_1 = readString(dis);

					this.player_2 = readString(dis);

					this.nat = readString(dis);

					this.round_reach = readString(dis);

					this.last_score = readString(dis);

					this.points = (BigDecimal) dis.readObject();

					this.status = readString(dis);

					this.main_draw = readString(dis);

					this.date = readString(dis);

					this.tournament_name = readString(dis);

					this.location = readString(dis);

					this.prize = (BigDecimal) dis.readObject();

				} catch (IOException e) {
					throw new RuntimeException(e);

				} catch (ClassNotFoundException eCNFE) {
					throw new RuntimeException(eCNFE);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.position = readInteger(dis);

					this.seed = (BigDecimal) dis.readObject();

					this.player_1 = readString(dis);

					this.player_2 = readString(dis);

					this.nat = readString(dis);

					this.round_reach = readString(dis);

					this.last_score = readString(dis);

					this.points = (BigDecimal) dis.readObject();

					this.status = readString(dis);

					this.main_draw = readString(dis);

					this.date = readString(dis);

					this.tournament_name = readString(dis);

					this.location = readString(dis);

					this.prize = (BigDecimal) dis.readObject();

				} catch (IOException e) {
					throw new RuntimeException(e);

				} catch (ClassNotFoundException eCNFE) {
					throw new RuntimeException(eCNFE);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// Integer

				writeInteger(this.position, dos);

				// BigDecimal

				dos.writeObject(this.seed);

				// String

				writeString(this.player_1, dos);

				// String

				writeString(this.player_2, dos);

				// String

				writeString(this.nat, dos);

				// String

				writeString(this.round_reach, dos);

				// String

				writeString(this.last_score, dos);

				// BigDecimal

				dos.writeObject(this.points);

				// String

				writeString(this.status, dos);

				// String

				writeString(this.main_draw, dos);

				// String

				writeString(this.date, dos);

				// String

				writeString(this.tournament_name, dos);

				// String

				writeString(this.location, dos);

				// BigDecimal

				dos.writeObject(this.prize);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// Integer

				writeInteger(this.position, dos);

				// BigDecimal

				dos.writeObject(this.seed);

				// String

				writeString(this.player_1, dos);

				// String

				writeString(this.player_2, dos);

				// String

				writeString(this.nat, dos);

				// String

				writeString(this.round_reach, dos);

				// String

				writeString(this.last_score, dos);

				// BigDecimal

				dos.writeObject(this.points);

				// String

				writeString(this.status, dos);

				// String

				writeString(this.main_draw, dos);

				// String

				writeString(this.date, dos);

				// String

				writeString(this.tournament_name, dos);

				// String

				writeString(this.location, dos);

				// BigDecimal

				dos.writeObject(this.prize);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("position=" + String.valueOf(position));
			sb.append(",seed=" + String.valueOf(seed));
			sb.append(",player_1=" + player_1);
			sb.append(",player_2=" + player_2);
			sb.append(",nat=" + nat);
			sb.append(",round_reach=" + round_reach);
			sb.append(",last_score=" + last_score);
			sb.append(",points=" + String.valueOf(points));
			sb.append(",status=" + status);
			sb.append(",main_draw=" + main_draw);
			sb.append(",date=" + date);
			sb.append(",tournament_name=" + tournament_name);
			sb.append(",location=" + location);
			sb.append(",prize=" + String.valueOf(prize));
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row1Struct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class after_tDBInput_9Struct implements routines.system.IPersistableRow<after_tDBInput_9Struct> {
		final static byte[] commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		static byte[] commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[0];

		public Integer position;

		public Integer getPosition() {
			return this.position;
		}

		public BigDecimal seed;

		public BigDecimal getSeed() {
			return this.seed;
		}

		public String player_1;

		public String getPlayer_1() {
			return this.player_1;
		}

		public String player_2;

		public String getPlayer_2() {
			return this.player_2;
		}

		public String nat;

		public String getNat() {
			return this.nat;
		}

		public String round_reach;

		public String getRound_reach() {
			return this.round_reach;
		}

		public String last_score;

		public String getLast_score() {
			return this.last_score;
		}

		public BigDecimal points;

		public BigDecimal getPoints() {
			return this.points;
		}

		public String status;

		public String getStatus() {
			return this.status;
		}

		public String main_draw;

		public String getMain_draw() {
			return this.main_draw;
		}

		public String date;

		public String getDate() {
			return this.date;
		}

		public String tournament_name;

		public String getTournament_name() {
			return this.tournament_name;
		}

		public String location;

		public String getLocation() {
			return this.location;
		}

		public BigDecimal prize;

		public BigDecimal getPrize() {
			return this.prize;
		}

		private Integer readInteger(ObjectInputStream dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(org.jboss.marshalling.Unmarshaller dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, ObjectOutputStream dos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.position = readInteger(dis);

					this.seed = (BigDecimal) dis.readObject();

					this.player_1 = readString(dis);

					this.player_2 = readString(dis);

					this.nat = readString(dis);

					this.round_reach = readString(dis);

					this.last_score = readString(dis);

					this.points = (BigDecimal) dis.readObject();

					this.status = readString(dis);

					this.main_draw = readString(dis);

					this.date = readString(dis);

					this.tournament_name = readString(dis);

					this.location = readString(dis);

					this.prize = (BigDecimal) dis.readObject();

				} catch (IOException e) {
					throw new RuntimeException(e);

				} catch (ClassNotFoundException eCNFE) {
					throw new RuntimeException(eCNFE);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.position = readInteger(dis);

					this.seed = (BigDecimal) dis.readObject();

					this.player_1 = readString(dis);

					this.player_2 = readString(dis);

					this.nat = readString(dis);

					this.round_reach = readString(dis);

					this.last_score = readString(dis);

					this.points = (BigDecimal) dis.readObject();

					this.status = readString(dis);

					this.main_draw = readString(dis);

					this.date = readString(dis);

					this.tournament_name = readString(dis);

					this.location = readString(dis);

					this.prize = (BigDecimal) dis.readObject();

				} catch (IOException e) {
					throw new RuntimeException(e);

				} catch (ClassNotFoundException eCNFE) {
					throw new RuntimeException(eCNFE);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// Integer

				writeInteger(this.position, dos);

				// BigDecimal

				dos.writeObject(this.seed);

				// String

				writeString(this.player_1, dos);

				// String

				writeString(this.player_2, dos);

				// String

				writeString(this.nat, dos);

				// String

				writeString(this.round_reach, dos);

				// String

				writeString(this.last_score, dos);

				// BigDecimal

				dos.writeObject(this.points);

				// String

				writeString(this.status, dos);

				// String

				writeString(this.main_draw, dos);

				// String

				writeString(this.date, dos);

				// String

				writeString(this.tournament_name, dos);

				// String

				writeString(this.location, dos);

				// BigDecimal

				dos.writeObject(this.prize);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// Integer

				writeInteger(this.position, dos);

				// BigDecimal

				dos.writeObject(this.seed);

				// String

				writeString(this.player_1, dos);

				// String

				writeString(this.player_2, dos);

				// String

				writeString(this.nat, dos);

				// String

				writeString(this.round_reach, dos);

				// String

				writeString(this.last_score, dos);

				// BigDecimal

				dos.writeObject(this.points);

				// String

				writeString(this.status, dos);

				// String

				writeString(this.main_draw, dos);

				// String

				writeString(this.date, dos);

				// String

				writeString(this.tournament_name, dos);

				// String

				writeString(this.location, dos);

				// BigDecimal

				dos.writeObject(this.prize);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("position=" + String.valueOf(position));
			sb.append(",seed=" + String.valueOf(seed));
			sb.append(",player_1=" + player_1);
			sb.append(",player_2=" + player_2);
			sb.append(",nat=" + nat);
			sb.append(",round_reach=" + round_reach);
			sb.append(",last_score=" + last_score);
			sb.append(",points=" + String.valueOf(points));
			sb.append(",status=" + status);
			sb.append(",main_draw=" + main_draw);
			sb.append(",date=" + date);
			sb.append(",tournament_name=" + tournament_name);
			sb.append(",location=" + location);
			sb.append(",prize=" + String.valueOf(prize));
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(after_tDBInput_9Struct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class out2Struct implements routines.system.IPersistableRow<out2Struct> {
		final static byte[] commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		static byte[] commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[0];

		public Integer position;

		public Integer getPosition() {
			return this.position;
		}

		public BigDecimal seed;

		public BigDecimal getSeed() {
			return this.seed;
		}

		public String player;

		public String getPlayer() {
			return this.player;
		}

		public String nat;

		public String getNat() {
			return this.nat;
		}

		public String round_search;

		public String getRound_search() {
			return this.round_search;
		}

		public String last_score;

		public String getLast_score() {
			return this.last_score;
		}

		public BigDecimal points;

		public BigDecimal getPoints() {
			return this.points;
		}

		public String status;

		public String getStatus() {
			return this.status;
		}

		public String main_draw;

		public String getMain_draw() {
			return this.main_draw;
		}

		public String date;

		public String getDate() {
			return this.date;
		}

		public String tournament_name;

		public String getTournament_name() {
			return this.tournament_name;
		}

		public String location;

		public String getLocation() {
			return this.location;
		}

		public BigDecimal prize;

		public BigDecimal getPrize() {
			return this.prize;
		}

		private Integer readInteger(ObjectInputStream dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(org.jboss.marshalling.Unmarshaller dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, ObjectOutputStream dos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.position = readInteger(dis);

					this.seed = (BigDecimal) dis.readObject();

					this.player = readString(dis);

					this.nat = readString(dis);

					this.round_search = readString(dis);

					this.last_score = readString(dis);

					this.points = (BigDecimal) dis.readObject();

					this.status = readString(dis);

					this.main_draw = readString(dis);

					this.date = readString(dis);

					this.tournament_name = readString(dis);

					this.location = readString(dis);

					this.prize = (BigDecimal) dis.readObject();

				} catch (IOException e) {
					throw new RuntimeException(e);

				} catch (ClassNotFoundException eCNFE) {
					throw new RuntimeException(eCNFE);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.position = readInteger(dis);

					this.seed = (BigDecimal) dis.readObject();

					this.player = readString(dis);

					this.nat = readString(dis);

					this.round_search = readString(dis);

					this.last_score = readString(dis);

					this.points = (BigDecimal) dis.readObject();

					this.status = readString(dis);

					this.main_draw = readString(dis);

					this.date = readString(dis);

					this.tournament_name = readString(dis);

					this.location = readString(dis);

					this.prize = (BigDecimal) dis.readObject();

				} catch (IOException e) {
					throw new RuntimeException(e);

				} catch (ClassNotFoundException eCNFE) {
					throw new RuntimeException(eCNFE);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// Integer

				writeInteger(this.position, dos);

				// BigDecimal

				dos.writeObject(this.seed);

				// String

				writeString(this.player, dos);

				// String

				writeString(this.nat, dos);

				// String

				writeString(this.round_search, dos);

				// String

				writeString(this.last_score, dos);

				// BigDecimal

				dos.writeObject(this.points);

				// String

				writeString(this.status, dos);

				// String

				writeString(this.main_draw, dos);

				// String

				writeString(this.date, dos);

				// String

				writeString(this.tournament_name, dos);

				// String

				writeString(this.location, dos);

				// BigDecimal

				dos.writeObject(this.prize);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// Integer

				writeInteger(this.position, dos);

				// BigDecimal

				dos.writeObject(this.seed);

				// String

				writeString(this.player, dos);

				// String

				writeString(this.nat, dos);

				// String

				writeString(this.round_search, dos);

				// String

				writeString(this.last_score, dos);

				// BigDecimal

				dos.writeObject(this.points);

				// String

				writeString(this.status, dos);

				// String

				writeString(this.main_draw, dos);

				// String

				writeString(this.date, dos);

				// String

				writeString(this.tournament_name, dos);

				// String

				writeString(this.location, dos);

				// BigDecimal

				dos.writeObject(this.prize);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("position=" + String.valueOf(position));
			sb.append(",seed=" + String.valueOf(seed));
			sb.append(",player=" + player);
			sb.append(",nat=" + nat);
			sb.append(",round_search=" + round_search);
			sb.append(",last_score=" + last_score);
			sb.append(",points=" + String.valueOf(points));
			sb.append(",status=" + status);
			sb.append(",main_draw=" + main_draw);
			sb.append(",date=" + date);
			sb.append(",tournament_name=" + tournament_name);
			sb.append(",location=" + location);
			sb.append(",prize=" + String.valueOf(prize));
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(out2Struct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class row4Struct implements routines.system.IPersistableRow<row4Struct> {
		final static byte[] commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		static byte[] commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[0];

		public Integer position;

		public Integer getPosition() {
			return this.position;
		}

		public BigDecimal seed;

		public BigDecimal getSeed() {
			return this.seed;
		}

		public String player_1;

		public String getPlayer_1() {
			return this.player_1;
		}

		public String player_2;

		public String getPlayer_2() {
			return this.player_2;
		}

		public String nat;

		public String getNat() {
			return this.nat;
		}

		public String round_reach;

		public String getRound_reach() {
			return this.round_reach;
		}

		public String last_score;

		public String getLast_score() {
			return this.last_score;
		}

		public BigDecimal points;

		public BigDecimal getPoints() {
			return this.points;
		}

		public String status;

		public String getStatus() {
			return this.status;
		}

		public String main_draw;

		public String getMain_draw() {
			return this.main_draw;
		}

		public String date;

		public String getDate() {
			return this.date;
		}

		public String tournament_name;

		public String getTournament_name() {
			return this.tournament_name;
		}

		public String location;

		public String getLocation() {
			return this.location;
		}

		public BigDecimal prize;

		public BigDecimal getPrize() {
			return this.prize;
		}

		private Integer readInteger(ObjectInputStream dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(org.jboss.marshalling.Unmarshaller dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, ObjectOutputStream dos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.position = readInteger(dis);

					this.seed = (BigDecimal) dis.readObject();

					this.player_1 = readString(dis);

					this.player_2 = readString(dis);

					this.nat = readString(dis);

					this.round_reach = readString(dis);

					this.last_score = readString(dis);

					this.points = (BigDecimal) dis.readObject();

					this.status = readString(dis);

					this.main_draw = readString(dis);

					this.date = readString(dis);

					this.tournament_name = readString(dis);

					this.location = readString(dis);

					this.prize = (BigDecimal) dis.readObject();

				} catch (IOException e) {
					throw new RuntimeException(e);

				} catch (ClassNotFoundException eCNFE) {
					throw new RuntimeException(eCNFE);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.position = readInteger(dis);

					this.seed = (BigDecimal) dis.readObject();

					this.player_1 = readString(dis);

					this.player_2 = readString(dis);

					this.nat = readString(dis);

					this.round_reach = readString(dis);

					this.last_score = readString(dis);

					this.points = (BigDecimal) dis.readObject();

					this.status = readString(dis);

					this.main_draw = readString(dis);

					this.date = readString(dis);

					this.tournament_name = readString(dis);

					this.location = readString(dis);

					this.prize = (BigDecimal) dis.readObject();

				} catch (IOException e) {
					throw new RuntimeException(e);

				} catch (ClassNotFoundException eCNFE) {
					throw new RuntimeException(eCNFE);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// Integer

				writeInteger(this.position, dos);

				// BigDecimal

				dos.writeObject(this.seed);

				// String

				writeString(this.player_1, dos);

				// String

				writeString(this.player_2, dos);

				// String

				writeString(this.nat, dos);

				// String

				writeString(this.round_reach, dos);

				// String

				writeString(this.last_score, dos);

				// BigDecimal

				dos.writeObject(this.points);

				// String

				writeString(this.status, dos);

				// String

				writeString(this.main_draw, dos);

				// String

				writeString(this.date, dos);

				// String

				writeString(this.tournament_name, dos);

				// String

				writeString(this.location, dos);

				// BigDecimal

				dos.writeObject(this.prize);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// Integer

				writeInteger(this.position, dos);

				// BigDecimal

				dos.writeObject(this.seed);

				// String

				writeString(this.player_1, dos);

				// String

				writeString(this.player_2, dos);

				// String

				writeString(this.nat, dos);

				// String

				writeString(this.round_reach, dos);

				// String

				writeString(this.last_score, dos);

				// BigDecimal

				dos.writeObject(this.points);

				// String

				writeString(this.status, dos);

				// String

				writeString(this.main_draw, dos);

				// String

				writeString(this.date, dos);

				// String

				writeString(this.tournament_name, dos);

				// String

				writeString(this.location, dos);

				// BigDecimal

				dos.writeObject(this.prize);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("position=" + String.valueOf(position));
			sb.append(",seed=" + String.valueOf(seed));
			sb.append(",player_1=" + player_1);
			sb.append(",player_2=" + player_2);
			sb.append(",nat=" + nat);
			sb.append(",round_reach=" + round_reach);
			sb.append(",last_score=" + last_score);
			sb.append(",points=" + String.valueOf(points));
			sb.append(",status=" + status);
			sb.append(",main_draw=" + main_draw);
			sb.append(",date=" + date);
			sb.append(",tournament_name=" + tournament_name);
			sb.append(",location=" + location);
			sb.append(",prize=" + String.valueOf(prize));
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row4Struct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public void tDBInput_9Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tDBInput_9_SUBPROCESS_STATE", 0);

		final boolean execStat = this.execStat;

		String iterateId = "";

		String currentComponent = "";
		java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

		try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { // start the resume
				globalResumeTicket = true;

				tDBInput_1Process(globalMap);
				tDBInput_2Process(globalMap);
				tDBInput_3Process(globalMap);
				tDBInput_4Process(globalMap);
				tDBInput_5Process(globalMap);
				tDBInput_6Process(globalMap);
				tDBInput_7Process(globalMap);
				tDBInput_8Process(globalMap);
				tDBInput_12Process(globalMap);
				tDBInput_13Process(globalMap);
				tDBInput_14Process(globalMap);
				tDBInput_15Process(globalMap);
				tDBInput_16Process(globalMap);
				tDBInput_17Process(globalMap);

				row1Struct row1 = new row1Struct();
				out1Struct out1 = new out1Struct();

				row4Struct row4 = new row4Struct();
				out2Struct out2 = new out2Struct();

				row5Struct row5 = new row5Struct();
				row6Struct row6 = new row6Struct();
				out3Struct out3 = new out3Struct();

				/**
				 * [tDBOutput_1 begin ] start
				 */

				ok_Hash.put("tDBOutput_1", false);
				start_Hash.put("tDBOutput_1", System.currentTimeMillis());

				currentComponent = "tDBOutput_1";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "out3");
				}

				int tos_count_tDBOutput_1 = 0;

				int nb_line_tDBOutput_1 = 0;
				int nb_line_update_tDBOutput_1 = 0;
				int nb_line_inserted_tDBOutput_1 = 0;
				int nb_line_deleted_tDBOutput_1 = 0;
				int nb_line_rejected_tDBOutput_1 = 0;

				int deletedCount_tDBOutput_1 = 0;
				int updatedCount_tDBOutput_1 = 0;
				int insertedCount_tDBOutput_1 = 0;
				int rowsToCommitCount_tDBOutput_1 = 0;
				int rejectedCount_tDBOutput_1 = 0;

				String tableName_tDBOutput_1 = "fact_performance";
				boolean whetherReject_tDBOutput_1 = false;

				java.util.Calendar calendar_tDBOutput_1 = java.util.Calendar.getInstance();
				calendar_tDBOutput_1.set(1, 0, 1, 0, 0, 0);
				long year1_tDBOutput_1 = calendar_tDBOutput_1.getTime().getTime();
				calendar_tDBOutput_1.set(10000, 0, 1, 0, 0, 0);
				long year10000_tDBOutput_1 = calendar_tDBOutput_1.getTime().getTime();
				long date_tDBOutput_1;

				java.sql.Connection conn_tDBOutput_1 = null;

				String properties_tDBOutput_1 = "noDatetimeStringSync=true&enabledTLSProtocols=TLSv1.2,TLSv1.1,TLSv1";
				if (properties_tDBOutput_1 == null || properties_tDBOutput_1.trim().length() == 0) {
					properties_tDBOutput_1 = "rewriteBatchedStatements=true&allowLoadLocalInfile=true";
				} else {
					if (!properties_tDBOutput_1.contains("rewriteBatchedStatements=")) {
						properties_tDBOutput_1 += "&rewriteBatchedStatements=true";
					}

					if (!properties_tDBOutput_1.contains("allowLoadLocalInfile=")) {
						properties_tDBOutput_1 += "&allowLoadLocalInfile=true";
					}
				}

				String url_tDBOutput_1 = "jdbc:mysql://" + "localhost" + ":" + "4306" + "/" + "dw_padel" + "?"
						+ properties_tDBOutput_1;

				String driverClass_tDBOutput_1 = "com.mysql.cj.jdbc.Driver";

				String dbUser_tDBOutput_1 = "root";

				final String decryptedPassword_tDBOutput_1 = routines.system.PasswordEncryptUtil
						.decryptPassword("enc:routine.encryption.key.v1:skCzQhhkclk2YfxILvNeFG6qjXNEAEjTPQ7KDw==");

				String dbPwd_tDBOutput_1 = decryptedPassword_tDBOutput_1;
				java.lang.Class.forName(driverClass_tDBOutput_1);

				conn_tDBOutput_1 = java.sql.DriverManager.getConnection(url_tDBOutput_1, dbUser_tDBOutput_1,
						dbPwd_tDBOutput_1);

				resourceMap.put("conn_tDBOutput_1", conn_tDBOutput_1);
				conn_tDBOutput_1.setAutoCommit(false);
				int commitEvery_tDBOutput_1 = 10000;
				int commitCounter_tDBOutput_1 = 0;

				int count_tDBOutput_1 = 0;

				java.sql.DatabaseMetaData dbMetaData_tDBOutput_1 = conn_tDBOutput_1.getMetaData();
				java.sql.ResultSet rsTable_tDBOutput_1 = dbMetaData_tDBOutput_1.getTables("dw_padel", null, null,
						new String[] { "TABLE" });
				boolean whetherExist_tDBOutput_1 = false;
				while (rsTable_tDBOutput_1.next()) {
					String table_tDBOutput_1 = rsTable_tDBOutput_1.getString("TABLE_NAME");
					if (table_tDBOutput_1.equalsIgnoreCase("fact_performance")) {
						whetherExist_tDBOutput_1 = true;
						break;
					}
				}
				if (whetherExist_tDBOutput_1) {
					try (java.sql.Statement stmtDrop_tDBOutput_1 = conn_tDBOutput_1.createStatement()) {
						stmtDrop_tDBOutput_1.execute("DROP TABLE `" + tableName_tDBOutput_1 + "`");
					}
				}
				try (java.sql.Statement stmtCreate_tDBOutput_1 = conn_tDBOutput_1.createStatement()) {
					stmtCreate_tDBOutput_1.execute("CREATE TABLE `" + tableName_tDBOutput_1
							+ "`(`id_Fact` INT(0)  ,`ID_player` INT(10)   not null ,`id_budget` BIGINT UNSIGNED  not null ,`ID_equipement` INT(10)   not null ,`id_saison` VARCHAR(20)   not null ,`ID_temps` INT(10)   not null ,`id_tournament` INT(10)   not null ,`points` DECIMAL(10,2)  ,`Year` INT(10)  ,`WINS_per_match` DECIMAL(10,2)  ,`Tier` VARCHAR(50)   not null ,`matchs_joues` INT(10)  ,`victoires` INT(10)  ,`classement_mondial` INT(10)  ,`Abonnes_Instagram_Novembre_2025` VARCHAR(255)  ,`ID_location` INT(10)   not null ,`ID_Sponsor` INT(10)   not null ,`price` DECIMAL(10,2)  ,`real_cost_min` DECIMAL(12,2)  ,`real_cost_max` DECIMAL(12,2)  ,`prize_money_min` DECIMAL(12,2)  ,`prize_money_max` DECIMAL(12,2)  ,`Nombre_de_spectateurs` INT(10)  )");
				}

				String insert_tDBOutput_1 = "INSERT INTO `" + "fact_performance"
						+ "` (`id_Fact`,`ID_player`,`id_budget`,`ID_equipement`,`id_saison`,`ID_temps`,`id_tournament`,`points`,`Year`,`WINS_per_match`,`Tier`,`matchs_joues`,`victoires`,`classement_mondial`,`Abonnes_Instagram_Novembre_2025`,`ID_location`,`ID_Sponsor`,`price`,`real_cost_min`,`real_cost_max`,`prize_money_min`,`prize_money_max`,`Nombre_de_spectateurs`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
				int batchSize_tDBOutput_1 = 100;
				int batchSizeCounter_tDBOutput_1 = 0;

				java.sql.PreparedStatement pstmt_tDBOutput_1 = conn_tDBOutput_1.prepareStatement(insert_tDBOutput_1);
				resourceMap.put("pstmt_tDBOutput_1", pstmt_tDBOutput_1);

				/**
				 * [tDBOutput_1 begin ] stop
				 */

				/**
				 * [tMap_2 begin ] start
				 */

				ok_Hash.put("tMap_2", false);
				start_Hash.put("tMap_2", System.currentTimeMillis());

				currentComponent = "tMap_2";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row6");
				}

				int tos_count_tMap_2 = 0;

// ###############################
// # Lookup's keys initialization

				org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row19Struct> tHash_Lookup_row19 = (org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row19Struct>) ((org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row19Struct>) globalMap
						.get("tHash_Lookup_row19"));

				row19Struct row19HashKey = new row19Struct();
				row19Struct row19Default = new row19Struct();

				org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row20Struct> tHash_Lookup_row20 = (org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row20Struct>) ((org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row20Struct>) globalMap
						.get("tHash_Lookup_row20"));

				row20Struct row20HashKey = new row20Struct();
				row20Struct row20Default = new row20Struct();

				org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row21Struct> tHash_Lookup_row21 = (org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row21Struct>) ((org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row21Struct>) globalMap
						.get("tHash_Lookup_row21"));

				row21Struct row21HashKey = new row21Struct();
				row21Struct row21Default = new row21Struct();

				org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row22Struct> tHash_Lookup_row22 = (org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row22Struct>) ((org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row22Struct>) globalMap
						.get("tHash_Lookup_row22"));

				row22Struct row22HashKey = new row22Struct();
				row22Struct row22Default = new row22Struct();

				org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row23Struct> tHash_Lookup_row23 = (org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row23Struct>) ((org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row23Struct>) globalMap
						.get("tHash_Lookup_row23"));

				row23Struct row23HashKey = new row23Struct();
				row23Struct row23Default = new row23Struct();

				org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row25Struct> tHash_Lookup_row25 = (org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row25Struct>) ((org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row25Struct>) globalMap
						.get("tHash_Lookup_row25"));

				row25Struct row25HashKey = new row25Struct();
				row25Struct row25Default = new row25Struct();

				org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row24Struct> tHash_Lookup_row24 = (org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row24Struct>) ((org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row24Struct>) globalMap
						.get("tHash_Lookup_row24"));

				row24Struct row24HashKey = new row24Struct();
				row24Struct row24Default = new row24Struct();

				org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row26Struct> tHash_Lookup_row26 = (org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row26Struct>) ((org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row26Struct>) globalMap
						.get("tHash_Lookup_row26"));

				row26Struct row26HashKey = new row26Struct();
				row26Struct row26Default = new row26Struct();

				org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row12Struct> tHash_Lookup_row12 = (org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row12Struct>) ((org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row12Struct>) globalMap
						.get("tHash_Lookup_row12"));

				row12Struct row12HashKey = new row12Struct();
				row12Struct row12Default = new row12Struct();

				org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row9Struct> tHash_Lookup_row9 = (org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row9Struct>) ((org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row9Struct>) globalMap
						.get("tHash_Lookup_row9"));

				row9Struct row9HashKey = new row9Struct();
				row9Struct row9Default = new row9Struct();

				org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row16Struct> tHash_Lookup_row16 = (org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row16Struct>) ((org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row16Struct>) globalMap
						.get("tHash_Lookup_row16"));

				row16Struct row16HashKey = new row16Struct();
				row16Struct row16Default = new row16Struct();

				org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row18Struct> tHash_Lookup_row18 = (org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row18Struct>) ((org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row18Struct>) globalMap
						.get("tHash_Lookup_row18"));

				row18Struct row18HashKey = new row18Struct();
				row18Struct row18Default = new row18Struct();

				org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row27Struct> tHash_Lookup_row27 = (org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row27Struct>) ((org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row27Struct>) globalMap
						.get("tHash_Lookup_row27"));

				row27Struct row27HashKey = new row27Struct();
				row27Struct row27Default = new row27Struct();

				org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row30Struct> tHash_Lookup_row30 = (org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row30Struct>) ((org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row30Struct>) globalMap
						.get("tHash_Lookup_row30"));

				row30Struct row30HashKey = new row30Struct();
				row30Struct row30Default = new row30Struct();
// ###############################        

// ###############################
// # Vars initialization
				class Var__tMap_2__Struct {
				}
				Var__tMap_2__Struct Var__tMap_2 = new Var__tMap_2__Struct();
// ###############################

// ###############################
// # Outputs initialization
				out3Struct out3_tmp = new out3Struct();
// ###############################

				/**
				 * [tMap_2 begin ] stop
				 */

				/**
				 * [tJavaRow_10 begin ] start
				 */

				ok_Hash.put("tJavaRow_10", false);
				start_Hash.put("tJavaRow_10", System.currentTimeMillis());

				currentComponent = "tJavaRow_10";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row5");
				}

				int tos_count_tJavaRow_10 = 0;

				int nb_line_tJavaRow_10 = 0;

				/**
				 * [tJavaRow_10 begin ] stop
				 */

				/**
				 * [tUnite_1 begin ] start
				 */

				ok_Hash.put("tUnite_1", false);
				start_Hash.put("tUnite_1", System.currentTimeMillis());

				currentComponent = "tUnite_1";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "out1", "out2");
				}

				int tos_count_tUnite_1 = 0;

				int nb_line_tUnite_1 = 0;

				/**
				 * [tUnite_1 begin ] stop
				 */

				/**
				 * [tMap_1 begin ] start
				 */

				ok_Hash.put("tMap_1", false);
				start_Hash.put("tMap_1", System.currentTimeMillis());

				currentComponent = "tMap_1";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row1");
				}

				int tos_count_tMap_1 = 0;

// ###############################
// # Lookup's keys initialization
// ###############################        

// ###############################
// # Vars initialization
				class Var__tMap_1__Struct {
				}
				Var__tMap_1__Struct Var__tMap_1 = new Var__tMap_1__Struct();
// ###############################

// ###############################
// # Outputs initialization
				out1Struct out1_tmp = new out1Struct();
// ###############################

				/**
				 * [tMap_1 begin ] stop
				 */

				/**
				 * [tDBInput_9 begin ] start
				 */

				ok_Hash.put("tDBInput_9", false);
				start_Hash.put("tDBInput_9", System.currentTimeMillis());

				currentComponent = "tDBInput_9";

				int tos_count_tDBInput_9 = 0;

				java.util.Calendar calendar_tDBInput_9 = java.util.Calendar.getInstance();
				calendar_tDBInput_9.set(0, 0, 0, 0, 0, 0);
				java.util.Date year0_tDBInput_9 = calendar_tDBInput_9.getTime();
				int nb_line_tDBInput_9 = 0;
				java.sql.Connection conn_tDBInput_9 = null;
				String driverClass_tDBInput_9 = "com.mysql.cj.jdbc.Driver";
				java.lang.Class jdbcclazz_tDBInput_9 = java.lang.Class.forName(driverClass_tDBInput_9);
				String dbUser_tDBInput_9 = "root";

				final String decryptedPassword_tDBInput_9 = routines.system.PasswordEncryptUtil
						.decryptPassword("enc:routine.encryption.key.v1:geyDEziSq8ODcsugfqOaZGEdCCK/fzwgjdnRPw==");

				String dbPwd_tDBInput_9 = decryptedPassword_tDBInput_9;

				String properties_tDBInput_9 = "noDatetimeStringSync=true&enabledTLSProtocols=TLSv1.2,TLSv1.1,TLSv1";
				if (properties_tDBInput_9 == null || properties_tDBInput_9.trim().length() == 0) {
					properties_tDBInput_9 = "";
				}
				String url_tDBInput_9 = "jdbc:mysql://" + "localhost" + ":" + "4306" + "/" + "DB_PADEL" + "?"
						+ properties_tDBInput_9;

				conn_tDBInput_9 = java.sql.DriverManager.getConnection(url_tDBInput_9, dbUser_tDBInput_9,
						dbPwd_tDBInput_9);

				java.sql.Statement stmt_tDBInput_9 = conn_tDBInput_9.createStatement();

				String dbquery_tDBInput_9 = "SELECT \n  `matches`.`position`, \n  `matches`.`seed`, \n  `matches`.`player_1`, \n  `matches`.`player_2`, \n  `matches`.`na"
						+ "t`, \n  `matches`.`round_reach`, \n  `matches`.`last_score`, \n  `matches`.`points`, \n  `matches`.`status`, \n  `matches`.`m"
						+ "ain_draw`, \n  `matches`.`date`, \n  `matches`.`tournament_name`, \n  `matches`.`location`, \n  `matches`.`prize`\nFROM `matc"
						+ "hes`";

				globalMap.put("tDBInput_9_QUERY", dbquery_tDBInput_9);
				java.sql.ResultSet rs_tDBInput_9 = null;

				try {
					rs_tDBInput_9 = stmt_tDBInput_9.executeQuery(dbquery_tDBInput_9);
					java.sql.ResultSetMetaData rsmd_tDBInput_9 = rs_tDBInput_9.getMetaData();
					int colQtyInRs_tDBInput_9 = rsmd_tDBInput_9.getColumnCount();

					String tmpContent_tDBInput_9 = null;

					while (rs_tDBInput_9.next()) {
						nb_line_tDBInput_9++;

						if (colQtyInRs_tDBInput_9 < 1) {
							row1.position = null;
						} else {

							row1.position = rs_tDBInput_9.getInt(1);
							if (rs_tDBInput_9.wasNull()) {
								row1.position = null;
							}
						}
						if (colQtyInRs_tDBInput_9 < 2) {
							row1.seed = null;
						} else {

							row1.seed = rs_tDBInput_9.getBigDecimal(2);
							if (rs_tDBInput_9.wasNull()) {
								row1.seed = null;
							}
						}
						if (colQtyInRs_tDBInput_9 < 3) {
							row1.player_1 = null;
						} else {

							row1.player_1 = routines.system.JDBCUtil.getString(rs_tDBInput_9, 3, false);
						}
						if (colQtyInRs_tDBInput_9 < 4) {
							row1.player_2 = null;
						} else {

							row1.player_2 = routines.system.JDBCUtil.getString(rs_tDBInput_9, 4, false);
						}
						if (colQtyInRs_tDBInput_9 < 5) {
							row1.nat = null;
						} else {

							row1.nat = routines.system.JDBCUtil.getString(rs_tDBInput_9, 5, false);
						}
						if (colQtyInRs_tDBInput_9 < 6) {
							row1.round_reach = null;
						} else {

							row1.round_reach = routines.system.JDBCUtil.getString(rs_tDBInput_9, 6, false);
						}
						if (colQtyInRs_tDBInput_9 < 7) {
							row1.last_score = null;
						} else {

							row1.last_score = routines.system.JDBCUtil.getString(rs_tDBInput_9, 7, false);
						}
						if (colQtyInRs_tDBInput_9 < 8) {
							row1.points = null;
						} else {

							row1.points = rs_tDBInput_9.getBigDecimal(8);
							if (rs_tDBInput_9.wasNull()) {
								row1.points = null;
							}
						}
						if (colQtyInRs_tDBInput_9 < 9) {
							row1.status = null;
						} else {

							row1.status = routines.system.JDBCUtil.getString(rs_tDBInput_9, 9, false);
						}
						if (colQtyInRs_tDBInput_9 < 10) {
							row1.main_draw = null;
						} else {

							row1.main_draw = routines.system.JDBCUtil.getString(rs_tDBInput_9, 10, false);
						}
						if (colQtyInRs_tDBInput_9 < 11) {
							row1.date = null;
						} else {

							row1.date = routines.system.JDBCUtil.getString(rs_tDBInput_9, 11, false);
						}
						if (colQtyInRs_tDBInput_9 < 12) {
							row1.tournament_name = null;
						} else {

							row1.tournament_name = routines.system.JDBCUtil.getString(rs_tDBInput_9, 12, false);
						}
						if (colQtyInRs_tDBInput_9 < 13) {
							row1.location = null;
						} else {

							row1.location = routines.system.JDBCUtil.getString(rs_tDBInput_9, 13, false);
						}
						if (colQtyInRs_tDBInput_9 < 14) {
							row1.prize = null;
						} else {

							row1.prize = rs_tDBInput_9.getBigDecimal(14);
							if (rs_tDBInput_9.wasNull()) {
								row1.prize = null;
							}
						}

						/**
						 * [tDBInput_9 begin ] stop
						 */

						/**
						 * [tDBInput_9 main ] start
						 */

						currentComponent = "tDBInput_9";

						tos_count_tDBInput_9++;

						/**
						 * [tDBInput_9 main ] stop
						 */

						/**
						 * [tDBInput_9 process_data_begin ] start
						 */

						currentComponent = "tDBInput_9";

						/**
						 * [tDBInput_9 process_data_begin ] stop
						 */

						/**
						 * [tMap_1 main ] start
						 */

						currentComponent = "tMap_1";

						if (execStat) {
							runStat.updateStatOnConnection(iterateId, 1, 1

									, "row1"

							);
						}

						boolean hasCasePrimitiveKeyWithNull_tMap_1 = false;

						// ###############################
						// # Input tables (lookups)
						boolean rejectedInnerJoin_tMap_1 = false;
						boolean mainRowRejected_tMap_1 = false;

						// ###############################
						{ // start of Var scope

							// ###############################
							// # Vars tables

							Var__tMap_1__Struct Var = Var__tMap_1;// ###############################
							// ###############################
							// # Output tables

							out1 = null;

// # Output table : 'out1'
							out1_tmp.position = row1.position;
							out1_tmp.seed = row1.seed;
							out1_tmp.player = row1.player_1;
							out1_tmp.nat = row1.nat;
							out1_tmp.round_search = row1.round_reach;
							out1_tmp.last_score = row1.last_score;
							out1_tmp.points = row1.points;
							out1_tmp.status = row1.status;
							out1_tmp.main_draw = row1.main_draw;
							out1_tmp.date = row1.date;
							out1_tmp.tournament_name = row1.tournament_name;
							out1_tmp.location = row1.location;
							out1_tmp.prize = row1.prize;
							out1 = out1_tmp;
// ###############################

						} // end of Var scope

						rejectedInnerJoin_tMap_1 = false;

						tos_count_tMap_1++;

						/**
						 * [tMap_1 main ] stop
						 */

						/**
						 * [tMap_1 process_data_begin ] start
						 */

						currentComponent = "tMap_1";

						/**
						 * [tMap_1 process_data_begin ] stop
						 */
// Start of branch "out1"
						if (out1 != null) {

							/**
							 * [tUnite_1 main ] start
							 */

							currentComponent = "tUnite_1";

							if (execStat) {
								runStat.updateStatOnConnection(iterateId, 1, 1

										, "out1"

								);
							}

//////////

// for output
							row5 = new row5Struct();

							row5.position = out1.position;
							row5.seed = out1.seed;
							row5.player = out1.player;
							row5.nat = out1.nat;
							row5.round_search = out1.round_search;
							row5.last_score = out1.last_score;
							row5.points = out1.points;
							row5.status = out1.status;
							row5.main_draw = out1.main_draw;
							row5.date = out1.date;
							row5.tournament_name = out1.tournament_name;
							row5.location = out1.location;
							row5.prize = out1.prize;

							nb_line_tUnite_1++;

//////////

							tos_count_tUnite_1++;

							/**
							 * [tUnite_1 main ] stop
							 */

							/**
							 * [tUnite_1 process_data_begin ] start
							 */

							currentComponent = "tUnite_1";

							/**
							 * [tUnite_1 process_data_begin ] stop
							 */

							/**
							 * [tJavaRow_10 main ] start
							 */

							currentComponent = "tJavaRow_10";

							if (execStat) {
								runStat.updateStatOnConnection(iterateId, 1, 1

										, "row5"

								);
							}

							// --------- NORMALISATION DES JOUEURS ---------
							String player = row5.player;
							if (player != null) {
								// Supprime les accents
								player = java.text.Normalizer.normalize(player, java.text.Normalizer.Form.NFD);
								player = player.replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
								player = player.toUpperCase().trim().replaceAll("\\s+", " ");

								// Inverse prénom / nom si format "NOM, Prénom"
								if (player.contains(",")) {
									String[] parts = player.split(",");
									if (parts.length >= 2) {
										player = parts[1].trim() + " " + parts[0].trim();
									}
								}
							}

// --------- NORMALISATION DU NOM DU TOURNOI ---------
							String tournoi = row5.tournament_name;
							if (tournoi != null) {
								tournoi = java.text.Normalizer.normalize(tournoi, java.text.Normalizer.Form.NFD);
								tournoi = tournoi.replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
								tournoi = tournoi.toUpperCase().trim().replaceAll("\\s+", " ");
							}

// --------- OUTPUT ---------
							row6.position = row5.position;
							row6.seed = row5.seed;
							row6.player = player;
							row6.nat = row5.nat;
							row6.round_search = row5.round_search;
							row6.last_score = row5.last_score;
							row6.points = row5.points;
							row6.date = row5.date;
							row6.main_draw = row5.main_draw;
							row6.tournament_name = tournoi;

							nb_line_tJavaRow_10++;

							tos_count_tJavaRow_10++;

							/**
							 * [tJavaRow_10 main ] stop
							 */

							/**
							 * [tJavaRow_10 process_data_begin ] start
							 */

							currentComponent = "tJavaRow_10";

							/**
							 * [tJavaRow_10 process_data_begin ] stop
							 */

							/**
							 * [tMap_2 main ] start
							 */

							currentComponent = "tMap_2";

							if (execStat) {
								runStat.updateStatOnConnection(iterateId, 1, 1

										, "row6"

								);
							}

							boolean hasCasePrimitiveKeyWithNull_tMap_2 = false;

							// ###############################
							// # Input tables (lookups)
							boolean rejectedInnerJoin_tMap_2 = false;
							boolean mainRowRejected_tMap_2 = false;

							///////////////////////////////////////////////
							// Starting Lookup Table "row19"
							///////////////////////////////////////////////

							boolean forceLooprow19 = false;

							row19Struct row19ObjectFromLookup = null;

							if (!rejectedInnerJoin_tMap_2) { // G_TM_M_020

								hasCasePrimitiveKeyWithNull_tMap_2 = false;

								row19HashKey.Tournament_Name = row6.tournament_name;

								row19HashKey.hashCodeDirty = true;

								tHash_Lookup_row19.lookup(row19HashKey);

							} // G_TM_M_020

							row19Struct row19 = null;

							row19Struct fromLookup_row19 = null;
							row19 = row19Default;

							if (tHash_Lookup_row19 != null && tHash_Lookup_row19.hasNext()) { // G 099

								fromLookup_row19 = tHash_Lookup_row19.next();

							} // G 099

							if (fromLookup_row19 != null) {
								row19 = fromLookup_row19;
							}

							///////////////////////////////////////////////
							// Starting Lookup Table "row20"
							///////////////////////////////////////////////

							boolean forceLooprow20 = false;

							row20Struct row20ObjectFromLookup = null;

							if (!rejectedInnerJoin_tMap_2) { // G_TM_M_020

								hasCasePrimitiveKeyWithNull_tMap_2 = false;

								row20HashKey.Clean_Name = row6.player;

								row20HashKey.hashCodeDirty = true;

								tHash_Lookup_row20.lookup(row20HashKey);

							} // G_TM_M_020

							row20Struct row20 = null;

							row20Struct fromLookup_row20 = null;
							row20 = row20Default;

							if (tHash_Lookup_row20 != null && tHash_Lookup_row20.hasNext()) { // G 099

								fromLookup_row20 = tHash_Lookup_row20.next();

							} // G 099

							if (fromLookup_row20 != null) {
								row20 = fromLookup_row20;
							}

							///////////////////////////////////////////////
							// Starting Lookup Table "row21"
							///////////////////////////////////////////////

							boolean forceLooprow21 = false;

							row21Struct row21ObjectFromLookup = null;

							if (!rejectedInnerJoin_tMap_2) { // G_TM_M_020

								hasCasePrimitiveKeyWithNull_tMap_2 = false;

								row21HashKey.joueur = row6.player;

								row21HashKey.hashCodeDirty = true;

								tHash_Lookup_row21.lookup(row21HashKey);

							} // G_TM_M_020

							row21Struct row21 = null;

							row21Struct fromLookup_row21 = null;
							row21 = row21Default;

							if (tHash_Lookup_row21 != null && tHash_Lookup_row21.hasNext()) { // G 099

								fromLookup_row21 = tHash_Lookup_row21.next();

							} // G 099

							if (fromLookup_row21 != null) {
								row21 = fromLookup_row21;
							}

							///////////////////////////////////////////////
							// Starting Lookup Table "row22"
							///////////////////////////////////////////////

							boolean forceLooprow22 = false;

							row22Struct row22ObjectFromLookup = null;

							if (!rejectedInnerJoin_tMap_2) { // G_TM_M_020

								hasCasePrimitiveKeyWithNull_tMap_2 = false;

								row22HashKey.Nom = row21.joueur;

								row22HashKey.hashCodeDirty = true;

								tHash_Lookup_row22.lookup(row22HashKey);

								if (!tHash_Lookup_row22.hasNext()) { // G_TM_M_090

									rejectedInnerJoin_tMap_2 = true;

								} // G_TM_M_090

							} // G_TM_M_020

							row22Struct row22 = null;

							row22Struct fromLookup_row22 = null;
							row22 = row22Default;

							if (tHash_Lookup_row22 != null && tHash_Lookup_row22.hasNext()) { // G 099

								fromLookup_row22 = tHash_Lookup_row22.next();

							} // G 099

							if (fromLookup_row22 != null) {
								row22 = fromLookup_row22;
							}

							///////////////////////////////////////////////
							// Starting Lookup Table "row23"
							///////////////////////////////////////////////

							boolean forceLooprow23 = false;

							row23Struct row23ObjectFromLookup = null;

							if (!rejectedInnerJoin_tMap_2) { // G_TM_M_020

								hasCasePrimitiveKeyWithNull_tMap_2 = false;

								Object exprKeyValue_row23__ID_location = row19.id_tournament;
								if (exprKeyValue_row23__ID_location == null) {
									hasCasePrimitiveKeyWithNull_tMap_2 = true;
								} else {
									row23HashKey.ID_location = (int) (Integer) exprKeyValue_row23__ID_location;
								}

								row23HashKey.hashCodeDirty = true;

								if (!hasCasePrimitiveKeyWithNull_tMap_2) { // G_TM_M_091

									tHash_Lookup_row23.lookup(row23HashKey);

								} // G_TM_M_091

								if (hasCasePrimitiveKeyWithNull_tMap_2 || !tHash_Lookup_row23.hasNext()) { // G_TM_M_090

									forceLooprow23 = true;

								} // G_TM_M_090

							} // G_TM_M_020

							else { // G 20 - G 21
								forceLooprow23 = true;
							} // G 21

							row23Struct row23 = null;

							while ((tHash_Lookup_row23 != null && tHash_Lookup_row23.hasNext()) || forceLooprow23) { // G_TM_M_043

								// CALL close loop of lookup 'row23'

								row23Struct fromLookup_row23 = null;
								row23 = row23Default;

								if (!forceLooprow23) { // G 46

									fromLookup_row23 = tHash_Lookup_row23.next();

									if (fromLookup_row23 != null) {
										row23 = fromLookup_row23;
									}

								} // G 46

								forceLooprow23 = false;

								///////////////////////////////////////////////
								// Starting Lookup Table "row25"
								///////////////////////////////////////////////

								boolean forceLooprow25 = false;

								row25Struct row25ObjectFromLookup = null;

								if (!rejectedInnerJoin_tMap_2) { // G_TM_M_020

									hasCasePrimitiveKeyWithNull_tMap_2 = false;

									row25HashKey.Season = TalendDate.getPartOfDate("YEAR",
											TalendDate.parseDate("yyyy-MM-dd", row6.date));

									row25HashKey.hashCodeDirty = true;

									tHash_Lookup_row25.lookup(row25HashKey);

									if (!tHash_Lookup_row25.hasNext()) { // G_TM_M_090

										forceLooprow25 = true;

									} // G_TM_M_090

								} // G_TM_M_020

								else { // G 20 - G 21
									forceLooprow25 = true;
								} // G 21

								row25Struct row25 = null;

								while ((tHash_Lookup_row25 != null && tHash_Lookup_row25.hasNext()) || forceLooprow25) { // G_TM_M_043

									// CALL close loop of lookup 'row25'

									row25Struct fromLookup_row25 = null;
									row25 = row25Default;

									if (!forceLooprow25) { // G 46

										fromLookup_row25 = tHash_Lookup_row25.next();

										if (fromLookup_row25 != null) {
											row25 = fromLookup_row25;
										}

										if (!rejectedInnerJoin_tMap_2 &&

												!(

												(StringHandling.UPCASE(row25.Tournament_Scope).equals("TOUR ENTIER"))
														|| (row25.Tournament_Name != null
																&& StringHandling.UPCASE(row25.Tournament_Name).equals(
																		StringHandling.UPCASE(row6.tournament_name)))

												)

										) { // G 016

											fromLookup_row25 = null;
											row25 = row25Default;

										} // G 016

									} // G 46

									forceLooprow25 = false;

									///////////////////////////////////////////////
									// Starting Lookup Table "row24"
									///////////////////////////////////////////////

									boolean forceLooprow24 = false;

									row24Struct row24ObjectFromLookup = null;

									if (!rejectedInnerJoin_tMap_2) { // G_TM_M_020

										hasCasePrimitiveKeyWithNull_tMap_2 = false;

										Object exprKeyValue_row24__year = TalendDate.getPartOfDate("YEAR",
												TalendDate.parseDate("yyyy-MM-dd", row6.date));
										if (exprKeyValue_row24__year == null) {
											hasCasePrimitiveKeyWithNull_tMap_2 = true;
										} else {
											row24HashKey.year = (int) (Integer) exprKeyValue_row24__year;
										}

										row24HashKey.hashCodeDirty = true;

										if (!hasCasePrimitiveKeyWithNull_tMap_2) { // G_TM_M_091

											tHash_Lookup_row24.lookup(row24HashKey);

										} // G_TM_M_091

									} // G_TM_M_020

									row24Struct row24 = null;

									row24Struct fromLookup_row24 = null;
									row24 = row24Default;

									if (tHash_Lookup_row24 != null && tHash_Lookup_row24.hasNext()) { // G 099

										fromLookup_row24 = tHash_Lookup_row24.next();

									} // G 099

									if (fromLookup_row24 != null) {
										row24 = fromLookup_row24;
									}

									///////////////////////////////////////////////
									// Starting Lookup Table "row26"
									///////////////////////////////////////////////

									boolean forceLooprow26 = false;

									row26Struct row26ObjectFromLookup = null;

									if (!rejectedInnerJoin_tMap_2) { // G_TM_M_020

										hasCasePrimitiveKeyWithNull_tMap_2 = false;

										Object exprKeyValue_row26__year_season = row19.Year;
										if (exprKeyValue_row26__year_season == null) {
											hasCasePrimitiveKeyWithNull_tMap_2 = true;
										} else {
											row26HashKey.year_season = (int) (Integer) exprKeyValue_row26__year_season;
										}

										row26HashKey.sport_season = row19.Season;

										row26HashKey.hashCodeDirty = true;

										if (!hasCasePrimitiveKeyWithNull_tMap_2) { // G_TM_M_091

											tHash_Lookup_row26.lookup(row26HashKey);

										} // G_TM_M_091

									} // G_TM_M_020

									row26Struct row26 = null;

									row26Struct fromLookup_row26 = null;
									row26 = row26Default;

									if (tHash_Lookup_row26 != null && tHash_Lookup_row26.hasNext()) { // G 099

										fromLookup_row26 = tHash_Lookup_row26.next();

									} // G 099

									if (fromLookup_row26 != null) {
										row26 = fromLookup_row26;
									}

									///////////////////////////////////////////////
									// Starting Lookup Table "row12"
									///////////////////////////////////////////////

									boolean forceLooprow12 = false;

									row12Struct row12ObjectFromLookup = null;

									if (!rejectedInnerJoin_tMap_2) { // G_TM_M_020

										hasCasePrimitiveKeyWithNull_tMap_2 = false;

										row12HashKey.Join_Player = row6.player;

										row12HashKey.hashCodeDirty = true;

										tHash_Lookup_row12.lookup(row12HashKey);

										if (!tHash_Lookup_row12.hasNext()) { // G_TM_M_090

											rejectedInnerJoin_tMap_2 = true;

										} // G_TM_M_090

									} // G_TM_M_020

									row12Struct row12 = null;

									row12Struct fromLookup_row12 = null;
									row12 = row12Default;

									if (tHash_Lookup_row12 != null && tHash_Lookup_row12.hasNext()) { // G 099

										fromLookup_row12 = tHash_Lookup_row12.next();

									} // G 099

									if (fromLookup_row12 != null) {
										row12 = fromLookup_row12;
									}

									///////////////////////////////////////////////
									// Starting Lookup Table "row9"
									///////////////////////////////////////////////

									boolean forceLooprow9 = false;

									row9Struct row9ObjectFromLookup = null;

									if (!rejectedInnerJoin_tMap_2) { // G_TM_M_020

										hasCasePrimitiveKeyWithNull_tMap_2 = false;

										row9HashKey.Join_Title = row12.Join_Model;

										row9HashKey.hashCodeDirty = true;

										tHash_Lookup_row9.lookup(row9HashKey);

									} // G_TM_M_020

									row9Struct row9 = null;

									row9Struct fromLookup_row9 = null;
									row9 = row9Default;

									if (tHash_Lookup_row9 != null && tHash_Lookup_row9.hasNext()) { // G 099

										fromLookup_row9 = tHash_Lookup_row9.next();

									} // G 099

									if (fromLookup_row9 != null) {
										row9 = fromLookup_row9;
									}

									///////////////////////////////////////////////
									// Starting Lookup Table "row16"
									///////////////////////////////////////////////

									boolean forceLooprow16 = false;

									row16Struct row16ObjectFromLookup = null;

									if (!rejectedInnerJoin_tMap_2) { // G_TM_M_020

										hasCasePrimitiveKeyWithNull_tMap_2 = false;

										Object exprKeyValue_row16__id = row9.ID_equipement;
										if (exprKeyValue_row16__id == null) {
											hasCasePrimitiveKeyWithNull_tMap_2 = true;
										} else {
											row16HashKey.id = (int) (Integer) exprKeyValue_row16__id;
										}

										row16HashKey.hashCodeDirty = true;

										if (!hasCasePrimitiveKeyWithNull_tMap_2) { // G_TM_M_091

											tHash_Lookup_row16.lookup(row16HashKey);

										} // G_TM_M_091

									} // G_TM_M_020

									row16Struct row16 = null;

									row16Struct fromLookup_row16 = null;
									row16 = row16Default;

									if (tHash_Lookup_row16 != null && tHash_Lookup_row16.hasNext()) { // G 099

										fromLookup_row16 = tHash_Lookup_row16.next();

									} // G 099

									if (fromLookup_row16 != null) {
										row16 = fromLookup_row16;
									}

									///////////////////////////////////////////////
									// Starting Lookup Table "row18"
									///////////////////////////////////////////////

									boolean forceLooprow18 = false;

									row18Struct row18ObjectFromLookup = null;

									if (!rejectedInnerJoin_tMap_2) { // G_TM_M_020

										hasCasePrimitiveKeyWithNull_tMap_2 = false;

										row18HashKey.category = row19.Category;

										row18HashKey.hashCodeDirty = true;

										tHash_Lookup_row18.lookup(row18HashKey);

									} // G_TM_M_020

									row18Struct row18 = null;

									row18Struct fromLookup_row18 = null;
									row18 = row18Default;

									if (tHash_Lookup_row18 != null && tHash_Lookup_row18.hasNext()) { // G 099

										fromLookup_row18 = tHash_Lookup_row18.next();

									} // G 099

									if (fromLookup_row18 != null) {
										row18 = fromLookup_row18;
									}

									///////////////////////////////////////////////
									// Starting Lookup Table "row27"
									///////////////////////////////////////////////

									boolean forceLooprow27 = false;

									row27Struct row27ObjectFromLookup = null;

									if (!rejectedInnerJoin_tMap_2) { // G_TM_M_020

										hasCasePrimitiveKeyWithNull_tMap_2 = false;

										Object exprKeyValue_row27__id_cost = row18.id_cost;
										if (exprKeyValue_row27__id_cost == null) {
											hasCasePrimitiveKeyWithNull_tMap_2 = true;
										} else {
											row27HashKey.id_cost = (int) (Integer) exprKeyValue_row27__id_cost;
										}

										row27HashKey.hashCodeDirty = true;

										if (!hasCasePrimitiveKeyWithNull_tMap_2) { // G_TM_M_091

											tHash_Lookup_row27.lookup(row27HashKey);

										} // G_TM_M_091

									} // G_TM_M_020

									if (tHash_Lookup_row27 != null && tHash_Lookup_row27.getCount(row27HashKey) > 1) { // G
																														// 071

										// System.out.println("WARNING: UNIQUE MATCH is configured for the lookup
										// 'row27' and it contains more one result from keys : row27.id_cost = '" +
										// row27HashKey.id_cost + "'");
									} // G 071

									row27Struct row27 = null;

									row27Struct fromLookup_row27 = null;
									row27 = row27Default;

									if (tHash_Lookup_row27 != null && tHash_Lookup_row27.hasNext()) { // G 099

										fromLookup_row27 = tHash_Lookup_row27.next();

									} // G 099

									if (fromLookup_row27 != null) {
										row27 = fromLookup_row27;
									}

									///////////////////////////////////////////////
									// Starting Lookup Table "row30"
									///////////////////////////////////////////////

									boolean forceLooprow30 = false;

									row30Struct row30ObjectFromLookup = null;

									if (!rejectedInnerJoin_tMap_2) { // G_TM_M_020

										hasCasePrimitiveKeyWithNull_tMap_2 = false;

										row30HashKey.tournament_name_normalized = row6.tournament_name;

										row30HashKey.hashCodeDirty = true;

										tHash_Lookup_row30.lookup(row30HashKey);

									} // G_TM_M_020

									if (tHash_Lookup_row30 != null && tHash_Lookup_row30.getCount(row30HashKey) > 1) { // G
																														// 071

										// System.out.println("WARNING: UNIQUE MATCH is configured for the lookup
										// 'row30' and it contains more one result from keys :
										// row30.tournament_name_normalized = '" +
										// row30HashKey.tournament_name_normalized + "'");
									} // G 071

									row30Struct row30 = null;

									row30Struct fromLookup_row30 = null;
									row30 = row30Default;

									if (tHash_Lookup_row30 != null && tHash_Lookup_row30.hasNext()) { // G 099

										fromLookup_row30 = tHash_Lookup_row30.next();

									} // G 099

									if (fromLookup_row30 != null) {
										row30 = fromLookup_row30;
									}

									// ###############################
									{ // start of Var scope

										// ###############################
										// # Vars tables

										Var__tMap_2__Struct Var = Var__tMap_2;// ###############################
										// ###############################
										// # Output tables

										out3 = null;

										if (!rejectedInnerJoin_tMap_2) {

// # Output table : 'out3'
											out3_tmp.id_Fact = Numeric.sequence("seq1", 1, 1);
											out3_tmp.ID_player = row20.ID_player;
											out3_tmp.id_budget = row18.id_cost;
											out3_tmp.ID_equipement = row12.id;
											out3_tmp.id_saison = row26.ID_saison;
											out3_tmp.ID_temps = row24.ID_temps;
											out3_tmp.id_tournament = row19.id_tournament;
											out3_tmp.points = row6.points;
											out3_tmp.Year = row19.Year;
											out3_tmp.WINS_per_match = (row21.matchs_joues != null
													&& row21.matchs_joues != 0 && row21.victoires != null
															? new java.math.BigDecimal(row21.victoires).divide(
																	new java.math.BigDecimal(row21.matchs_joues), 6,
																	java.math.RoundingMode.HALF_UP)
															: java.math.BigDecimal.ZERO);
											out3_tmp.Tier = row20.Tier;
											out3_tmp.matchs_joues = row21.matchs_joues;
											out3_tmp.victoires = row21.victoires;
											out3_tmp.classement_mondial = row21.classement_mondial;
											out3_tmp.Abonnes_Instagram_Novembre_2025 = row22.Abonnes_Instagram_Novembre_2025;
											out3_tmp.ID_location = row23.ID_location;
											out3_tmp.ID_Sponsor = row25.ID_Sponsor;
											out3_tmp.price = row16.price;
											out3_tmp.real_cost_min = row27.real_cost_min;
											out3_tmp.real_cost_max = row27.real_cost_max;
											out3_tmp.prize_money_min = row27.prize_money_min;
											out3_tmp.prize_money_max = row27.prize_money_max;
											out3_tmp.Nombre_de_spectateurs = row30.Nombre_de_spectateurs;
											out3 = out3_tmp;
										} // closing inner join bracket (2)
// ###############################

									} // end of Var scope

									rejectedInnerJoin_tMap_2 = false;

									tos_count_tMap_2++;

									/**
									 * [tMap_2 main ] stop
									 */

									/**
									 * [tMap_2 process_data_begin ] start
									 */

									currentComponent = "tMap_2";

									/**
									 * [tMap_2 process_data_begin ] stop
									 */
// Start of branch "out3"
									if (out3 != null) {

										/**
										 * [tDBOutput_1 main ] start
										 */

										currentComponent = "tDBOutput_1";

										if (execStat) {
											runStat.updateStatOnConnection(iterateId, 1, 1

													, "out3"

											);
										}

										whetherReject_tDBOutput_1 = false;
										if (out3.id_Fact == null) {
											pstmt_tDBOutput_1.setNull(1, java.sql.Types.INTEGER);
										} else {
											pstmt_tDBOutput_1.setInt(1, out3.id_Fact);
										}

										pstmt_tDBOutput_1.setInt(2, out3.ID_player);

										pstmt_tDBOutput_1.setInt(3, out3.id_budget);

										pstmt_tDBOutput_1.setInt(4, out3.ID_equipement);

										pstmt_tDBOutput_1.setInt(5, out3.id_saison);

										pstmt_tDBOutput_1.setInt(6, out3.ID_temps);

										pstmt_tDBOutput_1.setInt(7, out3.id_tournament);

										pstmt_tDBOutput_1.setBigDecimal(8, out3.points);

										if (out3.Year == null) {
											pstmt_tDBOutput_1.setNull(9, java.sql.Types.INTEGER);
										} else {
											pstmt_tDBOutput_1.setInt(9, out3.Year);
										}

										pstmt_tDBOutput_1.setBigDecimal(10, out3.WINS_per_match);

										if (out3.Tier == null) {
											pstmt_tDBOutput_1.setNull(11, java.sql.Types.VARCHAR);
										} else {
											pstmt_tDBOutput_1.setString(11, out3.Tier);
										}

										if (out3.matchs_joues == null) {
											pstmt_tDBOutput_1.setNull(12, java.sql.Types.INTEGER);
										} else {
											pstmt_tDBOutput_1.setInt(12, out3.matchs_joues);
										}

										if (out3.victoires == null) {
											pstmt_tDBOutput_1.setNull(13, java.sql.Types.INTEGER);
										} else {
											pstmt_tDBOutput_1.setInt(13, out3.victoires);
										}

										if (out3.classement_mondial == null) {
											pstmt_tDBOutput_1.setNull(14, java.sql.Types.INTEGER);
										} else {
											pstmt_tDBOutput_1.setInt(14, out3.classement_mondial);
										}

										if (out3.Abonnes_Instagram_Novembre_2025 == null) {
											pstmt_tDBOutput_1.setNull(15, java.sql.Types.VARCHAR);
										} else {
											pstmt_tDBOutput_1.setString(15, out3.Abonnes_Instagram_Novembre_2025);
										}

										pstmt_tDBOutput_1.setInt(16, out3.ID_location);

										pstmt_tDBOutput_1.setInt(17, out3.ID_Sponsor);

										pstmt_tDBOutput_1.setBigDecimal(18, out3.price);

										pstmt_tDBOutput_1.setBigDecimal(19, out3.real_cost_min);

										pstmt_tDBOutput_1.setBigDecimal(20, out3.real_cost_max);

										pstmt_tDBOutput_1.setBigDecimal(21, out3.prize_money_min);

										pstmt_tDBOutput_1.setBigDecimal(22, out3.prize_money_max);

										if (out3.Nombre_de_spectateurs == null) {
											pstmt_tDBOutput_1.setNull(23, java.sql.Types.INTEGER);
										} else {
											pstmt_tDBOutput_1.setInt(23, out3.Nombre_de_spectateurs);
										}

										pstmt_tDBOutput_1.addBatch();
										nb_line_tDBOutput_1++;

										batchSizeCounter_tDBOutput_1++;
										if (batchSize_tDBOutput_1 <= batchSizeCounter_tDBOutput_1) {
											try {
												int countSum_tDBOutput_1 = 0;
												for (int countEach_tDBOutput_1 : pstmt_tDBOutput_1.executeBatch()) {
													countSum_tDBOutput_1 += (countEach_tDBOutput_1 == java.sql.Statement.EXECUTE_FAILED
															? 0
															: 1);
												}
												rowsToCommitCount_tDBOutput_1 += countSum_tDBOutput_1;
												insertedCount_tDBOutput_1 += countSum_tDBOutput_1;
											} catch (java.sql.BatchUpdateException e) {
												globalMap.put("tDBOutput_1_ERROR_MESSAGE", e.getMessage());
												int countSum_tDBOutput_1 = 0;
												for (int countEach_tDBOutput_1 : e.getUpdateCounts()) {
													countSum_tDBOutput_1 += (countEach_tDBOutput_1 < 0 ? 0
															: countEach_tDBOutput_1);
												}
												rowsToCommitCount_tDBOutput_1 += countSum_tDBOutput_1;
												insertedCount_tDBOutput_1 += countSum_tDBOutput_1;
												System.err.println(e.getMessage());
											}

											batchSizeCounter_tDBOutput_1 = 0;
										}
										commitCounter_tDBOutput_1++;

										if (commitEvery_tDBOutput_1 <= commitCounter_tDBOutput_1) {

											try {
												int countSum_tDBOutput_1 = 0;
												for (int countEach_tDBOutput_1 : pstmt_tDBOutput_1.executeBatch()) {
													countSum_tDBOutput_1 += (countEach_tDBOutput_1 < 0 ? 0 : 1);
												}
												rowsToCommitCount_tDBOutput_1 += countSum_tDBOutput_1;
												insertedCount_tDBOutput_1 += countSum_tDBOutput_1;
											} catch (java.sql.BatchUpdateException e) {
												globalMap.put("tDBOutput_1_ERROR_MESSAGE", e.getMessage());
												int countSum_tDBOutput_1 = 0;
												for (int countEach_tDBOutput_1 : e.getUpdateCounts()) {
													countSum_tDBOutput_1 += (countEach_tDBOutput_1 < 0 ? 0
															: countEach_tDBOutput_1);
												}
												rowsToCommitCount_tDBOutput_1 += countSum_tDBOutput_1;
												insertedCount_tDBOutput_1 += countSum_tDBOutput_1;
												System.err.println(e.getMessage());

											}
											if (rowsToCommitCount_tDBOutput_1 != 0) {
											}
											conn_tDBOutput_1.commit();
											if (rowsToCommitCount_tDBOutput_1 != 0) {
												rowsToCommitCount_tDBOutput_1 = 0;
											}
											commitCounter_tDBOutput_1 = 0;

										}

										tos_count_tDBOutput_1++;

										/**
										 * [tDBOutput_1 main ] stop
										 */

										/**
										 * [tDBOutput_1 process_data_begin ] start
										 */

										currentComponent = "tDBOutput_1";

										/**
										 * [tDBOutput_1 process_data_begin ] stop
										 */

										/**
										 * [tDBOutput_1 process_data_end ] start
										 */

										currentComponent = "tDBOutput_1";

										/**
										 * [tDBOutput_1 process_data_end ] stop
										 */

									} // End of branch "out3"

								} // close loop of lookup 'row25' // G_TM_M_043

							} // close loop of lookup 'row23' // G_TM_M_043

							/**
							 * [tMap_2 process_data_end ] start
							 */

							currentComponent = "tMap_2";

							/**
							 * [tMap_2 process_data_end ] stop
							 */

							/**
							 * [tJavaRow_10 process_data_end ] start
							 */

							currentComponent = "tJavaRow_10";

							/**
							 * [tJavaRow_10 process_data_end ] stop
							 */

							/**
							 * [tUnite_1 process_data_end ] start
							 */

							currentComponent = "tUnite_1";

							/**
							 * [tUnite_1 process_data_end ] stop
							 */

						} // End of branch "out1"

						/**
						 * [tMap_1 process_data_end ] start
						 */

						currentComponent = "tMap_1";

						/**
						 * [tMap_1 process_data_end ] stop
						 */

						/**
						 * [tDBInput_9 process_data_end ] start
						 */

						currentComponent = "tDBInput_9";

						/**
						 * [tDBInput_9 process_data_end ] stop
						 */

						/**
						 * [tDBInput_9 end ] start
						 */

						currentComponent = "tDBInput_9";

					}
				} finally {
					if (rs_tDBInput_9 != null) {
						rs_tDBInput_9.close();
					}
					if (stmt_tDBInput_9 != null) {
						stmt_tDBInput_9.close();
					}
					if (conn_tDBInput_9 != null && !conn_tDBInput_9.isClosed()) {

						conn_tDBInput_9.close();

						if ("com.mysql.cj.jdbc.Driver".equals((String) globalMap.get("driverClass_"))
								&& routines.system.BundleUtils.inOSGi()) {
							Class.forName("com.mysql.cj.jdbc.AbandonedConnectionCleanupThread")
									.getMethod("checkedShutdown").invoke(null, (Object[]) null);
						}

					}

				}

				globalMap.put("tDBInput_9_NB_LINE", nb_line_tDBInput_9);

				ok_Hash.put("tDBInput_9", true);
				end_Hash.put("tDBInput_9", System.currentTimeMillis());

				/**
				 * [tDBInput_9 end ] stop
				 */

				/**
				 * [tMap_1 end ] start
				 */

				currentComponent = "tMap_1";

// ###############################
// # Lookup hashes releasing
// ###############################      

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row1");
				}

				ok_Hash.put("tMap_1", true);
				end_Hash.put("tMap_1", System.currentTimeMillis());

				/**
				 * [tMap_1 end ] stop
				 */

				/**
				 * [tMap_3 begin ] start
				 */

				ok_Hash.put("tMap_3", false);
				start_Hash.put("tMap_3", System.currentTimeMillis());

				currentComponent = "tMap_3";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row4");
				}

				int tos_count_tMap_3 = 0;

// ###############################
// # Lookup's keys initialization
// ###############################        

// ###############################
// # Vars initialization
				class Var__tMap_3__Struct {
				}
				Var__tMap_3__Struct Var__tMap_3 = new Var__tMap_3__Struct();
// ###############################

// ###############################
// # Outputs initialization
				out2Struct out2_tmp = new out2Struct();
// ###############################

				/**
				 * [tMap_3 begin ] stop
				 */

				/**
				 * [tDBInput_11 begin ] start
				 */

				ok_Hash.put("tDBInput_11", false);
				start_Hash.put("tDBInput_11", System.currentTimeMillis());

				currentComponent = "tDBInput_11";

				int tos_count_tDBInput_11 = 0;

				java.util.Calendar calendar_tDBInput_11 = java.util.Calendar.getInstance();
				calendar_tDBInput_11.set(0, 0, 0, 0, 0, 0);
				java.util.Date year0_tDBInput_11 = calendar_tDBInput_11.getTime();
				int nb_line_tDBInput_11 = 0;
				java.sql.Connection conn_tDBInput_11 = null;
				String driverClass_tDBInput_11 = "com.mysql.cj.jdbc.Driver";
				java.lang.Class jdbcclazz_tDBInput_11 = java.lang.Class.forName(driverClass_tDBInput_11);
				String dbUser_tDBInput_11 = "root";

				final String decryptedPassword_tDBInput_11 = routines.system.PasswordEncryptUtil
						.decryptPassword("enc:routine.encryption.key.v1:zdAyTmtRTelGe//b/fea/xH1nwBk2M7lvLHBGQ==");

				String dbPwd_tDBInput_11 = decryptedPassword_tDBInput_11;

				String properties_tDBInput_11 = "noDatetimeStringSync=true&enabledTLSProtocols=TLSv1.2,TLSv1.1,TLSv1";
				if (properties_tDBInput_11 == null || properties_tDBInput_11.trim().length() == 0) {
					properties_tDBInput_11 = "";
				}
				String url_tDBInput_11 = "jdbc:mysql://" + "localhost" + ":" + "4306" + "/" + "DB_PADEL" + "?"
						+ properties_tDBInput_11;

				conn_tDBInput_11 = java.sql.DriverManager.getConnection(url_tDBInput_11, dbUser_tDBInput_11,
						dbPwd_tDBInput_11);

				java.sql.Statement stmt_tDBInput_11 = conn_tDBInput_11.createStatement();

				String dbquery_tDBInput_11 = "SELECT \n  `matches`.`position`, \n  `matches`.`seed`, \n  `matches`.`player_1`, \n  `matches`.`player_2`, \n  `matches`.`na"
						+ "t`, \n  `matches`.`round_reach`, \n  `matches`.`last_score`, \n  `matches`.`points`, \n  `matches`.`status`, \n  `matches`.`m"
						+ "ain_draw`, \n  `matches`.`date`, \n  `matches`.`tournament_name`, \n  `matches`.`location`, \n  `matches`.`prize`\nFROM `matc"
						+ "hes`";

				globalMap.put("tDBInput_11_QUERY", dbquery_tDBInput_11);
				java.sql.ResultSet rs_tDBInput_11 = null;

				try {
					rs_tDBInput_11 = stmt_tDBInput_11.executeQuery(dbquery_tDBInput_11);
					java.sql.ResultSetMetaData rsmd_tDBInput_11 = rs_tDBInput_11.getMetaData();
					int colQtyInRs_tDBInput_11 = rsmd_tDBInput_11.getColumnCount();

					String tmpContent_tDBInput_11 = null;

					while (rs_tDBInput_11.next()) {
						nb_line_tDBInput_11++;

						if (colQtyInRs_tDBInput_11 < 1) {
							row4.position = null;
						} else {

							row4.position = rs_tDBInput_11.getInt(1);
							if (rs_tDBInput_11.wasNull()) {
								row4.position = null;
							}
						}
						if (colQtyInRs_tDBInput_11 < 2) {
							row4.seed = null;
						} else {

							row4.seed = rs_tDBInput_11.getBigDecimal(2);
							if (rs_tDBInput_11.wasNull()) {
								row4.seed = null;
							}
						}
						if (colQtyInRs_tDBInput_11 < 3) {
							row4.player_1 = null;
						} else {

							row4.player_1 = routines.system.JDBCUtil.getString(rs_tDBInput_11, 3, false);
						}
						if (colQtyInRs_tDBInput_11 < 4) {
							row4.player_2 = null;
						} else {

							row4.player_2 = routines.system.JDBCUtil.getString(rs_tDBInput_11, 4, false);
						}
						if (colQtyInRs_tDBInput_11 < 5) {
							row4.nat = null;
						} else {

							row4.nat = routines.system.JDBCUtil.getString(rs_tDBInput_11, 5, false);
						}
						if (colQtyInRs_tDBInput_11 < 6) {
							row4.round_reach = null;
						} else {

							row4.round_reach = routines.system.JDBCUtil.getString(rs_tDBInput_11, 6, false);
						}
						if (colQtyInRs_tDBInput_11 < 7) {
							row4.last_score = null;
						} else {

							row4.last_score = routines.system.JDBCUtil.getString(rs_tDBInput_11, 7, false);
						}
						if (colQtyInRs_tDBInput_11 < 8) {
							row4.points = null;
						} else {

							row4.points = rs_tDBInput_11.getBigDecimal(8);
							if (rs_tDBInput_11.wasNull()) {
								row4.points = null;
							}
						}
						if (colQtyInRs_tDBInput_11 < 9) {
							row4.status = null;
						} else {

							row4.status = routines.system.JDBCUtil.getString(rs_tDBInput_11, 9, false);
						}
						if (colQtyInRs_tDBInput_11 < 10) {
							row4.main_draw = null;
						} else {

							row4.main_draw = routines.system.JDBCUtil.getString(rs_tDBInput_11, 10, false);
						}
						if (colQtyInRs_tDBInput_11 < 11) {
							row4.date = null;
						} else {

							row4.date = routines.system.JDBCUtil.getString(rs_tDBInput_11, 11, false);
						}
						if (colQtyInRs_tDBInput_11 < 12) {
							row4.tournament_name = null;
						} else {

							row4.tournament_name = routines.system.JDBCUtil.getString(rs_tDBInput_11, 12, false);
						}
						if (colQtyInRs_tDBInput_11 < 13) {
							row4.location = null;
						} else {

							row4.location = routines.system.JDBCUtil.getString(rs_tDBInput_11, 13, false);
						}
						if (colQtyInRs_tDBInput_11 < 14) {
							row4.prize = null;
						} else {

							row4.prize = rs_tDBInput_11.getBigDecimal(14);
							if (rs_tDBInput_11.wasNull()) {
								row4.prize = null;
							}
						}

						/**
						 * [tDBInput_11 begin ] stop
						 */

						/**
						 * [tDBInput_11 main ] start
						 */

						currentComponent = "tDBInput_11";

						tos_count_tDBInput_11++;

						/**
						 * [tDBInput_11 main ] stop
						 */

						/**
						 * [tDBInput_11 process_data_begin ] start
						 */

						currentComponent = "tDBInput_11";

						/**
						 * [tDBInput_11 process_data_begin ] stop
						 */

						/**
						 * [tMap_3 main ] start
						 */

						currentComponent = "tMap_3";

						if (execStat) {
							runStat.updateStatOnConnection(iterateId, 1, 1

									, "row4"

							);
						}

						boolean hasCasePrimitiveKeyWithNull_tMap_3 = false;

						// ###############################
						// # Input tables (lookups)
						boolean rejectedInnerJoin_tMap_3 = false;
						boolean mainRowRejected_tMap_3 = false;

						// ###############################
						{ // start of Var scope

							// ###############################
							// # Vars tables

							Var__tMap_3__Struct Var = Var__tMap_3;// ###############################
							// ###############################
							// # Output tables

							out2 = null;

// # Output table : 'out2'
							out2_tmp.position = row4.position;
							out2_tmp.seed = row4.seed;
							out2_tmp.player = row4.player_2;
							out2_tmp.nat = row4.nat;
							out2_tmp.round_search = row4.round_reach;
							out2_tmp.last_score = row4.last_score;
							out2_tmp.points = row4.points;
							out2_tmp.status = row4.status;
							out2_tmp.main_draw = row4.main_draw;
							out2_tmp.date = row4.date;
							out2_tmp.tournament_name = row4.tournament_name;
							out2_tmp.location = row4.location;
							out2_tmp.prize = row4.prize;
							out2 = out2_tmp;
// ###############################

						} // end of Var scope

						rejectedInnerJoin_tMap_3 = false;

						tos_count_tMap_3++;

						/**
						 * [tMap_3 main ] stop
						 */

						/**
						 * [tMap_3 process_data_begin ] start
						 */

						currentComponent = "tMap_3";

						/**
						 * [tMap_3 process_data_begin ] stop
						 */
// Start of branch "out2"
						if (out2 != null) {

							/**
							 * [tUnite_1 main ] start
							 */

							currentComponent = "tUnite_1";

							if (execStat) {
								runStat.updateStatOnConnection(iterateId, 1, 1

										, "out2"

								);
							}

//////////

// for output
							row5 = new row5Struct();

							row5.position = out2.position;
							row5.seed = out2.seed;
							row5.player = out2.player;
							row5.nat = out2.nat;
							row5.round_search = out2.round_search;
							row5.last_score = out2.last_score;
							row5.points = out2.points;
							row5.status = out2.status;
							row5.main_draw = out2.main_draw;
							row5.date = out2.date;
							row5.tournament_name = out2.tournament_name;
							row5.location = out2.location;
							row5.prize = out2.prize;

							nb_line_tUnite_1++;

//////////

							tos_count_tUnite_1++;

							/**
							 * [tUnite_1 main ] stop
							 */

							/**
							 * [tUnite_1 process_data_begin ] start
							 */

							currentComponent = "tUnite_1";

							/**
							 * [tUnite_1 process_data_begin ] stop
							 */

							/**
							 * [tJavaRow_10 main ] start
							 */

							currentComponent = "tJavaRow_10";

							if (execStat) {
								runStat.updateStatOnConnection(iterateId, 1, 1

										, "row5"

								);
							}

							// --------- NORMALISATION DES JOUEURS ---------
							String player = row5.player;
							if (player != null) {
								// Supprime les accents
								player = java.text.Normalizer.normalize(player, java.text.Normalizer.Form.NFD);
								player = player.replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
								player = player.toUpperCase().trim().replaceAll("\\s+", " ");

								// Inverse prénom / nom si format "NOM, Prénom"
								if (player.contains(",")) {
									String[] parts = player.split(",");
									if (parts.length >= 2) {
										player = parts[1].trim() + " " + parts[0].trim();
									}
								}
							}

// --------- NORMALISATION DU NOM DU TOURNOI ---------
							String tournoi = row5.tournament_name;
							if (tournoi != null) {
								tournoi = java.text.Normalizer.normalize(tournoi, java.text.Normalizer.Form.NFD);
								tournoi = tournoi.replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
								tournoi = tournoi.toUpperCase().trim().replaceAll("\\s+", " ");
							}

// --------- OUTPUT ---------
							row6.position = row5.position;
							row6.seed = row5.seed;
							row6.player = player;
							row6.nat = row5.nat;
							row6.round_search = row5.round_search;
							row6.last_score = row5.last_score;
							row6.points = row5.points;
							row6.date = row5.date;
							row6.main_draw = row5.main_draw;
							row6.tournament_name = tournoi;

							nb_line_tJavaRow_10++;

							tos_count_tJavaRow_10++;

							/**
							 * [tJavaRow_10 main ] stop
							 */

							/**
							 * [tJavaRow_10 process_data_begin ] start
							 */

							currentComponent = "tJavaRow_10";

							/**
							 * [tJavaRow_10 process_data_begin ] stop
							 */

							/**
							 * [tMap_2 main ] start
							 */

							currentComponent = "tMap_2";

							if (execStat) {
								runStat.updateStatOnConnection(iterateId, 1, 1

										, "row6"

								);
							}

							boolean hasCasePrimitiveKeyWithNull_tMap_2 = false;

							// ###############################
							// # Input tables (lookups)
							boolean rejectedInnerJoin_tMap_2 = false;
							boolean mainRowRejected_tMap_2 = false;

							///////////////////////////////////////////////
							// Starting Lookup Table "row19"
							///////////////////////////////////////////////

							boolean forceLooprow19 = false;

							row19Struct row19ObjectFromLookup = null;

							if (!rejectedInnerJoin_tMap_2) { // G_TM_M_020

								hasCasePrimitiveKeyWithNull_tMap_2 = false;

								row19HashKey.Tournament_Name = row6.tournament_name;

								row19HashKey.hashCodeDirty = true;

								tHash_Lookup_row19.lookup(row19HashKey);

							} // G_TM_M_020

							row19Struct row19 = null;

							row19Struct fromLookup_row19 = null;
							row19 = row19Default;

							if (tHash_Lookup_row19 != null && tHash_Lookup_row19.hasNext()) { // G 099

								fromLookup_row19 = tHash_Lookup_row19.next();

							} // G 099

							if (fromLookup_row19 != null) {
								row19 = fromLookup_row19;
							}

							///////////////////////////////////////////////
							// Starting Lookup Table "row20"
							///////////////////////////////////////////////

							boolean forceLooprow20 = false;

							row20Struct row20ObjectFromLookup = null;

							if (!rejectedInnerJoin_tMap_2) { // G_TM_M_020

								hasCasePrimitiveKeyWithNull_tMap_2 = false;

								row20HashKey.Clean_Name = row6.player;

								row20HashKey.hashCodeDirty = true;

								tHash_Lookup_row20.lookup(row20HashKey);

							} // G_TM_M_020

							row20Struct row20 = null;

							row20Struct fromLookup_row20 = null;
							row20 = row20Default;

							if (tHash_Lookup_row20 != null && tHash_Lookup_row20.hasNext()) { // G 099

								fromLookup_row20 = tHash_Lookup_row20.next();

							} // G 099

							if (fromLookup_row20 != null) {
								row20 = fromLookup_row20;
							}

							///////////////////////////////////////////////
							// Starting Lookup Table "row21"
							///////////////////////////////////////////////

							boolean forceLooprow21 = false;

							row21Struct row21ObjectFromLookup = null;

							if (!rejectedInnerJoin_tMap_2) { // G_TM_M_020

								hasCasePrimitiveKeyWithNull_tMap_2 = false;

								row21HashKey.joueur = row6.player;

								row21HashKey.hashCodeDirty = true;

								tHash_Lookup_row21.lookup(row21HashKey);

							} // G_TM_M_020

							row21Struct row21 = null;

							row21Struct fromLookup_row21 = null;
							row21 = row21Default;

							if (tHash_Lookup_row21 != null && tHash_Lookup_row21.hasNext()) { // G 099

								fromLookup_row21 = tHash_Lookup_row21.next();

							} // G 099

							if (fromLookup_row21 != null) {
								row21 = fromLookup_row21;
							}

							///////////////////////////////////////////////
							// Starting Lookup Table "row22"
							///////////////////////////////////////////////

							boolean forceLooprow22 = false;

							row22Struct row22ObjectFromLookup = null;

							if (!rejectedInnerJoin_tMap_2) { // G_TM_M_020

								hasCasePrimitiveKeyWithNull_tMap_2 = false;

								row22HashKey.Nom = row21.joueur;

								row22HashKey.hashCodeDirty = true;

								tHash_Lookup_row22.lookup(row22HashKey);

								if (!tHash_Lookup_row22.hasNext()) { // G_TM_M_090

									rejectedInnerJoin_tMap_2 = true;

								} // G_TM_M_090

							} // G_TM_M_020

							row22Struct row22 = null;

							row22Struct fromLookup_row22 = null;
							row22 = row22Default;

							if (tHash_Lookup_row22 != null && tHash_Lookup_row22.hasNext()) { // G 099

								fromLookup_row22 = tHash_Lookup_row22.next();

							} // G 099

							if (fromLookup_row22 != null) {
								row22 = fromLookup_row22;
							}

							///////////////////////////////////////////////
							// Starting Lookup Table "row23"
							///////////////////////////////////////////////

							boolean forceLooprow23 = false;

							row23Struct row23ObjectFromLookup = null;

							if (!rejectedInnerJoin_tMap_2) { // G_TM_M_020

								hasCasePrimitiveKeyWithNull_tMap_2 = false;

								Object exprKeyValue_row23__ID_location = row19.id_tournament;
								if (exprKeyValue_row23__ID_location == null) {
									hasCasePrimitiveKeyWithNull_tMap_2 = true;
								} else {
									row23HashKey.ID_location = (int) (Integer) exprKeyValue_row23__ID_location;
								}

								row23HashKey.hashCodeDirty = true;

								if (!hasCasePrimitiveKeyWithNull_tMap_2) { // G_TM_M_091

									tHash_Lookup_row23.lookup(row23HashKey);

								} // G_TM_M_091

								if (hasCasePrimitiveKeyWithNull_tMap_2 || !tHash_Lookup_row23.hasNext()) { // G_TM_M_090

									forceLooprow23 = true;

								} // G_TM_M_090

							} // G_TM_M_020

							else { // G 20 - G 21
								forceLooprow23 = true;
							} // G 21

							row23Struct row23 = null;

							while ((tHash_Lookup_row23 != null && tHash_Lookup_row23.hasNext()) || forceLooprow23) { // G_TM_M_043

								// CALL close loop of lookup 'row23'

								row23Struct fromLookup_row23 = null;
								row23 = row23Default;

								if (!forceLooprow23) { // G 46

									fromLookup_row23 = tHash_Lookup_row23.next();

									if (fromLookup_row23 != null) {
										row23 = fromLookup_row23;
									}

								} // G 46

								forceLooprow23 = false;

								///////////////////////////////////////////////
								// Starting Lookup Table "row25"
								///////////////////////////////////////////////

								boolean forceLooprow25 = false;

								row25Struct row25ObjectFromLookup = null;

								if (!rejectedInnerJoin_tMap_2) { // G_TM_M_020

									hasCasePrimitiveKeyWithNull_tMap_2 = false;

									row25HashKey.Season = TalendDate.getPartOfDate("YEAR",
											TalendDate.parseDate("yyyy-MM-dd", row6.date));

									row25HashKey.hashCodeDirty = true;

									tHash_Lookup_row25.lookup(row25HashKey);

									if (!tHash_Lookup_row25.hasNext()) { // G_TM_M_090

										forceLooprow25 = true;

									} // G_TM_M_090

								} // G_TM_M_020

								else { // G 20 - G 21
									forceLooprow25 = true;
								} // G 21

								row25Struct row25 = null;

								while ((tHash_Lookup_row25 != null && tHash_Lookup_row25.hasNext()) || forceLooprow25) { // G_TM_M_043

									// CALL close loop of lookup 'row25'

									row25Struct fromLookup_row25 = null;
									row25 = row25Default;

									if (!forceLooprow25) { // G 46

										fromLookup_row25 = tHash_Lookup_row25.next();

										if (fromLookup_row25 != null) {
											row25 = fromLookup_row25;
										}

										if (!rejectedInnerJoin_tMap_2 &&

												!(

												(StringHandling.UPCASE(row25.Tournament_Scope).equals("TOUR ENTIER"))
														|| (row25.Tournament_Name != null
																&& StringHandling.UPCASE(row25.Tournament_Name).equals(
																		StringHandling.UPCASE(row6.tournament_name)))

												)

										) { // G 016

											fromLookup_row25 = null;
											row25 = row25Default;

										} // G 016

									} // G 46

									forceLooprow25 = false;

									///////////////////////////////////////////////
									// Starting Lookup Table "row24"
									///////////////////////////////////////////////

									boolean forceLooprow24 = false;

									row24Struct row24ObjectFromLookup = null;

									if (!rejectedInnerJoin_tMap_2) { // G_TM_M_020

										hasCasePrimitiveKeyWithNull_tMap_2 = false;

										Object exprKeyValue_row24__year = TalendDate.getPartOfDate("YEAR",
												TalendDate.parseDate("yyyy-MM-dd", row6.date));
										if (exprKeyValue_row24__year == null) {
											hasCasePrimitiveKeyWithNull_tMap_2 = true;
										} else {
											row24HashKey.year = (int) (Integer) exprKeyValue_row24__year;
										}

										row24HashKey.hashCodeDirty = true;

										if (!hasCasePrimitiveKeyWithNull_tMap_2) { // G_TM_M_091

											tHash_Lookup_row24.lookup(row24HashKey);

										} // G_TM_M_091

									} // G_TM_M_020

									row24Struct row24 = null;

									row24Struct fromLookup_row24 = null;
									row24 = row24Default;

									if (tHash_Lookup_row24 != null && tHash_Lookup_row24.hasNext()) { // G 099

										fromLookup_row24 = tHash_Lookup_row24.next();

									} // G 099

									if (fromLookup_row24 != null) {
										row24 = fromLookup_row24;
									}

									///////////////////////////////////////////////
									// Starting Lookup Table "row26"
									///////////////////////////////////////////////

									boolean forceLooprow26 = false;

									row26Struct row26ObjectFromLookup = null;

									if (!rejectedInnerJoin_tMap_2) { // G_TM_M_020

										hasCasePrimitiveKeyWithNull_tMap_2 = false;

										Object exprKeyValue_row26__year_season = row19.Year;
										if (exprKeyValue_row26__year_season == null) {
											hasCasePrimitiveKeyWithNull_tMap_2 = true;
										} else {
											row26HashKey.year_season = (int) (Integer) exprKeyValue_row26__year_season;
										}

										row26HashKey.sport_season = row19.Season;

										row26HashKey.hashCodeDirty = true;

										if (!hasCasePrimitiveKeyWithNull_tMap_2) { // G_TM_M_091

											tHash_Lookup_row26.lookup(row26HashKey);

										} // G_TM_M_091

									} // G_TM_M_020

									row26Struct row26 = null;

									row26Struct fromLookup_row26 = null;
									row26 = row26Default;

									if (tHash_Lookup_row26 != null && tHash_Lookup_row26.hasNext()) { // G 099

										fromLookup_row26 = tHash_Lookup_row26.next();

									} // G 099

									if (fromLookup_row26 != null) {
										row26 = fromLookup_row26;
									}

									///////////////////////////////////////////////
									// Starting Lookup Table "row12"
									///////////////////////////////////////////////

									boolean forceLooprow12 = false;

									row12Struct row12ObjectFromLookup = null;

									if (!rejectedInnerJoin_tMap_2) { // G_TM_M_020

										hasCasePrimitiveKeyWithNull_tMap_2 = false;

										row12HashKey.Join_Player = row6.player;

										row12HashKey.hashCodeDirty = true;

										tHash_Lookup_row12.lookup(row12HashKey);

										if (!tHash_Lookup_row12.hasNext()) { // G_TM_M_090

											rejectedInnerJoin_tMap_2 = true;

										} // G_TM_M_090

									} // G_TM_M_020

									row12Struct row12 = null;

									row12Struct fromLookup_row12 = null;
									row12 = row12Default;

									if (tHash_Lookup_row12 != null && tHash_Lookup_row12.hasNext()) { // G 099

										fromLookup_row12 = tHash_Lookup_row12.next();

									} // G 099

									if (fromLookup_row12 != null) {
										row12 = fromLookup_row12;
									}

									///////////////////////////////////////////////
									// Starting Lookup Table "row9"
									///////////////////////////////////////////////

									boolean forceLooprow9 = false;

									row9Struct row9ObjectFromLookup = null;

									if (!rejectedInnerJoin_tMap_2) { // G_TM_M_020

										hasCasePrimitiveKeyWithNull_tMap_2 = false;

										row9HashKey.Join_Title = row12.Join_Model;

										row9HashKey.hashCodeDirty = true;

										tHash_Lookup_row9.lookup(row9HashKey);

									} // G_TM_M_020

									row9Struct row9 = null;

									row9Struct fromLookup_row9 = null;
									row9 = row9Default;

									if (tHash_Lookup_row9 != null && tHash_Lookup_row9.hasNext()) { // G 099

										fromLookup_row9 = tHash_Lookup_row9.next();

									} // G 099

									if (fromLookup_row9 != null) {
										row9 = fromLookup_row9;
									}

									///////////////////////////////////////////////
									// Starting Lookup Table "row16"
									///////////////////////////////////////////////

									boolean forceLooprow16 = false;

									row16Struct row16ObjectFromLookup = null;

									if (!rejectedInnerJoin_tMap_2) { // G_TM_M_020

										hasCasePrimitiveKeyWithNull_tMap_2 = false;

										Object exprKeyValue_row16__id = row9.ID_equipement;
										if (exprKeyValue_row16__id == null) {
											hasCasePrimitiveKeyWithNull_tMap_2 = true;
										} else {
											row16HashKey.id = (int) (Integer) exprKeyValue_row16__id;
										}

										row16HashKey.hashCodeDirty = true;

										if (!hasCasePrimitiveKeyWithNull_tMap_2) { // G_TM_M_091

											tHash_Lookup_row16.lookup(row16HashKey);

										} // G_TM_M_091

									} // G_TM_M_020

									row16Struct row16 = null;

									row16Struct fromLookup_row16 = null;
									row16 = row16Default;

									if (tHash_Lookup_row16 != null && tHash_Lookup_row16.hasNext()) { // G 099

										fromLookup_row16 = tHash_Lookup_row16.next();

									} // G 099

									if (fromLookup_row16 != null) {
										row16 = fromLookup_row16;
									}

									///////////////////////////////////////////////
									// Starting Lookup Table "row18"
									///////////////////////////////////////////////

									boolean forceLooprow18 = false;

									row18Struct row18ObjectFromLookup = null;

									if (!rejectedInnerJoin_tMap_2) { // G_TM_M_020

										hasCasePrimitiveKeyWithNull_tMap_2 = false;

										row18HashKey.category = row19.Category;

										row18HashKey.hashCodeDirty = true;

										tHash_Lookup_row18.lookup(row18HashKey);

									} // G_TM_M_020

									row18Struct row18 = null;

									row18Struct fromLookup_row18 = null;
									row18 = row18Default;

									if (tHash_Lookup_row18 != null && tHash_Lookup_row18.hasNext()) { // G 099

										fromLookup_row18 = tHash_Lookup_row18.next();

									} // G 099

									if (fromLookup_row18 != null) {
										row18 = fromLookup_row18;
									}

									///////////////////////////////////////////////
									// Starting Lookup Table "row27"
									///////////////////////////////////////////////

									boolean forceLooprow27 = false;

									row27Struct row27ObjectFromLookup = null;

									if (!rejectedInnerJoin_tMap_2) { // G_TM_M_020

										hasCasePrimitiveKeyWithNull_tMap_2 = false;

										Object exprKeyValue_row27__id_cost = row18.id_cost;
										if (exprKeyValue_row27__id_cost == null) {
											hasCasePrimitiveKeyWithNull_tMap_2 = true;
										} else {
											row27HashKey.id_cost = (int) (Integer) exprKeyValue_row27__id_cost;
										}

										row27HashKey.hashCodeDirty = true;

										if (!hasCasePrimitiveKeyWithNull_tMap_2) { // G_TM_M_091

											tHash_Lookup_row27.lookup(row27HashKey);

										} // G_TM_M_091

									} // G_TM_M_020

									if (tHash_Lookup_row27 != null && tHash_Lookup_row27.getCount(row27HashKey) > 1) { // G
																														// 071

										// System.out.println("WARNING: UNIQUE MATCH is configured for the lookup
										// 'row27' and it contains more one result from keys : row27.id_cost = '" +
										// row27HashKey.id_cost + "'");
									} // G 071

									row27Struct row27 = null;

									row27Struct fromLookup_row27 = null;
									row27 = row27Default;

									if (tHash_Lookup_row27 != null && tHash_Lookup_row27.hasNext()) { // G 099

										fromLookup_row27 = tHash_Lookup_row27.next();

									} // G 099

									if (fromLookup_row27 != null) {
										row27 = fromLookup_row27;
									}

									///////////////////////////////////////////////
									// Starting Lookup Table "row30"
									///////////////////////////////////////////////

									boolean forceLooprow30 = false;

									row30Struct row30ObjectFromLookup = null;

									if (!rejectedInnerJoin_tMap_2) { // G_TM_M_020

										hasCasePrimitiveKeyWithNull_tMap_2 = false;

										row30HashKey.tournament_name_normalized = row6.tournament_name;

										row30HashKey.hashCodeDirty = true;

										tHash_Lookup_row30.lookup(row30HashKey);

									} // G_TM_M_020

									if (tHash_Lookup_row30 != null && tHash_Lookup_row30.getCount(row30HashKey) > 1) { // G
																														// 071

										// System.out.println("WARNING: UNIQUE MATCH is configured for the lookup
										// 'row30' and it contains more one result from keys :
										// row30.tournament_name_normalized = '" +
										// row30HashKey.tournament_name_normalized + "'");
									} // G 071

									row30Struct row30 = null;

									row30Struct fromLookup_row30 = null;
									row30 = row30Default;

									if (tHash_Lookup_row30 != null && tHash_Lookup_row30.hasNext()) { // G 099

										fromLookup_row30 = tHash_Lookup_row30.next();

									} // G 099

									if (fromLookup_row30 != null) {
										row30 = fromLookup_row30;
									}

									// ###############################
									{ // start of Var scope

										// ###############################
										// # Vars tables

										Var__tMap_2__Struct Var = Var__tMap_2;// ###############################
										// ###############################
										// # Output tables

										out3 = null;

										if (!rejectedInnerJoin_tMap_2) {

// # Output table : 'out3'
											out3_tmp.id_Fact = Numeric.sequence("seq1", 1, 1);
											out3_tmp.ID_player = row20.ID_player;
											out3_tmp.id_budget = row18.id_cost;
											out3_tmp.ID_equipement = row12.id;
											out3_tmp.id_saison = row26.ID_saison;
											out3_tmp.ID_temps = row24.ID_temps;
											out3_tmp.id_tournament = row19.id_tournament;
											out3_tmp.points = row6.points;
											out3_tmp.Year = row19.Year;
											out3_tmp.WINS_per_match = (row21.matchs_joues != null
													&& row21.matchs_joues != 0 && row21.victoires != null
															? new java.math.BigDecimal(row21.victoires).divide(
																	new java.math.BigDecimal(row21.matchs_joues), 6,
																	java.math.RoundingMode.HALF_UP)
															: java.math.BigDecimal.ZERO);
											out3_tmp.Tier = row20.Tier;
											out3_tmp.matchs_joues = row21.matchs_joues;
											out3_tmp.victoires = row21.victoires;
											out3_tmp.classement_mondial = row21.classement_mondial;
											out3_tmp.Abonnes_Instagram_Novembre_2025 = row22.Abonnes_Instagram_Novembre_2025;
											out3_tmp.ID_location = row23.ID_location;
											out3_tmp.ID_Sponsor = row25.ID_Sponsor;
											out3_tmp.price = row16.price;
											out3_tmp.real_cost_min = row27.real_cost_min;
											out3_tmp.real_cost_max = row27.real_cost_max;
											out3_tmp.prize_money_min = row27.prize_money_min;
											out3_tmp.prize_money_max = row27.prize_money_max;
											out3_tmp.Nombre_de_spectateurs = row30.Nombre_de_spectateurs;
											out3 = out3_tmp;
										} // closing inner join bracket (2)
// ###############################

									} // end of Var scope

									rejectedInnerJoin_tMap_2 = false;

									tos_count_tMap_2++;

									/**
									 * [tMap_2 main ] stop
									 */

									/**
									 * [tMap_2 process_data_begin ] start
									 */

									currentComponent = "tMap_2";

									/**
									 * [tMap_2 process_data_begin ] stop
									 */
// Start of branch "out3"
									if (out3 != null) {

										/**
										 * [tDBOutput_1 main ] start
										 */

										currentComponent = "tDBOutput_1";

										if (execStat) {
											runStat.updateStatOnConnection(iterateId, 1, 1

													, "out3"

											);
										}

										whetherReject_tDBOutput_1 = false;
										if (out3.id_Fact == null) {
											pstmt_tDBOutput_1.setNull(1, java.sql.Types.INTEGER);
										} else {
											pstmt_tDBOutput_1.setInt(1, out3.id_Fact);
										}

										pstmt_tDBOutput_1.setInt(2, out3.ID_player);

										pstmt_tDBOutput_1.setInt(3, out3.id_budget);

										pstmt_tDBOutput_1.setInt(4, out3.ID_equipement);

										pstmt_tDBOutput_1.setInt(5, out3.id_saison);

										pstmt_tDBOutput_1.setInt(6, out3.ID_temps);

										pstmt_tDBOutput_1.setInt(7, out3.id_tournament);

										pstmt_tDBOutput_1.setBigDecimal(8, out3.points);

										if (out3.Year == null) {
											pstmt_tDBOutput_1.setNull(9, java.sql.Types.INTEGER);
										} else {
											pstmt_tDBOutput_1.setInt(9, out3.Year);
										}

										pstmt_tDBOutput_1.setBigDecimal(10, out3.WINS_per_match);

										if (out3.Tier == null) {
											pstmt_tDBOutput_1.setNull(11, java.sql.Types.VARCHAR);
										} else {
											pstmt_tDBOutput_1.setString(11, out3.Tier);
										}

										if (out3.matchs_joues == null) {
											pstmt_tDBOutput_1.setNull(12, java.sql.Types.INTEGER);
										} else {
											pstmt_tDBOutput_1.setInt(12, out3.matchs_joues);
										}

										if (out3.victoires == null) {
											pstmt_tDBOutput_1.setNull(13, java.sql.Types.INTEGER);
										} else {
											pstmt_tDBOutput_1.setInt(13, out3.victoires);
										}

										if (out3.classement_mondial == null) {
											pstmt_tDBOutput_1.setNull(14, java.sql.Types.INTEGER);
										} else {
											pstmt_tDBOutput_1.setInt(14, out3.classement_mondial);
										}

										if (out3.Abonnes_Instagram_Novembre_2025 == null) {
											pstmt_tDBOutput_1.setNull(15, java.sql.Types.VARCHAR);
										} else {
											pstmt_tDBOutput_1.setString(15, out3.Abonnes_Instagram_Novembre_2025);
										}

										pstmt_tDBOutput_1.setInt(16, out3.ID_location);

										pstmt_tDBOutput_1.setInt(17, out3.ID_Sponsor);

										pstmt_tDBOutput_1.setBigDecimal(18, out3.price);

										pstmt_tDBOutput_1.setBigDecimal(19, out3.real_cost_min);

										pstmt_tDBOutput_1.setBigDecimal(20, out3.real_cost_max);

										pstmt_tDBOutput_1.setBigDecimal(21, out3.prize_money_min);

										pstmt_tDBOutput_1.setBigDecimal(22, out3.prize_money_max);

										if (out3.Nombre_de_spectateurs == null) {
											pstmt_tDBOutput_1.setNull(23, java.sql.Types.INTEGER);
										} else {
											pstmt_tDBOutput_1.setInt(23, out3.Nombre_de_spectateurs);
										}

										pstmt_tDBOutput_1.addBatch();
										nb_line_tDBOutput_1++;

										batchSizeCounter_tDBOutput_1++;
										if (batchSize_tDBOutput_1 <= batchSizeCounter_tDBOutput_1) {
											try {
												int countSum_tDBOutput_1 = 0;
												for (int countEach_tDBOutput_1 : pstmt_tDBOutput_1.executeBatch()) {
													countSum_tDBOutput_1 += (countEach_tDBOutput_1 == java.sql.Statement.EXECUTE_FAILED
															? 0
															: 1);
												}
												rowsToCommitCount_tDBOutput_1 += countSum_tDBOutput_1;
												insertedCount_tDBOutput_1 += countSum_tDBOutput_1;
											} catch (java.sql.BatchUpdateException e) {
												globalMap.put("tDBOutput_1_ERROR_MESSAGE", e.getMessage());
												int countSum_tDBOutput_1 = 0;
												for (int countEach_tDBOutput_1 : e.getUpdateCounts()) {
													countSum_tDBOutput_1 += (countEach_tDBOutput_1 < 0 ? 0
															: countEach_tDBOutput_1);
												}
												rowsToCommitCount_tDBOutput_1 += countSum_tDBOutput_1;
												insertedCount_tDBOutput_1 += countSum_tDBOutput_1;
												System.err.println(e.getMessage());
											}

											batchSizeCounter_tDBOutput_1 = 0;
										}
										commitCounter_tDBOutput_1++;

										if (commitEvery_tDBOutput_1 <= commitCounter_tDBOutput_1) {

											try {
												int countSum_tDBOutput_1 = 0;
												for (int countEach_tDBOutput_1 : pstmt_tDBOutput_1.executeBatch()) {
													countSum_tDBOutput_1 += (countEach_tDBOutput_1 < 0 ? 0 : 1);
												}
												rowsToCommitCount_tDBOutput_1 += countSum_tDBOutput_1;
												insertedCount_tDBOutput_1 += countSum_tDBOutput_1;
											} catch (java.sql.BatchUpdateException e) {
												globalMap.put("tDBOutput_1_ERROR_MESSAGE", e.getMessage());
												int countSum_tDBOutput_1 = 0;
												for (int countEach_tDBOutput_1 : e.getUpdateCounts()) {
													countSum_tDBOutput_1 += (countEach_tDBOutput_1 < 0 ? 0
															: countEach_tDBOutput_1);
												}
												rowsToCommitCount_tDBOutput_1 += countSum_tDBOutput_1;
												insertedCount_tDBOutput_1 += countSum_tDBOutput_1;
												System.err.println(e.getMessage());

											}
											if (rowsToCommitCount_tDBOutput_1 != 0) {
											}
											conn_tDBOutput_1.commit();
											if (rowsToCommitCount_tDBOutput_1 != 0) {
												rowsToCommitCount_tDBOutput_1 = 0;
											}
											commitCounter_tDBOutput_1 = 0;

										}

										tos_count_tDBOutput_1++;

										/**
										 * [tDBOutput_1 main ] stop
										 */

										/**
										 * [tDBOutput_1 process_data_begin ] start
										 */

										currentComponent = "tDBOutput_1";

										/**
										 * [tDBOutput_1 process_data_begin ] stop
										 */

										/**
										 * [tDBOutput_1 process_data_end ] start
										 */

										currentComponent = "tDBOutput_1";

										/**
										 * [tDBOutput_1 process_data_end ] stop
										 */

									} // End of branch "out3"

								} // close loop of lookup 'row25' // G_TM_M_043

							} // close loop of lookup 'row23' // G_TM_M_043

							/**
							 * [tMap_2 process_data_end ] start
							 */

							currentComponent = "tMap_2";

							/**
							 * [tMap_2 process_data_end ] stop
							 */

							/**
							 * [tJavaRow_10 process_data_end ] start
							 */

							currentComponent = "tJavaRow_10";

							/**
							 * [tJavaRow_10 process_data_end ] stop
							 */

							/**
							 * [tUnite_1 process_data_end ] start
							 */

							currentComponent = "tUnite_1";

							/**
							 * [tUnite_1 process_data_end ] stop
							 */

						} // End of branch "out2"

						/**
						 * [tMap_3 process_data_end ] start
						 */

						currentComponent = "tMap_3";

						/**
						 * [tMap_3 process_data_end ] stop
						 */

						/**
						 * [tDBInput_11 process_data_end ] start
						 */

						currentComponent = "tDBInput_11";

						/**
						 * [tDBInput_11 process_data_end ] stop
						 */

						/**
						 * [tDBInput_11 end ] start
						 */

						currentComponent = "tDBInput_11";

					}
				} finally {
					if (rs_tDBInput_11 != null) {
						rs_tDBInput_11.close();
					}
					if (stmt_tDBInput_11 != null) {
						stmt_tDBInput_11.close();
					}
					if (conn_tDBInput_11 != null && !conn_tDBInput_11.isClosed()) {

						conn_tDBInput_11.close();

						if ("com.mysql.cj.jdbc.Driver".equals((String) globalMap.get("driverClass_"))
								&& routines.system.BundleUtils.inOSGi()) {
							Class.forName("com.mysql.cj.jdbc.AbandonedConnectionCleanupThread")
									.getMethod("checkedShutdown").invoke(null, (Object[]) null);
						}

					}

				}

				globalMap.put("tDBInput_11_NB_LINE", nb_line_tDBInput_11);

				ok_Hash.put("tDBInput_11", true);
				end_Hash.put("tDBInput_11", System.currentTimeMillis());

				/**
				 * [tDBInput_11 end ] stop
				 */

				/**
				 * [tMap_3 end ] start
				 */

				currentComponent = "tMap_3";

// ###############################
// # Lookup hashes releasing
// ###############################      

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row4");
				}

				ok_Hash.put("tMap_3", true);
				end_Hash.put("tMap_3", System.currentTimeMillis());

				/**
				 * [tMap_3 end ] stop
				 */

				/**
				 * [tUnite_1 end ] start
				 */

				currentComponent = "tUnite_1";

				globalMap.put("tUnite_1_NB_LINE", nb_line_tUnite_1);
				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "out1", "out2");
				}

				ok_Hash.put("tUnite_1", true);
				end_Hash.put("tUnite_1", System.currentTimeMillis());

				/**
				 * [tUnite_1 end ] stop
				 */

				/**
				 * [tJavaRow_10 end ] start
				 */

				currentComponent = "tJavaRow_10";

				globalMap.put("tJavaRow_10_NB_LINE", nb_line_tJavaRow_10);
				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row5");
				}

				ok_Hash.put("tJavaRow_10", true);
				end_Hash.put("tJavaRow_10", System.currentTimeMillis());

				/**
				 * [tJavaRow_10 end ] stop
				 */

				/**
				 * [tMap_2 end ] start
				 */

				currentComponent = "tMap_2";

// ###############################
// # Lookup hashes releasing
				if (tHash_Lookup_row19 != null) {
					tHash_Lookup_row19.endGet();
				}
				globalMap.remove("tHash_Lookup_row19");

				if (tHash_Lookup_row20 != null) {
					tHash_Lookup_row20.endGet();
				}
				globalMap.remove("tHash_Lookup_row20");

				if (tHash_Lookup_row21 != null) {
					tHash_Lookup_row21.endGet();
				}
				globalMap.remove("tHash_Lookup_row21");

				if (tHash_Lookup_row22 != null) {
					tHash_Lookup_row22.endGet();
				}
				globalMap.remove("tHash_Lookup_row22");

				if (tHash_Lookup_row23 != null) {
					tHash_Lookup_row23.endGet();
				}
				globalMap.remove("tHash_Lookup_row23");

				if (tHash_Lookup_row25 != null) {
					tHash_Lookup_row25.endGet();
				}
				globalMap.remove("tHash_Lookup_row25");

				if (tHash_Lookup_row24 != null) {
					tHash_Lookup_row24.endGet();
				}
				globalMap.remove("tHash_Lookup_row24");

				if (tHash_Lookup_row26 != null) {
					tHash_Lookup_row26.endGet();
				}
				globalMap.remove("tHash_Lookup_row26");

				if (tHash_Lookup_row12 != null) {
					tHash_Lookup_row12.endGet();
				}
				globalMap.remove("tHash_Lookup_row12");

				if (tHash_Lookup_row9 != null) {
					tHash_Lookup_row9.endGet();
				}
				globalMap.remove("tHash_Lookup_row9");

				if (tHash_Lookup_row16 != null) {
					tHash_Lookup_row16.endGet();
				}
				globalMap.remove("tHash_Lookup_row16");

				if (tHash_Lookup_row18 != null) {
					tHash_Lookup_row18.endGet();
				}
				globalMap.remove("tHash_Lookup_row18");

				if (tHash_Lookup_row27 != null) {
					tHash_Lookup_row27.endGet();
				}
				globalMap.remove("tHash_Lookup_row27");

				if (tHash_Lookup_row30 != null) {
					tHash_Lookup_row30.endGet();
				}
				globalMap.remove("tHash_Lookup_row30");

// ###############################      

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row6");
				}

				ok_Hash.put("tMap_2", true);
				end_Hash.put("tMap_2", System.currentTimeMillis());

				/**
				 * [tMap_2 end ] stop
				 */

				/**
				 * [tDBOutput_1 end ] start
				 */

				currentComponent = "tDBOutput_1";

				try {
					if (batchSizeCounter_tDBOutput_1 != 0) {
						int countSum_tDBOutput_1 = 0;

						for (int countEach_tDBOutput_1 : pstmt_tDBOutput_1.executeBatch()) {
							countSum_tDBOutput_1 += (countEach_tDBOutput_1 == java.sql.Statement.EXECUTE_FAILED ? 0
									: 1);
						}
						rowsToCommitCount_tDBOutput_1 += countSum_tDBOutput_1;

						insertedCount_tDBOutput_1 += countSum_tDBOutput_1;

					}

				} catch (java.sql.BatchUpdateException e) {
					globalMap.put(currentComponent + "_ERROR_MESSAGE", e.getMessage());

					int countSum_tDBOutput_1 = 0;
					for (int countEach_tDBOutput_1 : e.getUpdateCounts()) {
						countSum_tDBOutput_1 += (countEach_tDBOutput_1 < 0 ? 0 : countEach_tDBOutput_1);
					}
					rowsToCommitCount_tDBOutput_1 += countSum_tDBOutput_1;

					insertedCount_tDBOutput_1 += countSum_tDBOutput_1;

					System.err.println(e.getMessage());

				}
				batchSizeCounter_tDBOutput_1 = 0;

				if (pstmt_tDBOutput_1 != null) {

					pstmt_tDBOutput_1.close();
					resourceMap.remove("pstmt_tDBOutput_1");

				}
				resourceMap.put("statementClosed_tDBOutput_1", true);
				if (commitCounter_tDBOutput_1 > 0 && rowsToCommitCount_tDBOutput_1 != 0) {

				}
				conn_tDBOutput_1.commit();
				if (commitCounter_tDBOutput_1 > 0 && rowsToCommitCount_tDBOutput_1 != 0) {

					rowsToCommitCount_tDBOutput_1 = 0;
				}
				commitCounter_tDBOutput_1 = 0;

				conn_tDBOutput_1.close();

				resourceMap.put("finish_tDBOutput_1", true);

				nb_line_deleted_tDBOutput_1 = nb_line_deleted_tDBOutput_1 + deletedCount_tDBOutput_1;
				nb_line_update_tDBOutput_1 = nb_line_update_tDBOutput_1 + updatedCount_tDBOutput_1;
				nb_line_inserted_tDBOutput_1 = nb_line_inserted_tDBOutput_1 + insertedCount_tDBOutput_1;
				nb_line_rejected_tDBOutput_1 = nb_line_rejected_tDBOutput_1 + rejectedCount_tDBOutput_1;

				globalMap.put("tDBOutput_1_NB_LINE", nb_line_tDBOutput_1);
				globalMap.put("tDBOutput_1_NB_LINE_UPDATED", nb_line_update_tDBOutput_1);
				globalMap.put("tDBOutput_1_NB_LINE_INSERTED", nb_line_inserted_tDBOutput_1);
				globalMap.put("tDBOutput_1_NB_LINE_DELETED", nb_line_deleted_tDBOutput_1);
				globalMap.put("tDBOutput_1_NB_LINE_REJECTED", nb_line_rejected_tDBOutput_1);

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "out3");
				}

				ok_Hash.put("tDBOutput_1", true);
				end_Hash.put("tDBOutput_1", System.currentTimeMillis());

				/**
				 * [tDBOutput_1 end ] stop
				 */

			} // end the resume

		} catch (java.lang.Exception e) {

			TalendException te = new TalendException(e, currentComponent, globalMap);

			throw te;
		} catch (java.lang.Error error) {

			runStat.stopThreadStat();

			throw error;
		} finally {

			// free memory for "tMap_2"
			globalMap.remove("tHash_Lookup_row21");

			// free memory for "tMap_2"
			globalMap.remove("tHash_Lookup_row18");

			// free memory for "tMap_2"
			globalMap.remove("tHash_Lookup_row9");

			// free memory for "tMap_2"
			globalMap.remove("tHash_Lookup_row23");

			// free memory for "tMap_2"
			globalMap.remove("tHash_Lookup_row22");

			// free memory for "tMap_2"
			globalMap.remove("tHash_Lookup_row26");

			// free memory for "tMap_2"
			globalMap.remove("tHash_Lookup_row19");

			// free memory for "tMap_2"
			globalMap.remove("tHash_Lookup_row24");

			// free memory for "tMap_2"
			globalMap.remove("tHash_Lookup_row25");

			// free memory for "tMap_2"
			globalMap.remove("tHash_Lookup_row20");

			// free memory for "tMap_2"
			globalMap.remove("tHash_Lookup_row12");

			// free memory for "tMap_2"
			globalMap.remove("tHash_Lookup_row16");

			// free memory for "tMap_2"
			globalMap.remove("tHash_Lookup_row27");

			// free memory for "tMap_2"
			globalMap.remove("tHash_Lookup_row30");

			try {

				/**
				 * [tDBInput_9 finally ] start
				 */

				currentComponent = "tDBInput_9";

				/**
				 * [tDBInput_9 finally ] stop
				 */

				/**
				 * [tMap_1 finally ] start
				 */

				currentComponent = "tMap_1";

				/**
				 * [tMap_1 finally ] stop
				 */

				/**
				 * [tDBInput_11 finally ] start
				 */

				currentComponent = "tDBInput_11";

				/**
				 * [tDBInput_11 finally ] stop
				 */

				/**
				 * [tMap_3 finally ] start
				 */

				currentComponent = "tMap_3";

				/**
				 * [tMap_3 finally ] stop
				 */

				/**
				 * [tUnite_1 finally ] start
				 */

				currentComponent = "tUnite_1";

				/**
				 * [tUnite_1 finally ] stop
				 */

				/**
				 * [tJavaRow_10 finally ] start
				 */

				currentComponent = "tJavaRow_10";

				/**
				 * [tJavaRow_10 finally ] stop
				 */

				/**
				 * [tMap_2 finally ] start
				 */

				currentComponent = "tMap_2";

				/**
				 * [tMap_2 finally ] stop
				 */

				/**
				 * [tDBOutput_1 finally ] start
				 */

				currentComponent = "tDBOutput_1";

				try {
					if (resourceMap.get("statementClosed_tDBOutput_1") == null) {
						java.sql.PreparedStatement pstmtToClose_tDBOutput_1 = null;
						if ((pstmtToClose_tDBOutput_1 = (java.sql.PreparedStatement) resourceMap
								.remove("pstmt_tDBOutput_1")) != null) {
							pstmtToClose_tDBOutput_1.close();
						}
					}
				} finally {
					if (resourceMap.get("finish_tDBOutput_1") == null) {
						java.sql.Connection ctn_tDBOutput_1 = null;
						if ((ctn_tDBOutput_1 = (java.sql.Connection) resourceMap.get("conn_tDBOutput_1")) != null) {
							try {
								ctn_tDBOutput_1.close();
							} catch (java.sql.SQLException sqlEx_tDBOutput_1) {
								String errorMessage_tDBOutput_1 = "failed to close the connection in tDBOutput_1 :"
										+ sqlEx_tDBOutput_1.getMessage();
								System.err.println(errorMessage_tDBOutput_1);
							}
						}
					}
				}

				/**
				 * [tDBOutput_1 finally ] stop
				 */

			} catch (java.lang.Exception e) {
				// ignore
			} catch (java.lang.Error error) {
				// ignore
			}
			resourceMap = null;
		}

		globalMap.put("tDBInput_9_SUBPROCESS_STATE", 1);
	}

	public static class row25Struct implements routines.system.IPersistableComparableLookupRow<row25Struct> {
		final static byte[] commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		static byte[] commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		protected static final int DEFAULT_HASHCODE = 1;
		protected static final int PRIME = 31;
		protected int hashCode = DEFAULT_HASHCODE;
		public boolean hashCodeDirty = true;

		public String loopKey;

		public int ID_Sponsor;

		public int getID_Sponsor() {
			return this.ID_Sponsor;
		}

		public String Sponsor_Name;

		public String getSponsor_Name() {
			return this.Sponsor_Name;
		}

		public String Sponsor_Sector;

		public String getSponsor_Sector() {
			return this.Sponsor_Sector;
		}

		public String Sponsor_Type;

		public String getSponsor_Type() {
			return this.Sponsor_Type;
		}

		public String Tournament_Name;

		public String getTournament_Name() {
			return this.Tournament_Name;
		}

		public Integer Season;

		public Integer getSeason() {
			return this.Season;
		}

		public String Tournament_Scope;

		public String getTournament_Scope() {
			return this.Tournament_Scope;
		}

		public String TourKey;

		public String getTourKey() {
			return this.TourKey;
		}

		@Override
		public int hashCode() {
			if (this.hashCodeDirty) {
				final int prime = PRIME;
				int result = DEFAULT_HASHCODE;

				result = prime * result + ((this.Season == null) ? 0 : this.Season.hashCode());

				this.hashCode = result;
				this.hashCodeDirty = false;
			}
			return this.hashCode;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			final row25Struct other = (row25Struct) obj;

			if (this.Season == null) {
				if (other.Season != null)
					return false;

			} else if (!this.Season.equals(other.Season))

				return false;

			return true;
		}

		public void copyDataTo(row25Struct other) {

			other.ID_Sponsor = this.ID_Sponsor;
			other.Sponsor_Name = this.Sponsor_Name;
			other.Sponsor_Sector = this.Sponsor_Sector;
			other.Sponsor_Type = this.Sponsor_Type;
			other.Tournament_Name = this.Tournament_Name;
			other.Season = this.Season;
			other.Tournament_Scope = this.Tournament_Scope;
			other.TourKey = this.TourKey;

		}

		public void copyKeysDataTo(row25Struct other) {

			other.Season = this.Season;

		}

		private String readString(DataInputStream dis, ObjectInputStream ois) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				byte[] byteArray = new byte[length];
				dis.read(byteArray);
				strReturn = new String(byteArray, utf8Charset);
			}
			return strReturn;
		}

		private String readString(DataInputStream dis, org.jboss.marshalling.Unmarshaller unmarshaller)
				throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				byte[] byteArray = new byte[length];
				unmarshaller.read(byteArray);
				strReturn = new String(byteArray, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, DataOutputStream dos, org.jboss.marshalling.Marshaller marshaller)
				throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private void writeString(String str, DataOutputStream dos, ObjectOutputStream oos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private Integer readInteger(ObjectInputStream dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(org.jboss.marshalling.Unmarshaller dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, ObjectOutputStream dos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		public void readKeysData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.Season = readInteger(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readKeysData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.Season = readInteger(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeKeysData(ObjectOutputStream dos) {
			try {

				// Integer

				writeInteger(this.Season, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeKeysData(org.jboss.marshalling.Marshaller dos) {
			try {

				// Integer

				writeInteger(this.Season, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		/**
		 * Fill Values data by reading ObjectInputStream.
		 */
		public void readValuesData(DataInputStream dis, ObjectInputStream ois) {
			try {

				int length = 0;

				this.ID_Sponsor = dis.readInt();

				this.Sponsor_Name = readString(dis, ois);

				this.Sponsor_Sector = readString(dis, ois);

				this.Sponsor_Type = readString(dis, ois);

				this.Tournament_Name = readString(dis, ois);

				this.Tournament_Scope = readString(dis, ois);

				this.TourKey = readString(dis, ois);

			} catch (IOException e) {
				throw new RuntimeException(e);

			}

		}

		public void readValuesData(DataInputStream dis, org.jboss.marshalling.Unmarshaller objectIn) {
			try {
				int length = 0;

				this.ID_Sponsor = objectIn.readInt();

				this.Sponsor_Name = readString(dis, objectIn);

				this.Sponsor_Sector = readString(dis, objectIn);

				this.Sponsor_Type = readString(dis, objectIn);

				this.Tournament_Name = readString(dis, objectIn);

				this.Tournament_Scope = readString(dis, objectIn);

				this.TourKey = readString(dis, objectIn);

			} catch (IOException e) {
				throw new RuntimeException(e);

			}

		}

		/**
		 * Return a byte array which represents Values data.
		 */
		public void writeValuesData(DataOutputStream dos, ObjectOutputStream oos) {
			try {

				dos.writeInt(this.ID_Sponsor);

				writeString(this.Sponsor_Name, dos, oos);

				writeString(this.Sponsor_Sector, dos, oos);

				writeString(this.Sponsor_Type, dos, oos);

				writeString(this.Tournament_Name, dos, oos);

				writeString(this.Tournament_Scope, dos, oos);

				writeString(this.TourKey, dos, oos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeValuesData(DataOutputStream dos, org.jboss.marshalling.Marshaller objectOut) {
			try {

				objectOut.writeInt(this.ID_Sponsor);

				writeString(this.Sponsor_Name, dos, objectOut);

				writeString(this.Sponsor_Sector, dos, objectOut);

				writeString(this.Sponsor_Type, dos, objectOut);

				writeString(this.Tournament_Name, dos, objectOut);

				writeString(this.Tournament_Scope, dos, objectOut);

				writeString(this.TourKey, dos, objectOut);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}

		public boolean supportMarshaller() {
			return true;
		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("ID_Sponsor=" + String.valueOf(ID_Sponsor));
			sb.append(",Sponsor_Name=" + Sponsor_Name);
			sb.append(",Sponsor_Sector=" + Sponsor_Sector);
			sb.append(",Sponsor_Type=" + Sponsor_Type);
			sb.append(",Tournament_Name=" + Tournament_Name);
			sb.append(",Season=" + String.valueOf(Season));
			sb.append(",Tournament_Scope=" + Tournament_Scope);
			sb.append(",TourKey=" + TourKey);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row25Struct other) {

			int returnValue = -1;

			returnValue = checkNullsAndCompare(this.Season, other.Season);
			if (returnValue != 0) {
				return returnValue;
			}

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class row7Struct implements routines.system.IPersistableRow<row7Struct> {
		final static byte[] commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		static byte[] commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		protected static final int DEFAULT_HASHCODE = 1;
		protected static final int PRIME = 31;
		protected int hashCode = DEFAULT_HASHCODE;
		public boolean hashCodeDirty = true;

		public String loopKey;

		public int ID_Sponsor;

		public int getID_Sponsor() {
			return this.ID_Sponsor;
		}

		public String Sponsor_Name;

		public String getSponsor_Name() {
			return this.Sponsor_Name;
		}

		public String Sponsor_Sector;

		public String getSponsor_Sector() {
			return this.Sponsor_Sector;
		}

		public String Sponsor_Type;

		public String getSponsor_Type() {
			return this.Sponsor_Type;
		}

		public String Tournament_Name;

		public String getTournament_Name() {
			return this.Tournament_Name;
		}

		public Integer Season;

		public Integer getSeason() {
			return this.Season;
		}

		public String Tournament_Scope;

		public String getTournament_Scope() {
			return this.Tournament_Scope;
		}

		@Override
		public int hashCode() {
			if (this.hashCodeDirty) {
				final int prime = PRIME;
				int result = DEFAULT_HASHCODE;

				result = prime * result + (int) this.ID_Sponsor;

				result = prime * result + ((this.Sponsor_Name == null) ? 0 : this.Sponsor_Name.hashCode());

				this.hashCode = result;
				this.hashCodeDirty = false;
			}
			return this.hashCode;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			final row7Struct other = (row7Struct) obj;

			if (this.ID_Sponsor != other.ID_Sponsor)
				return false;

			if (this.Sponsor_Name == null) {
				if (other.Sponsor_Name != null)
					return false;

			} else if (!this.Sponsor_Name.equals(other.Sponsor_Name))

				return false;

			return true;
		}

		public void copyDataTo(row7Struct other) {

			other.ID_Sponsor = this.ID_Sponsor;
			other.Sponsor_Name = this.Sponsor_Name;
			other.Sponsor_Sector = this.Sponsor_Sector;
			other.Sponsor_Type = this.Sponsor_Type;
			other.Tournament_Name = this.Tournament_Name;
			other.Season = this.Season;
			other.Tournament_Scope = this.Tournament_Scope;

		}

		public void copyKeysDataTo(row7Struct other) {

			other.ID_Sponsor = this.ID_Sponsor;
			other.Sponsor_Name = this.Sponsor_Name;

		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private Integer readInteger(ObjectInputStream dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(org.jboss.marshalling.Unmarshaller dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, ObjectOutputStream dos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.ID_Sponsor = dis.readInt();

					this.Sponsor_Name = readString(dis);

					this.Sponsor_Sector = readString(dis);

					this.Sponsor_Type = readString(dis);

					this.Tournament_Name = readString(dis);

					this.Season = readInteger(dis);

					this.Tournament_Scope = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.ID_Sponsor = dis.readInt();

					this.Sponsor_Name = readString(dis);

					this.Sponsor_Sector = readString(dis);

					this.Sponsor_Type = readString(dis);

					this.Tournament_Name = readString(dis);

					this.Season = readInteger(dis);

					this.Tournament_Scope = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// int

				dos.writeInt(this.ID_Sponsor);

				// String

				writeString(this.Sponsor_Name, dos);

				// String

				writeString(this.Sponsor_Sector, dos);

				// String

				writeString(this.Sponsor_Type, dos);

				// String

				writeString(this.Tournament_Name, dos);

				// Integer

				writeInteger(this.Season, dos);

				// String

				writeString(this.Tournament_Scope, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// int

				dos.writeInt(this.ID_Sponsor);

				// String

				writeString(this.Sponsor_Name, dos);

				// String

				writeString(this.Sponsor_Sector, dos);

				// String

				writeString(this.Sponsor_Type, dos);

				// String

				writeString(this.Tournament_Name, dos);

				// Integer

				writeInteger(this.Season, dos);

				// String

				writeString(this.Tournament_Scope, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("ID_Sponsor=" + String.valueOf(ID_Sponsor));
			sb.append(",Sponsor_Name=" + Sponsor_Name);
			sb.append(",Sponsor_Sector=" + Sponsor_Sector);
			sb.append(",Sponsor_Type=" + Sponsor_Type);
			sb.append(",Tournament_Name=" + Tournament_Name);
			sb.append(",Season=" + String.valueOf(Season));
			sb.append(",Tournament_Scope=" + Tournament_Scope);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row7Struct other) {

			int returnValue = -1;

			returnValue = checkNullsAndCompare(this.ID_Sponsor, other.ID_Sponsor);
			if (returnValue != 0) {
				return returnValue;
			}

			returnValue = checkNullsAndCompare(this.Sponsor_Name, other.Sponsor_Name);
			if (returnValue != 0) {
				return returnValue;
			}

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public void tDBInput_12Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tDBInput_12_SUBPROCESS_STATE", 0);

		final boolean execStat = this.execStat;

		String iterateId = "";

		String currentComponent = "";
		java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

		try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { // start the resume
				globalResumeTicket = true;

				row7Struct row7 = new row7Struct();
				row25Struct row25 = new row25Struct();

				/**
				 * [tAdvancedHash_row25 begin ] start
				 */

				ok_Hash.put("tAdvancedHash_row25", false);
				start_Hash.put("tAdvancedHash_row25", System.currentTimeMillis());

				currentComponent = "tAdvancedHash_row25";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row25");
				}

				int tos_count_tAdvancedHash_row25 = 0;

				// connection name:row25
				// source node:tJavaRow_9 - inputs:(row7) outputs:(row25,row25) | target
				// node:tAdvancedHash_row25 - inputs:(row25) outputs:()
				// linked node: tMap_2 -
				// inputs:(row21,row18,row9,row23,row22,row26,row19,row24,row6,row25,row20,row12,row16,row27,row30)
				// outputs:(out3)

				org.talend.designer.components.lookup.common.ICommonLookup.MATCHING_MODE matchingModeEnum_row25 = org.talend.designer.components.lookup.common.ICommonLookup.MATCHING_MODE.ALL_MATCHES;

				org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row25Struct> tHash_Lookup_row25 = org.talend.designer.components.lookup.memory.AdvancedMemoryLookup
						.<row25Struct>getLookup(matchingModeEnum_row25);

				globalMap.put("tHash_Lookup_row25", tHash_Lookup_row25);

				/**
				 * [tAdvancedHash_row25 begin ] stop
				 */

				/**
				 * [tJavaRow_9 begin ] start
				 */

				ok_Hash.put("tJavaRow_9", false);
				start_Hash.put("tJavaRow_9", System.currentTimeMillis());

				currentComponent = "tJavaRow_9";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row7");
				}

				int tos_count_tJavaRow_9 = 0;

				int nb_line_tJavaRow_9 = 0;

				/**
				 * [tJavaRow_9 begin ] stop
				 */

				/**
				 * [tDBInput_12 begin ] start
				 */

				ok_Hash.put("tDBInput_12", false);
				start_Hash.put("tDBInput_12", System.currentTimeMillis());

				currentComponent = "tDBInput_12";

				int tos_count_tDBInput_12 = 0;

				java.util.Calendar calendar_tDBInput_12 = java.util.Calendar.getInstance();
				calendar_tDBInput_12.set(0, 0, 0, 0, 0, 0);
				java.util.Date year0_tDBInput_12 = calendar_tDBInput_12.getTime();
				int nb_line_tDBInput_12 = 0;
				java.sql.Connection conn_tDBInput_12 = null;
				String driverClass_tDBInput_12 = "com.mysql.cj.jdbc.Driver";
				java.lang.Class jdbcclazz_tDBInput_12 = java.lang.Class.forName(driverClass_tDBInput_12);
				String dbUser_tDBInput_12 = "root";

				final String decryptedPassword_tDBInput_12 = routines.system.PasswordEncryptUtil
						.decryptPassword("enc:routine.encryption.key.v1:rICkVeXuTLKPyiV+BzNfYzHlRa7/UbIGtdehjA==");

				String dbPwd_tDBInput_12 = decryptedPassword_tDBInput_12;

				String properties_tDBInput_12 = "noDatetimeStringSync=true&enabledTLSProtocols=TLSv1.2,TLSv1.1,TLSv1";
				if (properties_tDBInput_12 == null || properties_tDBInput_12.trim().length() == 0) {
					properties_tDBInput_12 = "";
				}
				String url_tDBInput_12 = "jdbc:mysql://" + "localhost" + ":" + "4306" + "/" + "dw_padel" + "?"
						+ properties_tDBInput_12;

				conn_tDBInput_12 = java.sql.DriverManager.getConnection(url_tDBInput_12, dbUser_tDBInput_12,
						dbPwd_tDBInput_12);

				java.sql.Statement stmt_tDBInput_12 = conn_tDBInput_12.createStatement();

				String dbquery_tDBInput_12 = "SELECT \n  `dim_sponsor`.`ID_Sponsor`, \n  `dim_sponsor`.`Sponsor_Name`, \n  `dim_sponsor`.`Sponsor_Sector`, \n  `dim_spons"
						+ "or`.`Sponsor_Type`, \n  `dim_sponsor`.`Tournament_Name`, \n  `dim_sponsor`.`Season`, \n  `dim_sponsor`.`Tournament_Scope`\nF"
						+ "ROM `dim_sponsor`";

				globalMap.put("tDBInput_12_QUERY", dbquery_tDBInput_12);
				java.sql.ResultSet rs_tDBInput_12 = null;

				try {
					rs_tDBInput_12 = stmt_tDBInput_12.executeQuery(dbquery_tDBInput_12);
					java.sql.ResultSetMetaData rsmd_tDBInput_12 = rs_tDBInput_12.getMetaData();
					int colQtyInRs_tDBInput_12 = rsmd_tDBInput_12.getColumnCount();

					String tmpContent_tDBInput_12 = null;

					while (rs_tDBInput_12.next()) {
						nb_line_tDBInput_12++;

						if (colQtyInRs_tDBInput_12 < 1) {
							row7.ID_Sponsor = 0;
						} else {

							row7.ID_Sponsor = rs_tDBInput_12.getInt(1);
							if (rs_tDBInput_12.wasNull()) {
								throw new RuntimeException("Null value in non-Nullable column");
							}
						}
						if (colQtyInRs_tDBInput_12 < 2) {
							row7.Sponsor_Name = null;
						} else {

							row7.Sponsor_Name = routines.system.JDBCUtil.getString(rs_tDBInput_12, 2, false);
						}
						if (colQtyInRs_tDBInput_12 < 3) {
							row7.Sponsor_Sector = null;
						} else {

							row7.Sponsor_Sector = routines.system.JDBCUtil.getString(rs_tDBInput_12, 3, false);
						}
						if (colQtyInRs_tDBInput_12 < 4) {
							row7.Sponsor_Type = null;
						} else {

							row7.Sponsor_Type = routines.system.JDBCUtil.getString(rs_tDBInput_12, 4, false);
						}
						if (colQtyInRs_tDBInput_12 < 5) {
							row7.Tournament_Name = null;
						} else {

							row7.Tournament_Name = routines.system.JDBCUtil.getString(rs_tDBInput_12, 5, false);
						}
						if (colQtyInRs_tDBInput_12 < 6) {
							row7.Season = null;
						} else {

							row7.Season = rs_tDBInput_12.getInt(6);
							if (rs_tDBInput_12.wasNull()) {
								row7.Season = null;
							}
						}
						if (colQtyInRs_tDBInput_12 < 7) {
							row7.Tournament_Scope = null;
						} else {

							row7.Tournament_Scope = routines.system.JDBCUtil.getString(rs_tDBInput_12, 7, false);
						}

						/**
						 * [tDBInput_12 begin ] stop
						 */

						/**
						 * [tDBInput_12 main ] start
						 */

						currentComponent = "tDBInput_12";

						tos_count_tDBInput_12++;

						/**
						 * [tDBInput_12 main ] stop
						 */

						/**
						 * [tDBInput_12 process_data_begin ] start
						 */

						currentComponent = "tDBInput_12";

						/**
						 * [tDBInput_12 process_data_begin ] stop
						 */

						/**
						 * [tJavaRow_9 main ] start
						 */

						currentComponent = "tJavaRow_9";

						if (execStat) {
							runStat.updateStatOnConnection(iterateId, 1, 1

									, "row7"

							);
						}

						// Copier
						row25.ID_Sponsor = row7.ID_Sponsor;
						row25.Sponsor_Name = row7.Sponsor_Name;
						row25.Season = row7.Season;
						row25.Tournament_Scope = row7.Tournament_Scope;

						String sponsorTour = row7.Tournament_Name;
						String clean = null;

// 🔴 Cas sponsor global
						if ((sponsorTour == null || sponsorTour.trim().isEmpty()) && row7.Tournament_Scope != null
								&& row7.Tournament_Scope.equalsIgnoreCase("Tour Entier")) {

							row25.TourKey = "GLOBAL";

						} else if (sponsorTour != null && !sponsorTour.trim().isEmpty()) {

							clean = java.text.Normalizer.normalize(sponsorTour, java.text.Normalizer.Form.NFD);
							clean = clean.replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
							clean = clean.toUpperCase();
							clean = clean.trim().replaceAll("\\s+", " ");
							clean = clean.replaceAll("\\s\\d{4}$", "");

							String[] mots = clean.split(" ");
							StringBuilder key = new StringBuilder();

							for (String m : mots) {
								if (!m.matches("MAJOR|OPEN|ROLAND|GARROS|FINALS|SEASON|P1|P2|DOHA|ROME|ACAPULCO")) {
									key.append(m).append(" ");
								}
							}

							row25.TourKey = key.toString().trim();

						} else {
							row25.TourKey = "UNKNOWN";
						}
						nb_line_tJavaRow_9++;

						tos_count_tJavaRow_9++;

						/**
						 * [tJavaRow_9 main ] stop
						 */

						/**
						 * [tJavaRow_9 process_data_begin ] start
						 */

						currentComponent = "tJavaRow_9";

						/**
						 * [tJavaRow_9 process_data_begin ] stop
						 */

						/**
						 * [tAdvancedHash_row25 main ] start
						 */

						currentComponent = "tAdvancedHash_row25";

						if (execStat) {
							runStat.updateStatOnConnection(iterateId, 1, 1

									, "row25"

							);
						}

						row25Struct row25_HashRow = new row25Struct();

						row25_HashRow.ID_Sponsor = row25.ID_Sponsor;

						row25_HashRow.Sponsor_Name = row25.Sponsor_Name;

						row25_HashRow.Sponsor_Sector = row25.Sponsor_Sector;

						row25_HashRow.Sponsor_Type = row25.Sponsor_Type;

						row25_HashRow.Tournament_Name = row25.Tournament_Name;

						row25_HashRow.Season = row25.Season;

						row25_HashRow.Tournament_Scope = row25.Tournament_Scope;

						row25_HashRow.TourKey = row25.TourKey;

						tHash_Lookup_row25.put(row25_HashRow);

						tos_count_tAdvancedHash_row25++;

						/**
						 * [tAdvancedHash_row25 main ] stop
						 */

						/**
						 * [tAdvancedHash_row25 process_data_begin ] start
						 */

						currentComponent = "tAdvancedHash_row25";

						/**
						 * [tAdvancedHash_row25 process_data_begin ] stop
						 */

						/**
						 * [tAdvancedHash_row25 process_data_end ] start
						 */

						currentComponent = "tAdvancedHash_row25";

						/**
						 * [tAdvancedHash_row25 process_data_end ] stop
						 */

						/**
						 * [tJavaRow_9 process_data_end ] start
						 */

						currentComponent = "tJavaRow_9";

						/**
						 * [tJavaRow_9 process_data_end ] stop
						 */

						/**
						 * [tDBInput_12 process_data_end ] start
						 */

						currentComponent = "tDBInput_12";

						/**
						 * [tDBInput_12 process_data_end ] stop
						 */

						/**
						 * [tDBInput_12 end ] start
						 */

						currentComponent = "tDBInput_12";

					}
				} finally {
					if (rs_tDBInput_12 != null) {
						rs_tDBInput_12.close();
					}
					if (stmt_tDBInput_12 != null) {
						stmt_tDBInput_12.close();
					}
					if (conn_tDBInput_12 != null && !conn_tDBInput_12.isClosed()) {

						conn_tDBInput_12.close();

						if ("com.mysql.cj.jdbc.Driver".equals((String) globalMap.get("driverClass_"))
								&& routines.system.BundleUtils.inOSGi()) {
							Class.forName("com.mysql.cj.jdbc.AbandonedConnectionCleanupThread")
									.getMethod("checkedShutdown").invoke(null, (Object[]) null);
						}

					}

				}

				globalMap.put("tDBInput_12_NB_LINE", nb_line_tDBInput_12);

				ok_Hash.put("tDBInput_12", true);
				end_Hash.put("tDBInput_12", System.currentTimeMillis());

				/**
				 * [tDBInput_12 end ] stop
				 */

				/**
				 * [tJavaRow_9 end ] start
				 */

				currentComponent = "tJavaRow_9";

				globalMap.put("tJavaRow_9_NB_LINE", nb_line_tJavaRow_9);
				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row7");
				}

				ok_Hash.put("tJavaRow_9", true);
				end_Hash.put("tJavaRow_9", System.currentTimeMillis());

				/**
				 * [tJavaRow_9 end ] stop
				 */

				/**
				 * [tAdvancedHash_row25 end ] start
				 */

				currentComponent = "tAdvancedHash_row25";

				tHash_Lookup_row25.endPut();

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row25");
				}

				ok_Hash.put("tAdvancedHash_row25", true);
				end_Hash.put("tAdvancedHash_row25", System.currentTimeMillis());

				/**
				 * [tAdvancedHash_row25 end ] stop
				 */

			} // end the resume

		} catch (java.lang.Exception e) {

			TalendException te = new TalendException(e, currentComponent, globalMap);

			throw te;
		} catch (java.lang.Error error) {

			runStat.stopThreadStat();

			throw error;
		} finally {

			try {

				/**
				 * [tDBInput_12 finally ] start
				 */

				currentComponent = "tDBInput_12";

				/**
				 * [tDBInput_12 finally ] stop
				 */

				/**
				 * [tJavaRow_9 finally ] start
				 */

				currentComponent = "tJavaRow_9";

				/**
				 * [tJavaRow_9 finally ] stop
				 */

				/**
				 * [tAdvancedHash_row25 finally ] start
				 */

				currentComponent = "tAdvancedHash_row25";

				/**
				 * [tAdvancedHash_row25 finally ] stop
				 */

			} catch (java.lang.Exception e) {
				// ignore
			} catch (java.lang.Error error) {
				// ignore
			}
			resourceMap = null;
		}

		globalMap.put("tDBInput_12_SUBPROCESS_STATE", 1);
	}

	public static class row20Struct implements routines.system.IPersistableComparableLookupRow<row20Struct> {
		final static byte[] commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		static byte[] commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		protected static final int DEFAULT_HASHCODE = 1;
		protected static final int PRIME = 31;
		protected int hashCode = DEFAULT_HASHCODE;
		public boolean hashCodeDirty = true;

		public String loopKey;

		public int ID_player;

		public int getID_player() {
			return this.ID_player;
		}

		public String Name;

		public String getName() {
			return this.Name;
		}

		public String Country;

		public String getCountry() {
			return this.Country;
		}

		public String Gender;

		public String getGender() {
			return this.Gender;
		}

		public String Metier;

		public String getMetier() {
			return this.Metier;
		}

		public String Tier;

		public String getTier() {
			return this.Tier;
		}

		public String BK_Player;

		public String getBK_Player() {
			return this.BK_Player;
		}

		public String Clean_Name;

		public String getClean_Name() {
			return this.Clean_Name;
		}

		@Override
		public int hashCode() {
			if (this.hashCodeDirty) {
				final int prime = PRIME;
				int result = DEFAULT_HASHCODE;

				result = prime * result + ((this.Clean_Name == null) ? 0 : this.Clean_Name.hashCode());

				this.hashCode = result;
				this.hashCodeDirty = false;
			}
			return this.hashCode;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			final row20Struct other = (row20Struct) obj;

			if (this.Clean_Name == null) {
				if (other.Clean_Name != null)
					return false;

			} else if (!this.Clean_Name.equals(other.Clean_Name))

				return false;

			return true;
		}

		public void copyDataTo(row20Struct other) {

			other.ID_player = this.ID_player;
			other.Name = this.Name;
			other.Country = this.Country;
			other.Gender = this.Gender;
			other.Metier = this.Metier;
			other.Tier = this.Tier;
			other.BK_Player = this.BK_Player;
			other.Clean_Name = this.Clean_Name;

		}

		public void copyKeysDataTo(row20Struct other) {

			other.Clean_Name = this.Clean_Name;

		}

		private String readString(DataInputStream dis, ObjectInputStream ois) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				byte[] byteArray = new byte[length];
				dis.read(byteArray);
				strReturn = new String(byteArray, utf8Charset);
			}
			return strReturn;
		}

		private String readString(DataInputStream dis, org.jboss.marshalling.Unmarshaller unmarshaller)
				throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				byte[] byteArray = new byte[length];
				unmarshaller.read(byteArray);
				strReturn = new String(byteArray, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, DataOutputStream dos, org.jboss.marshalling.Marshaller marshaller)
				throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private void writeString(String str, DataOutputStream dos, ObjectOutputStream oos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		public void readKeysData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.Clean_Name = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readKeysData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.Clean_Name = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeKeysData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.Clean_Name, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeKeysData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.Clean_Name, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		/**
		 * Fill Values data by reading ObjectInputStream.
		 */
		public void readValuesData(DataInputStream dis, ObjectInputStream ois) {
			try {

				int length = 0;

				this.ID_player = dis.readInt();

				this.Name = readString(dis, ois);

				this.Country = readString(dis, ois);

				this.Gender = readString(dis, ois);

				this.Metier = readString(dis, ois);

				this.Tier = readString(dis, ois);

				this.BK_Player = readString(dis, ois);

			} catch (IOException e) {
				throw new RuntimeException(e);

			}

		}

		public void readValuesData(DataInputStream dis, org.jboss.marshalling.Unmarshaller objectIn) {
			try {
				int length = 0;

				this.ID_player = objectIn.readInt();

				this.Name = readString(dis, objectIn);

				this.Country = readString(dis, objectIn);

				this.Gender = readString(dis, objectIn);

				this.Metier = readString(dis, objectIn);

				this.Tier = readString(dis, objectIn);

				this.BK_Player = readString(dis, objectIn);

			} catch (IOException e) {
				throw new RuntimeException(e);

			}

		}

		/**
		 * Return a byte array which represents Values data.
		 */
		public void writeValuesData(DataOutputStream dos, ObjectOutputStream oos) {
			try {

				dos.writeInt(this.ID_player);

				writeString(this.Name, dos, oos);

				writeString(this.Country, dos, oos);

				writeString(this.Gender, dos, oos);

				writeString(this.Metier, dos, oos);

				writeString(this.Tier, dos, oos);

				writeString(this.BK_Player, dos, oos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeValuesData(DataOutputStream dos, org.jboss.marshalling.Marshaller objectOut) {
			try {

				objectOut.writeInt(this.ID_player);

				writeString(this.Name, dos, objectOut);

				writeString(this.Country, dos, objectOut);

				writeString(this.Gender, dos, objectOut);

				writeString(this.Metier, dos, objectOut);

				writeString(this.Tier, dos, objectOut);

				writeString(this.BK_Player, dos, objectOut);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}

		public boolean supportMarshaller() {
			return true;
		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("ID_player=" + String.valueOf(ID_player));
			sb.append(",Name=" + Name);
			sb.append(",Country=" + Country);
			sb.append(",Gender=" + Gender);
			sb.append(",Metier=" + Metier);
			sb.append(",Tier=" + Tier);
			sb.append(",BK_Player=" + BK_Player);
			sb.append(",Clean_Name=" + Clean_Name);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row20Struct other) {

			int returnValue = -1;

			returnValue = checkNullsAndCompare(this.Clean_Name, other.Clean_Name);
			if (returnValue != 0) {
				return returnValue;
			}

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class row8Struct implements routines.system.IPersistableRow<row8Struct> {
		final static byte[] commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		static byte[] commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		protected static final int DEFAULT_HASHCODE = 1;
		protected static final int PRIME = 31;
		protected int hashCode = DEFAULT_HASHCODE;
		public boolean hashCodeDirty = true;

		public String loopKey;

		public int ID_player;

		public int getID_player() {
			return this.ID_player;
		}

		public String Name;

		public String getName() {
			return this.Name;
		}

		public String Country;

		public String getCountry() {
			return this.Country;
		}

		public String Gender;

		public String getGender() {
			return this.Gender;
		}

		public String Metier;

		public String getMetier() {
			return this.Metier;
		}

		public String Tier;

		public String getTier() {
			return this.Tier;
		}

		public String BK_Player;

		public String getBK_Player() {
			return this.BK_Player;
		}

		@Override
		public int hashCode() {
			if (this.hashCodeDirty) {
				final int prime = PRIME;
				int result = DEFAULT_HASHCODE;

				result = prime * result + (int) this.ID_player;

				result = prime * result + ((this.BK_Player == null) ? 0 : this.BK_Player.hashCode());

				this.hashCode = result;
				this.hashCodeDirty = false;
			}
			return this.hashCode;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			final row8Struct other = (row8Struct) obj;

			if (this.ID_player != other.ID_player)
				return false;

			if (this.BK_Player == null) {
				if (other.BK_Player != null)
					return false;

			} else if (!this.BK_Player.equals(other.BK_Player))

				return false;

			return true;
		}

		public void copyDataTo(row8Struct other) {

			other.ID_player = this.ID_player;
			other.Name = this.Name;
			other.Country = this.Country;
			other.Gender = this.Gender;
			other.Metier = this.Metier;
			other.Tier = this.Tier;
			other.BK_Player = this.BK_Player;

		}

		public void copyKeysDataTo(row8Struct other) {

			other.ID_player = this.ID_player;
			other.BK_Player = this.BK_Player;

		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.ID_player = dis.readInt();

					this.Name = readString(dis);

					this.Country = readString(dis);

					this.Gender = readString(dis);

					this.Metier = readString(dis);

					this.Tier = readString(dis);

					this.BK_Player = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.ID_player = dis.readInt();

					this.Name = readString(dis);

					this.Country = readString(dis);

					this.Gender = readString(dis);

					this.Metier = readString(dis);

					this.Tier = readString(dis);

					this.BK_Player = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// int

				dos.writeInt(this.ID_player);

				// String

				writeString(this.Name, dos);

				// String

				writeString(this.Country, dos);

				// String

				writeString(this.Gender, dos);

				// String

				writeString(this.Metier, dos);

				// String

				writeString(this.Tier, dos);

				// String

				writeString(this.BK_Player, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// int

				dos.writeInt(this.ID_player);

				// String

				writeString(this.Name, dos);

				// String

				writeString(this.Country, dos);

				// String

				writeString(this.Gender, dos);

				// String

				writeString(this.Metier, dos);

				// String

				writeString(this.Tier, dos);

				// String

				writeString(this.BK_Player, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("ID_player=" + String.valueOf(ID_player));
			sb.append(",Name=" + Name);
			sb.append(",Country=" + Country);
			sb.append(",Gender=" + Gender);
			sb.append(",Metier=" + Metier);
			sb.append(",Tier=" + Tier);
			sb.append(",BK_Player=" + BK_Player);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row8Struct other) {

			int returnValue = -1;

			returnValue = checkNullsAndCompare(this.ID_player, other.ID_player);
			if (returnValue != 0) {
				return returnValue;
			}

			returnValue = checkNullsAndCompare(this.BK_Player, other.BK_Player);
			if (returnValue != 0) {
				return returnValue;
			}

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public void tDBInput_13Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tDBInput_13_SUBPROCESS_STATE", 0);

		final boolean execStat = this.execStat;

		String iterateId = "";

		String currentComponent = "";
		java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

		try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { // start the resume
				globalResumeTicket = true;

				row8Struct row8 = new row8Struct();
				row20Struct row20 = new row20Struct();

				/**
				 * [tAdvancedHash_row20 begin ] start
				 */

				ok_Hash.put("tAdvancedHash_row20", false);
				start_Hash.put("tAdvancedHash_row20", System.currentTimeMillis());

				currentComponent = "tAdvancedHash_row20";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row20");
				}

				int tos_count_tAdvancedHash_row20 = 0;

				// connection name:row20
				// source node:tJavaRow_2 - inputs:(row8) outputs:(row20,row20) | target
				// node:tAdvancedHash_row20 - inputs:(row20) outputs:()
				// linked node: tMap_2 -
				// inputs:(row21,row18,row9,row23,row22,row26,row19,row24,row6,row25,row20,row12,row16,row27,row30)
				// outputs:(out3)

				org.talend.designer.components.lookup.common.ICommonLookup.MATCHING_MODE matchingModeEnum_row20 = org.talend.designer.components.lookup.common.ICommonLookup.MATCHING_MODE.FIRST_MATCH;

				org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row20Struct> tHash_Lookup_row20 = org.talend.designer.components.lookup.memory.AdvancedMemoryLookup
						.<row20Struct>getLookup(matchingModeEnum_row20);

				globalMap.put("tHash_Lookup_row20", tHash_Lookup_row20);

				/**
				 * [tAdvancedHash_row20 begin ] stop
				 */

				/**
				 * [tJavaRow_2 begin ] start
				 */

				ok_Hash.put("tJavaRow_2", false);
				start_Hash.put("tJavaRow_2", System.currentTimeMillis());

				currentComponent = "tJavaRow_2";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row8");
				}

				int tos_count_tJavaRow_2 = 0;

				int nb_line_tJavaRow_2 = 0;

				/**
				 * [tJavaRow_2 begin ] stop
				 */

				/**
				 * [tDBInput_13 begin ] start
				 */

				ok_Hash.put("tDBInput_13", false);
				start_Hash.put("tDBInput_13", System.currentTimeMillis());

				currentComponent = "tDBInput_13";

				int tos_count_tDBInput_13 = 0;

				java.util.Calendar calendar_tDBInput_13 = java.util.Calendar.getInstance();
				calendar_tDBInput_13.set(0, 0, 0, 0, 0, 0);
				java.util.Date year0_tDBInput_13 = calendar_tDBInput_13.getTime();
				int nb_line_tDBInput_13 = 0;
				java.sql.Connection conn_tDBInput_13 = null;
				String driverClass_tDBInput_13 = "com.mysql.cj.jdbc.Driver";
				java.lang.Class jdbcclazz_tDBInput_13 = java.lang.Class.forName(driverClass_tDBInput_13);
				String dbUser_tDBInput_13 = "root";

				final String decryptedPassword_tDBInput_13 = routines.system.PasswordEncryptUtil
						.decryptPassword("enc:routine.encryption.key.v1:LH3cRhAaj/CF2xxjZo8n3ALv7QC0MDbr+LujOg==");

				String dbPwd_tDBInput_13 = decryptedPassword_tDBInput_13;

				String properties_tDBInput_13 = "noDatetimeStringSync=true&enabledTLSProtocols=TLSv1.2,TLSv1.1,TLSv1";
				if (properties_tDBInput_13 == null || properties_tDBInput_13.trim().length() == 0) {
					properties_tDBInput_13 = "";
				}
				String url_tDBInput_13 = "jdbc:mysql://" + "localhost" + ":" + "4306" + "/" + "dw_padel" + "?"
						+ properties_tDBInput_13;

				conn_tDBInput_13 = java.sql.DriverManager.getConnection(url_tDBInput_13, dbUser_tDBInput_13,
						dbPwd_tDBInput_13);

				java.sql.Statement stmt_tDBInput_13 = conn_tDBInput_13.createStatement();

				String dbquery_tDBInput_13 = "SELECT \n  `dim_players`.`ID_player`, \n  `dim_players`.`Name`, \n  `dim_players`.`Country`, \n  `dim_players`.`Gender`, \n "
						+ " `dim_players`.`Metier`, \n  `dim_players`.`Tier`, \n  `dim_players`.`BK_Player`\nFROM `dim_players`";

				globalMap.put("tDBInput_13_QUERY", dbquery_tDBInput_13);
				java.sql.ResultSet rs_tDBInput_13 = null;

				try {
					rs_tDBInput_13 = stmt_tDBInput_13.executeQuery(dbquery_tDBInput_13);
					java.sql.ResultSetMetaData rsmd_tDBInput_13 = rs_tDBInput_13.getMetaData();
					int colQtyInRs_tDBInput_13 = rsmd_tDBInput_13.getColumnCount();

					String tmpContent_tDBInput_13 = null;

					while (rs_tDBInput_13.next()) {
						nb_line_tDBInput_13++;

						if (colQtyInRs_tDBInput_13 < 1) {
							row8.ID_player = 0;
						} else {

							row8.ID_player = rs_tDBInput_13.getInt(1);
							if (rs_tDBInput_13.wasNull()) {
								throw new RuntimeException("Null value in non-Nullable column");
							}
						}
						if (colQtyInRs_tDBInput_13 < 2) {
							row8.Name = null;
						} else {

							row8.Name = routines.system.JDBCUtil.getString(rs_tDBInput_13, 2, false);
						}
						if (colQtyInRs_tDBInput_13 < 3) {
							row8.Country = null;
						} else {

							row8.Country = routines.system.JDBCUtil.getString(rs_tDBInput_13, 3, false);
						}
						if (colQtyInRs_tDBInput_13 < 4) {
							row8.Gender = null;
						} else {

							row8.Gender = routines.system.JDBCUtil.getString(rs_tDBInput_13, 4, false);
						}
						if (colQtyInRs_tDBInput_13 < 5) {
							row8.Metier = null;
						} else {

							row8.Metier = routines.system.JDBCUtil.getString(rs_tDBInput_13, 5, false);
						}
						if (colQtyInRs_tDBInput_13 < 6) {
							row8.Tier = null;
						} else {

							row8.Tier = routines.system.JDBCUtil.getString(rs_tDBInput_13, 6, false);
						}
						if (colQtyInRs_tDBInput_13 < 7) {
							row8.BK_Player = null;
						} else {

							row8.BK_Player = routines.system.JDBCUtil.getString(rs_tDBInput_13, 7, false);
						}

						/**
						 * [tDBInput_13 begin ] stop
						 */

						/**
						 * [tDBInput_13 main ] start
						 */

						currentComponent = "tDBInput_13";

						tos_count_tDBInput_13++;

						/**
						 * [tDBInput_13 main ] stop
						 */

						/**
						 * [tDBInput_13 process_data_begin ] start
						 */

						currentComponent = "tDBInput_13";

						/**
						 * [tDBInput_13 process_data_begin ] stop
						 */

						/**
						 * [tJavaRow_2 main ] start
						 */

						currentComponent = "tJavaRow_2";

						if (execStat) {
							runStat.updateStatOnConnection(iterateId, 1, 1

									, "row8"

							);
						}

						String name = row8.Name;

						if (name != null) {

							String clean = name;

							// enlever accents
							clean = java.text.Normalizer.normalize(clean, java.text.Normalizer.Form.NFD);
							clean = clean.replaceAll("\\p{InCombiningDiacriticalMarks}+", "");

							// majuscule + trim
							clean = clean.toUpperCase().trim().replaceAll("\\s+", " ");

							// gérer "NOM, Prenom"
							if (clean.contains(",")) {
								String[] parts = clean.split(",");
								if (parts.length >= 2) {
									clean = parts[1].trim() + " " + parts[0].trim();
								}
							}

							row20.Clean_Name = clean;

						} else {
							row20.Clean_Name = "UNKNOWN";
						}

// garder le vrai nom
						row20.Name = row8.Name;
						row20.Country = row8.Country;
						row20.Gender = row8.Gender;
						row20.Metier = row8.Metier;
						row20.Tier = row8.Tier;
						row20.BK_Player = row8.BK_Player;
						row20.ID_player = row8.ID_player;
						nb_line_tJavaRow_2++;

						tos_count_tJavaRow_2++;

						/**
						 * [tJavaRow_2 main ] stop
						 */

						/**
						 * [tJavaRow_2 process_data_begin ] start
						 */

						currentComponent = "tJavaRow_2";

						/**
						 * [tJavaRow_2 process_data_begin ] stop
						 */

						/**
						 * [tAdvancedHash_row20 main ] start
						 */

						currentComponent = "tAdvancedHash_row20";

						if (execStat) {
							runStat.updateStatOnConnection(iterateId, 1, 1

									, "row20"

							);
						}

						row20Struct row20_HashRow = new row20Struct();

						row20_HashRow.ID_player = row20.ID_player;

						row20_HashRow.Name = row20.Name;

						row20_HashRow.Country = row20.Country;

						row20_HashRow.Gender = row20.Gender;

						row20_HashRow.Metier = row20.Metier;

						row20_HashRow.Tier = row20.Tier;

						row20_HashRow.BK_Player = row20.BK_Player;

						row20_HashRow.Clean_Name = row20.Clean_Name;

						tHash_Lookup_row20.put(row20_HashRow);

						tos_count_tAdvancedHash_row20++;

						/**
						 * [tAdvancedHash_row20 main ] stop
						 */

						/**
						 * [tAdvancedHash_row20 process_data_begin ] start
						 */

						currentComponent = "tAdvancedHash_row20";

						/**
						 * [tAdvancedHash_row20 process_data_begin ] stop
						 */

						/**
						 * [tAdvancedHash_row20 process_data_end ] start
						 */

						currentComponent = "tAdvancedHash_row20";

						/**
						 * [tAdvancedHash_row20 process_data_end ] stop
						 */

						/**
						 * [tJavaRow_2 process_data_end ] start
						 */

						currentComponent = "tJavaRow_2";

						/**
						 * [tJavaRow_2 process_data_end ] stop
						 */

						/**
						 * [tDBInput_13 process_data_end ] start
						 */

						currentComponent = "tDBInput_13";

						/**
						 * [tDBInput_13 process_data_end ] stop
						 */

						/**
						 * [tDBInput_13 end ] start
						 */

						currentComponent = "tDBInput_13";

					}
				} finally {
					if (rs_tDBInput_13 != null) {
						rs_tDBInput_13.close();
					}
					if (stmt_tDBInput_13 != null) {
						stmt_tDBInput_13.close();
					}
					if (conn_tDBInput_13 != null && !conn_tDBInput_13.isClosed()) {

						conn_tDBInput_13.close();

						if ("com.mysql.cj.jdbc.Driver".equals((String) globalMap.get("driverClass_"))
								&& routines.system.BundleUtils.inOSGi()) {
							Class.forName("com.mysql.cj.jdbc.AbandonedConnectionCleanupThread")
									.getMethod("checkedShutdown").invoke(null, (Object[]) null);
						}

					}

				}

				globalMap.put("tDBInput_13_NB_LINE", nb_line_tDBInput_13);

				ok_Hash.put("tDBInput_13", true);
				end_Hash.put("tDBInput_13", System.currentTimeMillis());

				/**
				 * [tDBInput_13 end ] stop
				 */

				/**
				 * [tJavaRow_2 end ] start
				 */

				currentComponent = "tJavaRow_2";

				globalMap.put("tJavaRow_2_NB_LINE", nb_line_tJavaRow_2);
				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row8");
				}

				ok_Hash.put("tJavaRow_2", true);
				end_Hash.put("tJavaRow_2", System.currentTimeMillis());

				/**
				 * [tJavaRow_2 end ] stop
				 */

				/**
				 * [tAdvancedHash_row20 end ] start
				 */

				currentComponent = "tAdvancedHash_row20";

				tHash_Lookup_row20.endPut();

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row20");
				}

				ok_Hash.put("tAdvancedHash_row20", true);
				end_Hash.put("tAdvancedHash_row20", System.currentTimeMillis());

				/**
				 * [tAdvancedHash_row20 end ] stop
				 */

			} // end the resume

		} catch (java.lang.Exception e) {

			TalendException te = new TalendException(e, currentComponent, globalMap);

			throw te;
		} catch (java.lang.Error error) {

			runStat.stopThreadStat();

			throw error;
		} finally {

			try {

				/**
				 * [tDBInput_13 finally ] start
				 */

				currentComponent = "tDBInput_13";

				/**
				 * [tDBInput_13 finally ] stop
				 */

				/**
				 * [tJavaRow_2 finally ] start
				 */

				currentComponent = "tJavaRow_2";

				/**
				 * [tJavaRow_2 finally ] stop
				 */

				/**
				 * [tAdvancedHash_row20 finally ] start
				 */

				currentComponent = "tAdvancedHash_row20";

				/**
				 * [tAdvancedHash_row20 finally ] stop
				 */

			} catch (java.lang.Exception e) {
				// ignore
			} catch (java.lang.Error error) {
				// ignore
			}
			resourceMap = null;
		}

		globalMap.put("tDBInput_13_SUBPROCESS_STATE", 1);
	}

	public static class row12Struct implements routines.system.IPersistableComparableLookupRow<row12Struct> {
		final static byte[] commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		static byte[] commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		protected static final int DEFAULT_HASHCODE = 1;
		protected static final int PRIME = 31;
		protected int hashCode = DEFAULT_HASHCODE;
		public boolean hashCodeDirty = true;

		public String loopKey;

		public int id;

		public int getId() {
			return this.id;
		}

		public String Player_Name;

		public String getPlayer_Name() {
			return this.Player_Name;
		}

		public String Brand_Name;

		public String getBrand_Name() {
			return this.Brand_Name;
		}

		public String Model_Name;

		public String getModel_Name() {
			return this.Model_Name;
		}

		public Integer year;

		public Integer getYear() {
			return this.year;
		}

		public String Gender;

		public String getGender() {
			return this.Gender;
		}

		public String Tier;

		public String getTier() {
			return this.Tier;
		}

		public String Source_Confidence;

		public String getSource_Confidence() {
			return this.Source_Confidence;
		}

		public String Join_Model;

		public String getJoin_Model() {
			return this.Join_Model;
		}

		public String Join_Player;

		public String getJoin_Player() {
			return this.Join_Player;
		}

		@Override
		public int hashCode() {
			if (this.hashCodeDirty) {
				final int prime = PRIME;
				int result = DEFAULT_HASHCODE;

				result = prime * result + ((this.Join_Player == null) ? 0 : this.Join_Player.hashCode());

				this.hashCode = result;
				this.hashCodeDirty = false;
			}
			return this.hashCode;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			final row12Struct other = (row12Struct) obj;

			if (this.Join_Player == null) {
				if (other.Join_Player != null)
					return false;

			} else if (!this.Join_Player.equals(other.Join_Player))

				return false;

			return true;
		}

		public void copyDataTo(row12Struct other) {

			other.id = this.id;
			other.Player_Name = this.Player_Name;
			other.Brand_Name = this.Brand_Name;
			other.Model_Name = this.Model_Name;
			other.year = this.year;
			other.Gender = this.Gender;
			other.Tier = this.Tier;
			other.Source_Confidence = this.Source_Confidence;
			other.Join_Model = this.Join_Model;
			other.Join_Player = this.Join_Player;

		}

		public void copyKeysDataTo(row12Struct other) {

			other.Join_Player = this.Join_Player;

		}

		private String readString(DataInputStream dis, ObjectInputStream ois) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				byte[] byteArray = new byte[length];
				dis.read(byteArray);
				strReturn = new String(byteArray, utf8Charset);
			}
			return strReturn;
		}

		private String readString(DataInputStream dis, org.jboss.marshalling.Unmarshaller unmarshaller)
				throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				byte[] byteArray = new byte[length];
				unmarshaller.read(byteArray);
				strReturn = new String(byteArray, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, DataOutputStream dos, org.jboss.marshalling.Marshaller marshaller)
				throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private void writeString(String str, DataOutputStream dos, ObjectOutputStream oos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private Integer readInteger(DataInputStream dis, ObjectInputStream ois) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(DataInputStream dis, org.jboss.marshalling.Unmarshaller unmarshaller)
				throws IOException {
			Integer intReturn;
			int length = 0;
			length = unmarshaller.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = unmarshaller.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, DataOutputStream dos, ObjectOutputStream oos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, DataOutputStream dos, org.jboss.marshalling.Marshaller marshaller)
				throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		public void readKeysData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.Join_Player = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readKeysData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.Join_Player = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeKeysData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.Join_Player, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeKeysData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.Join_Player, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		/**
		 * Fill Values data by reading ObjectInputStream.
		 */
		public void readValuesData(DataInputStream dis, ObjectInputStream ois) {
			try {

				int length = 0;

				this.id = dis.readInt();

				this.Player_Name = readString(dis, ois);

				this.Brand_Name = readString(dis, ois);

				this.Model_Name = readString(dis, ois);

				this.year = readInteger(dis, ois);

				this.Gender = readString(dis, ois);

				this.Tier = readString(dis, ois);

				this.Source_Confidence = readString(dis, ois);

				this.Join_Model = readString(dis, ois);

			} catch (IOException e) {
				throw new RuntimeException(e);

			}

		}

		public void readValuesData(DataInputStream dis, org.jboss.marshalling.Unmarshaller objectIn) {
			try {
				int length = 0;

				this.id = objectIn.readInt();

				this.Player_Name = readString(dis, objectIn);

				this.Brand_Name = readString(dis, objectIn);

				this.Model_Name = readString(dis, objectIn);

				this.year = readInteger(dis, objectIn);

				this.Gender = readString(dis, objectIn);

				this.Tier = readString(dis, objectIn);

				this.Source_Confidence = readString(dis, objectIn);

				this.Join_Model = readString(dis, objectIn);

			} catch (IOException e) {
				throw new RuntimeException(e);

			}

		}

		/**
		 * Return a byte array which represents Values data.
		 */
		public void writeValuesData(DataOutputStream dos, ObjectOutputStream oos) {
			try {

				dos.writeInt(this.id);

				writeString(this.Player_Name, dos, oos);

				writeString(this.Brand_Name, dos, oos);

				writeString(this.Model_Name, dos, oos);

				writeInteger(this.year, dos, oos);

				writeString(this.Gender, dos, oos);

				writeString(this.Tier, dos, oos);

				writeString(this.Source_Confidence, dos, oos);

				writeString(this.Join_Model, dos, oos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeValuesData(DataOutputStream dos, org.jboss.marshalling.Marshaller objectOut) {
			try {

				objectOut.writeInt(this.id);

				writeString(this.Player_Name, dos, objectOut);

				writeString(this.Brand_Name, dos, objectOut);

				writeString(this.Model_Name, dos, objectOut);

				writeInteger(this.year, dos, objectOut);

				writeString(this.Gender, dos, objectOut);

				writeString(this.Tier, dos, objectOut);

				writeString(this.Source_Confidence, dos, objectOut);

				writeString(this.Join_Model, dos, objectOut);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}

		public boolean supportMarshaller() {
			return true;
		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("id=" + String.valueOf(id));
			sb.append(",Player_Name=" + Player_Name);
			sb.append(",Brand_Name=" + Brand_Name);
			sb.append(",Model_Name=" + Model_Name);
			sb.append(",year=" + String.valueOf(year));
			sb.append(",Gender=" + Gender);
			sb.append(",Tier=" + Tier);
			sb.append(",Source_Confidence=" + Source_Confidence);
			sb.append(",Join_Model=" + Join_Model);
			sb.append(",Join_Player=" + Join_Player);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row12Struct other) {

			int returnValue = -1;

			returnValue = checkNullsAndCompare(this.Join_Player, other.Join_Player);
			if (returnValue != 0) {
				return returnValue;
			}

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class row15Struct implements routines.system.IPersistableRow<row15Struct> {
		final static byte[] commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		static byte[] commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[0];

		public int id;

		public int getId() {
			return this.id;
		}

		public String Player_Name;

		public String getPlayer_Name() {
			return this.Player_Name;
		}

		public String Brand_Name;

		public String getBrand_Name() {
			return this.Brand_Name;
		}

		public String Model_Name;

		public String getModel_Name() {
			return this.Model_Name;
		}

		public Integer year;

		public Integer getYear() {
			return this.year;
		}

		public String Gender;

		public String getGender() {
			return this.Gender;
		}

		public String Tier;

		public String getTier() {
			return this.Tier;
		}

		public String Source_Confidence;

		public String getSource_Confidence() {
			return this.Source_Confidence;
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private Integer readInteger(ObjectInputStream dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(org.jboss.marshalling.Unmarshaller dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, ObjectOutputStream dos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.id = dis.readInt();

					this.Player_Name = readString(dis);

					this.Brand_Name = readString(dis);

					this.Model_Name = readString(dis);

					this.year = readInteger(dis);

					this.Gender = readString(dis);

					this.Tier = readString(dis);

					this.Source_Confidence = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.id = dis.readInt();

					this.Player_Name = readString(dis);

					this.Brand_Name = readString(dis);

					this.Model_Name = readString(dis);

					this.year = readInteger(dis);

					this.Gender = readString(dis);

					this.Tier = readString(dis);

					this.Source_Confidence = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// int

				dos.writeInt(this.id);

				// String

				writeString(this.Player_Name, dos);

				// String

				writeString(this.Brand_Name, dos);

				// String

				writeString(this.Model_Name, dos);

				// Integer

				writeInteger(this.year, dos);

				// String

				writeString(this.Gender, dos);

				// String

				writeString(this.Tier, dos);

				// String

				writeString(this.Source_Confidence, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// int

				dos.writeInt(this.id);

				// String

				writeString(this.Player_Name, dos);

				// String

				writeString(this.Brand_Name, dos);

				// String

				writeString(this.Model_Name, dos);

				// Integer

				writeInteger(this.year, dos);

				// String

				writeString(this.Gender, dos);

				// String

				writeString(this.Tier, dos);

				// String

				writeString(this.Source_Confidence, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("id=" + String.valueOf(id));
			sb.append(",Player_Name=" + Player_Name);
			sb.append(",Brand_Name=" + Brand_Name);
			sb.append(",Model_Name=" + Model_Name);
			sb.append(",year=" + String.valueOf(year));
			sb.append(",Gender=" + Gender);
			sb.append(",Tier=" + Tier);
			sb.append(",Source_Confidence=" + Source_Confidence);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row15Struct other) {

			int returnValue = -1;

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public void tDBInput_14Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tDBInput_14_SUBPROCESS_STATE", 0);

		final boolean execStat = this.execStat;

		String iterateId = "";

		String currentComponent = "";
		java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

		try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { // start the resume
				globalResumeTicket = true;

				row15Struct row15 = new row15Struct();
				row12Struct row12 = new row12Struct();

				/**
				 * [tAdvancedHash_row12 begin ] start
				 */

				ok_Hash.put("tAdvancedHash_row12", false);
				start_Hash.put("tAdvancedHash_row12", System.currentTimeMillis());

				currentComponent = "tAdvancedHash_row12";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row12");
				}

				int tos_count_tAdvancedHash_row12 = 0;

				// connection name:row12
				// source node:tJavaRow_5 - inputs:(row15) outputs:(row12,row12) | target
				// node:tAdvancedHash_row12 - inputs:(row12) outputs:()
				// linked node: tMap_2 -
				// inputs:(row21,row18,row9,row23,row22,row26,row19,row24,row6,row25,row20,row12,row16,row27,row30)
				// outputs:(out3)

				org.talend.designer.components.lookup.common.ICommonLookup.MATCHING_MODE matchingModeEnum_row12 = org.talend.designer.components.lookup.common.ICommonLookup.MATCHING_MODE.FIRST_MATCH;

				org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row12Struct> tHash_Lookup_row12 = org.talend.designer.components.lookup.memory.AdvancedMemoryLookup
						.<row12Struct>getLookup(matchingModeEnum_row12);

				globalMap.put("tHash_Lookup_row12", tHash_Lookup_row12);

				/**
				 * [tAdvancedHash_row12 begin ] stop
				 */

				/**
				 * [tJavaRow_5 begin ] start
				 */

				ok_Hash.put("tJavaRow_5", false);
				start_Hash.put("tJavaRow_5", System.currentTimeMillis());

				currentComponent = "tJavaRow_5";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row15");
				}

				int tos_count_tJavaRow_5 = 0;

				int nb_line_tJavaRow_5 = 0;

				/**
				 * [tJavaRow_5 begin ] stop
				 */

				/**
				 * [tDBInput_14 begin ] start
				 */

				ok_Hash.put("tDBInput_14", false);
				start_Hash.put("tDBInput_14", System.currentTimeMillis());

				currentComponent = "tDBInput_14";

				int tos_count_tDBInput_14 = 0;

				java.util.Calendar calendar_tDBInput_14 = java.util.Calendar.getInstance();
				calendar_tDBInput_14.set(0, 0, 0, 0, 0, 0);
				java.util.Date year0_tDBInput_14 = calendar_tDBInput_14.getTime();
				int nb_line_tDBInput_14 = 0;
				java.sql.Connection conn_tDBInput_14 = null;
				String driverClass_tDBInput_14 = "com.mysql.cj.jdbc.Driver";
				java.lang.Class jdbcclazz_tDBInput_14 = java.lang.Class.forName(driverClass_tDBInput_14);
				String dbUser_tDBInput_14 = "root";

				final String decryptedPassword_tDBInput_14 = routines.system.PasswordEncryptUtil
						.decryptPassword("enc:routine.encryption.key.v1:On3tXiFHjcUOJn+8Bh9JTeL1HIRbLerysAWmPw==");

				String dbPwd_tDBInput_14 = decryptedPassword_tDBInput_14;

				String properties_tDBInput_14 = "noDatetimeStringSync=true&enabledTLSProtocols=TLSv1.2,TLSv1.1,TLSv1";
				if (properties_tDBInput_14 == null || properties_tDBInput_14.trim().length() == 0) {
					properties_tDBInput_14 = "";
				}
				String url_tDBInput_14 = "jdbc:mysql://" + "localhost" + ":" + "4306" + "/" + "DB_PADEL" + "?"
						+ properties_tDBInput_14;

				conn_tDBInput_14 = java.sql.DriverManager.getConnection(url_tDBInput_14, dbUser_tDBInput_14,
						dbPwd_tDBInput_14);

				java.sql.Statement stmt_tDBInput_14 = conn_tDBInput_14.createStatement();

				String dbquery_tDBInput_14 = "SELECT \n  `player_equipment`.`id`, \n  `player_equipment`.`Player_Name`, \n  `player_equipment`.`Brand_Name`, \n  `player_"
						+ "equipment`.`Model_Name`, \n  `player_equipment`.`year`, \n  `player_equipment`.`Gender`, \n  `player_equipment`.`Tier`, \n  "
						+ "`player_equipment`.`Source_Confidence`\nFROM `player_equipment`";

				globalMap.put("tDBInput_14_QUERY", dbquery_tDBInput_14);
				java.sql.ResultSet rs_tDBInput_14 = null;

				try {
					rs_tDBInput_14 = stmt_tDBInput_14.executeQuery(dbquery_tDBInput_14);
					java.sql.ResultSetMetaData rsmd_tDBInput_14 = rs_tDBInput_14.getMetaData();
					int colQtyInRs_tDBInput_14 = rsmd_tDBInput_14.getColumnCount();

					String tmpContent_tDBInput_14 = null;

					while (rs_tDBInput_14.next()) {
						nb_line_tDBInput_14++;

						if (colQtyInRs_tDBInput_14 < 1) {
							row15.id = 0;
						} else {

							row15.id = rs_tDBInput_14.getInt(1);
							if (rs_tDBInput_14.wasNull()) {
								throw new RuntimeException("Null value in non-Nullable column");
							}
						}
						if (colQtyInRs_tDBInput_14 < 2) {
							row15.Player_Name = null;
						} else {

							row15.Player_Name = routines.system.JDBCUtil.getString(rs_tDBInput_14, 2, false);
						}
						if (colQtyInRs_tDBInput_14 < 3) {
							row15.Brand_Name = null;
						} else {

							row15.Brand_Name = routines.system.JDBCUtil.getString(rs_tDBInput_14, 3, false);
						}
						if (colQtyInRs_tDBInput_14 < 4) {
							row15.Model_Name = null;
						} else {

							row15.Model_Name = routines.system.JDBCUtil.getString(rs_tDBInput_14, 4, false);
						}
						if (colQtyInRs_tDBInput_14 < 5) {
							row15.year = null;
						} else {

							row15.year = rs_tDBInput_14.getInt(5);
							if (rs_tDBInput_14.wasNull()) {
								row15.year = null;
							}
						}
						if (colQtyInRs_tDBInput_14 < 6) {
							row15.Gender = null;
						} else {

							row15.Gender = routines.system.JDBCUtil.getString(rs_tDBInput_14, 6, false);
						}
						if (colQtyInRs_tDBInput_14 < 7) {
							row15.Tier = null;
						} else {

							row15.Tier = routines.system.JDBCUtil.getString(rs_tDBInput_14, 7, false);
						}
						if (colQtyInRs_tDBInput_14 < 8) {
							row15.Source_Confidence = null;
						} else {

							row15.Source_Confidence = routines.system.JDBCUtil.getString(rs_tDBInput_14, 8, false);
						}

						/**
						 * [tDBInput_14 begin ] stop
						 */

						/**
						 * [tDBInput_14 main ] start
						 */

						currentComponent = "tDBInput_14";

						tos_count_tDBInput_14++;

						/**
						 * [tDBInput_14 main ] stop
						 */

						/**
						 * [tDBInput_14 process_data_begin ] start
						 */

						currentComponent = "tDBInput_14";

						/**
						 * [tDBInput_14 process_data_begin ] stop
						 */

						/**
						 * [tJavaRow_5 main ] start
						 */

						currentComponent = "tJavaRow_5";

						if (execStat) {
							runStat.updateStatOnConnection(iterateId, 1, 1

									, "row15"

							);
						}

						// =======================
// 🔹 NORMALISATION PLAYER (IDENTIQUE À MATCHES)
// =======================
						String player = row15.Player_Name;

						if (player != null) {

							// enlever accents
							player = java.text.Normalizer.normalize(player, java.text.Normalizer.Form.NFD);
							player = player.replaceAll("\\p{InCombiningDiacriticalMarks}+", "");

							// majuscule + trim + espaces propres
							player = player.toUpperCase().trim().replaceAll("\\s+", " ");

							// gérer "NOM, Prenom"
							if (player.contains(",")) {
								String[] parts = player.split(",");
								if (parts.length >= 2) {
									player = parts[1].trim() + " " + parts[0].trim();
								}
							}

							// 🚨 IMPORTANT : ne pas couper le nom
							row12.Join_Player = player;
							row12.Player_Name = row15.Player_Name;

						} else {
							row12.Join_Player = "UNKNOWN";
							row12.Player_Name = "UNKNOWN";
						}

// =======================
// 🔹 NORMALISATION MODEL (équilibrée)
// =======================
						String model = row15.Model_Name;

						if (model != null) {

							// majuscule + trim
							model = model.toUpperCase().trim();

							// enlever accents
							model = java.text.Normalizer.normalize(model, java.text.Normalizer.Form.NFD);
							model = model.replaceAll("\\p{M}", "");

							// supprimer mots génériques (léger nettoyage)
							model = model.replace("RAQUETTE DE PADEL", "").replace("RAQUETTE", "").replace("PADEL", "");

							// supprimer années
							model = model.replaceAll("\\b20\\d{2}\\b", "");

							// supprimer mots faibles
							model = model.replaceAll("EDITION|TEST|NEW", "");

							// enlever caractères spéciaux (mais garder chiffres)
							model = model.replaceAll("[^A-Z0-9 ]", "");

							// nettoyer espaces
							model = model.replaceAll("\\s+", " ").trim();

							// 🚨 IMPORTANT : garder la granularité (ne pas réduire à EXTREME seulement)
							row12.Join_Model = model;
							row12.Model_Name = row15.Model_Name;

						} else {
							row12.Join_Model = "UNKNOWN";
							row12.Model_Name = "UNKNOWN";
						}

// =======================
// 🔹 AUTRES COLONNES (copie directe)
// =======================
						row12.id = row15.id;
						row12.Brand_Name = row15.Brand_Name;
						row12.year = row15.year;
						row12.Gender = row15.Gender;
						row12.Tier = row15.Tier;
						row12.Source_Confidence = row15.Source_Confidence;
						nb_line_tJavaRow_5++;

						tos_count_tJavaRow_5++;

						/**
						 * [tJavaRow_5 main ] stop
						 */

						/**
						 * [tJavaRow_5 process_data_begin ] start
						 */

						currentComponent = "tJavaRow_5";

						/**
						 * [tJavaRow_5 process_data_begin ] stop
						 */

						/**
						 * [tAdvancedHash_row12 main ] start
						 */

						currentComponent = "tAdvancedHash_row12";

						if (execStat) {
							runStat.updateStatOnConnection(iterateId, 1, 1

									, "row12"

							);
						}

						row12Struct row12_HashRow = new row12Struct();

						row12_HashRow.id = row12.id;

						row12_HashRow.Player_Name = row12.Player_Name;

						row12_HashRow.Brand_Name = row12.Brand_Name;

						row12_HashRow.Model_Name = row12.Model_Name;

						row12_HashRow.year = row12.year;

						row12_HashRow.Gender = row12.Gender;

						row12_HashRow.Tier = row12.Tier;

						row12_HashRow.Source_Confidence = row12.Source_Confidence;

						row12_HashRow.Join_Model = row12.Join_Model;

						row12_HashRow.Join_Player = row12.Join_Player;

						tHash_Lookup_row12.put(row12_HashRow);

						tos_count_tAdvancedHash_row12++;

						/**
						 * [tAdvancedHash_row12 main ] stop
						 */

						/**
						 * [tAdvancedHash_row12 process_data_begin ] start
						 */

						currentComponent = "tAdvancedHash_row12";

						/**
						 * [tAdvancedHash_row12 process_data_begin ] stop
						 */

						/**
						 * [tAdvancedHash_row12 process_data_end ] start
						 */

						currentComponent = "tAdvancedHash_row12";

						/**
						 * [tAdvancedHash_row12 process_data_end ] stop
						 */

						/**
						 * [tJavaRow_5 process_data_end ] start
						 */

						currentComponent = "tJavaRow_5";

						/**
						 * [tJavaRow_5 process_data_end ] stop
						 */

						/**
						 * [tDBInput_14 process_data_end ] start
						 */

						currentComponent = "tDBInput_14";

						/**
						 * [tDBInput_14 process_data_end ] stop
						 */

						/**
						 * [tDBInput_14 end ] start
						 */

						currentComponent = "tDBInput_14";

					}
				} finally {
					if (rs_tDBInput_14 != null) {
						rs_tDBInput_14.close();
					}
					if (stmt_tDBInput_14 != null) {
						stmt_tDBInput_14.close();
					}
					if (conn_tDBInput_14 != null && !conn_tDBInput_14.isClosed()) {

						conn_tDBInput_14.close();

						if ("com.mysql.cj.jdbc.Driver".equals((String) globalMap.get("driverClass_"))
								&& routines.system.BundleUtils.inOSGi()) {
							Class.forName("com.mysql.cj.jdbc.AbandonedConnectionCleanupThread")
									.getMethod("checkedShutdown").invoke(null, (Object[]) null);
						}

					}

				}

				globalMap.put("tDBInput_14_NB_LINE", nb_line_tDBInput_14);

				ok_Hash.put("tDBInput_14", true);
				end_Hash.put("tDBInput_14", System.currentTimeMillis());

				/**
				 * [tDBInput_14 end ] stop
				 */

				/**
				 * [tJavaRow_5 end ] start
				 */

				currentComponent = "tJavaRow_5";

				globalMap.put("tJavaRow_5_NB_LINE", nb_line_tJavaRow_5);
				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row15");
				}

				ok_Hash.put("tJavaRow_5", true);
				end_Hash.put("tJavaRow_5", System.currentTimeMillis());

				/**
				 * [tJavaRow_5 end ] stop
				 */

				/**
				 * [tAdvancedHash_row12 end ] start
				 */

				currentComponent = "tAdvancedHash_row12";

				tHash_Lookup_row12.endPut();

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row12");
				}

				ok_Hash.put("tAdvancedHash_row12", true);
				end_Hash.put("tAdvancedHash_row12", System.currentTimeMillis());

				/**
				 * [tAdvancedHash_row12 end ] stop
				 */

			} // end the resume

		} catch (java.lang.Exception e) {

			TalendException te = new TalendException(e, currentComponent, globalMap);

			throw te;
		} catch (java.lang.Error error) {

			runStat.stopThreadStat();

			throw error;
		} finally {

			try {

				/**
				 * [tDBInput_14 finally ] start
				 */

				currentComponent = "tDBInput_14";

				/**
				 * [tDBInput_14 finally ] stop
				 */

				/**
				 * [tJavaRow_5 finally ] start
				 */

				currentComponent = "tJavaRow_5";

				/**
				 * [tJavaRow_5 finally ] stop
				 */

				/**
				 * [tAdvancedHash_row12 finally ] start
				 */

				currentComponent = "tAdvancedHash_row12";

				/**
				 * [tAdvancedHash_row12 finally ] stop
				 */

			} catch (java.lang.Exception e) {
				// ignore
			} catch (java.lang.Error error) {
				// ignore
			}
			resourceMap = null;
		}

		globalMap.put("tDBInput_14_SUBPROCESS_STATE", 1);
	}

	public static class row16Struct implements routines.system.IPersistableComparableLookupRow<row16Struct> {
		final static byte[] commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		static byte[] commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		protected static final int DEFAULT_HASHCODE = 1;
		protected static final int PRIME = 31;
		protected int hashCode = DEFAULT_HASHCODE;
		public boolean hashCodeDirty = true;

		public String loopKey;

		public int id;

		public int getId() {
			return this.id;
		}

		public String title;

		public String getTitle() {
			return this.title;
		}

		public String handle;

		public String getHandle() {
			return this.handle;
		}

		public String vendor;

		public String getVendor() {
			return this.vendor;
		}

		public String product_type;

		public String getProduct_type() {
			return this.product_type;
		}

		public String tags;

		public String getTags() {
			return this.tags;
		}

		public String created_at;

		public String getCreated_at() {
			return this.created_at;
		}

		public BigDecimal price;

		public BigDecimal getPrice() {
			return this.price;
		}

		public String sku;

		public String getSku() {
			return this.sku;
		}

		public String image;

		public String getImage() {
			return this.image;
		}

		public String weight;

		public String getWeight() {
			return this.weight;
		}

		public String shape;

		public String getShape() {
			return this.shape;
		}

		public String foam;

		public String getFoam() {
			return this.foam;
		}

		public String collection;

		public String getCollection() {
			return this.collection;
		}

		public String game_level;

		public String getGame_level() {
			return this.game_level;
		}

		public String frame;

		public String getFrame() {
			return this.frame;
		}

		public String surface;

		public String getSurface() {
			return this.surface;
		}

		public String professional_player;

		public String getProfessional_player() {
			return this.professional_player;
		}

		public String color;

		public String getColor() {
			return this.color;
		}

		public String racket_type;

		public String getRacket_type() {
			return this.racket_type;
		}

		public String balance;

		public String getBalance() {
			return this.balance;
		}

		public String gender;

		public String getGender() {
			return this.gender;
		}

		public String racket_cover;

		public String getRacket_cover() {
			return this.racket_cover;
		}

		public java.util.Date created_date;

		public java.util.Date getCreated_date() {
			return this.created_date;
		}

		@Override
		public int hashCode() {
			if (this.hashCodeDirty) {
				final int prime = PRIME;
				int result = DEFAULT_HASHCODE;

				result = prime * result + (int) this.id;

				this.hashCode = result;
				this.hashCodeDirty = false;
			}
			return this.hashCode;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			final row16Struct other = (row16Struct) obj;

			if (this.id != other.id)
				return false;

			return true;
		}

		public void copyDataTo(row16Struct other) {

			other.id = this.id;
			other.title = this.title;
			other.handle = this.handle;
			other.vendor = this.vendor;
			other.product_type = this.product_type;
			other.tags = this.tags;
			other.created_at = this.created_at;
			other.price = this.price;
			other.sku = this.sku;
			other.image = this.image;
			other.weight = this.weight;
			other.shape = this.shape;
			other.foam = this.foam;
			other.collection = this.collection;
			other.game_level = this.game_level;
			other.frame = this.frame;
			other.surface = this.surface;
			other.professional_player = this.professional_player;
			other.color = this.color;
			other.racket_type = this.racket_type;
			other.balance = this.balance;
			other.gender = this.gender;
			other.racket_cover = this.racket_cover;
			other.created_date = this.created_date;

		}

		public void copyKeysDataTo(row16Struct other) {

			other.id = this.id;

		}

		private String readString(DataInputStream dis, ObjectInputStream ois) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				byte[] byteArray = new byte[length];
				dis.read(byteArray);
				strReturn = new String(byteArray, utf8Charset);
			}
			return strReturn;
		}

		private String readString(DataInputStream dis, org.jboss.marshalling.Unmarshaller unmarshaller)
				throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				byte[] byteArray = new byte[length];
				unmarshaller.read(byteArray);
				strReturn = new String(byteArray, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, DataOutputStream dos, org.jboss.marshalling.Marshaller marshaller)
				throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private void writeString(String str, DataOutputStream dos, ObjectOutputStream oos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private java.util.Date readDate(DataInputStream dis, ObjectInputStream ois) throws IOException {
			java.util.Date dateReturn = null;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				dateReturn = null;
			} else {
				dateReturn = new Date(dis.readLong());
			}
			return dateReturn;
		}

		private java.util.Date readDate(DataInputStream dis, org.jboss.marshalling.Unmarshaller unmarshaller)
				throws IOException {
			java.util.Date dateReturn = null;
			int length = 0;
			length = unmarshaller.readByte();
			if (length == -1) {
				dateReturn = null;
			} else {
				dateReturn = new Date(unmarshaller.readLong());
			}
			return dateReturn;
		}

		private void writeDate(java.util.Date date1, DataOutputStream dos, ObjectOutputStream oos) throws IOException {
			if (date1 == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeLong(date1.getTime());
			}
		}

		private void writeDate(java.util.Date date1, DataOutputStream dos, org.jboss.marshalling.Marshaller marshaller)
				throws IOException {
			if (date1 == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeLong(date1.getTime());
			}
		}

		public void readKeysData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.id = dis.readInt();

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readKeysData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.id = dis.readInt();

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeKeysData(ObjectOutputStream dos) {
			try {

				// int

				dos.writeInt(this.id);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeKeysData(org.jboss.marshalling.Marshaller dos) {
			try {

				// int

				dos.writeInt(this.id);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		/**
		 * Fill Values data by reading ObjectInputStream.
		 */
		public void readValuesData(DataInputStream dis, ObjectInputStream ois) {
			try {

				int length = 0;

				this.title = readString(dis, ois);

				this.handle = readString(dis, ois);

				this.vendor = readString(dis, ois);

				this.product_type = readString(dis, ois);

				this.tags = readString(dis, ois);

				this.created_at = readString(dis, ois);

				this.price = (BigDecimal) ois.readObject();

				this.sku = readString(dis, ois);

				this.image = readString(dis, ois);

				this.weight = readString(dis, ois);

				this.shape = readString(dis, ois);

				this.foam = readString(dis, ois);

				this.collection = readString(dis, ois);

				this.game_level = readString(dis, ois);

				this.frame = readString(dis, ois);

				this.surface = readString(dis, ois);

				this.professional_player = readString(dis, ois);

				this.color = readString(dis, ois);

				this.racket_type = readString(dis, ois);

				this.balance = readString(dis, ois);

				this.gender = readString(dis, ois);

				this.racket_cover = readString(dis, ois);

				this.created_date = readDate(dis, ois);

			} catch (IOException e) {
				throw new RuntimeException(e);

			} catch (ClassNotFoundException eCNFE) {
				throw new RuntimeException(eCNFE);

			}

		}

		public void readValuesData(DataInputStream dis, org.jboss.marshalling.Unmarshaller objectIn) {
			try {
				int length = 0;

				this.title = readString(dis, objectIn);

				this.handle = readString(dis, objectIn);

				this.vendor = readString(dis, objectIn);

				this.product_type = readString(dis, objectIn);

				this.tags = readString(dis, objectIn);

				this.created_at = readString(dis, objectIn);

				this.price = (BigDecimal) objectIn.readObject();

				this.sku = readString(dis, objectIn);

				this.image = readString(dis, objectIn);

				this.weight = readString(dis, objectIn);

				this.shape = readString(dis, objectIn);

				this.foam = readString(dis, objectIn);

				this.collection = readString(dis, objectIn);

				this.game_level = readString(dis, objectIn);

				this.frame = readString(dis, objectIn);

				this.surface = readString(dis, objectIn);

				this.professional_player = readString(dis, objectIn);

				this.color = readString(dis, objectIn);

				this.racket_type = readString(dis, objectIn);

				this.balance = readString(dis, objectIn);

				this.gender = readString(dis, objectIn);

				this.racket_cover = readString(dis, objectIn);

				this.created_date = readDate(dis, objectIn);

			} catch (IOException e) {
				throw new RuntimeException(e);

			} catch (ClassNotFoundException eCNFE) {
				throw new RuntimeException(eCNFE);

			}

		}

		/**
		 * Return a byte array which represents Values data.
		 */
		public void writeValuesData(DataOutputStream dos, ObjectOutputStream oos) {
			try {

				writeString(this.title, dos, oos);

				writeString(this.handle, dos, oos);

				writeString(this.vendor, dos, oos);

				writeString(this.product_type, dos, oos);

				writeString(this.tags, dos, oos);

				writeString(this.created_at, dos, oos);

				oos.writeObject(this.price);

				writeString(this.sku, dos, oos);

				writeString(this.image, dos, oos);

				writeString(this.weight, dos, oos);

				writeString(this.shape, dos, oos);

				writeString(this.foam, dos, oos);

				writeString(this.collection, dos, oos);

				writeString(this.game_level, dos, oos);

				writeString(this.frame, dos, oos);

				writeString(this.surface, dos, oos);

				writeString(this.professional_player, dos, oos);

				writeString(this.color, dos, oos);

				writeString(this.racket_type, dos, oos);

				writeString(this.balance, dos, oos);

				writeString(this.gender, dos, oos);

				writeString(this.racket_cover, dos, oos);

				writeDate(this.created_date, dos, oos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeValuesData(DataOutputStream dos, org.jboss.marshalling.Marshaller objectOut) {
			try {

				writeString(this.title, dos, objectOut);

				writeString(this.handle, dos, objectOut);

				writeString(this.vendor, dos, objectOut);

				writeString(this.product_type, dos, objectOut);

				writeString(this.tags, dos, objectOut);

				writeString(this.created_at, dos, objectOut);

				objectOut.writeObject(this.price);

				writeString(this.sku, dos, objectOut);

				writeString(this.image, dos, objectOut);

				writeString(this.weight, dos, objectOut);

				writeString(this.shape, dos, objectOut);

				writeString(this.foam, dos, objectOut);

				writeString(this.collection, dos, objectOut);

				writeString(this.game_level, dos, objectOut);

				writeString(this.frame, dos, objectOut);

				writeString(this.surface, dos, objectOut);

				writeString(this.professional_player, dos, objectOut);

				writeString(this.color, dos, objectOut);

				writeString(this.racket_type, dos, objectOut);

				writeString(this.balance, dos, objectOut);

				writeString(this.gender, dos, objectOut);

				writeString(this.racket_cover, dos, objectOut);

				writeDate(this.created_date, dos, objectOut);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}

		public boolean supportMarshaller() {
			return true;
		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("id=" + String.valueOf(id));
			sb.append(",title=" + title);
			sb.append(",handle=" + handle);
			sb.append(",vendor=" + vendor);
			sb.append(",product_type=" + product_type);
			sb.append(",tags=" + tags);
			sb.append(",created_at=" + created_at);
			sb.append(",price=" + String.valueOf(price));
			sb.append(",sku=" + sku);
			sb.append(",image=" + image);
			sb.append(",weight=" + weight);
			sb.append(",shape=" + shape);
			sb.append(",foam=" + foam);
			sb.append(",collection=" + collection);
			sb.append(",game_level=" + game_level);
			sb.append(",frame=" + frame);
			sb.append(",surface=" + surface);
			sb.append(",professional_player=" + professional_player);
			sb.append(",color=" + color);
			sb.append(",racket_type=" + racket_type);
			sb.append(",balance=" + balance);
			sb.append(",gender=" + gender);
			sb.append(",racket_cover=" + racket_cover);
			sb.append(",created_date=" + String.valueOf(created_date));
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row16Struct other) {

			int returnValue = -1;

			returnValue = checkNullsAndCompare(this.id, other.id);
			if (returnValue != 0) {
				return returnValue;
			}

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public void tDBInput_15Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tDBInput_15_SUBPROCESS_STATE", 0);

		final boolean execStat = this.execStat;

		String iterateId = "";

		String currentComponent = "";
		java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

		try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { // start the resume
				globalResumeTicket = true;

				row16Struct row16 = new row16Struct();

				/**
				 * [tAdvancedHash_row16 begin ] start
				 */

				ok_Hash.put("tAdvancedHash_row16", false);
				start_Hash.put("tAdvancedHash_row16", System.currentTimeMillis());

				currentComponent = "tAdvancedHash_row16";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row16");
				}

				int tos_count_tAdvancedHash_row16 = 0;

				// connection name:row16
				// source node:tDBInput_15 - inputs:(after_tDBInput_9) outputs:(row16,row16) |
				// target node:tAdvancedHash_row16 - inputs:(row16) outputs:()
				// linked node: tMap_2 -
				// inputs:(row21,row18,row9,row23,row22,row26,row19,row24,row6,row25,row20,row12,row16,row27,row30)
				// outputs:(out3)

				org.talend.designer.components.lookup.common.ICommonLookup.MATCHING_MODE matchingModeEnum_row16 = org.talend.designer.components.lookup.common.ICommonLookup.MATCHING_MODE.FIRST_MATCH;

				org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row16Struct> tHash_Lookup_row16 = org.talend.designer.components.lookup.memory.AdvancedMemoryLookup
						.<row16Struct>getLookup(matchingModeEnum_row16);

				globalMap.put("tHash_Lookup_row16", tHash_Lookup_row16);

				/**
				 * [tAdvancedHash_row16 begin ] stop
				 */

				/**
				 * [tDBInput_15 begin ] start
				 */

				ok_Hash.put("tDBInput_15", false);
				start_Hash.put("tDBInput_15", System.currentTimeMillis());

				currentComponent = "tDBInput_15";

				int tos_count_tDBInput_15 = 0;

				java.util.Calendar calendar_tDBInput_15 = java.util.Calendar.getInstance();
				calendar_tDBInput_15.set(0, 0, 0, 0, 0, 0);
				java.util.Date year0_tDBInput_15 = calendar_tDBInput_15.getTime();
				int nb_line_tDBInput_15 = 0;
				java.sql.Connection conn_tDBInput_15 = null;
				String driverClass_tDBInput_15 = "com.mysql.cj.jdbc.Driver";
				java.lang.Class jdbcclazz_tDBInput_15 = java.lang.Class.forName(driverClass_tDBInput_15);
				String dbUser_tDBInput_15 = "root";

				final String decryptedPassword_tDBInput_15 = routines.system.PasswordEncryptUtil
						.decryptPassword("enc:routine.encryption.key.v1:7Z5vgZKVZ4L5BGZCEjghj0iZwys/SEOZZOkdKQ==");

				String dbPwd_tDBInput_15 = decryptedPassword_tDBInput_15;

				String properties_tDBInput_15 = "noDatetimeStringSync=true&enabledTLSProtocols=TLSv1.2,TLSv1.1,TLSv1";
				if (properties_tDBInput_15 == null || properties_tDBInput_15.trim().length() == 0) {
					properties_tDBInput_15 = "";
				}
				String url_tDBInput_15 = "jdbc:mysql://" + "localhost" + ":" + "4306" + "/" + "DB_PADEL" + "?"
						+ properties_tDBInput_15;

				conn_tDBInput_15 = java.sql.DriverManager.getConnection(url_tDBInput_15, dbUser_tDBInput_15,
						dbPwd_tDBInput_15);

				java.sql.Statement stmt_tDBInput_15 = conn_tDBInput_15.createStatement();

				String dbquery_tDBInput_15 = "SELECT \n  `padel_rackets`.`id`, \n  `padel_rackets`.`title`, \n  `padel_rackets`.`handle`, \n  `padel_rackets`.`vendor`, \n"
						+ "  `padel_rackets`.`product_type`, \n  `padel_rackets`.`tags`, \n  `padel_rackets`.`created_at`, \n  `padel_rackets`.`price`"
						+ ", \n  `padel_rackets`.`sku`, \n  `padel_rackets`.`image`, \n  `padel_rackets`.`weight`, \n  `padel_rackets`.`shape`, \n  `pad"
						+ "el_rackets`.`foam`, \n  `padel_rackets`.`collection`, \n  `padel_rackets`.`game_level`, \n  `padel_rackets`.`frame`, \n  `pa"
						+ "del_rackets`.`surface`, \n  `padel_rackets`.`professional_player`, \n  `padel_rackets`.`color`, \n  `padel_rackets`.`racket"
						+ "_type`, \n  `padel_rackets`.`balance`, \n  `padel_rackets`.`gender`, \n  `padel_rackets`.`racket_cover`, \n  `padel_rackets`"
						+ ".`created_date`\nFROM `padel_rackets`";

				globalMap.put("tDBInput_15_QUERY", dbquery_tDBInput_15);
				java.sql.ResultSet rs_tDBInput_15 = null;

				try {
					rs_tDBInput_15 = stmt_tDBInput_15.executeQuery(dbquery_tDBInput_15);
					java.sql.ResultSetMetaData rsmd_tDBInput_15 = rs_tDBInput_15.getMetaData();
					int colQtyInRs_tDBInput_15 = rsmd_tDBInput_15.getColumnCount();

					String tmpContent_tDBInput_15 = null;

					while (rs_tDBInput_15.next()) {
						nb_line_tDBInput_15++;

						if (colQtyInRs_tDBInput_15 < 1) {
							row16.id = 0;
						} else {

							row16.id = rs_tDBInput_15.getInt(1);
							if (rs_tDBInput_15.wasNull()) {
								throw new RuntimeException("Null value in non-Nullable column");
							}
						}
						if (colQtyInRs_tDBInput_15 < 2) {
							row16.title = null;
						} else {

							row16.title = routines.system.JDBCUtil.getString(rs_tDBInput_15, 2, false);
						}
						if (colQtyInRs_tDBInput_15 < 3) {
							row16.handle = null;
						} else {

							row16.handle = routines.system.JDBCUtil.getString(rs_tDBInput_15, 3, false);
						}
						if (colQtyInRs_tDBInput_15 < 4) {
							row16.vendor = null;
						} else {

							row16.vendor = routines.system.JDBCUtil.getString(rs_tDBInput_15, 4, false);
						}
						if (colQtyInRs_tDBInput_15 < 5) {
							row16.product_type = null;
						} else {

							row16.product_type = routines.system.JDBCUtil.getString(rs_tDBInput_15, 5, false);
						}
						if (colQtyInRs_tDBInput_15 < 6) {
							row16.tags = null;
						} else {

							row16.tags = routines.system.JDBCUtil.getString(rs_tDBInput_15, 6, false);
						}
						if (colQtyInRs_tDBInput_15 < 7) {
							row16.created_at = null;
						} else {

							row16.created_at = routines.system.JDBCUtil.getString(rs_tDBInput_15, 7, false);
						}
						if (colQtyInRs_tDBInput_15 < 8) {
							row16.price = null;
						} else {

							row16.price = rs_tDBInput_15.getBigDecimal(8);
							if (rs_tDBInput_15.wasNull()) {
								row16.price = null;
							}
						}
						if (colQtyInRs_tDBInput_15 < 9) {
							row16.sku = null;
						} else {

							row16.sku = routines.system.JDBCUtil.getString(rs_tDBInput_15, 9, false);
						}
						if (colQtyInRs_tDBInput_15 < 10) {
							row16.image = null;
						} else {

							row16.image = routines.system.JDBCUtil.getString(rs_tDBInput_15, 10, false);
						}
						if (colQtyInRs_tDBInput_15 < 11) {
							row16.weight = null;
						} else {

							row16.weight = routines.system.JDBCUtil.getString(rs_tDBInput_15, 11, false);
						}
						if (colQtyInRs_tDBInput_15 < 12) {
							row16.shape = null;
						} else {

							row16.shape = routines.system.JDBCUtil.getString(rs_tDBInput_15, 12, false);
						}
						if (colQtyInRs_tDBInput_15 < 13) {
							row16.foam = null;
						} else {

							row16.foam = routines.system.JDBCUtil.getString(rs_tDBInput_15, 13, false);
						}
						if (colQtyInRs_tDBInput_15 < 14) {
							row16.collection = null;
						} else {

							row16.collection = routines.system.JDBCUtil.getString(rs_tDBInput_15, 14, false);
						}
						if (colQtyInRs_tDBInput_15 < 15) {
							row16.game_level = null;
						} else {

							row16.game_level = routines.system.JDBCUtil.getString(rs_tDBInput_15, 15, false);
						}
						if (colQtyInRs_tDBInput_15 < 16) {
							row16.frame = null;
						} else {

							row16.frame = routines.system.JDBCUtil.getString(rs_tDBInput_15, 16, false);
						}
						if (colQtyInRs_tDBInput_15 < 17) {
							row16.surface = null;
						} else {

							row16.surface = routines.system.JDBCUtil.getString(rs_tDBInput_15, 17, false);
						}
						if (colQtyInRs_tDBInput_15 < 18) {
							row16.professional_player = null;
						} else {

							row16.professional_player = routines.system.JDBCUtil.getString(rs_tDBInput_15, 18, false);
						}
						if (colQtyInRs_tDBInput_15 < 19) {
							row16.color = null;
						} else {

							row16.color = routines.system.JDBCUtil.getString(rs_tDBInput_15, 19, false);
						}
						if (colQtyInRs_tDBInput_15 < 20) {
							row16.racket_type = null;
						} else {

							row16.racket_type = routines.system.JDBCUtil.getString(rs_tDBInput_15, 20, false);
						}
						if (colQtyInRs_tDBInput_15 < 21) {
							row16.balance = null;
						} else {

							row16.balance = routines.system.JDBCUtil.getString(rs_tDBInput_15, 21, false);
						}
						if (colQtyInRs_tDBInput_15 < 22) {
							row16.gender = null;
						} else {

							row16.gender = routines.system.JDBCUtil.getString(rs_tDBInput_15, 22, false);
						}
						if (colQtyInRs_tDBInput_15 < 23) {
							row16.racket_cover = null;
						} else {

							row16.racket_cover = routines.system.JDBCUtil.getString(rs_tDBInput_15, 23, false);
						}
						if (colQtyInRs_tDBInput_15 < 24) {
							row16.created_date = null;
						} else {

							if (rs_tDBInput_15.getString(24) != null) {
								String dateString_tDBInput_15 = rs_tDBInput_15.getString(24);
								if (!("0000-00-00").equals(dateString_tDBInput_15)
										&& !("0000-00-00 00:00:00").equals(dateString_tDBInput_15)) {
									row16.created_date = rs_tDBInput_15.getTimestamp(24);
								} else {
									row16.created_date = (java.util.Date) year0_tDBInput_15.clone();
								}
							} else {
								row16.created_date = null;
							}
						}

						/**
						 * [tDBInput_15 begin ] stop
						 */

						/**
						 * [tDBInput_15 main ] start
						 */

						currentComponent = "tDBInput_15";

						tos_count_tDBInput_15++;

						/**
						 * [tDBInput_15 main ] stop
						 */

						/**
						 * [tDBInput_15 process_data_begin ] start
						 */

						currentComponent = "tDBInput_15";

						/**
						 * [tDBInput_15 process_data_begin ] stop
						 */

						/**
						 * [tAdvancedHash_row16 main ] start
						 */

						currentComponent = "tAdvancedHash_row16";

						if (execStat) {
							runStat.updateStatOnConnection(iterateId, 1, 1

									, "row16"

							);
						}

						row16Struct row16_HashRow = new row16Struct();

						row16_HashRow.id = row16.id;

						row16_HashRow.title = row16.title;

						row16_HashRow.handle = row16.handle;

						row16_HashRow.vendor = row16.vendor;

						row16_HashRow.product_type = row16.product_type;

						row16_HashRow.tags = row16.tags;

						row16_HashRow.created_at = row16.created_at;

						row16_HashRow.price = row16.price;

						row16_HashRow.sku = row16.sku;

						row16_HashRow.image = row16.image;

						row16_HashRow.weight = row16.weight;

						row16_HashRow.shape = row16.shape;

						row16_HashRow.foam = row16.foam;

						row16_HashRow.collection = row16.collection;

						row16_HashRow.game_level = row16.game_level;

						row16_HashRow.frame = row16.frame;

						row16_HashRow.surface = row16.surface;

						row16_HashRow.professional_player = row16.professional_player;

						row16_HashRow.color = row16.color;

						row16_HashRow.racket_type = row16.racket_type;

						row16_HashRow.balance = row16.balance;

						row16_HashRow.gender = row16.gender;

						row16_HashRow.racket_cover = row16.racket_cover;

						row16_HashRow.created_date = row16.created_date;

						tHash_Lookup_row16.put(row16_HashRow);

						tos_count_tAdvancedHash_row16++;

						/**
						 * [tAdvancedHash_row16 main ] stop
						 */

						/**
						 * [tAdvancedHash_row16 process_data_begin ] start
						 */

						currentComponent = "tAdvancedHash_row16";

						/**
						 * [tAdvancedHash_row16 process_data_begin ] stop
						 */

						/**
						 * [tAdvancedHash_row16 process_data_end ] start
						 */

						currentComponent = "tAdvancedHash_row16";

						/**
						 * [tAdvancedHash_row16 process_data_end ] stop
						 */

						/**
						 * [tDBInput_15 process_data_end ] start
						 */

						currentComponent = "tDBInput_15";

						/**
						 * [tDBInput_15 process_data_end ] stop
						 */

						/**
						 * [tDBInput_15 end ] start
						 */

						currentComponent = "tDBInput_15";

					}
				} finally {
					if (rs_tDBInput_15 != null) {
						rs_tDBInput_15.close();
					}
					if (stmt_tDBInput_15 != null) {
						stmt_tDBInput_15.close();
					}
					if (conn_tDBInput_15 != null && !conn_tDBInput_15.isClosed()) {

						conn_tDBInput_15.close();

						if ("com.mysql.cj.jdbc.Driver".equals((String) globalMap.get("driverClass_"))
								&& routines.system.BundleUtils.inOSGi()) {
							Class.forName("com.mysql.cj.jdbc.AbandonedConnectionCleanupThread")
									.getMethod("checkedShutdown").invoke(null, (Object[]) null);
						}

					}

				}

				globalMap.put("tDBInput_15_NB_LINE", nb_line_tDBInput_15);

				ok_Hash.put("tDBInput_15", true);
				end_Hash.put("tDBInput_15", System.currentTimeMillis());

				/**
				 * [tDBInput_15 end ] stop
				 */

				/**
				 * [tAdvancedHash_row16 end ] start
				 */

				currentComponent = "tAdvancedHash_row16";

				tHash_Lookup_row16.endPut();

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row16");
				}

				ok_Hash.put("tAdvancedHash_row16", true);
				end_Hash.put("tAdvancedHash_row16", System.currentTimeMillis());

				/**
				 * [tAdvancedHash_row16 end ] stop
				 */

			} // end the resume

		} catch (java.lang.Exception e) {

			TalendException te = new TalendException(e, currentComponent, globalMap);

			throw te;
		} catch (java.lang.Error error) {

			runStat.stopThreadStat();

			throw error;
		} finally {

			try {

				/**
				 * [tDBInput_15 finally ] start
				 */

				currentComponent = "tDBInput_15";

				/**
				 * [tDBInput_15 finally ] stop
				 */

				/**
				 * [tAdvancedHash_row16 finally ] start
				 */

				currentComponent = "tAdvancedHash_row16";

				/**
				 * [tAdvancedHash_row16 finally ] stop
				 */

			} catch (java.lang.Exception e) {
				// ignore
			} catch (java.lang.Error error) {
				// ignore
			}
			resourceMap = null;
		}

		globalMap.put("tDBInput_15_SUBPROCESS_STATE", 1);
	}

	public static class row27Struct implements routines.system.IPersistableComparableLookupRow<row27Struct> {
		final static byte[] commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		static byte[] commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		protected static final int DEFAULT_HASHCODE = 1;
		protected static final int PRIME = 31;
		protected int hashCode = DEFAULT_HASHCODE;
		public boolean hashCodeDirty = true;

		public String loopKey;

		public int id_cost;

		public int getId_cost() {
			return this.id_cost;
		}

		public String category;

		public String getCategory() {
			return this.category;
		}

		public BigDecimal prize_money_min;

		public BigDecimal getPrize_money_min() {
			return this.prize_money_min;
		}

		public BigDecimal prize_money_max;

		public BigDecimal getPrize_money_max() {
			return this.prize_money_max;
		}

		public BigDecimal real_cost_min;

		public BigDecimal getReal_cost_min() {
			return this.real_cost_min;
		}

		public BigDecimal real_cost_max;

		public BigDecimal getReal_cost_max() {
			return this.real_cost_max;
		}

		public String source_prize;

		public String getSource_prize() {
			return this.source_prize;
		}

		public String source_cost;

		public String getSource_cost() {
			return this.source_cost;
		}

		@Override
		public int hashCode() {
			if (this.hashCodeDirty) {
				final int prime = PRIME;
				int result = DEFAULT_HASHCODE;

				result = prime * result + (int) this.id_cost;

				this.hashCode = result;
				this.hashCodeDirty = false;
			}
			return this.hashCode;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			final row27Struct other = (row27Struct) obj;

			if (this.id_cost != other.id_cost)
				return false;

			return true;
		}

		public void copyDataTo(row27Struct other) {

			other.id_cost = this.id_cost;
			other.category = this.category;
			other.prize_money_min = this.prize_money_min;
			other.prize_money_max = this.prize_money_max;
			other.real_cost_min = this.real_cost_min;
			other.real_cost_max = this.real_cost_max;
			other.source_prize = this.source_prize;
			other.source_cost = this.source_cost;

		}

		public void copyKeysDataTo(row27Struct other) {

			other.id_cost = this.id_cost;

		}

		private String readString(DataInputStream dis, ObjectInputStream ois) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				byte[] byteArray = new byte[length];
				dis.read(byteArray);
				strReturn = new String(byteArray, utf8Charset);
			}
			return strReturn;
		}

		private String readString(DataInputStream dis, org.jboss.marshalling.Unmarshaller unmarshaller)
				throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				byte[] byteArray = new byte[length];
				unmarshaller.read(byteArray);
				strReturn = new String(byteArray, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, DataOutputStream dos, org.jboss.marshalling.Marshaller marshaller)
				throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private void writeString(String str, DataOutputStream dos, ObjectOutputStream oos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		public void readKeysData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.id_cost = dis.readInt();

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readKeysData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.id_cost = dis.readInt();

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeKeysData(ObjectOutputStream dos) {
			try {

				// int

				dos.writeInt(this.id_cost);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeKeysData(org.jboss.marshalling.Marshaller dos) {
			try {

				// int

				dos.writeInt(this.id_cost);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		/**
		 * Fill Values data by reading ObjectInputStream.
		 */
		public void readValuesData(DataInputStream dis, ObjectInputStream ois) {
			try {

				int length = 0;

				this.category = readString(dis, ois);

				this.prize_money_min = (BigDecimal) ois.readObject();

				this.prize_money_max = (BigDecimal) ois.readObject();

				this.real_cost_min = (BigDecimal) ois.readObject();

				this.real_cost_max = (BigDecimal) ois.readObject();

				this.source_prize = readString(dis, ois);

				this.source_cost = readString(dis, ois);

			} catch (IOException e) {
				throw new RuntimeException(e);

			} catch (ClassNotFoundException eCNFE) {
				throw new RuntimeException(eCNFE);

			}

		}

		public void readValuesData(DataInputStream dis, org.jboss.marshalling.Unmarshaller objectIn) {
			try {
				int length = 0;

				this.category = readString(dis, objectIn);

				this.prize_money_min = (BigDecimal) objectIn.readObject();

				this.prize_money_max = (BigDecimal) objectIn.readObject();

				this.real_cost_min = (BigDecimal) objectIn.readObject();

				this.real_cost_max = (BigDecimal) objectIn.readObject();

				this.source_prize = readString(dis, objectIn);

				this.source_cost = readString(dis, objectIn);

			} catch (IOException e) {
				throw new RuntimeException(e);

			} catch (ClassNotFoundException eCNFE) {
				throw new RuntimeException(eCNFE);

			}

		}

		/**
		 * Return a byte array which represents Values data.
		 */
		public void writeValuesData(DataOutputStream dos, ObjectOutputStream oos) {
			try {

				writeString(this.category, dos, oos);

				oos.writeObject(this.prize_money_min);

				oos.writeObject(this.prize_money_max);

				oos.writeObject(this.real_cost_min);

				oos.writeObject(this.real_cost_max);

				writeString(this.source_prize, dos, oos);

				writeString(this.source_cost, dos, oos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeValuesData(DataOutputStream dos, org.jboss.marshalling.Marshaller objectOut) {
			try {

				writeString(this.category, dos, objectOut);

				objectOut.writeObject(this.prize_money_min);

				objectOut.writeObject(this.prize_money_max);

				objectOut.writeObject(this.real_cost_min);

				objectOut.writeObject(this.real_cost_max);

				writeString(this.source_prize, dos, objectOut);

				writeString(this.source_cost, dos, objectOut);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}

		public boolean supportMarshaller() {
			return true;
		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("id_cost=" + String.valueOf(id_cost));
			sb.append(",category=" + category);
			sb.append(",prize_money_min=" + String.valueOf(prize_money_min));
			sb.append(",prize_money_max=" + String.valueOf(prize_money_max));
			sb.append(",real_cost_min=" + String.valueOf(real_cost_min));
			sb.append(",real_cost_max=" + String.valueOf(real_cost_max));
			sb.append(",source_prize=" + source_prize);
			sb.append(",source_cost=" + source_cost);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row27Struct other) {

			int returnValue = -1;

			returnValue = checkNullsAndCompare(this.id_cost, other.id_cost);
			if (returnValue != 0) {
				return returnValue;
			}

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public void tDBInput_16Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tDBInput_16_SUBPROCESS_STATE", 0);

		final boolean execStat = this.execStat;

		String iterateId = "";

		String currentComponent = "";
		java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

		try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { // start the resume
				globalResumeTicket = true;

				row27Struct row27 = new row27Struct();

				/**
				 * [tAdvancedHash_row27 begin ] start
				 */

				ok_Hash.put("tAdvancedHash_row27", false);
				start_Hash.put("tAdvancedHash_row27", System.currentTimeMillis());

				currentComponent = "tAdvancedHash_row27";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row27");
				}

				int tos_count_tAdvancedHash_row27 = 0;

				// connection name:row27
				// source node:tDBInput_16 - inputs:(after_tDBInput_9) outputs:(row27,row27) |
				// target node:tAdvancedHash_row27 - inputs:(row27) outputs:()
				// linked node: tMap_2 -
				// inputs:(row21,row18,row9,row23,row22,row26,row19,row24,row6,row25,row20,row12,row16,row27,row30)
				// outputs:(out3)

				org.talend.designer.components.lookup.common.ICommonLookup.MATCHING_MODE matchingModeEnum_row27 = org.talend.designer.components.lookup.common.ICommonLookup.MATCHING_MODE.UNIQUE_MATCH;

				org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row27Struct> tHash_Lookup_row27 = org.talend.designer.components.lookup.memory.AdvancedMemoryLookup
						.<row27Struct>getLookup(matchingModeEnum_row27);

				globalMap.put("tHash_Lookup_row27", tHash_Lookup_row27);

				/**
				 * [tAdvancedHash_row27 begin ] stop
				 */

				/**
				 * [tDBInput_16 begin ] start
				 */

				ok_Hash.put("tDBInput_16", false);
				start_Hash.put("tDBInput_16", System.currentTimeMillis());

				currentComponent = "tDBInput_16";

				int tos_count_tDBInput_16 = 0;

				java.util.Calendar calendar_tDBInput_16 = java.util.Calendar.getInstance();
				calendar_tDBInput_16.set(0, 0, 0, 0, 0, 0);
				java.util.Date year0_tDBInput_16 = calendar_tDBInput_16.getTime();
				int nb_line_tDBInput_16 = 0;
				java.sql.Connection conn_tDBInput_16 = null;
				String driverClass_tDBInput_16 = "com.mysql.cj.jdbc.Driver";
				java.lang.Class jdbcclazz_tDBInput_16 = java.lang.Class.forName(driverClass_tDBInput_16);
				String dbUser_tDBInput_16 = "root";

				final String decryptedPassword_tDBInput_16 = routines.system.PasswordEncryptUtil
						.decryptPassword("enc:routine.encryption.key.v1:Zgw4NysHMWxEOgg77w2/A9gMKMMa2+UOmDBsbQ==");

				String dbPwd_tDBInput_16 = decryptedPassword_tDBInput_16;

				String properties_tDBInput_16 = "noDatetimeStringSync=true&enabledTLSProtocols=TLSv1.2,TLSv1.1,TLSv1";
				if (properties_tDBInput_16 == null || properties_tDBInput_16.trim().length() == 0) {
					properties_tDBInput_16 = "";
				}
				String url_tDBInput_16 = "jdbc:mysql://" + "localhost" + ":" + "4306" + "/" + "DB_PADEL" + "?"
						+ properties_tDBInput_16;

				conn_tDBInput_16 = java.sql.DriverManager.getConnection(url_tDBInput_16, dbUser_tDBInput_16,
						dbPwd_tDBInput_16);

				java.sql.Statement stmt_tDBInput_16 = conn_tDBInput_16.createStatement();

				String dbquery_tDBInput_16 = "SELECT \n  `tournament_cost`.`id_cost`, \n  `tournament_cost`.`category`, \n  `tournament_cost`.`prize_money_min`, \n  `tou"
						+ "rnament_cost`.`prize_money_max`, \n  `tournament_cost`.`real_cost_min`, \n  `tournament_cost`.`real_cost_max`, \n  `tournam"
						+ "ent_cost`.`source_prize`, \n  `tournament_cost`.`source_cost`\nFROM `tournament_cost`";

				globalMap.put("tDBInput_16_QUERY", dbquery_tDBInput_16);
				java.sql.ResultSet rs_tDBInput_16 = null;

				try {
					rs_tDBInput_16 = stmt_tDBInput_16.executeQuery(dbquery_tDBInput_16);
					java.sql.ResultSetMetaData rsmd_tDBInput_16 = rs_tDBInput_16.getMetaData();
					int colQtyInRs_tDBInput_16 = rsmd_tDBInput_16.getColumnCount();

					String tmpContent_tDBInput_16 = null;

					while (rs_tDBInput_16.next()) {
						nb_line_tDBInput_16++;

						if (colQtyInRs_tDBInput_16 < 1) {
							row27.id_cost = 0;
						} else {

							row27.id_cost = rs_tDBInput_16.getInt(1);
							if (rs_tDBInput_16.wasNull()) {
								throw new RuntimeException("Null value in non-Nullable column");
							}
						}
						if (colQtyInRs_tDBInput_16 < 2) {
							row27.category = null;
						} else {

							row27.category = routines.system.JDBCUtil.getString(rs_tDBInput_16, 2, false);
						}
						if (colQtyInRs_tDBInput_16 < 3) {
							row27.prize_money_min = null;
						} else {

							row27.prize_money_min = rs_tDBInput_16.getBigDecimal(3);
							if (rs_tDBInput_16.wasNull()) {
								row27.prize_money_min = null;
							}
						}
						if (colQtyInRs_tDBInput_16 < 4) {
							row27.prize_money_max = null;
						} else {

							row27.prize_money_max = rs_tDBInput_16.getBigDecimal(4);
							if (rs_tDBInput_16.wasNull()) {
								row27.prize_money_max = null;
							}
						}
						if (colQtyInRs_tDBInput_16 < 5) {
							row27.real_cost_min = null;
						} else {

							row27.real_cost_min = rs_tDBInput_16.getBigDecimal(5);
							if (rs_tDBInput_16.wasNull()) {
								row27.real_cost_min = null;
							}
						}
						if (colQtyInRs_tDBInput_16 < 6) {
							row27.real_cost_max = null;
						} else {

							row27.real_cost_max = rs_tDBInput_16.getBigDecimal(6);
							if (rs_tDBInput_16.wasNull()) {
								row27.real_cost_max = null;
							}
						}
						if (colQtyInRs_tDBInput_16 < 7) {
							row27.source_prize = null;
						} else {

							row27.source_prize = routines.system.JDBCUtil.getString(rs_tDBInput_16, 7, false);
						}
						if (colQtyInRs_tDBInput_16 < 8) {
							row27.source_cost = null;
						} else {

							row27.source_cost = routines.system.JDBCUtil.getString(rs_tDBInput_16, 8, false);
						}

						/**
						 * [tDBInput_16 begin ] stop
						 */

						/**
						 * [tDBInput_16 main ] start
						 */

						currentComponent = "tDBInput_16";

						tos_count_tDBInput_16++;

						/**
						 * [tDBInput_16 main ] stop
						 */

						/**
						 * [tDBInput_16 process_data_begin ] start
						 */

						currentComponent = "tDBInput_16";

						/**
						 * [tDBInput_16 process_data_begin ] stop
						 */

						/**
						 * [tAdvancedHash_row27 main ] start
						 */

						currentComponent = "tAdvancedHash_row27";

						if (execStat) {
							runStat.updateStatOnConnection(iterateId, 1, 1

									, "row27"

							);
						}

						row27Struct row27_HashRow = new row27Struct();

						row27_HashRow.id_cost = row27.id_cost;

						row27_HashRow.category = row27.category;

						row27_HashRow.prize_money_min = row27.prize_money_min;

						row27_HashRow.prize_money_max = row27.prize_money_max;

						row27_HashRow.real_cost_min = row27.real_cost_min;

						row27_HashRow.real_cost_max = row27.real_cost_max;

						row27_HashRow.source_prize = row27.source_prize;

						row27_HashRow.source_cost = row27.source_cost;

						tHash_Lookup_row27.put(row27_HashRow);

						tos_count_tAdvancedHash_row27++;

						/**
						 * [tAdvancedHash_row27 main ] stop
						 */

						/**
						 * [tAdvancedHash_row27 process_data_begin ] start
						 */

						currentComponent = "tAdvancedHash_row27";

						/**
						 * [tAdvancedHash_row27 process_data_begin ] stop
						 */

						/**
						 * [tAdvancedHash_row27 process_data_end ] start
						 */

						currentComponent = "tAdvancedHash_row27";

						/**
						 * [tAdvancedHash_row27 process_data_end ] stop
						 */

						/**
						 * [tDBInput_16 process_data_end ] start
						 */

						currentComponent = "tDBInput_16";

						/**
						 * [tDBInput_16 process_data_end ] stop
						 */

						/**
						 * [tDBInput_16 end ] start
						 */

						currentComponent = "tDBInput_16";

					}
				} finally {
					if (rs_tDBInput_16 != null) {
						rs_tDBInput_16.close();
					}
					if (stmt_tDBInput_16 != null) {
						stmt_tDBInput_16.close();
					}
					if (conn_tDBInput_16 != null && !conn_tDBInput_16.isClosed()) {

						conn_tDBInput_16.close();

						if ("com.mysql.cj.jdbc.Driver".equals((String) globalMap.get("driverClass_"))
								&& routines.system.BundleUtils.inOSGi()) {
							Class.forName("com.mysql.cj.jdbc.AbandonedConnectionCleanupThread")
									.getMethod("checkedShutdown").invoke(null, (Object[]) null);
						}

					}

				}

				globalMap.put("tDBInput_16_NB_LINE", nb_line_tDBInput_16);

				ok_Hash.put("tDBInput_16", true);
				end_Hash.put("tDBInput_16", System.currentTimeMillis());

				/**
				 * [tDBInput_16 end ] stop
				 */

				/**
				 * [tAdvancedHash_row27 end ] start
				 */

				currentComponent = "tAdvancedHash_row27";

				tHash_Lookup_row27.endPut();

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row27");
				}

				ok_Hash.put("tAdvancedHash_row27", true);
				end_Hash.put("tAdvancedHash_row27", System.currentTimeMillis());

				/**
				 * [tAdvancedHash_row27 end ] stop
				 */

			} // end the resume

		} catch (java.lang.Exception e) {

			TalendException te = new TalendException(e, currentComponent, globalMap);

			throw te;
		} catch (java.lang.Error error) {

			runStat.stopThreadStat();

			throw error;
		} finally {

			try {

				/**
				 * [tDBInput_16 finally ] start
				 */

				currentComponent = "tDBInput_16";

				/**
				 * [tDBInput_16 finally ] stop
				 */

				/**
				 * [tAdvancedHash_row27 finally ] start
				 */

				currentComponent = "tAdvancedHash_row27";

				/**
				 * [tAdvancedHash_row27 finally ] stop
				 */

			} catch (java.lang.Exception e) {
				// ignore
			} catch (java.lang.Error error) {
				// ignore
			}
			resourceMap = null;
		}

		globalMap.put("tDBInput_16_SUBPROCESS_STATE", 1);
	}

	public static class row30Struct implements routines.system.IPersistableComparableLookupRow<row30Struct> {
		final static byte[] commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		static byte[] commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		protected static final int DEFAULT_HASHCODE = 1;
		protected static final int PRIME = 31;
		protected int hashCode = DEFAULT_HASHCODE;
		public boolean hashCodeDirty = true;

		public String loopKey;

		public int id;

		public int getId() {
			return this.id;
		}

		public String Nom_du_tournoi;

		public String getNom_du_tournoi() {
			return this.Nom_du_tournoi;
		}

		public Integer Annee;

		public Integer getAnnee() {
			return this.Annee;
		}

		public Integer Nombre_de_spectateurs;

		public Integer getNombre_de_spectateurs() {
			return this.Nombre_de_spectateurs;
		}

		public Integer Classement_des_tournois_par_audience;

		public Integer getClassement_des_tournois_par_audience() {
			return this.Classement_des_tournois_par_audience;
		}

		public String tournament_name_normalized;

		public String getTournament_name_normalized() {
			return this.tournament_name_normalized;
		}

		@Override
		public int hashCode() {
			if (this.hashCodeDirty) {
				final int prime = PRIME;
				int result = DEFAULT_HASHCODE;

				result = prime * result
						+ ((this.tournament_name_normalized == null) ? 0 : this.tournament_name_normalized.hashCode());

				this.hashCode = result;
				this.hashCodeDirty = false;
			}
			return this.hashCode;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			final row30Struct other = (row30Struct) obj;

			if (this.tournament_name_normalized == null) {
				if (other.tournament_name_normalized != null)
					return false;

			} else if (!this.tournament_name_normalized.equals(other.tournament_name_normalized))

				return false;

			return true;
		}

		public void copyDataTo(row30Struct other) {

			other.id = this.id;
			other.Nom_du_tournoi = this.Nom_du_tournoi;
			other.Annee = this.Annee;
			other.Nombre_de_spectateurs = this.Nombre_de_spectateurs;
			other.Classement_des_tournois_par_audience = this.Classement_des_tournois_par_audience;
			other.tournament_name_normalized = this.tournament_name_normalized;

		}

		public void copyKeysDataTo(row30Struct other) {

			other.tournament_name_normalized = this.tournament_name_normalized;

		}

		private String readString(DataInputStream dis, ObjectInputStream ois) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				byte[] byteArray = new byte[length];
				dis.read(byteArray);
				strReturn = new String(byteArray, utf8Charset);
			}
			return strReturn;
		}

		private String readString(DataInputStream dis, org.jboss.marshalling.Unmarshaller unmarshaller)
				throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				byte[] byteArray = new byte[length];
				unmarshaller.read(byteArray);
				strReturn = new String(byteArray, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, DataOutputStream dos, org.jboss.marshalling.Marshaller marshaller)
				throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private void writeString(String str, DataOutputStream dos, ObjectOutputStream oos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private Integer readInteger(DataInputStream dis, ObjectInputStream ois) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(DataInputStream dis, org.jboss.marshalling.Unmarshaller unmarshaller)
				throws IOException {
			Integer intReturn;
			int length = 0;
			length = unmarshaller.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = unmarshaller.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, DataOutputStream dos, ObjectOutputStream oos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, DataOutputStream dos, org.jboss.marshalling.Marshaller marshaller)
				throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		public void readKeysData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.tournament_name_normalized = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readKeysData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.tournament_name_normalized = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeKeysData(ObjectOutputStream dos) {
			try {

				// String

				writeString(this.tournament_name_normalized, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeKeysData(org.jboss.marshalling.Marshaller dos) {
			try {

				// String

				writeString(this.tournament_name_normalized, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		/**
		 * Fill Values data by reading ObjectInputStream.
		 */
		public void readValuesData(DataInputStream dis, ObjectInputStream ois) {
			try {

				int length = 0;

				this.id = dis.readInt();

				this.Nom_du_tournoi = readString(dis, ois);

				this.Annee = readInteger(dis, ois);

				this.Nombre_de_spectateurs = readInteger(dis, ois);

				this.Classement_des_tournois_par_audience = readInteger(dis, ois);

			} catch (IOException e) {
				throw new RuntimeException(e);

			}

		}

		public void readValuesData(DataInputStream dis, org.jboss.marshalling.Unmarshaller objectIn) {
			try {
				int length = 0;

				this.id = objectIn.readInt();

				this.Nom_du_tournoi = readString(dis, objectIn);

				this.Annee = readInteger(dis, objectIn);

				this.Nombre_de_spectateurs = readInteger(dis, objectIn);

				this.Classement_des_tournois_par_audience = readInteger(dis, objectIn);

			} catch (IOException e) {
				throw new RuntimeException(e);

			}

		}

		/**
		 * Return a byte array which represents Values data.
		 */
		public void writeValuesData(DataOutputStream dos, ObjectOutputStream oos) {
			try {

				dos.writeInt(this.id);

				writeString(this.Nom_du_tournoi, dos, oos);

				writeInteger(this.Annee, dos, oos);

				writeInteger(this.Nombre_de_spectateurs, dos, oos);

				writeInteger(this.Classement_des_tournois_par_audience, dos, oos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeValuesData(DataOutputStream dos, org.jboss.marshalling.Marshaller objectOut) {
			try {

				objectOut.writeInt(this.id);

				writeString(this.Nom_du_tournoi, dos, objectOut);

				writeInteger(this.Annee, dos, objectOut);

				writeInteger(this.Nombre_de_spectateurs, dos, objectOut);

				writeInteger(this.Classement_des_tournois_par_audience, dos, objectOut);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}

		public boolean supportMarshaller() {
			return true;
		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("id=" + String.valueOf(id));
			sb.append(",Nom_du_tournoi=" + Nom_du_tournoi);
			sb.append(",Annee=" + String.valueOf(Annee));
			sb.append(",Nombre_de_spectateurs=" + String.valueOf(Nombre_de_spectateurs));
			sb.append(",Classement_des_tournois_par_audience=" + String.valueOf(Classement_des_tournois_par_audience));
			sb.append(",tournament_name_normalized=" + tournament_name_normalized);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row30Struct other) {

			int returnValue = -1;

			returnValue = checkNullsAndCompare(this.tournament_name_normalized, other.tournament_name_normalized);
			if (returnValue != 0) {
				return returnValue;
			}

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class row29Struct implements routines.system.IPersistableRow<row29Struct> {
		final static byte[] commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		static byte[] commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		protected static final int DEFAULT_HASHCODE = 1;
		protected static final int PRIME = 31;
		protected int hashCode = DEFAULT_HASHCODE;
		public boolean hashCodeDirty = true;

		public String loopKey;

		public int id;

		public int getId() {
			return this.id;
		}

		public String Nom_du_tournoi;

		public String getNom_du_tournoi() {
			return this.Nom_du_tournoi;
		}

		public Integer Annee;

		public Integer getAnnee() {
			return this.Annee;
		}

		public Integer Nombre_de_spectateurs;

		public Integer getNombre_de_spectateurs() {
			return this.Nombre_de_spectateurs;
		}

		public Integer Classement_des_tournois_par_audience;

		public Integer getClassement_des_tournois_par_audience() {
			return this.Classement_des_tournois_par_audience;
		}

		public String tournament_name_normalized;

		public String getTournament_name_normalized() {
			return this.tournament_name_normalized;
		}

		@Override
		public int hashCode() {
			if (this.hashCodeDirty) {
				final int prime = PRIME;
				int result = DEFAULT_HASHCODE;

				result = prime * result + (int) this.id;

				this.hashCode = result;
				this.hashCodeDirty = false;
			}
			return this.hashCode;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			final row29Struct other = (row29Struct) obj;

			if (this.id != other.id)
				return false;

			return true;
		}

		public void copyDataTo(row29Struct other) {

			other.id = this.id;
			other.Nom_du_tournoi = this.Nom_du_tournoi;
			other.Annee = this.Annee;
			other.Nombre_de_spectateurs = this.Nombre_de_spectateurs;
			other.Classement_des_tournois_par_audience = this.Classement_des_tournois_par_audience;
			other.tournament_name_normalized = this.tournament_name_normalized;

		}

		public void copyKeysDataTo(row29Struct other) {

			other.id = this.id;

		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private Integer readInteger(ObjectInputStream dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(org.jboss.marshalling.Unmarshaller dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, ObjectOutputStream dos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.id = dis.readInt();

					this.Nom_du_tournoi = readString(dis);

					this.Annee = readInteger(dis);

					this.Nombre_de_spectateurs = readInteger(dis);

					this.Classement_des_tournois_par_audience = readInteger(dis);

					this.tournament_name_normalized = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.id = dis.readInt();

					this.Nom_du_tournoi = readString(dis);

					this.Annee = readInteger(dis);

					this.Nombre_de_spectateurs = readInteger(dis);

					this.Classement_des_tournois_par_audience = readInteger(dis);

					this.tournament_name_normalized = readString(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// int

				dos.writeInt(this.id);

				// String

				writeString(this.Nom_du_tournoi, dos);

				// Integer

				writeInteger(this.Annee, dos);

				// Integer

				writeInteger(this.Nombre_de_spectateurs, dos);

				// Integer

				writeInteger(this.Classement_des_tournois_par_audience, dos);

				// String

				writeString(this.tournament_name_normalized, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// int

				dos.writeInt(this.id);

				// String

				writeString(this.Nom_du_tournoi, dos);

				// Integer

				writeInteger(this.Annee, dos);

				// Integer

				writeInteger(this.Nombre_de_spectateurs, dos);

				// Integer

				writeInteger(this.Classement_des_tournois_par_audience, dos);

				// String

				writeString(this.tournament_name_normalized, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("id=" + String.valueOf(id));
			sb.append(",Nom_du_tournoi=" + Nom_du_tournoi);
			sb.append(",Annee=" + String.valueOf(Annee));
			sb.append(",Nombre_de_spectateurs=" + String.valueOf(Nombre_de_spectateurs));
			sb.append(",Classement_des_tournois_par_audience=" + String.valueOf(Classement_des_tournois_par_audience));
			sb.append(",tournament_name_normalized=" + tournament_name_normalized);
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row29Struct other) {

			int returnValue = -1;

			returnValue = checkNullsAndCompare(this.id, other.id);
			if (returnValue != 0) {
				return returnValue;
			}

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public static class row28Struct implements routines.system.IPersistableRow<row28Struct> {
		final static byte[] commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		static byte[] commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[0];
		protected static final int DEFAULT_HASHCODE = 1;
		protected static final int PRIME = 31;
		protected int hashCode = DEFAULT_HASHCODE;
		public boolean hashCodeDirty = true;

		public String loopKey;

		public int id;

		public int getId() {
			return this.id;
		}

		public String Nom_du_tournoi;

		public String getNom_du_tournoi() {
			return this.Nom_du_tournoi;
		}

		public Integer Annee;

		public Integer getAnnee() {
			return this.Annee;
		}

		public Integer Nombre_de_spectateurs;

		public Integer getNombre_de_spectateurs() {
			return this.Nombre_de_spectateurs;
		}

		public Integer Classement_des_tournois_par_audience;

		public Integer getClassement_des_tournois_par_audience() {
			return this.Classement_des_tournois_par_audience;
		}

		@Override
		public int hashCode() {
			if (this.hashCodeDirty) {
				final int prime = PRIME;
				int result = DEFAULT_HASHCODE;

				result = prime * result + (int) this.id;

				this.hashCode = result;
				this.hashCodeDirty = false;
			}
			return this.hashCode;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			final row28Struct other = (row28Struct) obj;

			if (this.id != other.id)
				return false;

			return true;
		}

		public void copyDataTo(row28Struct other) {

			other.id = this.id;
			other.Nom_du_tournoi = this.Nom_du_tournoi;
			other.Annee = this.Annee;
			other.Nombre_de_spectateurs = this.Nombre_de_spectateurs;
			other.Classement_des_tournois_par_audience = this.Classement_des_tournois_par_audience;

		}

		public void copyKeysDataTo(row28Struct other) {

			other.id = this.id;

		}

		private String readString(ObjectInputStream dis) throws IOException {
			String strReturn = null;
			int length = 0;
			length = dis.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				dis.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private String readString(org.jboss.marshalling.Unmarshaller unmarshaller) throws IOException {
			String strReturn = null;
			int length = 0;
			length = unmarshaller.readInt();
			if (length == -1) {
				strReturn = null;
			} else {
				if (length > commonByteArray_PADEL_BI_Copy_of_Fact_performance.length) {
					if (length < 1024 && commonByteArray_PADEL_BI_Copy_of_Fact_performance.length == 0) {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[1024];
					} else {
						commonByteArray_PADEL_BI_Copy_of_Fact_performance = new byte[2 * length];
					}
				}
				unmarshaller.readFully(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length);
				strReturn = new String(commonByteArray_PADEL_BI_Copy_of_Fact_performance, 0, length, utf8Charset);
			}
			return strReturn;
		}

		private void writeString(String str, ObjectOutputStream dos) throws IOException {
			if (str == null) {
				dos.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				dos.writeInt(byteArray.length);
				dos.write(byteArray);
			}
		}

		private void writeString(String str, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (str == null) {
				marshaller.writeInt(-1);
			} else {
				byte[] byteArray = str.getBytes(utf8Charset);
				marshaller.writeInt(byteArray.length);
				marshaller.write(byteArray);
			}
		}

		private Integer readInteger(ObjectInputStream dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private Integer readInteger(org.jboss.marshalling.Unmarshaller dis) throws IOException {
			Integer intReturn;
			int length = 0;
			length = dis.readByte();
			if (length == -1) {
				intReturn = null;
			} else {
				intReturn = dis.readInt();
			}
			return intReturn;
		}

		private void writeInteger(Integer intNum, ObjectOutputStream dos) throws IOException {
			if (intNum == null) {
				dos.writeByte(-1);
			} else {
				dos.writeByte(0);
				dos.writeInt(intNum);
			}
		}

		private void writeInteger(Integer intNum, org.jboss.marshalling.Marshaller marshaller) throws IOException {
			if (intNum == null) {
				marshaller.writeByte(-1);
			} else {
				marshaller.writeByte(0);
				marshaller.writeInt(intNum);
			}
		}

		public void readData(ObjectInputStream dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.id = dis.readInt();

					this.Nom_du_tournoi = readString(dis);

					this.Annee = readInteger(dis);

					this.Nombre_de_spectateurs = readInteger(dis);

					this.Classement_des_tournois_par_audience = readInteger(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void readData(org.jboss.marshalling.Unmarshaller dis) {

			synchronized (commonByteArrayLock_PADEL_BI_Copy_of_Fact_performance) {

				try {

					int length = 0;

					this.id = dis.readInt();

					this.Nom_du_tournoi = readString(dis);

					this.Annee = readInteger(dis);

					this.Nombre_de_spectateurs = readInteger(dis);

					this.Classement_des_tournois_par_audience = readInteger(dis);

				} catch (IOException e) {
					throw new RuntimeException(e);

				}

			}

		}

		public void writeData(ObjectOutputStream dos) {
			try {

				// int

				dos.writeInt(this.id);

				// String

				writeString(this.Nom_du_tournoi, dos);

				// Integer

				writeInteger(this.Annee, dos);

				// Integer

				writeInteger(this.Nombre_de_spectateurs, dos);

				// Integer

				writeInteger(this.Classement_des_tournois_par_audience, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public void writeData(org.jboss.marshalling.Marshaller dos) {
			try {

				// int

				dos.writeInt(this.id);

				// String

				writeString(this.Nom_du_tournoi, dos);

				// Integer

				writeInteger(this.Annee, dos);

				// Integer

				writeInteger(this.Nombre_de_spectateurs, dos);

				// Integer

				writeInteger(this.Classement_des_tournois_par_audience, dos);

			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		public String toString() {

			StringBuilder sb = new StringBuilder();
			sb.append(super.toString());
			sb.append("[");
			sb.append("id=" + String.valueOf(id));
			sb.append(",Nom_du_tournoi=" + Nom_du_tournoi);
			sb.append(",Annee=" + String.valueOf(Annee));
			sb.append(",Nombre_de_spectateurs=" + String.valueOf(Nombre_de_spectateurs));
			sb.append(",Classement_des_tournois_par_audience=" + String.valueOf(Classement_des_tournois_par_audience));
			sb.append("]");

			return sb.toString();
		}

		/**
		 * Compare keys
		 */
		public int compareTo(row28Struct other) {

			int returnValue = -1;

			returnValue = checkNullsAndCompare(this.id, other.id);
			if (returnValue != 0) {
				return returnValue;
			}

			return returnValue;
		}

		private int checkNullsAndCompare(Object object1, Object object2) {
			int returnValue = 0;
			if (object1 instanceof Comparable && object2 instanceof Comparable) {
				returnValue = ((Comparable) object1).compareTo(object2);
			} else if (object1 != null && object2 != null) {
				returnValue = compareStrings(object1.toString(), object2.toString());
			} else if (object1 == null && object2 != null) {
				returnValue = 1;
			} else if (object1 != null && object2 == null) {
				returnValue = -1;
			} else {
				returnValue = 0;
			}

			return returnValue;
		}

		private int compareStrings(String string1, String string2) {
			return string1.compareTo(string2);
		}

	}

	public void tDBInput_17Process(final java.util.Map<String, Object> globalMap) throws TalendException {
		globalMap.put("tDBInput_17_SUBPROCESS_STATE", 0);

		final boolean execStat = this.execStat;

		String iterateId = "";

		String currentComponent = "";
		java.util.Map<String, Object> resourceMap = new java.util.HashMap<String, Object>();

		try {
			// TDI-39566 avoid throwing an useless Exception
			boolean resumeIt = true;
			if (globalResumeTicket == false && resumeEntryMethodName != null) {
				String currentMethodName = new java.lang.Exception().getStackTrace()[0].getMethodName();
				resumeIt = resumeEntryMethodName.equals(currentMethodName);
			}
			if (resumeIt || globalResumeTicket) { // start the resume
				globalResumeTicket = true;

				row28Struct row28 = new row28Struct();
				row29Struct row29 = new row29Struct();
				row29Struct row30 = row29;

				/**
				 * [tAdvancedHash_row30 begin ] start
				 */

				ok_Hash.put("tAdvancedHash_row30", false);
				start_Hash.put("tAdvancedHash_row30", System.currentTimeMillis());

				currentComponent = "tAdvancedHash_row30";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row30");
				}

				int tos_count_tAdvancedHash_row30 = 0;

				// connection name:row30
				// source node:tLogRow_2 - inputs:(row29) outputs:(row30,row30) | target
				// node:tAdvancedHash_row30 - inputs:(row30) outputs:()
				// linked node: tMap_2 -
				// inputs:(row21,row18,row9,row23,row22,row26,row19,row24,row6,row25,row20,row12,row16,row27,row30)
				// outputs:(out3)

				org.talend.designer.components.lookup.common.ICommonLookup.MATCHING_MODE matchingModeEnum_row30 = org.talend.designer.components.lookup.common.ICommonLookup.MATCHING_MODE.UNIQUE_MATCH;

				org.talend.designer.components.lookup.memory.AdvancedMemoryLookup<row30Struct> tHash_Lookup_row30 = org.talend.designer.components.lookup.memory.AdvancedMemoryLookup
						.<row30Struct>getLookup(matchingModeEnum_row30);

				globalMap.put("tHash_Lookup_row30", tHash_Lookup_row30);

				/**
				 * [tAdvancedHash_row30 begin ] stop
				 */

				/**
				 * [tLogRow_2 begin ] start
				 */

				ok_Hash.put("tLogRow_2", false);
				start_Hash.put("tLogRow_2", System.currentTimeMillis());

				currentComponent = "tLogRow_2";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row29");
				}

				int tos_count_tLogRow_2 = 0;

				///////////////////////

				class Util_tLogRow_2 {

					String[] des_top = { ".", ".", "-", "+" };

					String[] des_head = { "|=", "=|", "-", "+" };

					String[] des_bottom = { "'", "'", "-", "+" };

					String name = "";

					java.util.List<String[]> list = new java.util.ArrayList<String[]>();

					int[] colLengths = new int[6];

					public void addRow(String[] row) {

						for (int i = 0; i < 6; i++) {
							if (row[i] != null) {
								colLengths[i] = Math.max(colLengths[i], row[i].length());
							}
						}
						list.add(row);
					}

					public void setTableName(String name) {

						this.name = name;
					}

					public StringBuilder format() {

						StringBuilder sb = new StringBuilder();

						sb.append(print(des_top));

						int totals = 0;
						for (int i = 0; i < colLengths.length; i++) {
							totals = totals + colLengths[i];
						}

						// name
						sb.append("|");
						int k = 0;
						for (k = 0; k < (totals + 5 - name.length()) / 2; k++) {
							sb.append(' ');
						}
						sb.append(name);
						for (int i = 0; i < totals + 5 - name.length() - k; i++) {
							sb.append(' ');
						}
						sb.append("|\n");

						// head and rows
						sb.append(print(des_head));
						for (int i = 0; i < list.size(); i++) {

							String[] row = list.get(i);

							java.util.Formatter formatter = new java.util.Formatter(new StringBuilder());

							StringBuilder sbformat = new StringBuilder();
							sbformat.append("|%1$-");
							sbformat.append(colLengths[0]);
							sbformat.append("s");

							sbformat.append("|%2$-");
							sbformat.append(colLengths[1]);
							sbformat.append("s");

							sbformat.append("|%3$-");
							sbformat.append(colLengths[2]);
							sbformat.append("s");

							sbformat.append("|%4$-");
							sbformat.append(colLengths[3]);
							sbformat.append("s");

							sbformat.append("|%5$-");
							sbformat.append(colLengths[4]);
							sbformat.append("s");

							sbformat.append("|%6$-");
							sbformat.append(colLengths[5]);
							sbformat.append("s");

							sbformat.append("|\n");

							formatter.format(sbformat.toString(), (Object[]) row);

							sb.append(formatter.toString());
							if (i == 0)
								sb.append(print(des_head)); // print the head
						}

						// end
						sb.append(print(des_bottom));
						return sb;
					}

					private StringBuilder print(String[] fillChars) {
						StringBuilder sb = new StringBuilder();
						// first column
						sb.append(fillChars[0]);
						for (int i = 0; i < colLengths[0] - fillChars[0].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);

						for (int i = 0; i < colLengths[1] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[2] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[3] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);
						for (int i = 0; i < colLengths[4] - fillChars[3].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[3]);

						// last column
						for (int i = 0; i < colLengths[5] - fillChars[1].length() + 1; i++) {
							sb.append(fillChars[2]);
						}
						sb.append(fillChars[1]);
						sb.append("\n");
						return sb;
					}

					public boolean isTableEmpty() {
						if (list.size() > 1)
							return false;
						return true;
					}
				}
				Util_tLogRow_2 util_tLogRow_2 = new Util_tLogRow_2();
				util_tLogRow_2.setTableName("tLogRow_2");
				util_tLogRow_2.addRow(new String[] { "id", "Nom_du_tournoi", "Annee", "Nombre_de_spectateurs",
						"Classement_des_tournois_par_audience", "tournament_name_normalized", });
				StringBuilder strBuffer_tLogRow_2 = null;
				int nb_line_tLogRow_2 = 0;
///////////////////////    			

				/**
				 * [tLogRow_2 begin ] stop
				 */

				/**
				 * [tJavaRow_7 begin ] start
				 */

				ok_Hash.put("tJavaRow_7", false);
				start_Hash.put("tJavaRow_7", System.currentTimeMillis());

				currentComponent = "tJavaRow_7";

				if (execStat) {
					runStat.updateStatOnConnection(resourceMap, iterateId, 0, 0, "row28");
				}

				int tos_count_tJavaRow_7 = 0;

				int nb_line_tJavaRow_7 = 0;

				/**
				 * [tJavaRow_7 begin ] stop
				 */

				/**
				 * [tDBInput_17 begin ] start
				 */

				ok_Hash.put("tDBInput_17", false);
				start_Hash.put("tDBInput_17", System.currentTimeMillis());

				currentComponent = "tDBInput_17";

				int tos_count_tDBInput_17 = 0;

				java.util.Calendar calendar_tDBInput_17 = java.util.Calendar.getInstance();
				calendar_tDBInput_17.set(0, 0, 0, 0, 0, 0);
				java.util.Date year0_tDBInput_17 = calendar_tDBInput_17.getTime();
				int nb_line_tDBInput_17 = 0;
				java.sql.Connection conn_tDBInput_17 = null;
				String driverClass_tDBInput_17 = "com.mysql.cj.jdbc.Driver";
				java.lang.Class jdbcclazz_tDBInput_17 = java.lang.Class.forName(driverClass_tDBInput_17);
				String dbUser_tDBInput_17 = "root";

				final String decryptedPassword_tDBInput_17 = routines.system.PasswordEncryptUtil
						.decryptPassword("enc:routine.encryption.key.v1:Tuyiq5pbt+UrhFObZg/3XBK+oTvN9ybd3BlP1Q==");

				String dbPwd_tDBInput_17 = decryptedPassword_tDBInput_17;

				String properties_tDBInput_17 = "noDatetimeStringSync=true&enabledTLSProtocols=TLSv1.2,TLSv1.1,TLSv1";
				if (properties_tDBInput_17 == null || properties_tDBInput_17.trim().length() == 0) {
					properties_tDBInput_17 = "";
				}
				String url_tDBInput_17 = "jdbc:mysql://" + "localhost" + ":" + "4306" + "/" + "DB_PADEL" + "?"
						+ properties_tDBInput_17;

				conn_tDBInput_17 = java.sql.DriverManager.getConnection(url_tDBInput_17, dbUser_tDBInput_17,
						dbPwd_tDBInput_17);

				java.sql.Statement stmt_tDBInput_17 = conn_tDBInput_17.createStatement();

				String dbquery_tDBInput_17 = "SELECT \n  `tournament_audience`.`id`, \n  `tournament_audience`.`Nom_du_tournoi`, \n  `tournament_audience`.`Annee`, \n  `"
						+ "tournament_audience`.`Nombre_de_spectateurs`, \n  `tournament_audience`.`Classement_des_tournois_par_audience`\nFROM `tour"
						+ "nament_audience`";

				globalMap.put("tDBInput_17_QUERY", dbquery_tDBInput_17);
				java.sql.ResultSet rs_tDBInput_17 = null;

				try {
					rs_tDBInput_17 = stmt_tDBInput_17.executeQuery(dbquery_tDBInput_17);
					java.sql.ResultSetMetaData rsmd_tDBInput_17 = rs_tDBInput_17.getMetaData();
					int colQtyInRs_tDBInput_17 = rsmd_tDBInput_17.getColumnCount();

					String tmpContent_tDBInput_17 = null;

					while (rs_tDBInput_17.next()) {
						nb_line_tDBInput_17++;

						if (colQtyInRs_tDBInput_17 < 1) {
							row28.id = 0;
						} else {

							row28.id = rs_tDBInput_17.getInt(1);
							if (rs_tDBInput_17.wasNull()) {
								throw new RuntimeException("Null value in non-Nullable column");
							}
						}
						if (colQtyInRs_tDBInput_17 < 2) {
							row28.Nom_du_tournoi = null;
						} else {

							row28.Nom_du_tournoi = routines.system.JDBCUtil.getString(rs_tDBInput_17, 2, false);
						}
						if (colQtyInRs_tDBInput_17 < 3) {
							row28.Annee = null;
						} else {

							row28.Annee = rs_tDBInput_17.getInt(3);
							if (rs_tDBInput_17.wasNull()) {
								row28.Annee = null;
							}
						}
						if (colQtyInRs_tDBInput_17 < 4) {
							row28.Nombre_de_spectateurs = null;
						} else {

							row28.Nombre_de_spectateurs = rs_tDBInput_17.getInt(4);
							if (rs_tDBInput_17.wasNull()) {
								row28.Nombre_de_spectateurs = null;
							}
						}
						if (colQtyInRs_tDBInput_17 < 5) {
							row28.Classement_des_tournois_par_audience = null;
						} else {

							row28.Classement_des_tournois_par_audience = rs_tDBInput_17.getInt(5);
							if (rs_tDBInput_17.wasNull()) {
								row28.Classement_des_tournois_par_audience = null;
							}
						}

						/**
						 * [tDBInput_17 begin ] stop
						 */

						/**
						 * [tDBInput_17 main ] start
						 */

						currentComponent = "tDBInput_17";

						tos_count_tDBInput_17++;

						/**
						 * [tDBInput_17 main ] stop
						 */

						/**
						 * [tDBInput_17 process_data_begin ] start
						 */

						currentComponent = "tDBInput_17";

						/**
						 * [tDBInput_17 process_data_begin ] stop
						 */

						/**
						 * [tJavaRow_7 main ] start
						 */

						currentComponent = "tJavaRow_7";

						if (execStat) {
							runStat.updateStatOnConnection(iterateId, 1, 1

									, "row28"

							);
						}

						// --------- NORMALISATION DU NOM DU TOURNOI ---------
						String tournoi = row28.Nom_du_tournoi;

						if (tournoi != null && !tournoi.isEmpty()) {
							// Supprime les accents
							tournoi = java.text.Normalizer.normalize(tournoi, java.text.Normalizer.Form.NFD);
							tournoi = tournoi.replaceAll("\\p{InCombiningDiacriticalMarks}+", "");

							// Met en majuscules et supprime les espaces superflus
							tournoi = tournoi.toUpperCase().trim().replaceAll("\\s+", " ");
						} else {
							tournoi = null;
						}

// --------- OUTPUT ---------
						row29.id = row28.id;
						row29.Nom_du_tournoi = row28.Nom_du_tournoi; // version originale
						row29.tournament_name_normalized = tournoi; // version normalisée
						row29.Annee = row28.Annee;
						row29.Nombre_de_spectateurs = row28.Nombre_de_spectateurs;
						row29.Classement_des_tournois_par_audience = row28.Classement_des_tournois_par_audience;
						nb_line_tJavaRow_7++;

						tos_count_tJavaRow_7++;

						/**
						 * [tJavaRow_7 main ] stop
						 */

						/**
						 * [tJavaRow_7 process_data_begin ] start
						 */

						currentComponent = "tJavaRow_7";

						/**
						 * [tJavaRow_7 process_data_begin ] stop
						 */

						/**
						 * [tLogRow_2 main ] start
						 */

						currentComponent = "tLogRow_2";

						if (execStat) {
							runStat.updateStatOnConnection(iterateId, 1, 1

									, "row29"

							);
						}

///////////////////////		

						String[] row_tLogRow_2 = new String[6];

						row_tLogRow_2[0] = String.valueOf(row29.id);

						if (row29.Nom_du_tournoi != null) { //
							row_tLogRow_2[1] = String.valueOf(row29.Nom_du_tournoi);

						} //

						if (row29.Annee != null) { //
							row_tLogRow_2[2] = String.valueOf(row29.Annee);

						} //

						if (row29.Nombre_de_spectateurs != null) { //
							row_tLogRow_2[3] = String.valueOf(row29.Nombre_de_spectateurs);

						} //

						if (row29.Classement_des_tournois_par_audience != null) { //
							row_tLogRow_2[4] = String.valueOf(row29.Classement_des_tournois_par_audience);

						} //

						if (row29.tournament_name_normalized != null) { //
							row_tLogRow_2[5] = String.valueOf(row29.tournament_name_normalized);

						} //

						util_tLogRow_2.addRow(row_tLogRow_2);
						nb_line_tLogRow_2++;
//////

//////                    

///////////////////////    			

						row30 = row29;

						tos_count_tLogRow_2++;

						/**
						 * [tLogRow_2 main ] stop
						 */

						/**
						 * [tLogRow_2 process_data_begin ] start
						 */

						currentComponent = "tLogRow_2";

						/**
						 * [tLogRow_2 process_data_begin ] stop
						 */

						/**
						 * [tAdvancedHash_row30 main ] start
						 */

						currentComponent = "tAdvancedHash_row30";

						if (execStat) {
							runStat.updateStatOnConnection(iterateId, 1, 1

									, "row30"

							);
						}

						row30Struct row30_HashRow = new row30Struct();

						row30_HashRow.id = row30.id;

						row30_HashRow.Nom_du_tournoi = row30.Nom_du_tournoi;

						row30_HashRow.Annee = row30.Annee;

						row30_HashRow.Nombre_de_spectateurs = row30.Nombre_de_spectateurs;

						row30_HashRow.Classement_des_tournois_par_audience = row30.Classement_des_tournois_par_audience;

						row30_HashRow.tournament_name_normalized = row30.tournament_name_normalized;

						tHash_Lookup_row30.put(row30_HashRow);

						tos_count_tAdvancedHash_row30++;

						/**
						 * [tAdvancedHash_row30 main ] stop
						 */

						/**
						 * [tAdvancedHash_row30 process_data_begin ] start
						 */

						currentComponent = "tAdvancedHash_row30";

						/**
						 * [tAdvancedHash_row30 process_data_begin ] stop
						 */

						/**
						 * [tAdvancedHash_row30 process_data_end ] start
						 */

						currentComponent = "tAdvancedHash_row30";

						/**
						 * [tAdvancedHash_row30 process_data_end ] stop
						 */

						/**
						 * [tLogRow_2 process_data_end ] start
						 */

						currentComponent = "tLogRow_2";

						/**
						 * [tLogRow_2 process_data_end ] stop
						 */

						/**
						 * [tJavaRow_7 process_data_end ] start
						 */

						currentComponent = "tJavaRow_7";

						/**
						 * [tJavaRow_7 process_data_end ] stop
						 */

						/**
						 * [tDBInput_17 process_data_end ] start
						 */

						currentComponent = "tDBInput_17";

						/**
						 * [tDBInput_17 process_data_end ] stop
						 */

						/**
						 * [tDBInput_17 end ] start
						 */

						currentComponent = "tDBInput_17";

					}
				} finally {
					if (rs_tDBInput_17 != null) {
						rs_tDBInput_17.close();
					}
					if (stmt_tDBInput_17 != null) {
						stmt_tDBInput_17.close();
					}
					if (conn_tDBInput_17 != null && !conn_tDBInput_17.isClosed()) {

						conn_tDBInput_17.close();

						if ("com.mysql.cj.jdbc.Driver".equals((String) globalMap.get("driverClass_"))
								&& routines.system.BundleUtils.inOSGi()) {
							Class.forName("com.mysql.cj.jdbc.AbandonedConnectionCleanupThread")
									.getMethod("checkedShutdown").invoke(null, (Object[]) null);
						}

					}

				}

				globalMap.put("tDBInput_17_NB_LINE", nb_line_tDBInput_17);

				ok_Hash.put("tDBInput_17", true);
				end_Hash.put("tDBInput_17", System.currentTimeMillis());

				/**
				 * [tDBInput_17 end ] stop
				 */

				/**
				 * [tJavaRow_7 end ] start
				 */

				currentComponent = "tJavaRow_7";

				globalMap.put("tJavaRow_7_NB_LINE", nb_line_tJavaRow_7);
				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row28");
				}

				ok_Hash.put("tJavaRow_7", true);
				end_Hash.put("tJavaRow_7", System.currentTimeMillis());

				/**
				 * [tJavaRow_7 end ] stop
				 */

				/**
				 * [tLogRow_2 end ] start
				 */

				currentComponent = "tLogRow_2";

//////

				java.io.PrintStream consoleOut_tLogRow_2 = null;
				if (globalMap.get("tLogRow_CONSOLE") != null) {
					consoleOut_tLogRow_2 = (java.io.PrintStream) globalMap.get("tLogRow_CONSOLE");
				} else {
					consoleOut_tLogRow_2 = new java.io.PrintStream(new java.io.BufferedOutputStream(System.out));
					globalMap.put("tLogRow_CONSOLE", consoleOut_tLogRow_2);
				}

				consoleOut_tLogRow_2.println(util_tLogRow_2.format().toString());
				consoleOut_tLogRow_2.flush();
//////
				globalMap.put("tLogRow_2_NB_LINE", nb_line_tLogRow_2);

///////////////////////    			

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row29");
				}

				ok_Hash.put("tLogRow_2", true);
				end_Hash.put("tLogRow_2", System.currentTimeMillis());

				/**
				 * [tLogRow_2 end ] stop
				 */

				/**
				 * [tAdvancedHash_row30 end ] start
				 */

				currentComponent = "tAdvancedHash_row30";

				tHash_Lookup_row30.endPut();

				if (execStat) {
					runStat.updateStat(resourceMap, iterateId, 2, 0, "row30");
				}

				ok_Hash.put("tAdvancedHash_row30", true);
				end_Hash.put("tAdvancedHash_row30", System.currentTimeMillis());

				/**
				 * [tAdvancedHash_row30 end ] stop
				 */

			} // end the resume

		} catch (java.lang.Exception e) {

			TalendException te = new TalendException(e, currentComponent, globalMap);

			throw te;
		} catch (java.lang.Error error) {

			runStat.stopThreadStat();

			throw error;
		} finally {

			try {

				/**
				 * [tDBInput_17 finally ] start
				 */

				currentComponent = "tDBInput_17";

				/**
				 * [tDBInput_17 finally ] stop
				 */

				/**
				 * [tJavaRow_7 finally ] start
				 */

				currentComponent = "tJavaRow_7";

				/**
				 * [tJavaRow_7 finally ] stop
				 */

				/**
				 * [tLogRow_2 finally ] start
				 */

				currentComponent = "tLogRow_2";

				/**
				 * [tLogRow_2 finally ] stop
				 */

				/**
				 * [tAdvancedHash_row30 finally ] start
				 */

				currentComponent = "tAdvancedHash_row30";

				/**
				 * [tAdvancedHash_row30 finally ] stop
				 */

			} catch (java.lang.Exception e) {
				// ignore
			} catch (java.lang.Error error) {
				// ignore
			}
			resourceMap = null;
		}

		globalMap.put("tDBInput_17_SUBPROCESS_STATE", 1);
	}

	public String resuming_logs_dir_path = null;
	public String resuming_checkpoint_path = null;
	public String parent_part_launcher = null;
	private String resumeEntryMethodName = null;
	private boolean globalResumeTicket = false;

	public boolean watch = false;
	// portStats is null, it means don't execute the statistics
	public Integer portStats = null;
	public int portTraces = 4334;
	public String clientHost;
	public String defaultClientHost = "localhost";
	public String contextStr = "Default";
	public boolean isDefaultContext = true;
	public String pid = "0";
	public String rootPid = null;
	public String fatherPid = null;
	public String fatherNode = null;
	public long startTime = 0;
	public boolean isChildJob = false;
	public String log4jLevel = "";

	private boolean enableLogStash;

	private boolean execStat = true;

	private ThreadLocal<java.util.Map<String, String>> threadLocal = new ThreadLocal<java.util.Map<String, String>>() {
		protected java.util.Map<String, String> initialValue() {
			java.util.Map<String, String> threadRunResultMap = new java.util.HashMap<String, String>();
			threadRunResultMap.put("errorCode", null);
			threadRunResultMap.put("status", "");
			return threadRunResultMap;
		};
	};

	protected PropertiesWithType context_param = new PropertiesWithType();
	public java.util.Map<String, Object> parentContextMap = new java.util.HashMap<String, Object>();

	public String status = "";

	public static void main(String[] args) {
		final Copy_of_Fact_performance Copy_of_Fact_performanceClass = new Copy_of_Fact_performance();

		int exitCode = Copy_of_Fact_performanceClass.runJobInTOS(args);

		System.exit(exitCode);
	}

	public String[][] runJob(String[] args) {

		int exitCode = runJobInTOS(args);
		String[][] bufferValue = new String[][] { { Integer.toString(exitCode) } };

		return bufferValue;
	}

	public boolean hastBufferOutputComponent() {
		boolean hastBufferOutput = false;

		return hastBufferOutput;
	}

	public int runJobInTOS(String[] args) {
		// reset status
		status = "";

		String lastStr = "";
		for (String arg : args) {
			if (arg.equalsIgnoreCase("--context_param")) {
				lastStr = arg;
			} else if (lastStr.equals("")) {
				evalParam(arg);
			} else {
				evalParam(lastStr + " " + arg);
				lastStr = "";
			}
		}
		enableLogStash = "true".equalsIgnoreCase(System.getProperty("audit.enabled"));

		if (clientHost == null) {
			clientHost = defaultClientHost;
		}

		if (pid == null || "0".equals(pid)) {
			pid = TalendString.getAsciiRandomString(6);
		}

		if (rootPid == null) {
			rootPid = pid;
		}
		if (fatherPid == null) {
			fatherPid = pid;
		} else {
			isChildJob = true;
		}

		if (portStats != null) {
			// portStats = -1; //for testing
			if (portStats < 0 || portStats > 65535) {
				// issue:10869, the portStats is invalid, so this client socket can't open
				System.err.println("The statistics socket port " + portStats + " is invalid.");
				execStat = false;
			}
		} else {
			execStat = false;
		}
		boolean inOSGi = routines.system.BundleUtils.inOSGi();

		if (inOSGi) {
			java.util.Dictionary<String, Object> jobProperties = routines.system.BundleUtils.getJobProperties(jobName);

			if (jobProperties != null && jobProperties.get("context") != null) {
				contextStr = (String) jobProperties.get("context");
			}
		}

		try {
			// call job/subjob with an existing context, like: --context=production. if
			// without this parameter, there will use the default context instead.
			java.io.InputStream inContext = Copy_of_Fact_performance.class.getClassLoader().getResourceAsStream(
					"padel_bi/copy_of_fact_performance_0_1/contexts/" + contextStr + ".properties");
			if (inContext == null) {
				inContext = Copy_of_Fact_performance.class.getClassLoader()
						.getResourceAsStream("config/contexts/" + contextStr + ".properties");
			}
			if (inContext != null) {
				try {
					// defaultProps is in order to keep the original context value
					if (context != null && context.isEmpty()) {
						defaultProps.load(inContext);
						context = new ContextProperties(defaultProps);
					}
				} finally {
					inContext.close();
				}
			} else if (!isDefaultContext) {
				// print info and job continue to run, for case: context_param is not empty.
				System.err.println("Could not find the context " + contextStr);
			}

			if (!context_param.isEmpty()) {
				context.putAll(context_param);
				// set types for params from parentJobs
				for (Object key : context_param.keySet()) {
					String context_key = key.toString();
					String context_type = context_param.getContextType(context_key);
					context.setContextType(context_key, context_type);

				}
			}
			class ContextProcessing {
				private void processContext_0() {
				}

				public void processAllContext() {
					processContext_0();
				}
			}

			new ContextProcessing().processAllContext();
		} catch (java.io.IOException ie) {
			System.err.println("Could not load context " + contextStr);
			ie.printStackTrace();
		}

		// get context value from parent directly
		if (parentContextMap != null && !parentContextMap.isEmpty()) {
		}

		// Resume: init the resumeUtil
		resumeEntryMethodName = ResumeUtil.getResumeEntryMethodName(resuming_checkpoint_path);
		resumeUtil = new ResumeUtil(resuming_logs_dir_path, isChildJob, rootPid);
		resumeUtil.initCommonInfo(pid, rootPid, fatherPid, projectName, jobName, contextStr, jobVersion);

		List<String> parametersToEncrypt = new java.util.ArrayList<String>();
		// Resume: jobStart
		resumeUtil.addLog("JOB_STARTED", "JOB:" + jobName, parent_part_launcher, Thread.currentThread().getId() + "",
				"", "", "", "", resumeUtil.convertToJsonText(context, parametersToEncrypt));

		if (execStat) {
			try {
				runStat.openSocket(!isChildJob);
				runStat.setAllPID(rootPid, fatherPid, pid, jobName);
				runStat.startThreadStat(clientHost, portStats);
				runStat.updateStatOnJob(RunStat.JOBSTART, fatherNode);
			} catch (java.io.IOException ioException) {
				ioException.printStackTrace();
			}
		}

		java.util.concurrent.ConcurrentHashMap<Object, Object> concurrentHashMap = new java.util.concurrent.ConcurrentHashMap<Object, Object>();
		globalMap.put("concurrentHashMap", concurrentHashMap);

		long startUsedMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
		long endUsedMemory = 0;
		long end = 0;

		startTime = System.currentTimeMillis();

		this.globalResumeTicket = true;// to run tPreJob

		this.globalResumeTicket = false;// to run others jobs

		try {
			errorCode = null;
			tDBInput_9Process(globalMap);
			if (!"failure".equals(status)) {
				status = "end";
			}
		} catch (TalendException e_tDBInput_9) {
			globalMap.put("tDBInput_9_SUBPROCESS_STATE", -1);

			e_tDBInput_9.printStackTrace();

		}

		this.globalResumeTicket = true;// to run tPostJob

		end = System.currentTimeMillis();

		if (watch) {
			System.out.println((end - startTime) + " milliseconds");
		}

		endUsedMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
		if (false) {
			System.out.println((endUsedMemory - startUsedMemory)
					+ " bytes memory increase when running : Copy_of_Fact_performance");
		}

		if (execStat) {
			runStat.updateStatOnJob(RunStat.JOBEND, fatherNode);
			runStat.stopThreadStat();
		}
		int returnCode = 0;

		if (errorCode == null) {
			returnCode = status != null && status.equals("failure") ? 1 : 0;
		} else {
			returnCode = errorCode.intValue();
		}
		resumeUtil.addLog("JOB_ENDED", "JOB:" + jobName, parent_part_launcher, Thread.currentThread().getId() + "", "",
				"" + returnCode, "", "", "");

		return returnCode;

	}

	// only for OSGi env
	public void destroy() {

	}

	private java.util.Map<String, Object> getSharedConnections4REST() {
		java.util.Map<String, Object> connections = new java.util.HashMap<String, Object>();

		return connections;
	}

	private void evalParam(String arg) {
		if (arg.startsWith("--resuming_logs_dir_path")) {
			resuming_logs_dir_path = arg.substring(25);
		} else if (arg.startsWith("--resuming_checkpoint_path")) {
			resuming_checkpoint_path = arg.substring(27);
		} else if (arg.startsWith("--parent_part_launcher")) {
			parent_part_launcher = arg.substring(23);
		} else if (arg.startsWith("--watch")) {
			watch = true;
		} else if (arg.startsWith("--stat_port=")) {
			String portStatsStr = arg.substring(12);
			if (portStatsStr != null && !portStatsStr.equals("null")) {
				portStats = Integer.parseInt(portStatsStr);
			}
		} else if (arg.startsWith("--trace_port=")) {
			portTraces = Integer.parseInt(arg.substring(13));
		} else if (arg.startsWith("--client_host=")) {
			clientHost = arg.substring(14);
		} else if (arg.startsWith("--context=")) {
			contextStr = arg.substring(10);
			isDefaultContext = false;
		} else if (arg.startsWith("--father_pid=")) {
			fatherPid = arg.substring(13);
		} else if (arg.startsWith("--root_pid=")) {
			rootPid = arg.substring(11);
		} else if (arg.startsWith("--father_node=")) {
			fatherNode = arg.substring(14);
		} else if (arg.startsWith("--pid=")) {
			pid = arg.substring(6);
		} else if (arg.startsWith("--context_type")) {
			String keyValue = arg.substring(15);
			int index = -1;
			if (keyValue != null && (index = keyValue.indexOf('=')) > -1) {
				if (fatherPid == null) {
					context_param.setContextType(keyValue.substring(0, index),
							replaceEscapeChars(keyValue.substring(index + 1)));
				} else { // the subjob won't escape the especial chars
					context_param.setContextType(keyValue.substring(0, index), keyValue.substring(index + 1));
				}

			}

		} else if (arg.startsWith("--context_param")) {
			String keyValue = arg.substring(16);
			int index = -1;
			if (keyValue != null && (index = keyValue.indexOf('=')) > -1) {
				if (fatherPid == null) {
					context_param.put(keyValue.substring(0, index), replaceEscapeChars(keyValue.substring(index + 1)));
				} else { // the subjob won't escape the especial chars
					context_param.put(keyValue.substring(0, index), keyValue.substring(index + 1));
				}
			}
		} else if (arg.startsWith("--log4jLevel=")) {
			log4jLevel = arg.substring(13);
		} else if (arg.startsWith("--audit.enabled") && arg.contains("=")) {// for trunjob call
			final int equal = arg.indexOf('=');
			final String key = arg.substring("--".length(), equal);
			System.setProperty(key, arg.substring(equal + 1));
		}
	}

	private static final String NULL_VALUE_EXPRESSION_IN_COMMAND_STRING_FOR_CHILD_JOB_ONLY = "<TALEND_NULL>";

	private final String[][] escapeChars = { { "\\\\", "\\" }, { "\\n", "\n" }, { "\\'", "\'" }, { "\\r", "\r" },
			{ "\\f", "\f" }, { "\\b", "\b" }, { "\\t", "\t" } };

	private String replaceEscapeChars(String keyValue) {

		if (keyValue == null || ("").equals(keyValue.trim())) {
			return keyValue;
		}

		StringBuilder result = new StringBuilder();
		int currIndex = 0;
		while (currIndex < keyValue.length()) {
			int index = -1;
			// judege if the left string includes escape chars
			for (String[] strArray : escapeChars) {
				index = keyValue.indexOf(strArray[0], currIndex);
				if (index >= 0) {

					result.append(keyValue.substring(currIndex, index + strArray[0].length()).replace(strArray[0],
							strArray[1]));
					currIndex = index + strArray[0].length();
					break;
				}
			}
			// if the left string doesn't include escape chars, append the left into the
			// result
			if (index < 0) {
				result.append(keyValue.substring(currIndex));
				currIndex = currIndex + keyValue.length();
			}
		}

		return result.toString();
	}

	public Integer getErrorCode() {
		return errorCode;
	}

	public String getStatus() {
		return status;
	}

	ResumeUtil resumeUtil = null;
}
/************************************************************************************************
 * 730651 characters generated by Talend Open Studio for Data Integration on the
 * 5 avril 2026 à 22:53:22 CEST
 ************************************************************************************************/