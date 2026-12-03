package com.samsungapps.plasma;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* loaded from: /content/classes2.dex */
final class b {
    static final String a = "000";
    private static final String j = "SamsungAppsSharedPreferences";
    private static final String k = "SelectedMcc";
    private Context b;
    private String c = null;
    private int d = 0;
    private int e = 0;
    private String f = UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION;
    private String g = null;
    private String h = null;
    private String i = null;

    public b(Context context) throws Throwable {
        this.b = context;
        h();
    }

    private static String a(Context context, String str, String str2) throws ClassNotFoundException {
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass("android.os.SystemProperties");
            return (String) clsLoadClass.getMethod("get", String.class, String.class).invoke(clsLoadClass, new String(str), new String(str2));
        } catch (IllegalArgumentException | Exception unused) {
            return str2;
        }
    }

    public int b() {
        return this.d;
    }

    public int c() {
        return this.e;
    }

    public String d() {
        return this.f;
    }

    public String e() {
        return this.g;
    }

    public String f() {
        return this.h;
    }

    public String g() {
        return this.i;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x009c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0056 -> B:61:0x0071). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean h() throws Throwable {
        String simOperator;
        String str;
        String line1Number;
        FileInputStream fileInputStream;
        TelephonyManager telephonyManager = (TelephonyManager) this.b.getSystemService("phone");
        String deviceId = telephonyManager.getDeviceId();
        this.c = deviceId;
        if (deviceId == null) {
            this.c = a(this.b, "ro.serialno", "Unknown");
        }
        if (this.c == null) {
            this.c = "";
        }
        File file = new File("/system/csc/sales_code.dat");
        if (file.isFile()) {
            byte[] bArr = new byte[3];
            FileInputStream fileInputStream2 = null;
            try {
                try {
                    try {
                        fileInputStream = new FileInputStream(file);
                    } catch (IOException e) {
                        a.a(e);
                    }
                } catch (IOException e2) {
                    e = e2;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                if (fileInputStream.read(bArr, 0, 3) == 3) {
                    this.g = new String(bArr);
                }
                fileInputStream.close();
            } catch (IOException e3) {
                e = e3;
                fileInputStream2 = fileInputStream;
                a.a(e);
                if (fileInputStream2 != null) {
                    fileInputStream2.close();
                }
                if (this.g == null) {
                }
                simOperator = telephonyManager.getSimOperator();
                if (simOperator != null) {
                    this.d = k.c(simOperator.substring(0, 3));
                    this.e = k.c(simOperator.substring(3));
                }
                if (this.d == 0) {
                }
                if (this.g.length() <= 0) {
                }
                str = Build.MODEL;
                this.h = str;
                if (str == null) {
                }
                line1Number = telephonyManager.getLine1Number();
                this.i = line1Number;
                if (line1Number == null) {
                }
                return true;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream2 = fileInputStream;
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (IOException e4) {
                        a.a(e4);
                    }
                }
                throw th;
            }
        }
        if (this.g == null) {
            this.g = "";
        }
        simOperator = telephonyManager.getSimOperator();
        if (simOperator != null && simOperator.length() > 0) {
            this.d = k.c(simOperator.substring(0, 3));
            this.e = k.c(simOperator.substring(3));
        }
        if (this.d == 0) {
            try {
                this.d = this.b.createPackageContext("com.sec.android.app.samsungapps", 0).getSharedPreferences(j, 1).getInt(k, 0);
                this.e = 0;
            } catch (PackageManager.NameNotFoundException e5) {
                a.a(e5);
            }
        }
        if (this.g.length() <= 0) {
            this.g = "WIFI";
        }
        str = Build.MODEL;
        this.h = str;
        if (str == null) {
            this.h = "";
        }
        line1Number = telephonyManager.getLine1Number();
        this.i = line1Number;
        if (line1Number == null) {
            this.i = "";
        }
        return true;
    }

    public void b(int i) {
        this.e = i;
    }

    public void c(String str) {
        this.g = str;
    }

    public void d(String str) {
        this.h = str;
    }

    public void e(String str) {
        this.i = str;
    }

    public void b(String str) {
        this.f = str;
    }

    public String a() {
        return this.c;
    }

    public void a(int i) {
        this.d = i;
    }

    public void a(String str) {
        this.c = str;
    }
}
