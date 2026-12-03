package ads_mobile_sdk;

import com.google.common.base.Splitter;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class tm implements defpackage.p92 {
    public static final tm a = new tm();
    public static final jm b = jm.E();

    @Override // defpackage.p92
    public final Object getDefaultValue() {
        return b;
    }

    @Override // defpackage.p92
    public final Object readFrom(InputStream inputStream, r10 r10Var) {
        try {
            jm jmVarA = jm.a(inputStream);
            jmVarA.getClass();
            return jmVarA;
        } catch (Exception e) {
            Splitter splitter = f01.a;
            f01.c("Stored data has been corrupted: " + e, null);
            jm jmVar = b;
            jmVar.getClass();
            return jmVar;
        }
    }

    @Override // defpackage.p92
    public final Object writeTo(Object obj, OutputStream outputStream, r10 r10Var) {
        ((jm) obj).writeTo(outputStream);
        return j03.a;
    }
}
