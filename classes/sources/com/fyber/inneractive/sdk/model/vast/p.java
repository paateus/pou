package com.fyber.inneractive.sdk.model.vast;

import com.fyber.inneractive.sdk.util.y1;
import org.w3c.dom.Node;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class p extends g {
    public static p c(Node node) throws NumberFormatException {
        p pVar = new p();
        super.b(node);
        y1.a(y1.d(node, "AdTitle"));
        y1.a(y1.d(node, "Description"));
        return pVar;
    }
}
