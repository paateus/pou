package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ms2 implements fk2 {
    public final fk2 a;
    public final bn0 b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends s10 {
        public /* synthetic */ Object t;
        public int v;

        public a(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.t = obj;
            this.v |= Integer.MIN_VALUE;
            return ms2.this.collect(null, this);
        }
    }

    public ms2(fk2 fk2Var, bn0 bn0Var) {
        this.a = fk2Var;
        this.b = bn0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fk2, defpackage.mh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(nh0 nh0Var, r10 r10Var) throws Throwable {
        a aVar;
        if (r10Var instanceof a) {
            aVar = (a) r10Var;
            int i = aVar.v;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.v = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(r10Var);
            }
        }
        Object obj = aVar.t;
        Object objF = xz0.f();
        int i2 = aVar.v;
        if (i2 == 0) {
            n32.b(obj);
            fk2 fk2Var = this.a;
            ls2 ls2Var = new ls2(nh0Var, this.b);
            aVar.v = 1;
            if (fk2Var.collect(ls2Var, aVar) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        jb4.a();
        return null;
    }
}
