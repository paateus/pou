package com.google.android.datatransport.runtime;

import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Transformer;
import com.google.android.datatransport.Transport;
import com.google.android.datatransport.TransportFactory;
import defpackage.u44;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class TransportFactoryImpl implements TransportFactory {
    public final Set a;
    public final TransportContext b;
    public final TransportInternal c;

    public TransportFactoryImpl(Set set, TransportContext transportContext, TransportInternal transportInternal) {
        this.a = set;
        this.b = transportContext;
        this.c = transportInternal;
    }

    @Override // com.google.android.datatransport.TransportFactory
    public Transport a(String str, Class cls, Encoding encoding, Transformer transformer) {
        if (this.a.contains(encoding)) {
            return new TransportImpl(this.b, str, encoding, transformer, this.c);
        }
        u44.a("%s is not supported byt this factory. Supported encodings are: %s.", new Object[]{encoding, this.a});
        return null;
    }
}
