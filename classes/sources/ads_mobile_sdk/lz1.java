package ads_mobile_sdk;

import android.content.Context;
import android.net.Uri;
import com.google.common.base.Splitter;
import defpackage.ja4;
import defpackage.la4;
import java.io.ByteArrayInputStream;
import java.net.URL;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class lz1 extends lt2 implements bn0 {
    public String a;
    public mz1 b;
    public r31 c;
    public String d;
    public String e;
    public Context f;
    public rr3 g;
    public rr3 h;
    public int i;
    public final /* synthetic */ mz1 j;
    public final /* synthetic */ String k;
    public final /* synthetic */ r31 l;
    public final /* synthetic */ String m;
    public final /* synthetic */ String n;
    public final /* synthetic */ Context o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lz1(mz1 mz1Var, String str, r31 r31Var, String str2, String str3, Context context, r10 r10Var) {
        super(2, r10Var);
        this.j = mz1Var;
        this.k = str;
        this.l = r31Var;
        this.m = str2;
        this.n = str3;
        this.o = context;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new lz1(this.j, this.k, this.l, this.m, this.n, this.o, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0257 A[Catch: all -> 0x0263, TryCatch #1 {all -> 0x0263, blocks: (B:123:0x0250, B:125:0x0257, B:127:0x025b, B:129:0x025f, B:132:0x0266, B:134:0x026a, B:136:0x026e, B:138:0x0272, B:139:0x0273, B:140:0x0278, B:141:0x0279, B:142:0x0280, B:143:0x0281, B:144:0x0288, B:145:0x0289), top: B:150:0x0250 }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0289 A[Catch: all -> 0x0263, TRY_LEAVE, TryCatch #1 {all -> 0x0263, blocks: (B:123:0x0250, B:125:0x0257, B:127:0x025b, B:129:0x025f, B:132:0x0266, B:134:0x026a, B:136:0x026e, B:138:0x0272, B:139:0x0273, B:140:0x0278, B:141:0x0279, B:142:0x0280, B:143:0x0281, B:144:0x0288, B:145:0x0289), top: B:150:0x0250 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00cd A[Catch: all -> 0x005e, Exception -> 0x0061, TRY_ENTER, TRY_LEAVE, TryCatch #13 {all -> 0x005e, blocks: (B:16:0x0051, B:29:0x00c7, B:31:0x00cd, B:57:0x0144, B:33:0x00de, B:35:0x00e2, B:37:0x00fa, B:40:0x0105, B:43:0x011c, B:56:0x0135), top: B:165:0x0051 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00de A[Catch: all -> 0x005e, Exception -> 0x0126, TRY_ENTER, TryCatch #11 {Exception -> 0x0126, blocks: (B:29:0x00c7, B:33:0x00de, B:35:0x00e2), top: B:161:0x00c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0153 A[Catch: all -> 0x015f, TryCatch #14 {all -> 0x015f, blocks: (B:59:0x014c, B:61:0x0153, B:63:0x0157, B:65:0x015b, B:68:0x0162, B:70:0x0166, B:72:0x016a, B:74:0x016e, B:75:0x016f, B:76:0x0174, B:77:0x0175, B:78:0x017c, B:79:0x017d, B:80:0x0184, B:81:0x0185), top: B:167:0x014c }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0185 A[Catch: all -> 0x015f, TRY_LEAVE, TryCatch #14 {all -> 0x015f, blocks: (B:59:0x014c, B:61:0x0153, B:63:0x0157, B:65:0x015b, B:68:0x0162, B:70:0x0166, B:72:0x016a, B:74:0x016e, B:75:0x016f, B:76:0x0174, B:77:0x0175, B:78:0x017c, B:79:0x017d, B:80:0x0184, B:81:0x0185), top: B:167:0x014c }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01d0 A[Catch: all -> 0x0035, Exception -> 0x0038, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x0038, blocks: (B:7:0x0027, B:93:0x01d0, B:99:0x01fd, B:102:0x0208), top: B:155:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01e1 A[Catch: all -> 0x0035, Exception -> 0x0229, TRY_ENTER, TryCatch #3 {Exception -> 0x0229, blocks: (B:91:0x01ca, B:95:0x01e1, B:97:0x01e5), top: B:153:0x01ca }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String str;
        mz1 mz1Var;
        r31 r31Var;
        rr3 rr3VarA;
        rr3 rr3Var;
        Object objA;
        String str2;
        Context context;
        mz1 mz1Var2;
        r31 r31Var2;
        String str3;
        rr3 rr3VarA2;
        rr3 rr3Var2;
        Object objA2;
        String str4;
        Context context2;
        mz1 mz1Var3;
        r31 r31Var3;
        String str5;
        ja4 ja4Var;
        ja4 ja4Var2;
        Object objF = xz0.f();
        int i = this.i;
        if (i == 0) {
            n32.b(obj);
            g83 g83Var = this.j.g;
            s11 s11Var = s11.CUI_NAME_MRAID_STORE_PICTURE;
            List listL = tv.l();
            ks3 ks3Var = this.j.h;
            str = this.k;
            mz1Var = this.j;
            r31Var = this.l;
            String str6 = this.m;
            String str7 = this.n;
            Context context3 = this.o;
            if (hs3.c() == null) {
                rr3VarA2 = g83.a(g83Var, s11Var, listL, ks3Var);
                try {
                    URL url = new URL(Uri.parse(str).toString());
                    defpackage.dm3 dm3Var = mz1Var.e;
                    this.a = str;
                    this.b = mz1Var;
                    this.c = r31Var;
                    this.d = str6;
                    this.e = str7;
                    this.f = context3;
                    this.g = rr3VarA2;
                    this.h = rr3VarA2;
                    this.i = 1;
                    objA2 = defpackage.dm3.a(dm3Var, url, null, this, 30);
                } catch (Exception e) {
                    e = e;
                    rr3Var2 = rr3VarA2;
                    mz1Var.a("Could not store picture: " + e, r31Var, true);
                    j03 j03Var = j03.a;
                    fu.a(rr3Var2, (Throwable) null);
                    return j03.a;
                } catch (Throwable th) {
                    th = th;
                    rr3Var2 = rr3VarA2;
                    rr3VarA2.b(th);
                    if (!(th instanceof la4)) {
                    }
                }
                if (objA2 != objF) {
                    rr3Var2 = rr3VarA2;
                    str4 = str7;
                    context2 = context3;
                    mz1Var3 = mz1Var;
                    r31Var3 = r31Var;
                    str5 = str6;
                    ja4Var = (ja4) objA2;
                    if (!(ja4Var instanceof i01)) {
                    }
                    j03 j03Var2 = j03.a;
                    fu.a(rr3Var2, (Throwable) null);
                }
            } else {
                rr3VarA = hs3.a(s11Var, tv.l(), true);
                try {
                    URL url2 = new URL(Uri.parse(str).toString());
                    defpackage.dm3 dm3Var2 = mz1Var.e;
                    this.a = str;
                    this.b = mz1Var;
                    this.c = r31Var;
                    this.d = str6;
                    this.e = str7;
                    this.f = context3;
                    this.g = rr3VarA;
                    this.h = rr3VarA;
                    this.i = 2;
                    objA = defpackage.dm3.a(dm3Var2, url2, null, this, 30);
                } catch (Exception e2) {
                    e = e2;
                    rr3Var = rr3VarA;
                    mz1Var.a("Could not store picture: " + e, r31Var, true);
                    j03 j03Var3 = j03.a;
                    fu.a(rr3Var, (Throwable) null);
                    return j03.a;
                } catch (Throwable th2) {
                    th = th2;
                    rr3Var = rr3VarA;
                    rr3VarA.b(th);
                    if (!(th instanceof la4)) {
                    }
                }
                if (objA != objF) {
                    rr3Var = rr3VarA;
                    str2 = str7;
                    context = context3;
                    mz1Var2 = mz1Var;
                    r31Var2 = r31Var;
                    str3 = str6;
                    ja4Var2 = (ja4) objA;
                    if (!(ja4Var2 instanceof i01)) {
                    }
                    j03 j03Var32 = j03.a;
                    fu.a(rr3Var, (Throwable) null);
                }
            }
            return objF;
        }
        if (i == 1) {
            rr3Var2 = this.h;
            rr3VarA2 = this.g;
            Context context4 = this.f;
            String str8 = this.e;
            String str9 = this.d;
            r31Var3 = this.c;
            mz1Var3 = this.b;
            String str10 = this.a;
            try {
                try {
                    n32.b(obj);
                    str = str10;
                    context2 = context4;
                    str4 = str8;
                    str5 = str9;
                    objA2 = obj;
                    try {
                        ja4Var = (ja4) objA2;
                        if (!(ja4Var instanceof i01)) {
                            mz1Var3.a("Unable to download image: " + str, r31Var3, true);
                        } else if (ja4Var instanceof q01) {
                            Splitter splitter = f01.a;
                            f01.a(new kz1(str));
                            p53 p53VarA = ((h81) ((q01) ja4Var).a()).a();
                            ByteArrayInputStream byteArrayInputStreamA = p53VarA != null ? p53VarA.a() : null;
                            if (byteArrayInputStreamA == null) {
                                mz1Var3.a("Unable to download image: " + str + ", no responseBody", r31Var3, true);
                            } else {
                                r31 r31Var4 = r31Var3;
                                mz1 mz1Var4 = mz1Var3;
                                try {
                                    mz1Var4.a(byteArrayInputStreamA, str5, str4, context2, r31Var4);
                                } catch (Exception e3) {
                                    e = e3;
                                    mz1Var3 = mz1Var4;
                                    r31Var3 = r31Var4;
                                    r31Var = r31Var3;
                                    mz1Var = mz1Var3;
                                    mz1Var.a("Could not store picture: " + e, r31Var, true);
                                    j03 j03Var22 = j03.a;
                                    fu.a(rr3Var2, (Throwable) null);
                                    return j03.a;
                                }
                            }
                        }
                    } catch (Exception e4) {
                        e = e4;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        rr3VarA2.b(th);
                        if (!(th instanceof la4)) {
                            throw th;
                        }
                        if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                            rr3VarA2.a(th);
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
            } catch (Exception e5) {
                e = e5;
                r31Var = r31Var3;
                mz1Var = mz1Var3;
                mz1Var.a("Could not store picture: " + e, r31Var, true);
                j03 j03Var222 = j03.a;
                fu.a(rr3Var2, (Throwable) null);
                return j03.a;
            }
            j03 j03Var2222 = j03.a;
            fu.a(rr3Var2, (Throwable) null);
        } else {
            if (i != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rr3Var = this.h;
            rr3VarA = this.g;
            Context context5 = this.f;
            String str11 = this.e;
            String str12 = this.d;
            r31Var2 = this.c;
            mz1Var2 = this.b;
            String str13 = this.a;
            try {
                try {
                    n32.b(obj);
                    str = str13;
                    context = context5;
                    str2 = str11;
                    str3 = str12;
                    objA = obj;
                    try {
                        ja4Var2 = (ja4) objA;
                        if (!(ja4Var2 instanceof i01)) {
                            mz1Var2.a("Unable to download image: " + str, r31Var2, true);
                        } else if (ja4Var2 instanceof q01) {
                            Splitter splitter2 = f01.a;
                            f01.a(new kz1(str));
                            p53 p53VarA2 = ((h81) ((q01) ja4Var2).a()).a();
                            ByteArrayInputStream byteArrayInputStreamA2 = p53VarA2 != null ? p53VarA2.a() : null;
                            if (byteArrayInputStreamA2 == null) {
                                mz1Var2.a("Unable to download image: " + str + ", no responseBody", r31Var2, true);
                            } else {
                                r31 r31Var5 = r31Var2;
                                mz1 mz1Var5 = mz1Var2;
                                try {
                                    mz1Var5.a(byteArrayInputStreamA2, str3, str2, context, r31Var5);
                                } catch (Exception e6) {
                                    e = e6;
                                    mz1Var2 = mz1Var5;
                                    r31Var2 = r31Var5;
                                    r31Var = r31Var2;
                                    mz1Var = mz1Var2;
                                    mz1Var.a("Could not store picture: " + e, r31Var, true);
                                    j03 j03Var322 = j03.a;
                                    fu.a(rr3Var, (Throwable) null);
                                    return j03.a;
                                }
                            }
                        }
                    } catch (Exception e7) {
                        e = e7;
                    }
                } catch (Exception e8) {
                    e = e8;
                    r31Var = r31Var2;
                    mz1Var = mz1Var2;
                    mz1Var.a("Could not store picture: " + e, r31Var, true);
                    j03 j03Var3222 = j03.a;
                    fu.a(rr3Var, (Throwable) null);
                    return j03.a;
                }
                j03 j03Var32222 = j03.a;
                fu.a(rr3Var, (Throwable) null);
            } catch (Throwable th4) {
                th = th4;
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
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
        }
        return j03.a;
    }
}
