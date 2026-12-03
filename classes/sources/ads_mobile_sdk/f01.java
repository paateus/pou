package ads_mobile_sdk;

import android.util.Log;
import com.google.common.base.Splitter;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class f01 {
    public static final Splitter a = Splitter.e(4000);

    public static void a(lm0 lm0Var) {
        lm0Var.getClass();
        if (au.a() == bu.a || !a(2, "GoogleMobileAds")) {
            return;
        }
        for (String str : a.l((CharSequence) lm0Var.invoke())) {
            Log.v("GoogleMobileAds", Thread.currentThread().getName() + ": " + str);
        }
    }

    public static void b(String str, Throwable th) {
        str.getClass();
        if (a(2, "GoogleMobileAds")) {
            for (String str2 : a.l(str)) {
                Log.v("GoogleMobileAds", Thread.currentThread().getName() + ": " + str2);
            }
            if (th != null) {
                String stackTraceString = Log.getStackTraceString(th);
                stackTraceString.getClass();
                Log.v("GoogleMobileAds", stackTraceString);
            }
        }
    }

    public static void c(String str, Throwable th) {
        str.getClass();
        if (a(5, "GoogleMobileAds")) {
            for (String str2 : a.l(str)) {
                Log.w("GoogleMobileAds", Thread.currentThread().getName() + ": " + str2);
            }
            if (th != null) {
                String stackTraceString = Log.getStackTraceString(th);
                stackTraceString.getClass();
                Log.w("GoogleMobileAds", stackTraceString);
            }
        }
    }

    public static void a(String str, Throwable th, String str2) {
        str.getClass();
        str2.getClass();
        if (a(4, str2)) {
            for (String str3 : a.l(str)) {
                Log.i(str2, Thread.currentThread().getName() + ": " + str3);
            }
            if (th != null) {
                String stackTraceString = Log.getStackTraceString(th);
                stackTraceString.getClass();
                Log.i(str2, stackTraceString);
            }
        }
    }

    public static /* synthetic */ void a(String str, RuntimeException runtimeException, String str2, int i) {
        if ((i & 2) != 0) {
            runtimeException = null;
        }
        if ((i & 4) != 0) {
            str2 = "GoogleMobileAds";
        }
        a(str, runtimeException, str2);
    }

    public static boolean a(int i, String str) {
        str.getClass();
        return i >= au.b || Log.isLoggable(str, i);
    }

    public static void a(String str, Throwable th) {
        str.getClass();
        if (a(6, "GoogleMobileAds")) {
            for (String str2 : a.l(str)) {
                Log.e("GoogleMobileAds", Thread.currentThread().getName() + ": " + str2);
            }
            if (th != null) {
                String stackTraceString = Log.getStackTraceString(th);
                stackTraceString.getClass();
                Log.e("GoogleMobileAds", stackTraceString);
            }
        }
    }

    public static Splitter a() {
        return a;
    }
}
