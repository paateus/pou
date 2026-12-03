package ads_mobile_sdk;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class br2 extends s10 {
    public Iterator a;
    public /* synthetic */ Object b;
    public final /* synthetic */ pt2 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public br2(pt2 pt2Var, r10 r10Var) {
        super(r10Var);
        this.c = pt2Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a((List) null, (h6) null, (r10) this);
    }
}
