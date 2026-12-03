package ads_mobile_sdk;

import android.os.Bundle;
import defpackage.ng1;
import java.io.Closeable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b30 extends s10 {
    public Object a;
    public Closeable b;
    public Object c;
    public ng1 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ g30 f;
    public int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b30(g30 g30Var, r10 r10Var) {
        super(r10Var);
        this.f = g30Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.g |= Integer.MIN_VALUE;
        return this.f.b((Bundle) null, (r10) this);
    }
}
