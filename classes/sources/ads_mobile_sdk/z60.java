package ads_mobile_sdk;

import com.google.common.base.Splitter;
import defpackage.le3;
import java.util.concurrent.atomic.AtomicReference;
import org.chromium.net.CronetEngine;
import org.chromium.net.CronetProvider;
import org.chromium.net.impl.JavaCronetProvider;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class z60 extends lt2 implements nm0 {
    public int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ k70 c;
    public final /* synthetic */ Long d;
    public final /* synthetic */ AtomicReference e;
    public final /* synthetic */ defpackage.dx f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z60(boolean z, k70 k70Var, Long l, AtomicReference atomicReference, defpackage.dx dxVar, r10 r10Var) {
        super(1, r10Var);
        this.b = z;
        this.c = k70Var;
        this.d = l;
        this.e = atomicReference;
        this.f = dxVar;
    }

    public final r10 create(r10 r10Var) {
        return new z60(this.b, this.c, this.d, this.e, this.f, r10Var);
    }

    public final Object invoke(Object obj) {
        return create((r10) obj).invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0090, code lost:
    
        if (r11 != r1) goto L37;
     */
    /* JADX WARN: Finally extract failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        long jA;
        Object objF = xz0.f();
        int i = this.a;
        try {
            try {
                try {
                } catch (Throwable th) {
                    if (this.b) {
                        Splitter splitter = f01.a;
                        f01.a(x60.a);
                    } else {
                        Splitter splitter2 = f01.a;
                        f01.a(new y60(th));
                    }
                    k70 k70Var = this.c;
                    CronetEngine.Builder builderCreateBuilder = new JavaCronetProvider(this.c.d).createBuilder();
                    builderCreateBuilder.getClass();
                    Long l = this.d;
                    this.a = 2;
                    obj = k70.a(k70Var, builderCreateBuilder, l, (r10) this);
                }
                if (i == 0) {
                    n32.b(obj);
                    if (this.b) {
                        throw new IllegalStateException("Cronet fallback provider forced to use.");
                    }
                    ex0 ex0Var = this.c.b;
                    if (ex0Var != null) {
                        jA = ex0Var.x();
                    } else {
                        int i2 = ex0.B;
                        jA = le3.a();
                    }
                    w60 w60Var = new w60(this.c, this.e, this.d, null);
                    this.a = 1;
                    if (fw2.d(jA, w60Var, this) == objF) {
                        return objF;
                    }
                } else if (i == 1) {
                    n32.b(obj);
                } else {
                    if (i != 2) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    n32.b(obj);
                    this.e.set(((CronetEngine.Builder) obj).build());
                    rr3 rr3VarC = hs3.c();
                    uj2 uj2VarE = rr3VarC != null ? rr3VarC.e() : null;
                    if (uj2VarE != null) {
                        uj2VarE.z = CronetProvider.PROVIDER_NAME_FALLBACK;
                    }
                }
            } catch (Throwable th2) {
                Splitter splitter3 = f01.a;
                f01.c("Cronet was unable to be initialized and the SDK will not be able to make network requests: " + th2.getMessage(), null);
            }
            this.f.a();
            return j03.a;
        } catch (Throwable th3) {
            this.f.a();
            throw th3;
        }
    }
}
