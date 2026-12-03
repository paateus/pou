package ads_mobile_sdk;

import com.google.common.base.Splitter;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class rb0 implements defpackage.p92 {
    public static final rb0 a = new rb0();
    public static final qb0 b = qb0.w();

    @Override // defpackage.p92
    public final Object getDefaultValue() {
        return b;
    }

    @Override // defpackage.p92
    public final Object readFrom(InputStream inputStream, r10 r10Var) {
        try {
            qb0 qb0VarA = qb0.a(inputStream);
            qb0VarA.getClass();
            return qb0VarA;
        } catch (Exception e) {
            Splitter splitter = f01.a;
            f01.c("Stored CSRB data has been corrupted: " + e, null);
            qb0 qb0Var = b;
            qb0Var.getClass();
            return qb0Var;
        }
    }

    @Override // defpackage.p92
    public final Object writeTo(Object obj, OutputStream outputStream, r10 r10Var) {
        ((qb0) obj).writeTo(outputStream);
        return j03.a;
    }
}
