package ads_mobile_sdk;

import com.google.gson.JsonArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class z12 extends lt2 implements bn0 {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ JsonArray c;
    public final /* synthetic */ int d;
    public final /* synthetic */ c22 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z12(int i, c22 c22Var, JsonArray jsonArray, r10 r10Var) {
        super(2, r10Var);
        this.c = jsonArray;
        this.d = i;
        this.e = c22Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        z12 z12Var = new z12(this.d, this.e, this.c, r10Var);
        z12Var.b = obj;
        return z12Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((tx1) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            tx1 tx1Var = (tx1) this.b;
            int size = this.c.size();
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < this.d; i2++) {
                c22 c22Var = this.e;
                arrayList.add(zn.d(c22Var.t, (a20) null, (s20) null, new y12(c22Var, i2, size, this.c, tx1Var, null), 3, (Object) null));
            }
            this.a = 1;
            if (xj.c(arrayList, this) == objF) {
                return objF;
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        return j03.a;
    }
}
