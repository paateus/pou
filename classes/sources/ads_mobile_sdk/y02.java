package ads_mobile_sdk;

import com.google.gson.JsonObject;
import defpackage.la4;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class y02 extends lt2 implements bn0 {
    public s02 a;
    public rr3 b;
    public rr3 c;
    public int d;
    public final /* synthetic */ g12 e;
    public final /* synthetic */ JsonObject f;
    public final /* synthetic */ s02 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y02(s02 s02Var, g12 g12Var, JsonObject jsonObject, r10 r10Var) {
        super(2, r10Var);
        this.e = g12Var;
        this.f = jsonObject;
        this.g = s02Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new y02(this.g, this.e, this.f, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0094 A[Catch: all -> 0x00a0, TryCatch #0 {all -> 0x00a0, blocks: (B:32:0x008d, B:34:0x0094, B:36:0x0098, B:38:0x009c, B:41:0x00a2, B:43:0x00a6, B:45:0x00aa, B:47:0x00ae, B:48:0x00af, B:49:0x00b4, B:50:0x00b5, B:51:0x00bc, B:52:0x00bd, B:53:0x00c4, B:54:0x00c5), top: B:59:0x008d }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c5 A[Catch: all -> 0x00a0, TRY_LEAVE, TryCatch #0 {all -> 0x00a0, blocks: (B:32:0x008d, B:34:0x0094, B:36:0x0098, B:38:0x009c, B:41:0x00a2, B:43:0x00a6, B:45:0x00aa, B:47:0x00ae, B:48:0x00af, B:49:0x00b4, B:50:0x00b5, B:51:0x00bc, B:52:0x00bd, B:53:0x00c4, B:54:0x00c5), top: B:59:0x008d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        rr3 rr3VarA;
        rr3 rr3Var;
        rr3 rr3Var2;
        s02 s02Var;
        Object objF = xz0.f();
        int i = this.d;
        if (i == 0) {
            n32.b(obj);
            s11 s11Var = s11.CUI_NAME_LOAD_NATIVE_CUSTOM_ASSETS;
            g12 g12Var = this.e;
            JsonObject jsonObject = this.f;
            s02 s02Var2 = this.g;
            WeakHashMap weakHashMap = hs3.a;
            rr3VarA = hs3.a(s11Var, tv.l(), true);
            try {
                g52 g52Var = g12Var.d;
                this.a = s02Var2;
                this.b = rr3VarA;
                this.c = rr3VarA;
                this.d = 1;
                Object objA = g52Var.a(jsonObject, "custom_assets", (r10) this);
                if (objA == objF) {
                    return objF;
                }
                rr3Var = rr3VarA;
                rr3Var2 = rr3Var;
                obj = objA;
                s02Var = s02Var2;
            } catch (Throwable th) {
                th = th;
                rr3Var = rr3VarA;
                rr3VarA.b(th);
                if (!(th instanceof la4)) {
                }
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rr3Var = this.c;
            rr3Var2 = this.b;
            s02Var = this.a;
            try {
                n32.b(obj);
            } catch (Throwable th2) {
                th = th2;
                rr3VarA = rr3Var2;
                try {
                    rr3VarA.b(th);
                    if (!(th instanceof la4)) {
                        throw th;
                    }
                    if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                        rr3VarA.a(th);
                    }
                    if (th instanceof dw2) {
                        throw new i21((dw2) th);
                    }
                    if (th instanceof CancellationException) {
                        throw new wz0(th);
                    }
                    if (th instanceof w01) {
                        throw th;
                    }
                    throw new b01(th);
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        fu.a(rr3Var, th3);
                        throw th4;
                    }
                }
            }
        }
        for (defpackage.vn3 vn3Var : (List) obj) {
            if (vn3Var instanceof ec0) {
                s02Var.d.put(((ec0) vn3Var).a, ((ec0) vn3Var).b);
            } else if (vn3Var instanceof dc0) {
                s02Var.i.put(((dc0) vn3Var).a, ((dc0) vn3Var).b);
            }
        }
        j03 j03Var = j03.a;
        fu.a(rr3Var, (Throwable) null);
        return j03Var;
    }
}
