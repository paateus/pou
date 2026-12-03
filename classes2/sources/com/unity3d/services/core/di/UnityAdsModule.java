package com.unity3d.services.core.di;

import android.content.Context;
import com.unity3d.ads.core.data.datasource.AndroidByteStringDataSource;
import com.unity3d.ads.core.data.datasource.ByteStringDataSource;
import com.unity3d.ads.core.data.model.ByteStringSerializer;
import com.unity3d.ads.core.data.model.WebViewConfigurationStoreSerializer;
import com.unity3d.ads.core.data.repository.DiagnosticEventRepository;
import com.unity3d.ads.core.extensions.ContextExtensionsKt;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.device.Storage;
import com.unity3d.services.core.device.StorageManager;
import com.unity3d.services.core.di.UnityAdsModule;
import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.domain.SDKDispatchers;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.JsonStorage;
import com.unity3d.services.core.properties.ClientProperties;
import defpackage.at2;
import defpackage.b21;
import defpackage.c70;
import defpackage.h20;
import defpackage.i20;
import defpackage.j03;
import defpackage.k21;
import defpackage.lm0;
import defpackage.m20;
import defpackage.nm0;
import defpackage.o20;
import defpackage.p20;
import defpackage.sv;
import gatewayprotocol.v1.AdOperationsConfigurationKt;
import gatewayprotocol.v1.DiagnosticEventsConfigurationKt;
import gatewayprotocol.v1.FeatureFlagsKt;
import gatewayprotocol.v1.NativeConfigurationKt;
import gatewayprotocol.v1.NativeConfigurationOuterClass;
import gatewayprotocol.v1.RequestPolicyKt;
import gatewayprotocol.v1.RequestRetryPolicyKt;
import gatewayprotocol.v1.RequestTimeoutPolicyKt;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class UnityAdsModule {
    public static File a(Context context) {
        return ContextExtensionsKt.unityAdsDataStoreFile(context, ServiceProvider.DATA_STORE_GL_INFO);
    }

    public static j03 b(DiagnosticEventRepository diagnosticEventRepository, Throwable th) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            diagnosticEventRepository.flush();
        } catch (Throwable th2) {
            DeviceLog.error("Failed to flush diagnostic events", th2);
        }
        return j03.a;
    }

    public static File c(Context context, String str) {
        return ContextExtensionsKt.unityAdsDataStoreFile(context, str);
    }

    public static File d(Context context) {
        return ContextExtensionsKt.unityAdsDataStoreFile(context, ServiceProvider.DATA_STORE_WEBVIEW_CONFIG);
    }

    private final NativeConfigurationOuterClass.AdOperationsConfiguration getDefaultAdOperations() {
        AdOperationsConfigurationKt.Dsl.Companion companion = AdOperationsConfigurationKt.Dsl.Companion;
        NativeConfigurationOuterClass.AdOperationsConfiguration.Builder builderNewBuilder = NativeConfigurationOuterClass.AdOperationsConfiguration.newBuilder();
        builderNewBuilder.getClass();
        AdOperationsConfigurationKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setLoadTimeoutMs(30000);
        dsl_create.setShowTimeoutMs(UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS);
        dsl_create.setGetTokenTimeoutMs(UnityAdsConstants.AdOperations.GET_TOKEN_TIMEOUT_MS);
        return dsl_create._build();
    }

    private final NativeConfigurationOuterClass.RequestPolicy getDefaultRequestPolicy() {
        RequestPolicyKt.Dsl.Companion companion = RequestPolicyKt.Dsl.Companion;
        NativeConfigurationOuterClass.RequestPolicy.Builder builderNewBuilder = NativeConfigurationOuterClass.RequestPolicy.newBuilder();
        builderNewBuilder.getClass();
        RequestPolicyKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setRetryPolicy(getDefaultRequestRetryPolicy());
        dsl_create.setTimeoutPolicy(getDefaultRequestTimeoutPolicy());
        return dsl_create._build();
    }

    private final NativeConfigurationOuterClass.RequestRetryPolicy getDefaultRequestRetryPolicy() {
        RequestRetryPolicyKt.Dsl.Companion companion = RequestRetryPolicyKt.Dsl.Companion;
        NativeConfigurationOuterClass.RequestRetryPolicy.Builder builderNewBuilder = NativeConfigurationOuterClass.RequestRetryPolicy.newBuilder();
        builderNewBuilder.getClass();
        RequestRetryPolicyKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setMaxDuration(UnityAdsConstants.RequestPolicy.RETRY_MAX_DURATION);
        dsl_create.setRetryWaitBase(500);
        dsl_create.setRetryJitterPct(0.1f);
        dsl_create.setShouldStoreLocally(false);
        dsl_create.setRetryMaxInterval(UnityAdsConstants.RequestPolicy.RETRY_MAX_INTERVAL);
        dsl_create.setRetryScalingFactor(2.0f);
        return dsl_create._build();
    }

    private final NativeConfigurationOuterClass.RequestTimeoutPolicy getDefaultRequestTimeoutPolicy() {
        RequestTimeoutPolicyKt.Dsl.Companion companion = RequestTimeoutPolicyKt.Dsl.Companion;
        NativeConfigurationOuterClass.RequestTimeoutPolicy.Builder builderNewBuilder = NativeConfigurationOuterClass.RequestTimeoutPolicy.newBuilder();
        builderNewBuilder.getClass();
        RequestTimeoutPolicyKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setConnectTimeoutMs(30000);
        dsl_create.setReadTimeoutMs(30000);
        dsl_create.setWriteTimeoutMs(30000);
        dsl_create.setOverallTimeoutMs(30000);
        return dsl_create._build();
    }

    private final ByteStringDataSource provideByteStringDataSource(n40 n40Var) {
        return new AndroidByteStringDataSource(n40Var);
    }

    private final n40 provideByteStringDataStore(final Context context, h20 h20Var, final String str) {
        return o40.b(o40.a, new ByteStringSerializer(), (r22) null, (List) null, p20.a(h20Var.plus(at2.b(null, 1, null))), new lm0() { // from class: v03
            @Override // defpackage.lm0
            public final Object invoke() {
                return UnityAdsModule.c(context, str);
            }
        }, 4, (Object) null);
    }

    private final JsonStorage provideJsonStorage(StorageManager.StorageType storageType) {
        if (!StorageManager.init(ClientProperties.getApplicationContext())) {
            t72.a("StorageManager failed to initialize");
            return null;
        }
        Storage storage = StorageManager.getStorage(storageType);
        storage.getClass();
        return storage;
    }

    public final Context androidContext() {
        Context applicationContext = ClientProperties.getApplicationContext();
        applicationContext.getClass();
        return applicationContext;
    }

    public final ByteStringDataSource auidDataStore(n40 n40Var) {
        n40Var.getClass();
        return provideByteStringDataSource(n40Var);
    }

    public final o20 coherenceCoroutineScope(ISDKDispatchers iSDKDispatchers, i20 i20Var, b21 b21Var) {
        iSDKDispatchers.getClass();
        i20Var.getClass();
        b21Var.getClass();
        return p20.a(b21Var.plus(iSDKDispatchers.getIo()).plus(new m20(ServiceProvider.NAMED_COHERENCE_SCOPE)).plus(i20Var));
    }

    public final h20 defaultDispatcher() {
        return c70.a();
    }

    public final NativeConfigurationOuterClass.NativeConfiguration defaultNativeConfiguration() {
        NativeConfigurationKt.Dsl.Companion companion = NativeConfigurationKt.Dsl.Companion;
        NativeConfigurationOuterClass.NativeConfiguration.Builder builderNewBuilder = NativeConfigurationOuterClass.NativeConfiguration.newBuilder();
        builderNewBuilder.getClass();
        NativeConfigurationKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setAdOperations(getDefaultAdOperations());
        dsl_create.setInitPolicy(getDefaultRequestPolicy());
        dsl_create.setAdPolicy(getDefaultRequestPolicy());
        dsl_create.setOtherPolicy(getDefaultRequestPolicy());
        dsl_create.setOperativeEventPolicy(getDefaultRequestPolicy());
        DiagnosticEventsConfigurationKt.Dsl.Companion companion2 = DiagnosticEventsConfigurationKt.Dsl.Companion;
        NativeConfigurationOuterClass.DiagnosticEventsConfiguration.Builder builderNewBuilder2 = NativeConfigurationOuterClass.DiagnosticEventsConfiguration.newBuilder();
        builderNewBuilder2.getClass();
        DiagnosticEventsConfigurationKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
        dsl_create2.setEnabled(true);
        dsl_create2.setMaxBatchSize(10);
        dsl_create2.setMaxBatchIntervalMs(30000);
        dsl_create2.setTtmEnabled(false);
        dsl_create.setDiagnosticEvents(dsl_create2._build());
        FeatureFlagsKt.Dsl.Companion companion3 = FeatureFlagsKt.Dsl.Companion;
        NativeConfigurationOuterClass.FeatureFlags.Builder builderNewBuilder3 = NativeConfigurationOuterClass.FeatureFlags.newBuilder();
        builderNewBuilder3.getClass();
        FeatureFlagsKt.Dsl dsl_create3 = companion3._create(builderNewBuilder3);
        dsl_create3.setBoldSdkNextSessionEnabled(true);
        dsl_create.setFeatureFlags(dsl_create3._build());
        dsl_create.setMaxExtrasSizeKb(4);
        return dsl_create._build();
    }

    public final ByteStringDataSource gatewayCacheDataStore(n40 n40Var) {
        n40Var.getClass();
        return provideByteStringDataSource(n40Var);
    }

    public final n40 gatewayDataStore(Context context, h20 h20Var) {
        context.getClass();
        h20Var.getClass();
        return provideByteStringDataStore(context, h20Var, ServiceProvider.DATA_STORE_GATEWAY_CACHE);
    }

    public final o20 getTokenCoroutineScope(ISDKDispatchers iSDKDispatchers, i20 i20Var, b21 b21Var) {
        iSDKDispatchers.getClass();
        i20Var.getClass();
        b21Var.getClass();
        return p20.a(b21Var.plus(iSDKDispatchers.getDefault()).plus(new m20(ServiceProvider.NAMED_GET_TOKEN_SCOPE)).plus(i20Var));
    }

    public final n40 glInfoDataStore(final Context context, h20 h20Var, l40 l40Var) {
        context.getClass();
        h20Var.getClass();
        l40Var.getClass();
        return o40.b(o40.a, new ByteStringSerializer(), (r22) null, sv.e(l40Var), p20.a(h20Var.plus(at2.b(null, 1, null))), new lm0() { // from class: u03
            @Override // defpackage.lm0
            public final Object invoke() {
                return UnityAdsModule.a(context);
            }
        }, 2, (Object) null);
    }

    public final n40 iapTransactionDataStore(Context context, h20 h20Var) {
        context.getClass();
        h20Var.getClass();
        return provideByteStringDataStore(context, h20Var, ServiceProvider.DATA_STORE_IAP_TRANSACTION);
    }

    public final ByteStringDataSource idfiDataStore(n40 n40Var) {
        n40Var.getClass();
        return provideByteStringDataSource(n40Var);
    }

    public final o20 ilrdCoroutineScope(ISDKDispatchers iSDKDispatchers, i20 i20Var, b21 b21Var) {
        iSDKDispatchers.getClass();
        i20Var.getClass();
        b21Var.getClass();
        return p20.a(b21Var.plus(iSDKDispatchers.getDefault()).plus(new m20(ServiceProvider.NAMED_ILRD_SCOPE)).plus(i20Var));
    }

    public final o20 initCoroutineScope(ISDKDispatchers iSDKDispatchers, i20 i20Var, b21 b21Var) {
        iSDKDispatchers.getClass();
        i20Var.getClass();
        b21Var.getClass();
        return p20.a(b21Var.plus(iSDKDispatchers.getDefault()).plus(new m20(ServiceProvider.NAMED_INIT_SCOPE)).plus(i20Var));
    }

    public final h20 ioDispatcher() {
        return c70.b();
    }

    public final o20 lifecycleCoroutineScope(ISDKDispatchers iSDKDispatchers, i20 i20Var, b21 b21Var) {
        iSDKDispatchers.getClass();
        i20Var.getClass();
        b21Var.getClass();
        return p20.a(b21Var.plus(iSDKDispatchers.getDefault()).plus(new m20(ServiceProvider.NAMED_LIFECYCLE_SCOPE)).plus(i20Var));
    }

    public final o20 loadCoroutineScope(ISDKDispatchers iSDKDispatchers, i20 i20Var, b21 b21Var) {
        iSDKDispatchers.getClass();
        i20Var.getClass();
        b21Var.getClass();
        return p20.a(b21Var.plus(iSDKDispatchers.getDefault()).plus(new m20(ServiceProvider.NAMED_LOAD_SCOPE)).plus(i20Var));
    }

    public final h20 mainDispatcher() {
        return c70.c();
    }

    public final JsonStorage memoryJsonStorage() {
        return provideJsonStorage(StorageManager.StorageType.MEMORY);
    }

    public final n40 nativeConfigurationDataStore(Context context, h20 h20Var) {
        context.getClass();
        h20Var.getClass();
        return provideByteStringDataStore(context, h20Var, ServiceProvider.DATA_STORE_NATIVE_CONFIG);
    }

    public final o20 offerwallSignalsCoroutineScope(ISDKDispatchers iSDKDispatchers, i20 i20Var, b21 b21Var) {
        iSDKDispatchers.getClass();
        i20Var.getClass();
        b21Var.getClass();
        return p20.a(b21Var.plus(iSDKDispatchers.getDefault()).plus(new m20(ServiceProvider.NAMED_OFFERWALL_SCOPE)).plus(i20Var));
    }

    public final o20 omidCoroutineScope(ISDKDispatchers iSDKDispatchers, i20 i20Var, b21 b21Var) {
        iSDKDispatchers.getClass();
        i20Var.getClass();
        b21Var.getClass();
        return p20.a(b21Var.plus(iSDKDispatchers.getDefault()).plus(new m20(ServiceProvider.NAMED_OMID_SCOPE)).plus(i20Var));
    }

    public final n40 privacyDataStore(Context context, h20 h20Var) {
        context.getClass();
        h20Var.getClass();
        return provideByteStringDataStore(context, h20Var, ServiceProvider.DATA_STORE_PRIVACY);
    }

    public final n40 privacyFsmDataStore(Context context, h20 h20Var) {
        context.getClass();
        h20Var.getClass();
        return provideByteStringDataStore(context, h20Var, ServiceProvider.DATA_STORE_PRIVACY_FSM);
    }

    public final JsonStorage privateJsonStorage() {
        return provideJsonStorage(StorageManager.StorageType.PRIVATE);
    }

    public final b21 publicApiJob(final DiagnosticEventRepository diagnosticEventRepository) {
        diagnosticEventRepository.getClass();
        dx dxVarB = k21.b(null, 1, null);
        dxVarB.a0(new nm0() { // from class: w03
            @Override // defpackage.nm0
            public final Object invoke(Object obj) {
                return UnityAdsModule.b(diagnosticEventRepository, (Throwable) obj);
            }
        });
        return dxVarB;
    }

    public final JsonStorage publicJsonStorage() {
        return provideJsonStorage(StorageManager.StorageType.PUBLIC);
    }

    public final ISDKDispatchers sdkDispatchers() {
        return new SDKDispatchers();
    }

    public final o20 showCoroutineScope(ISDKDispatchers iSDKDispatchers, i20 i20Var, b21 b21Var) {
        iSDKDispatchers.getClass();
        i20Var.getClass();
        b21Var.getClass();
        return p20.a(b21Var.plus(iSDKDispatchers.getDefault()).plus(new m20(ServiceProvider.NAMED_SHOW_SCOPE)).plus(i20Var));
    }

    public final o20 transactionCoroutineScope(ISDKDispatchers iSDKDispatchers, i20 i20Var, b21 b21Var) {
        iSDKDispatchers.getClass();
        i20Var.getClass();
        b21Var.getClass();
        return p20.a(b21Var.plus(iSDKDispatchers.getDefault()).plus(new m20(ServiceProvider.NAMED_TRANSACTION_SCOPE)).plus(i20Var));
    }

    public final n40 webViewConfigurationDataStore(final Context context, h20 h20Var) {
        context.getClass();
        h20Var.getClass();
        return o40.b(o40.a, new WebViewConfigurationStoreSerializer(), (r22) null, (List) null, p20.a(h20Var.plus(at2.b(null, 1, null))), new lm0() { // from class: x03
            @Override // defpackage.lm0
            public final Object invoke() {
                return UnityAdsModule.d(context);
            }
        }, 4, (Object) null);
    }

    public final ByteStringDataSource iapTransactionDataStore(n40 n40Var) {
        n40Var.getClass();
        return provideByteStringDataSource(n40Var);
    }

    public final ByteStringDataSource nativeConfigurationDataStore(n40 n40Var) {
        n40Var.getClass();
        return provideByteStringDataSource(n40Var);
    }

    public final ByteStringDataSource privacyDataStore(n40 n40Var) {
        n40Var.getClass();
        return provideByteStringDataSource(n40Var);
    }

    public final ByteStringDataSource privacyFsmDataStore(n40 n40Var) {
        n40Var.getClass();
        return provideByteStringDataSource(n40Var);
    }

    public final ByteStringDataSource glInfoDataStore(n40 n40Var) {
        n40Var.getClass();
        return provideByteStringDataSource(n40Var);
    }
}
