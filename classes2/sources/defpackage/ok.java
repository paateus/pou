package defpackage;

import defpackage.l32;
import java.io.Serializable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class ok implements r10, r20, Serializable {
    private final r10 completion;

    public ok(r10 r10Var) {
        this.completion = r10Var;
    }

    public r10 create(r10 r10Var) {
        r10Var.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override // defpackage.r20
    public r20 getCallerFrame() {
        r10 r10Var = this.completion;
        if (r10Var instanceof r20) {
            return (r20) r10Var;
        }
        return null;
    }

    public final r10 getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        return s40.d(this);
    }

    public abstract Object invokeSuspend(Object obj);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.r10
    public final void resumeWith(Object obj) {
        Object objInvokeSuspend;
        while (true) {
            t40.b(this);
            ok okVar = this;
            r10 r10Var = okVar.completion;
            r10Var.getClass();
            try {
                objInvokeSuspend = okVar.invokeSuspend(obj);
            } catch (Throwable th) {
                l32.a aVar = l32.b;
                obj = l32.b(n32.a(th));
            }
            if (objInvokeSuspend == xz0.f()) {
                return;
            }
            obj = l32.b(objInvokeSuspend);
            okVar.releaseIntercepted();
            if (!(r10Var instanceof ok)) {
                r10Var.resumeWith(obj);
                return;
            }
            this = r10Var;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    public r10 create(Object obj, r10 r10Var) {
        r10Var.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
