package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import java.io.Closeable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ta2 extends s10 {
    public Object a;
    public Object b;
    public Closeable c;
    public rr3 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ bb2 f;
    public int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ta2(bb2 bb2Var, r10 r10Var) {
        super(r10Var);
        this.f = bb2Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.g |= Integer.MIN_VALUE;
        return this.f.a((Signals) null, (r10) this);
    }
}
