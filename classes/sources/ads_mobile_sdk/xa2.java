package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import defpackage.ne4;
import java.io.Closeable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class xa2 extends s10 {
    public Object a;
    public Object b;
    public Closeable c;
    public Signals d;
    public rr3 e;
    public rr3 f;
    public ne4 g;
    public long h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ bb2 k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa2(bb2 bb2Var, r10 r10Var) {
        super(r10Var);
        this.k = bb2Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= Integer.MIN_VALUE;
        return bb2.b(this.k, this);
    }
}
