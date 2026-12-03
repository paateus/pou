package ads_mobile_sdk;

import com.google.gson.JsonObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class e43 extends t71 implements lm0 {
    public final /* synthetic */ j43 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e43(j43 j43Var) {
        super(0);
        this.a = j43Var;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke() {
        JsonObject jsonObject = this.a.u;
        if (jsonObject == null) {
            vz0.l("signalJson");
            jsonObject = null;
        }
        return "Ad Request Signals: " + jsonObject;
    }
}
