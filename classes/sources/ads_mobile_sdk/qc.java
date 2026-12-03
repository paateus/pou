package ads_mobile_sdk;

import android.os.SystemClock;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.common.ResponseInfo;
import defpackage.d94;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class qc implements defpackage.bx3 {
    public final String a;
    public final BaseRequest b;
    public final pc c;
    public final d94 d;

    public qc(String str, BaseRequest baseRequest, pc pcVar, d94 d94Var) {
        str.getClass();
        baseRequest.getClass();
        pcVar.getClass();
        d94Var.getClass();
        this.a = str;
        this.b = baseRequest;
        this.c = pcVar;
        this.d = d94Var;
    }

    @Override // defpackage.bx3
    public final Object a(ec3 ec3Var, i2 i2Var, ResponseInfo responseInfo, r10 r10Var) {
        pc pcVar = this.c;
        String str = this.a;
        String strS = this.b.s();
        this.d.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        pcVar.getClass();
        str.getClass();
        s80 s80Var = (s80) pcVar.c.get(str);
        if (s80Var != null) {
            s80Var.W();
            if (strS != null) {
                ConcurrentHashMap concurrentHashMap = pcVar.d;
                a aVar = s80.b;
                concurrentHashMap.put(strS, s80.k(s80.N(u80.t(jElapsedRealtime, defpackage.w80.d), s80Var.W())));
            }
        }
        return j03.a;
    }
}
