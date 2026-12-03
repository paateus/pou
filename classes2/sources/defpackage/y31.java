package defpackage;

import defpackage.a60;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class y31 {
    public static final a60.a a = new a60.a();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public /* synthetic */ class a extends nn0 implements lm0 {
        public a(Object obj) {
            super(0, obj, y31.class, "buildAlternativeNamesMap", "buildAlternativeNamesMap(Lkotlinx/serialization/descriptors/SerialDescriptor;)Ljava/util/Map;", 1);
        }

        @Override // defpackage.lm0
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public final Map invoke() {
            return y31.a((y82) this.receiver);
        }
    }

    public static final Map a(y82 y82Var) {
        String[] strArrNames;
        y82Var.getClass();
        int iE = y82Var.e();
        Map mapA = null;
        for (int i = 0; i < iE; i++) {
            List listG = y82Var.g(i);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listG) {
                if (obj instanceof x31) {
                    arrayList.add(obj);
                }
            }
            x31 x31Var = (x31) bw.m0(arrayList);
            if (x31Var != null && (strArrNames = x31Var.names()) != null) {
                for (String str : strArrNames) {
                    if (mapA == null) {
                        mapA = z20.a(y82Var.e());
                    }
                    mapA.getClass();
                    b(mapA, y82Var, str, i);
                }
            }
        }
        return mapA == null ? dc1.i() : mapA;
    }

    public static final void b(Map map, y82 y82Var, String str, int i) {
        if (!map.containsKey(str)) {
            map.put(str, Integer.valueOf(i));
            return;
        }
        throw new q31("The suggested name '" + str + "' for property " + y82Var.f(i) + " is already one of the names for property " + y82Var.f(((Number) dc1.j(map, str)).intValue()) + " in " + y82Var);
    }

    public static final a60.a c() {
        return a;
    }

    public static final int d(y82 y82Var, v21 v21Var, String str) {
        y82Var.getClass();
        v21Var.getClass();
        str.getClass();
        int iD = y82Var.d(str);
        if (iD != -3 || !v21Var.e().j()) {
            return iD;
        }
        Integer num = (Integer) ((Map) j41.a(v21Var).b(y82Var, a, new a(y82Var))).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public static final int e(y82 y82Var, v21 v21Var, String str, String str2) {
        y82Var.getClass();
        v21Var.getClass();
        str.getClass();
        str2.getClass();
        int iD = d(y82Var, v21Var, str);
        if (iD != -3) {
            return iD;
        }
        throw new k92(y82Var.a() + " does not contain element with name '" + str + '\'' + str2);
    }

    public static /* synthetic */ int f(y82 y82Var, v21 v21Var, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "";
        }
        return e(y82Var, v21Var, str, str2);
    }
}
