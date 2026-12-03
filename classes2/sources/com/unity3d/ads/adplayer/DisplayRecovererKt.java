package com.unity3d.ads.adplayer;

import android.content.Context;
import com.unity3d.ads.adplayer.AndroidShowOptions;
import com.unity3d.ads.adplayer.DisplayRecoverer;
import com.unity3d.ads.adplayer.DisplayRecovererKt;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.repository.FocusRepository;
import com.unity3d.ads.core.data.repository.OrientationRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import defpackage.o20;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class DisplayRecovererKt {
    public static DisplayRecoverer a(SessionRepository sessionRepository, FocusRepository focusRepository, SendDiagnosticEvent sendDiagnosticEvent, Context context, OrientationRepository orientationRepository, String str, AdObject adObject, AndroidShowOptions androidShowOptions, o20 o20Var) {
        str.getClass();
        androidShowOptions.getClass();
        o20Var.getClass();
        if (!sessionRepository.getFeatureFlags().getRecoverFullscreenDisplayEnabled()) {
            return null;
        }
        DisplayRecoverer displayRecoverer = new DisplayRecoverer(str, adObject, sessionRepository, focusRepository, sendDiagnosticEvent, context, orientationRepository, androidShowOptions);
        displayRecoverer.start(o20Var);
        return displayRecoverer;
    }

    public static final DisplayRecovererFactory displayRecovererFactory(final SessionRepository sessionRepository, final FocusRepository focusRepository, final SendDiagnosticEvent sendDiagnosticEvent, final Context context, final OrientationRepository orientationRepository) {
        sessionRepository.getClass();
        focusRepository.getClass();
        sendDiagnosticEvent.getClass();
        context.getClass();
        orientationRepository.getClass();
        return new DisplayRecovererFactory() { // from class: f70
            @Override // com.unity3d.ads.adplayer.DisplayRecovererFactory
            public final DisplayRecoverer create(String str, AdObject adObject, AndroidShowOptions androidShowOptions, o20 o20Var) {
                return DisplayRecovererKt.a(sessionRepository, focusRepository, sendDiagnosticEvent, context, orientationRepository, str, adObject, androidShowOptions, o20Var);
            }
        };
    }
}
