package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class cs implements on0 {
    public final a20 a;
    public final int b;
    public final qn c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends lt2 implements bn0 {
        public int t;
        public /* synthetic */ Object u;
        public final /* synthetic */ nh0 v;
        public final /* synthetic */ cs w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(nh0 nh0Var, cs csVar, r10 r10Var) {
            super(2, r10Var);
            this.v = nh0Var;
            this.w = csVar;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            a aVar = new a(this.v, this.w, r10Var);
            aVar.u = obj;
            return aVar;
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((a) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = xz0.f();
            int i = this.t;
            if (i == 0) {
                n32.b(obj);
                o20 o20Var = (o20) this.u;
                nh0 nh0Var = this.v;
                z02 z02VarM = this.w.m(o20Var);
                this.t = 1;
                if (rh0.o(nh0Var, z02VarM, this) == objF) {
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

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b extends lt2 implements bn0 {
        public int t;
        public /* synthetic */ Object u;

        public b(r10 r10Var) {
            super(2, r10Var);
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            b bVar = cs.this.new b(r10Var);
            bVar.u = obj;
            return bVar;
        }

        @Override // defpackage.bn0
        public final Object invoke(tx1 tx1Var, r10 r10Var) {
            return ((b) create(tx1Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = xz0.f();
            int i = this.t;
            if (i == 0) {
                n32.b(obj);
                tx1 tx1Var = (tx1) this.u;
                cs csVar = cs.this;
                this.t = 1;
                if (csVar.h(tx1Var, this) == objF) {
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

    public cs(a20 a20Var, int i, qn qnVar) {
        this.a = a20Var;
        this.b = i;
        this.c = qnVar;
    }

    public static /* synthetic */ Object g(cs csVar, nh0 nh0Var, r10 r10Var) {
        Object objE = p20.e(new a(nh0Var, csVar, null), r10Var);
        return objE == xz0.f() ? objE : j03.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0013  */
    @Override // defpackage.on0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public mh0 b(a20 a20Var, int i, qn qnVar) {
        a20 a20VarPlus = a20Var.plus(this.a);
        if (qnVar == qn.a) {
            int i2 = this.b;
            if (i2 != -3) {
                if (i != -3) {
                    if (i2 != -2) {
                        if (i == -2) {
                            i = i2;
                        } else {
                            i += i2;
                            if (i < 0) {
                                i = Integer.MAX_VALUE;
                            }
                        }
                    }
                }
            }
            qnVar = this.c;
        }
        return (vz0.a(a20VarPlus, this.a) && i == this.b && qnVar == this.c) ? this : i(a20VarPlus, i, qnVar);
    }

    @Override // defpackage.mh0
    public Object collect(nh0 nh0Var, r10 r10Var) {
        return g(this, nh0Var, r10Var);
    }

    public String f() {
        return null;
    }

    public abstract Object h(tx1 tx1Var, r10 r10Var);

    public abstract cs i(a20 a20Var, int i, qn qnVar);

    public mh0 j() {
        return null;
    }

    public final bn0 k() {
        return new b(null);
    }

    public final int l() {
        int i = this.b;
        if (i == -3) {
            return -2;
        }
        return i;
    }

    public z02 m(o20 o20Var) {
        return rx1.d(o20Var, this.a, l(), this.c, s20.c, null, k(), 16, null);
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strF = f();
        if (strF != null) {
            arrayList.add(strF);
        }
        if (this.a != sb0.a) {
            arrayList.add("context=" + this.a);
        }
        if (this.b != -3) {
            arrayList.add("capacity=" + this.b);
        }
        if (this.c != qn.a) {
            arrayList.add("onBufferOverflow=" + this.c);
        }
        return u40.a(this) + '[' + bw.c0(arrayList, ", ", null, null, 0, null, null, 62, null) + ']';
    }
}
