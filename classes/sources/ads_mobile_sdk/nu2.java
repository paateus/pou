package ads_mobile_sdk;

import android.content.Context;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.common.base.Preconditions;
import defpackage.re4;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class nu2 extends jj3 {
    public final Context f;

    public nu2(zs zsVar, re4 re4Var, Context context, ts3 ts3Var) {
        super("92s2qsrUg5n1gNuK4U7FYJwOKgHiT+UiyRlVbdS7E1ri6kGmKVfwR+FunWJTpj2J", "xyLgzxehtCaOU4QeCIg/EsOKjeEXIxGayCr/69XxzQM=", zsVar, re4Var, ts3Var.a(lq0.EVENT_ID_PROCESS_INFO_SIGNALS_TASK));
        this.f = context;
    }

    @Override // ads_mobile_sdk.jj3
    public final void a(Method method, zs zsVar) {
        Object[] objArr = (Object[]) Preconditions.r((Object[]) method.invoke(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, this.f));
        synchronized (zsVar) {
            zsVar.M(((Long) objArr[0]).longValue());
            zsVar.j0(((Long) objArr[1]).longValue());
        }
    }
}
