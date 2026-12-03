package ads_mobile_sdk;

import com.google.common.base.Splitter;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class wv0 implements defpackage.p92 {
    public static final wv0 a = new wv0();
    public static final vv0 b = vv0.x();

    @Override // defpackage.p92
    public final Object getDefaultValue() {
        return b;
    }

    @Override // defpackage.p92
    public final Object readFrom(InputStream inputStream, r10 r10Var) {
        try {
            vv0 vv0VarA = vv0.a(inputStream);
            vv0VarA.getClass();
            return vv0VarA;
        } catch (Exception e) {
            Splitter splitter = f01.a;
            f01.c("Stored data has been corrupted: " + e, null);
            vv0 vv0Var = b;
            vv0Var.getClass();
            return vv0Var;
        }
    }

    @Override // defpackage.p92
    public final Object writeTo(Object obj, OutputStream outputStream, r10 r10Var) {
        ((vv0) obj).writeTo(outputStream);
        return j03.a;
    }
}
