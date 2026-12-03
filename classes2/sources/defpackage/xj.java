package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class xj {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends s10 {
        public Object t;
        public /* synthetic */ Object u;
        public int v;

        public a(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.u = obj;
            this.v |= Integer.MIN_VALUE;
            return xj.c(null, this);
        }
    }

    public static final Object a(Collection collection, r10 r10Var) {
        return collection.isEmpty() ? tv.l() : new wj((o50[]) collection.toArray(new o50[0])).c(r10Var);
    }

    public static final Object b(o50[] o50VarArr, r10 r10Var) {
        return o50VarArr.length == 0 ? tv.l() : new wj(o50VarArr).c(r10Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(Collection collection, r10 r10Var) throws Throwable {
        a aVar;
        Iterator it;
        if (r10Var instanceof a) {
            aVar = (a) r10Var;
            int i = aVar.v;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.v = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(r10Var);
            }
        }
        Object obj = aVar.u;
        Object objF = xz0.f();
        int i2 = aVar.v;
        if (i2 == 0) {
            n32.b(obj);
            it = collection.iterator();
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = (Iterator) aVar.t;
            n32.b(obj);
        }
        while (it.hasNext()) {
            b21 b21Var = (b21) it.next();
            aVar.t = it;
            aVar.v = 1;
            if (b21Var.h0(aVar) == objF) {
                return objF;
            }
        }
        return j03.a;
    }
}
