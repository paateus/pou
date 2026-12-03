package ads_mobile_sdk;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ng3 extends t71 implements lm0 {
    public final /* synthetic */ JsonObject a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ng3(JsonObject jsonObject) {
        super(0);
        this.a = jsonObject;
    }

    public final Object invoke() {
        String strR = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        List listF0 = null;
        for (Map.Entry entry : this.a.entrySet()) {
            entry.getClass();
            String str = (String) entry.getKey();
            JsonElement jsonElement = (JsonElement) entry.getValue();
            if (vz0.a(str, "params")) {
                strR = jsonElement.r();
                strR.getClass();
            } else if (vz0.a(str, "csrb_errors")) {
                String strR2 = jsonElement.r();
                strR2.getClass();
                listF0 = es2.F0(strR2, new String[]{","}, false, 0, 6, (Object) null);
            }
        }
        return new pg3(strR, listF0);
    }
}
