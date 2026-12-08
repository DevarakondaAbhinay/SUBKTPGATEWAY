package com.uniphore.util;

import org.apache.log4j.Level;
import org.apache.log4j.Logger;
import org.apache.log4j.xml.DOMConfigurator;
//import scb.config.ApplicationConfig;

public class Log
{
  private static int level = 0;

 // static {
    //DOMConfigurator.configure(ApplicationConfig.getInstance().getLoggerConfig());
    //level = Integer.parseInt((String)Utility.nvl(ApplicationConfig.getInstance().getProperty("LOG.LEVEL"), "0"));
  //}

  public static void write(String msg)
  {
    if (level < 6) return;

    Logger logger = null;

    String className = null; String methodName = null;
    int lineNo = 0;
    try {
      throw new Throwable();
    } catch (Throwable t) {
      StackTraceElement[] trace = t.getStackTrace();
      if (trace.length > 1) {
        className = trace[1].getClassName();
        methodName = trace[1].getMethodName();
        lineNo = trace[1].getLineNumber();
      }
      if (className != null) {
        logger = Logger.getLogger(className);
        if (logger.isTraceEnabled())
          logger.trace(getLogText(lineNo, className, methodName, msg));
      }
    }
  }

  public static void trace(String msg)
  {
    if (level < 6) return;

    Logger logger = null;

    String className = null; String methodName = null;
    int lineNo = 0;
    try {
      throw new Throwable();
    } catch (Throwable t) {
      StackTraceElement[] trace = t.getStackTrace();
      if (trace.length > 1) {
        className = trace[1].getClassName();
        methodName = trace[1].getMethodName();
        lineNo = trace[1].getLineNumber();
      }
      if (className != null) {
        logger = Logger.getLogger(className);
        if (logger.isTraceEnabled())
          logger.trace(getLogText(lineNo, className, methodName, msg));
      }
    }
  }

  public static void info(String msg)
  {
    if (level < 4) return;

    Logger logger = null;

    String className = null; String methodName = null;
    int lineNo = 0;
    try {
      throw new Throwable();
    } catch (Throwable t) {
      StackTraceElement[] trace = t.getStackTrace();
      if (trace.length > 1) {
        className = trace[1].getClassName();
        methodName = trace[1].getMethodName();
        lineNo = trace[1].getLineNumber();
      }
      if (className != null) {
        logger = Logger.getLogger(className);
        if (logger.isInfoEnabled())
          logger.info(getLogText(lineNo, className, methodName, msg));
      }
    }
  }

  public static void warn(String msg)
  {
    if (level < 3) return;

    Logger logger = null;

    String className = null; String methodName = null;
    int lineNo = 0;
    try {
      throw new Throwable();
    } catch (Throwable t) {
      StackTraceElement[] trace = t.getStackTrace();
      if (trace.length > 1) {
        className = trace[1].getClassName();
        methodName = trace[1].getMethodName();
        lineNo = trace[1].getLineNumber();
      }
      if (className != null) {
        logger = Logger.getLogger(className);
        if (logger.isEnabledFor(Level.WARN))
          logger.warn(getLogText(lineNo, className, methodName, msg));
      }
    }
  }

  public static void error(String msg)
  {
    if (level < 2) return;

    Logger logger = null;

    String className = null; String methodName = null;
    int lineNo = 0;
    try {
      throw new Throwable();
    } catch (Throwable t) {
      StackTraceElement[] trace = t.getStackTrace();
      if (trace.length > 1) {
        className = trace[1].getClassName();
        methodName = trace[1].getMethodName();
        lineNo = trace[1].getLineNumber();
      }
      if (className != null) {
        logger = Logger.getLogger(className);
        if (logger.isEnabledFor(Level.ERROR))
          logger.error(getLogText(lineNo, className, methodName, msg));
      }
    }
  }

  public static void fatal(String msg)
  {
    if (level < 1) return;

    Logger logger = null;

    String className = null; String methodName = null;
    int lineNo = 0;
    try {
      throw new Throwable();
    } catch (Throwable t) {
      StackTraceElement[] trace = t.getStackTrace();
      if (trace.length > 1) {
        className = trace[1].getClassName();
        methodName = trace[1].getMethodName();
        lineNo = trace[1].getLineNumber();
      }
      if (className != null) {
        logger = Logger.getLogger(className);
        if (logger.isEnabledFor(Level.FATAL))
          logger.fatal(getLogText(lineNo, className, methodName, msg));
      }
    }
  }

  public static void debug(String msg)
  {
    if (level < 5) return;

    Logger logger = null;

    String className = null; String methodName = null;
    int lineNo = 0;
    try {
      throw new Throwable();
    } catch (Throwable t) {
      StackTraceElement[] trace = t.getStackTrace();
      if (trace.length > 1) {
        className = trace[1].getClassName();
        methodName = trace[1].getMethodName();
        lineNo = trace[1].getLineNumber();
      }
      if (className != null) {
        logger = Logger.getLogger(className);
        if (logger.isDebugEnabled())
          logger.debug(getLogText(lineNo, className, methodName, msg));
      }
    }
  }

  private static String getLogText(int lineNo, String className, String methodName, String msg)
  {
    StringBuffer buff = new StringBuffer(10);
    buff.append("#").append(lineNo).append(": ").append(className).append(": ").append(methodName).append("() >> ").append(msg);
    return buff.toString();
  }

  public static int getLevel()
  {
    return level;
  }

  public static void setLevel(int i)
  {
    level = i;
  }

  public static void setLevel(String i)
  {
    level = Integer.parseInt(i);
  }

  public static void shutdown()
  {
  }
}
