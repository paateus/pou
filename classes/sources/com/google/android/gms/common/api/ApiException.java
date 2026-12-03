package com.google.android.gms.common.api;

import com.google.android.gms.ads.RequestConfiguration;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class ApiException extends Exception {
    public final Status a;

    public ApiException(Status status) {
        int iG = status.g();
        String strH = status.h() != null ? status.h() : RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        StringBuilder sb = new StringBuilder(String.valueOf(iG).length() + 2 + String.valueOf(strH).length());
        sb.append(iG);
        sb.append(": ");
        sb.append(strH);
        super(sb.toString());
        this.a = status;
    }

    public Status a() {
        return this.a;
    }

    public int b() {
        return this.a.g();
    }
}
