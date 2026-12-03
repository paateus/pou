package defpackage;

import defpackage.ds1;
import defpackage.h32;
import defpackage.pu0;
import defpackage.s60;
import defpackage.t22;
import defpackage.uo;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class wo implements Closeable, Flushable {
    public static final b g = new b(null);
    public final s60 a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends i32 {
        public final s60.d d;
        public final String e;
        public final String f;
        public final xn g;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: wo$a$a, reason: collision with other inner class name */
        public static final class C0024a extends ak0 {
            public final /* synthetic */ cp2 b;
            public final /* synthetic */ a c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0024a(cp2 cp2Var, a aVar) {
                super(cp2Var);
                this.b = cp2Var;
                this.c = aVar;
            }

            @Override // defpackage.ak0, defpackage.cp2, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                this.c.c().close();
                super.close();
            }
        }

        public a(s60.d dVar, String str, String str2) {
            dVar.getClass();
            this.d = dVar;
            this.e = str;
            this.f = str2;
            this.g = bm1.d(new C0024a(dVar.b(1), this));
        }

        public final s60.d c() {
            return this.d;
        }

        @Override // defpackage.i32
        public long contentLength() {
            String str = this.f;
            if (str == null) {
                return -1L;
            }
            return l23.V(str, -1L);
        }

        @Override // defpackage.i32
        public nd1 contentType() {
            String str = this.e;
            if (str == null) {
                return null;
            }
            return nd1.e.b(str);
        }

        @Override // defpackage.i32
        public xn source() {
            return this.g;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class d implements bp {
        public final s60.b a;
        public final jm2 b;
        public final jm2 c;
        public boolean d;
        public final /* synthetic */ wo e;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class a extends zj0 {
            public final /* synthetic */ wo b;
            public final /* synthetic */ d c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(wo woVar, d dVar, jm2 jm2Var) {
                super(jm2Var);
                this.b = woVar;
                this.c = dVar;
            }

            @Override // defpackage.zj0, defpackage.jm2, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                wo woVar = this.b;
                d dVar = this.c;
                synchronized (woVar) {
                    if (dVar.c()) {
                        return;
                    }
                    dVar.d(true);
                    woVar.h(woVar.d() + 1);
                    super.close();
                    this.c.a.b();
                }
            }
        }

        public d(wo woVar, s60.b bVar) {
            woVar.getClass();
            bVar.getClass();
            this.e = woVar;
            this.a = bVar;
            jm2 jm2VarF = bVar.f(1);
            this.b = jm2VarF;
            this.c = new a(woVar, this, jm2VarF);
        }

        @Override // defpackage.bp
        public jm2 a() {
            return this.c;
        }

        @Override // defpackage.bp
        public void abort() throws IOException {
            wo woVar = this.e;
            synchronized (woVar) {
                if (c()) {
                    return;
                }
                d(true);
                woVar.g(woVar.c() + 1);
                l23.m(this.b);
                try {
                    this.a.a();
                } catch (IOException unused) {
                }
            }
        }

        public final boolean c() {
            return this.d;
        }

        public final void d(boolean z) {
            this.d = z;
        }
    }

    public wo(File file, long j, eg0 eg0Var) {
        file.getClass();
        eg0Var.getClass();
        this.a = new s60(eg0Var, file, 201105, 2, j, uu2.i);
    }

    public final void a(s60.b bVar) {
        if (bVar == null) {
            return;
        }
        try {
            bVar.a();
        } catch (IOException unused) {
        }
    }

    public final h32 b(t22 t22Var) throws IOException {
        t22Var.getClass();
        try {
            s60.d dVarO = this.a.o(g.b(t22Var.j()));
            if (dVarO == null) {
                return null;
            }
            try {
                c cVar = new c(dVarO.b(0));
                h32 h32VarD = cVar.d(dVarO);
                if (cVar.b(t22Var, h32VarD)) {
                    return h32VarD;
                }
                i32 i32VarA = h32VarD.a();
                if (i32VarA != null) {
                    l23.m(i32VarA);
                }
                return null;
            } catch (IOException unused) {
                l23.m(dVarO);
                return null;
            }
        } catch (IOException unused2) {
        }
    }

    public final int c() {
        return this.c;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    public final int d() {
        return this.b;
    }

    public final bp e(h32 h32Var) {
        s60.b bVarN;
        h32Var.getClass();
        String strH = h32Var.G().h();
        if (bx0.a.a(h32Var.G().h())) {
            try {
                f(h32Var.G());
            } catch (IOException unused) {
            }
            return null;
        }
        if (!vz0.a(strH, "GET")) {
            return null;
        }
        b bVar = g;
        if (bVar.a(h32Var)) {
            return null;
        }
        c cVar = new c(h32Var);
        try {
            bVarN = s60.n(this.a, bVar.b(h32Var.G().j()), 0L, 2, null);
            if (bVarN == null) {
                return null;
            }
            try {
                cVar.f(bVarN);
                return new d(this, bVarN);
            } catch (IOException unused2) {
                a(bVarN);
                return null;
            }
        } catch (IOException unused3) {
            bVarN = null;
        }
    }

    public final void f(t22 t22Var) {
        t22Var.getClass();
        this.a.h0(g.b(t22Var.j()));
    }

    @Override // java.io.Flushable
    public void flush() {
        this.a.flush();
    }

    public final void g(int i) {
        this.c = i;
    }

    public final void h(int i) {
        this.b = i;
    }

    public final synchronized void j() {
        this.e++;
    }

    public final synchronized void k(cp cpVar) {
        try {
            cpVar.getClass();
            this.f++;
            if (cpVar.b() != null) {
                this.d++;
            } else if (cpVar.a() != null) {
                this.e++;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void l(h32 h32Var, h32 h32Var2) {
        s60.b bVarA;
        h32Var.getClass();
        h32Var2.getClass();
        c cVar = new c(h32Var2);
        i32 i32VarA = h32Var.a();
        if (i32VarA == null) {
            vo.a("null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody");
            return;
        }
        try {
            bVarA = ((a) i32VarA).c().a();
            if (bVarA == null) {
                return;
            }
            try {
                cVar.f(bVarA);
                bVarA.b();
            } catch (IOException unused) {
                a(bVarA);
            }
        } catch (IOException unused2) {
            bVarA = null;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class c {
        public static final a k = new a(null);
        public static final String l;
        public static final String m;
        public final ex0 a;
        public final pu0 b;
        public final String c;
        public final ny1 d;
        public final int e;
        public final String f;
        public final pu0 g;
        public final ht0 h;
        public final long i;
        public final long j;

        static {
            ds1.a aVar = ds1.a;
            l = vz0.h(aVar.g().g(), "-Sent-Millis");
            m = vz0.h(aVar.g().g(), "-Received-Millis");
        }

        public c(cp2 cp2Var) {
            cp2Var.getClass();
            try {
                xn xnVarD = bm1.d(cp2Var);
                String strT0 = xnVarD.t0();
                ex0 ex0VarF = ex0.k.f(strT0);
                if (ex0VarF == null) {
                    IOException iOException = new IOException(vz0.h("Cache corruption for ", strT0));
                    ds1.a.g().k("cache corruption", 5, iOException);
                    throw iOException;
                }
                this.a = ex0VarF;
                this.c = xnVarD.t0();
                pu0.a aVar = new pu0.a();
                int iC = wo.g.c(xnVarD);
                int i = 0;
                int i2 = 0;
                while (i2 < iC) {
                    i2++;
                    aVar.b(xnVarD.t0());
                }
                this.b = aVar.d();
                hq2 hq2VarA = hq2.d.a(xnVarD.t0());
                this.d = hq2VarA.a;
                this.e = hq2VarA.b;
                this.f = hq2VarA.c;
                pu0.a aVar2 = new pu0.a();
                int iC2 = wo.g.c(xnVarD);
                while (i < iC2) {
                    i++;
                    aVar2.b(xnVarD.t0());
                }
                String str = l;
                String strE = aVar2.e(str);
                String str2 = m;
                String strE2 = aVar2.e(str2);
                aVar2.g(str);
                aVar2.g(str2);
                long j = 0;
                this.i = strE == null ? 0L : Long.parseLong(strE);
                if (strE2 != null) {
                    j = Long.parseLong(strE2);
                }
                this.j = j;
                this.g = aVar2.d();
                if (a()) {
                    String strT02 = xnVarD.t0();
                    if (strT02.length() > 0) {
                        throw new IOException("expected \"\" but was \"" + strT02 + '\"');
                    }
                    this.h = ht0.e.a(!xnVarD.K() ? kw2.b.a(xnVarD.t0()) : kw2.SSL_3_0, jt.b.b(xnVarD.t0()), c(xnVarD), c(xnVarD));
                } else {
                    this.h = null;
                }
                j03 j03Var = j03.a;
                fu.a(cp2Var, (Throwable) null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    fu.a(cp2Var, th);
                    throw th2;
                }
            }
        }

        public final boolean a() {
            return vz0.a(this.a.p(), "https");
        }

        public final boolean b(t22 t22Var, h32 h32Var) {
            t22Var.getClass();
            h32Var.getClass();
            return vz0.a(this.a, t22Var.j()) && vz0.a(this.c, t22Var.h()) && wo.g.g(h32Var, this.b, t22Var);
        }

        public final List c(xn xnVar) throws IOException, CertificateException {
            int iC = wo.g.c(xnVar);
            if (iC == -1) {
                return tv.l();
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(iC);
                int i = 0;
                while (i < iC) {
                    i++;
                    String strT0 = xnVar.t0();
                    pn pnVar = new pn();
                    uo uoVarA = uo.d.a(strT0);
                    uoVarA.getClass();
                    pnVar.i0(uoVarA);
                    arrayList.add(certificateFactory.generateCertificate(pnVar.M0()));
                }
                return arrayList;
            } catch (CertificateException e) {
                uq0.a(e.getMessage());
                return null;
            }
        }

        public final h32 d(s60.d dVar) {
            dVar.getClass();
            String strA = this.g.a("Content-Type");
            String strA2 = this.g.a("Content-Length");
            return new h32.a().s(new t22.a().o(this.a).h(this.c, null).g(this.b).b()).q(this.d).g(this.e).n(this.f).l(this.g).b(new a(dVar, strA, strA2)).j(this.h).t(this.i).r(this.j).c();
        }

        public final void e(wn wnVar, List list) throws IOException, CertificateEncodingException {
            try {
                wnVar.J0(list.size()).writeByte(10);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    byte[] encoded = ((Certificate) it.next()).getEncoded();
                    uo.a aVar = uo.d;
                    encoded.getClass();
                    wnVar.d0(uo.a.g(aVar, encoded, 0, 0, 3, null).d()).writeByte(10);
                }
            } catch (CertificateEncodingException e) {
                uq0.a(e.getMessage());
            }
        }

        public final void f(s60.b bVar) {
            bVar.getClass();
            wn wnVarC = bm1.c(bVar.f(0));
            try {
                wnVarC.d0(this.a.toString()).writeByte(10);
                wnVarC.d0(this.c).writeByte(10);
                wnVarC.J0(this.b.size()).writeByte(10);
                int size = this.b.size();
                int i = 0;
                while (i < size) {
                    int i2 = i + 1;
                    wnVarC.d0(this.b.d(i)).d0(": ").d0(this.b.g(i)).writeByte(10);
                    i = i2;
                }
                wnVarC.d0(new hq2(this.d, this.e, this.f).toString()).writeByte(10);
                wnVarC.J0(this.g.size() + 2).writeByte(10);
                int size2 = this.g.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    wnVarC.d0(this.g.d(i3)).d0(": ").d0(this.g.g(i3)).writeByte(10);
                }
                wnVarC.d0(l).d0(": ").J0(this.i).writeByte(10);
                wnVarC.d0(m).d0(": ").J0(this.j).writeByte(10);
                if (a()) {
                    wnVarC.writeByte(10);
                    ht0 ht0Var = this.h;
                    ht0Var.getClass();
                    wnVarC.d0(ht0Var.a().c()).writeByte(10);
                    e(wnVarC, this.h.d());
                    e(wnVarC, this.h.c());
                    wnVarC.d0(this.h.e().e()).writeByte(10);
                }
                j03 j03Var = j03.a;
                fu.a(wnVarC, (Throwable) null);
            } finally {
            }
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class a {
            public /* synthetic */ a(d50 d50Var) {
                this();
            }

            public a() {
            }
        }

        public c(h32 h32Var) {
            h32Var.getClass();
            this.a = h32Var.G().j();
            this.b = wo.g.f(h32Var);
            this.c = h32Var.G().h();
            this.d = h32Var.u();
            this.e = h32Var.e();
            this.f = h32Var.n();
            this.g = h32Var.l();
            this.h = h32Var.g();
            this.i = h32Var.L();
            this.j = h32Var.A();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b {
        public /* synthetic */ b(d50 d50Var) {
            this();
        }

        public final boolean a(h32 h32Var) {
            h32Var.getClass();
            return d(h32Var.l()).contains("*");
        }

        public final String b(ex0 ex0Var) {
            ex0Var.getClass();
            return uo.d.d(ex0Var.toString()).t().q();
        }

        public final int c(xn xnVar) throws IOException {
            xnVar.getClass();
            try {
                long jT = xnVar.T();
                String strT0 = xnVar.t0();
                if (jT >= 0 && jT <= 2147483647L && strT0.length() <= 0) {
                    return (int) jT;
                }
                throw new IOException("expected an int but was \"" + jT + strT0 + '\"');
            } catch (NumberFormatException e) {
                uq0.a(e.getMessage());
                return 0;
            }
        }

        public final Set d(pu0 pu0Var) {
            int size = pu0Var.size();
            TreeSet treeSet = null;
            int i = 0;
            while (i < size) {
                int i2 = i + 1;
                if (as2.z("Vary", pu0Var.d(i), true)) {
                    String strG = pu0Var.g(i);
                    if (treeSet == null) {
                        treeSet = new TreeSet(as2.B(jr2.a));
                    }
                    Iterator it = es2.E0(strG, new char[]{','}, false, 0, 6, (Object) null).iterator();
                    while (it.hasNext()) {
                        treeSet.add(es2.a1((String) it.next()).toString());
                    }
                }
                i = i2;
            }
            return treeSet == null ? vj2.e() : treeSet;
        }

        public final pu0 e(pu0 pu0Var, pu0 pu0Var2) {
            Set setD = d(pu0Var2);
            if (setD.isEmpty()) {
                return l23.b;
            }
            pu0.a aVar = new pu0.a();
            int size = pu0Var.size();
            int i = 0;
            while (i < size) {
                int i2 = i + 1;
                String strD = pu0Var.d(i);
                if (setD.contains(strD)) {
                    aVar.a(strD, pu0Var.g(i));
                }
                i = i2;
            }
            return aVar.d();
        }

        public final pu0 f(h32 h32Var) {
            h32Var.getClass();
            h32 h32VarO = h32Var.o();
            h32VarO.getClass();
            return e(h32VarO.G().e(), h32Var.l());
        }

        public final boolean g(h32 h32Var, pu0 pu0Var, t22 t22Var) {
            h32Var.getClass();
            pu0Var.getClass();
            t22Var.getClass();
            Set<String> setD = d(h32Var.l());
            if ((setD instanceof Collection) && setD.isEmpty()) {
                return true;
            }
            for (String str : setD) {
                if (!vz0.a(pu0Var.h(str), t22Var.f(str))) {
                    return false;
                }
            }
            return true;
        }

        public b() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public wo(File file, long j) {
        this(file, j, eg0.b);
        file.getClass();
    }
}
