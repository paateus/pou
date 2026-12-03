package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class wp2 implements mk2 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends lt2 implements bn0 {
        public int t;
        public /* synthetic */ Object u;
        public final /* synthetic */ bq2 v;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: wp2$a$a, reason: collision with other inner class name */
        public static final class C0040a implements nh0 {
            public final /* synthetic */ a12 a;
            public final /* synthetic */ nh0 b;

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            /* renamed from: wp2$a$a$a, reason: collision with other inner class name */
            public static final class C0041a extends s10 {
                public /* synthetic */ Object t;
                public int v;

                public C0041a(r10 r10Var) {
                    super(r10Var);
                }

                @Override // defpackage.ok
                public final Object invokeSuspend(Object obj) {
                    this.t = obj;
                    this.v |= Integer.MIN_VALUE;
                    return C0040a.this.b(0, this);
                }
            }

            public C0040a(a12 a12Var, nh0 nh0Var) {
                this.a = a12Var;
                this.b = nh0Var;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object b(int i, r10 r10Var) throws Throwable {
                C0041a c0041a;
                if (r10Var instanceof C0041a) {
                    c0041a = (C0041a) r10Var;
                    int i2 = c0041a.v;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        c0041a.v = i2 - Integer.MIN_VALUE;
                    } else {
                        c0041a = new C0041a(r10Var);
                    }
                }
                Object obj = c0041a.t;
                Object objF = xz0.f();
                int i3 = c0041a.v;
                if (i3 == 0) {
                    n32.b(obj);
                    if (i > 0) {
                        a12 a12Var = this.a;
                        if (!a12Var.a) {
                            a12Var.a = true;
                            nh0 nh0Var = this.b;
                            kk2 kk2Var = kk2.a;
                            c0041a.v = 1;
                            if (nh0Var.emit(kk2Var, c0041a) == objF) {
                                return objF;
                            }
                        }
                    }
                    return j03.a;
                }
                if (i3 != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
                return j03.a;
            }

            @Override // defpackage.nh0
            public /* bridge */ /* synthetic */ Object emit(Object obj, r10 r10Var) {
                return b(((Number) obj).intValue(), r10Var);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(bq2 bq2Var, r10 r10Var) {
            super(2, r10Var);
            this.v = bq2Var;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            a aVar = new a(this.v, r10Var);
            aVar.u = obj;
            return aVar;
        }

        @Override // defpackage.bn0
        public final Object invoke(nh0 nh0Var, r10 r10Var) {
            return ((a) create(nh0Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = xz0.f();
            int i = this.t;
            if (i == 0) {
                n32.b(obj);
                nh0 nh0Var = (nh0) this.u;
                a12 a12Var = new a12();
                bq2 bq2Var = this.v;
                C0040a c0040a = new C0040a(a12Var, nh0Var);
                this.t = 1;
                if (bq2Var.collect(c0040a, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
            }
            jb4.a();
            return null;
        }
    }

    @Override // defpackage.mk2
    public mh0 a(bq2 bq2Var) {
        return rh0.u(new a(bq2Var, null));
    }

    public String toString() {
        return "SharingStarted.Lazily";
    }
}
