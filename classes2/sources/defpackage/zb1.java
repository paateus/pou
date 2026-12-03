package defpackage;

import defpackage.xx;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class zb1 extends f {
    public final y61 a;
    public final y61 b;

    public zb1(y61 y61Var, y61 y61Var2) {
        super(null);
        this.a = y61Var;
        this.b = y61Var2;
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public abstract y82 getDescriptor();

    public final y61 m() {
        return this.a;
    }

    public final y61 n() {
        return this.b;
    }

    @Override // defpackage.f
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public final void g(xx xxVar, Map map, int i, int i2) {
        xxVar.getClass();
        map.getClass();
        if (i2 < 0) {
            kn.a("Size must be known in advance when using READ_ALL");
            return;
        }
        oz0 oz0VarM = h02.m(h02.n(0, i2 * 2), 2);
        int iF = oz0VarM.f();
        int iG = oz0VarM.g();
        int iH = oz0VarM.h();
        if ((iH <= 0 || iF > iG) && (iH >= 0 || iG > iF)) {
            return;
        }
        while (true) {
            h(xxVar, i + iF, map, false);
            if (iF == iG) {
                return;
            } else {
                iF += iH;
            }
        }
    }

    @Override // defpackage.f
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public final void h(xx xxVar, int i, Map map, boolean z) {
        int i2;
        xxVar.getClass();
        map.getClass();
        Object objC = xx.a.c(xxVar, getDescriptor(), i, this.a, null, 8, null);
        if (z) {
            i2 = xxVar.i(getDescriptor());
            if (i2 != i + 1) {
                c23.a("Value must follow key in a map, index for key: ", i, ", returned index for value: ", i2);
                return;
            }
        } else {
            i2 = i + 1;
        }
        int i3 = i2;
        map.put(objC, (!map.containsKey(objC) || (this.b.getDescriptor().getKind() instanceof ex1)) ? xx.a.c(xxVar, getDescriptor(), i3, this.b, null, 8, null) : xxVar.o(getDescriptor(), i3, this.b, dc1.j(map, objC)));
    }

    @Override // defpackage.l92
    public void serialize(yb0 yb0Var, Object obj) {
        yb0Var.getClass();
        int iE = e(obj);
        y82 descriptor = getDescriptor();
        yx yxVarG = yb0Var.G(descriptor, iE);
        Iterator itD = d(obj);
        int i = 0;
        while (itD.hasNext()) {
            Map.Entry entry = (Map.Entry) itD.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            yxVarG.B(getDescriptor(), i, m(), key);
            i += 2;
            yxVarG.B(getDescriptor(), i2, n(), value);
        }
        yxVarG.b(descriptor);
    }

    public /* synthetic */ zb1(y61 y61Var, y61 y61Var2, d50 d50Var) {
        this(y61Var, y61Var2);
    }
}
