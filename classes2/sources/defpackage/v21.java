package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class v21 implements kr2 {
    public static final a d = new a(null);
    public final a31 a;
    public final u92 b;
    public final a60 c;

    public v21(a31 a31Var, u92 u92Var) {
        this.a = a31Var;
        this.b = u92Var;
        this.c = new a60();
    }

    @Override // defpackage.e92
    public u92 a() {
        return this.b;
    }

    @Override // defpackage.kr2
    public final String b(l92 l92Var, Object obj) {
        l92Var.getClass();
        l41 l41Var = new l41();
        try {
            k41.b(this, l41Var, l92Var, obj);
            return l41Var.toString();
        } finally {
            l41Var.g();
        }
    }

    @Override // defpackage.kr2
    public final Object c(b60 b60Var, String str) {
        b60Var.getClass();
        str.getClass();
        lr2 lr2Var = new lr2(str);
        Object objR = new er2(this, ab3.OBJ, lr2Var, b60Var.getDescriptor(), null).r(b60Var);
        lr2Var.w();
        return objR;
    }

    public final Object d(b60 b60Var, i31 i31Var) {
        b60Var.getClass();
        i31Var.getClass();
        return hx2.a(this, i31Var, b60Var);
    }

    public final a31 e() {
        return this.a;
    }

    public final a60 f() {
        return this.c;
    }

    public /* synthetic */ v21(a31 a31Var, u92 u92Var, d50 d50Var) {
        this(a31Var, u92Var);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends v21 {
        public a() {
            super(new a31(false, false, false, false, false, false, null, false, false, null, false, false, 4095, null), v92.a(), null);
        }

        public /* synthetic */ a(d50 d50Var) {
            this();
        }
    }
}
