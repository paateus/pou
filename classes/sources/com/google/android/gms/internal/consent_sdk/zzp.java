package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.app.Application;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.DisplayCutout;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import com.google.android.ump.ConsentDebugSettings;
import com.google.android.ump.ConsentRequestParameters;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzp {
    public final zzn a;
    public final Activity b;
    public final ConsentDebugSettings c;
    public final ConsentRequestParameters d;

    public /* synthetic */ zzp(zzn zznVar, Activity activity, ConsentDebugSettings consentDebugSettings, ConsentRequestParameters consentRequestParameters, zzo zzoVar) {
        this.a = zznVar;
        this.b = activity;
        this.c = consentDebugSettings;
        this.d = consentRequestParameters;
    }

    public static /* bridge */ /* synthetic */ zzcl a(zzp zzpVar) throws zzg, PackageManager.NameNotFoundException {
        Bundle bundle;
        List list;
        List list2;
        PackageInfo packageInfo;
        zzcl zzclVar = new zzcl();
        String strD = zzpVar.d.d();
        if (TextUtils.isEmpty(strD)) {
            try {
                zzn zznVar = zzpVar.a;
                bundle = zznVar.a.getPackageManager().getApplicationInfo(zznVar.a.getPackageName(), 128).metaData;
            } catch (PackageManager.NameNotFoundException unused) {
                bundle = null;
            }
            if (bundle != null) {
                strD = bundle.getString("com.google.android.gms.ads.APPLICATION_ID");
            }
            if (TextUtils.isEmpty(strD)) {
                throw new zzg(3, "The UMP SDK requires a valid application ID in your AndroidManifest.xml through a com.google.android.gms.ads.APPLICATION_ID meta-data tag.\nExample AndroidManifest:\n    <meta-data\n        android:name=\"com.google.android.gms.ads.APPLICATION_ID\"\n        android:value=\"ca-app-pub-0000000000000000~0000000000\">");
            }
        }
        zzclVar.a = strD;
        ConsentDebugSettings consentDebugSettings = zzpVar.c;
        if (consentDebugSettings.b()) {
            ArrayList arrayList = new ArrayList();
            int iA = consentDebugSettings.a();
            if (iA == 1) {
                arrayList.add(zzcg.GEO_OVERRIDE_EEA);
            } else if (iA == 2) {
                arrayList.add(zzcg.GEO_OVERRIDE_NON_EEA);
            } else if (iA == 3) {
                arrayList.add(zzcg.GEO_OVERRIDE_REGULATED_US_STATE);
            } else if (iA == 4) {
                arrayList.add(zzcg.GEO_OVERRIDE_OTHER);
            }
            arrayList.add(zzcg.PREVIEWING_DEBUG_MESSAGES);
            list = arrayList;
        } else {
            list = Collections.EMPTY_LIST;
        }
        zzclVar.j = list;
        zzn zznVar2 = zzpVar.a;
        zzclVar.f = zznVar2.b.c();
        zzclVar.e = Boolean.valueOf(zzpVar.d.c());
        zzclVar.d = Locale.getDefault().toLanguageTag();
        zzch zzchVar = new zzch();
        int i = Build.VERSION.SDK_INT;
        zzchVar.b = Integer.valueOf(i);
        zzchVar.a = Build.MODEL;
        zzchVar.c = 2;
        zzclVar.c = zzchVar;
        Configuration configuration = zznVar2.a.getResources().getConfiguration();
        zznVar2.a.getResources().getConfiguration();
        zzcj zzcjVar = new zzcj();
        zzcjVar.a = Integer.valueOf(configuration.screenWidthDp);
        zzcjVar.b = Integer.valueOf(configuration.screenHeightDp);
        zzcjVar.c = Double.valueOf(zznVar2.a.getResources().getDisplayMetrics().density);
        if (i < 28) {
            list2 = Collections.EMPTY_LIST;
        } else {
            Activity activity = zzpVar.b;
            Window window = activity == null ? null : activity.getWindow();
            View decorView = window == null ? null : window.getDecorView();
            WindowInsets rootWindowInsets = decorView == null ? null : decorView.getRootWindowInsets();
            DisplayCutout displayCutout = rootWindowInsets == null ? null : rootWindowInsets.getDisplayCutout();
            if (displayCutout == null) {
                list2 = Collections.EMPTY_LIST;
            } else {
                displayCutout.getSafeInsetBottom();
                ArrayList arrayList2 = new ArrayList();
                for (Rect rect : displayCutout.getBoundingRects()) {
                    if (rect != null) {
                        zzci zzciVar = new zzci();
                        zzciVar.b = Integer.valueOf(rect.left);
                        zzciVar.c = Integer.valueOf(rect.right);
                        zzciVar.a = Integer.valueOf(rect.top);
                        zzciVar.d = Integer.valueOf(rect.bottom);
                        arrayList2.add(zzciVar);
                    }
                }
                list2 = arrayList2;
            }
        }
        zzcjVar.d = list2;
        zzclVar.g = zzcjVar;
        Application application = zznVar2.a;
        try {
            packageInfo = zznVar2.a.getPackageManager().getPackageInfo(application.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused2) {
            packageInfo = null;
        }
        zzcf zzcfVar = new zzcf();
        zzcfVar.a = application.getPackageName();
        zzn zznVar3 = zzpVar.a;
        CharSequence applicationLabel = zznVar3.a.getPackageManager().getApplicationLabel(zznVar3.a.getApplicationInfo());
        zzcfVar.b = applicationLabel != null ? applicationLabel.toString() : null;
        if (packageInfo != null) {
            zzcfVar.c = Long.toString(Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode);
        }
        zzclVar.h = zzcfVar;
        zzck zzckVar = new zzck();
        zzckVar.a = "4.0.0";
        zzclVar.i = zzckVar;
        zzclVar.b = zzpVar.d.b();
        return zzclVar;
    }
}
