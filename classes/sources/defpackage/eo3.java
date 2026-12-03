package defpackage;

import ads_mobile_sdk.iv2;
import ads_mobile_sdk.lq0;
import ads_mobile_sdk.sr0;
import ads_mobile_sdk.st1;
import ads_mobile_sdk.ts3;
import ads_mobile_sdk.ur0;
import ads_mobile_sdk.wr0;
import ads_mobile_sdk.xr0;
import com.google.common.base.Function;
import java.io.File;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class eo3 {
    public static iv2 a(ts3 ts3Var, Throwable th) {
        lq0 lq0Var = lq0.EVENT_ID_UNSPECIFIED;
        ((st1) ts3Var.a).a(20307, -1L, th, null);
        return iv2.x();
    }

    public static wr0 b(File file, ge4 ge4Var, final ts3 ts3Var) {
        iv2 iv2VarX = iv2.x();
        return new wr0(file, ((xr0) ge4Var).a, new ur0(iv2VarX), new Function() { // from class: co3
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return eo3.a(ts3Var, (Throwable) obj);
            }
        });
    }

    public static wr0 c(File file, ge4 ge4Var, final ts3 ts3Var) {
        return new wr0(file, ((xr0) ge4Var).a, new sr0(new byte[0]), new Function() { // from class: do3
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return eo3.d(ts3Var, (Throwable) obj);
            }
        });
    }

    public static byte[] d(ts3 ts3Var, Throwable th) {
        lq0 lq0Var = lq0.EVENT_ID_UNSPECIFIED;
        ((st1) ts3Var.a).a(20309, -1L, th, null);
        return new byte[0];
    }

    public static wr0 e(File file, ge4 ge4Var, final ts3 ts3Var) {
        return new wr0(file, ((xr0) ge4Var).a, new sr0(new byte[0]), new Function() { // from class: bo3
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return eo3.f(ts3Var, (Throwable) obj);
            }
        });
    }

    public static byte[] f(ts3 ts3Var, Throwable th) {
        lq0 lq0Var = lq0.EVENT_ID_UNSPECIFIED;
        ((st1) ts3Var.a).a(20308, -1L, th, null);
        return new byte[0];
    }
}
