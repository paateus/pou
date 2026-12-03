package ads_mobile_sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.StatFs;
import com.google.common.base.Splitter;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class kl3 extends pl3 {
    public final Context d;
    public final an0 e;
    public final ex0 f;
    public final o21 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kl3(Context context, an0 an0Var, ex0 ex0Var, o21 o21Var) {
        super(s11.CUI_NAME_SDKINIT_INIT_DEVICE_SIGNAL);
        context.getClass();
        an0Var.getClass();
        ex0Var.getClass();
        o21Var.getClass();
        this.d = context;
        this.e = an0Var;
        this.f = ex0Var;
        this.g = o21Var;
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.STATIC_DEVICE;
    }

    public final boolean g() {
        int identifier = this.d.getResources().getIdentifier("Theme.Translucent", "style", "android");
        int identifier2 = this.d.getResources().getIdentifier("Theme.GoogleMobileAds", "style", this.d.getPackageName());
        if (identifier == 0 && identifier2 == 0) {
            f01.b("Please set theme of AdActivity to @style/Theme.GoogleMobileAds to enable\n      transparent background interstitial ads.", null);
            return false;
        }
        try {
            int i = this.d.getPackageManager().getActivityInfo(new ComponentName(this.d.getPackageName(), "com.google.android.libraries.ads.mobile.sdk.common.AdActivity"), 0).theme;
            if (i != identifier && i != identifier2) {
                f01.b("Please set theme of AdActivity to @style/Theme.GoogleMobileAds to enable\n      transparent background interstitial ads.", null);
                return false;
            }
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            Splitter splitter = f01.a;
            f01.c("Failed to fetch AdActivity theme: " + e, null);
            f01.b("Please set theme of AdActivity to @style/Theme.GoogleMobileAds to enable\n      transparent background interstitial ads.", null);
            return false;
        }
    }

    @Override // defpackage.z54
    public final Object s(r10 r10Var) {
        String str;
        String str2;
        String str3 = Build.FINGERPRINT;
        PackageManager packageManager = this.e.c.getPackageManager();
        packageManager.getClass();
        boolean z = packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:0,0?q=donuts")), 65536) != null;
        PackageManager packageManager2 = this.e.c.getPackageManager();
        packageManager2.getClass();
        boolean z2 = packageManager2.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://www.google.com")), 65536) != null;
        String country = Locale.getDefault().getCountry();
        boolean zBooleanValue = ((Boolean) this.e.f.getValue()).booleanValue();
        boolean zBooleanValue2 = ((Boolean) this.e.k.getValue()).booleanValue();
        boolean zBooleanValue3 = ((Boolean) this.e.h.getValue()).booleanValue();
        boolean zBooleanValue4 = ((Boolean) this.e.g.getValue()).booleanValue();
        String language = Locale.getDefault().getLanguage();
        List listC = sv.c();
        LocaleList localeList = LocaleList.getDefault();
        localeList.getClass();
        int size = localeList.size();
        for (int i = 0; i < size; i++) {
            String language2 = localeList.get(i).getLanguage();
            language2.getClass();
            listC.add(language2);
        }
        List listA = sv.a(listC);
        String str4 = (String) this.e.j.getValue();
        String str5 = (String) this.e.i.getValue();
        this.e.getClass();
        long availableBytes = new StatFs(Environment.getDataDirectory().getAbsolutePath()).getAvailableBytes() / 1024;
        boolean zBooleanValue5 = ((Boolean) this.e.m.getValue()).booleanValue();
        ex0 ex0Var = this.f;
        ex0Var.getClass();
        Boolean bool = Boolean.FALSE;
        ir irVar = yr.b;
        boolean z3 = z;
        if (((Boolean) ex0Var.a("gads:add_system_default_locale", bool, irVar)).booleanValue()) {
            o21 o21Var = this.g;
            Context context = this.d;
            o21Var.getClass();
            n21 n21VarA = o21.a(context);
            str = n21VarA.b;
            str2 = n21VarA.a;
        } else {
            str = null;
            str2 = null;
        }
        ex0 ex0Var2 = this.f;
        ex0Var2.getClass();
        String str6 = ((Boolean) ex0Var2.a("gads:enable_os_version_in_decagon_ad_request:enabled", bool, irVar)).booleanValue() ? Build.VERSION.RELEASE : null;
        String str7 = Build.MODEL;
        int i2 = Build.VERSION.SDK_INT;
        boolean zG = g();
        country.getClass();
        language.getClass();
        str7.getClass();
        str3.getClass();
        return new q01(new jl3(z3, z2, country, str, zBooleanValue3, zBooleanValue4, language, listA, str2, str4, str7, str3, availableBytes, zBooleanValue2, str5, zBooleanValue, i2, str6, zG, zBooleanValue5));
    }
}
