package com.google.android.gms.internal.play_billing;

import com.google.android.gms.ads.RequestConfiguration;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzbh {
    public final String a;
    public final zzbg b;
    public zzbg c;

    public /* synthetic */ zzbh(String str, zzbi zzbiVar) {
        zzbg zzbgVar = new zzbg();
        this.b = zzbgVar;
        this.c = zzbgVar;
        str.getClass();
        this.a = str;
    }

    public final zzbh a(Object obj) {
        zzbg zzbgVar = new zzbg();
        this.c.b = zzbgVar;
        this.c = zzbgVar;
        zzbgVar.a = obj;
        return this;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.a);
        sb.append('{');
        zzbg zzbgVar = this.b.b;
        String str = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        while (zzbgVar != null) {
            Object obj = zzbgVar.a;
            sb.append(str);
            if (obj == null || !obj.getClass().isArray()) {
                sb.append(obj);
            } else {
                sb.append((CharSequence) Arrays.deepToString(new Object[]{obj}), 1, r1.length() - 1);
            }
            zzbgVar = zzbgVar.b;
            str = ", ";
        }
        sb.append('}');
        return sb.toString();
    }
}
