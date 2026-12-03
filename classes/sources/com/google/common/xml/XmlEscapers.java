package com.google.common.xml;

import com.google.common.escape.Escaper;
import com.google.common.escape.Escapers;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public class XmlEscapers {
    public static final Escaper a;
    public static final Escaper b;
    public static final Escaper c;

    static {
        Escapers.Builder builderA = Escapers.a();
        builderA.d((char) 0, '\ufffd');
        builderA.e("\ufffd");
        for (char c2 = 0; c2 <= 31; c2 = (char) (c2 + 1)) {
            if (c2 != '\t' && c2 != '\n' && c2 != '\r') {
                builderA.b(c2, "\ufffd");
            }
        }
        builderA.b('&', "&amp;");
        builderA.b('<', "&lt;");
        builderA.b('>', "&gt;");
        b = builderA.c();
        builderA.b('\'', "&apos;");
        builderA.b('\"', "&quot;");
        a = builderA.c();
        builderA.b('\t', "&#x9;");
        builderA.b('\n', "&#xA;");
        builderA.b('\r', "&#xD;");
        c = builderA.c();
    }

    private XmlEscapers() {
    }
}
