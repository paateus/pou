package ads_mobile_sdk;

import com.google.common.base.Splitter;
import defpackage.la4;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class v1 implements defpackage.p92 {
    public static final v1 a = new v1();
    public static final o1 b = o1.x();

    @Override // defpackage.p92
    public final Object getDefaultValue() {
        return b;
    }

    @Override // defpackage.p92
    public final Object readFrom(InputStream inputStream, r10 r10Var) {
        o1 o1VarA;
        s11 s11Var = s11.CUI_NAME_PERSISTENT_CACHE_METADATA_READ;
        WeakHashMap weakHashMap = hs3.a;
        rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
        try {
            try {
                o1VarA = o1.a(inputStream);
            } catch (Exception e) {
                xs3.a("Stored data has been corrupted: " + e, null, 6);
                Splitter splitter = f01.a;
                f01.c("Stored data has been corrupted: " + e, null);
                o1VarA = b;
            }
            fu.a(rr3VarA, (Throwable) null);
            o1VarA.getClass();
            return o1VarA;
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

    @Override // defpackage.p92
    public final Object writeTo(Object obj, OutputStream outputStream, r10 r10Var) {
        ((o1) obj).writeTo(outputStream);
        return j03.a;
    }
}
