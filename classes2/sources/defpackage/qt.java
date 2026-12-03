package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class qt implements q92 {
    public final nm0 a;
    public final a b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends ClassValue {
        public a() {
        }

        @Override // java.lang.ClassValue
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public zo computeValue(Class cls) {
            cls.getClass();
            return new zo((y61) qt.this.a.invoke(w41.c(cls)));
        }
    }

    public qt(nm0 nm0Var) {
        nm0Var.getClass();
        this.a = nm0Var;
        this.b = c();
    }

    @Override // defpackage.q92
    public y61 a(l61 l61Var) {
        l61Var.getClass();
        return ((zo) this.b.get(w41.a(l61Var))).a;
    }

    public final a c() {
        return new a();
    }
}
