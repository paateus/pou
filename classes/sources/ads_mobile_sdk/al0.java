package ads_mobile_sdk;

import android.net.Uri;
import com.google.android.libraries.ads.mobile.sdk.common.ResponseInfo;
import com.google.gson.JsonObject;
import java.net.URL;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class al0 implements defpackage.bx3 {
    public final ex0 a;
    public final qn b;
    public final defpackage.dm3 c;
    public final ok0 d;

    public al0(ex0 ex0Var, qn qnVar, defpackage.dm3 dm3Var, ok0 ok0Var) {
        ex0Var.getClass();
        qnVar.getClass();
        dm3Var.getClass();
        ok0Var.getClass();
        this.a = ex0Var;
        this.b = qnVar;
        this.c = dm3Var;
        this.d = ok0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0096, code lost:
    
        if (defpackage.dm3.a(r8, r10, null, r11, 30) == r0) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.bx3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ec3 ec3Var, i2 i2Var, ResponseInfo responseInfo, r10 r10Var) {
        zk0 zk0Var;
        if (r10Var instanceof zk0) {
            zk0Var = (zk0) r10Var;
            int i = zk0Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                zk0Var.d = i - Integer.MIN_VALUE;
            } else {
                zk0Var = new zk0(this, r10Var);
            }
        }
        Object objA = zk0Var.b;
        Object objF = xz0.f();
        int i2 = zk0Var.d;
        if (i2 == 0) {
            n32.b(objA);
            if (!this.b.h.get() || i2Var.A.isEmpty()) {
                return j03.a;
            }
            ok0 ok0Var = this.d;
            ex0 ex0Var = this.a;
            ex0Var.getClass();
            String str = (String) ex0Var.a("gads:drx_debug:send_debug_data_url", "https://www.google.com/dfp/sendDebugData", yr.o);
            String strS = ec3Var.a.a.s();
            JsonObject jsonObject = i2Var.A;
            zk0Var.a = this;
            zk0Var.d = 1;
            if1 if1Var = ok0Var.j;
            if1Var.getClass();
            objA = if1.a(if1Var, str, strS, jsonObject, zk0Var);
            if (objA != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(objA);
                return j03.a;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        this = zk0Var.a;
        n32.b(objA);
        String string = ((Uri) objA).toString();
        string.getClass();
        defpackage.dm3 dm3Var = this.c;
        URL url = new URL(string);
        zk0Var.a = null;
        zk0Var.d = 2;
    }
}
