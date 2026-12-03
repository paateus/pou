package ads_mobile_sdk;

import com.google.common.base.Splitter;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ee3 implements defpackage.p92 {
    public static final ee3 a = new ee3();
    public static final od3 b = od3.v();

    @Override // defpackage.p92
    public final Object getDefaultValue() {
        return b;
    }

    @Override // defpackage.p92
    public final Object readFrom(InputStream inputStream, r10 r10Var) {
        try {
            od3 od3VarA = od3.a(inputStream);
            od3VarA.getClass();
            return od3VarA;
        } catch (Exception e) {
            Splitter splitter = f01.a;
            f01.c("Stored shared settings data has been corrupted: " + e, null);
            od3 od3Var = b;
            od3Var.getClass();
            return od3Var;
        }
    }

    @Override // defpackage.p92
    public final Object writeTo(Object obj, OutputStream outputStream, r10 r10Var) {
        ((od3) obj).writeTo(outputStream);
        return j03.a;
    }
}
