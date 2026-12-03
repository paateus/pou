package defpackage;

import ads_mobile_sdk.jj3;
import ads_mobile_sdk.lq0;
import ads_mobile_sdk.ts3;
import ads_mobile_sdk.zs;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.common.base.Preconditions;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class q44 extends jj3 {
    public q44(zs zsVar, re4 re4Var, ts3 ts3Var) {
        super("bGrL/ZzXI/ZNE+YiDFN0F4lzZ1HaMnmeESPDtJ5adf/x/8g6Bx96tHHTcGqnnR9c", "kKd457XCSk8toM3Zqd+E2Zp7vy/b8R5wigX1/oa6bFk=", zsVar, re4Var, ts3Var.a(lq0.EVENT_ID_DEVICE_INFO_SIGNALS_TASK));
    }

    @Override // ads_mobile_sdk.jj3
    public final void a(Method method, zs zsVar) {
        synchronized (zsVar) {
            zsVar.Y("E");
            zsVar.X(0L);
            zsVar.S("D");
        }
        Object[] objArr = (Object[]) Preconditions.r((Object[]) method.invoke(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, null));
        synchronized (zsVar) {
            zsVar.Y((String) objArr[0]);
            zsVar.X(((Long) objArr[1]).longValue());
            zsVar.S((String) objArr[2]);
        }
    }
}
