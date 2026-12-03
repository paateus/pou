package ads_mobile_sdk;

import com.google.gson.JsonObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class c52 extends s10 {
    public String a;
    public /* synthetic */ Object b;
    public final /* synthetic */ g52 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c52(g52 g52Var, r10 r10Var) {
        super(r10Var);
        this.c = g52Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return g52.a(this.c, (JsonObject) null, (r10) this);
    }
}
