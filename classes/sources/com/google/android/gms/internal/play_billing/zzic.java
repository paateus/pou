package com.google.android.gms.internal.play_billing;

import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzic {
    public static final zziq a;

    static {
        int i = zzfc.a;
        a = new zzis();
    }

    public static void A(int i, List list, zzji zzjiVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjiVar.F(i, list, z);
    }

    public static void B(int i, List list, zzji zzjiVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjiVar.o(i, list, z);
    }

    public static void C(int i, List list, zzji zzjiVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjiVar.B(i, list, z);
    }

    public static void D(int i, List list, zzji zzjiVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjiVar.g(i, list, z);
    }

    public static void E(int i, List list, zzji zzjiVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjiVar.A(i, list, z);
    }

    public static void a(int i, List list, zzji zzjiVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjiVar.I(i, list, z);
    }

    public static void b(int i, List list, zzji zzjiVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjiVar.i(i, list, z);
    }

    public static void c(int i, List list, zzji zzjiVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjiVar.e(i, list, z);
    }

    public static void d(int i, List list, zzji zzjiVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjiVar.K(i, list, z);
    }

    public static boolean e(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int f(int i, zzhr zzhrVar, zzib zzibVar) {
        int iY = zzfx.y(i << 3);
        return iY + iY + ((zzfa) zzhrVar).b(zzibVar);
    }

    public static int g(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzgq)) {
            int iZ = 0;
            while (i < size) {
                iZ += zzfx.z(((Integer) list.get(i)).intValue());
                i++;
            }
            return iZ;
        }
        zzgq zzgqVar = (zzgq) list;
        int iZ2 = 0;
        while (i < size) {
            iZ2 += zzfx.z(zzgqVar.e(i));
            i++;
        }
        return iZ2;
    }

    public static int h(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzfx.y(i << 3) + 4);
    }

    public static int i(List list) {
        return list.size() * 4;
    }

    public static int j(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzfx.y(i << 3) + 8);
    }

    public static int k(List list) {
        return list.size() * 8;
    }

    public static int l(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzgq)) {
            int iZ = 0;
            while (i < size) {
                iZ += zzfx.z(((Integer) list.get(i)).intValue());
                i++;
            }
            return iZ;
        }
        zzgq zzgqVar = (zzgq) list;
        int iZ2 = 0;
        while (i < size) {
            iZ2 += zzfx.z(zzgqVar.e(i));
            i++;
        }
        return iZ2;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzhj)) {
            int iZ = 0;
            while (i < size) {
                iZ += zzfx.z(((Long) list.get(i)).longValue());
                i++;
            }
            return iZ;
        }
        zzhj zzhjVar = (zzhj) list;
        int iZ2 = 0;
        while (i < size) {
            iZ2 += zzfx.z(zzhjVar.e(i));
            i++;
        }
        return iZ2;
    }

    public static int n(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzgq)) {
            int iY = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iY += zzfx.y((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
            return iY;
        }
        zzgq zzgqVar = (zzgq) list;
        int iY2 = 0;
        while (i < size) {
            int iE = zzgqVar.e(i);
            iY2 += zzfx.y((iE >> 31) ^ (iE + iE));
            i++;
        }
        return iY2;
    }

    public static int o(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzhj)) {
            int iZ = 0;
            while (i < size) {
                long jLongValue = ((Long) list.get(i)).longValue();
                iZ += zzfx.z((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i++;
            }
            return iZ;
        }
        zzhj zzhjVar = (zzhj) list;
        int iZ2 = 0;
        while (i < size) {
            long jE = zzhjVar.e(i);
            iZ2 += zzfx.z((jE >> 63) ^ (jE + jE));
            i++;
        }
        return iZ2;
    }

    public static int p(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzgq)) {
            int iY = 0;
            while (i < size) {
                iY += zzfx.y(((Integer) list.get(i)).intValue());
                i++;
            }
            return iY;
        }
        zzgq zzgqVar = (zzgq) list;
        int iY2 = 0;
        while (i < size) {
            iY2 += zzfx.y(zzgqVar.e(i));
            i++;
        }
        return iY2;
    }

    public static int q(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzhj)) {
            int iZ = 0;
            while (i < size) {
                iZ += zzfx.z(((Long) list.get(i)).longValue());
                i++;
            }
            return iZ;
        }
        zzhj zzhjVar = (zzhj) list;
        int iZ2 = 0;
        while (i < size) {
            iZ2 += zzfx.z(zzhjVar.e(i));
            i++;
        }
        return iZ2;
    }

    public static zziq r() {
        return a;
    }

    public static Object s(Object obj, int i, int i2, Object obj2, zziq zziqVar) {
        if (obj2 == null) {
            obj2 = zzis.a(obj);
        }
        ((zzir) obj2).j(i << 3, Long.valueOf(i2));
        return obj2;
    }

    public static void t(zzgd zzgdVar, Object obj, Object obj2) {
        if (((zzgm) obj2).zzb.a.isEmpty()) {
            return;
        }
        throw null;
    }

    public static void u(zziq zziqVar, Object obj, Object obj2) {
        zzgp zzgpVar = (zzgp) obj;
        zzir zzirVarE = zzgpVar.zzc;
        zzir zzirVar = ((zzgp) obj2).zzc;
        if (!zzir.c().equals(zzirVar)) {
            if (zzir.c().equals(zzirVarE)) {
                zzirVarE = zzir.e(zzirVarE, zzirVar);
            } else {
                zzirVarE.d(zzirVar);
            }
        }
        zzgpVar.zzc = zzirVarE;
    }

    public static void v(int i, List list, zzji zzjiVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjiVar.c(i, list, z);
    }

    public static void w(int i, List list, zzji zzjiVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjiVar.f(i, list, z);
    }

    public static void x(int i, List list, zzji zzjiVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjiVar.r(i, list, z);
    }

    public static void y(int i, List list, zzji zzjiVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjiVar.n(i, list, z);
    }

    public static void z(int i, List list, zzji zzjiVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjiVar.x(i, list, z);
    }
}
