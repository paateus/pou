package ads_mobile_sdk;

import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class or1 extends s10 {
    public Object a;
    public Iterator b;
    public /* synthetic */ Object c;
    public final /* synthetic */ pr1 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public or1(pr1 pr1Var, r10 r10Var) {
        super(r10Var);
        this.d = pr1Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.a(null, this);
    }
}
