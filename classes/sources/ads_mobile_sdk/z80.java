package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class z80 extends vz0 implements ea4 {
    private static final z80 DEFAULT_INSTANCE;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    private int bitField0_;
    private du uri_;
    private du verb_;
    private du version_;

    static {
        z80 z80Var = new z80();
        DEFAULT_INSTANCE = z80Var;
        vz0.a((Class<z80>) z80.class, z80Var);
    }

    public z80() {
        du duVar = du.b;
        this.verb_ = duVar;
        this.uri_ = duVar;
        this.version_ = duVar;
    }

    @Override // ads_mobile_sdk.vz0
    public final Object a(vz0.d dVar, Object obj, Object obj2) {
        int i = bk.a[dVar.ordinal()];
        if (i == 1) {
            return new z80();
        }
        if (i == 2) {
            return new lt();
        }
        if (i == 3) {
            return vz0.a(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u100a\u0000\u0002\u100a\u0001\u0003\u100a\u0002", new Object[]{"bitField0_", "verb_", "uri_", "version_"});
        }
        if (i == 4) {
            return DEFAULT_INSTANCE;
        }
        if (i != 5) {
            return null;
        }
        return vz0.b(z80.class);
    }
}
