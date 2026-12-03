package com.google.android.gms.common.internal;

import android.R;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.common.wrappers.Wrappers;
import defpackage.gm2;
import defpackage.ny;
import java.util.Locale;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zac {
    public static final gm2 a = new gm2();
    public static Locale b;

    public static String a(Context context) {
        String packageName = context.getPackageName();
        try {
            return Wrappers.a(context).b(packageName).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            return TextUtils.isEmpty(str) ? packageName : str;
        }
    }

    public static String b(Context context, int i) {
        Resources resources = context.getResources();
        return i != 1 ? i != 2 ? i != 3 ? resources.getString(R.string.ok) : resources.getString(com.google.android.gms.base.R.string.a) : resources.getString(com.google.android.gms.base.R.string.j) : resources.getString(com.google.android.gms.base.R.string.d);
    }

    public static String c(Context context, int i) {
        Resources resources = context.getResources();
        String strA = a(context);
        if (i == 1) {
            return resources.getString(com.google.android.gms.base.R.string.e, strA);
        }
        if (i == 2) {
            return DeviceProperties.c(context) ? resources.getString(com.google.android.gms.base.R.string.n) : resources.getString(com.google.android.gms.base.R.string.k, strA);
        }
        if (i == 3) {
            return resources.getString(com.google.android.gms.base.R.string.b, strA);
        }
        if (i == 5) {
            return g(context, "common_google_play_services_invalid_account_text", strA);
        }
        if (i == 7) {
            return g(context, "common_google_play_services_network_error_text", strA);
        }
        if (i == 9) {
            return resources.getString(com.google.android.gms.base.R.string.i, strA);
        }
        if (i == 20) {
            return g(context, "common_google_play_services_restricted_profile_text", strA);
        }
        switch (i) {
            case 16:
                return g(context, "common_google_play_services_api_unavailable_text", strA);
            case 17:
                return g(context, "common_google_play_services_sign_in_failed_text", strA);
            case 18:
                return resources.getString(com.google.android.gms.base.R.string.m, strA);
            default:
                return resources.getString(com.google.android.gms.common.R.string.a, strA);
        }
    }

    public static String d(Context context, int i) {
        return (i == 6 || i == 19) ? g(context, "common_google_play_services_resolution_required_text", a(context)) : c(context, i);
    }

    public static String e(Context context, int i) {
        String strH = i == 6 ? h(context, "common_google_play_services_resolution_required_title") : f(context, i);
        return strH == null ? context.getResources().getString(com.google.android.gms.base.R.string.h) : strH;
    }

    public static String f(Context context, int i) {
        Resources resources = context.getResources();
        switch (i) {
            case 1:
                return resources.getString(com.google.android.gms.base.R.string.f);
            case 2:
                return resources.getString(com.google.android.gms.base.R.string.l);
            case 3:
                return resources.getString(com.google.android.gms.base.R.string.c);
            case 4:
            case 6:
            case 18:
                return null;
            case 5:
                Log.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
                return h(context, "common_google_play_services_invalid_account_title");
            case 7:
                Log.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
                return h(context, "common_google_play_services_network_error_title");
            case 8:
                Log.e("GoogleApiAvailability", "Internal error occurred. Please see logs for detailed information");
                return null;
            case 9:
                Log.e("GoogleApiAvailability", "Google Play services is invalid. Cannot recover.");
                return null;
            case 10:
                Log.e("GoogleApiAvailability", "Developer error occurred. Please see logs for detailed information");
                return null;
            case 11:
                Log.e("GoogleApiAvailability", "The application is not licensed to the user.");
                return null;
            case 12:
            case 13:
            case 14:
            case 15:
            case 19:
            default:
                Log.e("GoogleApiAvailability", "Unexpected error code " + i);
                return null;
            case 16:
                Log.e("GoogleApiAvailability", "One of the API components you attempted to connect to is not available.");
                return null;
            case 17:
                Log.e("GoogleApiAvailability", "The specified account could not be signed in.");
                return h(context, "common_google_play_services_sign_in_failed_title");
            case 20:
                Log.e("GoogleApiAvailability", "The current user profile is restricted and could not use authenticated features.");
                return h(context, "common_google_play_services_restricted_profile_title");
        }
    }

    public static String g(Context context, String str, String str2) throws Resources.NotFoundException {
        Resources resources = context.getResources();
        String strH = h(context, str);
        if (strH == null) {
            strH = resources.getString(com.google.android.gms.common.R.string.a);
        }
        return String.format(resources.getConfiguration().locale, strH, str2);
    }

    public static String h(Context context, String str) {
        gm2 gm2Var = a;
        synchronized (gm2Var) {
            try {
                Locale localeC = ny.a(context.getResources().getConfiguration()).c(0);
                if (!localeC.equals(b)) {
                    gm2Var.clear();
                    b = localeC;
                }
                String str2 = (String) gm2Var.get(str);
                if (str2 != null) {
                    return str2;
                }
                Resources resourcesE = GooglePlayServicesUtil.e(context);
                if (resourcesE == null) {
                    return null;
                }
                int identifier = resourcesE.getIdentifier(str, "string", "com.google.android.gms");
                if (identifier == 0) {
                    Log.w("GoogleApiAvailability", "Missing resource: " + str);
                    return null;
                }
                String string = resourcesE.getString(identifier);
                if (!TextUtils.isEmpty(string)) {
                    gm2Var.put(str, string);
                    return string;
                }
                Log.w("GoogleApiAvailability", "Got empty resource: " + str);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
