package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.CommonTokenNumberProvider;
import defpackage.i81;
import defpackage.lm0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class CommonTokenNumberProvider implements TokenNumberProvider {
    private final g81 number$delegate;

    public CommonTokenNumberProvider(final SessionRepository sessionRepository) {
        sessionRepository.getClass();
        this.number$delegate = i81.a(new lm0() { // from class: vw
            @Override // defpackage.lm0
            public final Object invoke() {
                return Integer.valueOf(CommonTokenNumberProvider.a(sessionRepository));
            }
        });
    }

    public static int a(SessionRepository sessionRepository) {
        return sessionRepository.getHeaderBiddingTokenCounter();
    }

    private final int getNumber() {
        return ((Number) this.number$delegate.getValue()).intValue();
    }

    @Override // com.unity3d.ads.core.domain.TokenNumberProvider
    public int invoke() {
        return getNumber();
    }
}
