package ads_mobile_sdk;

import ads_mobile_sdk.gu1;
import ads_mobile_sdk.u24;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class py {
    private final oy a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[u24.a.values().length];
            a = iArr;
            try {
                iArr[u24.a.j.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[u24.a.i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[u24.a.g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[u24.a.q.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[u24.a.s.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[u24.a.o.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[u24.a.h.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[u24.a.e.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[u24.a.r.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[u24.a.t.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[u24.a.f.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[u24.a.k.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private py(oy oyVar) {
        oy oyVar2 = (oy) yh1.a(oyVar, "output");
        this.a = oyVar2;
        oyVar2.a = this;
    }

    private void B(int i, List<Long> list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.j(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.a.l(i, 2);
        int iE = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iE += oy.e(list.get(i3).longValue());
        }
        this.a.p(iE);
        while (i2 < list.size()) {
            this.a.k(list.get(i2).longValue());
            i2++;
        }
    }

    private <V> void a(int i, gu1.a<Integer, V> aVar, Map<Integer, V> map) {
        int size = map.size();
        int[] iArr = new int[size];
        Iterator<Integer> it = map.keySet().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            iArr[i2] = it.next().intValue();
            i2++;
        }
        Arrays.sort(iArr);
        for (int i3 = 0; i3 < size; i3++) {
            int i4 = iArr[i3];
            V v = map.get(Integer.valueOf(i4));
            this.a.l(i, 2);
            this.a.p(gu1.a(aVar, Integer.valueOf(i4), v));
            gu1.a(this.a, aVar, Integer.valueOf(i4), v);
        }
    }

    private void b(int i, List<Boolean> list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.b(i, list.get(i2).booleanValue());
                i2++;
            }
            return;
        }
        this.a.l(i, 2);
        int iA = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iA += oy.a(list.get(i3).booleanValue());
        }
        this.a.p(iA);
        while (i2 < list.size()) {
            this.a.b(list.get(i2).booleanValue());
            i2++;
        }
    }

    private <K, V> void c(int i, gu1.a<K, V> aVar, Map<K, V> map) {
        switch (a.a[aVar.a.ordinal()]) {
            case 1:
                V v = map.get(Boolean.FALSE);
                if (v != null) {
                    a(i, false, v, aVar);
                }
                V v2 = map.get(Boolean.TRUE);
                if (v2 != null) {
                    a(i, true, v2, aVar);
                    break;
                }
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                a(i, aVar, map);
                break;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                b(i, aVar, map);
                break;
            case 12:
                d(i, aVar, map);
                break;
            default:
                kn.a("does not support key type: ".concat(String.valueOf(aVar.a)));
                break;
        }
    }

    private void d(int i, List<Double> list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.b(i, list.get(i2).doubleValue());
                i2++;
            }
            return;
        }
        this.a.l(i, 2);
        int iA = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iA += oy.a(list.get(i3).doubleValue());
        }
        this.a.p(iA);
        while (i2 < list.size()) {
            this.a.b(list.get(i2).doubleValue());
            i2++;
        }
    }

    private void e(int i, xh1 xh1Var, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < xh1Var.size()) {
                this.a.k(i, xh1Var.c(i2));
                i2++;
            }
            return;
        }
        this.a.l(i, 2);
        int iG = 0;
        for (int i3 = 0; i3 < xh1Var.size(); i3++) {
            iG += oy.g(xh1Var.c(i3));
        }
        this.a.p(iG);
        while (i2 < xh1Var.size()) {
            this.a.o(xh1Var.c(i2));
            i2++;
        }
    }

    private void f(int i, List<Integer> list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.g(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.a.l(i, 2);
        int iA = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iA += oy.a(list.get(i3).intValue());
        }
        this.a.p(iA);
        while (i2 < list.size()) {
            this.a.k(list.get(i2).intValue());
            i2++;
        }
    }

    private void h(int i, List<Integer> list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.h(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.a.l(i, 2);
        int iB = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iB += oy.b(list.get(i3).intValue());
        }
        this.a.p(iB);
        while (i2 < list.size()) {
            this.a.l(list.get(i2).intValue());
            i2++;
        }
    }

    private void j(int i, List<Long> list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.f(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.a.l(i, 2);
        int iA = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iA += oy.a(list.get(i3).longValue());
        }
        this.a.p(iA);
        while (i2 < list.size()) {
            this.a.g(list.get(i2).longValue());
            i2++;
        }
    }

    private void l(int i, List<Float> list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.b(i, list.get(i2).floatValue());
                i2++;
            }
            return;
        }
        this.a.l(i, 2);
        int iA = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iA += oy.a(list.get(i3).floatValue());
        }
        this.a.p(iA);
        while (i2 < list.size()) {
            this.a.b(list.get(i2).floatValue());
            i2++;
        }
    }

    private void n(int i, List<Integer> list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.i(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.a.l(i, 2);
        int iC = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iC += oy.c(list.get(i3).intValue());
        }
        this.a.p(iC);
        while (i2 < list.size()) {
            this.a.m(list.get(i2).intValue());
            i2++;
        }
    }

    private void p(int i, List<Long> list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.g(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.a.l(i, 2);
        int iB = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iB += oy.b(list.get(i3).longValue());
        }
        this.a.p(iB);
        while (i2 < list.size()) {
            this.a.h(list.get(i2).longValue());
            i2++;
        }
    }

    private void r(int i, List<Integer> list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.j(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.a.l(i, 2);
        int iF = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iF += oy.f(list.get(i3).intValue());
        }
        this.a.p(iF);
        while (i2 < list.size()) {
            this.a.n(list.get(i2).intValue());
            i2++;
        }
    }

    private void t(int i, List<Long> list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.h(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.a.l(i, 2);
        int iC = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iC += oy.c(list.get(i3).longValue());
        }
        this.a.p(iC);
        while (i2 < list.size()) {
            this.a.i(list.get(i2).longValue());
            i2++;
        }
    }

    private void x(int i, List<Long> list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.i(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.a.l(i, 2);
        int iD = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iD += oy.d(list.get(i3).longValue());
        }
        this.a.p(iD);
        while (i2 < list.size()) {
            this.a.j(list.get(i2).longValue());
            i2++;
        }
    }

    public void A(int i, List<Long> list, boolean z) {
        if (list instanceof au1) {
            e(i, (au1) list, z);
        } else {
            B(i, list, z);
        }
    }

    public void g(int i, List<Integer> list, boolean z) {
        if (list instanceof xh1) {
            b(i, (xh1) list, z);
        } else {
            h(i, list, z);
        }
    }

    public void i(int i, List<Long> list, boolean z) {
        if (list instanceof au1) {
            a(i, (au1) list, z);
        } else {
            j(i, list, z);
        }
    }

    public void k(int i, List<Float> list, boolean z) {
        if (!(list instanceof ic)) {
            l(i, list, z);
        } else {
            defpackage.ae3.a(list);
            a(i, (ic) null, z);
        }
    }

    public void m(int i, List<Integer> list, boolean z) {
        if (list instanceof xh1) {
            c(i, (xh1) list, z);
        } else {
            n(i, list, z);
        }
    }

    public void o(int i, List<Long> list, boolean z) {
        if (list instanceof au1) {
            b(i, (au1) list, z);
        } else {
            p(i, list, z);
        }
    }

    public void q(int i, List<Integer> list, boolean z) {
        if (list instanceof xh1) {
            d(i, (xh1) list, z);
        } else {
            r(i, list, z);
        }
    }

    public void s(int i, List<Long> list, boolean z) {
        if (list instanceof au1) {
            c(i, (au1) list, z);
        } else {
            t(i, list, z);
        }
    }

    public void u(int i, List<Integer> list, boolean z) {
        if (list instanceof xh1) {
            e(i, (xh1) list, z);
        } else {
            v(i, list, z);
        }
    }

    public void v(int i, List<Integer> list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.k(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.a.l(i, 2);
        int iG = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iG += oy.g(list.get(i3).intValue());
        }
        this.a.p(iG);
        while (i2 < list.size()) {
            this.a.o(list.get(i2).intValue());
            i2++;
        }
    }

    public void w(int i, List<Long> list, boolean z) {
        if (list instanceof au1) {
            d(i, (au1) list, z);
        } else {
            x(i, list, z);
        }
    }

    public void y(int i, List<Integer> list, boolean z) {
        if (list instanceof xh1) {
            f(i, (xh1) list, z);
        } else {
            z(i, list, z);
        }
    }

    public void z(int i, List<Integer> list, boolean z) {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.a.m(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.a.l(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += oy.i(list.get(i4).intValue());
        }
        this.a.p(i3);
        while (i2 < list.size()) {
            this.a.p(list.get(i2).intValue());
            i2++;
        }
    }

    public void c(int i, int i2) {
        this.a.i(i, i2);
    }

    private void c(int i, xh1 xh1Var, boolean z) {
        int i2 = 0;
        if (z) {
            this.a.l(i, 2);
            int iC = 0;
            for (int i3 = 0; i3 < xh1Var.size(); i3++) {
                iC += oy.c(xh1Var.c(i3));
            }
            this.a.p(iC);
            while (i2 < xh1Var.size()) {
                this.a.m(xh1Var.c(i2));
                i2++;
            }
            return;
        }
        while (i2 < xh1Var.size()) {
            this.a.i(i, xh1Var.c(i2));
            i2++;
        }
    }

    public <K, V> void e(int i, gu1.a<K, V> aVar, Map<K, V> map) {
        if (this.a.c()) {
            c(i, aVar, map);
            return;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.a.l(i, 2);
            this.a.p(gu1.a(aVar, entry.getKey(), entry.getValue()));
            gu1.a(this.a, aVar, entry.getKey(), entry.getValue());
        }
    }

    public void c(int i, long j) {
        this.a.h(i, j);
    }

    private void c(int i, au1 au1Var, boolean z) {
        int i2 = 0;
        if (z) {
            this.a.l(i, 2);
            int iC = 0;
            for (int i3 = 0; i3 < au1Var.size(); i3++) {
                iC += oy.c(au1Var.f(i3));
            }
            this.a.p(iC);
            while (i2 < au1Var.size()) {
                this.a.i(au1Var.f(i2));
                i2++;
            }
            return;
        }
        while (i2 < au1Var.size()) {
            this.a.h(i, au1Var.f(i2));
            i2++;
        }
    }

    public void e(int i, int i2) {
        this.a.k(i, i2);
    }

    public void e(int i, List<Integer> list, boolean z) {
        if (list instanceof xh1) {
            a(i, (xh1) list, z);
        } else {
            f(i, list, z);
        }
    }

    public void e(int i, long j) {
        this.a.j(i, j);
    }

    private void e(int i, au1 au1Var, boolean z) {
        int i2 = 0;
        if (z) {
            this.a.l(i, 2);
            int iE = 0;
            for (int i3 = 0; i3 < au1Var.size(); i3++) {
                iE += oy.e(au1Var.f(i3));
            }
            this.a.p(iE);
            while (i2 < au1Var.size()) {
                this.a.k(au1Var.f(i2));
                i2++;
            }
            return;
        }
        while (i2 < au1Var.size()) {
            this.a.j(i, au1Var.f(i2));
            i2++;
        }
    }

    public void c(int i, List<Double> list, boolean z) {
        if (list instanceof u3) {
            defpackage.ae3.a(list);
            a(i, (u3) null, z);
        } else {
            d(i, list, z);
        }
    }

    public void a(int i, boolean z) {
        this.a.b(i, z);
    }

    public void a(int i, List<Boolean> list, boolean z) {
        if (list instanceof q4) {
            defpackage.ae3.a(list);
            a(i, (q4) null, z);
        } else {
            b(i, list, z);
        }
    }

    private void a(int i, q4 q4Var, boolean z) {
        if (z) {
            this.a.l(i, 2);
            throw null;
        }
        throw null;
    }

    private <V> void b(int i, gu1.a<Long, V> aVar, Map<Long, V> map) {
        int size = map.size();
        long[] jArr = new long[size];
        Iterator<Long> it = map.keySet().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            jArr[i2] = it.next().longValue();
            i2++;
        }
        Arrays.sort(jArr);
        for (int i3 = 0; i3 < size; i3++) {
            long j = jArr[i3];
            V v = map.get(Long.valueOf(j));
            this.a.l(i, 2);
            this.a.p(gu1.a(aVar, Long.valueOf(j), v));
            gu1.a(this.a, aVar, Long.valueOf(j), v);
        }
    }

    private <V> void d(int i, gu1.a<String, V> aVar, Map<String, V> map) {
        int size = map.size();
        String[] strArr = new String[size];
        Iterator<String> it = map.keySet().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            strArr[i2] = it.next();
            i2++;
        }
        Arrays.sort(strArr);
        for (int i3 = 0; i3 < size; i3++) {
            String str = strArr[i3];
            V v = map.get(str);
            this.a.l(i, 2);
            this.a.p(gu1.a(aVar, str, v));
            gu1.a(this.a, aVar, str, v);
        }
    }

    public void f(int i, int i2) {
        this.a.m(i, i2);
    }

    private void f(int i, xh1 xh1Var, boolean z) {
        int i2 = 0;
        if (z) {
            this.a.l(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < xh1Var.size(); i4++) {
                i3 += oy.i(xh1Var.c(i4));
            }
            this.a.p(i3);
            while (i2 < xh1Var.size()) {
                this.a.p(xh1Var.c(i2));
                i2++;
            }
            return;
        }
        while (i2 < xh1Var.size()) {
            this.a.m(i, xh1Var.c(i2));
            i2++;
        }
    }

    public void a(int i, du duVar) {
        this.a.c(i, duVar);
    }

    public void a(int i, List<du> list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.a.c(i, list.get(i2));
        }
    }

    private <V> void a(int i, boolean z, V v, gu1.a<Boolean, V> aVar) {
        this.a.l(i, 2);
        this.a.p(gu1.a(aVar, Boolean.valueOf(z), v));
        gu1.a(this.a, aVar, Boolean.valueOf(z), v);
    }

    public static py a(oy oyVar) {
        Object obj = oyVar.a;
        if (obj != null) {
            return (py) obj;
        }
        return new py(oyVar);
    }

    public void b(int i, int i2) {
        this.a.h(i, i2);
    }

    public void d(int i, int i2) {
        this.a.j(i, i2);
    }

    private void b(int i, xh1 xh1Var, boolean z) {
        int i2 = 0;
        if (z) {
            this.a.l(i, 2);
            int iB = 0;
            for (int i3 = 0; i3 < xh1Var.size(); i3++) {
                iB += oy.b(xh1Var.c(i3));
            }
            this.a.p(iB);
            while (i2 < xh1Var.size()) {
                this.a.l(xh1Var.c(i2));
                i2++;
            }
            return;
        }
        while (i2 < xh1Var.size()) {
            this.a.h(i, xh1Var.c(i2));
            i2++;
        }
    }

    private void d(int i, xh1 xh1Var, boolean z) {
        int i2 = 0;
        if (z) {
            this.a.l(i, 2);
            int iF = 0;
            for (int i3 = 0; i3 < xh1Var.size(); i3++) {
                iF += oy.f(xh1Var.c(i3));
            }
            this.a.p(iF);
            while (i2 < xh1Var.size()) {
                this.a.n(xh1Var.c(i2));
                i2++;
            }
            return;
        }
        while (i2 < xh1Var.size()) {
            this.a.j(i, xh1Var.c(i2));
            i2++;
        }
    }

    public void a(int i, double d) {
        this.a.b(i, d);
    }

    private void a(int i, u3 u3Var, boolean z) {
        if (z) {
            this.a.l(i, 2);
            throw null;
        }
        throw null;
    }

    @Deprecated
    public void a(int i) {
        this.a.l(i, 4);
    }

    public void a(int i, int i2) {
        this.a.g(i, i2);
    }

    private void a(int i, xh1 xh1Var, boolean z) {
        int i2 = 0;
        if (z) {
            this.a.l(i, 2);
            int iA = 0;
            for (int i3 = 0; i3 < xh1Var.size(); i3++) {
                iA += oy.a(xh1Var.c(i3));
            }
            this.a.p(iA);
            while (i2 < xh1Var.size()) {
                this.a.k(xh1Var.c(i2));
                i2++;
            }
            return;
        }
        while (i2 < xh1Var.size()) {
            this.a.g(i, xh1Var.c(i2));
            i2++;
        }
    }

    public void b(int i, long j) {
        this.a.g(i, j);
    }

    public void d(int i, long j) {
        this.a.i(i, j);
    }

    private void b(int i, au1 au1Var, boolean z) {
        int i2 = 0;
        if (z) {
            this.a.l(i, 2);
            int iB = 0;
            for (int i3 = 0; i3 < au1Var.size(); i3++) {
                iB += oy.b(au1Var.f(i3));
            }
            this.a.p(iB);
            while (i2 < au1Var.size()) {
                this.a.h(au1Var.f(i2));
                i2++;
            }
            return;
        }
        while (i2 < au1Var.size()) {
            this.a.g(i, au1Var.f(i2));
            i2++;
        }
    }

    private void d(int i, au1 au1Var, boolean z) {
        int i2 = 0;
        if (z) {
            this.a.l(i, 2);
            int iD = 0;
            for (int i3 = 0; i3 < au1Var.size(); i3++) {
                iD += oy.d(au1Var.f(i3));
            }
            this.a.p(iD);
            while (i2 < au1Var.size()) {
                this.a.j(au1Var.f(i2));
                i2++;
            }
            return;
        }
        while (i2 < au1Var.size()) {
            this.a.i(i, au1Var.f(i2));
            i2++;
        }
    }

    public void a(int i, long j) {
        this.a.f(i, j);
    }

    private void a(int i, au1 au1Var, boolean z) {
        int i2 = 0;
        if (z) {
            this.a.l(i, 2);
            int iA = 0;
            for (int i3 = 0; i3 < au1Var.size(); i3++) {
                iA += oy.a(au1Var.f(i3));
            }
            this.a.p(iA);
            while (i2 < au1Var.size()) {
                this.a.g(au1Var.f(i2));
                i2++;
            }
            return;
        }
        while (i2 < au1Var.size()) {
            this.a.f(i, au1Var.f(i2));
            i2++;
        }
    }

    public void b(int i, Object obj, vc vcVar) {
        f fVar = (f) obj;
        this.a.l(i, 2);
        this.a.p(fVar.a(vcVar));
        vcVar.a((Object) fVar, this);
    }

    public void b(int i, List<?> list, vc vcVar) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            b(i, list.get(i2), vcVar);
        }
    }

    @Deprecated
    public void b(int i) {
        this.a.l(i, 3);
    }

    public void b(int i, List<String> list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.a.b(i, list.get(i2));
        }
    }

    public void a(int i, float f) {
        this.a.b(i, f);
    }

    private void a(int i, ic icVar, boolean z) {
        if (z) {
            this.a.l(i, 2);
            throw null;
        }
        throw null;
    }

    public void a(int i, Object obj, vc vcVar) {
        this.a.l(i, 3);
        vcVar.a(obj, this);
        this.a.l(i, 4);
    }

    public void a(int i, List<?> list, vc vcVar) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            a(i, list.get(i2), vcVar);
        }
    }

    public final void a(int i, Object obj) {
        boolean z = obj instanceof du;
        oy oyVar = this.a;
        if (z) {
            oyVar.d(i, (du) obj);
        } else {
            oyVar.b(i, (eo) obj);
        }
    }

    public void a(int i, String str) {
        this.a.b(i, str);
    }
}
