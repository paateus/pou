package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.configuration.MediationTraitsMetadataReader;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidShouldUseFastInit implements ShouldUseFastInit {
    private final MediationTraitsMetadataReader mediationTraitsMetadataReader;

    public AndroidShouldUseFastInit(MediationTraitsMetadataReader mediationTraitsMetadataReader) {
        mediationTraitsMetadataReader.getClass();
        this.mediationTraitsMetadataReader = mediationTraitsMetadataReader;
    }

    @Override // com.unity3d.ads.core.domain.ShouldUseFastInit
    public boolean invoke() {
        Boolean booleanTrait = this.mediationTraitsMetadataReader.getBooleanTrait(MediationTraitsMetadataReader.USE_FAST_INIT);
        if (booleanTrait != null) {
            return booleanTrait.booleanValue();
        }
        return false;
    }
}
