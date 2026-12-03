package defpackage;

import defpackage.mk2;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract /* synthetic */ class ei0 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends lt2 implements bn0 {
        public int t;
        public final /* synthetic */ mk2 u;
        public final /* synthetic */ mh0 v;
        public final /* synthetic */ kg1 w;
        public final /* synthetic */ Object x;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: ei0$a$a, reason: collision with other inner class name */
        public static final class C0020a extends lt2 implements bn0 {
            public int t;
            public /* synthetic */ int u;

            public C0020a(r10 r10Var) {
                super(2, r10Var);
            }

            @Override // defpackage.ok
            public final r10 create(Object obj, r10 r10Var) {
                C0020a c0020a = new C0020a(r10Var);
                c0020a.u = ((Number) obj).intValue();
                return c0020a;
            }

            public final Object f(int i, r10 r10Var) {
                return ((C0020a) create(Integer.valueOf(i), r10Var)).invokeSuspend(j03.a);
            }

            @Override // defpackage.bn0
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return f(((Number) obj).intValue(), (r10) obj2);
            }

            @Override // defpackage.ok
            public final Object invokeSuspend(Object obj) throws Throwable {
                xz0.f();
                if (this.t == 0) {
                    n32.b(obj);
                    return fn.a(this.u > 0);
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class b extends lt2 implements bn0 {
            public int t;
            public /* synthetic */ Object u;
            public final /* synthetic */ mh0 v;
            public final /* synthetic */ kg1 w;
            public final /* synthetic */ Object x;

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            /* renamed from: ei0$a$b$a, reason: collision with other inner class name */
            public /* synthetic */ class C0021a {
                public static final /* synthetic */ int[] a;

                static {
                    int[] iArr = new int[kk2.values().length];
                    try {
                        iArr[kk2.a.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[kk2.b.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[kk2.c.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(mh0 mh0Var, kg1 kg1Var, Object obj, r10 r10Var) {
                super(2, r10Var);
                this.v = mh0Var;
                this.w = kg1Var;
                this.x = obj;
            }

            @Override // defpackage.ok
            public final r10 create(Object obj, r10 r10Var) {
                b bVar = new b(this.v, this.w, this.x, r10Var);
                bVar.u = obj;
                return bVar;
            }

            @Override // defpackage.bn0
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kk2 kk2Var, r10 r10Var) {
                return ((b) create(kk2Var, r10Var)).invokeSuspend(j03.a);
            }

            @Override // defpackage.ok
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objF = xz0.f();
                int i = this.t;
                if (i == 0) {
                    n32.b(obj);
                    int i2 = C0021a.a[((kk2) this.u).ordinal()];
                    if (i2 == 1) {
                        mh0 mh0Var = this.v;
                        kg1 kg1Var = this.w;
                        this.t = 1;
                        if (mh0Var.collect(kg1Var, this) == objF) {
                            return objF;
                        }
                    } else if (i2 != 2) {
                        if (i2 != 3) {
                            iq3.a();
                            return null;
                        }
                        Object obj2 = this.x;
                        ot2 ot2Var = hk2.a;
                        kg1 kg1Var2 = this.w;
                        if (obj2 == ot2Var) {
                            kg1Var2.c();
                        } else {
                            fn.a(kg1Var2.d(obj2));
                        }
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(mk2 mk2Var, mh0 mh0Var, kg1 kg1Var, Object obj, r10 r10Var) {
            super(2, r10Var);
            this.u = mk2Var;
            this.v = mh0Var;
            this.w = kg1Var;
            this.x = obj;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return new a(this.u, this.v, this.w, this.x, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((a) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x003b, code lost:
        
            if (r8.collect(r1, r7) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0065, code lost:
        
            if (r8.collect(r1, r7) != r0) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0089, code lost:
        
            if (defpackage.rh0.j(r8, r1, r7) == r0) goto L28;
         */
        @Override // defpackage.ok
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = xz0.f();
            int i = this.t;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        n32.b(obj);
                        mh0 mh0Var = this.v;
                        kg1 kg1Var = this.w;
                        this.t = 3;
                    } else if (i != 3 && i != 4) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                }
                n32.b(obj);
                return j03.a;
            }
            n32.b(obj);
            mk2 mk2Var = this.u;
            mk2.a aVar = mk2.a;
            if (mk2Var != aVar.a()) {
                if (this.u == aVar.b()) {
                    bq2 bq2VarE = this.w.e();
                    C0020a c0020a = new C0020a(null);
                    this.t = 2;
                    if (rh0.s(bq2VarE, c0020a, this) != objF) {
                        mh0 mh0Var2 = this.v;
                        kg1 kg1Var2 = this.w;
                        this.t = 3;
                    }
                } else {
                    mh0 mh0VarK = rh0.k(this.u.a(this.w.e()));
                    b bVar = new b(this.v, this.w, this.x, null);
                    this.t = 4;
                }
                return objF;
            }
            mh0 mh0Var3 = this.v;
            kg1 kg1Var3 = this.w;
            this.t = 1;
        }
    }

    public static final fk2 a(kg1 kg1Var) {
        return new p02(kg1Var, null);
    }

    public static final bq2 b(mg1 mg1Var) {
        return new q02(mg1Var, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final lk2 c(mh0 mh0Var, int i) {
        cs csVar;
        mh0 mh0VarJ;
        int iC = h02.c(i, zr.Po.a()) - i;
        if (!(mh0Var instanceof cs) || (mh0VarJ = (csVar = (cs) mh0Var).j()) == null) {
            return new lk2(mh0Var, iC, qn.a, sb0.a);
        }
        int i2 = csVar.b;
        if (i2 != -3 && i2 != -2 && i2 != 0) {
            iC = i2;
        } else if (csVar.c == qn.a) {
            if (i2 == 0) {
                iC = 0;
            }
        } else if (i == 0) {
            iC = 1;
        }
        return new lk2(mh0VarJ, iC, csVar.c, csVar.a);
    }

    public static final b21 d(o20 o20Var, a20 a20Var, mh0 mh0Var, kg1 kg1Var, mk2 mk2Var, Object obj) {
        return zn.c(o20Var, a20Var, vz0.a(mk2Var, mk2.a.a()) ? s20.a : s20.d, new a(mk2Var, mh0Var, kg1Var, obj, null));
    }

    public static final fk2 e(fk2 fk2Var, bn0 bn0Var) {
        return new ms2(fk2Var, bn0Var);
    }

    public static final fk2 f(mh0 mh0Var, o20 o20Var, mk2 mk2Var, int i) {
        lk2 lk2VarC = c(mh0Var, i);
        kg1 kg1VarA = hk2.a(i, lk2VarC.b, lk2VarC.c);
        return new p02(kg1VarA, d(o20Var, lk2VarC.d, lk2VarC.a, kg1VarA, mk2Var, hk2.a));
    }

    public static /* synthetic */ fk2 g(mh0 mh0Var, o20 o20Var, mk2 mk2Var, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return rh0.G(mh0Var, o20Var, mk2Var, i);
    }
}
