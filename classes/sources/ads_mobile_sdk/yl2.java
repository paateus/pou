package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class yl2 extends t71 implements nm0 {
    public final /* synthetic */ om2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yl2(om2 om2Var) {
        super(1);
        this.a = om2Var;
    }

    public final Object invoke(Object obj) {
        j9 j9Var;
        o1 o1Var = (o1) obj;
        o1Var.getClass();
        String strName = this.a.b.name();
        rx0 rx0Var = (rx0) o1Var.A().get(strName);
        if (rx0Var == null || (j9Var = (j9) rx0Var.v().get(this.a.c)) == null) {
            return o1Var;
        }
        om2 om2Var = this.a;
        vz0.a aVarU = o1Var.u();
        aVarU.getClass();
        uf ufVar = (uf) aVarU;
        ufVar.getClass();
        Map mapR = ufVar.r();
        mapR.getClass();
        new no0(mapR);
        vz0.a aVarU2 = rx0Var.u();
        aVarU2.getClass();
        uj ujVar = (uj) aVarU2;
        ujVar.getClass();
        Map mapM = ujVar.m();
        mapM.getClass();
        new no0(mapM);
        String str = om2Var.c;
        vz0.a aVarU3 = j9Var.u();
        aVarU3.getClass();
        x9 x9Var = (x9) aVarU3;
        x9Var.getClass();
        List listN = x9Var.n();
        listN.getClass();
        int i = 0;
        for (Object obj2 : new lo0(listN)) {
            int i2 = i + 1;
            if (i < 0) {
                tv.v();
            }
            d9 d9Var = (d9) obj2;
            if (vz0.a(d9Var.x(), om2Var.a) && d9Var.y() == b9.READ) {
                List listN2 = x9Var.n();
                listN2.getClass();
                new lo0(listN2);
                vz0.a aVarU4 = d9Var.u();
                aVarU4.getClass();
                c2 c2Var = (c2) aVarU4;
                c2Var.getClass();
                b9 b9Var = b9.AVAILABLE;
                b9Var.getClass();
                c2Var.i(b9Var);
                j03 j03Var = j03.a;
                vz0 vz0VarB = c2Var.b();
                vz0VarB.getClass();
                d9 d9Var2 = (d9) vz0VarB;
                d9Var2.getClass();
                x9Var.h(i, d9Var2);
            }
            i = i2;
        }
        vz0 vz0VarB2 = x9Var.b();
        vz0VarB2.getClass();
        j9 j9Var2 = (j9) vz0VarB2;
        str.getClass();
        j9Var2.getClass();
        ujVar.i(str, j9Var2);
        vz0 vz0VarB3 = ujVar.b();
        vz0VarB3.getClass();
        rx0 rx0Var2 = (rx0) vz0VarB3;
        strName.getClass();
        rx0Var2.getClass();
        ufVar.l(strName, rx0Var2);
        vz0 vz0VarB4 = ufVar.b();
        vz0VarB4.getClass();
        return (o1) vz0VarB4;
    }
}
