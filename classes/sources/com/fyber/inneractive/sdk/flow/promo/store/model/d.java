package com.fyber.inneractive.sdk.flow.promo.store.model;

import com.fyber.inneractive.sdk.util.h;
import com.google.android.gms.ads.RequestConfiguration;
import java.text.DecimalFormat;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d {
    public final String a;
    public final String b;
    public final String c;

    public d(String str, String str2, String str3) {
        String str4;
        this.c = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        this.a = str;
        this.b = str2;
        h hVar = new h(str3);
        if (hVar.a == null) {
            str4 = "N/A";
        } else {
            double dLongValue = r11.longValue() / 1024.0d;
            double d = dLongValue / 1024.0d;
            double d2 = d / 1024.0d;
            DecimalFormat decimalFormat = new DecimalFormat("#.##");
            String str5 = decimalFormat.format(hVar.a) + " bytes";
            if (d > 850.0d) {
                str4 = decimalFormat.format(d2) + " GB";
            } else if (dLongValue > 850.0d) {
                str4 = decimalFormat.format(d) + " MB";
            } else if (hVar.a.longValue() > 850) {
                str4 = decimalFormat.format(dLongValue) + " kB";
            } else {
                str4 = str5;
            }
        }
        this.c = str4;
    }
}
