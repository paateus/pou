package ads_mobile_sdk;

import defpackage.d94;
import defpackage.id4;
import defpackage.z94;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class tu2 extends rr3 {
    public final su2 g;
    public final d94 h;
    public final z94 i;
    public tu2 j;
    public final uj2 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tu2(s11 s11Var, List list, UUID uuid, ks3 ks3Var, su2 su2Var, d94 d94Var, z94 z94Var, int i, rr3 rr3Var, int i2, Boolean bool, boolean z) {
        super(s11Var, ks3Var, uuid, rr3Var, d94.a(), z);
        d94Var.getClass();
        this.g = su2Var;
        this.h = d94Var;
        this.i = z94Var;
        int iC = rr3Var != null ? rr3Var.c() : -1;
        long jF = f();
        long jF2 = f() - id4.a;
        long jF3 = id4.b < 0 ? -1L : f() - id4.b;
        defpackage.j34 j34VarA = oa2.a();
        Integer numValueOf = j34VarA != null ? Integer.valueOf(((ca2) j34VarA).a()) : null;
        defpackage.j34 j34VarA2 = oa2.a();
        this.k = new uj2(i2, ks3Var, s11Var, list, uuid, iC, i, jF, jF2, jF3, z, bool, numValueOf, j34VarA2 != null ? Integer.valueOf(((ca2) j34VarA2).b()) : null, 536868864);
    }

    @Override // ads_mobile_sdk.rr3
    public final void a() {
        uj2[] uj2VarArr;
        super.a();
        uj2 uj2Var = this.k;
        if (uj2Var.a == 0) {
            z94 z94Var = this.i;
            UUID uuid = uj2Var.e;
            tu2 tu2Var = (tu2) this.g.a.get();
            if (tu2Var == null) {
                uj2VarArr = new uj2[0];
            } else {
                uj2[] uj2VarArr2 = new uj2[tu2Var.k.a + 1];
                while (tu2Var != null) {
                    uj2 uj2Var2 = tu2Var.k;
                    uj2VarArr2[uj2Var2.a] = uj2Var2;
                    tu2Var = tu2Var.j;
                }
                uj2VarArr = (uj2[]) oj.H(uj2VarArr2).toArray(new uj2[0]);
            }
            os3 os3Var = new os3(uuid, uj2VarArr);
            as3 as3Var = (as3) z94Var;
            as3Var.getClass();
            ArrayList arrayList = new ArrayList();
            for (uj2 uj2Var3 : uj2VarArr) {
                Boolean bool = (Boolean) as3Var.o.get(String.valueOf(uj2Var3.c.getNumber()));
                if (bool != null ? bool.booleanValue() : as3Var.k) {
                    arrayList.add(uj2Var3);
                }
            }
            os3 os3Var2 = !arrayList.isEmpty() ? new os3(os3Var.a, (uj2[]) arrayList.toArray(new uj2[0])) : null;
            if (os3Var2 != null) {
                as3Var.d.a(os3Var2);
                if (as3Var.n) {
                    for (uj2 uj2Var4 : os3Var2.b) {
                        Throwable th = uj2Var4.o;
                        if (th == null) {
                            th = uj2Var4.n;
                        }
                        Throwable th2 = th;
                        if (th2 != null) {
                            rq0 rq0Var = as3Var.e;
                            String strName = uj2Var4.c.name();
                            ks3 ks3Var = uj2Var4.b;
                            long j = uj2Var4.h;
                            Integer num = uj2Var4.O;
                            rq0Var.a(new tq0(th2, strName, ks3Var, true, j, num != null ? num.intValue() : -1, false));
                        }
                    }
                }
            }
        }
    }

    @Override // ads_mobile_sdk.rr3
    public final uj2 e() {
        return this.k;
    }

    @Override // ads_mobile_sdk.rr3
    public final void h() {
        uj2 uj2Var = this.k;
        a aVar = s80.b;
        this.h.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        defpackage.w80 w80Var = defpackage.w80.d;
        uj2Var.p = s80.N(u80.t(jCurrentTimeMillis, w80Var), u80.t(this.c, w80Var));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ tu2(s11 s11Var, List list, UUID uuid, ks3 ks3Var, su2 su2Var, d94 d94Var, z94 z94Var, int i, rr3 rr3Var, boolean z, int i2) {
        rr3 rr3Var2 = (i2 & 256) != 0 ? null : rr3Var;
        int i3 = (i2 & 512) != 0 ? -1 : 0;
        defpackage.j34 j34VarA = oa2.a();
        this(s11Var, list, uuid, ks3Var, su2Var, d94Var, z94Var, i, rr3Var2, i3, j34VarA != null ? Boolean.valueOf(((ca2) j34VarA).c()) : null, z);
    }

    @Override // ads_mobile_sdk.rr3
    public final rr3 a(s11 s11Var, List list, boolean z) {
        tu2 tu2Var;
        s11Var.getClass();
        list.getClass();
        uj2 uj2Var = this.k;
        tu2 tu2Var2 = new tu2(s11Var, list, uj2Var.e, this.a, this.g, this.h, this.i, uj2Var.g + 1, this, z, 1536);
        tu2Var2.k.x = this.k.x;
        su2 su2Var = this.g;
        su2Var.getClass();
        do {
            Object obj = su2Var.a.get();
            obj.getClass();
            tu2Var = (tu2) obj;
            tu2Var2.a(tu2Var.k.a + 1, tu2Var);
        } while (!a94.a(su2Var.a, tu2Var, tu2Var2));
        return tu2Var2;
    }

    public final void a(int i, tu2 tu2Var) {
        tu2Var.getClass();
        boolean z = b().get();
        uj2 uj2Var = this.k;
        if (z) {
            sr3.a("This trace " + uj2Var.c.name() + " has already finished");
            return;
        }
        uj2Var.a = i;
        this.j = tu2Var;
    }
}
