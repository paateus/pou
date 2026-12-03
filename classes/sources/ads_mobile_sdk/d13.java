package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.AdUnitQualitySignals;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.AppStats;
import defpackage.z54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d13 implements z54 {
    public final pc a;
    public final BaseRequest b;
    public final qn c;
    public final AppStats d;

    public d13(pc pcVar, BaseRequest baseRequest, qn qnVar, AppStats appStats) {
        pcVar.getClass();
        baseRequest.getClass();
        qnVar.getClass();
        appStats.getClass();
        this.a = pcVar;
        this.b = baseRequest;
        this.c = qnVar;
        this.d = appStats;
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.QUALITY;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    @Override // defpackage.z54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(r10 r10Var) {
        Integer num;
        String strS;
        long jW;
        pc pcVar = this.a;
        String strS2 = this.b.s();
        if (strS2 != null) {
            num = (Integer) pcVar.b.get(strS2);
            if (num == null) {
            }
            int iIntValue = num.intValue();
            pc pcVar2 = this.a;
            strS = this.b.s();
            if (strS == null) {
                s80 s80Var = (s80) pcVar2.d.get(strS);
                if (s80Var != null) {
                    jW = s80Var.W();
                }
                return new q01(new c13(this.d, this.c.f.get(), new AdUnitQualitySignals(fn.c(iIntValue), fn.d(s80.y(jW)))));
            }
            pcVar2.getClass();
            jW = pc.e;
            return new q01(new c13(this.d, this.c.f.get(), new AdUnitQualitySignals(fn.c(iIntValue), fn.d(s80.y(jW)))));
        }
        pcVar.getClass();
        num = 0;
        int iIntValue2 = num.intValue();
        pc pcVar22 = this.a;
        strS = this.b.s();
        if (strS == null) {
        }
        jW = pc.e;
        return new q01(new c13(this.d, this.c.f.get(), new AdUnitQualitySignals(fn.c(iIntValue2), fn.d(s80.y(jW)))));
    }
}
