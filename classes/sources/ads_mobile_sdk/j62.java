package ads_mobile_sdk;

import android.content.Context;
import com.google.android.libraries.ads.mobile.sdk.common.VideoOptions;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest;
import defpackage.a04;
import defpackage.ja4;
import defpackage.la4;
import defpackage.u04;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class j62 {
    public final Context a;
    public final o20 b;
    public final iz3 c;
    public final a04 d;
    public final ex0 e;
    public final NativeRequest f;

    public j62(Context context, o20 o20Var, iz3 iz3Var, a04 a04Var, ex0 ex0Var, NativeRequest nativeRequest) {
        context.getClass();
        o20Var.getClass();
        iz3Var.getClass();
        a04Var.getClass();
        ex0Var.getClass();
        nativeRequest.getClass();
        this.a = context;
        this.b = o20Var;
        this.c = iz3Var;
        this.d = a04Var;
        this.e = ex0Var;
        this.f = nativeRequest;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00aa, code lost:
    
        if (r12.a(r13, r7) == r0) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bf A[Catch: all -> 0x00cb, TryCatch #3 {all -> 0x00cb, blocks: (B:40:0x00b8, B:42:0x00bf, B:44:0x00c3, B:46:0x00c7, B:49:0x00ce, B:51:0x00d2, B:53:0x00d6, B:55:0x00da, B:56:0x00db, B:57:0x00e0, B:58:0x00e1, B:59:0x00e8, B:60:0x00e9, B:61:0x00f0, B:62:0x00f1), top: B:73:0x00b8 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f1 A[Catch: all -> 0x00cb, TRY_LEAVE, TryCatch #3 {all -> 0x00cb, blocks: (B:40:0x00b8, B:42:0x00bf, B:44:0x00c3, B:46:0x00c7, B:49:0x00ce, B:51:0x00d2, B:53:0x00d6, B:55:0x00da, B:56:0x00db, B:57:0x00e0, B:58:0x00e1, B:59:0x00e8, B:60:0x00e9, B:61:0x00f0, B:62:0x00f1), top: B:73:0x00b8 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(j62 j62Var, v14 v14Var, eo2 eo2Var, r10 r10Var) {
        b62 b62Var;
        CancellationException cancellationException;
        rr3 rr3Var;
        rr3 rr3Var2;
        j62 j62Var2;
        r31 r31Var;
        j62Var.getClass();
        if (r10Var instanceof b62) {
            b62Var = (b62) r10Var;
            int i = b62Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                b62Var.f = i - Integer.MIN_VALUE;
            } else {
                b62Var = new b62(j62Var, r10Var);
            }
        }
        b62 b62Var2 = b62Var;
        Object obj = b62Var2.d;
        Object objF = xz0.f();
        int i2 = b62Var2.f;
        if (i2 == 0) {
            n32.b(obj);
            s11 s11Var = s11.CUI_NAME_CREATIVE_WEBVIEW_INITIALIZATION;
            WeakHashMap weakHashMap = hs3.a;
            rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
            try {
                iz3 iz3Var = j62Var.c;
                b62Var2.a = j62Var;
                b62Var2.b = rr3VarA;
                b62Var2.c = rr3VarA;
                b62Var2.f = 1;
                Object objA = iz3.a(iz3Var, v14Var, (defpackage.de3) null, false, eo2Var, false, (r10) b62Var2, 48);
                if (objA != objF) {
                    j62Var2 = j62Var;
                    rr3Var = rr3VarA;
                    obj = objA;
                    rr3Var2 = rr3Var;
                }
                return objF;
            } catch (Throwable th) {
                cancellationException = th;
                rr3Var = rr3VarA;
                rr3Var2 = rr3Var;
                rr3Var2.b(cancellationException);
                if (!(cancellationException instanceof la4)) {
                    throw cancellationException;
                }
                if (!(cancellationException instanceof dw2) && !(cancellationException instanceof CancellationException)) {
                    rr3Var2.a(cancellationException);
                }
                if (cancellationException instanceof dw2) {
                    throw new i21((dw2) cancellationException);
                }
                if (cancellationException instanceof CancellationException) {
                    throw new wz0(cancellationException);
                }
                if (cancellationException instanceof w01) {
                    throw cancellationException;
                }
                throw new b01(cancellationException);
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            r31Var = (r31) b62Var2.a;
            n32.b(obj);
            return new q01(r31Var);
        }
        rr3Var = b62Var2.c;
        rr3Var2 = b62Var2.b;
        j62Var2 = (j62) b62Var2.a;
        try {
            n32.b(obj);
        } catch (Throwable th2) {
            cancellationException = th2;
            try {
                rr3Var2.b(cancellationException);
                if (!(cancellationException instanceof la4)) {
                }
            } finally {
            }
        }
        ja4 ja4Var = (ja4) obj;
        if (ja4Var instanceof i01) {
            xs3.a((i01) ja4Var, false);
        }
        fu.a(rr3Var, (Throwable) null);
        if (ja4Var instanceof i01) {
            return (i01) ja4Var;
        }
        ja4Var.getClass();
        r31Var = (r31) ((q01) ja4Var).b;
        a04 a04Var = j62Var2.d;
        u04 u04VarC = r31Var.c();
        b62Var2.a = r31Var;
        b62Var2.b = null;
        b62Var2.c = null;
        b62Var2.f = 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(j62 j62Var, r31 r31Var, r10 r10Var) {
        i62 i62Var;
        VideoOptions videoOptionsG;
        j62Var.getClass();
        if (r10Var instanceof i62) {
            i62Var = (i62) r10Var;
            int i = i62Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                i62Var.d = i - Integer.MIN_VALUE;
            } else {
                i62Var = new i62(j62Var, r10Var);
            }
        }
        Object obj = i62Var.b;
        Object objF = xz0.f();
        int i2 = i62Var.d;
        if (i2 != 0) {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            r31 r31Var2 = i62Var.a;
            n32.b(obj);
            return r31Var2;
        }
        n32.b(obj);
        q41 q41VarD = r31Var.d();
        if (q41VarD != null && (videoOptionsG = j62Var.f.g()) != null) {
            i62Var.a = r31Var;
            i62Var.d = 1;
            if (q41VarD.a(videoOptionsG, i62Var) == objF) {
                return objF;
            }
        }
        return r31Var;
    }
}
