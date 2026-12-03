package defpackage;

import defpackage.f92;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class q10 implements y61 {
    public final l61 a;
    public final y61 b;
    public final List c;
    public final y82 d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends t71 implements nm0 {
        public a() {
            super(1);
        }

        public final void a(ot otVar) {
            y82 descriptor;
            otVar.getClass();
            y61 y61Var = q10.this.b;
            List annotations = (y61Var == null || (descriptor = y61Var.getDescriptor()) == null) ? null : descriptor.getAnnotations();
            if (annotations == null) {
                annotations = tv.l();
            }
            otVar.h(annotations);
        }

        @Override // defpackage.nm0
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((ot) obj);
            return j03.a;
        }
    }

    public q10(l61 l61Var, y61 y61Var, y61[] y61VarArr) {
        l61Var.getClass();
        y61VarArr.getClass();
        this.a = l61Var;
        this.b = y61Var;
        this.c = mj.c(y61VarArr);
        this.d = l10.c(c92.c("kotlinx.serialization.ContextualSerializer", f92.a.a, new y82[0], new a()), l61Var);
    }

    public final y61 b(u92 u92Var) {
        y61 y61VarB = u92Var.b(this.a, this.c);
        if (y61VarB != null) {
            return y61VarB;
        }
        y61 y61Var = this.b;
        if (y61Var != null) {
            return y61Var;
        }
        js1.d(this.a);
        jb4.a();
        return null;
    }

    @Override // defpackage.b60
    public Object deserialize(w40 w40Var) {
        w40Var.getClass();
        return w40Var.r(b(w40Var.a()));
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public y82 getDescriptor() {
        return this.d;
    }

    @Override // defpackage.l92
    public void serialize(yb0 yb0Var, Object obj) {
        yb0Var.getClass();
        obj.getClass();
        yb0Var.p(b(yb0Var.a()), obj);
    }
}
