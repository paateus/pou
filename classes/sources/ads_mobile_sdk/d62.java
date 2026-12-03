package ads_mobile_sdk;

import android.content.Context;
import android.util.TypedValue;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.gson.JsonObject;
import defpackage.ja4;
import defpackage.la4;
import java.io.Closeable;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d62 extends lt2 implements nm0 {
    public Object a;
    public Closeable b;
    public Closeable c;
    public Object d;
    public Object e;
    public rr3 f;
    public int g;
    public final /* synthetic */ JsonObject h;
    public final /* synthetic */ j62 i;
    public final /* synthetic */ eo2 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d62(eo2 eo2Var, j62 j62Var, JsonObject jsonObject, r10 r10Var) {
        super(1, r10Var);
        this.h = jsonObject;
        this.i = j62Var;
        this.j = eo2Var;
    }

    public final r10 create(r10 r10Var) {
        JsonObject jsonObject = this.h;
        return new d62(this.j, this.i, jsonObject, r10Var);
    }

    public final Object invoke(Object obj) {
        return create((r10) obj).invokeSuspend(j03.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0203 A[Catch: all -> 0x020f, TryCatch #9 {all -> 0x020f, blocks: (B:109:0x01fc, B:111:0x0203, B:113:0x0207, B:115:0x020b, B:118:0x0212, B:120:0x0216, B:122:0x021a, B:124:0x021e, B:125:0x021f, B:126:0x0224, B:127:0x0225, B:128:0x022c, B:129:0x022d, B:130:0x0234, B:131:0x0235), top: B:152:0x01fc }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0235 A[Catch: all -> 0x020f, TRY_LEAVE, TryCatch #9 {all -> 0x020f, blocks: (B:109:0x01fc, B:111:0x0203, B:113:0x0207, B:115:0x020b, B:118:0x0212, B:120:0x0216, B:122:0x021a, B:124:0x021e, B:125:0x021f, B:126:0x0224, B:127:0x0225, B:128:0x022c, B:129:0x022d, B:130:0x0234, B:131:0x0235), top: B:152:0x01fc }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x015a A[Catch: all -> 0x0161, TRY_LEAVE, TryCatch #0 {all -> 0x0161, blocks: (B:53:0x0154, B:55:0x015a), top: B:136:0x0154 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x016b A[Catch: all -> 0x0188, TryCatch #3 {all -> 0x0188, blocks: (B:59:0x0164, B:61:0x016b, B:64:0x018a), top: B:141:0x0164 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x018a A[Catch: all -> 0x0188, TRY_LEAVE, TryCatch #3 {all -> 0x0188, blocks: (B:59:0x0164, B:61:0x016b, B:64:0x018a), top: B:141:0x0164 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01b7 A[Catch: all -> 0x01c3, TryCatch #1 {all -> 0x01c3, blocks: (B:76:0x01b0, B:78:0x01b7, B:80:0x01bb, B:82:0x01bf, B:85:0x01c6, B:87:0x01ca, B:89:0x01ce, B:91:0x01d2, B:92:0x01d3, B:93:0x01d8, B:94:0x01d9, B:95:0x01e0, B:96:0x01e1, B:97:0x01e8, B:98:0x01e9), top: B:138:0x01b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01e9 A[Catch: all -> 0x01c3, TRY_LEAVE, TryCatch #1 {all -> 0x01c3, blocks: (B:76:0x01b0, B:78:0x01b7, B:80:0x01bb, B:82:0x01bf, B:85:0x01c6, B:87:0x01ca, B:89:0x01ce, B:91:0x01d2, B:92:0x01d3, B:93:0x01d8, B:94:0x01d9, B:95:0x01e0, B:96:0x01e1, B:97:0x01e8, B:98:0x01e9), top: B:138:0x01b0 }] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [ads_mobile_sdk.rr3, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v25, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r5v20, types: [java.io.Closeable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ?? A;
        rr3 rr3Var;
        String strA;
        String strA2;
        v14 v14Var;
        Object objA;
        rr3 rr3Var2;
        j62 j62Var;
        rr3 rr3Var3;
        String str;
        r31 r31Var;
        rr3 rr3VarA;
        rr3 rr3Var4;
        rr3 rr3Var5;
        Object objA2;
        Closeable closeable;
        j62 j62Var2;
        ja4 ja4Var;
        Object objA3;
        r31 r31Var2;
        Object objF = xz0.f();
        int i = this.g;
        try {
            if (i == 0) {
                n32.b(obj);
                s11 s11Var = s11.CUI_NAME_NATIVE_AD_MEDIA_LOAD;
                JsonObject jsonObject = this.h;
                j62 j62Var3 = this.i;
                eo2 eo2Var = this.j;
                WeakHashMap weakHashMap = hs3.a;
                A = hs3.a(s11Var, tv.l(), true);
                try {
                    strA = ds1.a(jsonObject, "base_url", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                    strA2 = ds1.a(jsonObject, "html", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                    int iA = ds1.a(jsonObject, "width", 0);
                    int iA2 = ds1.a(jsonObject, "height", 0);
                    if (iA <= 0 || iA2 <= 0) {
                        v14Var = new v14(u14.a, 0, 0, 14);
                    } else {
                        Context context = j62Var3.a;
                        context.getClass();
                        context.getClass();
                        context.getResources().getDisplayMetrics().getClass();
                        int iCeil = (int) Math.ceil(TypedValue.applyDimension(1, iA, r14));
                        Context context2 = j62Var3.a;
                        context2.getClass();
                        context2.getClass();
                        context2.getResources().getDisplayMetrics().getClass();
                        v14Var = new v14(u14.b, iCeil, (int) Math.ceil(TypedValue.applyDimension(1, iA2, r14)), 8);
                    }
                    this.a = j62Var3;
                    this.b = A;
                    this.c = A;
                    this.d = strA;
                    this.e = strA2;
                    this.g = 1;
                    objA = j62.a(j62Var3, v14Var, eo2Var, this);
                    if (objA != objF) {
                        rr3Var2 = A;
                        j62Var = j62Var3;
                        rr3Var3 = rr3Var2;
                    }
                    return objF;
                } catch (Throwable th) {
                    th = th;
                    rr3Var = A;
                    rr3Var.b(th);
                    if (!(th instanceof la4)) {
                    }
                }
            } else if (i == 1) {
                strA2 = (String) this.e;
                String str2 = (String) this.d;
                ?? r5 = this.c;
                rr3Var3 = (rr3) this.b;
                j62Var = (j62) this.a;
                try {
                    n32.b(obj);
                    strA = str2;
                    rr3Var2 = r5;
                    objA = obj;
                } catch (Throwable th2) {
                    th = th2;
                    A = r5;
                    rr3Var = rr3Var3;
                    rr3Var.b(th);
                    if (!(th instanceof la4)) {
                    }
                }
            } else if (i == 2) {
                rr3 rr3Var6 = this.f;
                rr3Var5 = (rr3) this.e;
                r31Var = (r31) this.d;
                closeable = this.c;
                rr3Var4 = (rr3) this.b;
                j62Var2 = (j62) this.a;
                try {
                    n32.b(obj);
                    rr3VarA = rr3Var6;
                    objA2 = obj;
                    try {
                        ja4Var = (ja4) objA2;
                        if (ja4Var instanceof i01) {
                            xs3.a((i01) ja4Var, false);
                        }
                        try {
                            fu.a(rr3VarA, (Throwable) null);
                            if (!(ja4Var instanceof i01)) {
                                zn.d(j62Var2.b, rk1.b, (s20) null, new c62(r31Var, null), 2, (Object) null);
                                xs3.a((i01) ja4Var, false);
                                r31Var2 = null;
                                fu.a(closeable, (Throwable) null);
                                return r31Var2;
                            }
                            this.a = rr3Var4;
                            this.b = closeable;
                            this.c = null;
                            this.d = null;
                            this.e = null;
                            this.f = null;
                            this.g = 3;
                            objA3 = j62.a(j62Var2, r31Var, this);
                            if (objA3 != objF) {
                                A = closeable;
                                rr3Var = rr3Var4;
                                r31Var2 = (r31) objA3;
                                closeable = A;
                                fu.a(closeable, (Throwable) null);
                                return r31Var2;
                            }
                            return objF;
                        } catch (Throwable th3) {
                            th = th3;
                            A = closeable;
                            rr3Var = rr3Var4;
                            rr3Var.b(th);
                            if (!(th instanceof la4)) {
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        A = closeable;
                        try {
                            rr3Var5.b(th);
                            if (th instanceof la4) {
                                throw th;
                            }
                            if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                rr3Var5.a(th);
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
                        } catch (Throwable th5) {
                            try {
                                throw th5;
                            } catch (Throwable th6) {
                                try {
                                    fu.a(rr3VarA, th5);
                                    throw th6;
                                } catch (Throwable th7) {
                                    th = th7;
                                    rr3Var = rr3Var4;
                                    rr3Var.b(th);
                                    if (!(th instanceof la4)) {
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable th8) {
                    th = th8;
                    rr3VarA = rr3Var6;
                    A = closeable;
                    rr3Var5.b(th);
                    if (th instanceof la4) {
                    }
                }
            } else {
                if (i != 3) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                A = this.b;
                rr3Var = (rr3) this.a;
                try {
                    n32.b(obj);
                    objA3 = obj;
                    A = A;
                    r31Var2 = (r31) objA3;
                    closeable = A;
                    fu.a(closeable, (Throwable) null);
                    return r31Var2;
                } catch (Throwable th9) {
                    th = th9;
                    try {
                        rr3Var.b(th);
                        if (!(th instanceof la4)) {
                            throw th;
                        }
                        if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                            rr3Var.a(th);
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
            ja4 ja4Var2 = (ja4) objA;
            if (ja4Var2 instanceof i01) {
                xs3.a((i01) ja4Var2, false);
                fu.a(rr3Var2, (Throwable) null);
                return null;
            }
            if (!(ja4Var2 instanceof q01)) {
                throw new ok1();
            }
            r31Var = (r31) ((q01) ja4Var2).b;
            s11 s11Var2 = s11.CUI_NAME_CREATIVE_WEBVIEW_LOAD;
            WeakHashMap weakHashMap2 = hs3.a;
            rr3VarA = hs3.a(s11Var2, tv.l(), true);
            try {
                this.a = j62Var;
                this.b = rr3Var3;
                this.c = rr3Var2;
                this.d = r31Var;
                this.e = rr3VarA;
                this.f = rr3VarA;
                this.g = 2;
                objA2 = r31.a(r31Var, str, strA, true, (r10) this, 12);
                if (objA2 != objF) {
                    closeable = rr3Var2;
                    rr3Var4 = rr3Var3;
                    j62Var2 = j62Var;
                    rr3Var5 = rr3VarA;
                    ja4Var = (ja4) objA2;
                    if (ja4Var instanceof i01) {
                    }
                    fu.a(rr3VarA, (Throwable) null);
                    if (!(ja4Var instanceof i01)) {
                    }
                }
                return objF;
            } catch (Throwable th10) {
                th = th10;
                A = rr3Var2;
                rr3Var4 = rr3Var3;
                rr3Var5 = rr3VarA;
                rr3Var5.b(th);
                if (th instanceof la4) {
                }
            }
        } catch (Throwable th11) {
            th = th11;
            A = rr3Var2;
            rr3Var = rr3Var3;
            rr3Var.b(th);
            if (!(th instanceof la4)) {
            }
        }
        str = strA2;
    }
}
