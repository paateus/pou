package ads_mobile_sdk;

import android.app.Activity;
import java.io.Closeable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class nk0 extends s10 {
    public Object a;
    public Closeable b;
    public rr3 c;
    public Activity d;
    public /* synthetic */ Object e;
    public final /* synthetic */ ok0 f;
    public int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nk0(ok0 ok0Var, r10 r10Var) {
        super(r10Var);
        this.f = ok0Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.g |= Integer.MIN_VALUE;
        return ok0.b(this.f, (r10) this);
    }
}
