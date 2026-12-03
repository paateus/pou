package com.google.crypto.tink.config;

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class GlobalTinkFlags {
    public static final TinkFlag a = new TinkFlagImpl(false);

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class TinkFlagImpl implements TinkFlag {
        public final AtomicBoolean a;

        public TinkFlagImpl(boolean z) {
            this.a = new AtomicBoolean(z);
        }

        @Override // com.google.crypto.tink.config.TinkFlag
        public boolean getValue() {
            return this.a.get();
        }
    }

    private GlobalTinkFlags() {
    }
}
