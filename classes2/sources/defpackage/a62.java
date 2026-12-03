package defpackage;

import defpackage.l32;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class a62 implements r10, r20 {
    public static final a b = new a(null);
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(a62.class, Object.class, "result");
    public final r10 a;
    private volatile Object result;

    public a62(r10 r10Var, Object obj) {
        r10Var.getClass();
        this.a = r10Var;
        this.result = obj;
    }

    public final Object a() throws Throwable {
        Object obj = this.result;
        q20 q20Var = q20.b;
        if (obj == q20Var) {
            if (i0.a(c, this, q20Var, xz0.f())) {
                return xz0.f();
            }
            obj = this.result;
        }
        if (obj == q20.c) {
            return xz0.f();
        }
        if (obj instanceof l32.b) {
            throw ((l32.b) obj).a;
        }
        return obj;
    }

    @Override // defpackage.r20
    public r20 getCallerFrame() {
        r10 r10Var = this.a;
        if (r10Var instanceof r20) {
            return (r20) r10Var;
        }
        return null;
    }

    @Override // defpackage.r10
    public a20 getContext() {
        return this.a.getContext();
    }

    @Override // defpackage.r10
    public void resumeWith(Object obj) {
        while (true) {
            Object obj2 = this.result;
            q20 q20Var = q20.b;
            if (obj2 == q20Var) {
                if (i0.a(c, this, q20Var, obj)) {
                    return;
                }
            } else if (obj2 != xz0.f()) {
                t72.a("Already resumed");
                return;
            } else if (i0.a(c, this, xz0.f(), q20.c)) {
                this.a.resumeWith(obj);
                return;
            }
        }
    }

    public String toString() {
        return "SafeContinuation for " + this.a;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public a() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a62(r10 r10Var) {
        this(r10Var, q20.b);
        r10Var.getClass();
    }
}
