package com.vungle.ads.internal.util;

import defpackage.vz0;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class x extends ObjectInputStream {
    public final List a;

    public x(InputStream inputStream, List list) {
        super(inputStream);
        this.a = list;
    }

    @Override // java.io.ObjectInputStream
    public final Class resolveClass(ObjectStreamClass objectStreamClass) throws ClassNotFoundException, IOException {
        objectStreamClass.getClass();
        Class<?> clsResolveClass = super.resolveClass(objectStreamClass);
        if (this.a == null || Number.class.isAssignableFrom(clsResolveClass) || vz0.a(String.class, clsResolveClass) || vz0.a(Boolean.class, clsResolveClass) || clsResolveClass.isArray() || this.a.contains(clsResolveClass)) {
            clsResolveClass.getClass();
            return clsResolveClass;
        }
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Deserialization is not allowed for ");
        sbA.append(objectStreamClass.getName());
        throw new IOException(sbA.toString());
    }
}
