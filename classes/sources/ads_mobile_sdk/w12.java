package ads_mobile_sdk;

import defpackage.pu3;
import defpackage.v04;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class w12 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;

    public w12(defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2) {
        this.a = vl3Var;
        this.b = vl3Var2;
    }

    @Override // defpackage.kj3
    public final Object get() {
        ex0 ex0Var = (ex0) this.a.get();
        defpackage.vl3 vl3Var = this.b;
        ex0Var.getClass();
        vl3Var.getClass();
        ex0Var.getClass();
        if (((Boolean) ex0Var.a("gads:native_ad_inspector_gesture:enabled", Boolean.FALSE, yr.b)).booleanValue()) {
            return (v04) vl3Var.get();
        }
        return null;
    }
}
