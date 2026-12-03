package com.unity3d.ads.core.log;

import android.util.Log;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.CreateFile;
import defpackage.d50;
import defpackage.lm0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class UnityLogger implements Logger {
    public static final Companion Companion = new Companion(null);
    private static final String LOG_TAG = "UnityAds";
    private LogLevelInternal _fileLogLevel;
    private LogLevelInternal _userLogLevel;
    private final SessionRepository sessionRepository;

    public UnityLogger(SessionRepository sessionRepository, CreateFile createFile) {
        sessionRepository.getClass();
        createFile.getClass();
        this.sessionRepository = sessionRepository;
        this._userLogLevel = LogLevelInternal.INFO;
        try {
            if (createFile.invoke("/data/local/tmp/UnityAdsForceDebugMode").exists()) {
                this._fileLogLevel = LogLevelInternal.TRACE;
                debug("Unity logger initialized in TRACE mode");
            }
        } catch (Throwable unused) {
            Log.w(LOG_TAG, "An issue occurred reading: /data/local/tmp/UnityAdsForceDebugMode");
        }
    }

    private final boolean canLog(int i) {
        return i >= getLogLevel().toAndroidLogLevel();
    }

    @Override // com.unity3d.ads.core.log.Logger
    public void debug(lm0 lm0Var) {
        lm0Var.getClass();
        if (canLog(3)) {
            debug((String) lm0Var.invoke());
        }
    }

    @Override // com.unity3d.ads.core.log.Logger
    public void error(String str, Throwable th) {
        str.getClass();
        if (canLog(6)) {
            Log.e(LOG_TAG, str, th);
        }
    }

    @Override // com.unity3d.ads.core.log.Logger
    public LogLevelInternal getLogLevel() {
        if (this.sessionRepository.isNativeConfigReady() && this.sessionRepository.getNativeConfiguration().getDebugSettings().getEnableTracing()) {
            return LogLevelInternal.TRACE;
        }
        LogLevelInternal logLevelInternal = this._fileLogLevel;
        return logLevelInternal == null ? this._userLogLevel : logLevelInternal;
    }

    @Override // com.unity3d.ads.core.log.Logger
    public void info(String str) {
        str.getClass();
        if (canLog(4)) {
            Log.i(LOG_TAG, str);
        }
    }

    @Override // com.unity3d.ads.core.log.Logger
    public void setLogLevel(LogLevelInternal logLevelInternal) {
        logLevelInternal.getClass();
        this._userLogLevel = logLevelInternal;
    }

    @Override // com.unity3d.ads.core.log.Logger
    public void trace(lm0 lm0Var) {
        lm0Var.getClass();
        if (canLog(2)) {
            Log.v(LOG_TAG, (String) lm0Var.invoke());
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(d50 d50Var) {
            this();
        }

        private Companion() {
        }
    }

    @Override // com.unity3d.ads.core.log.Logger
    public void debug(String str) {
        str.getClass();
        if (canLog(3)) {
            Log.d(LOG_TAG, str);
        }
    }

    @Override // com.unity3d.ads.core.log.Logger
    public void trace(String str, Throwable th) {
        str.getClass();
        if (canLog(2)) {
            Log.v(LOG_TAG, str, th);
        }
    }
}
