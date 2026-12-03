package ads_mobile_sdk;

import android.content.Context;
import android.view.InputEvent;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.common.base.Preconditions;
import defpackage.re4;
import java.lang.reflect.Method;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class xc1 extends jj3 {
    public final Map f;
    public final Context g;

    public xc1(zs zsVar, re4 re4Var, Map map, Context context, ts3 ts3Var) {
        super("GauOpnoxf6p5GA2NJIw5NcmKJH7taAuqPyfYH3Rob5Rpa2mvs/g2TNVoAum1Tckt", "CI381sdL7APBiiyTOOg2qni/3Q0HvOQXrSqa7G+2ZqY=", zsVar, re4Var, ts3Var.a(lq0.EVENT_ID_INPUT_EVENT_INFO_SIGNALS_TASK));
        this.f = map;
        this.g = context;
    }

    @Override // ads_mobile_sdk.jj3
    public final void a(Method method, zs zsVar) {
        Object[] objArr = (Object[]) Preconditions.r(method.invoke(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, (InputEvent) this.f.get("evt"), this.g));
        wb wbVarJ = lg.v().h(((Long) objArr[0]).longValue()).i((rh) Preconditions.r(rh.a(((Long) objArr[1]).intValue()))).j((rh) Preconditions.r(rh.a(((Long) objArr[2]).intValue())));
        synchronized (zsVar) {
            zsVar.z((lg) wbVarJ.b());
        }
    }
}
