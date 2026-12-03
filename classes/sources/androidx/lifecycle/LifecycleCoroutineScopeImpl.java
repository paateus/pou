package androidx.lifecycle;

import androidx.lifecycle.d;
import defpackage.e91;
import defpackage.z81;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class LifecycleCoroutineScopeImpl extends z81 implements f {
    public final d a;
    public final a20 b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends lt2 implements bn0 {
        public int t;
        public /* synthetic */ Object u;

        public a(r10 r10Var) {
            super(2, r10Var);
        }

        public final r10 create(Object obj, r10 r10Var) {
            a aVar = LifecycleCoroutineScopeImpl.this.new a(r10Var);
            aVar.u = obj;
            return aVar;
        }

        public final Object invoke(o20 o20Var, r10 r10Var) {
            return create(o20Var, r10Var).invokeSuspend(j03.a);
        }

        public final Object invokeSuspend(Object obj) {
            xz0.f();
            if (this.t != 0) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            o20 o20Var = (o20) this.u;
            if (LifecycleCoroutineScopeImpl.this.g().b().compareTo(d.b.INITIALIZED) >= 0) {
                LifecycleCoroutineScopeImpl.this.g().a(LifecycleCoroutineScopeImpl.this);
            } else {
                j21.d(o20Var.getCoroutineContext(), (CancellationException) null, 1, (Object) null);
            }
            return j03.a;
        }
    }

    public LifecycleCoroutineScopeImpl(d dVar, a20 a20Var) {
        dVar.getClass();
        a20Var.getClass();
        this.a = dVar;
        this.b = a20Var;
        if (g().b() == d.b.DESTROYED) {
            j21.d(getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        }
    }

    public d g() {
        return this.a;
    }

    public a20 getCoroutineContext() {
        return this.b;
    }

    public final void h() {
        zn.d(this, c70.c().u(), (s20) null, new a(null), 2, (Object) null);
    }

    @Override // androidx.lifecycle.f
    public void onStateChanged(e91 e91Var, d.a aVar) {
        e91Var.getClass();
        aVar.getClass();
        if (g().b().compareTo(d.b.DESTROYED) <= 0) {
            g().d(this);
            j21.d(getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        }
    }
}
