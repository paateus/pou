package ads_mobile_sdk;

import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zi implements defpackage.p92 {
    public static final zi a = new zi();
    public static final ri b = ri.v();

    @Override // defpackage.p92
    public final Object getDefaultValue() {
        return b;
    }

    @Override // defpackage.p92
    public final Object readFrom(InputStream inputStream, r10 r10Var) {
        try {
            ri riVarA = ri.a(inputStream);
            riVarA.getClass();
            return riVarA;
        } catch (Exception unused) {
            ri riVar = b;
            riVar.getClass();
            return riVar;
        }
    }

    @Override // defpackage.p92
    public final Object writeTo(Object obj, OutputStream outputStream, r10 r10Var) {
        ((ri) obj).writeTo(outputStream);
        return j03.a;
    }
}
