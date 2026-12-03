package ads_mobile_sdk;

import com.google.android.gms.ads.RequestConfiguration;
import java.util.UUID;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class yc2 extends t71 implements lm0 {
    public final /* synthetic */ String a;
    public final /* synthetic */ kd2 b;
    public final /* synthetic */ r31 c;
    public final /* synthetic */ String d;
    public final /* synthetic */ l40 e;
    public final /* synthetic */ x91 f;
    public final /* synthetic */ xh2 g;
    public final /* synthetic */ xh2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yc2(String str, kd2 kd2Var, r31 r31Var, String str2, l40 l40Var, x91 x91Var, xh2 xh2Var, xh2 xh2Var2) {
        super(0);
        this.a = str;
        this.b = kd2Var;
        this.c = r31Var;
        this.d = str2;
        this.e = l40Var;
        this.f = x91Var;
        this.g = xh2Var;
        this.h = xh2Var2;
    }

    public final Object invoke() {
        n9 n9VarB = n9.b(bj2.a(this.a, this.b.h), this.c, this.d, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        m9 m9VarA = m9.a(this.e, this.f, this.g, this.h, true);
        defpackage.rs3.a();
        return new p9(m9VarA, n9VarB, UUID.randomUUID().toString());
    }
}
