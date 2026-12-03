package ads_mobile_sdk;

import com.google.gson.JsonArray;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class qd1 extends s10 {
    public rd1 a;
    public JsonArray b;
    public /* synthetic */ Object c;
    public final /* synthetic */ rd1 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qd1(rd1 rd1Var, r10 r10Var) {
        super(r10Var);
        this.d = rd1Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return rd1.a(this.d, this);
    }
}
