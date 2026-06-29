package com.llw.mapdemo.util;

public class UserUtils {

    public static final String USERNAME = "token";
    public static final String PHONE = "phone";
    public static final String LOGIN = "login";
    public static final String JINGDU = "jingdu";
    public static final String WEIDU = "weidu";

    public static String getJINGDU() {
        return CommonUtil.getStringFromSP(JINGDU);
    }

    public static String getWEIDU() {
        return CommonUtil.getStringFromSP(WEIDU);
    }

    public static String getUserName() {
        return CommonUtil.getStringFromSP(USERNAME);
    }

    public static void setWeidu(String weidu) {
        CommonUtil.putString2SP(WEIDU, weidu);
    }

    public static void setJingdu(String jingdu) {
        CommonUtil.putString2SP(JINGDU, jingdu);
    }

    public static void setUserName(String userName) {
        CommonUtil.putString2SP(USERNAME, userName);
    }

    public static String getUserPhone() {
        return CommonUtil.getStringFromSP(PHONE);
    }

    public static void setUserPhone(String phone) {
        CommonUtil.putString2SP(PHONE, phone);
    }

    public static boolean isLogin() {
        return CommonUtil.getBooleanFromSP(LOGIN);
    }

    public static void setLogin(boolean login) {
        CommonUtil.putBoolean2SP(LOGIN, login);
    }

}
