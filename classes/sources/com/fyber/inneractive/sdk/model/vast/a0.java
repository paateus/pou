package com.fyber.inneractive.sdk.model.vast;

import com.fyber.inneractive.sdk.util.y1;
import org.w3c.dom.Node;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a0 extends g {
    public String i;

    public a0() {
        this.f = 1;
    }

    public static a0 c(Node node) throws NumberFormatException {
        a0 a0Var = new a0();
        super.b(node);
        a0Var.i = y1.a(y1.d(node, "VASTAdTagURI"));
        return a0Var;
    }
}
