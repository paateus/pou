package com.unity3d.ads.core.domain;

import com.google.protobuf.ByteString;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.coherence.CoherenceLibraryManager;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidGetUniversalRequestCommonAttributes implements GetUniversalRequestCommonAttributes {
    private final CoherenceLibraryManager coherenceLibraryManager;
    private final SessionRepository sessionRepository;

    public AndroidGetUniversalRequestCommonAttributes(SessionRepository sessionRepository, CoherenceLibraryManager coherenceLibraryManager) {
        sessionRepository.getClass();
        coherenceLibraryManager.getClass();
        this.sessionRepository = sessionRepository;
        this.coherenceLibraryManager = coherenceLibraryManager;
    }

    @Override // com.unity3d.ads.core.domain.GetUniversalRequestCommonAttributes
    public ByteString invoke(boolean z) {
        if (!this.sessionRepository.getNativeConfiguration().getFeatureFlags().getEnableDataLibraryRequestAttributes()) {
            return null;
        }
        byte[] commonAttributes = this.coherenceLibraryManager.getCommonAttributes(!z ? 1 : 0);
        if (commonAttributes != null) {
            return ByteString.copyFrom(commonAttributes);
        }
        return null;
    }
}
