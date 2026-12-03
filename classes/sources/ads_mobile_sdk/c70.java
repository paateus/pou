package ads_mobile_sdk;

import java.util.UUID;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class c70 extends s10 {
    public k70 a;
    public h81 b;
    public UUID c;
    public /* synthetic */ Object d;
    public final /* synthetic */ k70 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c70(k70 k70Var, r10 r10Var) {
        super(r10Var);
        this.e = k70Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.a((h81) null, (UUID) null, (r10) this);
    }
}
