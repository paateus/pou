package com.google.android.gms.internal.consent_sdk;

import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzsc {
    public static final zzsp a;

    static {
        int i = zzpc.a;
        a = new zzsr();
    }

    public static void A(int i, List list, zztb zztbVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.J(i, list, z);
    }

    public static void B(int i, List list, zztb zztbVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.j(i, list, z);
    }

    public static void C(int i, List list, zztb zztbVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.n(i, list, z);
    }

    public static void D(int i, List list, zztb zztbVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.l(i, list, z);
    }

    public static void E(int i, List list, zztb zztbVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.r(i, list, z);
    }

    public static void a(int i, List list, zztb zztbVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.v(i, list, z);
    }

    public static void b(int i, List list, zztb zztbVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.D(i, list, z);
    }

    public static void c(int i, List list, zztb zztbVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.p(i, list, z);
    }

    public static void d(int i, List list, zztb zztbVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.e(i, list, z);
    }

    public static boolean e(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int f(int i, zzrq zzrqVar, zzsa zzsaVar) {
        int iD = zzpv.d(i << 3);
        return iD + iD + ((zzpa) zzrqVar).d(zzsaVar);
    }

    public static int g(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzqn)) {
            int iE = 0;
            while (i < size) {
                iE += zzpv.e(((Integer) list.get(i)).intValue());
                i++;
            }
            return iE;
        }
        zzqn zzqnVar = (zzqn) list;
        int iE2 = 0;
        while (i < size) {
            iE2 += zzpv.e(zzqnVar.d(i));
            i++;
        }
        return iE2;
    }

    public static int h(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzpv.d(i << 3) + 4);
    }

    public static int i(List list) {
        return list.size() * 4;
    }

    public static int j(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzpv.d(i << 3) + 8);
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
        if (!(list instanceof zzqn)) {
            int iE = 0;
            while (i < size) {
                iE += zzpv.e(((Integer) list.get(i)).intValue());
                i++;
            }
            return iE;
        }
        zzqn zzqnVar = (zzqn) list;
        int iE2 = 0;
        while (i < size) {
            iE2 += zzpv.e(zzqnVar.d(i));
            i++;
        }
        return iE2;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzre)) {
            int iE = 0;
            while (i < size) {
                iE += zzpv.e(((Long) list.get(i)).longValue());
                i++;
            }
            return iE;
        }
        zzre zzreVar = (zzre) list;
        int iE2 = 0;
        while (i < size) {
            iE2 += zzpv.e(zzreVar.d(i));
            i++;
        }
        return iE2;
    }

    public static int n(int i, Object obj, zzsa zzsaVar) {
        int iD;
        int iD2;
        int iD3;
        int i2 = i << 3;
        if (obj instanceof zzra) {
            iD = zzpv.d(i2);
            iD2 = ((zzra) obj).a();
            iD3 = zzpv.d(iD2);
        } else {
            iD = zzpv.d(i2);
            iD2 = ((zzpa) obj).d(zzsaVar);
            iD3 = zzpv.d(iD2);
        }
        return iD + iD3 + iD2;
    }

    public static int o(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzqn)) {
            int iD = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iD += zzpv.d((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
            return iD;
        }
        zzqn zzqnVar = (zzqn) list;
        int iD2 = 0;
        while (i < size) {
            int iD3 = zzqnVar.d(i);
            iD2 += zzpv.d((iD3 >> 31) ^ (iD3 + iD3));
            i++;
        }
        return iD2;
    }

    public static int p(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzre)) {
            int iE = 0;
            while (i < size) {
                long jLongValue = ((Long) list.get(i)).longValue();
                iE += zzpv.e((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i++;
            }
            return iE;
        }
        zzre zzreVar = (zzre) list;
        int iE2 = 0;
        while (i < size) {
            long jD = zzreVar.d(i);
            iE2 += zzpv.e((jD >> 63) ^ (jD + jD));
            i++;
        }
        return iE2;
    }

    public static int q(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzqn)) {
            int iD = 0;
            while (i < size) {
                iD += zzpv.d(((Integer) list.get(i)).intValue());
                i++;
            }
            return iD;
        }
        zzqn zzqnVar = (zzqn) list;
        int iD2 = 0;
        while (i < size) {
            iD2 += zzpv.d(zzqnVar.d(i));
            i++;
        }
        return iD2;
    }

    public static int r(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzre)) {
            int iE = 0;
            while (i < size) {
                iE += zzpv.e(((Long) list.get(i)).longValue());
                i++;
            }
            return iE;
        }
        zzre zzreVar = (zzre) list;
        int iE2 = 0;
        while (i < size) {
            iE2 += zzpv.e(zzreVar.d(i));
            i++;
        }
        return iE2;
    }

    public static zzsp s() {
        return a;
    }

    public static void t(zzqb zzqbVar, Object obj, Object obj2) {
        if (((zzqk) obj2).zzb.a.isEmpty()) {
            return;
        }
        throw null;
    }

    public static void u(zzsp zzspVar, Object obj, Object obj2) {
        zzqm zzqmVar = (zzqm) obj;
        zzsq zzsqVarE = zzqmVar.zzc;
        zzsq zzsqVar = ((zzqm) obj2).zzc;
        if (!zzsq.c().equals(zzsqVar)) {
            if (zzsq.c().equals(zzsqVarE)) {
                zzsqVarE = zzsq.e(zzsqVarE, zzsqVar);
            } else {
                zzsqVarE.d(zzsqVar);
            }
        }
        zzqmVar.zzc = zzsqVarE;
    }

    public static void v(int i, List list, zztb zztbVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.c(i, list, z);
    }

    public static void w(int i, List list, zztb zztbVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.f(i, list, z);
    }

    public static void x(int i, List list, zztb zztbVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.h(i, list, z);
    }

    public static void y(int i, List list, zztb zztbVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.u(i, list, z);
    }

    public static void z(int i, List list, zztb zztbVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztbVar.A(i, list, z);
    }
}
