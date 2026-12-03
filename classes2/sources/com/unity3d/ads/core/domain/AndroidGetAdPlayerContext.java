package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.services.core.properties.SdkProperties;
import defpackage.d50;
import defpackage.dc1;
import defpackage.xx2;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidGetAdPlayerContext {
    public static final Companion Companion = new Companion(null);
    public static final String KEY_GAME_ID = "gameId";
    private final DeviceInfoRepository deviceInfoRepository;
    private final SessionRepository sessionRepository;

    public AndroidGetAdPlayerContext(DeviceInfoRepository deviceInfoRepository, SessionRepository sessionRepository) {
        deviceInfoRepository.getClass();
        sessionRepository.getClass();
        this.deviceInfoRepository = deviceInfoRepository;
        this.sessionRepository = sessionRepository;
    }

    public final Map<String, Object> invoke() {
        String gameId = this.sessionRepository.getGameId();
        if (gameId == null) {
            gameId = "";
        }
        return dc1.l(xx2.a("bundleId", this.deviceInfoRepository.getAppName()), xx2.a("bundleVersion", this.deviceInfoRepository.getBundleVersion()), xx2.a("webviewHash", "unknown"), xx2.a("sdkVersion", Integer.valueOf(SdkProperties.getVersionCode())), xx2.a("sdkVersionName", SdkProperties.getVersionName()), xx2.a("osVersion", this.deviceInfoRepository.getOsVersion()), xx2.a("systemLanguage", Locale.getDefault().toString()), xx2.a("deviceModel", this.deviceInfoRepository.getModel()), xx2.a("limitAdTracking", Boolean.valueOf(this.deviceInfoRepository.getLimitedTracking())), xx2.a("maxVolume", Double.valueOf(this.deviceInfoRepository.getMaxVolume())), xx2.a(KEY_GAME_ID, gameId));
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(d50 d50Var) {
            this();
        }

        private Companion() {
        }
    }
}
