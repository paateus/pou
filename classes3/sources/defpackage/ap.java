package defpackage;

import defpackage.cp;
import defpackage.h32;
import defpackage.pu0;
import defpackage.tz0;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class ap implements tz0 {
    public static final a b = new a(null);
    public final wo a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b implements cp2 {
        public boolean a;
        public final /* synthetic */ xn b;
        public final /* synthetic */ bp c;
        public final /* synthetic */ wn d;

        public b(xn xnVar, bp bpVar, wn wnVar) {
            this.b = xnVar;
            this.c = bpVar;
            this.d = wnVar;
        }

        @Override // defpackage.cp2, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.a && !l23.s(this, 100, TimeUnit.MILLISECONDS)) {
                this.a = true;
                this.c.abort();
            }
            this.b.close();
        }

        @Override // defpackage.cp2
        public long read(pn pnVar, long j) throws IOException {
            pnVar.getClass();
            try {
                long j2 = this.b.read(pnVar, j);
                if (j2 != -1) {
                    pnVar.h(this.d.i(), pnVar.size() - j2, j2);
                    this.d.S();
                    return j2;
                }
                if (!this.a) {
                    this.a = true;
                    this.d.close();
                }
                return -1L;
            } catch (IOException e) {
                if (this.a) {
                    throw e;
                }
                this.a = true;
                this.c.abort();
                throw e;
            }
        }

        @Override // defpackage.cp2
        public cw2 timeout() {
            return this.b.timeout();
        }
    }

    public ap(wo woVar) {
        this.a = woVar;
    }

    public final h32 a(bp bpVar, h32 h32Var) {
        if (bpVar == null) {
            return h32Var;
        }
        jm2 jm2VarA = bpVar.a();
        i32 i32VarA = h32Var.a();
        i32VarA.getClass();
        b bVar = new b(i32VarA.source(), bpVar, bm1.c(jm2VarA));
        return h32Var.p().b(new x02(h32.k(h32Var, "Content-Type", null, 2, null), h32Var.a().contentLength(), bm1.d(bVar))).c();
    }

    @Override // defpackage.tz0
    public h32 intercept(tz0.a aVar) throws IOException {
        i32 i32VarA;
        i32 i32VarA2;
        aVar.getClass();
        gp gpVarCall = aVar.call();
        wo woVar = this.a;
        h32 h32VarB = woVar == null ? null : woVar.b(aVar.b());
        cp cpVarB = new cp.b(System.currentTimeMillis(), aVar.b(), h32VarB).b();
        t22 t22VarB = cpVarB.b();
        h32 h32VarA = cpVarB.a();
        wo woVar2 = this.a;
        if (woVar2 != null) {
            woVar2.k(cpVarB);
        }
        t02 t02Var = gpVarCall instanceof t02 ? (t02) gpVarCall : null;
        pc0 pc0VarP = t02Var != null ? t02Var.p() : null;
        if (pc0VarP == null) {
            pc0VarP = pc0.b;
        }
        if (h32VarB != null && h32VarA == null && (i32VarA2 = h32VarB.a()) != null) {
            l23.m(i32VarA2);
        }
        if (t22VarB == null && h32VarA == null) {
            h32 h32VarC = new h32.a().s(aVar.b()).q(ny1.HTTP_1_1).g(504).n("Unsatisfiable Request (only-if-cached)").b(l23.c).t(-1L).r(System.currentTimeMillis()).c();
            pc0VarP.A(gpVarCall, h32VarC);
            return h32VarC;
        }
        if (t22VarB == null) {
            h32VarA.getClass();
            h32 h32VarC2 = h32VarA.p().d(b.f(h32VarA)).c();
            pc0VarP.b(gpVarCall, h32VarC2);
            return h32VarC2;
        }
        if (h32VarA != null) {
            pc0VarP.a(gpVarCall, h32VarA);
        } else if (this.a != null) {
            pc0VarP.c(gpVarCall);
        }
        try {
            h32 h32VarA2 = aVar.a(t22VarB);
            if (h32VarA2 == null && h32VarB != null && i32VarA != null) {
            }
            if (h32VarA != null) {
                if (h32VarA2 != null && h32VarA2.e() == 304) {
                    h32.a aVarP = h32VarA.p();
                    a aVar2 = b;
                    h32 h32VarC3 = aVarP.l(aVar2.c(h32VarA.l(), h32VarA2.l())).t(h32VarA2.L()).r(h32VarA2.A()).d(aVar2.f(h32VarA)).o(aVar2.f(h32VarA2)).c();
                    i32 i32VarA3 = h32VarA2.a();
                    i32VarA3.getClass();
                    i32VarA3.close();
                    wo woVar3 = this.a;
                    woVar3.getClass();
                    woVar3.j();
                    this.a.l(h32VarA, h32VarC3);
                    pc0VarP.b(gpVarCall, h32VarC3);
                    return h32VarC3;
                }
                i32 i32VarA4 = h32VarA.a();
                if (i32VarA4 != null) {
                    l23.m(i32VarA4);
                }
            }
            h32VarA2.getClass();
            h32.a aVarP2 = h32VarA2.p();
            a aVar3 = b;
            h32 h32VarC4 = aVarP2.d(aVar3.f(h32VarA)).o(aVar3.f(h32VarA2)).c();
            if (this.a != null) {
                if (ax0.b(h32VarC4) && cp.c.a(h32VarC4, t22VarB)) {
                    h32 h32VarA3 = a(this.a.e(h32VarC4), h32VarC4);
                    if (h32VarA != null) {
                        pc0VarP.c(gpVarCall);
                    }
                    return h32VarA3;
                }
                if (bx0.a.a(t22VarB.h())) {
                    try {
                        this.a.f(t22VarB);
                    } catch (IOException unused) {
                    }
                }
            }
            return h32VarC4;
        } finally {
            if (h32VarB != null && (i32VarA = h32VarB.a()) != null) {
                l23.m(i32VarA);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public final pu0 c(pu0 pu0Var, pu0 pu0Var2) {
            pu0.a aVar = new pu0.a();
            int size = pu0Var.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                int i3 = i2 + 1;
                String strD = pu0Var.d(i2);
                String strG = pu0Var.g(i2);
                if ((!as2.z("Warning", strD, true) || !as2.L(strG, "1", false, 2, (Object) null)) && (d(strD) || !e(strD) || pu0Var2.a(strD) == null)) {
                    aVar.c(strD, strG);
                }
                i2 = i3;
            }
            int size2 = pu0Var2.size();
            while (i < size2) {
                int i4 = i + 1;
                String strD2 = pu0Var2.d(i);
                if (!d(strD2) && e(strD2)) {
                    aVar.c(strD2, pu0Var2.g(i));
                }
                i = i4;
            }
            return aVar.d();
        }

        public final boolean d(String str) {
            return as2.z("Content-Length", str, true) || as2.z("Content-Encoding", str, true) || as2.z("Content-Type", str, true);
        }

        public final boolean e(String str) {
            return (as2.z("Connection", str, true) || as2.z("Keep-Alive", str, true) || as2.z("Proxy-Authenticate", str, true) || as2.z("Proxy-Authorization", str, true) || as2.z("TE", str, true) || as2.z("Trailers", str, true) || as2.z("Transfer-Encoding", str, true) || as2.z("Upgrade", str, true)) ? false : true;
        }

        public final h32 f(h32 h32Var) {
            return (h32Var == null ? null : h32Var.a()) != null ? h32Var.p().b(null).c() : h32Var;
        }

        public a() {
        }
    }
}
