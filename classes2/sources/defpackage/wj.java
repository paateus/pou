package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class wj {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(wj.class, "notCompletedCount$volatile");
    public final o50[] a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class a extends m21 {
        public static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "_disposer$volatile");
        private volatile /* synthetic */ Object _disposer$volatile;
        public final xp e;
        public h70 f;

        public a(xp xpVar) {
            this.e = xpVar;
        }

        public final void B(b bVar) {
            h.set(this, bVar);
        }

        public final void C(h70 h70Var) {
            this.f = h70Var;
        }

        @Override // defpackage.m21
        public boolean v() {
            return false;
        }

        @Override // defpackage.m21
        public void w(Throwable th) {
            if (th != null) {
                Object objP = this.e.p(th);
                if (objP != null) {
                    this.e.x(objP);
                    b bVarY = y();
                    if (bVarY != null) {
                        bVarY.a();
                        return;
                    }
                    return;
                }
                return;
            }
            if (wj.d().decrementAndGet(wj.this) == 0) {
                xp xpVar = this.e;
                o50[] o50VarArr = wj.this.a;
                ArrayList arrayList = new ArrayList(o50VarArr.length);
                for (o50 o50Var : o50VarArr) {
                    arrayList.add(o50Var.e());
                }
                xpVar.resumeWith(l32.b(arrayList));
            }
        }

        public final b y() {
            return (b) h.get(this);
        }

        public final h70 z() {
            h70 h70Var = this.f;
            if (h70Var != null) {
                return h70Var;
            }
            vz0.l("handle");
            return null;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class b implements up {
        public final a[] a;

        public b(a[] aVarArr) {
            this.a = aVarArr;
        }

        public final void a() {
            for (a aVar : this.a) {
                aVar.z().e();
            }
        }

        @Override // defpackage.up
        public void f(Throwable th) {
            a();
        }

        public String toString() {
            return "DisposeHandlersOnCancel[" + this.a + ']';
        }
    }

    public wj(o50[] o50VarArr) {
        this.a = o50VarArr;
        this.notCompletedCount$volatile = o50VarArr.length;
    }

    public static final /* synthetic */ AtomicIntegerFieldUpdater d() {
        return b;
    }

    public final Object c(r10 r10Var) {
        zp zpVar = new zp(wz0.c(r10Var), 1);
        zpVar.G();
        int length = this.a.length;
        a[] aVarArr = new a[length];
        for (int i = 0; i < length; i++) {
            o50 o50Var = this.a[i];
            o50Var.start();
            a aVar = new a(zpVar);
            aVar.C(k21.j(o50Var, false, aVar, 1, null));
            j03 j03Var = j03.a;
            aVarArr[i] = aVar;
        }
        b bVar = new b(aVarArr);
        for (int i2 = 0; i2 < length; i2++) {
            aVarArr[i2].B(bVar);
        }
        if (zpVar.b()) {
            bVar.a();
        } else {
            bq.c(zpVar, bVar);
        }
        Object objA = zpVar.A();
        if (objA == xz0.f()) {
            t40.c(r10Var);
        }
        return objA;
    }
}
