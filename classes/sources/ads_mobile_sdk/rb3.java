package ads_mobile_sdk;

import com.google.gson.JsonObject;
import defpackage.o54;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class rb3 implements o54 {
    public final defpackage.g44 a;

    public rb3(defpackage.g44 g44Var) {
        g44Var.getClass();
        this.a = g44Var;
    }

    @Override // defpackage.o54
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        JsonObject jsonObject = new JsonObject();
        for (Map.Entry entry : map.entrySet()) {
            jsonObject.B((String) entry.getKey(), (String) entry.getValue());
        }
        Object objA = this.a.a(jsonObject, "sendMessageToNativeJs", r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_SEND_MESSAGE_TO_NATIVE_JS;
    }
}
