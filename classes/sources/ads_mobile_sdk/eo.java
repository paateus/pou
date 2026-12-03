package ads_mobile_sdk;

import defpackage.ea4;
import java.io.OutputStream;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface eo extends ea4 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface a extends ea4, Cloneable {
        eo a();
    }

    void a(oy oyVar);

    defpackage.xd3 getParserForType();

    int getSerializedSize();

    a newBuilderForType();

    void writeTo(OutputStream outputStream);
}
