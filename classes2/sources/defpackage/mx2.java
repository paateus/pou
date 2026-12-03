package defpackage;

import defpackage.xx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class mx2 implements y61 {
    public final y61 a;
    public final y61 b;
    public final y61 c;
    public final y82 d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends t71 implements nm0 {
        public a() {
            super(1);
        }

        public final void a(ot otVar) {
            otVar.getClass();
            ot.b(otVar, "first", mx2.this.a.getDescriptor(), null, false, 12, null);
            ot.b(otVar, "second", mx2.this.b.getDescriptor(), null, false, 12, null);
            ot.b(otVar, "third", mx2.this.c.getDescriptor(), null, false, 12, null);
        }

        @Override // defpackage.nm0
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((ot) obj);
            return j03.a;
        }
    }

    public mx2(y61 y61Var, y61 y61Var2, y61 y61Var3) {
        y61Var.getClass();
        y61Var2.getClass();
        y61Var3.getClass();
        this.a = y61Var;
        this.b = y61Var2;
        this.c = y61Var3;
        this.d = c92.b("kotlin.Triple", new y82[0], new a());
    }

    public final lx2 d(xx xxVar) {
        Object objC = xx.a.c(xxVar, getDescriptor(), 0, this.a, null, 8, null);
        Object objC2 = xx.a.c(xxVar, getDescriptor(), 1, this.b, null, 8, null);
        Object objC3 = xx.a.c(xxVar, getDescriptor(), 2, this.c, null, 8, null);
        xxVar.b(getDescriptor());
        return new lx2(objC, objC2, objC3);
    }

    public final lx2 e(xx xxVar) {
        Object objC = wx2.a;
        Object objC2 = wx2.a;
        Object objC3 = wx2.a;
        while (true) {
            int i = xxVar.i(getDescriptor());
            if (i == -1) {
                xxVar.b(getDescriptor());
                if (objC == wx2.a) {
                    throw new k92("Element 'first' is missing");
                }
                if (objC2 == wx2.a) {
                    throw new k92("Element 'second' is missing");
                }
                if (objC3 != wx2.a) {
                    return new lx2(objC, objC2, objC3);
                }
                throw new k92("Element 'third' is missing");
            }
            if (i == 0) {
                objC = xx.a.c(xxVar, getDescriptor(), 0, this.a, null, 8, null);
            } else if (i == 1) {
                objC2 = xx.a.c(xxVar, getDescriptor(), 1, this.b, null, 8, null);
            } else {
                if (i != 2) {
                    throw new k92("Unexpected index " + i);
                }
                objC3 = xx.a.c(xxVar, getDescriptor(), 2, this.c, null, 8, null);
            }
        }
    }

    @Override // defpackage.b60
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public lx2 deserialize(w40 w40Var) {
        w40Var.getClass();
        xx xxVarC = w40Var.c(getDescriptor());
        return xxVarC.y() ? d(xxVarC) : e(xxVarC);
    }

    @Override // defpackage.l92
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void serialize(yb0 yb0Var, lx2 lx2Var) {
        yb0Var.getClass();
        lx2Var.getClass();
        yx yxVarC = yb0Var.c(getDescriptor());
        yxVarC.B(getDescriptor(), 0, this.a, lx2Var.a());
        yxVarC.B(getDescriptor(), 1, this.b, lx2Var.b());
        yxVarC.B(getDescriptor(), 2, this.c, lx2Var.c());
        yxVarC.b(getDescriptor());
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public y82 getDescriptor() {
        return this.d;
    }
}
