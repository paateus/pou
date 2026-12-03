package ads_mobile_sdk;

import java.io.Closeable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class fl2 extends s10 {
    public Object a;
    public Closeable b;
    public Closeable c;
    public /* synthetic */ Object d;
    public final /* synthetic */ gl2 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fl2(gl2 gl2Var, r10 r10Var) {
        super(r10Var);
        this.e = gl2Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return gl2.b(this.e, this);
    }
}
