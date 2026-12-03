package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class em2 extends t71 implements nm0 {
    public static final em2 a = new em2();

    public em2() {
        super(1);
    }

    public final Object invoke(Object obj) {
        o1 o1Var = (o1) obj;
        o1Var.getClass();
        Collection collectionValues = o1Var.A().values();
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                Collection collectionValues2 = ((rx0) it.next()).v().values();
                if (!(collectionValues2 instanceof Collection) || !collectionValues2.isEmpty()) {
                    Iterator it2 = collectionValues2.iterator();
                    while (it2.hasNext()) {
                        List listY = ((j9) it2.next()).y();
                        listY.getClass();
                        if (!(listY instanceof Collection) || !listY.isEmpty()) {
                            Iterator it3 = listY.iterator();
                            while (it3.hasNext()) {
                                if (((d9) it3.next()).y() != b9.AVAILABLE) {
                                    vz0.a aVarU = o1Var.u();
                                    aVarU.getClass();
                                    uf ufVar = (uf) aVarU;
                                    ufVar.getClass();
                                    Map mapR = ufVar.r();
                                    mapR.getClass();
                                    for (String str : bw.v0(new no0(mapR).keySet())) {
                                        Map mapR2 = ufVar.r();
                                        mapR2.getClass();
                                        rx0 rx0Var = (rx0) new no0(mapR2).get(str);
                                        if (rx0Var != null) {
                                            Map mapR3 = ufVar.r();
                                            mapR3.getClass();
                                            new no0(mapR3);
                                            vz0.a aVarU2 = rx0Var.u();
                                            aVarU2.getClass();
                                            uj ujVar = (uj) aVarU2;
                                            ujVar.getClass();
                                            Map mapM = ujVar.m();
                                            mapM.getClass();
                                            for (String str2 : bw.v0(new no0(mapM).keySet())) {
                                                Map mapM2 = ujVar.m();
                                                mapM2.getClass();
                                                j9 j9Var = (j9) new no0(mapM2).get(str2);
                                                if (j9Var != null) {
                                                    Map mapM3 = ujVar.m();
                                                    mapM3.getClass();
                                                    new no0(mapM3);
                                                    vz0.a aVarU3 = j9Var.u();
                                                    aVarU3.getClass();
                                                    x9 x9Var = (x9) aVarU3;
                                                    x9Var.getClass();
                                                    List listN = x9Var.n();
                                                    listN.getClass();
                                                    Iterator it4 = new lo0(listN).iterator();
                                                    int i = 0;
                                                    while (it4.hasNext()) {
                                                        int i2 = i + 1;
                                                        d9 d9Var = (d9) it4.next();
                                                        b9 b9VarY = d9Var.y();
                                                        b9 b9Var = b9.AVAILABLE;
                                                        if (b9VarY != b9Var) {
                                                            List listN2 = x9Var.n();
                                                            listN2.getClass();
                                                            new lo0(listN2);
                                                            vz0.a aVarU4 = d9Var.u();
                                                            aVarU4.getClass();
                                                            c2 c2Var = (c2) aVarU4;
                                                            c2Var.getClass();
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
                                                    str2.getClass();
                                                    j9Var2.getClass();
                                                    ujVar.i(str2, j9Var2);
                                                }
                                            }
                                            vz0 vz0VarB3 = ujVar.b();
                                            vz0VarB3.getClass();
                                            rx0 rx0Var2 = (rx0) vz0VarB3;
                                            str.getClass();
                                            rx0Var2.getClass();
                                            ufVar.l(str, rx0Var2);
                                        }
                                    }
                                    vz0 vz0VarB4 = ufVar.b();
                                    vz0VarB4.getClass();
                                    return (o1) vz0VarB4;
                                }
                            }
                        }
                    }
                }
            }
        }
        return o1Var;
    }
}
