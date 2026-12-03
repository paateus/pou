package ads_mobile_sdk;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import defpackage.la4;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class v02 extends lt2 implements bn0 {
    public rr3 a;
    public rr3 b;
    public s02 c;
    public int d;
    public final /* synthetic */ s02 e;
    public final /* synthetic */ g12 f;
    public final /* synthetic */ JsonObject g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v02(s02 s02Var, g12 g12Var, JsonObject jsonObject, r10 r10Var) {
        super(2, r10Var);
        this.e = s02Var;
        this.f = g12Var;
        this.g = jsonObject;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new v02(this.e, this.f, this.g, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0087 A[Catch: all -> 0x0093, TryCatch #1 {all -> 0x0093, blocks: (B:38:0x0080, B:40:0x0087, B:42:0x008b, B:44:0x008f, B:47:0x0095, B:49:0x0099, B:51:0x009d, B:53:0x00a1, B:54:0x00a2, B:55:0x00a7, B:56:0x00a8, B:57:0x00af, B:58:0x00b0, B:59:0x00b7, B:60:0x00b8), top: B:67:0x0080 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b8 A[Catch: all -> 0x0093, TRY_LEAVE, TryCatch #1 {all -> 0x0093, blocks: (B:38:0x0080, B:40:0x0087, B:42:0x008b, B:44:0x008f, B:47:0x0095, B:49:0x0099, B:51:0x009d, B:53:0x00a1, B:54:0x00a2, B:55:0x00a7, B:56:0x00a8, B:57:0x00af, B:58:0x00b0, B:59:0x00b7, B:60:0x00b8), top: B:67:0x0080 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        rr3 rr3VarA;
        CancellationException th;
        rr3 rr3Var;
        v42 v42Var;
        s02 s02Var;
        rr3 rr3Var2;
        Object objF = xz0.f();
        int i = this.d;
        if (i == 0) {
            n32.b(obj);
            s02 s02Var2 = this.e;
            s11 s11Var = s11.CUI_NAME_LOAD_NATIVE_IMAGE;
            g12 g12Var = this.f;
            JsonObject jsonObject = this.g;
            WeakHashMap weakHashMap = hs3.a;
            rr3VarA = hs3.a(s11Var, tv.l(), true);
            try {
                v42Var = g12Var.c;
                this.a = rr3VarA;
                this.b = rr3VarA;
                this.c = s02Var2;
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.d = 1;
                v42Var.getClass();
                JsonArray jsonArrayE = ds1.e(jsonObject, "images");
                Object objA = (jsonArrayE == null || jsonArrayE.isEmpty()) ? null : v42Var.a(ds1.a(jsonArrayE.B(0)), v42Var.a.c(), (r10) this);
                if (objA == objF) {
                    return objF;
                }
                s02Var = s02Var2;
                obj = objA;
                rr3Var2 = rr3VarA;
            } catch (Throwable th3) {
                th = th3;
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
            s02Var = this.c;
            rr3VarA = this.b;
            rr3Var2 = this.a;
            try {
                n32.b(obj);
            } catch (Throwable th4) {
                th = th4;
                rr3 rr3Var3 = rr3VarA;
                rr3VarA = rr3Var2;
                rr3Var = rr3Var3;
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
                } finally {
                }
            }
        }
        km1 km1Var = (km1) obj;
        fu.a(rr3VarA, (Throwable) null);
        s02Var.f = km1Var;
        return j03.a;
    }
}
