package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class no1 extends e71 {
    public final y82 c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends t71 implements nm0 {
        public final /* synthetic */ y61 i;
        public final /* synthetic */ y61 j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(y61 y61Var, y61 y61Var2) {
            super(1);
            this.i = y61Var;
            this.j = y61Var2;
        }

        public final void a(ot otVar) {
            otVar.getClass();
            ot.b(otVar, "first", this.i.getDescriptor(), null, false, 12, null);
            ot.b(otVar, "second", this.j.getDescriptor(), null, false, 12, null);
        }

        @Override // defpackage.nm0
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((ot) obj);
            return j03.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public no1(y61 y61Var, y61 y61Var2) {
        super(y61Var, y61Var2, null);
        y61Var.getClass();
        y61Var2.getClass();
        this.c = c92.b("kotlin.Pair", new y82[0], new a(y61Var, y61Var2));
    }

    @Override // defpackage.e71
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Object a(lo1 lo1Var) {
        lo1Var.getClass();
        return lo1Var.c();
    }

    @Override // defpackage.e71
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public Object b(lo1 lo1Var) {
        lo1Var.getClass();
        return lo1Var.d();
    }

    @Override // defpackage.e71
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public lo1 c(Object obj, Object obj2) {
        return xx2.a(obj, obj2);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public y82 getDescriptor() {
        return this.c;
    }
}
