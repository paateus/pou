package defpackage;

import defpackage.ws1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class m31 implements y61 {
    public static final m31 a = new m31();
    public static final y82 b = c92.c("kotlinx.serialization.json.JsonElement", ws1.b.a, new y82[0], a.i);

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends t71 implements nm0 {
        public static final a i = new a();

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: m31$a$a, reason: collision with other inner class name */
        public static final class C0033a extends t71 implements lm0 {
            public static final C0033a i = new C0033a();

            public C0033a() {
                super(0);
            }

            @Override // defpackage.lm0
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final y82 invoke() {
                return i41.a.getDescriptor();
            }
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class b extends t71 implements lm0 {
            public static final b i = new b();

            public b() {
                super(0);
            }

            @Override // defpackage.lm0
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final y82 invoke() {
                return a41.a.getDescriptor();
            }
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class c extends t71 implements lm0 {
            public static final c i = new c();

            public c() {
                super(0);
            }

            @Override // defpackage.lm0
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final y82 invoke() {
                return w31.a.getDescriptor();
            }
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class d extends t71 implements lm0 {
            public static final d i = new d();

            public d() {
                super(0);
            }

            @Override // defpackage.lm0
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final y82 invoke() {
                return d41.a.getDescriptor();
            }
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class e extends t71 implements lm0 {
            public static final e i = new e();

            public e() {
                super(0);
            }

            @Override // defpackage.lm0
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final y82 invoke() {
                return x21.a.getDescriptor();
            }
        }

        public a() {
            super(1);
        }

        public final void a(ot otVar) {
            otVar.getClass();
            ot.b(otVar, "JsonPrimitive", n31.f(C0033a.i), null, false, 12, null);
            ot.b(otVar, "JsonNull", n31.f(b.i), null, false, 12, null);
            ot.b(otVar, "JsonLiteral", n31.f(c.i), null, false, 12, null);
            ot.b(otVar, "JsonObject", n31.f(d.i), null, false, 12, null);
            ot.b(otVar, "JsonArray", n31.f(e.i), null, false, 12, null);
        }

        @Override // defpackage.nm0
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((ot) obj);
            return j03.a;
        }
    }

    @Override // defpackage.b60
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public i31 deserialize(w40 w40Var) {
        w40Var.getClass();
        return n31.d(w40Var).j();
    }

    @Override // defpackage.l92
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(yb0 yb0Var, i31 i31Var) {
        yb0Var.getClass();
        i31Var.getClass();
        n31.h(yb0Var);
        if (i31Var instanceof f41) {
            yb0Var.p(i41.a, i31Var);
        } else if (i31Var instanceof b41) {
            yb0Var.p(d41.a, i31Var);
        } else if (i31Var instanceof w21) {
            yb0Var.p(x21.a, i31Var);
        }
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public y82 getDescriptor() {
        return b;
    }
}
