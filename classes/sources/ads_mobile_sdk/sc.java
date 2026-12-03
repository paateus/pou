package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class sc implements defpackage.wd3 {
    public final pc a;
    public final BaseRequest b;

    public sc(pc pcVar, BaseRequest baseRequest) {
        pcVar.getClass();
        baseRequest.getClass();
        this.a = pcVar;
        this.b = baseRequest;
    }

    @Override // defpackage.wd3
    public final Object o(r10 r10Var) {
        pc pcVar = this.a;
        String strS = this.b.s();
        if (strS != null) {
            synchronized (pcVar.a) {
                try {
                    Integer num = (Integer) pcVar.b.get(strS);
                    if (num == null) {
                        num = 0;
                    }
                    pcVar.b.put(strS, Integer.valueOf(num.intValue() + 1));
                    j03 j03Var = j03.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            pcVar.getClass();
        }
        return j03.a;
    }
}
