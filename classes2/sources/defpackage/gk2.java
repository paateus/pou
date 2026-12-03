package defpackage;

import defpackage.l32;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class gk2 extends j0 implements kg1, mh0, on0 {
    public final int e;
    public final int f;
    public final qn g;
    public Object[] h;
    public long i;
    public long j;
    public int k;
    public int l;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements h70 {
        public final gk2 a;
        public long b;
        public final Object c;
        public final r10 d;

        public a(gk2 gk2Var, long j, Object obj, r10 r10Var) {
            this.a = gk2Var;
            this.b = j;
            this.c = obj;
            this.d = r10Var;
        }

        @Override // defpackage.h70
        public void e() {
            this.a.y(this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[qn.values().length];
            try {
                iArr[qn.a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[qn.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[qn.b.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class c extends s10 {
        public Object t;
        public Object u;
        public Object v;
        public Object w;
        public /* synthetic */ Object x;
        public int z;

        public c(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.x = obj;
            this.z |= Integer.MIN_VALUE;
            return gk2.A(gk2.this, null, this);
        }
    }

    public gk2(int i, int i2, qn qnVar) {
        this.e = i;
        this.f = i2;
        this.g = qnVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0091, code lost:
    
        if (((defpackage.ls2) r9).b(r0) == r1) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object A(gk2 gk2Var, nh0 nh0Var, r10 r10Var) throws Throwable {
        c cVar;
        gk2 gk2Var2;
        Throwable th;
        ik2 ik2Var;
        nh0 nh0Var2;
        b21 b21Var;
        if (r10Var instanceof c) {
            cVar = (c) r10Var;
            int i = cVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.z = i - Integer.MIN_VALUE;
            } else {
                cVar = gk2Var.new c(r10Var);
            }
        }
        Object obj = cVar.x;
        Object objF = xz0.f();
        int i2 = cVar.z;
        if (i2 != 0) {
            if (i2 == 1) {
                ik2Var = (ik2) cVar.v;
                nh0 nh0Var3 = (nh0) cVar.u;
                gk2 gk2Var3 = (gk2) cVar.t;
                try {
                    n32.b(obj);
                    nh0Var2 = nh0Var3;
                    gk2Var = gk2Var3;
                    try {
                        b21Var = (b21) cVar.getContext().get(b21.So);
                    } catch (Throwable th2) {
                        gk2Var2 = gk2Var;
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    gk2Var2 = gk2Var3;
                }
            } else {
                if (i2 != 2 && i2 != 3) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b21 b21Var2 = (b21) cVar.w;
                ik2Var = (ik2) cVar.v;
                nh0 nh0Var4 = (nh0) cVar.u;
                gk2Var2 = (gk2) cVar.t;
                try {
                    n32.b(obj);
                    nh0Var2 = nh0Var4;
                    b21Var = b21Var2;
                    gk2Var = gk2Var2;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
            gk2Var2.k(ik2Var);
            throw th;
        }
        n32.b(obj);
        ik2 ik2Var2 = (ik2) gk2Var.h();
        try {
            if (nh0Var instanceof ls2) {
                cVar.t = gk2Var;
                cVar.u = nh0Var;
                cVar.v = ik2Var2;
                cVar.z = 1;
            }
            nh0Var2 = nh0Var;
            ik2Var = ik2Var2;
            b21Var = (b21) cVar.getContext().get(b21.So);
        } catch (Throwable th5) {
            gk2Var2 = gk2Var;
            th = th5;
            ik2Var = ik2Var2;
        }
        while (true) {
            Object objU = gk2Var.U(ik2Var);
            if (objU == hk2.a) {
                cVar.t = gk2Var;
                cVar.u = nh0Var2;
                cVar.v = ik2Var;
                cVar.w = b21Var;
                cVar.z = 2;
                if (gk2Var.x(ik2Var, cVar) == objF) {
                    break;
                }
            } else {
                if (b21Var != null) {
                    j21.g(b21Var);
                }
                cVar.t = gk2Var;
                cVar.u = nh0Var2;
                cVar.v = ik2Var;
                cVar.w = b21Var;
                cVar.z = 3;
                if (nh0Var2.emit(objU, cVar) == objF) {
                    break;
                }
            }
        }
        return objF;
    }

    public static /* synthetic */ Object F(gk2 gk2Var, Object obj, r10 r10Var) throws Throwable {
        if (gk2Var.d(obj)) {
            return j03.a;
        }
        Object objG = gk2Var.G(obj, r10Var);
        return objG == xz0.f() ? objG : j03.a;
    }

    public final void B(long j) {
        l0[] l0VarArr;
        if (this.b != 0 && (l0VarArr = this.a) != null) {
            for (l0 l0Var : l0VarArr) {
                if (l0Var != null) {
                    ik2 ik2Var = (ik2) l0Var;
                    long j2 = ik2Var.a;
                    if (j2 >= 0 && j2 < j) {
                        ik2Var.a = j;
                    }
                }
            }
        }
        this.j = j;
    }

    @Override // defpackage.j0
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public ik2 i() {
        return new ik2();
    }

    @Override // defpackage.j0
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public ik2[] j(int i) {
        return new ik2[i];
    }

    public final void E() {
        Object[] objArr = this.h;
        objArr.getClass();
        hk2.g(objArr, K(), null);
        this.k--;
        long jK = K() + 1;
        if (this.i < jK) {
            this.i = jK;
        }
        if (this.j < jK) {
            B(jK);
        }
    }

    public final Object G(Object obj, r10 r10Var) throws Throwable {
        gk2 gk2Var;
        Throwable th;
        r10[] r10VarArrI;
        a aVar;
        zp zpVar = new zp(wz0.c(r10Var), 1);
        zpVar.G();
        r10[] r10VarArrI2 = k0.a;
        synchronized (this) {
            try {
                if (R(obj)) {
                    try {
                        l32.a aVar2 = l32.b;
                        zpVar.resumeWith(l32.b(j03.a));
                        r10VarArrI = I(r10VarArrI2);
                        aVar = null;
                        gk2Var = this;
                    } catch (Throwable th2) {
                        th = th2;
                        gk2Var = this;
                        throw th;
                    }
                } else {
                    gk2Var = this;
                    try {
                        aVar = new a(gk2Var, K() + P(), obj, zpVar);
                        gk2Var.H(aVar);
                        gk2Var.l++;
                        if (gk2Var.f == 0) {
                            r10VarArrI2 = gk2Var.I(r10VarArrI2);
                        }
                        r10VarArrI = r10VarArrI2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        throw th;
                    }
                }
                if (aVar != null) {
                    bq.a(zpVar, aVar);
                }
                for (r10 r10Var2 : r10VarArrI) {
                    if (r10Var2 != null) {
                        l32.a aVar3 = l32.b;
                        r10Var2.resumeWith(l32.b(j03.a));
                    }
                }
                Object objA = zpVar.A();
                if (objA == xz0.f()) {
                    t40.c(r10Var);
                }
                return objA == xz0.f() ? objA : j03.a;
            } catch (Throwable th4) {
                th = th4;
                gk2Var = this;
            }
        }
    }

    public final void H(Object obj) {
        int iP = P();
        Object[] objArrQ = this.h;
        if (objArrQ == null) {
            objArrQ = Q(null, 0, 2);
        } else if (iP >= objArrQ.length) {
            objArrQ = Q(objArrQ, iP, objArrQ.length * 2);
        }
        hk2.g(objArrQ, K() + iP, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final r10[] I(r10[] r10VarArr) {
        l0[] l0VarArr;
        ik2 ik2Var;
        r10 r10Var;
        int length = r10VarArr.length;
        if (this.b != 0 && (l0VarArr = this.a) != null) {
            int length2 = l0VarArr.length;
            int i = 0;
            r10VarArr = r10VarArr;
            while (i < length2) {
                l0 l0Var = l0VarArr[i];
                if (l0Var != null && (r10Var = (ik2Var = (ik2) l0Var).b) != null && T(ik2Var) >= 0) {
                    int length3 = r10VarArr.length;
                    r10VarArr = r10VarArr;
                    if (length >= length3) {
                        r10VarArr = Arrays.copyOf(r10VarArr, Math.max(2, r10VarArr.length * 2));
                    }
                    r10VarArr[length] = r10Var;
                    ik2Var.b = null;
                    length++;
                }
                i++;
                r10VarArr = r10VarArr;
            }
        }
        return r10VarArr;
    }

    public final long J() {
        return K() + this.k;
    }

    public final long K() {
        return Math.min(this.j, this.i);
    }

    public final Object L() {
        Object[] objArr = this.h;
        objArr.getClass();
        return hk2.f(objArr, (this.i + O()) - 1);
    }

    public final Object M(long j) {
        Object[] objArr = this.h;
        objArr.getClass();
        Object objF = hk2.f(objArr, j);
        return objF instanceof a ? ((a) objF).c : objF;
    }

    public final long N() {
        return K() + this.k + this.l;
    }

    public final int O() {
        return (int) ((K() + this.k) - this.i);
    }

    public final int P() {
        return this.k + this.l;
    }

    public final Object[] Q(Object[] objArr, int i, int i2) {
        if (i2 <= 0) {
            t72.a("Buffer size overflow");
            return null;
        }
        Object[] objArr2 = new Object[i2];
        this.h = objArr2;
        if (objArr != null) {
            long jK = K();
            for (int i3 = 0; i3 < i; i3++) {
                long j = i3 + jK;
                hk2.g(objArr2, j, hk2.f(objArr, j));
            }
        }
        return objArr2;
    }

    public final boolean R(Object obj) {
        if (l() == 0) {
            return S(obj);
        }
        if (this.k >= this.f && this.j <= this.i) {
            int i = b.a[this.g.ordinal()];
            if (i == 1) {
                return false;
            }
            if (i == 2) {
                return true;
            }
            if (i != 3) {
                iq3.a();
                return false;
            }
        }
        H(obj);
        int i2 = this.k + 1;
        this.k = i2;
        if (i2 > this.f) {
            E();
        }
        if (O() > this.e) {
            V(this.i + 1, this.j, J(), N());
        }
        return true;
    }

    public final boolean S(Object obj) {
        if (this.e == 0) {
            return true;
        }
        H(obj);
        int i = this.k + 1;
        this.k = i;
        if (i > this.e) {
            E();
        }
        this.j = K() + this.k;
        return true;
    }

    public final long T(ik2 ik2Var) {
        long j = ik2Var.a;
        if (j >= J() && (this.f > 0 || j > K() || this.l == 0)) {
            return -1L;
        }
        return j;
    }

    public final Object U(ik2 ik2Var) {
        Object obj;
        r10[] r10VarArrW = k0.a;
        synchronized (this) {
            try {
                long jT = T(ik2Var);
                if (jT < 0) {
                    obj = hk2.a;
                } else {
                    long j = ik2Var.a;
                    Object objM = M(jT);
                    ik2Var.a = jT + 1;
                    r10VarArrW = W(j);
                    obj = objM;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (r10 r10Var : r10VarArrW) {
            if (r10Var != null) {
                l32.a aVar = l32.b;
                r10Var.resumeWith(l32.b(j03.a));
            }
        }
        return obj;
    }

    public final void V(long j, long j2, long j3, long j4) {
        long jMin = Math.min(j2, j);
        for (long jK = K(); jK < jMin; jK++) {
            Object[] objArr = this.h;
            objArr.getClass();
            hk2.g(objArr, jK, null);
        }
        this.i = j;
        this.j = j2;
        this.k = (int) (j3 - jMin);
        this.l = (int) (j4 - j3);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00fe A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final r10[] W(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        r10[] r10VarArr;
        long jMax;
        Object[] objArr;
        l0[] l0VarArr;
        if (j > this.j) {
            return k0.a;
        }
        long jK = K();
        long j6 = this.k + jK;
        if (this.f == 0 && this.l > 0) {
            j6++;
        }
        int i = 0;
        if (this.b != 0 && (l0VarArr = this.a) != null) {
            for (l0 l0Var : l0VarArr) {
                if (l0Var != null) {
                    long j7 = ((ik2) l0Var).a;
                    if (j7 >= 0 && j7 < j6) {
                        j6 = j7;
                    }
                }
            }
        }
        if (j6 <= this.j) {
            return k0.a;
        }
        long J = J();
        int iL = l();
        int iMin = this.l;
        if (iL > 0) {
            iMin = Math.min(iMin, this.f - ((int) (J - j6)));
        }
        r10[] r10VarArr2 = k0.a;
        long j8 = this.l + J;
        if (iMin > 0) {
            r10VarArr2 = new r10[iMin];
            Object[] objArr2 = this.h;
            objArr2.getClass();
            j4 = 1;
            long j9 = J;
            while (J < j8) {
                Object objF = hk2.f(objArr2, J);
                j2 = jK;
                ot2 ot2Var = hk2.a;
                if (objF != ot2Var) {
                    objF.getClass();
                    a aVar = (a) objF;
                    int i2 = i + 1;
                    j3 = j6;
                    r10VarArr2[i] = aVar.d;
                    hk2.g(objArr2, J, ot2Var);
                    hk2.g(objArr2, j9, aVar.c);
                    j5 = j9 + 1;
                    if (i2 < iMin) {
                        i = i2;
                        j9 = j5;
                    }
                } else {
                    j3 = j6;
                }
                J++;
                jK = j2;
                j6 = j3;
            }
            j2 = jK;
            j3 = j6;
            r10VarArr = r10VarArr2;
            j5 = j9;
            int i3 = (int) (j5 - j2);
            if (l() == 0) {
                j3 = j5;
            }
            jMax = Math.max(this.i, j5 - Math.min(this.e, i3));
            if (this.f == 0 && jMax < j8) {
                objArr = this.h;
                objArr.getClass();
                if (vz0.a(hk2.f(objArr, jMax), hk2.a)) {
                    j5 += j4;
                    jMax += j4;
                }
            }
            V(jMax, j3, j5, j8);
            z();
            return r10VarArr.length != 0 ? r10VarArr : I(r10VarArr);
        }
        j2 = jK;
        j3 = j6;
        j4 = 1;
        j5 = J;
        r10VarArr = r10VarArr2;
        int i32 = (int) (j5 - j2);
        if (l() == 0) {
        }
        jMax = Math.max(this.i, j5 - Math.min(this.e, i32));
        if (this.f == 0) {
            objArr = this.h;
            objArr.getClass();
            if (vz0.a(hk2.f(objArr, jMax), hk2.a)) {
            }
        }
        V(jMax, j3, j5, j8);
        z();
        if (r10VarArr.length != 0) {
        }
    }

    public final long X() {
        long j = this.i;
        if (j < this.j) {
            this.j = j;
        }
        return j;
    }

    @Override // defpackage.on0
    public mh0 b(a20 a20Var, int i, qn qnVar) {
        return hk2.e(this, a20Var, i, qnVar);
    }

    @Override // defpackage.kg1
    public void c() throws Throwable {
        gk2 gk2Var;
        synchronized (this) {
            try {
                gk2Var = this;
                try {
                    gk2Var.V(J(), this.j, J(), N());
                    j03 j03Var = j03.a;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                gk2Var = this;
            }
        }
    }

    @Override // defpackage.fk2, defpackage.mh0
    public Object collect(nh0 nh0Var, r10 r10Var) {
        return A(this, nh0Var, r10Var);
    }

    @Override // defpackage.kg1
    public boolean d(Object obj) {
        int i;
        boolean z;
        r10[] r10VarArrI = k0.a;
        synchronized (this) {
            if (R(obj)) {
                r10VarArrI = I(r10VarArrI);
                z = true;
            } else {
                z = false;
            }
        }
        for (r10 r10Var : r10VarArrI) {
            if (r10Var != null) {
                l32.a aVar = l32.b;
                r10Var.resumeWith(l32.b(j03.a));
            }
        }
        return z;
    }

    @Override // defpackage.kg1, defpackage.nh0
    public Object emit(Object obj, r10 r10Var) {
        return F(this, obj, r10Var);
    }

    public final Object x(ik2 ik2Var, r10 r10Var) {
        zp zpVar = new zp(wz0.c(r10Var), 1);
        zpVar.G();
        synchronized (this) {
            try {
                if (T(ik2Var) < 0) {
                    ik2Var.b = zpVar;
                } else {
                    l32.a aVar = l32.b;
                    zpVar.resumeWith(l32.b(j03.a));
                }
                j03 j03Var = j03.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        Object objA = zpVar.A();
        if (objA == xz0.f()) {
            t40.c(r10Var);
        }
        return objA == xz0.f() ? objA : j03.a;
    }

    public final void y(a aVar) {
        synchronized (this) {
            if (aVar.b < K()) {
                return;
            }
            Object[] objArr = this.h;
            objArr.getClass();
            if (hk2.f(objArr, aVar.b) != aVar) {
                return;
            }
            hk2.g(objArr, aVar.b, hk2.a);
            z();
            j03 j03Var = j03.a;
        }
    }

    public final void z() {
        if (this.f != 0 || this.l > 1) {
            Object[] objArr = this.h;
            objArr.getClass();
            while (this.l > 0 && hk2.f(objArr, (K() + P()) - 1) == hk2.a) {
                this.l--;
                hk2.g(objArr, K() + P(), null);
            }
        }
    }
}
