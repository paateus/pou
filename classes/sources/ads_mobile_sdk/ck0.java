package ads_mobile_sdk;

import android.net.Uri;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ck0 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ AtomicInteger b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ ok0 e;
    public final /* synthetic */ int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck0(AtomicInteger atomicInteger, int i, int i2, ok0 ok0Var, int i3, r10 r10Var) {
        super(2, r10Var);
        this.b = atomicInteger;
        this.c = i;
        this.d = i2;
        this.e = ok0Var;
        this.f = i3;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new ck0(this.b, this.c, this.d, this.e, this.f, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x007c, code lost:
    
        if (r8.a((android.app.Activity) null, (r10) r7) == r0) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            if (this.b.get() != this.c) {
                int i2 = this.b.get();
                if (i2 == this.d) {
                    if1 if1Var = this.e.j;
                    vd1 vd1Var = vd1.FLICK;
                    this.a = 1;
                    if1Var.getClass();
                    if (if1.a(if1Var, vd1Var, (r10) this) != objF) {
                    }
                    return objF;
                }
                int i3 = this.f;
                ok0 ok0Var = this.e;
                if (i2 == i3) {
                    if1 if1Var2 = ok0Var.j;
                    vd1 vd1Var2 = vd1.SHAKE;
                    this.a = 2;
                    if1Var2.getClass();
                    if (if1.a(if1Var2, vd1Var2, (r10) this) != objF) {
                    }
                    return objF;
                }
                if1 if1Var3 = ok0Var.j;
                vd1 vd1Var3 = vd1.NONE;
                this.a = 3;
                if1Var3.getClass();
                if (if1.a(if1Var3, vd1Var3, (r10) this) != objF) {
                }
                return objF;
            }
        } else {
            if (i != 1 && i != 2 && i != 3) {
                if (i == 4) {
                    n32.b(obj);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        ok0 ok0Var2 = this.e;
        this.a = 4;
        Uri uri = ok0.q;
    }
}
