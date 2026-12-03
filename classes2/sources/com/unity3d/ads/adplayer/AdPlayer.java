package com.unity3d.ads.adplayer;

import com.unity3d.services.ads.offerwall.OfferwallEvent;
import defpackage.hk2;
import defpackage.j03;
import defpackage.kg1;
import defpackage.mh0;
import defpackage.o20;
import defpackage.p20;
import defpackage.r10;
import defpackage.wk1;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public interface AdPlayer {
    public static final String AD_REFRESH_EVENT = "AD_REFRESH";
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int OFFERWALL_EVENT_QUEUE_SIZE = 5;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public static final String AD_REFRESH_EVENT = "AD_REFRESH";
        public static final int OFFERWALL_EVENT_QUEUE_SIZE = 5;
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final kg1 broadcastEventChannel = hk2.b(0, 0, null, 7, null);

        private Companion() {
        }

        public final kg1 getBroadcastEventChannel() {
            return broadcastEventChannel;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class DefaultImpls {
        public static Object destroy(AdPlayer adPlayer, r10 r10Var) {
            p20.d(adPlayer.getScope(), null, 1, null);
            return j03.a;
        }

        public static void show(AdPlayer adPlayer, ShowOptions showOptions) {
            showOptions.getClass();
            throw new wk1(null, 1, null);
        }
    }

    Object destroy(r10 r10Var);

    void dispatchShowCompleted();

    mh0 getOnLoadEvent();

    mh0 getOnOfferwallEvent();

    mh0 getOnShowEvent();

    o20 getScope();

    WebViewContainer getWebViewContainer();

    Object onAllowedPiiChange(byte[] bArr, r10 r10Var);

    Object onBroadcastEvent(String str, r10 r10Var);

    Object requestShow(Map<String, ? extends Object> map, r10 r10Var);

    Object sendActivityDestroyed(r10 r10Var);

    Object sendFocusChange(boolean z, r10 r10Var);

    Object sendMuteChange(boolean z, r10 r10Var);

    Object sendOfferwallEvent(OfferwallEvent offerwallEvent, r10 r10Var);

    Object sendPrivacyFsmChange(byte[] bArr, r10 r10Var);

    Object sendUserConsentChange(byte[] bArr, r10 r10Var);

    Object sendVisibilityChange(boolean z, r10 r10Var);

    Object sendVolumeChange(double d, r10 r10Var);

    void show(ShowOptions showOptions);
}
