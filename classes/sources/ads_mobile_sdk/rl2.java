package ads_mobile_sdk;

import defpackage.la4;
import java.io.File;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class rl2 extends lt2 implements bn0 {
    public final /* synthetic */ im2 a;
    public final /* synthetic */ String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rl2(im2 im2Var, String str, r10 r10Var) {
        super(2, r10Var);
        this.a = im2Var;
        this.b = str;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new rl2(this.a, this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new rl2(this.a, this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0077 A[Catch: all -> 0x003a, TRY_LEAVE, TryCatch #1 {all -> 0x003a, blocks: (B:3:0x001f, B:11:0x003c, B:13:0x0042, B:21:0x0073, B:23:0x0077, B:14:0x004c, B:16:0x0052, B:17:0x005c, B:19:0x0062, B:20:0x006a, B:6:0x0024, B:8:0x0030), top: B:54:0x001f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object m01Var;
        xz0.f();
        n32.b(obj);
        e9 e9Var = this.a.b;
        String str = this.b;
        e9Var.getClass();
        str.getClass();
        s11 s11Var = s11.CUI_NAME_PERSISTENT_CACHE_FILE_DELETE;
        WeakHashMap weakHashMap = hs3.a;
        rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
        try {
            if (!e9Var.b) {
                e9Var.b = e9Var.a.exists();
                if (!e9Var.b) {
                    m01Var = new m01("Cache directory not found", kk1.a);
                }
                if (m01Var instanceof i01) {
                    xs3.a((i01) m01Var, false);
                }
                fu.a(rr3VarA, (Throwable) null);
                return m01Var;
            }
            File fileB = e9Var.b(str);
            m01Var = fileB == null ? new m01("Invalid filename", kk1.a) : !fileB.exists() ? new m01("File not found", kk1.a) : fileB.delete() ? new q01(j03.a) : new m01("Failed to delete file", kk1.a);
            if (m01Var instanceof i01) {
            }
            fu.a(rr3VarA, (Throwable) null);
            return m01Var;
        } catch (Throwable th) {
            try {
                rr3VarA.b(th);
                if (th instanceof la4) {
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
}
