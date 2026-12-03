package com.google.android.gms.internal.consent_sdk;

import android.app.Application;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzco {
    public final Application a;
    public zzha b;
    public zzgw d;
    public zzgt c = null;
    public String e = null;

    public zzco(Application application) {
        this.a = application;
    }

    public final zzif a(int i, String str, long j) throws PackageManager.NameNotFoundException {
        Bundle bundle;
        zzid zzidVarZ = zzif.z();
        zzgu zzguVarZ = zzhc.z();
        zzgx zzgxVarZ = zzgy.z();
        zzgxVarZ.n(i);
        if (str != null) {
            zzgxVarZ.l(str);
        }
        if (j > 0) {
            zzgxVarZ.m(j);
        }
        zzguVarZ.t((zzgy) zzgxVarZ.g());
        String str2 = this.e;
        PackageInfo packageInfo = null;
        if (str2 == null) {
            try {
                Application application = this.a;
                bundle = application.getPackageManager().getApplicationInfo(application.getPackageName(), 128).metaData;
            } catch (PackageManager.NameNotFoundException unused) {
                bundle = null;
            }
            if (bundle != null) {
                this.e = bundle.getString("com.google.android.gms.ads.APPLICATION_ID");
            }
            if (TextUtils.isEmpty(this.e)) {
                Log.w("UserMessagingPlatform", "The UMP SDK requires a valid application ID in your AndroidManifest.xml through a com.google.android.gms.ads.APPLICATION_ID meta-data tag.\nExample AndroidManifest:\n    <meta-data\n        android:name=\"com.google.android.gms.ads.APPLICATION_ID\"\n        android:value=\"ca-app-pub-0000000000000000~0000000000\">");
            }
            str2 = this.e;
        }
        if (str2 != null) {
            zzguVarZ.m(str2);
        }
        zzha zzhaVar = this.b;
        if (zzhaVar == null) {
            zzgz zzgzVarZ = zzha.z();
            zzgzVarZ.l("4.0.0");
            zzhaVar = (zzha) zzgzVarZ.g();
            this.b = zzhaVar;
        }
        zzguVarZ.u(zzhaVar);
        zzgw zzgwVar = this.d;
        if (zzgwVar == null) {
            zzgv zzgvVarZ = zzgw.z();
            zzgvVarZ.l(Build.VERSION.SDK_INT);
            zzgvVarZ.m(Build.MODEL);
            zzgvVarZ.s(3);
            zzgvVarZ.n(Build.VERSION.RELEASE);
            zzgwVar = (zzgw) zzgvVarZ.g();
            this.d = zzgwVar;
        }
        zzguVarZ.s(zzgwVar);
        zzgt zzgtVar = this.c;
        if (zzgtVar == null) {
            Application application2 = this.a;
            String packageName = application2.getPackageName();
            try {
                packageInfo = application2.getPackageManager().getPackageInfo(packageName, 0);
            } catch (PackageManager.NameNotFoundException unused2) {
            }
            if (packageInfo != null) {
                zzgs zzgsVarZ = zzgt.z();
                zzgsVarZ.m(Long.toString(Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode));
                zzgsVarZ.l(packageName);
                this.c = (zzgt) zzgsVarZ.g();
            }
            zzgtVar = this.c;
        }
        if (zzgtVar != null) {
            zzguVarZ.n(zzgtVar);
        }
        String string = PreferenceManager.getDefaultSharedPreferences(this.a).getString("UMP_eids", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        if (string != null && !string.isEmpty()) {
            Iterator it = zzdo.a(',').b(string).iterator();
            while (it.hasNext()) {
                zzguVarZ.l((String) it.next());
            }
        }
        zzidVarZ.l((zzhc) zzguVarZ.g());
        zzidVarZ.m(System.currentTimeMillis());
        return (zzif) zzidVarZ.g();
    }
}
