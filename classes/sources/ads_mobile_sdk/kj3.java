package ads_mobile_sdk;

import com.google.android.gms.ads.AdSize;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class kj3 {
    public static final kj3 b;
    public static final kj3 c;
    public static final kj3 d;
    public static final kj3 e;
    public static final /* synthetic */ kj3[] f;
    public final long a;

    static {
        a aVar = s80.b;
        defpackage.w80 w80Var = defpackage.w80.d;
        kj3 kj3Var = new kj3(0, u80.s(30, w80Var), "FAST");
        b = kj3Var;
        kj3 kj3Var2 = new kj3(1, u80.s(100, w80Var), "MEDIUM");
        c = kj3Var2;
        kj3 kj3Var3 = new kj3(2, u80.s(AdSize.MEDIUM_RECTANGLE_WIDTH, w80Var), "SLOW");
        d = kj3Var3;
        kj3 kj3Var4 = new kj3(3, u80.s(1000, w80Var), "SUPER_SLOW");
        e = kj3Var4;
        kj3[] kj3VarArr = {kj3Var, kj3Var2, kj3Var3, kj3Var4};
        f = kj3VarArr;
        jc0.a(kj3VarArr);
    }

    public kj3(int i, long j, String str) {
        this.a = j;
    }

    public static kj3[] values() {
        return (kj3[]) f.clone();
    }

    public final long d() {
        return this.a;
    }
}
