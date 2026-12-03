package defpackage;

import defpackage.xx;
import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class pv extends f {
    public final y61 a;

    public pv(y61 y61Var) {
        super(null);
        this.a = y61Var;
    }

    @Override // defpackage.f
    public final void g(xx xxVar, Object obj, int i, int i2) {
        xxVar.getClass();
        if (i2 < 0) {
            kn.a("Size must be known in advance when using READ_ALL");
            return;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            h(xxVar, i + i3, obj, false);
        }
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public abstract y82 getDescriptor();

    @Override // defpackage.f
    public void h(xx xxVar, int i, Object obj, boolean z) {
        xxVar.getClass();
        n(obj, i, xx.a.c(xxVar, getDescriptor(), i, this.a, null, 8, null));
    }

    public abstract void n(Object obj, int i, Object obj2);

    @Override // defpackage.l92
    public void serialize(yb0 yb0Var, Object obj) {
        yb0Var.getClass();
        int iE = e(obj);
        y82 descriptor = getDescriptor();
        yx yxVarG = yb0Var.G(descriptor, iE);
        Iterator itD = d(obj);
        for (int i = 0; i < iE; i++) {
            yxVarG.B(getDescriptor(), i, this.a, itD.next());
        }
        yxVarG.b(descriptor);
    }

    public /* synthetic */ pv(y61 y61Var, d50 d50Var) {
        this(y61Var);
    }
}
