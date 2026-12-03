package ads_mobile_sdk;

import com.google.gson.JsonObject;
import defpackage.ja4;
import defpackage.la4;
import java.io.Closeable;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class h62 extends lt2 implements nm0 {
    public Object a;
    public Object b;
    public Closeable c;
    public Object d;
    public rr3 e;
    public rr3 f;
    public int g;
    public final /* synthetic */ j62 h;
    public final /* synthetic */ eo2 i;
    public final /* synthetic */ JsonObject j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h62(eo2 eo2Var, j62 j62Var, JsonObject jsonObject, r10 r10Var) {
        super(1, r10Var);
        this.h = j62Var;
        this.i = eo2Var;
        this.j = jsonObject;
    }

    public final r10 create(r10 r10Var) {
        return new h62(this.i, this.h, this.j, r10Var);
    }

    public final Object invoke(Object obj) {
        return create((r10) obj).invokeSuspend(j03.a);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0200 A[Catch: all -> 0x01da, TRY_LEAVE, TryCatch #5 {all -> 0x01da, blocks: (B:95:0x01c7, B:97:0x01ce, B:99:0x01d2, B:101:0x01d6, B:104:0x01dd, B:106:0x01e1, B:108:0x01e5, B:110:0x01e9, B:111:0x01ea, B:112:0x01ef, B:113:0x01f0, B:114:0x01f7, B:115:0x01f8, B:116:0x01ff, B:117:0x0200), top: B:130:0x01c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c7 A[Catch: all -> 0x006b, TRY_LEAVE, TryCatch #7 {all -> 0x006b, blocks: (B:51:0x0133, B:53:0x013a, B:54:0x015d, B:20:0x0063, B:33:0x00c1, B:35:0x00c7, B:38:0x00d0, B:40:0x00d4, B:91:0x01bf, B:92:0x01c4), top: B:133:0x0063 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d0 A[Catch: all -> 0x006b, TRY_ENTER, TryCatch #7 {all -> 0x006b, blocks: (B:51:0x0133, B:53:0x013a, B:54:0x015d, B:20:0x0063, B:33:0x00c1, B:35:0x00c7, B:38:0x00d0, B:40:0x00d4, B:91:0x01bf, B:92:0x01c4), top: B:133:0x0063 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0127 A[Catch: all -> 0x012e, TRY_LEAVE, TryCatch #9 {all -> 0x012e, blocks: (B:45:0x0121, B:47:0x0127), top: B:136:0x0121 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x013a A[Catch: all -> 0x006b, TryCatch #7 {all -> 0x006b, blocks: (B:51:0x0133, B:53:0x013a, B:54:0x015d, B:20:0x0063, B:33:0x00c1, B:35:0x00c7, B:38:0x00d0, B:40:0x00d4, B:91:0x01bf, B:92:0x01c4), top: B:133:0x0063 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x015d A[Catch: all -> 0x006b, TRY_LEAVE, TryCatch #7 {all -> 0x006b, blocks: (B:51:0x0133, B:53:0x013a, B:54:0x015d, B:20:0x0063, B:33:0x00c1, B:35:0x00c7, B:38:0x00d0, B:40:0x00d4, B:91:0x01bf, B:92:0x01c4), top: B:133:0x0063 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0186 A[Catch: all -> 0x0192, TryCatch #0 {all -> 0x0192, blocks: (B:64:0x017f, B:66:0x0186, B:68:0x018a, B:70:0x018e, B:73:0x0195, B:75:0x0199, B:77:0x019d, B:79:0x01a1, B:80:0x01a2, B:81:0x01a7, B:82:0x01a8, B:83:0x01af, B:84:0x01b0, B:85:0x01b7, B:86:0x01b8), top: B:122:0x017f, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01b8 A[Catch: all -> 0x0192, TRY_LEAVE, TryCatch #0 {all -> 0x0192, blocks: (B:64:0x017f, B:66:0x0186, B:68:0x018a, B:70:0x018e, B:73:0x0195, B:75:0x0199, B:77:0x019d, B:79:0x01a1, B:80:0x01a2, B:81:0x01a7, B:82:0x01a8, B:83:0x01af, B:84:0x01b0, B:85:0x01b7, B:86:0x01b8), top: B:122:0x017f, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01ce A[Catch: all -> 0x01da, TryCatch #5 {all -> 0x01da, blocks: (B:95:0x01c7, B:97:0x01ce, B:99:0x01d2, B:101:0x01d6, B:104:0x01dd, B:106:0x01e1, B:108:0x01e5, B:110:0x01e9, B:111:0x01ea, B:112:0x01ef, B:113:0x01f0, B:114:0x01f7, B:115:0x01f8, B:116:0x01ff, B:117:0x0200), top: B:130:0x01c7 }] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11, types: [ads_mobile_sdk.rr3, java.io.Closeable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v2, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        JsonObject jsonObject;
        Object objA;
        j62 j62Var;
        rr3 rr3Var;
        Closeable closeable;
        ja4 ja4Var;
        rr3 rr3VarA;
        rr3 rr3Var2;
        Object objC;
        r31 r31Var;
        rr3 rr3Var3;
        Closeable closeable2;
        ja4 ja4Var2;
        Object objA2;
        Closeable closeable3;
        r31 r31Var2;
        Closeable closeable4;
        ?? F = xz0.f();
        ?? A = this.g;
        try {
            if (A == 0) {
                n32.b(obj);
                s11 s11Var = s11.CUI_NAME_NATIVE_AD_VIDEO_LOAD;
                j62 j62Var2 = this.h;
                eo2 eo2Var = this.i;
                jsonObject = this.j;
                WeakHashMap weakHashMap = hs3.a;
                A = hs3.a(s11Var, tv.l(), true);
                try {
                    ex0 ex0Var = j62Var2.e;
                    ex0Var.getClass();
                    v14 v14Var = ((Boolean) ex0Var.a("gads:native_video_rect:enabled", Boolean.TRUE, yr.b)).booleanValue() ? new v14(u14.e, 0, 0, 14) : new v14(u14.a, 0, 0, 14);
                    this.a = j62Var2;
                    this.b = jsonObject;
                    this.c = A;
                    this.d = A;
                    this.g = 1;
                    objA = j62.a(j62Var2, v14Var, eo2Var, this);
                    if (objA != F) {
                        j62Var = j62Var2;
                        rr3Var = A;
                        closeable = A;
                        ja4Var = (ja4) objA;
                        if (!(ja4Var instanceof i01)) {
                        }
                    }
                    return F;
                } catch (Throwable th) {
                    th = th;
                    F = A;
                    A.b(th);
                    if (th instanceof la4) {
                        throw th;
                    }
                    if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                        A.a(th);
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
            }
            if (A == 1) {
                Closeable closeable5 = (Closeable) this.d;
                rr3Var = (rr3) this.c;
                JsonObject jsonObject2 = (JsonObject) this.b;
                j62 j62Var3 = (j62) this.a;
                try {
                    n32.b(obj);
                    j62Var = j62Var3;
                    jsonObject = jsonObject2;
                    objA = obj;
                    closeable = closeable5;
                    ja4Var = (ja4) objA;
                    if (!(ja4Var instanceof i01)) {
                        xs3.a((i01) ja4Var, false);
                        fu.a(closeable, (Throwable) null);
                        return null;
                    }
                    if (!(ja4Var instanceof q01)) {
                        throw new ok1();
                    }
                    r31 r31Var3 = (r31) ((q01) ja4Var).b;
                    g41 g41VarB = r31Var3.b();
                    g41VarB.s.setValue(g41VarB, g41.w[5], new f62(r31Var3, jsonObject));
                    s11 s11Var2 = s11.CUI_NAME_CREATIVE_WEBVIEW_LOAD;
                    WeakHashMap weakHashMap2 = hs3.a;
                    rr3VarA = hs3.a(s11Var2, tv.l(), true);
                    try {
                        ex0 ex0Var2 = j62Var.e;
                        ex0Var2.getClass();
                        String str = (String) ex0Var2.a("gads:native:video_url_with_protocol", "https://imasdk.googleapis.com/admob/sdkloader/native_video.html", yr.o);
                        this.a = j62Var;
                        this.b = rr3Var;
                        this.c = closeable;
                        this.d = r31Var3;
                        this.e = rr3VarA;
                        this.f = rr3VarA;
                        this.g = 2;
                        objC = r31Var3.c(str, this);
                        if (objC != F) {
                            r31Var = r31Var3;
                            rr3Var3 = rr3VarA;
                            closeable2 = closeable;
                            ja4Var2 = (ja4) objC;
                            if (ja4Var2 instanceof i01) {
                            }
                            fu.a(rr3VarA, (Throwable) null);
                            if (ja4Var2 instanceof i01) {
                            }
                        }
                        return F;
                    } catch (Throwable th2) {
                        th = th2;
                        F = closeable;
                        rr3Var2 = rr3VarA;
                        A = rr3Var;
                        rr3Var2.b(th);
                        if (th instanceof la4) {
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
                } catch (Throwable th3) {
                    th = th3;
                    F = closeable5;
                    A = rr3Var;
                    try {
                        A.b(th);
                        if (th instanceof la4) {
                        }
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } finally {
                        }
                    }
                }
            } else if (A == 2) {
                rr3 rr3Var4 = this.f;
                rr3Var2 = this.e;
                r31 r31Var4 = (r31) this.d;
                Closeable closeable6 = this.c;
                rr3 rr3Var5 = (rr3) this.b;
                j62 j62Var4 = (j62) this.a;
                try {
                    n32.b(obj);
                    j62Var = j62Var4;
                    r31Var = r31Var4;
                    rr3VarA = rr3Var4;
                    closeable2 = closeable6;
                    rr3Var = rr3Var5;
                    rr3Var3 = rr3Var2;
                    objC = obj;
                } catch (Throwable th5) {
                    th = th5;
                    rr3VarA = rr3Var4;
                    F = closeable6;
                    A = rr3Var5;
                    try {
                        rr3Var2.b(th);
                        if (th instanceof la4) {
                        }
                    } finally {
                    }
                }
                try {
                    ja4Var2 = (ja4) objC;
                    if (ja4Var2 instanceof i01) {
                        xs3.a((i01) ja4Var2, false);
                    }
                    fu.a(rr3VarA, (Throwable) null);
                    if (ja4Var2 instanceof i01) {
                        this.a = rr3Var;
                        this.b = closeable2;
                        this.c = null;
                        this.d = null;
                        this.e = null;
                        this.f = null;
                        this.g = 3;
                        objA2 = j62.a(j62Var, r31Var, this);
                        if (objA2 != F) {
                            closeable3 = closeable2;
                            r31Var2 = (r31) objA2;
                            closeable4 = closeable3;
                        }
                        return F;
                    }
                    o20 o20Var = j62Var.b;
                    rk1 rk1Var = rk1.b;
                    g62 g62Var = new g62(r31Var, null);
                    o20Var.getClass();
                    rk1Var.getClass();
                    zn.d(o20Var, rk1Var, (s20) null, new ws3(g62Var, null), 2, (Object) null);
                    xs3.a((i01) ja4Var2, false);
                    r31Var2 = null;
                    closeable4 = closeable2;
                } catch (Throwable th6) {
                    th = th6;
                    F = closeable2;
                    A = rr3Var;
                    rr3Var2 = rr3Var3;
                    rr3Var2.b(th);
                    if (th instanceof la4) {
                    }
                }
            } else {
                if (A != 3) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                closeable3 = (Closeable) this.b;
                n32.b(obj);
                objA2 = obj;
                r31Var2 = (r31) objA2;
                closeable4 = closeable3;
            }
            fu.a(closeable4, (Throwable) null);
            return r31Var2;
        } catch (Throwable th7) {
            th = th7;
            A.b(th);
            if (th instanceof la4) {
            }
        }
    }
}
