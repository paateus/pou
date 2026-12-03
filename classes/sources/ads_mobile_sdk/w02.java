package ads_mobile_sdk;

import com.google.gson.JsonObject;
import defpackage.la4;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class w02 extends lt2 implements bn0 {
    public rr3 a;
    public rr3 b;
    public s02 c;
    public int d;
    public final /* synthetic */ s02 e;
    public final /* synthetic */ g12 f;
    public final /* synthetic */ JsonObject g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w02(s02 s02Var, g12 g12Var, JsonObject jsonObject, r10 r10Var) {
        super(2, r10Var);
        this.e = s02Var;
        this.f = g12Var;
        this.g = jsonObject;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new w02(this.e, this.f, this.g, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006e A[Catch: all -> 0x007a, TryCatch #3 {all -> 0x007a, blocks: (B:23:0x0067, B:25:0x006e, B:27:0x0072, B:29:0x0076, B:32:0x007c, B:34:0x0080, B:36:0x0084, B:38:0x0088, B:39:0x0089, B:40:0x008e, B:41:0x008f, B:42:0x0096, B:43:0x0097, B:44:0x009e, B:45:0x009f), top: B:56:0x0067 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009f A[Catch: all -> 0x007a, TRY_LEAVE, TryCatch #3 {all -> 0x007a, blocks: (B:23:0x0067, B:25:0x006e, B:27:0x0072, B:29:0x0076, B:32:0x007c, B:34:0x0080, B:36:0x0084, B:38:0x0088, B:39:0x0089, B:40:0x008e, B:41:0x008f, B:42:0x0096, B:43:0x0097, B:44:0x009e, B:45:0x009f), top: B:56:0x0067 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        rr3 rr3VarA;
        CancellationException th;
        rr3 rr3Var;
        s02 s02Var;
        rr3 rr3Var2;
        Object objF = xz0.f();
        int i = this.d;
        if (i == 0) {
            n32.b(obj);
            s02 s02Var2 = this.e;
            s11 s11Var = s11.CUI_NAME_LOAD_NATIVE_ICON;
            g12 g12Var = this.f;
            JsonObject jsonObject = this.g;
            WeakHashMap weakHashMap = hs3.a;
            rr3VarA = hs3.a(s11Var, tv.l(), true);
            try {
                v42 v42Var = g12Var.c;
                this.a = rr3VarA;
                this.b = rr3VarA;
                this.c = s02Var2;
                this.d = 1;
                v42Var.getClass();
                Object objA = v42Var.a(ds1.a(jsonObject, "app_icon", (JsonObject) null), v42Var.a.c(), (r10) this);
                if (objA == objF) {
                    return objF;
                }
                s02Var = s02Var2;
                obj = objA;
                rr3Var2 = rr3VarA;
            } catch (Throwable th2) {
                th = th2;
                rr3Var = rr3VarA;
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
            } catch (Throwable th3) {
                th = th3;
                rr3 rr3Var3 = rr3VarA;
                rr3VarA = rr3Var2;
                rr3Var = rr3Var3;
                try {
                    rr3VarA.b(th);
                    if (!(th instanceof la4)) {
                    }
                } finally {
                }
            }
        }
        km1 km1Var = (km1) obj;
        fu.a(rr3VarA, (Throwable) null);
        s02Var.g = km1Var;
        return j03.a;
    }
}
