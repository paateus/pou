package ads_mobile_sdk;

import com.google.common.base.Splitter;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class x22 implements defpackage.p92 {
    public static final x22 a = new x22();
    public static final k22 b = k22.x();

    @Override // defpackage.p92
    public final Object getDefaultValue() {
        return b;
    }

    @Override // defpackage.p92
    public final Object readFrom(InputStream inputStream, r10 r10Var) {
        try {
            k22 k22VarA = k22.a(inputStream);
            k22VarA.getClass();
            return k22VarA;
        } catch (Exception e) {
            Splitter splitter = f01.a;
            f01.c("Stored data has been corrupted: " + e, null);
            k22 k22Var = b;
            k22Var.getClass();
            return k22Var;
        }
    }

    @Override // defpackage.p92
    public final Object writeTo(Object obj, OutputStream outputStream, r10 r10Var) {
        ((k22) obj).writeTo(outputStream);
        return j03.a;
    }
}
