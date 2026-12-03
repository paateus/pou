package ads_mobile_sdk;

import com.google.gson.JsonObject;
import defpackage.ng1;
import java.util.UUID;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b70 extends s10 {
    public JsonObject a;
    public ng1 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ k70 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b70(k70 k70Var, r10 r10Var) {
        super(r10Var);
        this.d = k70Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.a((String) null, (UUID) null, (JsonObject) null, (r10) this);
    }
}
