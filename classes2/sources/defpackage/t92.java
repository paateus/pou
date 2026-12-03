package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract /* synthetic */ class t92 {
    public static final y61 a(l61 l61Var, List list, List list2) {
        if (vz0.a(l61Var, g12.b(Collection.class)) ? true : vz0.a(l61Var, g12.b(List.class)) ? true : vz0.a(l61Var, g12.b(List.class)) ? true : vz0.a(l61Var, g12.b(ArrayList.class))) {
            return new ej((y61) list2.get(0));
        }
        if (vz0.a(l61Var, g12.b(HashSet.class))) {
            return new nt0((y61) list2.get(0));
        }
        if (vz0.a(l61Var, g12.b(Set.class)) ? true : vz0.a(l61Var, g12.b(Set.class)) ? true : vz0.a(l61Var, g12.b(LinkedHashSet.class))) {
            return new q91((y61) list2.get(0));
        }
        if (vz0.a(l61Var, g12.b(HashMap.class))) {
            return new lt0((y61) list2.get(0), (y61) list2.get(1));
        }
        if (vz0.a(l61Var, g12.b(Map.class)) ? true : vz0.a(l61Var, g12.b(Map.class)) ? true : vz0.a(l61Var, g12.b(LinkedHashMap.class))) {
            return new o91((y61) list2.get(0), (y61) list2.get(1));
        }
        if (vz0.a(l61Var, g12.b(Map.Entry.class))) {
            return co.j((y61) list2.get(0), (y61) list2.get(1));
        }
        if (vz0.a(l61Var, g12.b(lo1.class))) {
            return co.l((y61) list2.get(0), (y61) list2.get(1));
        }
        if (vz0.a(l61Var, g12.b(lx2.class))) {
            return co.n((y61) list2.get(0), (y61) list2.get(1), (y61) list2.get(2));
        }
        if (!gs1.l(l61Var)) {
            return null;
        }
        m61 m61VarE = ((z61) list.get(0)).e();
        m61VarE.getClass();
        return co.a((l61) m61VarE, (y61) list2.get(0));
    }

    public static final y61 b(l61 l61Var, List list) {
        Object[] array = list.toArray(new y61[0]);
        array.getClass();
        y61[] y61VarArr = (y61[]) array;
        return gs1.c(l61Var, (y61[]) Arrays.copyOf(y61VarArr, y61VarArr.length));
    }

    public static final y61 c(y61 y61Var, boolean z) {
        if (z) {
            return co.s(y61Var);
        }
        y61Var.getClass();
        return y61Var;
    }

    public static final y61 d(l61 l61Var, List list, List list2) {
        l61Var.getClass();
        list.getClass();
        list2.getClass();
        y61 y61VarA = a(l61Var, list, list2);
        return y61VarA == null ? b(l61Var, list2) : y61VarA;
    }

    public static final y61 e(u92 u92Var, z61 z61Var) {
        u92Var.getClass();
        z61Var.getClass();
        y61 y61VarF = f(u92Var, z61Var, true);
        if (y61VarF != null) {
            return y61VarF;
        }
        gs1.m(js1.c(z61Var));
        jb4.a();
        return null;
    }

    public static final y61 f(u92 u92Var, z61 z61Var, boolean z) {
        y61 y61VarA;
        y61 y61VarB;
        l61 l61VarC = js1.c(z61Var);
        boolean zB = z61Var.b();
        List listD = z61Var.d();
        ArrayList arrayList = new ArrayList(uv.w(listD, 10));
        Iterator it = listD.iterator();
        while (it.hasNext()) {
            z61 z61VarA = ((a71) it.next()).a();
            if (z61VarA == null) {
                dn1.a("Star projections in type arguments are not allowed, but had ", z61Var);
                return null;
            }
            arrayList.add(z61VarA);
        }
        if (arrayList.isEmpty()) {
            y61VarA = r92.a(l61VarC, zB);
        } else {
            Object objB = r92.b(l61VarC, arrayList, zB);
            if (!z) {
                if (l32.e(objB) == null) {
                    y61VarA = (y61) objB;
                }
                return null;
            }
            if (l32.g(objB)) {
                objB = null;
            }
            y61VarA = (y61) objB;
        }
        if (y61VarA != null) {
            return y61VarA;
        }
        if (arrayList.isEmpty()) {
            y61VarB = u92.c(u92Var, l61VarC, null, 2, null);
        } else {
            List listE = s92.e(u92Var, arrayList, z);
            if (listE == null) {
                return null;
            }
            y61 y61VarA2 = s92.a(l61VarC, arrayList, listE);
            y61VarB = y61VarA2 == null ? u92Var.b(l61VarC, listE) : y61VarA2;
        }
        if (y61VarB != null) {
            return c(y61VarB, zB);
        }
        return null;
    }

    public static final y61 g(l61 l61Var) {
        l61Var.getClass();
        y61 y61VarB = gs1.b(l61Var);
        return y61VarB == null ? hx1.b(l61Var) : y61VarB;
    }

    public static final y61 h(u92 u92Var, z61 z61Var) {
        u92Var.getClass();
        z61Var.getClass();
        return f(u92Var, z61Var, false);
    }

    public static final List i(u92 u92Var, List list, boolean z) {
        u92Var.getClass();
        list.getClass();
        if (z) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(uv.w(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(s92.b(u92Var, (z61) it.next()));
            }
            return arrayList;
        }
        List list3 = list;
        ArrayList arrayList2 = new ArrayList(uv.w(list3, 10));
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            y61 y61VarD = s92.d(u92Var, (z61) it2.next());
            if (y61VarD == null) {
                return null;
            }
            arrayList2.add(y61VarD);
        }
        return arrayList2;
    }
}
