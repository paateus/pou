package androidx.lifecycle;

import androidx.lifecycle.d;
import defpackage.a91;
import defpackage.e91;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 implements f {
    public final /* synthetic */ d.b a;
    public final /* synthetic */ d b;
    public final /* synthetic */ xp c;
    public final /* synthetic */ lm0 d;

    @Override // androidx.lifecycle.f
    public void onStateChanged(e91 e91Var, d.a aVar) {
        Object objB;
        e91Var.getClass();
        aVar.getClass();
        if (aVar != d.a.Companion.c(this.a)) {
            if (aVar == d.a.ON_DESTROY) {
                this.b.d(this);
                xp xpVar = this.c;
                a aVar2 = l32.b;
                xpVar.resumeWith(l32.b(n32.a(new a91())));
                return;
            }
            return;
        }
        this.b.d(this);
        xp xpVar2 = this.c;
        lm0 lm0Var = this.d;
        try {
            a aVar3 = l32.b;
            objB = l32.b(lm0Var.invoke());
        } catch (Throwable th) {
            a aVar4 = l32.b;
            objB = l32.b(n32.a(th));
        }
        xpVar2.resumeWith(objB);
    }
}
