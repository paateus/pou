package defpackage;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class s60 implements Closeable, Flushable {
    public final eg0 a;
    public final File b;
    public final int c;
    public final int d;
    public long e;
    public final File f;
    public final File g;
    public final File h;
    public long i;
    public wn j;
    public final LinkedHashMap k;
    public int l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public long s;
    public final tu2 t;
    public final e u;
    public static final a v = new a(null);
    public static final String w = "journal";
    public static final String x = "journal.tmp";
    public static final String y = "journal.bkp";
    public static final String z = "libcore.io.DiskLruCache";
    public static final String A = "1";
    public static final long B = -1;
    public static final i12 C = new i12("[a-z0-9_-]{1,120}");
    public static final String D = "CLEAN";
    public static final String E = "DIRTY";
    public static final String F = "REMOVE";
    public static final String G = "READ";

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class b {
        public final c a;
        public final boolean[] b;
        public boolean c;
        public final /* synthetic */ s60 d;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class a extends t71 implements nm0 {
            public final /* synthetic */ s60 i;
            public final /* synthetic */ b j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(s60 s60Var, b bVar) {
                super(1);
                this.i = s60Var;
                this.j = bVar;
            }

            public final void a(IOException iOException) {
                iOException.getClass();
                s60 s60Var = this.i;
                b bVar = this.j;
                synchronized (s60Var) {
                    bVar.c();
                    j03 j03Var = j03.a;
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((IOException) obj);
                return j03.a;
            }
        }

        public b(s60 s60Var, c cVar) {
            s60Var.getClass();
            cVar.getClass();
            this.d = s60Var;
            this.a = cVar;
            this.b = cVar.g() ? null : new boolean[s60Var.G()];
        }

        public final void a() {
            s60 s60Var = this.d;
            synchronized (s60Var) {
                try {
                    if (this.c) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (vz0.a(d().b(), this)) {
                        s60Var.k(this, false);
                    }
                    this.c = true;
                    j03 j03Var = j03.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void b() {
            s60 s60Var = this.d;
            synchronized (s60Var) {
                try {
                    if (this.c) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (vz0.a(d().b(), this)) {
                        s60Var.k(this, true);
                    }
                    this.c = true;
                    j03 j03Var = j03.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void c() {
            if (vz0.a(this.a.b(), this)) {
                if (this.d.n) {
                    this.d.k(this, false);
                } else {
                    this.a.q(true);
                }
            }
        }

        public final c d() {
            return this.a;
        }

        public final boolean[] e() {
            return this.b;
        }

        public final jm2 f(int i) {
            s60 s60Var = this.d;
            synchronized (s60Var) {
                if (this.c) {
                    throw new IllegalStateException("Check failed.");
                }
                if (!vz0.a(d().b(), this)) {
                    return bm1.b();
                }
                if (!d().g()) {
                    boolean[] zArrE = e();
                    zArrE.getClass();
                    zArrE[i] = true;
                }
                try {
                    return new zf0(s60Var.u().b((File) d().c().get(i)), new a(s60Var, this));
                } catch (FileNotFoundException unused) {
                    return bm1.b();
                }
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class c {
        public final String a;
        public final long[] b;
        public final List c;
        public final List d;
        public boolean e;
        public boolean f;
        public b g;
        public int h;
        public long i;
        public final /* synthetic */ s60 j;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class a extends ak0 {
            public boolean b;
            public final /* synthetic */ cp2 c;
            public final /* synthetic */ s60 d;
            public final /* synthetic */ c e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(cp2 cp2Var, s60 s60Var, c cVar) {
                super(cp2Var);
                this.c = cp2Var;
                this.d = s60Var;
                this.e = cVar;
            }

            @Override // defpackage.ak0, defpackage.cp2, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                super.close();
                if (this.b) {
                    return;
                }
                this.b = true;
                s60 s60Var = this.d;
                c cVar = this.e;
                synchronized (s60Var) {
                    try {
                        cVar.n(cVar.f() - 1);
                        if (cVar.f() == 0 && cVar.i()) {
                            s60Var.j0(cVar);
                        }
                        j03 j03Var = j03.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public c(s60 s60Var, String str) {
            s60Var.getClass();
            str.getClass();
            this.j = s60Var;
            this.a = str;
            this.b = new long[s60Var.G()];
            this.c = new ArrayList();
            this.d = new ArrayList();
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            int iG = s60Var.G();
            for (int i = 0; i < iG; i++) {
                sb.append(i);
                this.c.add(new File(this.j.t(), sb.toString()));
                sb.append(".tmp");
                this.d.add(new File(this.j.t(), sb.toString()));
                sb.setLength(length);
            }
        }

        public final List a() {
            return this.c;
        }

        public final b b() {
            return this.g;
        }

        public final List c() {
            return this.d;
        }

        public final String d() {
            return this.a;
        }

        public final long[] e() {
            return this.b;
        }

        public final int f() {
            return this.h;
        }

        public final boolean g() {
            return this.e;
        }

        public final long h() {
            return this.i;
        }

        public final boolean i() {
            return this.f;
        }

        public final Void j(List list) throws IOException {
            throw new IOException(vz0.h("unexpected journal line: ", list));
        }

        public final cp2 k(int i) {
            cp2 cp2VarA = this.j.u().a((File) this.c.get(i));
            if (this.j.n) {
                return cp2VarA;
            }
            this.h++;
            return new a(cp2VarA, this.j, this);
        }

        public final void l(b bVar) {
            this.g = bVar;
        }

        public final void m(List list) throws IOException {
            list.getClass();
            if (list.size() != this.j.G()) {
                j(list);
                jb4.a();
                return;
            }
            try {
                int size = list.size();
                int i = 0;
                while (i < size) {
                    int i2 = i + 1;
                    this.b[i] = Long.parseLong((String) list.get(i));
                    i = i2;
                }
            } catch (NumberFormatException unused) {
                j(list);
                jb4.a();
            }
        }

        public final void n(int i) {
            this.h = i;
        }

        public final void o(boolean z) {
            this.e = z;
        }

        public final void p(long j) {
            this.i = j;
        }

        public final void q(boolean z) {
            this.f = z;
        }

        public final d r() throws IOException {
            s60 s60Var = this.j;
            if (l23.h && !Thread.holdsLock(s60Var)) {
                z60.a(Thread.currentThread().getName(), " MUST hold lock on ", s60Var);
                return null;
            }
            if (!this.e) {
                return null;
            }
            if (!this.j.n && (this.g != null || this.f)) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            long[] jArr = (long[]) this.b.clone();
            int i = 0;
            try {
                int iG = this.j.G();
                for (int i2 = 0; i2 < iG; i2++) {
                    arrayList.add(k(i2));
                }
                return new d(this.j, this.a, this.i, arrayList, jArr);
            } catch (FileNotFoundException unused) {
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    l23.m((cp2) obj);
                }
                try {
                    this.j.j0(this);
                } catch (IOException unused2) {
                }
                return null;
            }
        }

        public final void s(wn wnVar) {
            wnVar.getClass();
            long[] jArr = this.b;
            int length = jArr.length;
            int i = 0;
            while (i < length) {
                long j = jArr[i];
                i++;
                wnVar.writeByte(32).J0(j);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class d implements Closeable {
        public final String a;
        public final long b;
        public final List c;
        public final long[] d;
        public final /* synthetic */ s60 e;

        public d(s60 s60Var, String str, long j, List list, long[] jArr) {
            s60Var.getClass();
            str.getClass();
            list.getClass();
            jArr.getClass();
            this.e = s60Var;
            this.a = str;
            this.b = j;
            this.c = list;
            this.d = jArr;
        }

        public final b a() {
            return this.e.m(this.a, this.b);
        }

        public final cp2 b(int i) {
            return (cp2) this.c.get(i);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            Iterator it = this.c.iterator();
            while (it.hasNext()) {
                l23.m((cp2) it.next());
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class e extends mu2 {
        public e(String str) {
            super(str, false, 2, null);
        }

        @Override // defpackage.mu2
        public long f() {
            s60 s60Var = s60.this;
            synchronized (s60Var) {
                if (!s60Var.o || s60Var.p()) {
                    return -1L;
                }
                try {
                    s60Var.q0();
                } catch (IOException unused) {
                    s60Var.q = true;
                }
                try {
                    if (s60Var.M()) {
                        s60Var.c0();
                        s60Var.l = 0;
                    }
                } catch (IOException unused2) {
                    s60Var.r = true;
                    s60Var.j = bm1.c(bm1.b());
                }
                return -1L;
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class f extends t71 implements nm0 {
        public f() {
            super(1);
        }

        public final void a(IOException iOException) {
            iOException.getClass();
            s60 s60Var = s60.this;
            if (!l23.h || Thread.holdsLock(s60Var)) {
                s60.this.m = true;
            } else {
                z60.a(Thread.currentThread().getName(), " MUST hold lock on ", s60Var);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((IOException) obj);
            return j03.a;
        }
    }

    public s60(eg0 eg0Var, File file, int i, int i2, long j, uu2 uu2Var) {
        eg0Var.getClass();
        file.getClass();
        uu2Var.getClass();
        this.a = eg0Var;
        this.b = file;
        this.c = i;
        this.d = i2;
        this.e = j;
        this.k = new LinkedHashMap(0, 0.75f, true);
        this.t = uu2Var.i();
        this.u = new e(vz0.h(l23.i, " Cache"));
        if (j <= 0) {
            kn.a("maxSize <= 0");
            throw null;
        }
        if (i2 <= 0) {
            kn.a("valueCount <= 0");
            throw null;
        }
        this.f = new File(file, w);
        this.g = new File(file, x);
        this.h = new File(file, y);
    }

    public static /* synthetic */ b n(s60 s60Var, String str, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = B;
        }
        return s60Var.m(str, j);
    }

    public final LinkedHashMap A() {
        return this.k;
    }

    public final int G() {
        return this.d;
    }

    public final synchronized void L() {
        try {
            if (l23.h && !Thread.holdsLock(this)) {
                throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + this);
            }
            if (this.o) {
                return;
            }
            if (this.a.d(this.h)) {
                boolean zD = this.a.d(this.f);
                eg0 eg0Var = this.a;
                if (zD) {
                    eg0Var.f(this.h);
                } else {
                    eg0Var.e(this.h, this.f);
                }
            }
            this.n = l23.F(this.a, this.h);
            if (this.a.d(this.f)) {
                try {
                    W();
                    Q();
                    this.o = true;
                    return;
                } catch (IOException e2) {
                    ds1.a.g().k("DiskLruCache " + this.b + " is corrupt: " + ((Object) e2.getMessage()) + ", removing", 5, e2);
                    try {
                        l();
                        this.p = false;
                    } catch (Throwable th) {
                        this.p = false;
                        throw th;
                    }
                }
            }
            c0();
            this.o = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final boolean M() {
        int i = this.l;
        return i >= 2000 && i >= this.k.size();
    }

    public final wn O() {
        return bm1.c(new zf0(this.a.g(this.f), new f()));
    }

    public final void Q() {
        this.a.f(this.g);
        Iterator it = this.k.values().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            c cVar = (c) next;
            int i = 0;
            if (cVar.b() == null) {
                int i2 = this.d;
                while (i < i2) {
                    this.i += cVar.e()[i];
                    i++;
                }
            } else {
                cVar.l(null);
                int i3 = this.d;
                while (i < i3) {
                    this.a.f((File) cVar.a().get(i));
                    this.a.f((File) cVar.c().get(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    public final void W() {
        xn xnVarD = bm1.d(this.a.a(this.f));
        try {
            String strT0 = xnVarD.t0();
            String strT02 = xnVarD.t0();
            String strT03 = xnVarD.t0();
            String strT04 = xnVarD.t0();
            String strT05 = xnVarD.t0();
            if (!vz0.a(z, strT0) || !vz0.a(A, strT02) || !vz0.a(String.valueOf(this.c), strT03) || !vz0.a(String.valueOf(G()), strT04) || strT05.length() > 0) {
                throw new IOException("unexpected journal header: [" + strT0 + ", " + strT02 + ", " + strT04 + ", " + strT05 + ']');
            }
            int i = 0;
            while (true) {
                try {
                    a0(xnVarD.t0());
                    i++;
                } catch (EOFException unused) {
                    this.l = i - A().size();
                    if (xnVarD.K()) {
                        this.j = O();
                    } else {
                        c0();
                    }
                    j03 j03Var = j03.a;
                    fu.a(xnVarD, (Throwable) null);
                    return;
                }
            }
        } finally {
        }
    }

    public final void a0(String str) throws IOException {
        String strSubstring;
        int iC0 = es2.c0(str, ' ', 0, false, 6, (Object) null);
        if (iC0 == -1) {
            uq0.a(vz0.h("unexpected journal line: ", str));
            return;
        }
        int i = iC0 + 1;
        int iC02 = es2.c0(str, ' ', i, false, 4, (Object) null);
        if (iC02 == -1) {
            strSubstring = str.substring(i);
            String str2 = F;
            if (iC0 == str2.length() && as2.L(str, str2, false, 2, (Object) null)) {
                this.k.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iC02);
        }
        c cVar = (c) this.k.get(strSubstring);
        if (cVar == null) {
            cVar = new c(this, strSubstring);
            this.k.put(strSubstring, cVar);
        }
        if (iC02 != -1) {
            String str3 = D;
            if (iC0 == str3.length() && as2.L(str, str3, false, 2, (Object) null)) {
                List listE0 = es2.E0(str.substring(iC02 + 1), new char[]{' '}, false, 0, 6, (Object) null);
                cVar.o(true);
                cVar.l(null);
                cVar.m(listE0);
                return;
            }
        }
        if (iC02 == -1) {
            String str4 = E;
            if (iC0 == str4.length() && as2.L(str, str4, false, 2, (Object) null)) {
                cVar.l(new b(this, cVar));
                return;
            }
        }
        if (iC02 == -1) {
            String str5 = G;
            if (iC0 == str5.length() && as2.L(str, str5, false, 2, (Object) null)) {
                return;
            }
        }
        uq0.a(vz0.h("unexpected journal line: ", str));
    }

    public final synchronized void c0() {
        try {
            wn wnVar = this.j;
            if (wnVar != null) {
                wnVar.close();
            }
            wn wnVarC = bm1.c(this.a.b(this.g));
            try {
                wnVarC.d0(z).writeByte(10);
                wnVarC.d0(A).writeByte(10);
                wnVarC.J0(this.c).writeByte(10);
                wnVarC.J0(G()).writeByte(10);
                wnVarC.writeByte(10);
                for (c cVar : A().values()) {
                    if (cVar.b() != null) {
                        wnVarC.d0(E).writeByte(32);
                        wnVarC.d0(cVar.d());
                        wnVarC.writeByte(10);
                    } else {
                        wnVarC.d0(D).writeByte(32);
                        wnVarC.d0(cVar.d());
                        cVar.s(wnVarC);
                        wnVarC.writeByte(10);
                    }
                }
                j03 j03Var = j03.a;
                fu.a(wnVarC, (Throwable) null);
                if (this.a.d(this.f)) {
                    this.a.e(this.f, this.h);
                }
                this.a.e(this.g, this.f);
                this.a.f(this.h);
                this.j = O();
                this.m = false;
                this.r = false;
            } finally {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        b bVarB;
        try {
            if (this.o && !this.p) {
                Collection collectionValues = this.k.values();
                collectionValues.getClass();
                int i = 0;
                Object[] array = collectionValues.toArray(new c[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                }
                c[] cVarArr = (c[]) array;
                int length = cVarArr.length;
                while (i < length) {
                    c cVar = cVarArr[i];
                    i++;
                    if (cVar.b() != null && (bVarB = cVar.b()) != null) {
                        bVarB.c();
                    }
                }
                q0();
                wn wnVar = this.j;
                wnVar.getClass();
                wnVar.close();
                this.j = null;
                this.p = true;
                return;
            }
            this.p = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Flushable
    public synchronized void flush() {
        if (this.o) {
            j();
            q0();
            wn wnVar = this.j;
            wnVar.getClass();
            wnVar.flush();
        }
    }

    public final synchronized boolean h0(String str) {
        str.getClass();
        L();
        j();
        r0(str);
        c cVar = (c) this.k.get(str);
        if (cVar == null) {
            return false;
        }
        boolean zJ0 = j0(cVar);
        if (zJ0 && this.i <= this.e) {
            this.q = false;
        }
        return zJ0;
    }

    public final synchronized void j() {
        if (this.p) {
            throw new IllegalStateException("cache is closed");
        }
    }

    public final boolean j0(c cVar) {
        wn wnVar;
        cVar.getClass();
        if (!this.n) {
            if (cVar.f() > 0 && (wnVar = this.j) != null) {
                wnVar.d0(E);
                wnVar.writeByte(32);
                wnVar.d0(cVar.d());
                wnVar.writeByte(10);
                wnVar.flush();
            }
            if (cVar.f() > 0 || cVar.b() != null) {
                cVar.q(true);
                return true;
            }
        }
        b bVarB = cVar.b();
        if (bVarB != null) {
            bVarB.c();
        }
        int i = this.d;
        for (int i2 = 0; i2 < i; i2++) {
            this.a.f((File) cVar.a().get(i2));
            this.i -= cVar.e()[i2];
            cVar.e()[i2] = 0;
        }
        this.l++;
        wn wnVar2 = this.j;
        if (wnVar2 != null) {
            wnVar2.d0(F);
            wnVar2.writeByte(32);
            wnVar2.d0(cVar.d());
            wnVar2.writeByte(10);
        }
        this.k.remove(cVar.d());
        if (M()) {
            tu2.j(this.t, this.u, 0L, 2, null);
        }
        return true;
    }

    public final synchronized void k(b bVar, boolean z2) {
        bVar.getClass();
        c cVarD = bVar.d();
        if (!vz0.a(cVarD.b(), bVar)) {
            throw new IllegalStateException("Check failed.");
        }
        int i = 0;
        if (z2 && !cVarD.g()) {
            int i2 = this.d;
            int i3 = 0;
            while (i3 < i2) {
                int i4 = i3 + 1;
                boolean[] zArrE = bVar.e();
                zArrE.getClass();
                if (!zArrE[i3]) {
                    bVar.a();
                    throw new IllegalStateException(vz0.h("Newly created entry didn't create value for index ", Integer.valueOf(i3)));
                }
                if (!this.a.d((File) cVarD.c().get(i3))) {
                    bVar.a();
                    return;
                }
                i3 = i4;
            }
        }
        int i5 = this.d;
        while (i < i5) {
            int i6 = i + 1;
            File file = (File) cVarD.c().get(i);
            if (!z2 || cVarD.i()) {
                this.a.f(file);
            } else if (this.a.d(file)) {
                File file2 = (File) cVarD.a().get(i);
                this.a.e(file, file2);
                long j = cVarD.e()[i];
                long jH = this.a.h(file2);
                cVarD.e()[i] = jH;
                this.i = (this.i - j) + jH;
            }
            i = i6;
        }
        cVarD.l(null);
        if (cVarD.i()) {
            j0(cVarD);
            return;
        }
        this.l++;
        wn wnVar = this.j;
        wnVar.getClass();
        if (cVarD.g() || z2) {
            cVarD.o(true);
            wnVar.d0(D).writeByte(32);
            wnVar.d0(cVarD.d());
            cVarD.s(wnVar);
            wnVar.writeByte(10);
            if (z2) {
                long j2 = this.s;
                this.s = 1 + j2;
                cVarD.p(j2);
            }
        } else {
            A().remove(cVarD.d());
            wnVar.d0(F).writeByte(32);
            wnVar.d0(cVarD.d());
            wnVar.writeByte(10);
        }
        wnVar.flush();
        if (this.i > this.e || M()) {
            tu2.j(this.t, this.u, 0L, 2, null);
        }
    }

    public final void l() {
        close();
        this.a.c(this.b);
    }

    public final synchronized b m(String str, long j) {
        str.getClass();
        L();
        j();
        r0(str);
        c cVar = (c) this.k.get(str);
        if (j != B && (cVar == null || cVar.h() != j)) {
            return null;
        }
        if ((cVar == null ? null : cVar.b()) != null) {
            return null;
        }
        if (cVar != null && cVar.f() != 0) {
            return null;
        }
        if (!this.q && !this.r) {
            wn wnVar = this.j;
            wnVar.getClass();
            wnVar.d0(E).writeByte(32).d0(str).writeByte(10);
            wnVar.flush();
            if (this.m) {
                return null;
            }
            if (cVar == null) {
                cVar = new c(this, str);
                this.k.put(str, cVar);
            }
            b bVar = new b(this, cVar);
            cVar.l(bVar);
            return bVar;
        }
        tu2.j(this.t, this.u, 0L, 2, null);
        return null;
    }

    public final synchronized d o(String str) {
        str.getClass();
        L();
        j();
        r0(str);
        c cVar = (c) this.k.get(str);
        if (cVar == null) {
            return null;
        }
        d dVarR = cVar.r();
        if (dVarR == null) {
            return null;
        }
        this.l++;
        wn wnVar = this.j;
        wnVar.getClass();
        wnVar.d0(G).writeByte(32).d0(str).writeByte(10);
        if (M()) {
            tu2.j(this.t, this.u, 0L, 2, null);
        }
        return dVarR;
    }

    public final boolean p() {
        return this.p;
    }

    public final boolean p0() {
        for (c cVar : this.k.values()) {
            if (!cVar.i()) {
                j0(cVar);
                return true;
            }
        }
        return false;
    }

    public final void q0() {
        while (this.i > this.e) {
            if (!p0()) {
                return;
            }
        }
        this.q = false;
    }

    public final void r0(String str) {
        if (C.e(str)) {
            return;
        }
        dx0.a("keys must match regex [a-z0-9_-]{1,120}: \"", str);
    }

    public final File t() {
        return this.b;
    }

    public final eg0 u() {
        return this.a;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public a() {
        }
    }
}
