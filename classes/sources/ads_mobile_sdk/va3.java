package ads_mobile_sdk;

import com.google.common.base.Splitter;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class va3 implements defpackage.p92 {
    public static final va3 a = new va3();
    public static final ua3 b = ua3.w();

    @Override // defpackage.p92
    public final Object getDefaultValue() {
        return b;
    }

    @Override // defpackage.p92
    public final Object readFrom(InputStream inputStream, r10 r10Var) {
        try {
            ua3 ua3VarA = ua3.a(inputStream);
            ua3VarA.getClass();
            return ua3VarA;
        } catch (Exception e) {
            Splitter splitter = f01.a;
            f01.c("Stored data has been corrupted: " + e, null);
            ua3 ua3Var = b;
            ua3Var.getClass();
            return ua3Var;
        }
    }

    @Override // defpackage.p92
    public final Object writeTo(Object obj, OutputStream outputStream, r10 r10Var) {
        ((ua3) obj).writeTo(outputStream);
        return j03.a;
    }
}
