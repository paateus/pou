package defpackage;

import ads_mobile_sdk.hc;
import ads_mobile_sdk.jm;
import ads_mobile_sdk.mc;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class eb4 {
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0029, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(jm jmVar, String str, String str2) {
        jmVar.getClass();
        str.getClass();
        str2.getClass();
        Map mapY = jmVar.y();
        String lowerCase = str2.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        mc mcVar = (mc) mapY.get(lowerCase);
        if (mcVar == null) {
            return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        for (hc hcVar : mcVar.v()) {
            List listX = hcVar.x();
            listX.getClass();
            if (!(listX instanceof Collection) || !listX.isEmpty()) {
                Iterator it = listX.iterator();
                while (true) {
                    if (it.hasNext()) {
                        String str3 = (String) it.next();
                        str3.getClass();
                        i12 i12Var = new i12(str3);
                        String lowerCase2 = str.toLowerCase(Locale.ROOT);
                        lowerCase2.getClass();
                        if (i12Var.e(lowerCase2)) {
                            List<String> listW = hcVar.w();
                            listW.getClass();
                            if (!(listW instanceof Collection) || !listW.isEmpty()) {
                                for (String str4 : listW) {
                                    str4.getClass();
                                    i12 i12Var2 = new i12(str4);
                                    String lowerCase3 = str.toLowerCase(Locale.ROOT);
                                    lowerCase3.getClass();
                                    if (i12Var2.e(lowerCase3)) {
                                        break;
                                    }
                                }
                            }
                            String strV = hcVar.v();
                            strV.getClass();
                            String lowerCase4 = strV.toLowerCase(Locale.ROOT);
                            lowerCase4.getClass();
                            return lowerCase4;
                        }
                    }
                }
            }
        }
        return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    }
}
