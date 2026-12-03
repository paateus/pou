package ads_mobile_sdk;

import android.view.View;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class av0 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ bv0 b;
    public final /* synthetic */ View c;
    public final /* synthetic */ WeakReference d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public av0(bv0 bv0Var, View view, WeakReference weakReference, r10 r10Var) {
        super(2, r10Var);
        this.b = bv0Var;
        this.c = view;
        this.d = weakReference;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new av0(this.b, this.c, this.d, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004d, code lost:
    
        if (r1.a((android.view.View) r6, r4, (java.lang.String) null, (r10) r5) == r0) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            vf2 vf2Var = this.b.r;
            View view = this.c;
            this.a = 1;
            if (vf2Var.a(view, (r10) this) != objF) {
            }
            return objF;
        }
        if (i != 1) {
            if (i == 2) {
                n32.b(obj);
                return j03.a;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        n32.b(obj);
        defpackage.m14 m14Var = (defpackage.m14) this.d.get();
        if (m14Var != null && (r6 = ((p32) m14Var).d()) != null) {
            vf2 vf2Var2 = this.b.r;
            tx0 tx0Var = tx0.OTHER;
            this.a = 2;
        }
        return j03.a;
    }
}
