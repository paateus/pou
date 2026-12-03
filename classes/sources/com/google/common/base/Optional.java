package com.google.common.base;

import com.google.errorprone.annotations.DoNotMock;
import java.io.Serializable;
import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@DoNotMock
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public abstract class Optional<T> implements Serializable {
    private static final long serialVersionUID = 0;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.base.Optional$1, reason: invalid class name */
    class AnonymousClass1 implements Iterable<Object> {
        public final /* synthetic */ Iterable a;

        @Override // java.lang.Iterable
        public Iterator<Object> iterator() {
            return new AbstractIterator<Object>() { // from class: com.google.common.base.Optional.1.1
                public final Iterator c;

                {
                    this.c = (Iterator) Preconditions.r(AnonymousClass1.this.a.iterator());
                }

                @Override // com.google.common.base.AbstractIterator
                public Object b() {
                    while (this.c.hasNext()) {
                        Optional optional = (Optional) this.c.next();
                        if (optional.c()) {
                            return optional.b();
                        }
                    }
                    return c();
                }
            };
        }
    }

    public static Optional a() {
        return Absent.g();
    }

    public static Optional d(Object obj) {
        return new Present(Preconditions.r(obj));
    }

    public abstract Object b();

    public abstract boolean c();

    public abstract Object e(Object obj);

    public abstract Object f();
}
