package ads_mobile_sdk;

import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ri2 extends lt2 implements bn0 {
    public /* synthetic */ Object a;
    public final /* synthetic */ vi2 b;
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ri2(vi2 vi2Var, int i, r10 r10Var) {
        super(2, r10Var);
        this.b = vi2Var;
        this.c = i;
    }

    public final r10 create(Object obj, r10 r10Var) {
        ri2 ri2Var = new ri2(this.b, this.c, r10Var);
        ri2Var.a = obj;
        return ri2Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        o20 o20Var = (o20) this.a;
        vi2 vi2Var = this.b;
        qz0 qz0VarN = h02.n(0, this.c);
        vi2 vi2Var2 = this.b;
        ArrayList arrayList = new ArrayList(uv.w(qz0VarN, 10));
        nz0 it = qz0VarN.iterator();
        while (it.hasNext()) {
            it.nextInt();
            arrayList.add(zn.d(o20Var, vi2Var2.b, (s20) null, new qi2(vi2Var2, null), 2, (Object) null));
        }
        vi2Var.g = arrayList;
        return j03.a;
    }
}
