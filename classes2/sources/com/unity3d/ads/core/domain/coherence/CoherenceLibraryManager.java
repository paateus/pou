package com.unity3d.ads.core.domain.coherence;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public interface CoherenceLibraryManager {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int EVENT_ID_DEFAULT = 1;
    public static final int EVENT_ID_INITIALIZATION = 0;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int EVENT_ID_DEFAULT = 1;
        public static final int EVENT_ID_INITIALIZATION = 0;

        private Companion() {
        }
    }

    byte[] executeWasmData();

    byte[] getCommonAttributes(int i);

    void initialize(byte[] bArr);
}
