package com.unity3d.ads.core.domain.attribution;

import android.adservices.AdServicesState;
import android.adservices.measurement.MeasurementManager;
import android.content.Context;
import android.net.Uri;
import android.os.OutcomeReceiver;
import android.view.InputEvent;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.WebViewContainer;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.core.domain.attribution.AndroidAttribution;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.services.core.device.Device;
import com.unity3d.services.core.domain.ISDKDispatchers;
import defpackage.a62;
import defpackage.b7;
import defpackage.bq2;
import defpackage.e7;
import defpackage.fd0;
import defpackage.fn;
import defpackage.i81;
import defpackage.l32;
import defpackage.lm0;
import defpackage.r10;
import defpackage.t40;
import defpackage.wz0;
import defpackage.xz0;
import defpackage.z6;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidAttribution {
    private final ISDKDispatchers dispatchers;
    private final g81 measurementManager$delegate;
    private final SessionRepository sessionRepository;

    public AndroidAttribution(final Context context, ISDKDispatchers iSDKDispatchers, SessionRepository sessionRepository) {
        context.getClass();
        iSDKDispatchers.getClass();
        sessionRepository.getClass();
        this.dispatchers = iSDKDispatchers;
        this.sessionRepository = sessionRepository;
        this.measurementManager$delegate = i81.a(new lm0() { // from class: f7
            @Override // defpackage.lm0
            public final Object invoke() {
                return AndroidAttribution.a(this.a, context);
            }
        });
    }

    public static MeasurementManager a(AndroidAttribution androidAttribution, Context context) {
        return androidAttribution.getMeasurementManager(context);
    }

    private final MeasurementManager getMeasurementManager(Context context) {
        if (Device.getApiLevel() >= 33 && sk3.a(1000000) >= 4) {
            return b7.a(context.getSystemService(e7.a()));
        }
        return null;
    }

    private final Uri getUri(String str, AdObject adObject) {
        Uri uri = Uri.parse(str);
        uri.getClass();
        Uri uriBuild = uri.buildUpon().appendQueryParameter("sessionToken", ProtobufExtensionsKt.toBase64$default(this.sessionRepository.getSessionToken(), false, 1, null)).appendQueryParameter(HandleInvocationsFromAdViewer.KEY_TRACKING_TOKEN, ProtobufExtensionsKt.toBase64$default(adObject.getTrackingToken(), false, 1, null)).build();
        uriBuild.getClass();
        return uriBuild;
    }

    public final Object isAvailable(r10 r10Var) throws Throwable {
        if (Device.getApiLevel() < 33) {
            return fn.a(false);
        }
        if (sk3.a(1000000) < 4) {
            return fn.a(false);
        }
        if (getMeasurementManager() == null) {
            return fn.a(false);
        }
        if (!AdServicesState.isAdServicesStateEnabled()) {
            return fn.a(false);
        }
        final a62 a62Var = new a62(wz0.c(r10Var));
        MeasurementManager measurementManager = getMeasurementManager();
        if (measurementManager != null) {
            measurementManager.getMeasurementApiStatus(fd0.a(this.dispatchers.getDefault()), z6.a(new OutcomeReceiver() { // from class: com.unity3d.ads.core.domain.attribution.AndroidAttribution$isAvailable$2$1
                public void onError(Exception exc) {
                    exc.getClass();
                    r10 r10Var2 = a62Var;
                    l32.a aVar = l32.b;
                    r10Var2.resumeWith(l32.b(Boolean.FALSE));
                }

                public void onResult(int i) {
                    r10 r10Var2 = a62Var;
                    l32.a aVar = l32.b;
                    r10Var2.resumeWith(l32.b(Boolean.valueOf(i == 1)));
                }

                public /* bridge */ /* synthetic */ void onResult(Object obj) {
                    onResult(((Number) obj).intValue());
                }
            }));
        } else {
            l32.a aVar = l32.b;
            a62Var.resumeWith(l32.b(fn.a(false)));
        }
        Object objA = a62Var.a();
        if (objA == xz0.f()) {
            t40.c(r10Var);
        }
        return objA;
    }

    public final Object registerClick(String str, AdObject adObject, r10 r10Var) throws Throwable {
        WebViewContainer webViewContainer;
        bq2 lastInputEvent;
        InputEvent inputEvent;
        if (getMeasurementManager() == null) {
            return fn.a(false);
        }
        AdPlayer adPlayer = adObject.getAdPlayer();
        if (adPlayer == null || (webViewContainer = adPlayer.getWebViewContainer()) == null || (lastInputEvent = webViewContainer.getLastInputEvent()) == null || (inputEvent = (InputEvent) lastInputEvent.getValue()) == null) {
            return fn.a(false);
        }
        final a62 a62Var = new a62(wz0.c(r10Var));
        MeasurementManager measurementManager = getMeasurementManager();
        if (measurementManager != null) {
            measurementManager.registerSource(getUri(str, adObject), inputEvent, fd0.a(this.dispatchers.getDefault()), z6.a(new OutcomeReceiver() { // from class: com.unity3d.ads.core.domain.attribution.AndroidAttribution$registerClick$2$1
                public void onError(Exception exc) {
                    exc.getClass();
                    r10 r10Var2 = a62Var;
                    l32.a aVar = l32.b;
                    r10Var2.resumeWith(l32.b(Boolean.FALSE));
                }

                public void onResult(Object obj) {
                    obj.getClass();
                    r10 r10Var2 = a62Var;
                    l32.a aVar = l32.b;
                    r10Var2.resumeWith(l32.b(Boolean.TRUE));
                }
            }));
        } else {
            l32.a aVar = l32.b;
            a62Var.resumeWith(l32.b(fn.a(false)));
        }
        Object objA = a62Var.a();
        if (objA == xz0.f()) {
            t40.c(r10Var);
        }
        return objA;
    }

    public final Object registerView(String str, AdObject adObject, r10 r10Var) throws Throwable {
        if (getMeasurementManager() == null) {
            return fn.a(false);
        }
        final a62 a62Var = new a62(wz0.c(r10Var));
        MeasurementManager measurementManager = getMeasurementManager();
        if (measurementManager != null) {
            measurementManager.registerSource(getUri(str, adObject), null, fd0.a(this.dispatchers.getDefault()), z6.a(new OutcomeReceiver() { // from class: com.unity3d.ads.core.domain.attribution.AndroidAttribution$registerView$2$1
                public void onError(Exception exc) {
                    exc.getClass();
                    r10 r10Var2 = a62Var;
                    l32.a aVar = l32.b;
                    r10Var2.resumeWith(l32.b(Boolean.FALSE));
                }

                public void onResult(Object obj) {
                    obj.getClass();
                    r10 r10Var2 = a62Var;
                    l32.a aVar = l32.b;
                    r10Var2.resumeWith(l32.b(Boolean.TRUE));
                }
            }));
        } else {
            l32.a aVar = l32.b;
            a62Var.resumeWith(l32.b(fn.a(false)));
        }
        Object objA = a62Var.a();
        if (objA == xz0.f()) {
            t40.c(r10Var);
        }
        return objA;
    }

    private final MeasurementManager getMeasurementManager() {
        return b7.a(this.measurementManager$delegate.getValue());
    }
}
