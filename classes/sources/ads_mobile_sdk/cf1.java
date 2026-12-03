package ads_mobile_sdk;

import com.google.gson.JsonObject;
import defpackage.ng1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class cf1 extends s10 {
    public if1 a;
    public Object b;
    public ng1 c;
    public /* synthetic */ Object d;
    public final /* synthetic */ if1 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cf1(if1 if1Var, r10 r10Var) {
        super(r10Var);
        this.e = if1Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return if1.a(this.e, (JsonObject) null, (r10) this);
    }
}
