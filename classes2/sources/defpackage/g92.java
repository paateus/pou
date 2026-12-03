package defpackage;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class g92 extends u92 {
    public final Map a;
    public final Map b;
    public final Map c;
    public final Map d;
    public final Map e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g92(Map map, Map map2, Map map3, Map map4, Map map5) {
        super(null);
        map.getClass();
        map2.getClass();
        map3.getClass();
        map4.getClass();
        map5.getClass();
        this.a = map;
        this.b = map2;
        this.c = map3;
        this.d = map4;
        this.e = map5;
    }

    @Override // defpackage.u92
    public void a(w92 w92Var) {
        w92Var.getClass();
        for (Map.Entry entry : this.a.entrySet()) {
            ae3.a(entry.getValue());
        }
        for (Map.Entry entry2 : this.b.entrySet()) {
            l61 l61Var = (l61) entry2.getKey();
            for (Map.Entry entry3 : ((Map) entry2.getValue()).entrySet()) {
                l61 l61Var2 = (l61) entry3.getKey();
                y61 y61Var = (y61) entry3.getValue();
                l61Var.getClass();
                l61Var2.getClass();
                y61Var.getClass();
                w92Var.c(l61Var, l61Var2, y61Var);
            }
        }
        for (Map.Entry entry4 : this.c.entrySet()) {
            l61 l61Var3 = (l61) entry4.getKey();
            nm0 nm0Var = (nm0) entry4.getValue();
            l61Var3.getClass();
            nm0Var.getClass();
            w92Var.a(l61Var3, (nm0) ey2.c(nm0Var, 1));
        }
        for (Map.Entry entry5 : this.e.entrySet()) {
            l61 l61Var4 = (l61) entry5.getKey();
            nm0 nm0Var2 = (nm0) entry5.getValue();
            l61Var4.getClass();
            nm0Var2.getClass();
            w92Var.b(l61Var4, (nm0) ey2.c(nm0Var2, 1));
        }
    }

    @Override // defpackage.u92
    public y61 b(l61 l61Var, List list) {
        l61Var.getClass();
        list.getClass();
        ae3.a(this.a.get(l61Var));
        return null;
    }

    @Override // defpackage.u92
    public b60 d(l61 l61Var, String str) {
        l61Var.getClass();
        Map map = (Map) this.d.get(l61Var);
        y61 y61Var = map != null ? (y61) map.get(str) : null;
        if (y61Var == null) {
            y61Var = null;
        }
        if (y61Var != null) {
            return y61Var;
        }
        Object obj = this.e.get(l61Var);
        nm0 nm0Var = ey2.g(obj, 1) ? (nm0) obj : null;
        if (nm0Var != null) {
            return (b60) nm0Var.invoke(str);
        }
        return null;
    }

    @Override // defpackage.u92
    public l92 e(l61 l61Var, Object obj) {
        l61Var.getClass();
        obj.getClass();
        if (!gs1.i(obj, l61Var)) {
            return null;
        }
        Map map = (Map) this.b.get(l61Var);
        y61 y61Var = map != null ? (y61) map.get(g12.b(obj.getClass())) : null;
        if (y61Var == null) {
            y61Var = null;
        }
        if (y61Var != null) {
            return y61Var;
        }
        Object obj2 = this.c.get(l61Var);
        nm0 nm0Var = ey2.g(obj2, 1) ? (nm0) obj2 : null;
        if (nm0Var != null) {
            return (l92) nm0Var.invoke(obj);
        }
        return null;
    }
}
