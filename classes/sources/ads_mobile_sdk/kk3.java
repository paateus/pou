package ads_mobile_sdk;

import java.io.Closeable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class kk3 extends s10 {
    public mk3 a;
    public rr3 b;
    public Closeable c;
    public r31 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ mk3 f;
    public int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk3(mk3 mk3Var, r10 r10Var) {
        super(r10Var);
        this.f = mk3Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.g |= Integer.MIN_VALUE;
        return mk3.a(this.f, (r10) this);
    }
}
