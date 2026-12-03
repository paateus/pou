package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.signal.SignalGenerationCallback;
import defpackage.ja4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class yg3 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ eh3 b;
    public final /* synthetic */ SignalGenerationCallback c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yg3(eh3 eh3Var, SignalGenerationCallback signalGenerationCallback, r10 r10Var) {
        super(2, r10Var);
        this.b = eh3Var;
        this.c = signalGenerationCallback;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new yg3(this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new yg3(this.b, this.c, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0049, code lost:
    
        if (zn.g(r1, r3, r6) == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0061, code lost:
    
        if (zn.g(r1, r4, r6) == r0) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            eh3 eh3Var = this.b;
            this.a = 1;
            eh3Var.getClass();
            obj = eh3.a(eh3Var, (r10) this);
            if (obj != objF) {
            }
            return objF;
        }
        if (i != 1) {
            if (i == 2 || i == 3) {
                n32.b(obj);
                return j03.a;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        n32.b(obj);
        ja4 ja4Var = (ja4) obj;
        if (!(ja4Var instanceof q01)) {
            if (ja4Var instanceof i01) {
                a20 a20Var = this.b.b;
                xg3 xg3Var = new xg3(ja4Var, this.c, null);
                this.a = 3;
            }
            return j03.a;
        }
        a20 a20Var2 = this.b.b;
        vg3 vg3Var = new vg3(ja4Var, this.c, null);
        this.a = 2;
    }
}
