package ads_mobile_sdk;

import com.google.gson.JsonObject;
import java.io.Closeable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class de1 extends s10 {
    public Object a;
    public Object b;
    public rr3 c;
    public Closeable d;
    public e81 e;
    public defpackage.dm3 f;
    public boolean g;
    public /* synthetic */ Object h;
    public final /* synthetic */ if1 i;
    public int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public de1(if1 if1Var, r10 r10Var) {
        super(r10Var);
        this.i = if1Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.j |= Integer.MIN_VALUE;
        return if1.a(this.i, (String) null, (JsonObject) null, (r10) this);
    }
}
