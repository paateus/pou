package ads_mobile_sdk;

import com.google.gson.JsonObject;
import defpackage.ja4;
import defpackage.la4;
import defpackage.o54;
import java.io.Closeable;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class us1 implements o54 {
    public final j12 a;
    public final defpackage.g44 b;
    public final AtomicBoolean c;

    public us1(j12 j12Var, defpackage.g44 g44Var) {
        j12Var.getClass();
        g44Var.getClass();
        this.a = j12Var;
        this.b = g44Var;
        this.c = new AtomicBoolean(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x010b, code lost:
    
        if (r0.a(r4, "sendMessageToNativeJs", (r10) r10) == r5) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d4 A[Catch: all -> 0x0111, TryCatch #1 {all -> 0x0111, blocks: (B:42:0x00c9, B:44:0x00d4, B:45:0x00e4), top: B:90:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e4 A[Catch: all -> 0x0111, TRY_LEAVE, TryCatch #1 {all -> 0x0111, blocks: (B:42:0x00c9, B:44:0x00d4, B:45:0x00e4), top: B:90:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x012c A[Catch: all -> 0x0138, TryCatch #6 {all -> 0x0138, blocks: (B:61:0x0125, B:63:0x012c, B:65:0x0130, B:67:0x0134, B:70:0x013b, B:72:0x013f, B:74:0x0143, B:76:0x0147, B:77:0x0148, B:78:0x014d, B:79:0x014e, B:80:0x0155, B:81:0x0156, B:82:0x015d, B:83:0x015e), top: B:99:0x0125 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x015e A[Catch: all -> 0x0138, TRY_LEAVE, TryCatch #6 {all -> 0x0138, blocks: (B:61:0x0125, B:63:0x012c, B:65:0x0130, B:67:0x0134, B:70:0x013b, B:72:0x013f, B:74:0x0143, B:76:0x0147, B:77:0x0148, B:78:0x014d, B:79:0x014e, B:80:0x0155, B:81:0x0156, B:82:0x015d, B:83:0x015e), top: B:99:0x0125 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v20, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r1v23, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v6 */
    @Override // defpackage.o54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        ts1 ts1Var;
        rr3 rr3Var;
        rr3 rr3Var2;
        rr3 rr3Var3;
        Object objA;
        rr3 rr3Var4;
        ja4 ja4Var;
        ?? r1;
        us1 us1Var = this;
        Map map2 = map;
        if (r10Var instanceof ts1) {
            ts1Var = (ts1) r10Var;
            int i = ts1Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                ts1Var.g = i - Integer.MIN_VALUE;
            } else {
                ts1Var = new ts1(us1Var, r10Var);
            }
        }
        ts1 ts1Var2 = ts1Var;
        Object obj = ts1Var2.e;
        Object objF = xz0.f();
        int i2 = ts1Var2.g;
        if (i2 == 0) {
            n32.b(obj);
            String str = (String) map2.get("overlayHtml");
            if (str == null) {
                return j03.a;
            }
            String str2 = (String) map2.get("baseUrl");
            r31 r31Var2 = (r31) us1Var.a.i().get();
            if (r31Var2 == null) {
                xs3.a("Handling loadHtml gmsg while 1.5 click overlay not available", null, 6);
                return j03.a;
            }
            s11 s11Var = s11.CUI_NAME_NATIVE_1_5_CLICK_WEBVIEW_LOAD;
            WeakHashMap weakHashMap = hs3.a;
            rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
            try {
                if (!us1Var.c.compareAndSet(false, true)) {
                    rr3 rr3Var5 = rr3VarA;
                    rr3Var3 = rr3Var5;
                    r1 = rr3Var5;
                    j03 j03Var = j03.a;
                    fu.a((Closeable) r1, (Throwable) null);
                    return j03Var;
                }
                ts1Var2.a = us1Var;
                ts1Var2.b = map2;
                ts1Var2.c = rr3VarA;
                ts1Var2.d = rr3VarA;
                ts1Var2.g = 1;
                rr3Var = rr3VarA;
                try {
                    objA = r31.a(r31Var2, str, str2, false, (r10) ts1Var2, 12);
                    if (objA != objF) {
                        rr3Var4 = rr3Var;
                        ja4Var = (ja4) objA;
                        us1Var.c.getAndSet(false);
                        if (ja4Var instanceof i01) {
                        }
                        r1 = rr3Var;
                        rr3Var3 = rr3Var4;
                        j03 j03Var2 = j03.a;
                        fu.a((Closeable) r1, (Throwable) null);
                        return j03Var2;
                    }
                    return objF;
                } catch (Throwable th) {
                    th = th;
                    rr3Var2 = rr3Var;
                    rr3Var2.b(th);
                    if (!(th instanceof la4)) {
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                rr3Var = rr3VarA;
            }
        } else if (i2 == 1) {
            r1 = ts1Var2.d;
            rr3 rr3Var6 = ts1Var2.c;
            Map map3 = (Map) ts1Var2.b;
            us1 us1Var2 = (us1) ts1Var2.a;
            try {
                n32.b(obj);
                map2 = map3;
                us1Var = us1Var2;
                rr3Var4 = rr3Var6;
                objA = obj;
                rr3Var = r1;
                try {
                    ja4Var = (ja4) objA;
                    us1Var.c.getAndSet(false);
                    if (ja4Var instanceof i01) {
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.B("messageType", "htmlLoaded");
                        jsonObject.B("id", (String) map2.get("id"));
                        defpackage.g44 g44Var = us1Var.b;
                        ts1Var2.a = rr3Var4;
                        ts1Var2.b = rr3Var;
                        ts1Var2.c = null;
                        ts1Var2.d = null;
                        ts1Var2.g = 2;
                    } else {
                        xs3.a("Error loading html overlay: " + ja4Var, null, 6);
                    }
                    r1 = rr3Var;
                    rr3Var3 = rr3Var4;
                    j03 j03Var22 = j03.a;
                    fu.a((Closeable) r1, (Throwable) null);
                    return j03Var22;
                } catch (Throwable th3) {
                    th = th3;
                    rr3Var2 = rr3Var4;
                    rr3Var2.b(th);
                    if (!(th instanceof la4)) {
                        throw th;
                    }
                    if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                        rr3Var2.a(th);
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
            } catch (Throwable th4) {
                th = th4;
                rr3Var3 = rr3Var6;
                rr3Var = r1;
                rr3Var2 = rr3Var3;
                rr3Var2.b(th);
                if (!(th instanceof la4)) {
                }
            }
        } else {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            r1 = (Closeable) ts1Var2.b;
            rr3Var3 = (rr3) ts1Var2.a;
            try {
                n32.b(obj);
                r1 = r1;
                j03 j03Var222 = j03.a;
                fu.a((Closeable) r1, (Throwable) null);
                return j03Var222;
            } catch (Throwable th5) {
                th = th5;
                rr3Var = r1;
                rr3Var2 = rr3Var3;
                try {
                    rr3Var2.b(th);
                    if (!(th instanceof la4)) {
                    }
                } finally {
                }
            }
        }
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_LOAD_OVERLAY_HTML;
    }
}
