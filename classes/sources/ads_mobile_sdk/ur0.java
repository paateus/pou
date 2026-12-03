package ads_mobile_sdk;

import defpackage.hb4;
import defpackage.y84;
import java.io.FileInputStream;
import java.io.FileOutputStream;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ur0 implements hb4 {
    public final eo a;

    public ur0(iv2 iv2Var) {
        this.a = iv2Var;
    }

    @Override // defpackage.hb4
    public final Object a(FileInputStream fileInputStream) {
        try {
            return (eo) this.a.getParserForType().a(fileInputStream, er0.a());
        } catch (np1 e) {
            throw new y84("Cannot read proto.", e);
        }
    }

    @Override // defpackage.hb4
    public final Object a() {
        return this.a;
    }

    @Override // defpackage.hb4
    public final void a(Object obj, FileOutputStream fileOutputStream) {
        ((eo) obj).writeTo(fileOutputStream);
    }
}
