package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class qz0 extends oz0 implements gu {
    public static final a e = new a(null);
    public static final qz0 f = new qz0(1, 0);

    public qz0(int i, int i2) {
        super(i, i2, 1);
    }

    @Override // defpackage.oz0
    public boolean equals(Object obj) {
        if (!(obj instanceof qz0)) {
            return false;
        }
        if (isEmpty() && ((qz0) obj).isEmpty()) {
            return true;
        }
        qz0 qz0Var = (qz0) obj;
        return f() == qz0Var.f() && g() == qz0Var.g();
    }

    @Override // defpackage.oz0
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (f() * 31) + g();
    }

    @Override // defpackage.oz0, defpackage.gu
    public boolean isEmpty() {
        return f() > g();
    }

    public boolean o(int i) {
        return f() <= i && i <= g();
    }

    @Override // defpackage.gu
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public Integer e() {
        return Integer.valueOf(g());
    }

    @Override // defpackage.gu
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public Integer d() {
        return Integer.valueOf(f());
    }

    @Override // defpackage.oz0
    public String toString() {
        return f() + ".." + g();
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public final qz0 a() {
            return qz0.f;
        }

        public a() {
        }
    }
}
