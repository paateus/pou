package ads_mobile_sdk;

import com.google.gson.JsonElement;
import defpackage.ng1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class m10 extends s10 {
    public g30 a;
    public String b;
    public String c;
    public ng1 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ g30 f;
    public int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m10(g30 g30Var, r10 r10Var) {
        super(r10Var);
        this.f = g30Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.g |= Integer.MIN_VALUE;
        return this.f.a((JsonElement) null, (r10) this);
    }
}
