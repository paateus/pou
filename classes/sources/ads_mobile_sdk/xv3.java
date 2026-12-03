package ads_mobile_sdk;

import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class xv3 extends RuntimeException {
    private final List<String> a;

    public xv3(eo eoVar) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.a = null;
    }

    public np1 a() {
        return new np1(getMessage());
    }
}
