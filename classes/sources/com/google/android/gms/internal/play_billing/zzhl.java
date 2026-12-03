package com.google.android.gms.internal.play_billing;

import com.google.android.gms.ads.RequestConfiguration;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzhl {
    public final zzhk a;

    public zzhl(zzjg zzjgVar, Object obj, zzjg zzjgVar2, Object obj2) {
        this.a = new zzhk(zzjgVar, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, zzjgVar2, obj2);
    }

    public static int b(zzhk zzhkVar, Object obj, Object obj2) {
        return zzgh.a(zzhkVar.a, 1, obj) + zzgh.a(zzhkVar.c, 2, obj2);
    }

    public static zzhl d(zzjg zzjgVar, Object obj, zzjg zzjgVar2, Object obj2) {
        return new zzhl(zzjgVar, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, zzjgVar2, obj2);
    }

    public static void e(zzfx zzfxVar, zzhk zzhkVar, Object obj, Object obj2) {
        zzgh.i(zzfxVar, zzhkVar.a, 1, obj);
        zzgh.i(zzfxVar, zzhkVar.c, 2, obj2);
    }

    public final int a(int i, Object obj, Object obj2) {
        zzhk zzhkVar = this.a;
        int iY = zzfx.y(i << 3);
        int iB = b(zzhkVar, obj, obj2);
        return iY + zzfx.y(iB) + iB;
    }

    public final zzhk c() {
        return this.a;
    }
}
