package ads_mobile_sdk;

import android.os.Bundle;
import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import defpackage.bz3;
import defpackage.gb4;
import defpackage.ja4;
import defpackage.s84;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class x13 extends l13 {
    public final gb4 n;
    public final boolean o;
    public final md1 p;
    public final pb q;

    /* JADX WARN: Illegal instructions before constructor call */
    public x13(gb4 gb4Var, ks3 ks3Var, BaseRequest baseRequest, j53 j53Var, long j, int i, i2 i2Var, zy zyVar, ec3 ec3Var, String str, boolean z, md1 md1Var, pb pbVar, defpackage.vl3 vl3Var) {
        gb4Var.getClass();
        ks3Var.getClass();
        baseRequest.getClass();
        j53Var.getClass();
        i2Var.getClass();
        zyVar.getClass();
        ec3Var.getClass();
        str.getClass();
        md1Var.getClass();
        pbVar.getClass();
        vl3Var.getClass();
        Object obj = vl3Var.get();
        obj.getClass();
        super(ks3Var, baseRequest, j53Var, j, i, i2Var, zyVar, ec3Var, str, (eo2) obj);
        this.n = gb4Var;
        this.o = z;
        this.p = md1Var;
        this.q = pbVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00f5, code lost:
    
        if (r12 == r0) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ads_mobile_sdk.n2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(boolean z, r10 r10Var) throws ok1 {
        w13 w13Var;
        if (r10Var instanceof w13) {
            w13Var = (w13) r10Var;
            int i = w13Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                w13Var.c = i - Integer.MIN_VALUE;
            } else {
                w13Var = new w13(this, r10Var);
            }
        }
        Object objA = w13Var.a;
        Object objF = xz0.f();
        int i2 = w13Var.c;
        if (i2 == 0) {
            n32.b(objA);
            ds1 ds1Var = ds1.a;
            String strA = ds1.a(this.f.c, "pubid");
            strA.getClass();
            this.l = strA;
            h();
            Bundle bundleG = g();
            bundleG.getClass();
            Map mapX = dc1.x(this.b.r());
            mapX.put("com.google.ads.mediation.admob.AdMobAdapter", bundleG);
            gb4 gb4Var = this.n;
            AdRequest adRequestA = a(bundleG, mapX);
            j53 j53Var = this.c;
            ks3 ks3Var = this.a;
            boolean z2 = this.o;
            m13 m13Var = this.m;
            md1 md1Var = this.p;
            pb pbVar = this.q;
            w13Var.c = 1;
            qg0 qg0Var = (qg0) ((s84) ((wo1) gb4Var).a.get());
            qg0Var.getClass();
            qg0Var.c = adRequestA;
            objA = ((si1) ((bz3) ((qg0) ((s84) ((qg0) ((s84) ((qg0) ((s84) ((qg0) ((s84) ((qg0) ((s84) ((qg0) ((s84) ((qg0) ((s84) ((qg0) ((s84) ((qg0) ((s84) qg0Var.a(j53Var))).a(ks3Var.a))).a(ks3Var.b))).a(z2))).a(m13Var))).b(true))).a(md1Var))).a(pbVar))).c(false))).a().D0.get())).a(w13Var);
            if (objA != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(objA);
            ja4 ja4Var = (ja4) ((defpackage.lo1) objA).a();
            if (ja4Var instanceof q01) {
                return new q01(rh0.w(ja4Var));
            }
            if (ja4Var instanceof i01) {
                return ja4Var;
            }
            defpackage.iq3.a();
            return null;
        }
        n32.b(objA);
        w13Var.c = 2;
        objA = rh0.r((mh0) objA, w13Var);
    }
}
