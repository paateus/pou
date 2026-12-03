package com.unity3d.ads.core.data.datasource;

import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.unity3d.ads.core.data.datasource.AndroidAdQualityVersionDataSource;
import com.unity3d.ads.core.log.Logger;
import defpackage.es2;
import defpackage.i81;
import defpackage.lm0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidAdQualityVersionDataSource implements AdQualityVersionDataSource {
    private final g81 cachedVersion$delegate;
    private final Logger logger;

    public AndroidAdQualityVersionDataSource(Logger logger) {
        logger.getClass();
        this.logger = logger;
        this.cachedVersion$delegate = i81.a(new lm0() { // from class: w6
            @Override // defpackage.lm0
            public final Object invoke() {
                return AndroidAdQualityVersionDataSource.cachedVersion_delegate$lambda$4(this.a);
            }
        });
    }

    public static String a(NoClassDefFoundError noClassDefFoundError) {
        return "Ad Quality SDK not available: " + noClassDefFoundError.getMessage();
    }

    public static String b(ClassNotFoundException classNotFoundException) {
        return "Ad Quality SDK not available: " + classNotFoundException.getMessage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String cachedVersion_delegate$lambda$4(AndroidAdQualityVersionDataSource androidAdQualityVersionDataSource) {
        try {
            String sDKVersion = IronSourceAdQuality.getSDKVersion();
            if (sDKVersion == null) {
                return null;
            }
            if (es2.f0(sDKVersion)) {
                return null;
            }
            return sDKVersion;
        } catch (ClassNotFoundException e) {
            androidAdQualityVersionDataSource.logger.debug(new lm0() { // from class: u6
                @Override // defpackage.lm0
                public final Object invoke() {
                    return AndroidAdQualityVersionDataSource.b(e);
                }
            });
            return null;
        } catch (NoClassDefFoundError e2) {
            androidAdQualityVersionDataSource.logger.debug(new lm0() { // from class: t6
                @Override // defpackage.lm0
                public final Object invoke() {
                    return AndroidAdQualityVersionDataSource.a(e2);
                }
            });
            return null;
        } catch (NoSuchMethodError e3) {
            androidAdQualityVersionDataSource.logger.debug(new lm0() { // from class: v6
                @Override // defpackage.lm0
                public final Object invoke() {
                    return AndroidAdQualityVersionDataSource.d(e3);
                }
            });
            return null;
        } catch (Throwable th) {
            androidAdQualityVersionDataSource.logger.error("Failed to get Ad Quality version", th);
            return null;
        }
    }

    public static String d(NoSuchMethodError noSuchMethodError) {
        return "Ad Quality SDK not available: " + noSuchMethodError.getMessage();
    }

    private final String getCachedVersion() {
        return (String) this.cachedVersion$delegate.getValue();
    }

    @Override // com.unity3d.ads.core.data.datasource.AdQualityVersionDataSource
    public String invoke() {
        return getCachedVersion();
    }
}
