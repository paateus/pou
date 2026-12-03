package com.google.android.gms.common;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.common.wrappers.Wrappers;
import defpackage.ap1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class GoogleApiAvailabilityLight {
    public static final int a = GooglePlayServicesUtilLight.a;
    public static final GoogleApiAvailabilityLight b = new GoogleApiAvailabilityLight();

    public static GoogleApiAvailabilityLight g() {
        return b;
    }

    public void a(Context context) {
        GooglePlayServicesUtilLight.a(context);
    }

    public Intent b(int i) {
        return c(null, i, null);
    }

    public Intent c(Context context, int i, String str) {
        if (i != 1 && i != 2) {
            if (i != 3) {
                return null;
            }
            Uri uriFromParts = Uri.fromParts("package", "com.google.android.gms", null);
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(uriFromParts);
            return intent;
        }
        if (context != null && DeviceProperties.c(context)) {
            Intent intent2 = new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION");
            intent2.setPackage("com.google.android.wearable.app");
            return intent2;
        }
        StringBuilder sb = new StringBuilder("gcore_");
        sb.append(a);
        sb.append("-");
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
        }
        sb.append("-");
        if (context != null) {
            sb.append(context.getPackageName());
        }
        sb.append("-");
        if (context != null) {
            try {
                sb.append(Wrappers.a(context).c(context.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        String string = sb.toString();
        Intent intent3 = new Intent("android.intent.action.VIEW");
        Uri.Builder builderAppendQueryParameter = Uri.parse("market://details").buildUpon().appendQueryParameter("id", "com.google.android.gms");
        if (!TextUtils.isEmpty(string)) {
            builderAppendQueryParameter.appendQueryParameter("pcampaignid", string);
        }
        intent3.setData(builderAppendQueryParameter.build());
        intent3.setPackage("com.android.vending");
        intent3.addFlags(524288);
        return intent3;
    }

    public PendingIntent d(Context context, int i, int i2) {
        return e(context, i, i2, null);
    }

    public PendingIntent e(Context context, int i, int i2, String str) {
        Intent intentC = c(context, i, str);
        if (intentC == null) {
            return null;
        }
        return ap1.b(context, i2, intentC, 134217728, false);
    }

    public String f(int i) {
        return GooglePlayServicesUtilLight.c(i);
    }

    public int h(Context context) {
        return i(context, a);
    }

    public int i(Context context, int i) {
        int iF = GooglePlayServicesUtilLight.f(context, i);
        if (GooglePlayServicesUtilLight.g(context, iF)) {
            return 18;
        }
        return iF;
    }

    public boolean j(Context context, int i) {
        return GooglePlayServicesUtilLight.g(context, i);
    }

    public boolean k(Context context, String str) {
        return GooglePlayServicesUtilLight.j(context, str);
    }

    public boolean l(int i) {
        return GooglePlayServicesUtilLight.i(i);
    }

    public void m(Context context, int i) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
        GooglePlayServicesUtilLight.b(context, i);
    }
}
