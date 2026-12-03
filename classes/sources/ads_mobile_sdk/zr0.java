package ads_mobile_sdk;

import defpackage.le4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zr0 {
    public static final le4 b;
    public static final zr0 c;
    public static final zr0 d;
    public static final zr0 e;
    public static final zr0 f;
    public static final /* synthetic */ zr0[] g;
    public final int a;

    static {
        zr0 zr0Var = new zr0("INVALID", 0, 0);
        c = zr0Var;
        zr0 zr0Var2 = new zr0("HAS_WATERFALL", 1, 1);
        d = zr0Var2;
        zr0 zr0Var3 = new zr0("WATERFALL_FILL", 2, 2);
        e = zr0Var3;
        zr0 zr0Var4 = new zr0("AD_SHOW", 3, 3);
        f = zr0Var4;
        zr0[] zr0VarArr = {zr0Var, zr0Var2, zr0Var3, zr0Var4};
        g = zr0VarArr;
        jc0.a(zr0VarArr);
        b = new le4();
    }

    public zr0(String str, int i, int i2) {
        this.a = i2;
    }

    public static zr0[] values() {
        return (zr0[]) g.clone();
    }
}
