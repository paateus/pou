package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.la4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class am2 extends t71 implements nm0 {
    public final /* synthetic */ List a;
    public final /* synthetic */ im2 b;
    public final /* synthetic */ j53 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;
    public final /* synthetic */ String g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public am2(ArrayList arrayList, im2 im2Var, j53 j53Var, long j, String str, String str2, String str3) {
        super(1);
        this.a = arrayList;
        this.b = im2Var;
        this.c = j53Var;
        this.d = j;
        this.e = str;
        this.f = str2;
        this.g = str3;
    }

    /* JADX WARN: Finally extract failed */
    public final Object invoke(Object obj) {
        boolean z;
        int i;
        Object next;
        j9 j9Var;
        rr3 rr3VarA;
        boolean z2;
        Object objRemove;
        Object next2;
        Object next3;
        om2 om2Var;
        o1 o1Var = (o1) obj;
        o1Var.getClass();
        this.a.clear();
        im2 im2Var = this.b;
        j53 j53Var = this.c;
        long j = this.d;
        List list = this.a;
        im2Var.getClass();
        String strName = j53Var.name();
        rx0 rx0VarW = (rx0) o1Var.A().get(strName);
        if (rx0VarW == null) {
            rx0VarW = rx0.w();
        }
        Map mapV = rx0VarW.v();
        mapV.getClass();
        LinkedHashMap linkedHashMapA = im2Var.a(mapV, j, list);
        vz0.a aVarU = o1Var.u();
        aVarU.getClass();
        uf ufVar = (uf) aVarU;
        ufVar.getClass();
        if (linkedHashMapA.isEmpty()) {
            Map mapR = ufVar.r();
            mapR.getClass();
            new no0(mapR);
            strName.getClass();
            ufVar.j(strName);
        } else {
            Map mapR2 = ufVar.r();
            mapR2.getClass();
            new no0(mapR2);
            uj ujVarX = rx0.x();
            ujVarX.getClass();
            ujVarX.getClass();
            Map mapM = ujVarX.m();
            mapM.getClass();
            new no0(mapM);
            ujVarX.j(linkedHashMapA);
            vz0 vz0VarB = ujVarX.b();
            vz0VarB.getClass();
            rx0 rx0Var = (rx0) vz0VarB;
            strName.getClass();
            rx0Var.getClass();
            ufVar.l(strName, rx0Var);
        }
        vz0 vz0VarB2 = ufVar.b();
        vz0VarB2.getClass();
        o1 o1VarA = (o1) vz0VarB2;
        boolean z3 = true;
        int iA = im2Var.a(j53Var) - 1;
        String strName2 = j53Var.name();
        rx0 rx0Var2 = (rx0) o1VarA.A().get(strName2);
        if (rx0Var2 == null) {
            z = true;
            i = 0;
        } else {
            Map mapV2 = rx0Var2.v();
            mapV2.getClass();
            Map mapX = dc1.x(mapV2);
            while (true) {
                Iterator it = mapX.values().iterator();
                int iX = 0;
                while (it.hasNext()) {
                    iX += ((j9) it.next()).x();
                }
                if (iX <= iA || mapX.isEmpty()) {
                    break;
                }
                Iterator it2 = mapX.entrySet().iterator();
                if (it2.hasNext()) {
                    next = it2.next();
                    if (it2.hasNext()) {
                        long jW = ((j9) ((Map.Entry) next).getValue()).w();
                        do {
                            Object next4 = it2.next();
                            long jW2 = ((j9) ((Map.Entry) next4).getValue()).w();
                            if (jW > jW2) {
                                next = next4;
                                jW = jW2;
                            }
                        } while (it2.hasNext());
                    }
                } else {
                    next = null;
                }
                Map.Entry entry = (Map.Entry) next;
                String str = entry != null ? (String) entry.getKey() : null;
                if (str == null || (j9Var = (j9) mapX.get(str)) == null) {
                    break;
                }
                s11 s11Var = s11.CUI_NAME_PERSISTENT_CACHE_EVICT;
                WeakHashMap weakHashMap = hs3.a;
                rr3VarA = hs3.a(s11Var, tv.l(), z3);
                try {
                    if (j9Var.x() > 0) {
                        List listY = j9Var.y();
                        listY.getClass();
                        Iterator it3 = listY.iterator();
                        if (it3.hasNext()) {
                            next2 = it3.next();
                            if (it3.hasNext()) {
                                long jW3 = ((d9) next2).w();
                                do {
                                    Object next5 = it3.next();
                                    long jW4 = ((d9) next5).w();
                                    if (jW3 > jW4) {
                                        next2 = next5;
                                        jW3 = jW4;
                                    }
                                } while (it3.hasNext());
                            }
                        } else {
                            next2 = null;
                        }
                        d9 d9Var = (d9) next2;
                        List listY2 = j9Var.y();
                        listY2.getClass();
                        z2 = z3;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : listY2) {
                            if (((d9) obj2) != d9Var) {
                                arrayList.add(obj2);
                            }
                        }
                        if (arrayList.isEmpty()) {
                            mapX.remove(str);
                        } else {
                            vz0.a aVarU2 = j9Var.u();
                            aVarU2.getClass();
                            x9 x9Var = (x9) aVarU2;
                            x9Var.getClass();
                            List listN = x9Var.n();
                            listN.getClass();
                            new lo0(listN);
                            x9Var.m();
                            List listN2 = x9Var.n();
                            listN2.getClass();
                            new lo0(listN2);
                            x9Var.l(arrayList);
                            vz0 vz0VarB3 = x9Var.b();
                            vz0VarB3.getClass();
                            mapX.put(str, (j9) vz0VarB3);
                        }
                        if (d9Var != null) {
                            String strX = d9Var.x();
                            strX.getClass();
                            objRemove = Boolean.valueOf(list.add(strX));
                        } else {
                            objRemove = null;
                        }
                    } else {
                        z2 = z3;
                        objRemove = mapX.remove(str);
                    }
                    if (objRemove instanceof i01) {
                        xs3.a((i01) objRemove, false);
                    }
                    fu.a(rr3VarA, (Throwable) null);
                    z3 = z2;
                } catch (Throwable th) {
                    try {
                        rr3VarA.b(th);
                        if (th instanceof la4) {
                            throw th;
                        }
                        if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                            rr3VarA.a(th);
                        }
                        if (th instanceof dw2) {
                            throw new i21((dw2) th);
                        }
                        if (th instanceof CancellationException) {
                            throw new wz0(th);
                        }
                        if (th instanceof w01) {
                            throw th;
                        }
                        throw new b01(th);
                    } finally {
                    }
                }
            }
            z = z3;
            i = 0;
            vz0.a aVarU3 = o1VarA.u();
            aVarU3.getClass();
            uf ufVar2 = (uf) aVarU3;
            ufVar2.getClass();
            if (mapX.isEmpty()) {
                Map mapR3 = ufVar2.r();
                mapR3.getClass();
                new no0(mapR3);
                strName2.getClass();
                ufVar2.j(strName2);
            } else {
                Map mapR4 = ufVar2.r();
                mapR4.getClass();
                new no0(mapR4);
                vz0.a aVarU4 = rx0Var2.u();
                aVarU4.getClass();
                uj ujVar = (uj) aVarU4;
                ujVar.getClass();
                Map mapM2 = ujVar.m();
                mapM2.getClass();
                new no0(mapM2);
                ujVar.l();
                Map mapM3 = ujVar.m();
                mapM3.getClass();
                new no0(mapM3);
                ujVar.j(mapX);
                vz0 vz0VarB4 = ujVar.b();
                vz0VarB4.getClass();
                rx0 rx0Var3 = (rx0) vz0VarB4;
                strName2.getClass();
                rx0Var3.getClass();
                ufVar2.l(strName2, rx0Var3);
            }
            vz0 vz0VarB5 = ufVar2.b();
            vz0VarB5.getClass();
            o1VarA = (o1) vz0VarB5;
        }
        defpackage.cj3 cj3Var = im2Var.c;
        cj3Var.getClass();
        int iIntValue = ((Number) cj3Var.a("gads:pc:max_total_cached_ads", 10, yr.f)).intValue() - 1;
        while (true) {
            Iterator it4 = o1VarA.A().values().iterator();
            int i2 = i;
            while (it4.hasNext()) {
                Iterator it5 = ((rx0) it4.next()).v().values().iterator();
                int iX2 = i;
                while (it5.hasNext()) {
                    iX2 += ((j9) it5.next()).x();
                }
                i2 += iX2;
            }
            if (i2 <= iIntValue) {
                break;
            }
            Set<Map.Entry> setEntrySet = o1VarA.A().entrySet();
            ArrayList arrayList2 = new ArrayList();
            for (Map.Entry entry2 : setEntrySet) {
                String str2 = (String) entry2.getKey();
                Set<Map.Entry> setEntrySet2 = ((rx0) entry2.getValue()).v().entrySet();
                ArrayList arrayList3 = new ArrayList();
                for (Map.Entry entry3 : setEntrySet2) {
                    String str3 = (String) entry3.getKey();
                    List listY3 = ((j9) entry3.getValue()).y();
                    listY3.getClass();
                    ArrayList arrayList4 = new ArrayList(uv.w(listY3, 10));
                    Iterator it6 = listY3.iterator();
                    while (it6.hasNext()) {
                        arrayList4.add(new lx2(str2, str3, (d9) it6.next()));
                    }
                    yv.B(arrayList3, arrayList4);
                }
                yv.B(arrayList2, arrayList3);
            }
            Iterator it7 = arrayList2.iterator();
            if (it7.hasNext()) {
                next3 = it7.next();
                if (it7.hasNext()) {
                    long jW5 = ((d9) ((lx2) next3).c()).w();
                    do {
                        Object next6 = it7.next();
                        long jW6 = ((d9) ((lx2) next6).c()).w();
                        if (jW5 > jW6) {
                            next3 = next6;
                            jW5 = jW6;
                        }
                    } while (it7.hasNext());
                }
            } else {
                next3 = null;
            }
            lx2 lx2Var = (lx2) next3;
            if (lx2Var == null) {
                om2Var = null;
            } else {
                String strX2 = ((d9) lx2Var.c()).x();
                strX2.getClass();
                Object objA = lx2Var.a();
                objA.getClass();
                defpackage.aq3 aq3Var = j53.b;
                j53 j53Var2 = (j53) Enum.valueOf(j53.class, (String) objA);
                Object objB = lx2Var.b();
                objB.getClass();
                om2Var = new om2(strX2, j53Var2, (String) objB);
            }
            if (om2Var == null) {
                break;
            }
            s11 s11Var2 = s11.CUI_NAME_PERSISTENT_CACHE_EVICT;
            WeakHashMap weakHashMap2 = hs3.a;
            boolean z4 = z;
            rr3VarA = hs3.a(s11Var2, tv.l(), z4);
            try {
                o1VarA = im2.a(o1VarA, om2Var.b.name(), om2Var.c, om2Var.a);
                list.add(om2Var.a);
                fu.a(rr3VarA, (Throwable) null);
                z = z4;
            } catch (Throwable th2) {
                try {
                    rr3VarA.b(th2);
                    if (th2 instanceof la4) {
                        throw th2;
                    }
                    if (!(th2 instanceof dw2) && !(th2 instanceof CancellationException)) {
                        rr3VarA.a(th2);
                    }
                    if (th2 instanceof dw2) {
                        throw new i21((dw2) th2);
                    }
                    if (th2 instanceof CancellationException) {
                        throw new wz0(th2);
                    }
                    if (th2 instanceof w01) {
                        throw th2;
                    }
                    throw new b01(th2);
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } finally {
                    }
                }
            }
        }
        im2 im2Var2 = this.b;
        j53 j53Var3 = this.c;
        String str4 = this.e;
        String str5 = this.f;
        String str6 = this.g;
        long j2 = this.d;
        im2Var2.getClass();
        String strName3 = j53Var3.name();
        rx0 rx0VarW2 = (rx0) o1VarA.A().get(strName3);
        if (rx0VarW2 == null) {
            rx0VarW2 = rx0.w();
        }
        c2 c2VarZ = d9.z();
        c2VarZ.getClass();
        c2VarZ.getClass();
        str5.getClass();
        c2VarZ.l(str5);
        c2VarZ.h(j2);
        str6.getClass();
        c2VarZ.j(str6);
        b9 b9Var = b9.AVAILABLE;
        b9Var.getClass();
        c2VarZ.i(b9Var);
        vz0 vz0VarB6 = c2VarZ.b();
        vz0VarB6.getClass();
        d9 d9Var2 = (d9) vz0VarB6;
        vz0.a aVarU5 = o1VarA.u();
        aVarU5.getClass();
        uf ufVar3 = (uf) aVarU5;
        ufVar3.getClass();
        Map mapR5 = ufVar3.r();
        mapR5.getClass();
        new no0(mapR5);
        rx0VarW2.getClass();
        vz0.a aVarU6 = rx0VarW2.u();
        aVarU6.getClass();
        uj ujVar2 = (uj) aVarU6;
        ujVar2.getClass();
        Map mapM4 = ujVar2.m();
        mapM4.getClass();
        j9 j9VarV = (j9) new no0(mapM4).get(str4);
        if (j9VarV == null) {
            j9VarV = j9.v();
        }
        Map mapM5 = ujVar2.m();
        mapM5.getClass();
        new no0(mapM5);
        j9VarV.getClass();
        vz0.a aVarU7 = j9VarV.u();
        aVarU7.getClass();
        x9 x9Var2 = (x9) aVarU7;
        x9Var2.getClass();
        List listN3 = x9Var2.n();
        listN3.getClass();
        new lo0(listN3);
        d9Var2.getClass();
        x9Var2.j(d9Var2);
        x9Var2.i(j2);
        vz0 vz0VarB7 = x9Var2.b();
        vz0VarB7.getClass();
        j9 j9Var2 = (j9) vz0VarB7;
        str4.getClass();
        j9Var2.getClass();
        ujVar2.i(str4, j9Var2);
        vz0 vz0VarB8 = ujVar2.b();
        vz0VarB8.getClass();
        rx0 rx0Var4 = (rx0) vz0VarB8;
        strName3.getClass();
        rx0Var4.getClass();
        ufVar3.l(strName3, rx0Var4);
        vz0 vz0VarB9 = ufVar3.b();
        vz0VarB9.getClass();
        return (o1) vz0VarB9;
    }
}
