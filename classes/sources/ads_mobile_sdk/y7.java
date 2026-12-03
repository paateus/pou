package ads_mobile_sdk;

import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class y7 implements defpackage.p92 {
    public static final y7 a = new y7();
    public static final u7 b = u7.v();

    @Override // defpackage.p92
    public final Object getDefaultValue() {
        return b;
    }

    @Override // defpackage.p92
    public final Object readFrom(InputStream inputStream, r10 r10Var) {
        try {
            u7 u7VarA = u7.a(inputStream);
            u7VarA.getClass();
            return u7VarA;
        } catch (Exception unused) {
            u7 u7Var = b;
            u7Var.getClass();
            return u7Var;
        }
    }

    @Override // defpackage.p92
    public final Object writeTo(Object obj, OutputStream outputStream, r10 r10Var) {
        ((u7) obj).writeTo(outputStream);
        return j03.a;
    }
}
