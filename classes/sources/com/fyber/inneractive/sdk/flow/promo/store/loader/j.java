package com.fyber.inneractive.sdk.flow.promo.store.loader;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class j {
    public static final String a = b("app_screen_%d");
    public static final String b = "document.getElementById(\"app_screen_%d\").src = app_screen_%d;\n";
    public static final String c = b("app_video_url_%d");
    public static final String d = "document.getElementById(\"app_video_url_%d\").src = app_video_url_%d;\n";
    public static final String e = b("app_icon");
    public static final String f = "document.getElementById(\"app_icon\").src = app_icon;\n";
    public static final String g = b("app_name");
    public static final String h = a("app_name");
    public static final String i = b("app_pub_name");
    public static final String j = a("app_pub_name");
    public static final String k = b("app_label");
    public static final String l = a("app_label");
    public static final String m = b("app_size");
    public static final String n = a("app_size");
    public static final String o = b("app_rating");
    public static final String p = a("app_rating");
    public static final String q = b("app_rating_icon");
    public static final String r = "document.getElementById(\"app_rating_icon\").src = app_rating_icon;\n";

    public static String a(boolean z, String str) {
        StringBuilder sb = new StringBuilder("document.getElementById(\"");
        sb.append(str);
        sb.append("\").style.display = ");
        sb.append(z ? "'block'" : "'none'");
        sb.append(";\n");
        return sb.toString();
    }

    public static String b(String str) {
        return "var " + str + " = `%s`;\n";
    }

    public static String a(String str) {
        return "document.getElementById(\"" + str + "\").innerHTML = `${" + str + "}`;\n";
    }
}
