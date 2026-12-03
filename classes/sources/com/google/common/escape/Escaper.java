package com.google.common.escape;

import com.google.common.base.Function;
import com.google.errorprone.annotations.DoNotMock;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@DoNotMock
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public abstract class Escaper {
    public final Function a = new Function() { // from class: oc0
        @Override // com.google.common.base.Function
        public final Object apply(Object obj) {
            return this.a.a((String) obj);
        }
    };

    public abstract String a(String str);
}
