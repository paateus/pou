package ads_mobile_sdk;

import defpackage.d94;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.SortedMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class vn implements defpackage.u24 {
    public final d94 a;
    public final ex0 b;
    public final Object c;
    public int d;
    public int e;
    public int f;
    public final SortedMap g;
    public Long h;
    public final Object i;
    public int j;
    public final LinkedHashMap k;
    public final LinkedHashMap l;
    public final Object m;
    public boolean n;
    public long o;

    public vn(ex0 ex0Var, d94 d94Var) {
        d94Var.getClass();
        ex0Var.getClass();
        this.a = d94Var;
        this.b = ex0Var;
        this.c = new Object();
        this.d = -1;
        this.f = -1;
        this.g = cc1.g(new defpackage.lo1[0]);
        this.i = new Object();
        this.k = new LinkedHashMap();
        this.l = new LinkedHashMap();
        this.m = new Object();
        this.o = s80.b.c();
    }

    public final w91 a(String str, Set set) {
        set.getClass();
        synchronized (this.i) {
            int i = this.j;
            this.j = i + 1;
            if (set.isEmpty()) {
                return new w91(Integer.valueOf(i), null, null);
            }
            String strC0 = bw.c0(bw.o0(set), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (nm0) null, 62, (Object) null);
            Integer num = (Integer) this.k.get(strC0);
            int iIntValue = num != null ? num.intValue() : 0;
            this.k.put(strC0, Integer.valueOf(iIntValue + 1));
            if (str == null) {
                return new w91(Integer.valueOf(i), Integer.valueOf(iIntValue), null);
            }
            String str2 = str + "|" + strC0;
            Integer num2 = (Integer) this.l.get(str2);
            int iIntValue2 = num2 != null ? num2.intValue() : 0;
            this.l.put(str2, Integer.valueOf(iIntValue2 + 1));
            return new w91(Integer.valueOf(i), Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
        }
    }

    @Override // defpackage.u24
    public final Object b(long j, r10 r10Var) {
        synchronized (this.m) {
            if (!this.n) {
                return j03.a;
            }
            if (s80.o(j, this.o) < 0) {
                return j03.a;
            }
            boolean z = false;
            this.n = false;
            ex0 ex0Var = this.b;
            ex0Var.getClass();
            if (((Boolean) ex0Var.a("gads:reset_session_counters_on_app_foreground:enabled", Boolean.TRUE, yr.b)).booleanValue()) {
                long jN = s80.N(j, this.o);
                ex0 ex0Var2 = this.b;
                ex0Var2.getClass();
                if (s80.o(jN, ((s80) ex0Var2.a("gads:app_activity_tracker:app_session_timeout_ms", s80.k(u80.s(5, defpackage.w80.f)), yr.j)).W()) > 0) {
                    z = true;
                }
            }
            this.o = j;
            j03 j03Var = j03.a;
            if (!z) {
                return j03Var;
            }
            synchronized (this.c) {
                this.h = null;
                this.f = -1;
            }
            return j03Var;
        }
    }

    @Override // defpackage.u24
    public final Object d(long j, r10 r10Var) {
        synchronized (this.m) {
            if (this.n) {
                return j03.a;
            }
            if (s80.o(j, this.o) < 0) {
                return j03.a;
            }
            this.n = true;
            this.o = j;
            return j03.a;
        }
    }
}
