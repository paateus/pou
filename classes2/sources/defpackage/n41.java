package defpackage;

import defpackage.f92;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class n41 extends r {
    public final b41 f;
    public final String g;
    public final y82 h;
    public int i;
    public boolean j;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public /* synthetic */ class a extends nn0 implements lm0 {
        public a(Object obj) {
            super(0, obj, y31.class, "buildAlternativeNamesMap", "buildAlternativeNamesMap(Lkotlinx/serialization/descriptors/SerialDescriptor;)Ljava/util/Map;", 1);
        }

        @Override // defpackage.lm0
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public final Map invoke() {
            return y31.a((y82) this.receiver);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n41(v21 v21Var, b41 b41Var, String str, y82 y82Var) {
        super(v21Var, b41Var, null);
        v21Var.getClass();
        b41Var.getClass();
        this.f = b41Var;
        this.g = str;
        this.h = y82Var;
    }

    @Override // defpackage.ui1
    public String a0(y82 y82Var, int i) {
        Object next;
        y82Var.getClass();
        String strF = y82Var.f(i);
        if (this.e.j() && !s0().keySet().contains(strF)) {
            Map map = (Map) j41.a(d()).b(y82Var, y31.c(), new a(y82Var));
            Iterator it = s0().keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                Integer num = (Integer) map.get((String) next);
                if (num != null && num.intValue() == i) {
                    break;
                }
            }
            String str = (String) next;
            if (str != null) {
                return str;
            }
        }
        return strF;
    }

    @Override // defpackage.r, defpackage.xx
    public void b(y82 y82Var) {
        Set setJ;
        y82Var.getClass();
        if (this.e.g() || (y82Var.getKind() instanceof ws1)) {
            return;
        }
        if (this.e.j()) {
            Set setA = t31.a(y82Var);
            Map map = (Map) j41.a(d()).a(y82Var, y31.c());
            Set setKeySet = map != null ? map.keySet() : null;
            if (setKeySet == null) {
                setKeySet = vj2.e();
            }
            setJ = wj2.j(setA, setKeySet);
        } else {
            setJ = t31.a(y82Var);
        }
        for (String str : s0().keySet()) {
            if (!setJ.contains(str) && !vz0.a(str, this.g)) {
                throw r31.g(str, s0().toString());
            }
        }
    }

    @Override // defpackage.r, defpackage.w40
    public xx c(y82 y82Var) {
        y82Var.getClass();
        return y82Var == this.h ? this : super.c(y82Var);
    }

    @Override // defpackage.r
    public i31 e0(String str) {
        str.getClass();
        return (i31) dc1.j(s0(), str);
    }

    @Override // defpackage.xx
    public int i(y82 y82Var) {
        y82Var.getClass();
        while (this.i < y82Var.e()) {
            int i = this.i;
            this.i = i + 1;
            String strV = V(y82Var, i);
            int i2 = this.i - 1;
            this.j = false;
            if (s0().containsKey(strV) || u0(y82Var, i2)) {
                if (!this.e.d() || !v0(y82Var, i2, strV)) {
                    return i2;
                }
            }
        }
        return -1;
    }

    public final boolean u0(y82 y82Var, int i) {
        boolean z = (d().e().f() || y82Var.i(i) || !y82Var.h(i).c()) ? false : true;
        this.j = z;
        return z;
    }

    public final boolean v0(y82 y82Var, int i, String str) {
        v21 v21VarD = d();
        y82 y82VarH = y82Var.h(i);
        if (!y82VarH.c() && (e0(str) instanceof z31)) {
            return true;
        }
        if (vz0.a(y82VarH.getKind(), f92.b.a)) {
            i31 i31VarE0 = e0(str);
            f41 f41Var = i31VarE0 instanceof f41 ? (f41) i31VarE0 : null;
            String strF = f41Var != null ? k31.f(f41Var) : null;
            if (strF != null && y31.d(y82VarH, v21VarD, strF) == -3) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.r
    /* renamed from: w0 */
    public b41 s0() {
        return this.f;
    }

    @Override // defpackage.r, defpackage.iu2, defpackage.w40
    public boolean x() {
        return !this.j && super.x();
    }

    public /* synthetic */ n41(v21 v21Var, b41 b41Var, String str, y82 y82Var, int i, d50 d50Var) {
        this(v21Var, b41Var, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : y82Var);
    }
}
