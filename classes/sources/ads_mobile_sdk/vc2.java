package ads_mobile_sdk;

import com.google.android.gms.ads.RequestConfiguration;
import java.util.UUID;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class vc2 extends t71 implements lm0 {
    public final /* synthetic */ kd2 a;
    public final /* synthetic */ r31 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ l40 d;
    public final /* synthetic */ x91 e;
    public final /* synthetic */ xh2 f;
    public final /* synthetic */ xh2 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vc2(kd2 kd2Var, r31 r31Var, String str, l40 l40Var, x91 x91Var, xh2 xh2Var, xh2 xh2Var2) {
        super(0);
        this.a = kd2Var;
        this.b = r31Var;
        this.c = str;
        this.d = l40Var;
        this.e = x91Var;
        this.f = xh2Var;
        this.g = xh2Var2;
    }

    public final Object invoke() {
        n9 n9VarA = n9.a(this.a.j, this.b, this.c, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        m9 m9VarA = m9.a(this.d, this.e, this.f, this.g, true);
        defpackage.rs3.a();
        return new p9(m9VarA, n9VarA, UUID.randomUUID().toString());
    }
}
