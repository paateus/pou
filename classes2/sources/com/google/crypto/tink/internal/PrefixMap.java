package com.google.crypto.tink.internal;

import com.google.crypto.tink.util.Bytes;
import com.google.errorprone.annotations.Immutable;
import defpackage.av3;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@Immutable
/* loaded from: /content/classes2.dex */
public final class PrefixMap<P> {
    public static final Bytes b = Bytes.a(new byte[0]);
    public final Map a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class Builder<P> {
        public final Map a = new HashMap();

        public PrefixMap a() {
            return new PrefixMap(this.a);
        }

        public Builder b(Bytes bytes, Object obj) throws GeneralSecurityException {
            List list;
            if (bytes.c() != 0 && bytes.c() != 5) {
                av3.a("PrefixMap only supports 0 and 5 byte prefixes");
                return null;
            }
            if (this.a.containsKey(bytes)) {
                list = (List) this.a.get(bytes);
            } else {
                ArrayList arrayList = new ArrayList();
                this.a.put(bytes, arrayList);
                list = arrayList;
            }
            list.add(obj);
            return this;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class ConcatenatedIterator<P> implements Iterator<P> {
        public final Iterator a;
        public final Iterator b;

        public ConcatenatedIterator(Iterator it, Iterator it2) {
            this.a = it;
            this.b = it2;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext() || this.b.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return this.a.hasNext() ? this.a.next() : this.b.next();
        }
    }

    public PrefixMap(Map map) {
        this.a = map;
    }

    public Iterable a(byte[] bArr) {
        final List list = (List) this.a.get(b);
        final List list2 = bArr.length >= 5 ? (List) this.a.get(Bytes.b(bArr, 0, 5)) : null;
        return (list == null && list2 == null) ? new ArrayList() : list == null ? list2 : list2 == null ? list : new Iterable<P>() { // from class: com.google.crypto.tink.internal.PrefixMap.1
            @Override // java.lang.Iterable
            public Iterator iterator() {
                return new ConcatenatedIterator(list2.iterator(), list.iterator());
            }
        };
    }
}
