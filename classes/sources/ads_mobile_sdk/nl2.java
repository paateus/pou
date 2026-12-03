package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.fz3;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class nl2 extends t71 implements nm0 {
    public final /* synthetic */ List a;
    public final /* synthetic */ e12 b;
    public final /* synthetic */ e12 c;
    public final /* synthetic */ j53 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ im2 f;
    public final /* synthetic */ long g;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nl2(ArrayList arrayList, e12 e12Var, e12 e12Var2, j53 j53Var, String str, im2 im2Var, long j, boolean z) {
        super(1);
        this.a = arrayList;
        this.b = e12Var;
        this.c = e12Var2;
        this.d = j53Var;
        this.e = str;
        this.f = im2Var;
        this.g = j;
        this.h = z;
    }

    public final Object invoke(Object obj) {
        ArrayList arrayList;
        o1 o1Var = (o1) obj;
        o1Var.getClass();
        this.a.clear();
        this.b.a = null;
        this.c.a = null;
        String strName = this.d.name();
        rx0 rx0Var = (rx0) o1Var.A().get(strName);
        if (rx0Var == null) {
            this.c.a = mm2.MISS_REASON_EMPTY;
            return o1Var;
        }
        j9 j9Var = (j9) rx0Var.v().get(this.e);
        if (j9Var == null) {
            this.c.a = mm2.MISS_REASON_EMPTY;
            return o1Var;
        }
        j9 j9Var2 = (j9) this.f.a(cc1.f(xx2.a(this.e, j9Var)), this.g, this.a).get(this.e);
        List<d9> listY = j9Var2 != null ? j9Var2.y() : null;
        if (listY == null) {
            listY = tv.l();
        }
        e12 e12Var = this.c;
        e12 e12Var2 = this.b;
        boolean z = this.h;
        String str = this.e;
        long j = this.g;
        vz0.a aVarU = o1Var.u();
        aVarU.getClass();
        uf ufVar = (uf) aVarU;
        ufVar.getClass();
        if (listY.isEmpty()) {
            e12Var.a = mm2.MISS_REASON_EXPIRED;
            vz0.a aVarU2 = rx0Var.u();
            aVarU2.getClass();
            uj ujVar = (uj) aVarU2;
            ujVar.getClass();
            Map mapM = ujVar.m();
            mapM.getClass();
            new no0(mapM);
            str.getClass();
            ujVar.h(str);
            vz0 vz0VarB = ujVar.b();
            vz0VarB.getClass();
            rx0 rx0Var2 = (rx0) vz0VarB;
            if (rx0Var2.v().isEmpty()) {
                Map mapR = ufVar.r();
                mapR.getClass();
                new no0(mapR);
                strName.getClass();
                ufVar.j(strName);
            } else {
                Map mapR2 = ufVar.r();
                mapR2.getClass();
                new no0(mapR2);
                strName.getClass();
                ufVar.l(strName, rx0Var2);
            }
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listY) {
                if (((d9) obj2).y() == b9.AVAILABLE) {
                    arrayList2.add(obj2);
                }
            }
            List listP0 = bw.p0(arrayList2, new fz3());
            if (listP0.isEmpty()) {
                e12Var.a = mm2.MISS_REASON_EMPTY;
                Map mapR3 = ufVar.r();
                mapR3.getClass();
                new no0(mapR3);
                vz0.a aVarU3 = rx0Var.u();
                aVarU3.getClass();
                uj ujVar2 = (uj) aVarU3;
                ujVar2.getClass();
                Map mapM2 = ujVar2.m();
                mapM2.getClass();
                new no0(mapM2);
                vz0.a aVarU4 = j9Var.u();
                aVarU4.getClass();
                x9 x9Var = (x9) aVarU4;
                x9Var.getClass();
                List listN = x9Var.n();
                listN.getClass();
                new lo0(listN);
                x9Var.m();
                List listN2 = x9Var.n();
                listN2.getClass();
                new lo0(listN2);
                x9Var.l(listY);
                x9Var.i(j);
                vz0 vz0VarB2 = x9Var.b();
                vz0VarB2.getClass();
                j9 j9Var3 = (j9) vz0VarB2;
                str.getClass();
                j9Var3.getClass();
                ujVar2.i(str, j9Var3);
                vz0 vz0VarB3 = ujVar2.b();
                vz0VarB3.getClass();
                rx0 rx0Var3 = (rx0) vz0VarB3;
                strName.getClass();
                rx0Var3.getClass();
                ufVar.l(strName, rx0Var3);
            } else {
                d9 d9Var = (d9) bw.U(listP0);
                e12Var2.a = d9Var;
                if (z) {
                    arrayList = new ArrayList();
                    for (Object obj3 : listY) {
                        if (((d9) obj3) != d9Var) {
                            arrayList.add(obj3);
                        }
                    }
                } else {
                    arrayList = new ArrayList(uv.w(listY, 10));
                    for (d9 d9Var2 : listY) {
                        if (d9Var2 == d9Var) {
                            d9Var2.getClass();
                            vz0.a aVarU5 = d9Var2.u();
                            aVarU5.getClass();
                            c2 c2Var = (c2) aVarU5;
                            c2Var.getClass();
                            b9 b9Var = b9.READ;
                            b9Var.getClass();
                            c2Var.i(b9Var);
                            vz0 vz0VarB4 = c2Var.b();
                            vz0VarB4.getClass();
                            d9Var2 = (d9) vz0VarB4;
                        }
                        arrayList.add(d9Var2);
                    }
                }
                vz0.a aVarU6 = rx0Var.u();
                aVarU6.getClass();
                uj ujVar3 = (uj) aVarU6;
                ujVar3.getClass();
                if (arrayList.isEmpty()) {
                    Map mapM3 = ujVar3.m();
                    mapM3.getClass();
                    new no0(mapM3);
                    str.getClass();
                    ujVar3.h(str);
                } else {
                    Map mapM4 = ujVar3.m();
                    mapM4.getClass();
                    new no0(mapM4);
                    vz0.a aVarU7 = j9Var.u();
                    aVarU7.getClass();
                    x9 x9Var2 = (x9) aVarU7;
                    x9Var2.getClass();
                    List listN3 = x9Var2.n();
                    listN3.getClass();
                    new lo0(listN3);
                    x9Var2.m();
                    List listN4 = x9Var2.n();
                    listN4.getClass();
                    new lo0(listN4);
                    x9Var2.l(arrayList);
                    x9Var2.i(j);
                    vz0 vz0VarB5 = x9Var2.b();
                    vz0VarB5.getClass();
                    j9 j9Var4 = (j9) vz0VarB5;
                    str.getClass();
                    j9Var4.getClass();
                    ujVar3.i(str, j9Var4);
                }
                vz0 vz0VarB6 = ujVar3.b();
                vz0VarB6.getClass();
                rx0 rx0Var4 = (rx0) vz0VarB6;
                if (rx0Var4.v().isEmpty()) {
                    Map mapR4 = ufVar.r();
                    mapR4.getClass();
                    new no0(mapR4);
                    strName.getClass();
                    ufVar.j(strName);
                } else {
                    Map mapR5 = ufVar.r();
                    mapR5.getClass();
                    new no0(mapR5);
                    strName.getClass();
                    ufVar.l(strName, rx0Var4);
                }
            }
        }
        vz0 vz0VarB7 = ufVar.b();
        vz0VarB7.getClass();
        return (o1) vz0VarB7;
    }
}
