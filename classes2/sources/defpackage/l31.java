package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class l31 {
    public final bb0 a;
    public boolean b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public /* synthetic */ class a extends nn0 implements bn0 {
        public a(Object obj) {
            super(2, obj, l31.class, "readIfAbsent", "readIfAbsent(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", 0);
        }

        public final Boolean f(y82 y82Var, int i) {
            y82Var.getClass();
            return Boolean.valueOf(((l31) this.receiver).e(y82Var, i));
        }

        @Override // defpackage.bn0
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return f((y82) obj, ((Number) obj2).intValue());
        }
    }

    public l31(y82 y82Var) {
        y82Var.getClass();
        this.a = new bb0(y82Var, new a(this));
    }

    public final boolean b() {
        return this.b;
    }

    public final void c(int i) {
        this.a.a(i);
    }

    public final int d() {
        return this.a.d();
    }

    public final boolean e(y82 y82Var, int i) {
        boolean z = !y82Var.i(i) && y82Var.h(i).c();
        this.b = z;
        return z;
    }
}
