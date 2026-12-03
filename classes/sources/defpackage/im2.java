package defpackage;

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class im2 implements n40 {
    public static final a k = new a(null);
    public static final Set l = new LinkedHashSet();
    public static final Object m = new Object();
    public final lm0 a;
    public final p92 b;
    public final v20 c;
    public final o20 d;
    public final mh0 e;
    public final String f;
    public final g81 g;
    public final mg1 h;
    public List i;
    public final fm2 j;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class d extends t71 implements nm0 {
        public d() {
            super(1);
        }

        public final void a(Throwable th) {
            if (th != null) {
                im2.this.h.setValue(new rg0(th));
            }
            a aVar = im2.k;
            Object objB = aVar.b();
            im2 im2Var = im2.this;
            synchronized (objB) {
                aVar.a().remove(im2Var.q().getAbsolutePath());
                j03 j03Var = j03.a;
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class e extends t71 implements bn0 {
        public static final e i = new e();

        public e() {
            super(2);
        }

        public final void a(b bVar, Throwable th) {
            bVar.getClass();
            if (bVar instanceof b.C0054b) {
                ax axVarA = ((b.C0054b) bVar).a();
                if (th == null) {
                    th = new CancellationException("DataStore scope was cancelled before updateData could complete");
                }
                axVarA.A(th);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((b) obj, (Throwable) obj2);
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class f extends lt2 implements bn0 {
        public int t;
        public /* synthetic */ Object u;

        public f(r10 r10Var) {
            super(2, r10Var);
        }

        public final r10 create(Object obj, r10 r10Var) {
            f fVar = im2.this.new f(r10Var);
            fVar.u = obj;
            return fVar;
        }

        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public final Object invoke(b bVar, r10 r10Var) {
            return create(bVar, r10Var).invokeSuspend(j03.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x002f, code lost:
        
            if (r4.v.r((im2.b.a) r5, r4) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0040, code lost:
        
            if (r4.v.s((im2.b.C0054b) r5, r4) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
        
            return r0;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objF = xz0.f();
            int i = this.t;
            if (i == 0) {
                n32.b(obj);
                b bVar = (b) this.u;
                if (bVar instanceof b.a) {
                    this.t = 1;
                } else if (bVar instanceof b.C0054b) {
                    this.t = 2;
                }
            } else {
                if (i != 1 && i != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
            }
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class g extends lt2 implements bn0 {
        public int t;
        public /* synthetic */ Object u;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class a extends lt2 implements bn0 {
            public int t;
            public /* synthetic */ Object u;
            public final /* synthetic */ aq2 v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(aq2 aq2Var, r10 r10Var) {
                super(2, r10Var);
                this.v = aq2Var;
            }

            public final r10 create(Object obj, r10 r10Var) {
                a aVar = new a(this.v, r10Var);
                aVar.u = obj;
                return aVar;
            }

            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public final Object invoke(aq2 aq2Var, r10 r10Var) {
                return create(aq2Var, r10Var).invokeSuspend(j03.a);
            }

            public final Object invokeSuspend(Object obj) {
                xz0.f();
                if (this.t != 0) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
                aq2 aq2Var = (aq2) this.u;
                aq2 aq2Var2 = this.v;
                boolean z = false;
                if (!(aq2Var2 instanceof k40) && !(aq2Var2 instanceof rg0) && aq2Var == aq2Var2) {
                    z = true;
                }
                return fn.a(z);
            }
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class b implements mh0 {
            public final /* synthetic */ mh0 a;

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            public static final class a implements nh0 {
                public final /* synthetic */ nh0 a;

                /* renamed from: im2$g$b$a$a, reason: collision with other inner class name */
                public static final class C0055a extends s10 {
                    public /* synthetic */ Object t;
                    public int u;

                    public C0055a(r10 r10Var) {
                        super(r10Var);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.t = obj;
                        this.u |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(nh0 nh0Var) {
                    this.a = nh0Var;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public Object emit(Object obj, r10 r10Var) throws Throwable {
                    C0055a c0055a;
                    if (r10Var instanceof C0055a) {
                        c0055a = (C0055a) r10Var;
                        int i = c0055a.u;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            c0055a.u = i - Integer.MIN_VALUE;
                        } else {
                            c0055a = new C0055a(r10Var);
                        }
                    }
                    Object obj2 = c0055a.t;
                    Object objF = xz0.f();
                    int i2 = c0055a.u;
                    if (i2 == 0) {
                        n32.b(obj2);
                        nh0 nh0Var = this.a;
                        aq2 aq2Var = (aq2) obj;
                        if (aq2Var instanceof n02) {
                            throw ((n02) aq2Var).a();
                        }
                        if (aq2Var instanceof rg0) {
                            throw ((rg0) aq2Var).a();
                        }
                        if (!(aq2Var instanceof k40)) {
                            if (aq2Var instanceof b03) {
                                t72.a("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                                return null;
                            }
                            iq3.a();
                            return null;
                        }
                        Object objB = ((k40) aq2Var).b();
                        c0055a.u = 1;
                        if (nh0Var.emit(objB, c0055a) == objF) {
                            return objF;
                        }
                    } else {
                        if (i2 != 1) {
                            t72.a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        n32.b(obj2);
                    }
                    return j03.a;
                }
            }

            public b(mh0 mh0Var) {
                this.a = mh0Var;
            }

            public Object collect(nh0 nh0Var, r10 r10Var) {
                Object objCollect = this.a.collect(new a(nh0Var), r10Var);
                return objCollect == xz0.f() ? objCollect : j03.a;
            }
        }

        public g(r10 r10Var) {
            super(2, r10Var);
        }

        public final r10 create(Object obj, r10 r10Var) {
            g gVar = im2.this.new g(r10Var);
            gVar.u = obj;
            return gVar;
        }

        public final Object invoke(nh0 nh0Var, r10 r10Var) {
            return create(nh0Var, r10Var).invokeSuspend(j03.a);
        }

        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = xz0.f();
            int i = this.t;
            if (i == 0) {
                n32.b(obj);
                nh0 nh0Var = (nh0) this.u;
                aq2 aq2Var = (aq2) im2.this.h.getValue();
                if (!(aq2Var instanceof k40)) {
                    im2.this.j.e(new b.a(aq2Var));
                }
                b bVar = new b(rh0.m(im2.this.h, new a(aq2Var, null)));
                this.t = 1;
                if (rh0.n(nh0Var, bVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
            }
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class h extends t71 implements lm0 {
        public h() {
            super(0);
        }

        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final File invoke() {
            File file = (File) im2.this.a.invoke();
            String absolutePath = file.getAbsolutePath();
            a aVar = im2.k;
            synchronized (aVar.b()) {
                if (aVar.a().contains(absolutePath)) {
                    throw new IllegalStateException(("There are multiple DataStores active for the same file: " + file + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                }
                Set setA = aVar.a();
                absolutePath.getClass();
                setA.add(absolutePath);
            }
            return file;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class i extends s10 {
        public Object t;
        public Object u;
        public Object v;
        public /* synthetic */ Object w;
        public int y;

        public i(r10 r10Var) {
            super(r10Var);
        }

        public final Object invokeSuspend(Object obj) {
            this.w = obj;
            this.y |= Integer.MIN_VALUE;
            return im2.this.s(null, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class j extends s10 {
        public int B;
        public Object t;
        public Object u;
        public Object v;
        public Object w;
        public Object x;
        public Object y;
        public /* synthetic */ Object z;

        public j(r10 r10Var) {
            super(r10Var);
        }

        public final Object invokeSuspend(Object obj) {
            this.z = obj;
            this.B |= Integer.MIN_VALUE;
            return im2.this.t(this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class k implements ty0 {
        public final /* synthetic */ ng1 a;
        public final /* synthetic */ a12 b;
        public final /* synthetic */ e12 c;
        public final /* synthetic */ im2 d;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class a extends s10 {
            public int A;
            public Object t;
            public Object u;
            public Object v;
            public Object w;
            public Object x;
            public /* synthetic */ Object y;

            public a(r10 r10Var) {
                super(r10Var);
            }

            public final Object invokeSuspend(Object obj) {
                this.y = obj;
                this.A |= Integer.MIN_VALUE;
                return k.this.a(null, this);
            }
        }

        public k(ng1 ng1Var, a12 a12Var, e12 e12Var, im2 im2Var) {
            this.a = ng1Var;
            this.b = a12Var;
            this.c = e12Var;
            this.d = im2Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:37:0x00b6 A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #1 {all -> 0x0054, blocks: (B:21:0x0050, B:35:0x00ae, B:37:0x00b6), top: B:53:0x0050 }] */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00ca  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // defpackage.ty0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object a(bn0 bn0Var, r10 r10Var) throws Throwable {
            a aVar;
            ng1 ng1Var;
            a12 a12Var;
            e12 e12Var;
            im2 im2Var;
            ng1 ng1Var2;
            ng1 ng1Var3;
            e12 e12Var2;
            Object obj;
            if (r10Var instanceof a) {
                aVar = (a) r10Var;
                int i = aVar.A;
                if ((i & Integer.MIN_VALUE) != 0) {
                    aVar.A = i - Integer.MIN_VALUE;
                } else {
                    aVar = new a(r10Var);
                }
            }
            Object obj2 = aVar.y;
            Object objF = xz0.f();
            int i2 = aVar.A;
            try {
                if (i2 == 0) {
                    n32.b(obj2);
                    ng1Var = this.a;
                    a12Var = this.b;
                    e12Var = this.c;
                    im2Var = this.d;
                    aVar.t = bn0Var;
                    aVar.u = ng1Var;
                    aVar.v = a12Var;
                    aVar.w = e12Var;
                    aVar.x = im2Var;
                    aVar.A = 1;
                    if (ng1Var.c(null, aVar) != objF) {
                    }
                    return objF;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            t72.a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj = aVar.v;
                        e12Var2 = (e12) aVar.u;
                        ng1Var2 = (ng1) aVar.t;
                        try {
                            n32.b(obj2);
                            e12Var2.a = obj;
                            Object obj3 = e12Var2.a;
                            ng1Var2.b(null);
                            return obj3;
                        } catch (Throwable th) {
                            th = th;
                            ng1Var2.b(null);
                            throw th;
                        }
                    }
                    im2Var = (im2) aVar.v;
                    e12Var2 = (e12) aVar.u;
                    ng1Var3 = (ng1) aVar.t;
                    try {
                        n32.b(obj2);
                        if (!vz0.a(obj2, e12Var2.a)) {
                            ng1Var2 = ng1Var3;
                            Object obj32 = e12Var2.a;
                            ng1Var2.b(null);
                            return obj32;
                        }
                        aVar.t = ng1Var3;
                        aVar.u = e12Var2;
                        aVar.v = obj2;
                        aVar.A = 3;
                        if (im2Var.z(obj2, aVar) != objF) {
                            obj = obj2;
                            ng1Var2 = ng1Var3;
                            e12Var2.a = obj;
                            Object obj322 = e12Var2.a;
                            ng1Var2.b(null);
                            return obj322;
                        }
                        return objF;
                    } catch (Throwable th2) {
                        th = th2;
                        ng1Var2 = ng1Var3;
                        ng1Var2.b(null);
                        throw th;
                    }
                }
                im2Var = (im2) aVar.x;
                e12 e12Var3 = (e12) aVar.w;
                a12Var = (a12) aVar.v;
                ng1 ng1Var4 = (ng1) aVar.u;
                bn0 bn0Var2 = (bn0) aVar.t;
                n32.b(obj2);
                e12Var = e12Var3;
                bn0Var = bn0Var2;
                ng1Var = ng1Var4;
                if (a12Var.a) {
                    throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                }
                Object obj4 = e12Var.a;
                aVar.t = ng1Var;
                aVar.u = e12Var;
                aVar.v = im2Var;
                aVar.w = null;
                aVar.x = null;
                aVar.A = 2;
                Object objInvoke = bn0Var.invoke(obj4, aVar);
                if (objInvoke != objF) {
                    ng1Var3 = ng1Var;
                    obj2 = objInvoke;
                    e12Var2 = e12Var;
                    if (!vz0.a(obj2, e12Var2.a)) {
                    }
                }
                return objF;
            } catch (Throwable th3) {
                th = th3;
                ng1Var2 = ng1Var;
                ng1Var2.b(null);
                throw th;
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class l extends s10 {
        public Object t;
        public /* synthetic */ Object u;
        public int w;

        public l(r10 r10Var) {
            super(r10Var);
        }

        public final Object invokeSuspend(Object obj) {
            this.u = obj;
            this.w |= Integer.MIN_VALUE;
            return im2.this.u(this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class m extends s10 {
        public Object t;
        public /* synthetic */ Object u;
        public int w;

        public m(r10 r10Var) {
            super(r10Var);
        }

        public final Object invokeSuspend(Object obj) {
            this.u = obj;
            this.w |= Integer.MIN_VALUE;
            return im2.this.v(this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class n extends s10 {
        public Object t;
        public Object u;
        public Object v;
        public /* synthetic */ Object w;
        public int y;

        public n(r10 r10Var) {
            super(r10Var);
        }

        public final Object invokeSuspend(Object obj) {
            this.w = obj;
            this.y |= Integer.MIN_VALUE;
            return im2.this.w(this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class o extends s10 {
        public Object t;
        public Object u;
        public /* synthetic */ Object v;
        public int x;

        public o(r10 r10Var) {
            super(r10Var);
        }

        public final Object invokeSuspend(Object obj) {
            this.v = obj;
            this.x |= Integer.MIN_VALUE;
            return im2.this.x(this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class p extends s10 {
        public Object t;
        public Object u;
        public Object v;
        public /* synthetic */ Object w;
        public int y;

        public p(r10 r10Var) {
            super(r10Var);
        }

        public final Object invokeSuspend(Object obj) {
            this.w = obj;
            this.y |= Integer.MIN_VALUE;
            return im2.this.y(null, null, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class q extends lt2 implements bn0 {
        public int t;
        public final /* synthetic */ bn0 u;
        public final /* synthetic */ Object v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(bn0 bn0Var, Object obj, r10 r10Var) {
            super(2, r10Var);
            this.u = bn0Var;
            this.v = obj;
        }

        public final r10 create(Object obj, r10 r10Var) {
            return new q(this.u, this.v, r10Var);
        }

        public final Object invoke(o20 o20Var, r10 r10Var) {
            return create(o20Var, r10Var).invokeSuspend(j03.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = xz0.f();
            int i = this.t;
            if (i != 0) {
                if (i == 1) {
                    n32.b(obj);
                    return obj;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            bn0 bn0Var = this.u;
            Object obj2 = this.v;
            this.t = 1;
            Object objInvoke = bn0Var.invoke(obj2, this);
            return objInvoke == objF ? objF : objInvoke;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class r extends s10 {
        public int A;
        public Object t;
        public Object u;
        public Object v;
        public Object w;
        public Object x;
        public /* synthetic */ Object y;

        public r(r10 r10Var) {
            super(r10Var);
        }

        public final Object invokeSuspend(Object obj) {
            this.y = obj;
            this.A |= Integer.MIN_VALUE;
            return im2.this.z(null, this);
        }
    }

    public im2(lm0 lm0Var, p92 p92Var, List list, v20 v20Var, o20 o20Var) {
        lm0Var.getClass();
        p92Var.getClass();
        list.getClass();
        v20Var.getClass();
        o20Var.getClass();
        this.a = lm0Var;
        this.b = p92Var;
        this.c = v20Var;
        this.d = o20Var;
        this.e = rh0.u(new g(null));
        this.f = ".tmp";
        this.g = i81.a(new h());
        this.h = dq2.a(b03.a);
        this.i = bw.v0(list);
        this.j = new fm2(o20Var, new d(), e.i, new f(null));
    }

    @Override // defpackage.n40
    public Object a(bn0 bn0Var, r10 r10Var) throws Throwable {
        ax axVarC = cx.c((b21) null, 1, (Object) null);
        this.j.e(new b.C0054b(bn0Var, axVarC, (aq2) this.h.getValue(), r10Var.getContext()));
        return axVarC.G(r10Var);
    }

    @Override // defpackage.n40
    public mh0 getData() {
        return this.e;
    }

    public final void p(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile == null) {
            return;
        }
        parentFile.mkdirs();
        if (parentFile.isDirectory()) {
            return;
        }
        uq0.a(vz0.h("Unable to create parent directories of ", file));
    }

    public final File q() {
        return (File) this.g.getValue();
    }

    public final Object r(b.a aVar, r10 r10Var) {
        aq2 aq2Var = (aq2) this.h.getValue();
        if (!(aq2Var instanceof k40)) {
            if (aq2Var instanceof n02) {
                if (aq2Var == aVar.a()) {
                    Object objV = v(r10Var);
                    return objV == xz0.f() ? objV : j03.a;
                }
            } else {
                if (vz0.a(aq2Var, b03.a)) {
                    Object objV2 = v(r10Var);
                    return objV2 == xz0.f() ? objV2 : j03.a;
                }
                if (aq2Var instanceof rg0) {
                    t72.a("Can't read in final state.");
                    return null;
                }
            }
        }
        return j03.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b2, code lost:
    
        if (r9 == r1) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(b.C0054b c0054b, r10 r10Var) {
        i iVar;
        Object objB;
        im2 im2VarA;
        aq2 aq2Var;
        Object objY;
        if (r10Var instanceof i) {
            iVar = (i) r10Var;
            int i2 = iVar.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iVar.y = i2 - Integer.MIN_VALUE;
            } else {
                iVar = new i(r10Var);
            }
        }
        Object obj = iVar.w;
        Object objF = xz0.f();
        int i3 = iVar.y;
        boolean z = true;
        try {
        } catch (Throwable th) {
            th = th;
        }
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    im2 im2Var = (ax) iVar.v;
                    im2 im2Var2 = (im2) iVar.u;
                    b.C0054b c0054b2 = (b.C0054b) iVar.t;
                    n32.b(obj);
                    im2VarA = im2Var;
                    this = im2Var2;
                    c0054b = c0054b2;
                } else if (i3 != 3) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            }
            this = (ax) iVar.t;
            n32.b(obj);
            objB = l32.b(obj);
            cx.d(this, objB);
            return j03.a;
        }
        n32.b(obj);
        im2VarA = c0054b.a();
        try {
            a aVar = l32.b;
            aq2Var = (aq2) this.h.getValue();
        } catch (Throwable th2) {
            th = th2;
            this = im2VarA;
            a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
            cx.d(this, objB);
            return j03.a;
        }
        if (aq2Var instanceof k40) {
            bn0 bn0VarD = c0054b.d();
            a20 a20VarB = c0054b.b();
            iVar.t = im2VarA;
            iVar.y = 1;
            objY = y(bn0VarD, a20VarB, iVar);
            if (objY == objF) {
            }
            im2 im2Var3 = im2VarA;
            obj = objY;
            this = im2Var3;
            objB = l32.b(obj);
            cx.d(this, objB);
            return j03.a;
        }
        if (!(aq2Var instanceof n02)) {
            z = aq2Var instanceof b03;
        }
        if (!z) {
            if (aq2Var instanceof rg0) {
                throw ((rg0) aq2Var).a();
            }
            throw new ok1();
        }
        if (aq2Var != c0054b.c()) {
            throw ((n02) aq2Var).a();
        }
        iVar.t = c0054b;
        iVar.u = this;
        iVar.v = im2VarA;
        iVar.y = 2;
        if (u(iVar) == objF) {
        }
        return objF;
        bn0 bn0VarD2 = c0054b.d();
        a20 a20VarB2 = c0054b.b();
        iVar.t = im2VarA;
        iVar.u = null;
        iVar.v = null;
        iVar.y = 3;
        objY = this.y(bn0VarD2, a20VarB2, iVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(r10 r10Var) throws u20, FileNotFoundException {
        j jVar;
        ng1 ng1VarB;
        im2 im2Var;
        e12 e12Var;
        e12 e12Var2;
        a12 a12Var;
        Iterator it;
        ng1 ng1Var;
        im2 im2Var2;
        e12 e12Var3;
        k kVar;
        ng1 ng1Var2;
        j jVar2;
        im2 im2Var3;
        a12 a12Var2;
        if (r10Var instanceof j) {
            jVar = (j) r10Var;
            int i2 = jVar.B;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jVar.B = i2 - Integer.MIN_VALUE;
            } else {
                jVar = new j(r10Var);
            }
        }
        Object obj = jVar.z;
        Object objF = xz0.f();
        int i3 = jVar.B;
        if (i3 == 0) {
            n32.b(obj);
            if (!(vz0.a(this.h.getValue(), b03.a) || (this.h.getValue() instanceof n02))) {
                t72.a("Check failed.");
                return null;
            }
            ng1VarB = tg1.b(false, 1, (Object) null);
            e12 e12Var4 = new e12();
            jVar.t = this;
            jVar.u = ng1VarB;
            jVar.v = e12Var4;
            jVar.w = e12Var4;
            jVar.B = 1;
            Object objX = x(jVar);
            if (objX != objF) {
                im2Var = this;
                e12Var = e12Var4;
                obj = objX;
                e12Var2 = e12Var;
            }
            return objF;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1Var2 = (ng1) jVar.w;
                a12Var2 = (a12) jVar.v;
                e12Var2 = (e12) jVar.u;
                im2Var3 = (im2) jVar.t;
                n32.b(obj);
                try {
                    a12Var2.a = true;
                    j03 j03Var = j03.a;
                    ng1Var2.b(null);
                    mg1 mg1Var = im2Var3.h;
                    Object obj2 = e12Var2.a;
                    mg1Var.setValue(new k40(obj2, obj2 != null ? obj2.hashCode() : 0));
                    return j03.a;
                } catch (Throwable th) {
                    ng1Var2.b(null);
                    throw th;
                }
            }
            it = (Iterator) jVar.y;
            kVar = (k) jVar.x;
            a12Var = (a12) jVar.w;
            e12Var3 = (e12) jVar.v;
            ng1Var = (ng1) jVar.u;
            im2Var2 = (im2) jVar.t;
            n32.b(obj);
            while (it.hasNext()) {
                bn0 bn0Var = (bn0) it.next();
                jVar.t = im2Var2;
                jVar.u = ng1Var;
                jVar.v = e12Var3;
                jVar.w = a12Var;
                jVar.x = kVar;
                jVar.y = it;
                jVar.B = 2;
                if (bn0Var.invoke(kVar, jVar) == objF) {
                    break;
                }
            }
            jVar2 = jVar;
            e12Var2 = e12Var3;
            ng1Var2 = ng1Var;
            im2Var3 = im2Var2;
            im2Var3.i = null;
            jVar2.t = im2Var3;
            jVar2.u = e12Var2;
            jVar2.v = a12Var;
            jVar2.w = ng1Var2;
            jVar2.x = null;
            jVar2.y = null;
            jVar2.B = 3;
            if (ng1Var2.c(null, jVar2) != objF) {
                a12Var2 = a12Var;
                a12Var2.a = true;
                j03 j03Var2 = j03.a;
                ng1Var2.b(null);
                mg1 mg1Var2 = im2Var3.h;
                Object obj22 = e12Var2.a;
                mg1Var2.setValue(new k40(obj22, obj22 != null ? obj22.hashCode() : 0));
                return j03.a;
            }
            return objF;
        }
        e12Var = (e12) jVar.w;
        e12Var2 = (e12) jVar.v;
        ng1VarB = (ng1) jVar.u;
        im2Var = (im2) jVar.t;
        n32.b(obj);
        e12Var.a = obj;
        a12 a12Var3 = new a12();
        k kVar2 = new k(ng1VarB, a12Var3, e12Var2, im2Var);
        List list = im2Var.i;
        if (list == null) {
            ng1 ng1Var3 = ng1VarB;
            a12Var = a12Var3;
            ng1Var2 = ng1Var3;
            jVar2 = jVar;
            im2Var3 = im2Var;
            im2Var3.i = null;
            jVar2.t = im2Var3;
            jVar2.u = e12Var2;
            jVar2.v = a12Var;
            jVar2.w = ng1Var2;
            jVar2.x = null;
            jVar2.y = null;
            jVar2.B = 3;
            if (ng1Var2.c(null, jVar2) != objF) {
            }
            return objF;
        }
        ng1 ng1Var4 = ng1VarB;
        a12Var = a12Var3;
        it = list.iterator();
        ng1Var = ng1Var4;
        im2Var2 = im2Var;
        e12Var3 = e12Var2;
        kVar = kVar2;
        while (it.hasNext()) {
        }
        jVar2 = jVar;
        e12Var2 = e12Var3;
        ng1Var2 = ng1Var;
        im2Var3 = im2Var2;
        im2Var3.i = null;
        jVar2.t = im2Var3;
        jVar2.u = e12Var2;
        jVar2.v = a12Var;
        jVar2.w = ng1Var2;
        jVar2.x = null;
        jVar2.y = null;
        jVar2.B = 3;
        if (ng1Var2.c(null, jVar2) != objF) {
        }
        return objF;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(r10 r10Var) {
        l lVar;
        if (r10Var instanceof l) {
            lVar = (l) r10Var;
            int i2 = lVar.w;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lVar.w = i2 - Integer.MIN_VALUE;
            } else {
                lVar = new l(r10Var);
            }
        }
        Object obj = lVar.u;
        Object objF = xz0.f();
        int i3 = lVar.w;
        try {
            if (i3 == 0) {
                n32.b(obj);
                lVar.t = this;
                lVar.w = 1;
                if (t(lVar) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
            }
            this = j03.a;
            return this;
        } catch (Throwable th) {
            this.h.setValue(new n02(th));
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v(r10 r10Var) {
        m mVar;
        if (r10Var instanceof m) {
            mVar = (m) r10Var;
            int i2 = mVar.w;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mVar.w = i2 - Integer.MIN_VALUE;
            } else {
                mVar = new m(r10Var);
            }
        }
        Object obj = mVar.u;
        Object objF = xz0.f();
        int i3 = mVar.w;
        try {
            if (i3 == 0) {
                n32.b(obj);
                mVar.t = this;
                mVar.w = 1;
                Object objT = t(mVar);
                this = objT;
                if (objT == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                im2 im2Var = (im2) mVar.t;
                n32.b(obj);
                this = im2Var;
            }
        } catch (Throwable th) {
            this.h.setValue(new n02(th));
        }
        return j03.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v12, types: [im2] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2, types: [im2$n, r10] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [im2] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r2v2, types: [p92] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object w(r10 r10Var) throws FileNotFoundException {
        ?? nVar;
        Closeable closeable;
        Throwable th;
        if (r10Var instanceof n) {
            n nVar2 = (n) r10Var;
            int i2 = nVar2.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nVar2.y = i2 - Integer.MIN_VALUE;
                nVar = nVar2;
            } else {
                nVar = new n(r10Var);
            }
        }
        Object obj = nVar.w;
        Object objF = xz0.f();
        int i3 = nVar.y;
        Throwable th2 = null;
        try {
            if (i3 != 0) {
                if (i3 != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th2 = (Throwable) nVar.v;
                closeable = (Closeable) nVar.u;
                nVar = (im2) nVar.t;
                try {
                    n32.b(obj);
                    return obj;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        throw th;
                    } finally {
                        fu.a(closeable, th);
                    }
                }
            }
            n32.b(obj);
            try {
                FileInputStream fileInputStream = new FileInputStream(q());
                try {
                    ?? r2 = this.b;
                    nVar.t = this;
                    nVar.u = fileInputStream;
                    nVar.v = null;
                    nVar.y = 1;
                    Object from = r2.readFrom(fileInputStream, nVar);
                    if (from == objF) {
                        return objF;
                    }
                    closeable = fileInputStream;
                    obj = from;
                    return obj;
                } catch (Throwable th4) {
                    nVar = this;
                    closeable = fileInputStream;
                    th = th4;
                    throw th;
                }
            } catch (FileNotFoundException e2) {
                nVar = this;
                e = e2;
                if (nVar.q().exists()) {
                    throw e;
                }
                return nVar.b.getDefaultValue();
            }
        } catch (FileNotFoundException e3) {
            e = e3;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: u20 */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0082 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object x(r10 r10Var) throws u20, FileNotFoundException {
        o oVar;
        im2 im2Var;
        u20 u20Var;
        u20 u20Var2;
        IOException e2;
        if (r10Var instanceof o) {
            oVar = (o) r10Var;
            int i2 = oVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                oVar.x = i2 - Integer.MIN_VALUE;
            } else {
                oVar = new o(r10Var);
            }
        }
        Object obj = oVar.v;
        Object objF = xz0.f();
        int i3 = oVar.x;
        try {
        } catch (u20 e3) {
            v20 v20Var = this.c;
            oVar.t = this;
            oVar.u = e3;
            oVar.x = 2;
            Object objA = v20Var.a(e3, oVar);
            if (objA != objF) {
                im2Var = this;
                u20Var = e3;
                obj = objA;
            }
        }
        if (i3 != 0) {
            if (i3 == 1) {
                n32.b(obj);
                return obj;
            }
            if (i3 != 2) {
                if (i3 != 3) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Object obj2 = oVar.u;
                u20Var2 = (u20) oVar.t;
                try {
                    n32.b(obj);
                    return obj2;
                } catch (IOException e4) {
                    e2 = e4;
                    xc0.a(u20Var2, e2);
                    throw u20Var2;
                }
            }
            u20Var = (u20) oVar.u;
            im2Var = (im2) oVar.t;
            n32.b(obj);
            try {
                oVar.t = u20Var;
                oVar.u = obj;
                oVar.x = 3;
                return im2Var.z(obj, oVar) == objF ? objF : obj;
            } catch (IOException e5) {
                u20Var2 = u20Var;
                e2 = e5;
                xc0.a(u20Var2, e2);
                throw u20Var2;
            }
        }
        n32.b(obj);
        oVar.t = this;
        oVar.x = 1;
        Object objW = w(oVar);
        if (objW != objF) {
            return objW;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object y(bn0 bn0Var, a20 a20Var, r10 r10Var) {
        p pVar;
        k40 k40Var;
        im2 im2Var;
        Object obj;
        im2 im2Var2;
        Object obj2;
        if (r10Var instanceof p) {
            pVar = (p) r10Var;
            int i2 = pVar.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pVar.y = i2 - Integer.MIN_VALUE;
            } else {
                pVar = new p(r10Var);
            }
        }
        Object obj3 = pVar.w;
        Object objF = xz0.f();
        int i3 = pVar.y;
        if (i3 == 0) {
            n32.b(obj3);
            k40 k40Var2 = (k40) this.h.getValue();
            k40Var2.a();
            Object objB = k40Var2.b();
            q qVar = new q(bn0Var, objB, null);
            pVar.t = this;
            pVar.u = k40Var2;
            pVar.v = objB;
            pVar.y = 1;
            Object objG = zn.g(a20Var, qVar, pVar);
            if (objG != objF) {
                obj3 = objG;
                k40Var = k40Var2;
                im2Var = this;
                obj = objB;
            }
            return objF;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj2 = pVar.u;
            im2Var2 = (im2) pVar.t;
            n32.b(obj3);
            im2Var2.h.setValue(new k40(obj2, obj2 == null ? obj2.hashCode() : 0));
            return obj2;
        }
        obj = pVar.v;
        k40Var = (k40) pVar.u;
        im2Var = (im2) pVar.t;
        n32.b(obj3);
        k40Var.a();
        if (vz0.a(obj, obj3)) {
            return obj;
        }
        pVar.t = im2Var;
        pVar.u = obj3;
        pVar.v = null;
        pVar.y = 2;
        if (im2Var.z(obj3, pVar) != objF) {
            im2Var2 = im2Var;
            obj2 = obj3;
            im2Var2.h.setValue(new k40(obj2, obj2 == null ? obj2.hashCode() : 0));
            return obj2;
        }
        return objF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.lang.StringBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object z(Object obj, r10 r10Var) throws IOException {
        r rVar;
        File file;
        Closeable closeable;
        im2 im2Var;
        FileOutputStream fileOutputStream;
        if (r10Var instanceof r) {
            rVar = (r) r10Var;
            int i2 = rVar.A;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                rVar.A = i2 - Integer.MIN_VALUE;
            } else {
                rVar = new r(r10Var);
            }
        }
        Object obj2 = rVar.y;
        ?? F = xz0.f();
        int i3 = rVar.A;
        Throwable th = null;
        try {
            if (i3 == 0) {
                n32.b(obj2);
                p(q());
                file = new File(vz0.h(q().getAbsolutePath(), this.f));
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    try {
                        p92 p92Var = this.b;
                        c cVar = new c(fileOutputStream2);
                        rVar.t = this;
                        rVar.u = file;
                        rVar.v = fileOutputStream2;
                        rVar.w = null;
                        rVar.x = fileOutputStream2;
                        rVar.A = 1;
                        if (p92Var.writeTo(obj, cVar, rVar) == F) {
                            return F;
                        }
                        im2Var = this;
                        F = file;
                        fileOutputStream = fileOutputStream2;
                        closeable = fileOutputStream;
                    } catch (Throwable th2) {
                        th = th2;
                        F = file;
                        closeable = fileOutputStream2;
                        throw th;
                    }
                } catch (IOException e2) {
                    e = e2;
                    if (file.exists()) {
                    }
                    throw e;
                }
            } else {
                if (i3 != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fileOutputStream = (FileOutputStream) rVar.x;
                th = (Throwable) rVar.w;
                closeable = (Closeable) rVar.v;
                F = (File) rVar.u;
                im2Var = (im2) rVar.t;
                try {
                    n32.b(obj2);
                    F = F;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        fu.a(closeable, th);
                        throw th4;
                    }
                }
            }
            fileOutputStream.getFD().sync();
            j03 j03Var = j03.a;
            fu.a(closeable, th);
            if (F.renameTo(im2Var.q())) {
                return j03.a;
            }
            throw new IOException("Unable to rename " + F + ".This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
        } catch (IOException e3) {
            e = e3;
            file = F;
            if (file.exists()) {
                file.delete();
            }
            throw e;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public final Set a() {
            return im2.l;
        }

        public final Object b() {
            return im2.m;
        }

        public a() {
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class b {

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class a extends b {
            public final aq2 a;

            public a(aq2 aq2Var) {
                super(null);
                this.a = aq2Var;
            }

            public aq2 a() {
                return this.a;
            }
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: im2$b$b, reason: collision with other inner class name */
        public static final class C0054b extends b {
            public final bn0 a;
            public final ax b;
            public final aq2 c;
            public final a20 d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0054b(bn0 bn0Var, ax axVar, aq2 aq2Var, a20 a20Var) {
                super(null);
                bn0Var.getClass();
                axVar.getClass();
                a20Var.getClass();
                this.a = bn0Var;
                this.b = axVar;
                this.c = aq2Var;
                this.d = a20Var;
            }

            public final ax a() {
                return this.b;
            }

            public final a20 b() {
                return this.d;
            }

            public aq2 c() {
                return this.c;
            }

            public final bn0 d() {
                return this.a;
            }
        }

        public /* synthetic */ b(d50 d50Var) {
            this();
        }

        public b() {
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class c extends OutputStream {
        public final FileOutputStream a;

        public c(FileOutputStream fileOutputStream) {
            fileOutputStream.getClass();
            this.a = fileOutputStream;
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            this.a.flush();
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            bArr.getClass();
            this.a.write(bArr);
        }

        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
            this.a.write(i);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            bArr.getClass();
            this.a.write(bArr, i, i2);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
