package ads_mobile_sdk;

import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ug1 implements defpackage.p92 {
    public static final ug1 a = new ug1();
    public static final og1 b = og1.w();

    @Override // defpackage.p92
    public final Object getDefaultValue() {
        return b;
    }

    @Override // defpackage.p92
    public final Object readFrom(InputStream inputStream, r10 r10Var) {
        try {
            og1 og1VarA = og1.a(inputStream);
            og1VarA.getClass();
            return og1VarA;
        } catch (Exception unused) {
            f01.c("Stored data has been corrupted", null);
            og1 og1Var = b;
            og1Var.getClass();
            return og1Var;
        }
    }

    @Override // defpackage.p92
    public final Object writeTo(Object obj, OutputStream outputStream, r10 r10Var) {
        ((og1) obj).writeTo(outputStream);
        return j03.a;
    }
}
