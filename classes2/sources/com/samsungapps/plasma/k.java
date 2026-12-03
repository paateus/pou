package com.samsungapps.plasma;

import android.content.Context;
import android.content.res.Configuration;
import android.net.Uri;
import java.net.URL;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.StringTokenizer;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /content/classes2.dex */
final class k {
    public static final int a = 0;
    public static final int b = -1;
    static final int c = 7;
    static final int d = 9;
    static final int e = 11;
    static final int f = 13;
    static final int g = 14;
    static final String h = "%.2f";
    static final String i = "%.0f";
    private static final int k = 7;
    private static final int l = 50;
    private static final String n = ";";
    private static long o = 0;
    private static final long p = 120000;
    private static final AtomicInteger m = new AtomicInteger();
    static final Uri j = Uri.parse("http://web.teledit.com/Danal/Notice/help/samsung/yak.html");

    public static boolean a(String str) {
        String str2;
        if (str == null) {
            return false;
        }
        int length = str.length();
        if (length < 7 || length > 50) {
            str2 = "EntryView::isValidEmail::invalid length, " + length;
        } else {
            int iIndexOf = str.indexOf(".");
            int iIndexOf2 = str.indexOf("@");
            if (iIndexOf2 != str.lastIndexOf("@") || iIndexOf2 == -1 || iIndexOf == -1) {
                str2 = "EntryView::isValidEmail::invalid format";
            } else {
                if (b("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789-_.@", str) && b("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789", str.substring(0, 1))) {
                    return true;
                }
                str2 = "EntryView::isValidEmail::not allowed string";
            }
        }
        a.a(str2);
        return false;
    }

    private static boolean b(String str, String str2) {
        int length = str2.length();
        boolean z = true;
        int i2 = 0;
        while (i2 < length) {
            int i3 = i2 + 1;
            try {
            } catch (Exception e2) {
                a.a("EntryView::_isAllowedString::" + e2.getMessage());
            }
            if (str.indexOf(str2.substring(i2, i3)) == -1) {
                z = false;
            }
            i2 = i3;
        }
        return z;
    }

    public static int c(String str) {
        if (str == null) {
            return -1;
        }
        String strTrim = str.trim();
        if (strTrim.length() <= 0) {
            return -1;
        }
        try {
            return Integer.parseInt(strTrim);
        } catch (Exception unused) {
            return -1;
        }
    }

    public static URL d(String str) {
        if (str == null) {
            return null;
        }
        String strTrim = str.trim();
        if (strTrim.length() <= 0) {
            return null;
        }
        try {
            return new URL(strTrim);
        } catch (Exception unused) {
            return null;
        }
    }

    public static Date e(String str) {
        if (str == null) {
            return null;
        }
        String strTrim = str.trim();
        if (strTrim.length() <= 0) {
            return null;
        }
        try {
            StringTokenizer stringTokenizer = new StringTokenizer(strTrim, n);
            int iC = c(stringTokenizer.nextToken());
            int iC2 = c(stringTokenizer.nextToken()) - 1;
            int iC3 = c(stringTokenizer.nextToken());
            int iC4 = c(stringTokenizer.nextToken());
            int iC5 = c(stringTokenizer.nextToken());
            int iC6 = c(stringTokenizer.nextToken());
            Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("GMT"));
            calendar.set(iC, iC2, iC3, iC4, iC5, iC6);
            return calendar.getTime();
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean b(long j2) {
        return 120000 < j2 - o;
    }

    public static boolean b(Context context) {
        return false;
    }

    public static double b(String str) {
        if (str == null) {
            return -1.0d;
        }
        String strTrim = str.trim();
        if (strTrim.length() <= 0) {
            return -1.0d;
        }
        try {
            return Double.parseDouble(strTrim);
        } catch (Exception unused) {
            return -1.0d;
        }
    }

    public static int a(int i2) {
        if (i2 != 1001) {
            if (i2 == 1100) {
                return Plasma.STATUS_CODE_WRONGPARAM;
            }
            if (i2 != 2000 && i2 != 4002) {
                if (i2 == 9109) {
                    return Plasma.STATUS_CODE_WRONGPARAM;
                }
                int i3 = Plasma.STATUS_CODE_ITEMIDNOTFOUND;
                if (i2 != 9207) {
                    if (i2 != 9000 && i2 != 9001 && i2 != 9200) {
                        i3 = Plasma.STATUS_CODE_ITEMGROUPIDNOTFOUND;
                        if (i2 != 9201) {
                            switch (i2) {
                                case Plasma.STATUS_CODE_WRONGPARAM /* 9100 */:
                                case 9101:
                                case 9102:
                                case 9103:
                                case 9104:
                                case 9105:
                                case 9106:
                                case 9107:
                                    return Plasma.STATUS_CODE_WRONGPARAM;
                                default:
                                    return i2;
                            }
                        }
                    }
                }
                return i3;
            }
        }
        return Plasma.STATUS_CODE_SERVICEUNAVAILABLE;
    }

    public static String a(double d2, String str, boolean z, boolean z2, boolean z3) {
        if (d2 == 0.0d) {
            return c.as;
        }
        DecimalFormat decimalFormat = new DecimalFormat();
        if (z) {
            decimalFormat.setMaximumFractionDigits(2);
            decimalFormat.setMinimumFractionDigits(2);
        } else {
            decimalFormat.setMaximumFractionDigits(0);
        }
        decimalFormat.setGroupingSize(3);
        decimalFormat.setGroupingUsed(z3);
        if (z2) {
            decimalFormat.setPositivePrefix(str);
        } else {
            decimalFormat.setPositiveSuffix(str);
        }
        return decimalFormat.format(d2);
    }

    public static ArrayList<String> a(String str, String str2) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (str != null && str.length() >= 1 && str2 != null && str.length() >= 1) {
            while (str.length() > 0) {
                int iIndexOf = str.indexOf(str2);
                if (iIndexOf == -1) {
                    arrayList.add(str);
                    return arrayList;
                }
                String strSubstring = str.substring(0, iIndexOf);
                str = str.substring(iIndexOf + 1);
                arrayList.add(strSubstring);
            }
        }
        return arrayList;
    }

    public static void a(long j2) {
        o = j2;
    }

    public static boolean a(Context context) {
        Configuration configuration;
        try {
            configuration = context.getResources().getConfiguration();
        } catch (Exception unused) {
        }
        return configuration.getClass().getDeclaredField("smallestScreenWidthDp").getInt(configuration) >= 600;
    }

    public static int a() {
        return m.getAndIncrement();
    }
}
