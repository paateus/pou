package defpackage;

import ads_mobile_sdk.ds1;
import ads_mobile_sdk.pb2;
import ads_mobile_sdk.qb2;
import com.google.gson.JsonObject;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class g04 {
    public static qb2 a(JsonObject jsonObject) {
        jsonObject.getClass();
        ds1 ds1Var = ds1.a;
        try {
            q14 q14Var = pb2.a;
            int iA = ds1.a(jsonObject, "impression_prerequisite", 0);
            q14Var.getClass();
            pb2 pb2Var = iA != 0 ? iA != 1 ? iA != 2 ? pb2.b : pb2.d : pb2.c : pb2.b;
            int iA2 = ds1.a(jsonObject, "click_prerequisite", 0);
            return new qb2(pb2Var, iA2 != 0 ? iA2 != 1 ? iA2 != 2 ? pb2.b : pb2.d : pb2.c : pb2.b, ds1.a(jsonObject, "notification_flow_enabled", false));
        } catch (Exception e) {
            List list = bd3.a(e, "t", e).s;
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getName();
            }
            list.add(message);
            return null;
        }
    }
}
