package defpackage;

import ads_mobile_sdk.yr;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class cj3 extends yr {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj3(md4 md4Var) {
        super(md4Var);
        md4Var.getClass();
    }

    public final boolean b() {
        return ((Boolean) a("gads:pc:pause_auto_refresh_on_app_background", Boolean.FALSE, yr.b)).booleanValue();
    }

    public final boolean f() {
        return ((Boolean) a("gads:pc:evict_ad_on_impression", Boolean.FALSE, yr.b)).booleanValue();
    }
}
