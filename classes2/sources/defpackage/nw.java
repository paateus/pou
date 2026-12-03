package defpackage;

import defpackage.m82;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class nw {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends lt2 implements bn0 {
        public final /* synthetic */ lm0 A;
        public final /* synthetic */ cn0 B;
        public final /* synthetic */ nh0 C;
        public Object t;
        public Object u;
        public int v;
        public int w;
        public int x;
        public /* synthetic */ Object y;
        public final /* synthetic */ mh0[] z;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: nw$a$a, reason: collision with other inner class name */
        public static final class C0034a extends lt2 implements bn0 {
            public int t;
            public final /* synthetic */ mh0[] u;
            public final /* synthetic */ int v;
            public final /* synthetic */ AtomicInteger w;
            public final /* synthetic */ zr x;

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            /* renamed from: nw$a$a$a, reason: collision with other inner class name */
            public static final class C0035a implements nh0 {
                public final /* synthetic */ zr a;
                public final /* synthetic */ int b;

                /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
                /* renamed from: nw$a$a$a$a, reason: collision with other inner class name */
                public static final class C0036a extends s10 {
                    public /* synthetic */ Object t;
                    public int v;

                    public C0036a(r10 r10Var) {
                        super(r10Var);
                    }

                    @Override // defpackage.ok
                    public final Object invokeSuspend(Object obj) {
                        this.t = obj;
                        this.v |= Integer.MIN_VALUE;
                        return C0035a.this.emit(null, this);
                    }
                }

                public C0035a(zr zrVar, int i) {
                    this.a = zrVar;
                    this.b = i;
                }

                /* JADX WARN: Code restructure failed: missing block: B:20:0x0052, code lost:
                
                    if (defpackage.ub3.a(r0) == r1) goto L21;
                 */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // defpackage.nh0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, r10 r10Var) throws Throwable {
                    C0036a c0036a;
                    if (r10Var instanceof C0036a) {
                        c0036a = (C0036a) r10Var;
                        int i = c0036a.v;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            c0036a.v = i - Integer.MIN_VALUE;
                        } else {
                            c0036a = new C0036a(r10Var);
                        }
                    }
                    Object obj2 = c0036a.t;
                    Object objF = xz0.f();
                    int i2 = c0036a.v;
                    if (i2 == 0) {
                        n32.b(obj2);
                        zr zrVar = this.a;
                        ly0 ly0Var = new ly0(this.b, obj);
                        c0036a.v = 1;
                        if (zrVar.k(ly0Var, c0036a) != objF) {
                        }
                        return objF;
                    }
                    if (i2 != 1) {
                        if (i2 == 2) {
                            n32.b(obj2);
                            return j03.a;
                        }
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    n32.b(obj2);
                    c0036a.v = 2;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0034a(mh0[] mh0VarArr, int i, AtomicInteger atomicInteger, zr zrVar, r10 r10Var) {
                super(2, r10Var);
                this.u = mh0VarArr;
                this.v = i;
                this.w = atomicInteger;
                this.x = zrVar;
            }

            @Override // defpackage.ok
            public final r10 create(Object obj, r10 r10Var) {
                return new C0034a(this.u, this.v, this.w, this.x, r10Var);
            }

            @Override // defpackage.bn0
            public final Object invoke(o20 o20Var, r10 r10Var) {
                return ((C0034a) create(o20Var, r10Var)).invokeSuspend(j03.a);
            }

            @Override // defpackage.ok
            public final Object invokeSuspend(Object obj) throws Throwable {
                AtomicInteger atomicInteger;
                Object objF = xz0.f();
                int i = this.t;
                try {
                    if (i == 0) {
                        n32.b(obj);
                        mh0[] mh0VarArr = this.u;
                        int i2 = this.v;
                        mh0 mh0Var = mh0VarArr[i2];
                        C0035a c0035a = new C0035a(this.x, i2);
                        this.t = 1;
                        if (mh0Var.collect(c0035a, this) == objF) {
                            return objF;
                        }
                    } else {
                        if (i != 1) {
                            t72.a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        n32.b(obj);
                    }
                    if (atomicInteger.decrementAndGet() == 0) {
                        m82.a.a(this.x, null, 1, null);
                    }
                    return j03.a;
                } finally {
                    if (this.w.decrementAndGet() == 0) {
                        m82.a.a(this.x, null, 1, null);
                    }
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(mh0[] mh0VarArr, lm0 lm0Var, cn0 cn0Var, nh0 nh0Var, r10 r10Var) {
            super(2, r10Var);
            this.z = mh0VarArr;
            this.A = lm0Var;
            this.B = cn0Var;
            this.C = nh0Var;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            a aVar = new a(this.z, this.A, this.B, this.C, r10Var);
            aVar.y = obj;
            return aVar;
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((a) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:39:0x0105, code lost:
        
            if (r10.invoke(r11, r9, r22) == r1) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x0125, code lost:
        
            if (r11.invoke(r12, r10, r22) == r1) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x0128, code lost:
        
            if (r5 != 0) goto L44;
         */
        /* JADX WARN: Removed duplicated region for block: B:23:0x00ad  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00bd  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00c0 A[LOOP:0: B:28:0x00c0->B:47:?, LOOP_START, PHI: r5 r10
          0x00c0: PHI (r5v4 int) = (r5v3 int), (r5v5 int) binds: [B:25:0x00bb, B:47:?] A[DONT_GENERATE, DONT_INLINE]
          0x00c0: PHI (r10v5 ly0) = (r10v4 ly0), (r10v12 ly0) binds: [B:25:0x00bb, B:47:?] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00e7  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0105 -> B:44:0x0128). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0125 -> B:44:0x0128). Please report as a decompilation issue!!! */
        @Override // defpackage.ok
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            int length;
            int i;
            byte[] bArr;
            Object[] objArr;
            zr zrVar;
            Object objJ;
            Object[] objArr2;
            zr zrVar2;
            byte[] bArr2;
            int i2;
            int i3;
            ly0 ly0Var;
            Object objF = xz0.f();
            int i4 = this.x;
            if (i4 == 0) {
                n32.b(obj);
                o20 o20Var = (o20) this.y;
                length = this.z.length;
                if (length == 0) {
                    return j03.a;
                }
                Object[] objArr3 = new Object[length];
                mj.o(objArr3, ql1.b, 0, 0, 6, null);
                zr zrVarB = js.b(length, null, null, 6, null);
                AtomicInteger atomicInteger = new AtomicInteger(length);
                i = 0;
                int i5 = 0;
                while (i5 < length) {
                    int i6 = i5;
                    bo.d(o20Var, null, null, new C0034a(this.z, i6, atomicInteger, zrVarB, null), 3, null);
                    i5 = i6 + 1;
                }
                bArr = new byte[length];
                objArr = objArr3;
                zrVar = zrVarB;
                byte b = (byte) (i + 1);
                this.y = objArr;
                this.t = zrVar;
                this.u = bArr;
                this.v = length;
                this.w = b;
                this.x = 1;
                objJ = zrVar.j(this);
                if (objJ != objF) {
                }
                return objF;
            }
            if (i4 != 1) {
                if (i4 != 2 && i4 != 3) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i3 = this.w;
                i2 = this.v;
                bArr2 = (byte[]) this.u;
                zrVar2 = (zr) this.t;
                objArr2 = (Object[]) this.y;
                n32.b(obj);
                i = i3;
                length = i2;
                bArr = bArr2;
                zrVar = zrVar2;
                objArr = objArr2;
                byte b2 = (byte) (i + 1);
                this.y = objArr;
                this.t = zrVar;
                this.u = bArr;
                this.v = length;
                this.w = b2;
                this.x = 1;
                objJ = zrVar.j(this);
                if (objJ != objF) {
                    byte[] bArr3 = bArr;
                    i2 = length;
                    i3 = b2;
                    objArr2 = objArr;
                    zrVar2 = zrVar;
                    bArr2 = bArr3;
                    ly0Var = (ly0) ls.f(objJ);
                    if (ly0Var != null) {
                        return j03.a;
                    }
                    while (true) {
                        int iA = ly0Var.a();
                        Object obj2 = objArr2[iA];
                        objArr2[iA] = ly0Var.b();
                        if (obj2 == ql1.b) {
                            i2--;
                        }
                        if (bArr2[iA] != i3) {
                            bArr2[iA] = (byte) i3;
                            ly0Var = (ly0) ls.f(zrVar2.m());
                            if (ly0Var == null) {
                                if (i2 == 0) {
                                }
                            }
                        } else if (i2 == 0) {
                            Object[] objArr4 = (Object[]) this.A.invoke();
                            if (objArr4 == null) {
                                cn0 cn0Var = this.B;
                                nh0 nh0Var = this.C;
                                this.y = objArr2;
                                this.t = zrVar2;
                                this.u = bArr2;
                                this.v = i2;
                                this.w = i3;
                                this.x = 2;
                            } else {
                                mj.k(objArr2, objArr4, 0, 0, 0, 14, null);
                                cn0 cn0Var2 = this.B;
                                nh0 nh0Var2 = this.C;
                                this.y = objArr2;
                                this.t = zrVar2;
                                this.u = bArr2;
                                this.v = i2;
                                this.w = i3;
                                this.x = 3;
                            }
                        }
                        byte b22 = (byte) (i + 1);
                        this.y = objArr;
                        this.t = zrVar;
                        this.u = bArr;
                        this.v = length;
                        this.w = b22;
                        this.x = 1;
                        objJ = zrVar.j(this);
                        if (objJ != objF) {
                        }
                    }
                }
                return objF;
            }
            i3 = this.w;
            i2 = this.v;
            bArr2 = (byte[]) this.u;
            zrVar2 = (zr) this.t;
            objArr2 = (Object[]) this.y;
            n32.b(obj);
            objJ = ((ls) obj).k();
            ly0Var = (ly0) ls.f(objJ);
            if (ly0Var != null) {
            }
        }
    }

    public static final Object a(nh0 nh0Var, mh0[] mh0VarArr, lm0 lm0Var, cn0 cn0Var, r10 r10Var) {
        Object objA = ph0.a(new a(mh0VarArr, lm0Var, cn0Var, nh0Var, null), r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }
}
