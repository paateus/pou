package com.google.common.io;

import com.google.common.collect.Lists;
import java.io.InputStream;
import java.net.URL;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public final class Resources {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.google.common.io.Resources$1, reason: invalid class name */
    class AnonymousClass1 implements LineProcessor<List<String>> {
        public final List a = Lists.h();
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class UrlByteSource extends ByteSource {
        public final URL a;

        @Override // com.google.common.io.ByteSource
        public InputStream a() {
            return this.a.openStream();
        }

        public String toString() {
            return "Resources.asByteSource(" + this.a + ")";
        }
    }

    private Resources() {
    }
}
