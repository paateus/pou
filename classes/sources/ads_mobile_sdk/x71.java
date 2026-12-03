package ads_mobile_sdk;

import java.io.IOException;
import java.net.UnknownServiceException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class x71 implements lp {
    public final /* synthetic */ xp a;

    public x71(zp zpVar) {
        this.a = zpVar;
    }

    public final void onFailure(gp gpVar, IOException iOException) {
        Object j01Var;
        gpVar.getClass();
        iOException.getClass();
        if (iOException instanceof UnknownServiceException) {
            String message = iOException.getMessage();
            if (message == null) {
                message = "Non-retryable OkHttp network error";
            }
            j01Var = new o01(message, iOException);
        } else {
            j01Var = new j01(iOException, kk1.e, null, 4);
        }
        this.a.s(j01Var, new v71(gpVar));
    }

    public final void onResponse(gp gpVar, h32 h32Var) {
        gpVar.getClass();
        h32Var.getClass();
        this.a.s(new q01(h32Var), new w71(gpVar));
    }
}
