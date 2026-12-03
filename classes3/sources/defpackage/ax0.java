package defpackage;

import defpackage.uo;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class ax0 {
    public static final uo a;
    public static final uo b;

    static {
        uo.a aVar = uo.d;
        a = aVar.d("\"\\");
        b = aVar.d("\t ,=");
    }

    public static final List a(pu0 pu0Var, String str) {
        pu0Var.getClass();
        str.getClass();
        ArrayList arrayList = new ArrayList();
        int size = pu0Var.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            if (as2.z(str, pu0Var.d(i), true)) {
                try {
                    c(new pn().d0(pu0Var.g(i)), arrayList);
                } catch (EOFException e) {
                    ds1.a.g().k("Unable to parse challenge", 5, e);
                }
            }
            i = i2;
        }
        return arrayList;
    }

    public static final boolean b(h32 h32Var) {
        h32Var.getClass();
        if (vz0.a(h32Var.G().h(), "HEAD")) {
            return false;
        }
        int iE = h32Var.e();
        return (((iE >= 100 && iE < 200) || iE == 204 || iE == 304) && l23.v(h32Var) == -1 && !as2.z("chunked", h32.k(h32Var, "Transfer-Encoding", null, 2, null), true)) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0079, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0079, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(pn pnVar, List list) throws EOFException {
        String strE;
        int iL;
        LinkedHashMap linkedHashMap;
        while (true) {
            String strE2 = null;
            while (true) {
                if (strE2 == null) {
                    g(pnVar);
                    strE2 = e(pnVar);
                    if (strE2 == null) {
                        return;
                    }
                }
                boolean zG = g(pnVar);
                strE = e(pnVar);
                if (strE == null) {
                    if (pnVar.K()) {
                        list.add(new yr(strE2, dc1.i()));
                        return;
                    }
                    return;
                }
                iL = l23.L(pnVar, (byte) 61);
                boolean zG2 = g(pnVar);
                if (zG || (!zG2 && !pnVar.K())) {
                    linkedHashMap = new LinkedHashMap();
                    int iL2 = iL + l23.L(pnVar, (byte) 61);
                    while (true) {
                        if (strE == null) {
                            strE = e(pnVar);
                            if (g(pnVar)) {
                                break;
                            }
                            iL2 = l23.L(pnVar, (byte) 61);
                            if (iL2 != 0) {
                                break;
                            }
                            if (iL2 > 1 || g(pnVar)) {
                                return;
                            }
                            String strD = h(pnVar, (byte) 34) ? d(pnVar) : e(pnVar);
                            if (strD == null || ((String) linkedHashMap.put(strE, strD)) != null) {
                                return;
                            }
                            if (!g(pnVar) && !pnVar.K()) {
                                return;
                            } else {
                                strE = null;
                            }
                        } else if (iL2 != 0) {
                        }
                    }
                }
                list.add(new yr(strE2, linkedHashMap));
                strE2 = strE;
            }
            Map mapSingletonMap = Collections.singletonMap(null, vz0.h(strE, as2.D("=", iL)));
            mapSingletonMap.getClass();
            list.add(new yr(strE2, mapSingletonMap));
        }
    }

    public static final String d(pn pnVar) throws EOFException {
        if (pnVar.readByte() != 34) {
            kn.a("Failed requirement.");
            return null;
        }
        pn pnVar2 = new pn();
        while (true) {
            long jP = pnVar.p(a);
            if (jP == -1) {
                return null;
            }
            if (pnVar.m(jP) == 34) {
                pnVar2.m0(pnVar, jP);
                pnVar.readByte();
                return pnVar2.O();
            }
            if (pnVar.size() == jP + 1) {
                return null;
            }
            pnVar2.m0(pnVar, jP);
            pnVar.readByte();
            pnVar2.m0(pnVar, 1L);
        }
    }

    public static final String e(pn pnVar) {
        long jP = pnVar.p(b);
        if (jP == -1) {
            jP = pnVar.size();
        }
        if (jP != 0) {
            return pnVar.Q(jP);
        }
        return null;
    }

    public static final void f(w10 w10Var, ex0 ex0Var, pu0 pu0Var) {
        w10Var.getClass();
        ex0Var.getClass();
        pu0Var.getClass();
        if (w10Var == w10.b) {
            return;
        }
        List listE = v10.j.e(ex0Var, pu0Var);
        if (listE.isEmpty()) {
            return;
        }
        w10Var.a(ex0Var, listE);
    }

    public static final boolean g(pn pnVar) throws EOFException {
        boolean z = false;
        while (!pnVar.K()) {
            byte bM = pnVar.m(0L);
            if (bM == 44) {
                pnVar.readByte();
                z = true;
            } else {
                if (bM != 32 && bM != 9) {
                    break;
                }
                pnVar.readByte();
            }
        }
        return z;
    }

    public static final boolean h(pn pnVar, byte b2) {
        return !pnVar.K() && pnVar.m(0L) == b2;
    }
}
