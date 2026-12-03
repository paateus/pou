package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class dw2 extends CancellationException {
    public final transient b21 a;

    public dw2(String str, b21 b21Var) {
        super(str);
        this.a = b21Var;
    }

    public dw2(String str) {
        this(str, null);
    }
}
