package defpackage;

import ads_mobile_sdk.ds1;
import ads_mobile_sdk.xc;
import ads_mobile_sdk.zc;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.common.PrecisionType;
import com.google.gson.JsonObject;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class zb4 {
    public static xc a(JsonObject jsonObject) {
        jsonObject.getClass();
        ds1 ds1Var = ds1.a;
        try {
            ce4 ce4Var = zc.b;
            jsonObject.getClass();
            int iG = jsonObject.E("type_num").g();
            ce4Var.getClass();
            zc zcVarA = ce4.a(iG);
            long jO = jsonObject.E("value").o();
            int iG2 = jsonObject.E("precision_num").g();
            PrecisionType precisionType = iG2 != 1 ? iG2 != 2 ? iG2 != 3 ? PrecisionType.a : PrecisionType.d : PrecisionType.c : PrecisionType.b;
            String strR = jsonObject.E("currency").r();
            strR.getClass();
            return new xc(zcVarA, jO, precisionType, strR);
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

    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static xc b(JsonObject jsonObject) {
        zc zcVar;
        PrecisionType precisionType;
        jsonObject.getClass();
        String strA = ds1.a(jsonObject, "type", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        String strA2 = ds1.a(jsonObject, "precision", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        String strA3 = ds1.a(jsonObject, "currency", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        long jG = ds1.g(jsonObject, "value");
        int iHashCode = strA.hashCode();
        if (iHashCode != 66934) {
            if (iHashCode != 66944) {
                if (iHashCode == 1349395245 && strA.equals("ONE_PIXEL")) {
                    jG /= 1000;
                    zcVar = zc.g;
                } else {
                    zcVar = zc.d;
                }
            } else if (strA.equals("CPM")) {
                zcVar = zc.e;
            }
        } else if (strA.equals("CPC")) {
            zcVar = zc.f;
        }
        zc zcVar2 = zcVar;
        long j = jG;
        int iHashCode2 = strA2.hashCode();
        if (iHashCode2 != -2131980260) {
            if (iHashCode2 != 399232571) {
                precisionType = (iHashCode2 == 1271254246 && strA2.equals("PUBLISHER_PROVIDED")) ? PrecisionType.c : PrecisionType.a;
            } else if (strA2.equals("PRECISE")) {
                precisionType = PrecisionType.d;
            }
        } else if (strA2.equals("ESTIMATED")) {
            precisionType = PrecisionType.b;
        }
        return new xc(zcVar2, j, precisionType, strA3);
    }
}
