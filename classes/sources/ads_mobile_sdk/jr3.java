package ads_mobile_sdk;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import defpackage.re4;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class jr3 extends jj3 {
    public final Map f;
    public final fl3 g;

    public jr3(zs zsVar, re4 re4Var, fl3 fl3Var, Map map, ts3 ts3Var) {
        super("//yzYZ1sObODOuJVRUkTv/8xSmTDNf3CUi9s5msjbPeqhsxxt6fWwuCvPvazrIKE", "nOhJ0hE2Nx8yeQtcKLaGdM30AUThZhyn71DvNE+XkMw=", zsVar, re4Var, ts3Var.a(lq0.EVENT_ID_TIME_SIGNALS_TASK));
        this.f = map;
        this.g = fl3Var;
    }

    @Override // ads_mobile_sdk.jj3
    public final void a(Method method, zs zsVar) {
        Long[] lArr = new Long[9];
        Arrays.fill((Object[]) lArr, (Object) (-1L));
        lArr[0] = (Long) MoreObjects.a((Long) this.f.get("tcq"), -1L);
        lArr[1] = (Long) MoreObjects.a((Long) this.f.get("tpq"), -1L);
        lArr[2] = (Long) MoreObjects.a((Long) this.f.get("tcv"), -1L);
        lArr[3] = (Long) MoreObjects.a((Long) this.f.get("tpv"), -1L);
        lArr[4] = (Long) MoreObjects.a((Long) this.f.get("tchv"), -1L);
        lArr[5] = (Long) MoreObjects.a((Long) this.f.get("tphv"), -1L);
        lArr[6] = (Long) MoreObjects.a((Long) this.f.get("tcc"), -1L);
        lArr[7] = (Long) MoreObjects.a((Long) this.f.get("tpc"), -1L);
        lArr[8] = (Long) MoreObjects.a((Long) this.f.get("tst"), -1L);
        for (int i = 0; i < 9; i++) {
            if (lArr[i] == null) {
                lArr[i] = -1L;
            }
        }
        Long[] lArr2 = (Long[]) Preconditions.r((Long[]) method.invoke(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, lArr, Integer.valueOf(this.g.ordinal())));
        synchronized (zsVar) {
            zsVar.c0(lArr2[0].longValue());
            zsVar.s(lArr2[1].longValue());
            zsVar.r(lArr2[2].longValue());
            zsVar.q(lArr2[3].longValue());
            zsVar.f0(lArr2[4].longValue());
            zsVar.e0(lArr2[5].longValue());
            zsVar.a0(lArr2[6].longValue());
            zsVar.b0(lArr2[7].longValue());
        }
    }
}
