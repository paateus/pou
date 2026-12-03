package ads_mobile_sdk;

import java.io.Closeable;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class vg2 extends s10 {
    public ah2 a;
    public Object b;
    public Closeable c;
    public Closeable d;
    public boolean e;
    public boolean f;
    public /* synthetic */ Object g;
    public final /* synthetic */ ah2 h;
    public int i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vg2(ah2 ah2Var, r10 r10Var) {
        super(r10Var);
        this.h = ah2Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.g = obj;
        this.i |= Integer.MIN_VALUE;
        return this.h.a((Map) null, false, false, (r31) null, (r10) this);
    }
}
