package com.unity3d.services.core.di;

import android.content.Context;
import com.unity3d.ads.adplayer.AdPlayerScope;
import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import com.unity3d.ads.adplayer.DisplayRecovererFactory;
import com.unity3d.ads.adplayer.DisplayRecovererKt;
import com.unity3d.ads.adplayer.probe.AndroidWebViewProbe;
import com.unity3d.ads.adplayer.probe.WebViewProbe;
import com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool;
import com.unity3d.ads.adplayer.webviewpool.PoolEntry;
import com.unity3d.ads.adplayer.webviewpool.PooledWebViewContainerFactory;
import com.unity3d.ads.adplayer.webviewpool.WebViewPool;
import com.unity3d.ads.core.configuration.AndroidManifestIntPropertyReader;
import com.unity3d.ads.core.configuration.AndroidManifestStringPropertyReader;
import com.unity3d.ads.core.configuration.GameServerIdReader;
import com.unity3d.ads.core.configuration.MediationInitBlobMetadataReader;
import com.unity3d.ads.core.configuration.MediationTraitsMetadataReader;
import com.unity3d.ads.core.data.datasource.AdQualityVersionDataSource;
import com.unity3d.ads.core.data.datasource.AnalyticsDataSource;
import com.unity3d.ads.core.data.datasource.AndroidAdQualityVersionDataSource;
import com.unity3d.ads.core.data.datasource.AndroidAnalyticsDataSource;
import com.unity3d.ads.core.data.datasource.AndroidAppSetIdDataSource;
import com.unity3d.ads.core.data.datasource.AndroidCurrentActivityDataSource;
import com.unity3d.ads.core.data.datasource.AndroidDeveloperConsentDataSource;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.AndroidFIdDataSource;
import com.unity3d.ads.core.data.datasource.AndroidFIdExistenceDataSource;
import com.unity3d.ads.core.data.datasource.AndroidGoogleAppIdDataSource;
import com.unity3d.ads.core.data.datasource.AndroidInstallReferrerDataSource;
import com.unity3d.ads.core.data.datasource.AndroidLegacyConfigStoreDataSource;
import com.unity3d.ads.core.data.datasource.AndroidLegacyUserConsentDataSource;
import com.unity3d.ads.core.data.datasource.AndroidLifecycleDataSource;
import com.unity3d.ads.core.data.datasource.AndroidLocalCacheDataSource;
import com.unity3d.ads.core.data.datasource.AndroidMediationDataSource;
import com.unity3d.ads.core.data.datasource.AndroidModuleInitParamsDataSource;
import com.unity3d.ads.core.data.datasource.AndroidPrivacyDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.AndroidRemoteCacheDataSource;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.AndroidStoreDataSource;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import com.unity3d.ads.core.data.datasource.AndroidUnityBootConfigDataSource;
import com.unity3d.ads.core.data.datasource.AndroidUnityInfoDataSource;
import com.unity3d.ads.core.data.datasource.AppForegroundDurationObserver;
import com.unity3d.ads.core.data.datasource.ByteStringDataSource;
import com.unity3d.ads.core.data.datasource.CacheDataSource;
import com.unity3d.ads.core.data.datasource.CachedFIdDataSource;
import com.unity3d.ads.core.data.datasource.CurrentActivityDataSource;
import com.unity3d.ads.core.data.datasource.DeveloperConsentDataSource;
import com.unity3d.ads.core.data.datasource.DynamicDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.FIdDataSource;
import com.unity3d.ads.core.data.datasource.FIdExistenceDataSource;
import com.unity3d.ads.core.data.datasource.FetchGLInfoDataMigration;
import com.unity3d.ads.core.data.datasource.ForegroundDurationReader;
import com.unity3d.ads.core.data.datasource.GoogleAppIdDataSource;
import com.unity3d.ads.core.data.datasource.InstallReferrerDataSource;
import com.unity3d.ads.core.data.datasource.LegacyUserConsentDataSource;
import com.unity3d.ads.core.data.datasource.LifecycleDataSource;
import com.unity3d.ads.core.data.datasource.MaxAdRevenueListener;
import com.unity3d.ads.core.data.datasource.MediationDataSource;
import com.unity3d.ads.core.data.datasource.ModuleInitParamsDataSource;
import com.unity3d.ads.core.data.datasource.PrivacyDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.StoreDataSource;
import com.unity3d.ads.core.data.datasource.TcfDataSource;
import com.unity3d.ads.core.data.datasource.UnityBootConfigDataSource;
import com.unity3d.ads.core.data.datasource.UniversalRequestDataSource;
import com.unity3d.ads.core.data.datasource.UniversalRequestDataStoreProvider;
import com.unity3d.ads.core.data.datasource.WebviewConfigurationDataSource;
import com.unity3d.ads.core.data.manager.AndroidOfferwallManager;
import com.unity3d.ads.core.data.manager.AndroidOmidManager;
import com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager;
import com.unity3d.ads.core.data.manager.AndroidSDKPropertiesManager;
import com.unity3d.ads.core.data.manager.AndroidStorageManager;
import com.unity3d.ads.core.data.manager.OfferwallManager;
import com.unity3d.ads.core.data.manager.OmidManager;
import com.unity3d.ads.core.data.manager.OptimisticInitializationManager;
import com.unity3d.ads.core.data.manager.SDKPropertiesManager;
import com.unity3d.ads.core.data.manager.StorageManager;
import com.unity3d.ads.core.data.manager.TransactionEventManager;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.GatewayUrl;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.data.repository.AccelerometerRepository;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.AdRevenueRepository;
import com.unity3d.ads.core.data.repository.AndroidAdRepository;
import com.unity3d.ads.core.data.repository.AndroidAdRevenueRepository;
import com.unity3d.ads.core.data.repository.AndroidCacheRepository;
import com.unity3d.ads.core.data.repository.AndroidCampaignRepository;
import com.unity3d.ads.core.data.repository.AndroidDeveloperConsentRepository;
import com.unity3d.ads.core.data.repository.AndroidDeviceInfoRepository;
import com.unity3d.ads.core.data.repository.AndroidDiagnosticEventRepository;
import com.unity3d.ads.core.data.repository.AndroidLegacyUserConsentRepository;
import com.unity3d.ads.core.data.repository.AndroidMediationRepository;
import com.unity3d.ads.core.data.repository.AndroidOpenMeasurementRepository;
import com.unity3d.ads.core.data.repository.AndroidSessionRepository;
import com.unity3d.ads.core.data.repository.AndroidTcfRepository;
import com.unity3d.ads.core.data.repository.AndroidTransactionEventRepository;
import com.unity3d.ads.core.data.repository.CacheRepository;
import com.unity3d.ads.core.data.repository.CampaignRepository;
import com.unity3d.ads.core.data.repository.DeveloperConsentRepository;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.DiagnosticEventRepository;
import com.unity3d.ads.core.data.repository.FocusRepository;
import com.unity3d.ads.core.data.repository.LegacyUserConsentRepository;
import com.unity3d.ads.core.data.repository.MediationRepository;
import com.unity3d.ads.core.data.repository.OpenMeasurementRepository;
import com.unity3d.ads.core.data.repository.OperativeEventRepository;
import com.unity3d.ads.core.data.repository.OrientationRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.data.repository.TcfRepository;
import com.unity3d.ads.core.data.repository.TransactionEventRepository;
import com.unity3d.ads.core.domain.AdRefresh;
import com.unity3d.ads.core.domain.AndroidAdRefresh;
import com.unity3d.ads.core.domain.AndroidBuildHeaderBiddingToken;
import com.unity3d.ads.core.domain.AndroidCacheAssets;
import com.unity3d.ads.core.domain.AndroidCacheWebViewAssets;
import com.unity3d.ads.core.domain.AndroidDeliverModuleConfigs;
import com.unity3d.ads.core.domain.AndroidExecuteAdViewerRequest;
import com.unity3d.ads.core.domain.AndroidGenerateByteStringId;
import com.unity3d.ads.core.domain.AndroidGetAdDataRefreshRequest;
import com.unity3d.ads.core.domain.AndroidGetAdPlayerConfigRequest;
import com.unity3d.ads.core.domain.AndroidGetAdPlayerContext;
import com.unity3d.ads.core.domain.AndroidGetAdRequest;
import com.unity3d.ads.core.domain.AndroidGetAdRequestPolicy;
import com.unity3d.ads.core.domain.AndroidGetAdViewerRequest;
import com.unity3d.ads.core.domain.AndroidGetClientInfo;
import com.unity3d.ads.core.domain.AndroidGetInitModuleListeners;
import com.unity3d.ads.core.domain.AndroidGetInitializationCompletedRequest;
import com.unity3d.ads.core.domain.AndroidGetInitializationData;
import com.unity3d.ads.core.domain.AndroidGetInitializationRequest;
import com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload;
import com.unity3d.ads.core.domain.AndroidGetIsAdActivity;
import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import com.unity3d.ads.core.domain.AndroidGetLifecycleFlow;
import com.unity3d.ads.core.domain.AndroidGetLimitedSessionToken;
import com.unity3d.ads.core.domain.AndroidGetOpenGLRendererInfo;
import com.unity3d.ads.core.domain.AndroidGetSafeguardedInitializationPolicy;
import com.unity3d.ads.core.domain.AndroidGetSharedDataTimestamps;
import com.unity3d.ads.core.domain.AndroidGetUniversalRequestCommonAttributes;
import com.unity3d.ads.core.domain.AndroidGetUniversalRequestForPayLoad;
import com.unity3d.ads.core.domain.AndroidGetUniversalRequestSharedData;
import com.unity3d.ads.core.domain.AndroidGetWebViewContainerUseCase;
import com.unity3d.ads.core.domain.AndroidHandleFocusCounters;
import com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse;
import com.unity3d.ads.core.domain.AndroidHandleGatewayInitializationResponse;
import com.unity3d.ads.core.domain.AndroidHandleGatewayUniversalResponse;
import com.unity3d.ads.core.domain.AndroidHandleOpenUrl;
import com.unity3d.ads.core.domain.AndroidHttpClientProvider;
import com.unity3d.ads.core.domain.AndroidInitializeBoldSDK;
import com.unity3d.ads.core.domain.AndroidIntentCreation;
import com.unity3d.ads.core.domain.AndroidLoad;
import com.unity3d.ads.core.domain.AndroidRefresh;
import com.unity3d.ads.core.domain.AndroidRemoveUrlQuery;
import com.unity3d.ads.core.domain.AndroidScreenshotUploader;
import com.unity3d.ads.core.domain.AndroidSendAdViewerRequest;
import com.unity3d.ads.core.domain.AndroidSendDiagnosticEvent;
import com.unity3d.ads.core.domain.AndroidSendWebViewClientErrorDiagnostics;
import com.unity3d.ads.core.domain.AndroidShouldUseFastInit;
import com.unity3d.ads.core.domain.AndroidShouldUseLazyStaticDeviceInfo;
import com.unity3d.ads.core.domain.AndroidShow;
import com.unity3d.ads.core.domain.AndroidTestDataInfo;
import com.unity3d.ads.core.domain.AndroidTriggerInitializationCompletedRequest;
import com.unity3d.ads.core.domain.AndroidViewCapturer;
import com.unity3d.ads.core.domain.AndroidWarmNonInitSignals;
import com.unity3d.ads.core.domain.AwaitInitialization;
import com.unity3d.ads.core.domain.BuildHeaderBiddingToken;
import com.unity3d.ads.core.domain.CacheAssets;
import com.unity3d.ads.core.domain.CacheFile;
import com.unity3d.ads.core.domain.CacheWebViewAssets;
import com.unity3d.ads.core.domain.CheckForGameIdAndTestModeChanges;
import com.unity3d.ads.core.domain.CleanAssets;
import com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires;
import com.unity3d.ads.core.domain.CommonAwaitInitialization;
import com.unity3d.ads.core.domain.CommonCacheFile;
import com.unity3d.ads.core.domain.CommonCheckForGameIdAndTestModeChanges;
import com.unity3d.ads.core.domain.CommonCleanAssets;
import com.unity3d.ads.core.domain.CommonCreateFile;
import com.unity3d.ads.core.domain.CommonGetAdObject;
import com.unity3d.ads.core.domain.CommonGetAdPlayer;
import com.unity3d.ads.core.domain.CommonGetCacheDirectory;
import com.unity3d.ads.core.domain.CommonGetFileExtensionFromUrl;
import com.unity3d.ads.core.domain.CommonGetGameId;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import com.unity3d.ads.core.domain.CommonGetInitializationState;
import com.unity3d.ads.core.domain.CommonGetIsFileCache;
import com.unity3d.ads.core.domain.CommonGetWebViewBridgeUseCase;
import com.unity3d.ads.core.domain.CommonInitAwaitingGetHeaderBiddingToken;
import com.unity3d.ads.core.domain.CommonMediationInfoConverter;
import com.unity3d.ads.core.domain.CommonMediationProviderParser;
import com.unity3d.ads.core.domain.CommonSafeCallbackInvoke;
import com.unity3d.ads.core.domain.CommonSetGameId;
import com.unity3d.ads.core.domain.CommonSetInitializationState;
import com.unity3d.ads.core.domain.CommonShouldAllowInitialization;
import com.unity3d.ads.core.domain.CommonTokenNumberProvider;
import com.unity3d.ads.core.domain.CommonValidateGameId;
import com.unity3d.ads.core.domain.CreateFile;
import com.unity3d.ads.core.domain.DeliverModuleConfigs;
import com.unity3d.ads.core.domain.ExecuteAdViewerRequest;
import com.unity3d.ads.core.domain.GetAdDataRefreshRequest;
import com.unity3d.ads.core.domain.GetAdObject;
import com.unity3d.ads.core.domain.GetAdPlayer;
import com.unity3d.ads.core.domain.GetAdPlayerConfigRequest;
import com.unity3d.ads.core.domain.GetAdRequest;
import com.unity3d.ads.core.domain.GetAdViewerRequest;
import com.unity3d.ads.core.domain.GetAssetFileName;
import com.unity3d.ads.core.domain.GetAsyncHeaderBiddingToken;
import com.unity3d.ads.core.domain.GetByteStringId;
import com.unity3d.ads.core.domain.GetCacheDirectory;
import com.unity3d.ads.core.domain.GetCachedAsset;
import com.unity3d.ads.core.domain.GetClientInfo;
import com.unity3d.ads.core.domain.GetFileExtensionFromUrl;
import com.unity3d.ads.core.domain.GetGameId;
import com.unity3d.ads.core.domain.GetHeaderBiddingToken;
import com.unity3d.ads.core.domain.GetInitModuleListeners;
import com.unity3d.ads.core.domain.GetInitRequestPolicy;
import com.unity3d.ads.core.domain.GetInitializationCompletedRequest;
import com.unity3d.ads.core.domain.GetInitializationData;
import com.unity3d.ads.core.domain.GetInitializationRequest;
import com.unity3d.ads.core.domain.GetInitializationRequestPayload;
import com.unity3d.ads.core.domain.GetInitializationState;
import com.unity3d.ads.core.domain.GetIsFileCache;
import com.unity3d.ads.core.domain.GetIsModulesInitEnabled;
import com.unity3d.ads.core.domain.GetLatestWebViewConfiguration;
import com.unity3d.ads.core.domain.GetLimitedSessionToken;
import com.unity3d.ads.core.domain.GetOpenGLRendererInfo;
import com.unity3d.ads.core.domain.GetOperativeEventRequestPolicy;
import com.unity3d.ads.core.domain.GetOtherRequestPolicy;
import com.unity3d.ads.core.domain.GetPrivacyUpdateRequest;
import com.unity3d.ads.core.domain.GetRequestPolicy;
import com.unity3d.ads.core.domain.GetSafeguardedInitializationPolicy;
import com.unity3d.ads.core.domain.GetSharedDataTimestamps;
import com.unity3d.ads.core.domain.GetUniversalRequestCommonAttributes;
import com.unity3d.ads.core.domain.GetUniversalRequestForPayLoad;
import com.unity3d.ads.core.domain.GetUniversalRequestSharedData;
import com.unity3d.ads.core.domain.GetWebViewBridgeUseCase;
import com.unity3d.ads.core.domain.HandleDebugSettings;
import com.unity3d.ads.core.domain.HandleGatewayAdResponse;
import com.unity3d.ads.core.domain.HandleGatewayInitializationResponse;
import com.unity3d.ads.core.domain.HandleGatewayUniversalResponse;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.core.domain.HandleOpenUrl;
import com.unity3d.ads.core.domain.HttpClientProvider;
import com.unity3d.ads.core.domain.InitializeBoldSDK;
import com.unity3d.ads.core.domain.IntentCreation;
import com.unity3d.ads.core.domain.IsCronetFallbackAvailable;
import com.unity3d.ads.core.domain.LegacyLoadUseCase;
import com.unity3d.ads.core.domain.LegacyShowUseCase;
import com.unity3d.ads.core.domain.Load;
import com.unity3d.ads.core.domain.MediationInfoConverter;
import com.unity3d.ads.core.domain.MediationProviderParser;
import com.unity3d.ads.core.domain.Refresh;
import com.unity3d.ads.core.domain.RemoveUrlQuery;
import com.unity3d.ads.core.domain.SafeCallbackInvoke;
import com.unity3d.ads.core.domain.SendAdViewerRequest;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.domain.SendPrivacyUpdateRequest;
import com.unity3d.ads.core.domain.SendWebViewClientErrorDiagnostics;
import com.unity3d.ads.core.domain.SetGameId;
import com.unity3d.ads.core.domain.SetInitializationState;
import com.unity3d.ads.core.domain.ShouldAllowInitialization;
import com.unity3d.ads.core.domain.ShouldUseFastInit;
import com.unity3d.ads.core.domain.ShouldUseLazyStaticDeviceInfo;
import com.unity3d.ads.core.domain.Show;
import com.unity3d.ads.core.domain.TokenNumberProvider;
import com.unity3d.ads.core.domain.TriggerInitializationCompletedRequest;
import com.unity3d.ads.core.domain.TriggerInitializeListener;
import com.unity3d.ads.core.domain.ValidateExtrasSize;
import com.unity3d.ads.core.domain.ValidateGameId;
import com.unity3d.ads.core.domain.WarmNonInitSignals;
import com.unity3d.ads.core.domain.WebViewScreenCapture;
import com.unity3d.ads.core.domain.adload.AndroidWebViewLessLoadStrategy;
import com.unity3d.ads.core.domain.adload.DisabledPreShowStrategy;
import com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy;
import com.unity3d.ads.core.domain.adload.PoolAcquireAtShowStrategy;
import com.unity3d.ads.core.domain.adload.PoolPreloadOnLoadStrategy;
import com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy;
import com.unity3d.ads.core.domain.adload.WebViewLessLoadStrategy;
import com.unity3d.ads.core.domain.adquality.AndroidInitializeAdQuality;
import com.unity3d.ads.core.domain.adquality.AndroidUpdateAdQualitySessionToken;
import com.unity3d.ads.core.domain.adquality.InitializeAdQuality;
import com.unity3d.ads.core.domain.adquality.UpdateAdQualitySessionToken;
import com.unity3d.ads.core.domain.attribution.AndroidAttribution;
import com.unity3d.ads.core.domain.billing.CommonProductDetailsFetcher;
import com.unity3d.ads.core.domain.billing.IsBillingClientAvailable;
import com.unity3d.ads.core.domain.billing.ProductDetailsFetcher;
import com.unity3d.ads.core.domain.billing.ProductDetailsFetcherWithFallback;
import com.unity3d.ads.core.domain.capability.AndroidGatherQuickCapabilities;
import com.unity3d.ads.core.domain.capability.ClassPresenceCapabilitiesChecker;
import com.unity3d.ads.core.domain.capability.GatherQuickCapabilities;
import com.unity3d.ads.core.domain.capability.WorkManagerCapabilitiesChecker;
import com.unity3d.ads.core.domain.coherence.AndroidCoherenceLibraryManager;
import com.unity3d.ads.core.domain.coherence.CoherenceLibraryManager;
import com.unity3d.ads.core.domain.events.AdRevenueObserver;
import com.unity3d.ads.core.domain.events.AndroidGetAdRevenueEventData;
import com.unity3d.ads.core.domain.events.AndroidGetTransactionData;
import com.unity3d.ads.core.domain.events.AndroidHandleGatewayEventResponse;
import com.unity3d.ads.core.domain.events.CommonGetTransactionRequest;
import com.unity3d.ads.core.domain.events.CommonUniversalRequestTtlValidator;
import com.unity3d.ads.core.domain.events.DiagnosticEventObserver;
import com.unity3d.ads.core.domain.events.EventObservers;
import com.unity3d.ads.core.domain.events.GetAdRevenueEventData;
import com.unity3d.ads.core.domain.events.GetDiagnosticEventBatchRequest;
import com.unity3d.ads.core.domain.events.GetDiagnosticEventRequest;
import com.unity3d.ads.core.domain.events.GetOperativeEventApi;
import com.unity3d.ads.core.domain.events.GetOperativeEventRequest;
import com.unity3d.ads.core.domain.events.GetTransactionData;
import com.unity3d.ads.core.domain.events.GetTransactionRequest;
import com.unity3d.ads.core.domain.events.HandleAdRevenueEvent;
import com.unity3d.ads.core.domain.events.HandleGatewayEventResponse;
import com.unity3d.ads.core.domain.events.LifecycleEventObserver;
import com.unity3d.ads.core.domain.events.MaxAdRevenueCommunicatorProxyFactory;
import com.unity3d.ads.core.domain.events.MaxAdRevenueObserver;
import com.unity3d.ads.core.domain.events.OperativeEventObserver;
import com.unity3d.ads.core.domain.events.TransactionEventObserver;
import com.unity3d.ads.core.domain.events.UniversalRequestEventSender;
import com.unity3d.ads.core.domain.events.UniversalRequestTtlValidator;
import com.unity3d.ads.core.domain.offerwall.GetIsOfferwallAdReady;
import com.unity3d.ads.core.domain.offerwall.LoadOfferwallAd;
import com.unity3d.ads.core.domain.om.AndroidInitializeOMSDK;
import com.unity3d.ads.core.domain.om.AndroidOmFinishSession;
import com.unity3d.ads.core.domain.om.AndroidOmImpressionOccurred;
import com.unity3d.ads.core.domain.om.AndroidOmInteraction;
import com.unity3d.ads.core.domain.om.AndroidOmStartSession;
import com.unity3d.ads.core.domain.om.CommonGetOmData;
import com.unity3d.ads.core.domain.om.CommonIsOMActivated;
import com.unity3d.ads.core.domain.om.GetOmData;
import com.unity3d.ads.core.domain.om.InitializeOMSDK;
import com.unity3d.ads.core.domain.om.IsOMActivated;
import com.unity3d.ads.core.domain.om.OmFinishSession;
import com.unity3d.ads.core.domain.om.OmImpressionOccurred;
import com.unity3d.ads.core.domain.privacy.DeveloperConsentFlattenerRulesUseCase;
import com.unity3d.ads.core.domain.privacy.FlattenerRulesUseCase;
import com.unity3d.ads.core.domain.privacy.LegacyUserConsentFlattenerRulesUseCase;
import com.unity3d.ads.core.domain.work.BackgroundWorker;
import com.unity3d.ads.core.domain.work.DiagnosticEventRequestWorkModifier;
import com.unity3d.ads.core.domain.work.DownloadPriorityQueue;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.ads.core.log.UnityLogger;
import com.unity3d.ads.core.utils.CommonCoroutineTimer;
import com.unity3d.ads.core.utils.CoroutineTimer;
import com.unity3d.ads.gatewayclient.AndroidRequestUrlFactory;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.unity3d.ads.gatewayclient.GatewayClient;
import com.unity3d.ads.gatewayclient.RequestUrlFactory;
import com.unity3d.services.SDKErrorHandler;
import com.unity3d.services.ads.offerwall.OfferwallAdapterBridge;
import com.unity3d.services.core.device.VolumeChange;
import com.unity3d.services.core.device.VolumeChangeContentObserver;
import com.unity3d.services.core.di.ServiceProvider;
import com.unity3d.services.core.di.ServicesRegistry;
import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.fid.Constants;
import com.unity3d.services.core.misc.JsonStorage;
import com.unity3d.services.core.network.core.CronetEngineBuilderFactory;
import com.unity3d.services.core.network.core.HttpClient;
import com.unity3d.services.core.network.domain.CleanupDirectory;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.reflection.AppLovinCommunicatorBridge;
import com.unity3d.services.store.StoreMonitor;
import com.unity3d.services.store.core.GatewayStoreExceptionHandler;
import com.unity3d.services.store.core.StoreExceptionHandler;
import com.unity3d.services.store.gpbl.bridges.billingclient.BillingClientAdapter;
import com.unity3d.services.store.gpbl.bridges.billingclient.BillingClientAdapterFactory;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.a20;
import defpackage.ao;
import defpackage.at2;
import defpackage.b21;
import defpackage.g12;
import defpackage.h20;
import defpackage.i20;
import defpackage.i81;
import defpackage.j03;
import defpackage.lm0;
import defpackage.m20;
import defpackage.nm0;
import defpackage.o20;
import defpackage.p20;
import defpackage.tv;
import gatewayprotocol.v1.NativeConfigurationOuterClass;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ServiceProvider implements IServiceProvider {
    public static final String CDN_CREATIVES_HOST = "cdn-creatives-cf-prd.acquire.unity3dusercontent.com";
    public static final int CDN_CREATIVES_PORT = 443;
    public static final String DATA_STORE_GATEWAY_CACHE = "gateway_cache.pb";
    public static final String DATA_STORE_GL_INFO = "glinfo.pb";
    public static final String DATA_STORE_IAP_TRANSACTION = "iap_transaction.pb";
    public static final String DATA_STORE_NATIVE_CONFIG = "native_configuration.pb";
    public static final String DATA_STORE_PRIVACY = "privacy.pb";
    public static final String DATA_STORE_PRIVACY_FSM = "privacy_fsm.pb";
    public static final String DATA_STORE_UNIVERSAL_REQUEST = "universal_request.pb";
    public static final String DATA_STORE_WEBVIEW_CONFIG = "webview_config.pb";
    public static final String DEFAULT_DISPATCHER = "default_dispatcher";
    public static final int DEFAULT_WEBVIEW_POOL_SIZE = 2;
    public static final String DEV_CONSENT_PRIVACY_RULES = "dev_consent_privacy_rules";
    public static final String DIAGNOSTICS_EVENT_SENDER = "diagnostics";
    public static final String GATEWAY_HOST = "gateway.unityads.unity3d.com";
    public static final int GATEWAY_PORT = 443;
    public static final long HTTP_CACHE_DISK_SIZE = 20971520;
    public static final long HTTP_CLIENT_FETCH_TIMEOUT = 500;
    public static final ServiceProvider INSTANCE;
    public static final String IO_DISPATCHER = "io_dispatcher";
    public static final String LEGACY_PRIVACY_RULES = "legacy_privacy_rules";
    public static final String MAIN_DISPATCHER = "main_dispatcher";
    public static final String NAMED_AD_REQ = "ad_req";
    public static final String NAMED_COHERENCE_SCOPE = "coherence_scope";
    public static final String NAMED_DEVICE_INFO_SCOPE = "device_info_scope";
    public static final String NAMED_GET_TOKEN_SCOPE = "get_token_scope";
    public static final String NAMED_ILRD_SCOPE = "ilrd_scope";
    public static final String NAMED_INIT_REQ = "init_req";
    public static final String NAMED_INIT_SCOPE = "init_scope";
    public static final String NAMED_LIFECYCLE_SCOPE = "lifecycle_scope";
    public static final String NAMED_LOAD_SCOPE = "load_scope";
    public static final String NAMED_LOCAL = "local";
    public static final String NAMED_OFFERWALL_SCOPE = "offerwall_scope";
    public static final String NAMED_OMID_SCOPE = "omid_scope";
    public static final String NAMED_OPERATIVE_REQ = "op_event_req";
    public static final String NAMED_OPTIMISTIC_SCOPE = "optimistic_scope";
    public static final String NAMED_OTHER_REQ = "other_req";
    public static final String NAMED_PUBLIC_JOB = "public_job";
    public static final String NAMED_REMOTE = "remote";
    public static final String NAMED_SDK = "sdk";
    public static final String NAMED_SHOW_SCOPE = "show_scope";
    public static final String NAMED_TRANSACTION_SCOPE = "transaction_scope";
    public static final String OPERATIVE_EVENT_SENDER = "operative";
    public static final String PREF_GL_INFO = "glinfo";
    public static final String UNIVERSAL_EVENT_SENDER = "universal";
    private static final IServicesRegistry serviceRegistry;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NativeConfigurationOuterClass.PreShowWebViewStrategy.values().length];
            try {
                iArr[NativeConfigurationOuterClass.PreShowWebViewStrategy.PRE_SHOW_WEB_VIEW_STRATEGY_EAGER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NativeConfigurationOuterClass.PreShowWebViewStrategy.PRE_SHOW_WEB_VIEW_STRATEGY_POOL_ACQUIRE_AT_SHOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NativeConfigurationOuterClass.PreShowWebViewStrategy.PRE_SHOW_WEB_VIEW_STRATEGY_POOL_PRELOAD_ON_LOAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        ServiceProvider serviceProvider = new ServiceProvider();
        INSTANCE = serviceProvider;
        serviceRegistry = serviceProvider.initialize();
    }

    private ServiceProvider() {
    }

    public static ShouldUseFastInit A(ServicesRegistry servicesRegistry) {
        return new AndroidShouldUseFastInit((MediationTraitsMetadataReader) servicesRegistry.resolveService(new ServiceKey("", g12.b(MediationTraitsMetadataReader.class))));
    }

    public static CoroutineTimer A0(ServicesRegistry servicesRegistry) {
        return new CommonCoroutineTimer((h20) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, g12.b(h20.class))));
    }

    public static ByteStringDataSource A1(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.nativeConfigurationDataStore((n40) servicesRegistry.resolveService(new ServiceKey(DATA_STORE_NATIVE_CONFIG, g12.b(n40.class))));
    }

    public static o20 A2(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.getTokenCoroutineScope((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey("", g12.b(ISDKDispatchers.class))), (i20) servicesRegistry.resolveService(new ServiceKey(NAMED_SDK, g12.b(i20.class))), (b21) servicesRegistry.resolveService(new ServiceKey(NAMED_PUBLIC_JOB, g12.b(b21.class))));
    }

    public static o20 A3(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.loadCoroutineScope((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey("", g12.b(ISDKDispatchers.class))), (i20) servicesRegistry.resolveService(new ServiceKey(NAMED_SDK, g12.b(i20.class))), (b21) servicesRegistry.resolveService(new ServiceKey(NAMED_PUBLIC_JOB, g12.b(b21.class))));
    }

    public static VolumeChange B() {
        return new VolumeChangeContentObserver();
    }

    public static OmidManager B0() {
        return new AndroidOmidManager();
    }

    public static CacheRepository B1(ServicesRegistry servicesRegistry) {
        return new AndroidCacheRepository((h20) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, g12.b(h20.class))), (GetCacheDirectory) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetCacheDirectory.class))), (CacheDataSource) servicesRegistry.resolveService(new ServiceKey(NAMED_LOCAL, g12.b(CacheDataSource.class))), (CacheDataSource) servicesRegistry.resolveService(new ServiceKey(NAMED_REMOTE, g12.b(CacheDataSource.class))), (Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))), (CleanupDirectory) servicesRegistry.resolveService(new ServiceKey("", g12.b(CleanupDirectory.class))), (DownloadPriorityQueue) servicesRegistry.resolveService(new ServiceKey("", g12.b(DownloadPriorityQueue.class))), (CreateFile) servicesRegistry.resolveService(new ServiceKey("", g12.b(CreateFile.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))), (GetAssetFileName) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetAssetFileName.class))));
    }

    public static TransactionEventRepository B2() {
        return new AndroidTransactionEventRepository();
    }

    public static GatewayClient B3(ServicesRegistry servicesRegistry) {
        return new CommonGatewayClient((HttpClientProvider) servicesRegistry.resolveService(new ServiceKey("", g12.b(HttpClientProvider.class))), (HandleGatewayUniversalResponse) servicesRegistry.resolveService(new ServiceKey("", g12.b(HandleGatewayUniversalResponse.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))), (RequestUrlFactory) servicesRegistry.resolveService(new ServiceKey("", g12.b(RequestUrlFactory.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", g12.b(Logger.class))));
    }

    public static SendAdViewerRequest C(ServicesRegistry servicesRegistry) {
        return new AndroidSendAdViewerRequest((h20) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, g12.b(h20.class))), (GetAdViewerRequest) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetAdViewerRequest.class))), (GetRequestPolicy) servicesRegistry.resolveService(new ServiceKey(NAMED_AD_REQ, g12.b(GetRequestPolicy.class))), (GatewayClient) servicesRegistry.resolveService(new ServiceKey("", g12.b(GatewayClient.class))));
    }

    public static AndroidManifestStringPropertyReader C0(ServicesRegistry servicesRegistry) {
        return new AndroidManifestStringPropertyReader((Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))));
    }

    public static AdRevenueRepository C1() {
        return new AndroidAdRevenueRepository();
    }

    public static DisplayRecovererFactory C2(ServicesRegistry servicesRegistry) {
        return DisplayRecovererKt.displayRecovererFactory((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))), (FocusRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(FocusRepository.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))), (Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))), (OrientationRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(OrientationRepository.class))));
    }

    public static o20 C3(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.ilrdCoroutineScope((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey("", g12.b(ISDKDispatchers.class))), (i20) servicesRegistry.resolveService(new ServiceKey(NAMED_SDK, g12.b(i20.class))), (b21) servicesRegistry.resolveService(new ServiceKey(NAMED_PUBLIC_JOB, g12.b(b21.class))));
    }

    public static MaxAdRevenueListener D(ServicesRegistry servicesRegistry) {
        return new MaxAdRevenueListener((HandleAdRevenueEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(HandleAdRevenueEvent.class))), (o20) servicesRegistry.resolveService(new ServiceKey(NAMED_ILRD_SCOPE, g12.b(o20.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", g12.b(Logger.class))));
    }

    public static CronetEngineBuilderFactory D0() {
        return new CronetEngineBuilderFactory();
    }

    public static GetInitializationRequest D2(ServicesRegistry servicesRegistry) {
        return new AndroidGetInitializationRequest((GetInitializationRequestPayload) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetInitializationRequestPayload.class))), (GetUniversalRequestForPayLoad) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetUniversalRequestForPayLoad.class))));
    }

    public static TokenNumberProvider D3(ServicesRegistry servicesRegistry) {
        return new CommonTokenNumberProvider((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))));
    }

    public static GetAdObject E(ServicesRegistry servicesRegistry) {
        return new CommonGetAdObject((AdRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(AdRepository.class))));
    }

    public static UpdateAdQualitySessionToken E0(ServicesRegistry servicesRegistry) {
        return new AndroidUpdateAdQualitySessionToken((Logger) servicesRegistry.resolveService(new ServiceKey("", g12.b(Logger.class))), (AdQualityVersionDataSource) servicesRegistry.resolveService(new ServiceKey("", g12.b(AdQualityVersionDataSource.class))));
    }

    public static GetInitializationRequestPayload E1(ServicesRegistry servicesRegistry) {
        return new AndroidGetInitializationRequestPayload((GetClientInfo) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetClientInfo.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))), (DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(DeviceInfoRepository.class))), (LegacyUserConsentRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(LegacyUserConsentRepository.class))), (MediationInitBlobMetadataReader) servicesRegistry.resolveService(new ServiceKey("", g12.b(MediationInitBlobMetadataReader.class))), (InstallReferrerDataSource) servicesRegistry.resolveService(new ServiceKey("", g12.b(InstallReferrerDataSource.class))), (GoogleAppIdDataSource) servicesRegistry.resolveService(new ServiceKey("", g12.b(GoogleAppIdDataSource.class))), (ModuleInitParamsDataSource) servicesRegistry.resolveService(new ServiceKey("", g12.b(ModuleInitParamsDataSource.class))), (MediationTraitsMetadataReader) servicesRegistry.resolveService(new ServiceKey("", g12.b(MediationTraitsMetadataReader.class))), (GatherQuickCapabilities) servicesRegistry.resolveService(new ServiceKey("", g12.b(GatherQuickCapabilities.class))), (TcfRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(TcfRepository.class))));
    }

    public static GetRequestPolicy E2(ServicesRegistry servicesRegistry) {
        return new GetInitRequestPolicy((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))));
    }

    public static CacheFile E3(ServicesRegistry servicesRegistry) {
        return new CommonCacheFile((CacheRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(CacheRepository.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))));
    }

    public static o20 F(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.lifecycleCoroutineScope((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey("", g12.b(ISDKDispatchers.class))), (i20) servicesRegistry.resolveService(new ServiceKey(NAMED_SDK, g12.b(i20.class))), (b21) servicesRegistry.resolveService(new ServiceKey(NAMED_PUBLIC_JOB, g12.b(b21.class))));
    }

    public static MediationTraitsMetadataReader F0(ServicesRegistry servicesRegistry) {
        return new MediationTraitsMetadataReader((JsonStorage) servicesRegistry.resolveService(new ServiceKey("MEMORY", g12.b(JsonStorage.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))));
    }

    public static AndroidGetIsAdActivity F1(ServicesRegistry servicesRegistry) {
        return new AndroidGetIsAdActivity((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))));
    }

    public static MediationInitBlobMetadataReader F2(ServicesRegistry servicesRegistry) {
        return new MediationInitBlobMetadataReader((JsonStorage) servicesRegistry.resolveService(new ServiceKey("MEMORY", g12.b(JsonStorage.class))));
    }

    public static UniversalRequestEventSender F3(ServicesRegistry servicesRegistry) {
        return new UniversalRequestEventSender((GatewayClient) servicesRegistry.resolveService(new ServiceKey("", g12.b(GatewayClient.class))), (HandleGatewayEventResponse) servicesRegistry.resolveService(new ServiceKey("", g12.b(HandleGatewayEventResponse.class))), (UniversalRequestTtlValidator) servicesRegistry.resolveService(new ServiceKey("", g12.b(UniversalRequestTtlValidator.class))), OperationType.DIAGNOSTIC_EVENT);
    }

    public static OmFinishSession G(ServicesRegistry servicesRegistry) {
        return new AndroidOmFinishSession((OpenMeasurementRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(OpenMeasurementRepository.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))));
    }

    public static MediationProviderParser G0() {
        return new CommonMediationProviderParser();
    }

    public static InitializeOMSDK G1(ServicesRegistry servicesRegistry) {
        return new AndroidInitializeOMSDK((Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))), (OpenMeasurementRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(OpenMeasurementRepository.class))));
    }

    public static FlattenerRulesUseCase G2() {
        return new DeveloperConsentFlattenerRulesUseCase();
    }

    public static NativeConfigurationOuterClass.NativeConfiguration G3(UnityAdsModule unityAdsModule) {
        return unityAdsModule.defaultNativeConfiguration();
    }

    public static WebViewScreenCapture H(ServicesRegistry servicesRegistry) {
        return new WebViewScreenCapture((h20) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, g12.b(h20.class))), (h20) servicesRegistry.resolveService(new ServiceKey(MAIN_DISPATCHER, g12.b(h20.class))), new AndroidViewCapturer((h20) servicesRegistry.resolveService(new ServiceKey(MAIN_DISPATCHER, g12.b(h20.class))), (CurrentActivityDataSource) servicesRegistry.resolveService(new ServiceKey("", g12.b(CurrentActivityDataSource.class))), 0, 4, null), (AndroidScreenshotUploader) servicesRegistry.resolveService(new ServiceKey("", g12.b(AndroidScreenshotUploader.class))), 0L, null, null, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE, null);
    }

    public static GetByteStringId H0() {
        return new AndroidGenerateByteStringId();
    }

    public static AndroidGetLifecycleFlow H1(ServicesRegistry servicesRegistry) {
        return new AndroidGetLifecycleFlow((Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", g12.b(Logger.class))));
    }

    public static InitializeAdQuality H2(ServicesRegistry servicesRegistry) {
        return new AndroidInitializeAdQuality((Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", g12.b(Logger.class))), (GetGameId) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetGameId.class))));
    }

    public static CoherenceLibraryManager H3(ServicesRegistry servicesRegistry) {
        return new AndroidCoherenceLibraryManager((Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", g12.b(Logger.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))));
    }

    public static LegacyUserConsentRepository I(ServicesRegistry servicesRegistry) {
        return new AndroidLegacyUserConsentRepository((LegacyUserConsentDataSource) servicesRegistry.resolveService(new ServiceKey("", g12.b(LegacyUserConsentDataSource.class))));
    }

    public static BuildHeaderBiddingToken I0(ServicesRegistry servicesRegistry) {
        return new AndroidBuildHeaderBiddingToken((GetByteStringId) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetByteStringId.class))), (GetClientInfo) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetClientInfo.class))), (GetSharedDataTimestamps) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetSharedDataTimestamps.class))), (GetLimitedSessionToken) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetLimitedSessionToken.class))), (GetInitializationData) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetInitializationData.class))), (GetInitializationState) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetInitializationState.class))), (AwaitInitialization) servicesRegistry.resolveService(new ServiceKey("", g12.b(AwaitInitialization.class))), (DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(DeviceInfoRepository.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))), (CampaignRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(CampaignRepository.class))), (TcfRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(TcfRepository.class))), (AndroidTestDataInfo) servicesRegistry.resolveService(new ServiceKey("", g12.b(AndroidTestDataInfo.class))), (OfferwallManager) servicesRegistry.resolveService(new ServiceKey("", g12.b(OfferwallManager.class))), (MediationInfoConverter) servicesRegistry.resolveService(new ServiceKey("", g12.b(MediationInfoConverter.class))), (MediationTraitsMetadataReader) servicesRegistry.resolveService(new ServiceKey("", g12.b(MediationTraitsMetadataReader.class))), (WarmNonInitSignals) servicesRegistry.resolveService(new ServiceKey("", g12.b(WarmNonInitSignals.class))), (ShouldUseFastInit) servicesRegistry.resolveService(new ServiceKey("", g12.b(ShouldUseFastInit.class))), (o20) servicesRegistry.resolveService(new ServiceKey(NAMED_DEVICE_INFO_SCOPE, g12.b(o20.class))), (CoherenceLibraryManager) servicesRegistry.resolveService(new ServiceKey("", g12.b(CoherenceLibraryManager.class))));
    }

    public static Context I1() {
        return ClientProperties.getApplicationContext();
    }

    public static ShouldUseLazyStaticDeviceInfo I2(ServicesRegistry servicesRegistry) {
        return new AndroidShouldUseLazyStaticDeviceInfo((MediationTraitsMetadataReader) servicesRegistry.resolveService(new ServiceKey("", g12.b(MediationTraitsMetadataReader.class))));
    }

    public static AppLovinCommunicatorBridge I3(ServicesRegistry servicesRegistry) {
        return new AppLovinCommunicatorBridge((Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))));
    }

    public static GetSafeguardedInitializationPolicy J() {
        return new AndroidGetSafeguardedInitializationPolicy();
    }

    public static ByteStringDataSource J0(ServicesRegistry servicesRegistry) {
        return new AndroidLegacyConfigStoreDataSource((StorageManager) servicesRegistry.resolveService(new ServiceKey("", g12.b(StorageManager.class))));
    }

    public static GetDiagnosticEventRequest J1(ServicesRegistry servicesRegistry) {
        return new GetDiagnosticEventRequest((GetSharedDataTimestamps) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetSharedDataTimestamps.class))));
    }

    public static b21 J2(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.publicApiJob((DiagnosticEventRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(DiagnosticEventRepository.class))));
    }

    public static AndroidGetWebViewContainerUseCase J3(ServicesRegistry servicesRegistry) {
        return new AndroidGetWebViewContainerUseCase((Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))), (GetCachedAsset) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetCachedAsset.class))), (SendWebViewClientErrorDiagnostics) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendWebViewClientErrorDiagnostics.class))), (h20) servicesRegistry.resolveService(new ServiceKey(MAIN_DISPATCHER, g12.b(h20.class))), (h20) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, g12.b(h20.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))));
    }

    public static GetAdDataRefreshRequest K(ServicesRegistry servicesRegistry) {
        return new AndroidGetAdDataRefreshRequest((GetUniversalRequestForPayLoad) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetUniversalRequestForPayLoad.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))), (DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(DeviceInfoRepository.class))), (CampaignRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(CampaignRepository.class))));
    }

    public static n40 K0(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.iapTransactionDataStore((Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))), (h20) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, g12.b(h20.class))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static GatherQuickCapabilities K1(ServicesRegistry servicesRegistry) {
        return new AndroidGatherQuickCapabilities(tv.o(new WorkManagerCapabilitiesChecker((Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))), null, 2, 0 == true ? 1 : 0), new ClassPresenceCapabilitiesChecker(0 == true ? 1 : 0, 1, 0 == true ? 1 : 0)));
    }

    public static GetUniversalRequestForPayLoad K2(ServicesRegistry servicesRegistry) {
        return new AndroidGetUniversalRequestForPayLoad((GetUniversalRequestSharedData) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetUniversalRequestSharedData.class))), (GetUniversalRequestCommonAttributes) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetUniversalRequestCommonAttributes.class))));
    }

    public static AndroidScreenshotUploader K3(ServicesRegistry servicesRegistry) {
        return new AndroidScreenshotUploader((h20) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, g12.b(h20.class))), (HttpClientProvider) servicesRegistry.resolveService(new ServiceKey("", g12.b(HttpClientProvider.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", g12.b(Logger.class))));
    }

    public static RequestUrlFactory L(ServicesRegistry servicesRegistry) {
        return new AndroidRequestUrlFactory((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))));
    }

    public static Logger L0(ServicesRegistry servicesRegistry) {
        return new UnityLogger((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))), (CreateFile) servicesRegistry.resolveService(new ServiceKey("", g12.b(CreateFile.class))));
    }

    public static n40 L1(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.privacyDataStore((Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))), (h20) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, g12.b(h20.class))));
    }

    public static GetOpenGLRendererInfo L2(ServicesRegistry servicesRegistry) {
        return new AndroidGetOpenGLRendererInfo((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))));
    }

    public static FocusRepository L3(ServicesRegistry servicesRegistry) {
        return new FocusRepository((AndroidGetLifecycleFlow) servicesRegistry.resolveService(new ServiceKey("", g12.b(AndroidGetLifecycleFlow.class))), (h20) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, g12.b(h20.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", g12.b(Logger.class))));
    }

    public static DiagnosticEventObserver M(ServicesRegistry servicesRegistry) {
        return new DiagnosticEventObserver((GetUniversalRequestForPayLoad) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetUniversalRequestForPayLoad.class))), (GetDiagnosticEventBatchRequest) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetDiagnosticEventBatchRequest.class))), (h20) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, g12.b(h20.class))), (DiagnosticEventRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(DiagnosticEventRepository.class))), (UniversalRequestDataSource) servicesRegistry.resolveService(new ServiceKey("", g12.b(UniversalRequestDataSource.class))), (BackgroundWorker) servicesRegistry.resolveService(new ServiceKey("", g12.b(BackgroundWorker.class))), (UniversalRequestEventSender) servicesRegistry.resolveService(new ServiceKey(DIAGNOSTICS_EVENT_SENDER, g12.b(UniversalRequestEventSender.class))), (GetRequestPolicy) servicesRegistry.resolveService(new ServiceKey(NAMED_OTHER_REQ, g12.b(GetRequestPolicy.class))));
    }

    public static WebViewPool M0(ServicesRegistry servicesRegistry) {
        return new AndroidWebViewPool((Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))), (h20) servicesRegistry.resolveService(new ServiceKey(MAIN_DISPATCHER, g12.b(h20.class))), (GetCachedAsset) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetCachedAsset.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))));
    }

    public static GetAsyncHeaderBiddingToken M1(ServicesRegistry servicesRegistry) {
        return new CommonInitAwaitingGetHeaderBiddingToken((GetHeaderBiddingToken) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetHeaderBiddingToken.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))), (GetInitializationState) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetInitializationState.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))), (SafeCallbackInvoke) servicesRegistry.resolveService(new ServiceKey("", g12.b(SafeCallbackInvoke.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", g12.b(Logger.class))));
    }

    public static PooledWebViewContainerFactory M2(final ServicesRegistry servicesRegistry) {
        return new PooledWebViewContainerFactory() { // from class: rg2
            @Override // com.unity3d.ads.adplayer.webviewpool.PooledWebViewContainerFactory
            public final AndroidWebViewContainer create(PoolEntry poolEntry, o20 o20Var, AdObject adObject) {
                return ServiceProvider.U(servicesRegistry, poolEntry, o20Var, adObject);
            }
        };
    }

    public static SetInitializationState N(ServicesRegistry servicesRegistry) {
        return new CommonSetInitializationState((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))), (SDKPropertiesManager) servicesRegistry.resolveService(new ServiceKey("", g12.b(SDKPropertiesManager.class))));
    }

    public static UniversalRequestEventSender N0(ServicesRegistry servicesRegistry) {
        return new UniversalRequestEventSender((GatewayClient) servicesRegistry.resolveService(new ServiceKey("", g12.b(GatewayClient.class))), (HandleGatewayEventResponse) servicesRegistry.resolveService(new ServiceKey("", g12.b(HandleGatewayEventResponse.class))), (UniversalRequestTtlValidator) servicesRegistry.resolveService(new ServiceKey("", g12.b(UniversalRequestTtlValidator.class))), OperationType.OPERATIVE_EVENT);
    }

    public static AndroidUnityInfoDataSource N1() {
        return new AndroidUnityInfoDataSource(new lm0() { // from class: me2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.I1();
            }
        });
    }

    public static o20 N2(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.initCoroutineScope((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey("", g12.b(ISDKDispatchers.class))), (i20) servicesRegistry.resolveService(new ServiceKey(NAMED_SDK, g12.b(i20.class))), (b21) servicesRegistry.resolveService(new ServiceKey(NAMED_PUBLIC_JOB, g12.b(b21.class))));
    }

    public static GetSharedDataTimestamps O(ServicesRegistry servicesRegistry) {
        return new AndroidGetSharedDataTimestamps((ForegroundDurationReader) servicesRegistry.resolveService(new ServiceKey("", g12.b(ForegroundDurationReader.class))));
    }

    public static DiagnosticEventRepository O0(ServicesRegistry servicesRegistry) {
        return new AndroidDiagnosticEventRepository((CoroutineTimer) servicesRegistry.resolveService(new ServiceKey("", g12.b(CoroutineTimer.class))), (GetDiagnosticEventRequest) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetDiagnosticEventRequest.class))), (h20) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, g12.b(h20.class))));
    }

    public static JsonStorage O1(UnityAdsModule unityAdsModule) {
        return unityAdsModule.publicJsonStorage();
    }

    public static OptimisticInitializationManager O2(ServicesRegistry servicesRegistry) {
        return new AndroidOptimisticInitializationManager((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))), (TriggerInitializeListener) servicesRegistry.resolveService(new ServiceKey("", g12.b(TriggerInitializeListener.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))), (o20) servicesRegistry.resolveService(new ServiceKey(NAMED_OPTIMISTIC_SCOPE, g12.b(o20.class))), (StaticDeviceInfoDataSource) servicesRegistry.resolveService(new ServiceKey("", g12.b(StaticDeviceInfoDataSource.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", g12.b(Logger.class))), (h20) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, g12.b(h20.class))));
    }

    public static MaxAdRevenueObserver P(ServicesRegistry servicesRegistry) {
        return new MaxAdRevenueObserver((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", g12.b(Logger.class))), (AppLovinCommunicatorBridge) servicesRegistry.resolveService(new ServiceKey("", g12.b(AppLovinCommunicatorBridge.class))), (MaxAdRevenueListener) servicesRegistry.resolveService(new ServiceKey("", g12.b(MaxAdRevenueListener.class))), (MaxAdRevenueCommunicatorProxyFactory) servicesRegistry.resolveService(new ServiceKey("", g12.b(MaxAdRevenueCommunicatorProxyFactory.class))));
    }

    public static LifecycleDataSource P0() {
        return new AndroidLifecycleDataSource();
    }

    public static HandleGatewayEventResponse P1() {
        return new AndroidHandleGatewayEventResponse();
    }

    public static WebviewConfigurationDataSource P2(ServicesRegistry servicesRegistry) {
        return new WebviewConfigurationDataSource((n40) servicesRegistry.resolveService(new ServiceKey(DATA_STORE_WEBVIEW_CONFIG, g12.b(n40.class))));
    }

    public static o20 Q(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.showCoroutineScope((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey("", g12.b(ISDKDispatchers.class))), (i20) servicesRegistry.resolveService(new ServiceKey(NAMED_SDK, g12.b(i20.class))), (b21) servicesRegistry.resolveService(new ServiceKey(NAMED_PUBLIC_JOB, g12.b(b21.class))));
    }

    public static SetGameId Q0(ServicesRegistry servicesRegistry) {
        return new CommonSetGameId((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))));
    }

    public static DeviceInfoRepository Q1(ServicesRegistry servicesRegistry) {
        return new AndroidDeviceInfoRepository((StaticDeviceInfoDataSource) servicesRegistry.resolveService(new ServiceKey("", g12.b(StaticDeviceInfoDataSource.class))), (DynamicDeviceInfoDataSource) servicesRegistry.resolveService(new ServiceKey("", g12.b(DynamicDeviceInfoDataSource.class))), (PrivacyDeviceInfoDataSource) servicesRegistry.resolveService(new ServiceKey("", g12.b(PrivacyDeviceInfoDataSource.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))));
    }

    public static n40 Q2(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.privacyFsmDataStore((Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))), (h20) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, g12.b(h20.class))));
    }

    public static h20 R(UnityAdsModule unityAdsModule) {
        return unityAdsModule.mainDispatcher();
    }

    public static GetAssetFileName R0() {
        return new GetAssetFileName();
    }

    public static UniversalRequestDataSource R1(ServicesRegistry servicesRegistry) {
        return new UniversalRequestDataSource((UniversalRequestDataStoreProvider) servicesRegistry.resolveService(new ServiceKey("", g12.b(UniversalRequestDataStoreProvider.class))));
    }

    public static AndroidAppSetIdDataSource R2(ServicesRegistry servicesRegistry) {
        return new AndroidAppSetIdDataSource((Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))));
    }

    public static IsBillingClientAvailable S() {
        return new IsBillingClientAvailable();
    }

    public static AdQualityVersionDataSource S0(ServicesRegistry servicesRegistry) {
        return new AndroidAdQualityVersionDataSource((Logger) servicesRegistry.resolveService(new ServiceKey("", g12.b(Logger.class))));
    }

    public static ByteStringDataSource S1(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.privacyFsmDataStore((n40) servicesRegistry.resolveService(new ServiceKey(DATA_STORE_PRIVACY_FSM, g12.b(n40.class))));
    }

    public static GetInitializationCompletedRequest S2(ServicesRegistry servicesRegistry) {
        return new AndroidGetInitializationCompletedRequest((GetUniversalRequestForPayLoad) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetUniversalRequestForPayLoad.class))), (DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(DeviceInfoRepository.class))));
    }

    public static o20 T(ServicesRegistry servicesRegistry) {
        return p20.a(((h20) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, g12.b(h20.class)))).plus(at2.b(null, 1, null)).plus(new m20(NAMED_OPTIMISTIC_SCOPE)));
    }

    public static DiagnosticEventRequestWorkModifier T0(ServicesRegistry servicesRegistry) {
        return new DiagnosticEventRequestWorkModifier((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))));
    }

    public static InstallReferrerDataSource T1(ServicesRegistry servicesRegistry) {
        return new AndroidInstallReferrerDataSource((Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))), (o20) servicesRegistry.resolveService(new ServiceKey(NAMED_INIT_SCOPE, g12.b(o20.class))));
    }

    public static ISDKDispatchers T2(UnityAdsModule unityAdsModule) {
        return unityAdsModule.sdkDispatchers();
    }

    public static AndroidWebViewContainer U(ServicesRegistry servicesRegistry, PoolEntry poolEntry, o20 o20Var, AdObject adObject) {
        poolEntry.getClass();
        o20Var.getClass();
        adObject.getClass();
        return new AndroidWebViewContainer(poolEntry.getWebView(), poolEntry.getClient(), (SendWebViewClientErrorDiagnostics) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendWebViewClientErrorDiagnostics.class))), (h20) servicesRegistry.resolveService(new ServiceKey(MAIN_DISPATCHER, g12.b(h20.class))), (h20) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, g12.b(h20.class))), o20Var, (Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))), adObject, (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))), false);
    }

    public static WebViewProbe U0(ServicesRegistry servicesRegistry) {
        return new AndroidWebViewProbe((Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))), (o20) servicesRegistry.resolveService(new ServiceKey(NAMED_INIT_SCOPE, g12.b(o20.class))), (h20) servicesRegistry.resolveService(new ServiceKey(MAIN_DISPATCHER, g12.b(h20.class))), (h20) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, g12.b(h20.class))));
    }

    public static OperativeEventRepository U1() {
        return new OperativeEventRepository();
    }

    public static CurrentActivityDataSource U2(ServicesRegistry servicesRegistry) {
        return new AndroidCurrentActivityDataSource((Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))));
    }

    public static UniversalRequestEventSender V(ServicesRegistry servicesRegistry) {
        return new UniversalRequestEventSender((GatewayClient) servicesRegistry.resolveService(new ServiceKey("", g12.b(GatewayClient.class))), (HandleGatewayEventResponse) servicesRegistry.resolveService(new ServiceKey("", g12.b(HandleGatewayEventResponse.class))), (UniversalRequestTtlValidator) servicesRegistry.resolveService(new ServiceKey("", g12.b(UniversalRequestTtlValidator.class))), null, 8, null);
    }

    public static GetClientInfo V0(ServicesRegistry servicesRegistry) {
        return new AndroidGetClientInfo((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))), (MediationRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(MediationRepository.class))), (OmidManager) servicesRegistry.resolveService(new ServiceKey("", g12.b(OmidManager.class))), (OfferwallManager) servicesRegistry.resolveService(new ServiceKey("", g12.b(OfferwallManager.class))), (FIdExistenceDataSource) servicesRegistry.resolveService(new ServiceKey("", g12.b(FIdExistenceDataSource.class))), (AdQualityVersionDataSource) servicesRegistry.resolveService(new ServiceKey("", g12.b(AdQualityVersionDataSource.class))));
    }

    public static GetInitModuleListeners V1(ServicesRegistry servicesRegistry) {
        return new AndroidGetInitModuleListeners((SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", g12.b(Logger.class))), null, 4, null);
    }

    public static TransactionEventObserver V2(ServicesRegistry servicesRegistry) {
        return new TransactionEventObserver((GetUniversalRequestForPayLoad) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetUniversalRequestForPayLoad.class))), (o20) servicesRegistry.resolveService(new ServiceKey(NAMED_TRANSACTION_SCOPE, g12.b(o20.class))), (TransactionEventRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(TransactionEventRepository.class))), (GatewayClient) servicesRegistry.resolveService(new ServiceKey("", g12.b(GatewayClient.class))), (GetRequestPolicy) servicesRegistry.resolveService(new ServiceKey(NAMED_OTHER_REQ, g12.b(GetRequestPolicy.class))), (ByteStringDataSource) servicesRegistry.resolveService(new ServiceKey(DATA_STORE_IAP_TRANSACTION, g12.b(ByteStringDataSource.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))));
    }

    public static AndroidTestDataInfo W(ServicesRegistry servicesRegistry) {
        return new AndroidTestDataInfo((AndroidManifestIntPropertyReader) servicesRegistry.resolveService(new ServiceKey("", g12.b(AndroidManifestIntPropertyReader.class))));
    }

    public static ModuleInitParamsDataSource W0(ServicesRegistry servicesRegistry) {
        return new AndroidModuleInitParamsDataSource((GetInitModuleListeners) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetInitModuleListeners.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))), (h20) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, g12.b(h20.class))), (GetIsModulesInitEnabled) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetIsModulesInitEnabled.class))));
    }

    public static LoadOfferwallAd W1(ServicesRegistry servicesRegistry) {
        return new LoadOfferwallAd((OfferwallManager) servicesRegistry.resolveService(new ServiceKey("", g12.b(OfferwallManager.class))));
    }

    public static LegacyShowUseCase W2(ServicesRegistry servicesRegistry) {
        return new LegacyShowUseCase((Show) servicesRegistry.resolveService(new ServiceKey("", g12.b(Show.class))), (AdRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(AdRepository.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))), (GetOperativeEventApi) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetOperativeEventApi.class))), (GetInitializationState) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetInitializationState.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))), (SafeCallbackInvoke) servicesRegistry.resolveService(new ServiceKey("", g12.b(SafeCallbackInvoke.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", g12.b(Logger.class))));
    }

    public static AndroidAttribution X(ServicesRegistry servicesRegistry) {
        return new AndroidAttribution((Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))), (ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey("", g12.b(ISDKDispatchers.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))));
    }

    public static GetWebViewBridgeUseCase X0(ServicesRegistry servicesRegistry) {
        return new CommonGetWebViewBridgeUseCase((h20) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, g12.b(h20.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", g12.b(Logger.class))));
    }

    public static CreateFile X1() {
        return new CommonCreateFile();
    }

    public static GetAdPlayer X2(ServicesRegistry servicesRegistry) {
        return new CommonGetAdPlayer((DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(DeviceInfoRepository.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))), (h20) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, g12.b(h20.class))), (OpenMeasurementRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(OpenMeasurementRepository.class))), (OfferwallManager) servicesRegistry.resolveService(new ServiceKey("", g12.b(OfferwallManager.class))), (AdRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(AdRepository.class))), (LifecycleDataSource) servicesRegistry.resolveService(new ServiceKey("", g12.b(LifecycleDataSource.class))), (OrientationRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(OrientationRepository.class))), (Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))), (DisplayRecovererFactory) servicesRegistry.resolveService(new ServiceKey("", g12.b(DisplayRecovererFactory.class))), (CurrentActivityDataSource) servicesRegistry.resolveService(new ServiceKey("", g12.b(CurrentActivityDataSource.class))));
    }

    public static DeveloperConsentRepository Y(ServicesRegistry servicesRegistry) {
        return new AndroidDeveloperConsentRepository((DeveloperConsentDataSource) servicesRegistry.resolveService(new ServiceKey("", g12.b(DeveloperConsentDataSource.class))));
    }

    public static SendDiagnosticEvent Y0(ServicesRegistry servicesRegistry) {
        return new AndroidSendDiagnosticEvent((DiagnosticEventRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(DiagnosticEventRepository.class))), (GetDiagnosticEventRequest) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetDiagnosticEventRequest.class))), (LifecycleDataSource) servicesRegistry.resolveService(new ServiceKey("", g12.b(LifecycleDataSource.class))), (MediationRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(MediationRepository.class))));
    }

    public static MediationRepository Y1(ServicesRegistry servicesRegistry) {
        return new AndroidMediationRepository((MediationDataSource) servicesRegistry.resolveService(new ServiceKey("", g12.b(MediationDataSource.class))), (MediationProviderParser) servicesRegistry.resolveService(new ServiceKey("", g12.b(MediationProviderParser.class))));
    }

    public static Show Y2(ServicesRegistry servicesRegistry) {
        return new AndroidShow((Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))), (AdRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(AdRepository.class))), (GameServerIdReader) servicesRegistry.resolveService(new ServiceKey("", g12.b(GameServerIdReader.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))), (ValidateExtrasSize) servicesRegistry.resolveService(new ServiceKey("", g12.b(ValidateExtrasSize.class))), (HandleGatewayAdResponse) servicesRegistry.resolveService(new ServiceKey("", g12.b(HandleGatewayAdResponse.class))), (PreShowWebViewStrategy) servicesRegistry.resolveService(new ServiceKey("", g12.b(PreShowWebViewStrategy.class))), (AccelerometerRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(AccelerometerRepository.class))));
    }

    public static HandleDebugSettings Z() {
        return new HandleDebugSettings();
    }

    public static TcfRepository Z0(ServicesRegistry servicesRegistry) {
        return new AndroidTcfRepository((TcfDataSource) servicesRegistry.resolveService(new ServiceKey("", g12.b(TcfDataSource.class))));
    }

    public static GetCacheDirectory Z1() {
        return new CommonGetCacheDirectory();
    }

    public static BackgroundWorker Z2(ServicesRegistry servicesRegistry) {
        return new BackgroundWorker((Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))));
    }

    public static AdPlayerScope a(ServicesRegistry servicesRegistry) {
        return new AdPlayerScope((h20) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, g12.b(h20.class))), (i20) servicesRegistry.resolveService(new ServiceKey(NAMED_SDK, g12.b(i20.class))));
    }

    public static n40 a0(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.glInfoDataStore((Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))), (h20) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, g12.b(h20.class))), (l40) servicesRegistry.resolveService(new ServiceKey(PREF_GL_INFO, g12.b(l40.class))));
    }

    public static OpenMeasurementRepository a1(ServicesRegistry servicesRegistry) {
        return new AndroidOpenMeasurementRepository((h20) servicesRegistry.resolveService(new ServiceKey(MAIN_DISPATCHER, g12.b(h20.class))), (OmidManager) servicesRegistry.resolveService(new ServiceKey("", g12.b(OmidManager.class))));
    }

    public static SessionRepository a2(ServicesRegistry servicesRegistry) {
        return new AndroidSessionRepository((ByteStringDataSource) servicesRegistry.resolveService(new ServiceKey(DATA_STORE_GATEWAY_CACHE, g12.b(ByteStringDataSource.class))), (ByteStringDataSource) servicesRegistry.resolveService(new ServiceKey(DATA_STORE_PRIVACY, g12.b(ByteStringDataSource.class))), (ByteStringDataSource) servicesRegistry.resolveService(new ServiceKey(DATA_STORE_PRIVACY_FSM, g12.b(ByteStringDataSource.class))), (ByteStringDataSource) servicesRegistry.resolveService(new ServiceKey(DATA_STORE_NATIVE_CONFIG, g12.b(ByteStringDataSource.class))), (AndroidUnityInfoDataSource) servicesRegistry.resolveService(new ServiceKey("", g12.b(AndroidUnityInfoDataSource.class))), (NativeConfigurationOuterClass.NativeConfiguration) servicesRegistry.resolveService(new ServiceKey("", g12.b(NativeConfigurationOuterClass.NativeConfiguration.class))), (h20) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, g12.b(h20.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))), ((GatewayUrl) servicesRegistry.resolveService(new ServiceKey("", g12.b(GatewayUrl.class)))).m50unboximpl(), null);
    }

    public static AndroidOmInteraction a3(ServicesRegistry servicesRegistry) {
        return new AndroidOmStartSession((OpenMeasurementRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(OpenMeasurementRepository.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))));
    }

    public static GoogleAppIdDataSource b(ServicesRegistry servicesRegistry) {
        return new AndroidGoogleAppIdDataSource((Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))));
    }

    public static GetFileExtensionFromUrl b0(ServicesRegistry servicesRegistry) {
        return new CommonGetFileExtensionFromUrl((RemoveUrlQuery) servicesRegistry.resolveService(new ServiceKey("", g12.b(RemoveUrlQuery.class))));
    }

    public static HandleAdRevenueEvent b1(ServicesRegistry servicesRegistry) {
        return new HandleAdRevenueEvent((AdRevenueRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(AdRevenueRepository.class))), (DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(DeviceInfoRepository.class))), (GetAdRevenueEventData) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetAdRevenueEventData.class))));
    }

    public static o20 b2(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.coherenceCoroutineScope((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey("", g12.b(ISDKDispatchers.class))), (i20) servicesRegistry.resolveService(new ServiceKey(NAMED_SDK, g12.b(i20.class))), (b21) servicesRegistry.resolveService(new ServiceKey(NAMED_PUBLIC_JOB, g12.b(b21.class))));
    }

    public static SafeCallbackInvoke b3(ServicesRegistry servicesRegistry) {
        return new CommonSafeCallbackInvoke((h20) servicesRegistry.resolveService(new ServiceKey(MAIN_DISPATCHER, g12.b(h20.class))));
    }

    public static Refresh c(ServicesRegistry servicesRegistry) {
        return new AndroidRefresh((h20) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, g12.b(h20.class))), (GetAdDataRefreshRequest) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetAdDataRefreshRequest.class))), (GetRequestPolicy) servicesRegistry.resolveService(new ServiceKey(NAMED_AD_REQ, g12.b(GetRequestPolicy.class))), (GatewayClient) servicesRegistry.resolveService(new ServiceKey("", g12.b(GatewayClient.class))));
    }

    public static o20 c0(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.transactionCoroutineScope((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey("", g12.b(ISDKDispatchers.class))), (i20) servicesRegistry.resolveService(new ServiceKey(NAMED_SDK, g12.b(i20.class))), (b21) servicesRegistry.resolveService(new ServiceKey(NAMED_PUBLIC_JOB, g12.b(b21.class))));
    }

    public static GetRequestPolicy c1(ServicesRegistry servicesRegistry) {
        return new GetOperativeEventRequestPolicy((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))));
    }

    public static OrientationRepository c2(ServicesRegistry servicesRegistry) {
        return new OrientationRepository((AndroidGetLifecycleFlow) servicesRegistry.resolveService(new ServiceKey("", g12.b(AndroidGetLifecycleFlow.class))), (h20) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, g12.b(h20.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", g12.b(Logger.class))));
    }

    public static AndroidManifestIntPropertyReader c3(ServicesRegistry servicesRegistry) {
        return new AndroidManifestIntPropertyReader((Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))));
    }

    public static OfferwallManager d(ServicesRegistry servicesRegistry) {
        return new AndroidOfferwallManager((OfferwallAdapterBridge) servicesRegistry.resolveService(new ServiceKey("", g12.b(OfferwallAdapterBridge.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", g12.b(Logger.class))));
    }

    public static StoreDataSource d0(ServicesRegistry servicesRegistry) {
        return new AndroidStoreDataSource((Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))));
    }

    public static FlattenerRulesUseCase d1() {
        return new LegacyUserConsentFlattenerRulesUseCase();
    }

    public static AndroidHandleFocusCounters d2(ServicesRegistry servicesRegistry) {
        return new AndroidHandleFocusCounters((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))), (FocusRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(FocusRepository.class))), (AndroidGetIsAdActivity) servicesRegistry.resolveService(new ServiceKey("", g12.b(AndroidGetIsAdActivity.class))), (h20) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, g12.b(h20.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", g12.b(Logger.class))), null, 32, null);
    }

    public static SendPrivacyUpdateRequest d3(ServicesRegistry servicesRegistry) {
        return new SendPrivacyUpdateRequest((GetPrivacyUpdateRequest) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetPrivacyUpdateRequest.class))), (GetRequestPolicy) servicesRegistry.resolveService(new ServiceKey(NAMED_OTHER_REQ, g12.b(GetRequestPolicy.class))), (GatewayClient) servicesRegistry.resolveService(new ServiceKey("", g12.b(GatewayClient.class))));
    }

    public static InitializeBoldSDK e(ServicesRegistry servicesRegistry) {
        return new AndroidInitializeBoldSDK((h20) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, g12.b(h20.class))), (InitializeOMSDK) servicesRegistry.resolveService(new ServiceKey("", g12.b(InitializeOMSDK.class))), (GetInitializationRequest) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetInitializationRequest.class))), (GetRequestPolicy) servicesRegistry.resolveService(new ServiceKey(NAMED_INIT_REQ, g12.b(GetRequestPolicy.class))), (CleanAssets) servicesRegistry.resolveService(new ServiceKey("", g12.b(CleanAssets.class))), (HandleGatewayInitializationResponse) servicesRegistry.resolveService(new ServiceKey("", g12.b(HandleGatewayInitializationResponse.class))), (DeliverModuleConfigs) servicesRegistry.resolveService(new ServiceKey("", g12.b(DeliverModuleConfigs.class))), (GatewayClient) servicesRegistry.resolveService(new ServiceKey("", g12.b(GatewayClient.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))), (EventObservers) servicesRegistry.resolveService(new ServiceKey("", g12.b(EventObservers.class))), (TriggerInitializeListener) servicesRegistry.resolveService(new ServiceKey("", g12.b(TriggerInitializeListener.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))), (DiagnosticEventRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(DiagnosticEventRepository.class))), (StorageManager) servicesRegistry.resolveService(new ServiceKey("", g12.b(StorageManager.class))), (SDKPropertiesManager) servicesRegistry.resolveService(new ServiceKey("", g12.b(SDKPropertiesManager.class))), (GetGameId) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetGameId.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", g12.b(Logger.class))), (AndroidHandleFocusCounters) servicesRegistry.resolveService(new ServiceKey("", g12.b(AndroidHandleFocusCounters.class))), (OptimisticInitializationManager) servicesRegistry.resolveService(new ServiceKey("", g12.b(OptimisticInitializationManager.class))), (GetIsModulesInitEnabled) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetIsModulesInitEnabled.class))), (WebViewProbe) servicesRegistry.resolveService(new ServiceKey("", g12.b(WebViewProbe.class))), (StaticDeviceInfoDataSource) servicesRegistry.resolveService(new ServiceKey("", g12.b(StaticDeviceInfoDataSource.class))), (o20) servicesRegistry.resolveService(new ServiceKey(NAMED_DEVICE_INFO_SCOPE, g12.b(o20.class))), (WarmNonInitSignals) servicesRegistry.resolveService(new ServiceKey("", g12.b(WarmNonInitSignals.class))), (ShouldUseFastInit) servicesRegistry.resolveService(new ServiceKey("", g12.b(ShouldUseFastInit.class))));
    }

    public static AnalyticsDataSource e0() {
        return new AndroidAnalyticsDataSource();
    }

    public static AccelerometerRepository e1(ServicesRegistry servicesRegistry) {
        return new AccelerometerRepository((Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", g12.b(Logger.class))), null, 8, null);
    }

    public static DynamicDeviceInfoDataSource e2(ServicesRegistry servicesRegistry) {
        return new AndroidDynamicDeviceInfoDataSource((Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))), (LifecycleDataSource) servicesRegistry.resolveService(new ServiceKey("", g12.b(LifecycleDataSource.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", g12.b(Logger.class))), (AccelerometerRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(AccelerometerRepository.class))));
    }

    public static GetDiagnosticEventBatchRequest e3() {
        return new GetDiagnosticEventBatchRequest();
    }

    public static ByteStringDataSource f(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.glInfoDataStore((n40) servicesRegistry.resolveService(new ServiceKey(DATA_STORE_GL_INFO, g12.b(n40.class))));
    }

    public static CleanAssets f0(ServicesRegistry servicesRegistry) {
        return new CommonCleanAssets((CacheRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(CacheRepository.class))));
    }

    public static GetIsFileCache f1(ServicesRegistry servicesRegistry) {
        return new CommonGetIsFileCache((CacheRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(CacheRepository.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))), (GetAssetFileName) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetAssetFileName.class))));
    }

    public static UniversalRequestDataStoreProvider f2(ServicesRegistry servicesRegistry) {
        return new UniversalRequestDataStoreProvider((Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))), (h20) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, g12.b(h20.class))));
    }

    public static UnityBootConfigDataSource f3(ServicesRegistry servicesRegistry) {
        return new AndroidUnityBootConfigDataSource((Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))));
    }

    public static DeveloperConsentDataSource g(ServicesRegistry servicesRegistry) {
        return new AndroidDeveloperConsentDataSource((FlattenerRulesUseCase) servicesRegistry.resolveService(new ServiceKey(DEV_CONSENT_PRIVACY_RULES, g12.b(FlattenerRulesUseCase.class))), (JsonStorage) servicesRegistry.resolveService(new ServiceKey("PUBLIC", g12.b(JsonStorage.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))));
    }

    public static LegacyUserConsentDataSource g0(ServicesRegistry servicesRegistry) {
        return new AndroidLegacyUserConsentDataSource((FlattenerRulesUseCase) servicesRegistry.resolveService(new ServiceKey(LEGACY_PRIVACY_RULES, g12.b(FlattenerRulesUseCase.class))), (JsonStorage) servicesRegistry.resolveService(new ServiceKey("PRIVATE", g12.b(JsonStorage.class))));
    }

    public static SendWebViewClientErrorDiagnostics g1(ServicesRegistry servicesRegistry) {
        return new AndroidSendWebViewClientErrorDiagnostics((SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))));
    }

    public static JsonStorage g2(UnityAdsModule unityAdsModule) {
        return unityAdsModule.privateJsonStorage();
    }

    public static MediationInfoConverter g3(ServicesRegistry servicesRegistry) {
        return new CommonMediationInfoConverter((MediationProviderParser) servicesRegistry.resolveService(new ServiceKey("", g12.b(MediationProviderParser.class))));
    }

    public static SDKPropertiesManager h() {
        return new AndroidSDKPropertiesManager();
    }

    public static FIdExistenceDataSource h0() {
        return new AndroidFIdExistenceDataSource(Constants.FID_CLASS);
    }

    public static HttpClient h1(ServicesRegistry servicesRegistry) {
        return (HttpClient) ao.b(null, new ServiceProvider$initialize$1$37$1(servicesRegistry, null), 1, null);
    }

    public static GetOperativeEventRequest h2(ServicesRegistry servicesRegistry) {
        return new GetOperativeEventRequest((GetByteStringId) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetByteStringId.class))), (DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(DeviceInfoRepository.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))), (CampaignRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(CampaignRepository.class))));
    }

    public static GetIsModulesInitEnabled h3(ServicesRegistry servicesRegistry) {
        return new AndroidGetIsModulesInitEnabled((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))));
    }

    public static GetPrivacyUpdateRequest i(ServicesRegistry servicesRegistry) {
        return new GetPrivacyUpdateRequest((GetUniversalRequestForPayLoad) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetUniversalRequestForPayLoad.class))));
    }

    public static GetAdPlayerConfigRequest i0(ServicesRegistry servicesRegistry) {
        return new AndroidGetAdPlayerConfigRequest((GetUniversalRequestForPayLoad) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetUniversalRequestForPayLoad.class))), (MediationInfoConverter) servicesRegistry.resolveService(new ServiceKey("", g12.b(MediationInfoConverter.class))));
    }

    public static GetInitializationData i1(ServicesRegistry servicesRegistry) {
        return new AndroidGetInitializationData((GetInitializationRequestPayload) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetInitializationRequestPayload.class))), (GetUniversalRequestSharedData) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetUniversalRequestSharedData.class))));
    }

    public static HandleGatewayInitializationResponse i2(ServicesRegistry servicesRegistry) {
        return new AndroidHandleGatewayInitializationResponse((TransactionEventManager) servicesRegistry.resolveService(new ServiceKey("", g12.b(TransactionEventManager.class))), (AdRevenueObserver) servicesRegistry.resolveService(new ServiceKey("", g12.b(AdRevenueObserver.class))), (MaxAdRevenueObserver) servicesRegistry.resolveService(new ServiceKey("", g12.b(MaxAdRevenueObserver.class))), (LifecycleEventObserver) servicesRegistry.resolveService(new ServiceKey("", g12.b(LifecycleEventObserver.class))), (TriggerInitializationCompletedRequest) servicesRegistry.resolveService(new ServiceKey("", g12.b(TriggerInitializationCompletedRequest.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))), (o20) servicesRegistry.resolveService(new ServiceKey(NAMED_INIT_SCOPE, g12.b(o20.class))), (HandleDebugSettings) servicesRegistry.resolveService(new ServiceKey("", g12.b(HandleDebugSettings.class))), (GetSafeguardedInitializationPolicy) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetSafeguardedInitializationPolicy.class))), (NativeConfigurationOuterClass.NativeConfiguration) servicesRegistry.resolveService(new ServiceKey("", g12.b(NativeConfigurationOuterClass.NativeConfiguration.class))), (InitializeAdQuality) servicesRegistry.resolveService(new ServiceKey("", g12.b(InitializeAdQuality.class))), (DeliverModuleConfigs) servicesRegistry.resolveService(new ServiceKey("", g12.b(DeliverModuleConfigs.class))), (CoherenceLibraryManager) servicesRegistry.resolveService(new ServiceKey("", g12.b(CoherenceLibraryManager.class))), (o20) servicesRegistry.resolveService(new ServiceKey(NAMED_COHERENCE_SCOPE, g12.b(o20.class))));
    }

    public static DeliverModuleConfigs i3(ServicesRegistry servicesRegistry) {
        return new AndroidDeliverModuleConfigs((GetInitModuleListeners) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetInitModuleListeners.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))), (o20) servicesRegistry.resolveService(new ServiceKey(NAMED_INIT_SCOPE, g12.b(o20.class))), (h20) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, g12.b(h20.class))), (GetIsModulesInitEnabled) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetIsModulesInitEnabled.class))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j03 initialize$lambda$246(final ServicesRegistry servicesRegistry) {
        servicesRegistry.getClass();
        final UnityAdsModule unityAdsModule = new UnityAdsModule();
        servicesRegistry.updateService(new ServiceKey("", g12.b(Context.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: ch2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.y0();
            }
        }));
        servicesRegistry.updateService(new ServiceKey(MAIN_DISPATCHER, g12.b(h20.class)), i81.a(new lm0() { // from class: va2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.R(unityAdsModule);
            }
        }));
        servicesRegistry.updateService(new ServiceKey(DEFAULT_DISPATCHER, g12.b(h20.class)), i81.a(new lm0() { // from class: cd2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.l2(unityAdsModule);
            }
        }));
        servicesRegistry.updateService(new ServiceKey(IO_DISPATCHER, g12.b(h20.class)), i81.a(new lm0() { // from class: od2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.t(unityAdsModule);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(ISDKDispatchers.class)), i81.a(new lm0() { // from class: be2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.T2(unityAdsModule);
            }
        }));
        servicesRegistry.updateService(new ServiceKey(NAMED_INIT_SCOPE, g12.b(o20.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: oe2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.N2(unityAdsModule, servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey(NAMED_LOAD_SCOPE, g12.b(o20.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: af2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.A3(unityAdsModule, servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey(NAMED_SHOW_SCOPE, g12.b(o20.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: mf2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.Q(unityAdsModule, servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey(NAMED_TRANSACTION_SCOPE, g12.b(o20.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: yf2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.c0(unityAdsModule, servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey(NAMED_ILRD_SCOPE, g12.b(o20.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: kg2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.C3(unityAdsModule, servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey(NAMED_LIFECYCLE_SCOPE, g12.b(o20.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: ic2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.F(unityAdsModule, servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey(NAMED_GET_TOKEN_SCOPE, g12.b(o20.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: mg2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.A2(unityAdsModule, servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey(NAMED_OFFERWALL_SCOPE, g12.b(o20.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: yg2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.n0(unityAdsModule, servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey(NAMED_COHERENCE_SCOPE, g12.b(o20.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: kh2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.b2(unityAdsModule, servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey(NAMED_OMID_SCOPE, g12.b(o20.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: wh2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.m1(unityAdsModule, servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey(NAMED_PUBLIC_JOB, g12.b(b21.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: ii2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.J2(unityAdsModule, servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey(DATA_STORE_GATEWAY_CACHE, g12.b(ByteStringDataSource.class)), i81.a(new lm0() { // from class: vi2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.J0(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey(DATA_STORE_PRIVACY, g12.b(n40.class)), i81.a(new lm0() { // from class: hj2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.L1(unityAdsModule, servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey(DATA_STORE_PRIVACY, g12.b(ByteStringDataSource.class)), i81.a(new lm0() { // from class: ia2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.j3(unityAdsModule, servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey(DATA_STORE_PRIVACY_FSM, g12.b(n40.class)), i81.a(new lm0() { // from class: ua2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.Q2(unityAdsModule, servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey(DATA_STORE_PRIVACY_FSM, g12.b(ByteStringDataSource.class)), i81.a(new lm0() { // from class: hb2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.S1(unityAdsModule, servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey(DATA_STORE_NATIVE_CONFIG, g12.b(n40.class)), i81.a(new lm0() { // from class: tb2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.j1(unityAdsModule, servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey(DATA_STORE_NATIVE_CONFIG, g12.b(ByteStringDataSource.class)), i81.a(new lm0() { // from class: fc2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.A1(unityAdsModule, servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey(DATA_STORE_GL_INFO, g12.b(n40.class)), i81.a(new lm0() { // from class: rc2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.a0(unityAdsModule, servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey(DATA_STORE_GL_INFO, g12.b(ByteStringDataSource.class)), i81.a(new lm0() { // from class: wc2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.f(unityAdsModule, servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(UniversalRequestDataStoreProvider.class)), i81.a(new lm0() { // from class: xc2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.f2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey(DATA_STORE_IAP_TRANSACTION, g12.b(n40.class)), i81.a(new lm0() { // from class: yc2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.K0(unityAdsModule, servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey(DATA_STORE_IAP_TRANSACTION, g12.b(ByteStringDataSource.class)), i81.a(new lm0() { // from class: zc2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.r0(unityAdsModule, servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey(DATA_STORE_WEBVIEW_CONFIG, g12.b(n40.class)), i81.a(new lm0() { // from class: ad2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.r(unityAdsModule, servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("PUBLIC", g12.b(JsonStorage.class)), i81.a(new lm0() { // from class: bd2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.O1(unityAdsModule);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("PRIVATE", g12.b(JsonStorage.class)), i81.a(new lm0() { // from class: dd2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.g2(unityAdsModule);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("MEMORY", g12.b(JsonStorage.class)), i81.a(new lm0() { // from class: fd2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.m3(unityAdsModule);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(NativeConfigurationOuterClass.NativeConfiguration.class)), i81.a(new lm0() { // from class: gd2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.G3(unityAdsModule);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(CronetEngineBuilderFactory.class)), i81.a(new lm0() { // from class: hd2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.D0();
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(IsCronetFallbackAvailable.class)), i81.a(new lm0() { // from class: id2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.x();
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(HttpClientProvider.class)), i81.a(new lm0() { // from class: jd2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.o(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(HttpClient.class)), i81.a(new lm0() { // from class: kd2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.h1(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(MediationTraitsMetadataReader.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: ld2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.F0(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GatherQuickCapabilities.class)), i81.a(new lm0() { // from class: md2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.K1(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(TcfDataSource.class)), i81.a(new lm0() { // from class: nd2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.z0();
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(TcfRepository.class)), i81.a(new lm0() { // from class: qd2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.Z0(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(AndroidManifestIntPropertyReader.class)), i81.a(new lm0() { // from class: rd2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.c3(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(AndroidManifestStringPropertyReader.class)), i81.a(new lm0() { // from class: sd2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.C0(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GatewayUrl.class)), i81.a(new lm0() { // from class: com.unity3d.services.core.di.ServiceProvider$initialize$1$44
            @Override // defpackage.lm0
            public /* bridge */ /* synthetic */ Object invoke() {
                return GatewayUrl.m44boximpl(m67invokeBZg6m_U());
            }

            /* renamed from: invoke-BZg6m_U, reason: not valid java name */
            public final String m67invokeBZg6m_U() {
                return ServiceProviderKt.provideGatewayUrl((AndroidManifestStringPropertyReader) servicesRegistry.resolveService(new ServiceKey("", g12.b(AndroidManifestStringPropertyReader.class))));
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(AndroidTestDataInfo.class)), i81.a(new lm0() { // from class: td2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.W(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GameServerIdReader.class)), i81.a(new lm0() { // from class: ud2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.w1(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(StoreDataSource.class)), i81.a(new lm0() { // from class: vd2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.d0(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(AnalyticsDataSource.class)), i81.a(new lm0() { // from class: wd2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.e0();
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(DeveloperConsentDataSource.class)), i81.a(new lm0() { // from class: xd2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.g(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(DynamicDeviceInfoDataSource.class)), i81.a(new lm0() { // from class: yd2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.e2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(LegacyUserConsentDataSource.class)), i81.a(new lm0() { // from class: zd2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.g0(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(LifecycleDataSource.class)), i81.a(new lm0() { // from class: ce2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.P0();
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(CurrentActivityDataSource.class)), i81.a(new lm0() { // from class: de2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.U2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(ForegroundDurationReader.class)), i81.a(new lm0() { // from class: ee2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.y3(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey(NAMED_LOCAL, g12.b(CacheDataSource.class)), i81.a(new lm0() { // from class: fe2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.t2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(CreateFile.class)), i81.a(new lm0() { // from class: ge2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.X1();
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetFileExtensionFromUrl.class)), i81.a(new lm0() { // from class: he2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.b0(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(RemoveUrlQuery.class)), i81.a(new lm0() { // from class: ie2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.y1();
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(MediationDataSource.class)), i81.a(new lm0() { // from class: je2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.z(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(PrivacyDeviceInfoDataSource.class)), i81.a(new lm0() { // from class: ke2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.s3(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey(NAMED_REMOTE, g12.b(CacheDataSource.class)), i81.a(new lm0() { // from class: ne2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.m0(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(StaticDeviceInfoDataSource.class)), i81.a(new lm0() { // from class: pe2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.q2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey(PREF_GL_INFO, g12.b(l40.class)), i81.a(new lm0() { // from class: qe2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.o1(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(UniversalRequestDataSource.class)), i81.a(new lm0() { // from class: re2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.R1(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(WebviewConfigurationDataSource.class)), i81.a(new lm0() { // from class: se2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.P2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(OmidManager.class)), i81.a(new lm0() { // from class: te2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.B0();
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(SDKPropertiesManager.class)), i81.a(new lm0() { // from class: ue2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.h();
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(StorageManager.class)), i81.a(new lm0() { // from class: ve2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.w();
            }
        }));
        servicesRegistry.updateService(new ServiceKey(NAMED_OPTIMISTIC_SCOPE, g12.b(o20.class)), i81.a(new lm0() { // from class: we2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.T(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey(NAMED_DEVICE_INFO_SCOPE, g12.b(o20.class)), i81.a(new lm0() { // from class: ye2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.s0(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(WarmNonInitSignals.class)), i81.a(new lm0() { // from class: ze2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.t0(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(OptimisticInitializationManager.class)), i81.a(new lm0() { // from class: bf2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.O2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(BillingClientAdapter.class)), i81.a(new lm0() { // from class: cf2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.w2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(ProductDetailsFetcher.class)), i81.a(new lm0() { // from class: df2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.u2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(TransactionEventManager.class)), i81.a(new lm0() { // from class: ef2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.p0(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(AdRepository.class)), i81.a(new lm0() { // from class: ff2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.u();
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(CacheRepository.class)), i81.a(new lm0() { // from class: gf2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.B1(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetCacheDirectory.class)), i81.a(new lm0() { // from class: hf2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.Z1();
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetAssetFileName.class)), i81.a(new lm0() { // from class: jf2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.R0();
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(CampaignRepository.class)), i81.a(new lm0() { // from class: kf2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.w0(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(DeveloperConsentRepository.class)), i81.a(new lm0() { // from class: lf2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.Y(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(DeviceInfoRepository.class)), i81.a(new lm0() { // from class: nf2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.Q1(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(DiagnosticEventRepository.class)), i81.a(new lm0() { // from class: of2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.O0(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(LegacyUserConsentRepository.class)), i81.a(new lm0() { // from class: pf2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.I(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(MediationProviderParser.class)), i81.a(new lm0() { // from class: qf2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.G0();
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(MediationInfoConverter.class)), i81.a(new lm0() { // from class: rf2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.g3(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(MediationRepository.class)), i81.a(new lm0() { // from class: sf2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.Y1(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(OpenMeasurementRepository.class)), i81.a(new lm0() { // from class: uf2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.a1(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(SessionRepository.class)), i81.a(new lm0() { // from class: vf2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.a2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(TransactionEventRepository.class)), i81.a(new lm0() { // from class: wf2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.B2();
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(AdRevenueRepository.class)), i81.a(new lm0() { // from class: xf2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.C1();
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(OperativeEventRepository.class)), i81.a(new lm0() { // from class: zf2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.U1();
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(ExecuteAdViewerRequest.class)), i81.a(new lm0() { // from class: ag2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.v(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetByteStringId.class)), i81.a(new lm0() { // from class: bg2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.H0();
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(AndroidScreenshotUploader.class)), i81.a(new lm0() { // from class: cg2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.K3(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(WebViewScreenCapture.class)), i81.a(new lm0() { // from class: dg2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.H(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(IntentCreation.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: fg2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.q1();
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(HandleOpenUrl.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: gg2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.x2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(Refresh.class)), i81.a(new lm0() { // from class: hg2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.c(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(SendAdViewerRequest.class)), i81.a(new lm0() { // from class: ig2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.C(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(CacheAssets.class)), i81.a(new lm0() { // from class: jg2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.u1(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(AdRefresh.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: nh2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.r3(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(SendDiagnosticEvent.class)), i81.a(new lm0() { // from class: yh2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.Y0(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(SendWebViewClientErrorDiagnostics.class)), i81.a(new lm0() { // from class: ji2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.g1(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(Show.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: ui2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.Y2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(CacheFile.class)), i81.a(new lm0() { // from class: fj2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.E3(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(CleanAssets.class)), i81.a(new lm0() { // from class: qj2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.f0(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetAdObject.class)), i81.a(new lm0() { // from class: qa2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.E(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetHeaderBiddingToken.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: bb2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.l(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(BuildHeaderBiddingToken.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: mb2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.I0(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(TokenNumberProvider.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: xb2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.D3(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetInitializationData.class)), i81.a(new lm0() { // from class: tc2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.i1(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(MediationInitBlobMetadataReader.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: ed2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.F2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetInitializationRequestPayload.class)), i81.a(new lm0() { // from class: pd2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.E1(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetInitializationState.class)), i81.a(new lm0() { // from class: ae2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.r1(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetIsFileCache.class)), i81.a(new lm0() { // from class: le2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.f1(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(SetInitializationState.class)), i81.a(new lm0() { // from class: xe2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.N(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey(NAMED_AD_REQ, g12.b(GetRequestPolicy.class)), i81.a(new lm0() { // from class: if2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.j2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetAdDataRefreshRequest.class)), i81.a(new lm0() { // from class: tf2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.K(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetAdViewerRequest.class)), i81.a(new lm0() { // from class: eg2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.q3(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetAdPlayerConfigRequest.class)), i81.a(new lm0() { // from class: lg2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.i0(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(AndroidGetAdPlayerContext.class)), i81.a(new lm0() { // from class: ng2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.k1(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetAdRequest.class)), i81.a(new lm0() { // from class: og2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.v0(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetClientInfo.class)), i81.a(new lm0() { // from class: pg2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.V0(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetInitializationCompletedRequest.class)), i81.a(new lm0() { // from class: qg2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.S2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetInitializationRequest.class)), i81.a(new lm0() { // from class: sg2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.D2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetLimitedSessionToken.class)), i81.a(new lm0() { // from class: tg2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.j(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetOpenGLRendererInfo.class)), i81.a(new lm0() { // from class: ug2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.L2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetSharedDataTimestamps.class)), i81.a(new lm0() { // from class: vg2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.O(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetUniversalRequestCommonAttributes.class)), i81.a(new lm0() { // from class: wg2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.y(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetUniversalRequestForPayLoad.class)), i81.a(new lm0() { // from class: xg2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.K2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetUniversalRequestSharedData.class)), i81.a(new lm0() { // from class: zg2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.x0(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetCachedAsset.class)), i81.a(new lm0() { // from class: ah2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.n3(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetWebViewBridgeUseCase.class)), i81.a(new lm0() { // from class: bh2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.X0(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey(NAMED_INIT_REQ, g12.b(GetRequestPolicy.class)), i81.a(new lm0() { // from class: dh2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.E2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetLatestWebViewConfiguration.class)), i81.a(new lm0() { // from class: eh2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.p(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey(NAMED_OPERATIVE_REQ, g12.b(GetRequestPolicy.class)), i81.a(new lm0() { // from class: fh2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.c1(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey(NAMED_OTHER_REQ, g12.b(GetRequestPolicy.class)), i81.a(new lm0() { // from class: gh2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.r2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetPrivacyUpdateRequest.class)), i81.a(new lm0() { // from class: hh2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.i(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetInitModuleListeners.class)), i81.a(new lm0() { // from class: ih2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.V1(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetIsModulesInitEnabled.class)), i81.a(new lm0() { // from class: jh2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.h3(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(DeliverModuleConfigs.class)), i81.a(new lm0() { // from class: lh2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.i3(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(HandleGatewayInitializationResponse.class)), i81.a(new lm0() { // from class: mh2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.i2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(UpdateAdQualitySessionToken.class)), i81.a(new lm0() { // from class: oh2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.E0(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(HandleGatewayUniversalResponse.class)), i81.a(new lm0() { // from class: ph2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.k(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(WebViewProbe.class)), i81.a(new lm0() { // from class: qh2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.U0(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(InitializeBoldSDK.class)), i81.a(new lm0() { // from class: rh2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.e(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(LegacyShowUseCase.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: sh2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.W2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(SendPrivacyUpdateRequest.class)), i81.a(new lm0() { // from class: th2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.d3(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(TriggerInitializationCompletedRequest.class)), i81.a(new lm0() { // from class: uh2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.v1(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(TriggerInitializeListener.class)), i81.a(new lm0() { // from class: vh2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.o3(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(DiagnosticEventObserver.class)), i81.a(new lm0() { // from class: xh2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.M(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(EventObservers.class)), i81.a(new lm0() { // from class: zh2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.w3(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetTransactionData.class)), i81.a(new lm0() { // from class: ai2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.p2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetTransactionRequest.class)), i81.a(new lm0() { // from class: bi2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.o0(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetAdRevenueEventData.class)), i81.a(new lm0() { // from class: ci2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.l0();
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(HandleAdRevenueEvent.class)), i81.a(new lm0() { // from class: di2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.b1(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetDiagnosticEventBatchRequest.class)), i81.a(new lm0() { // from class: ei2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.e3();
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetDiagnosticEventRequest.class)), i81.a(new lm0() { // from class: fi2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.J1(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetOperativeEventApi.class)), i81.a(new lm0() { // from class: gi2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.z1(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetOperativeEventRequest.class)), i81.a(new lm0() { // from class: hi2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.h2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(HandleGatewayEventResponse.class)), i81.a(new lm0() { // from class: ki2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.P1();
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(OperativeEventObserver.class)), i81.a(new lm0() { // from class: li2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.v3(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(TransactionEventObserver.class)), i81.a(new lm0() { // from class: mi2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.V2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(AdRevenueObserver.class)), i81.a(new lm0() { // from class: ni2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.j0(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(LifecycleEventObserver.class)), i81.a(new lm0() { // from class: oi2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.q0(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(AppLovinCommunicatorBridge.class)), i81.a(new lm0() { // from class: pi2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.I3(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(MaxAdRevenueCommunicatorProxyFactory.class)), i81.a(new lm0() { // from class: qi2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.l1(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(MaxAdRevenueListener.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: ri2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.D(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(MaxAdRevenueObserver.class)), i81.a(new lm0() { // from class: si2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.P(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(UniversalRequestTtlValidator.class)), i81.a(new lm0() { // from class: ti2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.p3();
            }
        }));
        servicesRegistry.updateService(new ServiceKey("universal", g12.b(UniversalRequestEventSender.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: wi2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.V(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey(DIAGNOSTICS_EVENT_SENDER, g12.b(UniversalRequestEventSender.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: xi2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.F3(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey(OPERATIVE_EVENT_SENDER, g12.b(UniversalRequestEventSender.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: yi2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.N0(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(OmFinishSession.class)), i81.a(new lm0() { // from class: zi2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.G(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(OmImpressionOccurred.class)), i81.a(new lm0() { // from class: aj2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.q(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(AndroidOmInteraction.class)), i81.a(new lm0() { // from class: bj2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.a3(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetOmData.class)), i81.a(new lm0() { // from class: cj2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.p1(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(IsOMActivated.class)), i81.a(new lm0() { // from class: dj2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.t1(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(InitializeOMSDK.class)), i81.a(new lm0() { // from class: ej2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.G1(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(InitializeAdQuality.class)), i81.a(new lm0() { // from class: gj2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.H2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(CoherenceLibraryManager.class)), i81.a(new lm0() { // from class: ij2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.H3(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey(DEV_CONSENT_PRIVACY_RULES, g12.b(FlattenerRulesUseCase.class)), i81.a(new lm0() { // from class: jj2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.G2();
            }
        }));
        servicesRegistry.updateService(new ServiceKey(LEGACY_PRIVACY_RULES, g12.b(FlattenerRulesUseCase.class)), i81.a(new lm0() { // from class: kj2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.d1();
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(BackgroundWorker.class)), i81.a(new lm0() { // from class: lj2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.Z2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(DiagnosticEventRequestWorkModifier.class)), i81.a(new lm0() { // from class: mj2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.T0(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GatewayClient.class)), i81.a(new lm0() { // from class: nj2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.B3(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey(NAMED_SDK, g12.b(i20.class)), i81.a(new lm0() { // from class: oj2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.k2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(VolumeChange.class)), i81.a(new lm0() { // from class: pj2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.B();
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(StoreMonitor.class)), i81.a(new lm0() { // from class: ga2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.n1(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(StoreExceptionHandler.class)), i81.a(new lm0() { // from class: ha2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.o2();
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(AndroidAttribution.class)), i81.a(new lm0() { // from class: ja2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.X(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(AdPlayerScope.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: ka2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.a(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(AndroidGetWebViewContainerUseCase.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: la2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.J3(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(Load.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: ma2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.z2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(AwaitInitialization.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: na2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.t3(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetAsyncHeaderBiddingToken.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: oa2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.M1(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(DisplayRecovererFactory.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: pa2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.C2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetAdPlayer.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: ra2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.X2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(CacheWebViewAssets.class)), i81.a(new lm0() { // from class: sa2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.x1(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(HandleGatewayAdResponse.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: ta2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.n(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(HandleInvocationsFromAdViewer.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: wa2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.y2();
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(LegacyLoadUseCase.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: xa2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.v2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(WebViewLessLoadStrategy.class)), i81.a(new lm0() { // from class: ya2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.s1(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(WebViewPool.class)), i81.a(new lm0() { // from class: za2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.M0(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(PooledWebViewContainerFactory.class)), i81.a(new lm0() { // from class: ab2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.M2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(PreShowWebViewStrategy.class)), i81.a(new lm0() { // from class: cb2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.n2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(SafeCallbackInvoke.class)), i81.a(new lm0() { // from class: db2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.b3(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(CoroutineTimer.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: eb2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.A0(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(SetGameId.class)), i81.a(new lm0() { // from class: fb2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.Q0(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetGameId.class)), i81.a(new lm0() { // from class: gb2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.u0(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(ValidateGameId.class)), i81.a(new lm0() { // from class: ib2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.x3(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(ValidateExtrasSize.class)), i81.a(new lm0() { // from class: jb2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.u3(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(ShouldUseLazyStaticDeviceInfo.class)), i81.a(new lm0() { // from class: kb2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.I2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(ShouldUseFastInit.class)), i81.a(new lm0() { // from class: lb2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.A(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(ShouldAllowInitialization.class)), i81.a(new lm0() { // from class: nb2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.z3(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(CheckForGameIdAndTestModeChanges.class)), i81.a(new lm0() { // from class: ob2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.s2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(DownloadPriorityQueue.class)), i81.a(new lm0() { // from class: pb2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.m(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(CleanupDirectory.class)), i81.a(new lm0() { // from class: qb2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.s(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(FocusRepository.class)), i81.a(new lm0() { // from class: rb2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.L3(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(AndroidGetIsAdActivity.class)), i81.a(new lm0() { // from class: sb2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.F1(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(AndroidGetLifecycleFlow.class)), i81.a(new lm0() { // from class: ub2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.H1(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(AndroidHandleFocusCounters.class)), i81.a(new lm0() { // from class: vb2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.d2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(OfferwallAdapterBridge.class)), i81.a(new lm0() { // from class: wb2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.k3(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(OfferwallManager.class)), i81.a(new lm0() { // from class: yb2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.d(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(LoadOfferwallAd.class)), i81.a(new lm0() { // from class: zb2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.W1(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetIsOfferwallAdReady.class)), i81.a(new lm0() { // from class: ac2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.k0(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(FIdDataSource.class)), i81.a(new lm0() { // from class: bc2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.l3(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(FIdExistenceDataSource.class)), i81.a(new lm0() { // from class: cc2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.h0();
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(AdQualityVersionDataSource.class)), i81.a(new lm0() { // from class: dc2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.S0(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(CleanUpWhenOpportunityExpires.class)), i81.a(new lm0() { // from class: ec2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.m2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(OrientationRepository.class)), i81.a(new lm0() { // from class: gc2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.c2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(AccelerometerRepository.class)), i81.a(new lm0() { // from class: hc2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.e1(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(AndroidAppSetIdDataSource.class)), i81.a(new lm0() { // from class: jc2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.R2(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(AndroidUnityInfoDataSource.class)), i81.a(new lm0() { // from class: kc2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.N1();
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(InstallReferrerDataSource.class)), i81.a(new lm0() { // from class: lc2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.T1(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GoogleAppIdDataSource.class)), i81.a(new lm0() { // from class: mc2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.b(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(ModuleInitParamsDataSource.class)), i81.a(new lm0() { // from class: nc2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.W0(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(HandleDebugSettings.class)), i81.a(new lm0() { // from class: oc2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.Z();
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(Logger.class)), i81.a(new lm0() { // from class: pc2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.L0(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(IsBillingClientAvailable.class)), i81.a(new lm0() { // from class: qc2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.S();
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(UnityBootConfigDataSource.class)), i81.a(new lm0() { // from class: sc2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.f3(servicesRegistry);
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(GetSafeguardedInitializationPolicy.class)), i81.a(new lm0() { // from class: uc2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.J();
            }
        }));
        servicesRegistry.updateService(new ServiceKey("", g12.b(RequestUrlFactory.class)), ServiceFactoryKt.factoryOf(new lm0() { // from class: vc2
            @Override // defpackage.lm0
            public final Object invoke() {
                return ServiceProvider.L(servicesRegistry);
            }
        }));
        return j03.a;
    }

    public static GetLimitedSessionToken j(ServicesRegistry servicesRegistry) {
        return new AndroidGetLimitedSessionToken((DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(DeviceInfoRepository.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))), (MediationRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(MediationRepository.class))));
    }

    public static AdRevenueObserver j0(ServicesRegistry servicesRegistry) {
        return new AdRevenueObserver((GetUniversalRequestForPayLoad) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetUniversalRequestForPayLoad.class))), (o20) servicesRegistry.resolveService(new ServiceKey(NAMED_ILRD_SCOPE, g12.b(o20.class))), (AdRevenueRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(AdRevenueRepository.class))), (GatewayClient) servicesRegistry.resolveService(new ServiceKey("", g12.b(GatewayClient.class))), (GetRequestPolicy) servicesRegistry.resolveService(new ServiceKey(NAMED_OTHER_REQ, g12.b(GetRequestPolicy.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", g12.b(Logger.class))));
    }

    public static n40 j1(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.nativeConfigurationDataStore((Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))), (h20) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, g12.b(h20.class))));
    }

    public static GetRequestPolicy j2(ServicesRegistry servicesRegistry) {
        return new AndroidGetAdRequestPolicy((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))));
    }

    public static ByteStringDataSource j3(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.privacyDataStore((n40) servicesRegistry.resolveService(new ServiceKey(DATA_STORE_PRIVACY, g12.b(n40.class))));
    }

    public static HandleGatewayUniversalResponse k(ServicesRegistry servicesRegistry) {
        return new AndroidHandleGatewayUniversalResponse((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))), (DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(DeviceInfoRepository.class))), (AndroidAppSetIdDataSource) servicesRegistry.resolveService(new ServiceKey("", g12.b(AndroidAppSetIdDataSource.class))), (UpdateAdQualitySessionToken) servicesRegistry.resolveService(new ServiceKey("", g12.b(UpdateAdQualitySessionToken.class))));
    }

    public static GetIsOfferwallAdReady k0(ServicesRegistry servicesRegistry) {
        return new GetIsOfferwallAdReady((OfferwallManager) servicesRegistry.resolveService(new ServiceKey("", g12.b(OfferwallManager.class))));
    }

    public static AndroidGetAdPlayerContext k1(ServicesRegistry servicesRegistry) {
        return new AndroidGetAdPlayerContext((DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(DeviceInfoRepository.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))));
    }

    public static i20 k2(ServicesRegistry servicesRegistry) {
        return new SDKErrorHandler((h20) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, g12.b(h20.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static OfferwallAdapterBridge k3(ServicesRegistry servicesRegistry) {
        return new OfferwallAdapterBridge((o20) servicesRegistry.resolveService(new ServiceKey(NAMED_OFFERWALL_SCOPE, g12.b(o20.class))), null, 2, 0 == true ? 1 : 0);
    }

    public static GetHeaderBiddingToken l(ServicesRegistry servicesRegistry) {
        return new CommonGetHeaderBiddingToken((BuildHeaderBiddingToken) servicesRegistry.resolveService(new ServiceKey("", g12.b(BuildHeaderBiddingToken.class))));
    }

    public static GetAdRevenueEventData l0() {
        return new AndroidGetAdRevenueEventData();
    }

    public static MaxAdRevenueCommunicatorProxyFactory l1(ServicesRegistry servicesRegistry) {
        return new MaxAdRevenueCommunicatorProxyFactory((Logger) servicesRegistry.resolveService(new ServiceKey("", g12.b(Logger.class))));
    }

    public static h20 l2(UnityAdsModule unityAdsModule) {
        return unityAdsModule.defaultDispatcher();
    }

    public static FIdDataSource l3(ServicesRegistry servicesRegistry) {
        return new CachedFIdDataSource((h20) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, g12.b(h20.class))), new AndroidFIdDataSource((Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class)))));
    }

    public static DownloadPriorityQueue m(ServicesRegistry servicesRegistry) {
        return new DownloadPriorityQueue((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))));
    }

    public static CacheDataSource m0(ServicesRegistry servicesRegistry) {
        return new AndroidRemoteCacheDataSource((h20) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, g12.b(h20.class))), (CreateFile) servicesRegistry.resolveService(new ServiceKey("", g12.b(CreateFile.class))), (GetFileExtensionFromUrl) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetFileExtensionFromUrl.class))), (HttpClientProvider) servicesRegistry.resolveService(new ServiceKey("", g12.b(HttpClientProvider.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))));
    }

    public static o20 m1(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.omidCoroutineScope((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey("", g12.b(ISDKDispatchers.class))), (i20) servicesRegistry.resolveService(new ServiceKey(NAMED_SDK, g12.b(i20.class))), (b21) servicesRegistry.resolveService(new ServiceKey(NAMED_PUBLIC_JOB, g12.b(b21.class))));
    }

    public static CleanUpWhenOpportunityExpires m2(ServicesRegistry servicesRegistry) {
        return new CleanUpWhenOpportunityExpires((h20) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, g12.b(h20.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", g12.b(Logger.class))), (PreShowWebViewStrategy) servicesRegistry.resolveService(new ServiceKey("", g12.b(PreShowWebViewStrategy.class))));
    }

    public static JsonStorage m3(UnityAdsModule unityAdsModule) {
        return unityAdsModule.memoryJsonStorage();
    }

    public static HandleGatewayAdResponse n(ServicesRegistry servicesRegistry) {
        return new AndroidHandleGatewayAdResponse((AdRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(AdRepository.class))), (AndroidGetWebViewContainerUseCase) servicesRegistry.resolveService(new ServiceKey("", g12.b(AndroidGetWebViewContainerUseCase.class))), (GetWebViewBridgeUseCase) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetWebViewBridgeUseCase.class))), (DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(DeviceInfoRepository.class))), (HandleInvocationsFromAdViewer) servicesRegistry.resolveService(new ServiceKey("", g12.b(HandleInvocationsFromAdViewer.class))), (CampaignRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(CampaignRepository.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))), (GetOperativeEventApi) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetOperativeEventApi.class))), (GetLatestWebViewConfiguration) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetLatestWebViewConfiguration.class))), (AdPlayerScope) servicesRegistry.resolveService(new ServiceKey("", g12.b(AdPlayerScope.class))), (GetAdPlayer) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetAdPlayer.class))), (CacheWebViewAssets) servicesRegistry.resolveService(new ServiceKey("", g12.b(CacheWebViewAssets.class))), (WebViewLessLoadStrategy) servicesRegistry.resolveService(new ServiceKey("", g12.b(WebViewLessLoadStrategy.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))), (PreShowWebViewStrategy) servicesRegistry.resolveService(new ServiceKey("", g12.b(PreShowWebViewStrategy.class))));
    }

    public static o20 n0(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.offerwallSignalsCoroutineScope((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey("", g12.b(ISDKDispatchers.class))), (i20) servicesRegistry.resolveService(new ServiceKey(NAMED_SDK, g12.b(i20.class))), (b21) servicesRegistry.resolveService(new ServiceKey(NAMED_PUBLIC_JOB, g12.b(b21.class))));
    }

    public static StoreMonitor n1(ServicesRegistry servicesRegistry) {
        return new StoreMonitor((StoreExceptionHandler) servicesRegistry.resolveService(new ServiceKey("", g12.b(StoreExceptionHandler.class))));
    }

    public static PreShowWebViewStrategy n2(ServicesRegistry servicesRegistry) {
        NativeConfigurationOuterClass.FeatureFlags featureFlags = ((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class)))).getNativeConfiguration().getFeatureFlags();
        int webviewPoolSize = featureFlags.getWebviewPoolSize();
        if (webviewPoolSize <= 0) {
            webviewPoolSize = 2;
        }
        NativeConfigurationOuterClass.PreShowWebViewStrategy preShowWebviewStrategy = featureFlags.getPreShowWebviewStrategy();
        int i = preShowWebviewStrategy == null ? -1 : WhenMappings.$EnumSwitchMapping$0[preShowWebviewStrategy.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? new DisabledPreShowStrategy((AndroidGetWebViewContainerUseCase) servicesRegistry.resolveService(new ServiceKey("", g12.b(AndroidGetWebViewContainerUseCase.class)))) : new PoolPreloadOnLoadStrategy((WebViewPool) servicesRegistry.resolveService(new ServiceKey("", g12.b(WebViewPool.class))), webviewPoolSize, (PooledWebViewContainerFactory) servicesRegistry.resolveService(new ServiceKey("", g12.b(PooledWebViewContainerFactory.class)))) : new PoolAcquireAtShowStrategy((WebViewPool) servicesRegistry.resolveService(new ServiceKey("", g12.b(WebViewPool.class))), webviewPoolSize, (PooledWebViewContainerFactory) servicesRegistry.resolveService(new ServiceKey("", g12.b(PooledWebViewContainerFactory.class)))) : new EagerPreloadOnLoadStrategy((AndroidGetWebViewContainerUseCase) servicesRegistry.resolveService(new ServiceKey("", g12.b(AndroidGetWebViewContainerUseCase.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", g12.b(Logger.class))));
    }

    public static GetCachedAsset n3(ServicesRegistry servicesRegistry) {
        return new GetCachedAsset((CacheRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(CacheRepository.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))), (Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))), (CacheWebViewAssets) servicesRegistry.resolveService(new ServiceKey("", g12.b(CacheWebViewAssets.class))), (GetAssetFileName) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetAssetFileName.class))));
    }

    public static HttpClientProvider o(ServicesRegistry servicesRegistry) {
        return new AndroidHttpClientProvider((ISDKDispatchers) servicesRegistry.resolveService(new ServiceKey("", g12.b(ISDKDispatchers.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))), (Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))), (CronetEngineBuilderFactory) servicesRegistry.resolveService(new ServiceKey("", g12.b(CronetEngineBuilderFactory.class))), (MediationTraitsMetadataReader) servicesRegistry.resolveService(new ServiceKey("", g12.b(MediationTraitsMetadataReader.class))), (IsCronetFallbackAvailable) servicesRegistry.resolveService(new ServiceKey("", g12.b(IsCronetFallbackAvailable.class))));
    }

    public static GetTransactionRequest o0(ServicesRegistry servicesRegistry) {
        return new CommonGetTransactionRequest((DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(DeviceInfoRepository.class))));
    }

    public static l40 o1(ServicesRegistry servicesRegistry) {
        return new FetchGLInfoDataMigration((GetOpenGLRendererInfo) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetOpenGLRendererInfo.class))));
    }

    public static StoreExceptionHandler o2() {
        return new GatewayStoreExceptionHandler();
    }

    public static TriggerInitializeListener o3(ServicesRegistry servicesRegistry) {
        return new TriggerInitializeListener((h20) servicesRegistry.resolveService(new ServiceKey(MAIN_DISPATCHER, g12.b(h20.class))));
    }

    public static GetLatestWebViewConfiguration p(ServicesRegistry servicesRegistry) {
        return new GetLatestWebViewConfiguration((WebviewConfigurationDataSource) servicesRegistry.resolveService(new ServiceKey("", g12.b(WebviewConfigurationDataSource.class))));
    }

    public static TransactionEventManager p0(ServicesRegistry servicesRegistry) {
        return new TransactionEventManager((o20) servicesRegistry.resolveService(new ServiceKey(NAMED_TRANSACTION_SCOPE, g12.b(o20.class))), (BillingClientAdapter) servicesRegistry.resolveService(new ServiceKey("", g12.b(BillingClientAdapter.class))), (GetTransactionData) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetTransactionData.class))), (GetTransactionRequest) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetTransactionRequest.class))), (TransactionEventRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(TransactionEventRepository.class))), (ByteStringDataSource) servicesRegistry.resolveService(new ServiceKey(DATA_STORE_IAP_TRANSACTION, g12.b(ByteStringDataSource.class))), (IsBillingClientAvailable) servicesRegistry.resolveService(new ServiceKey("", g12.b(IsBillingClientAvailable.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))), (ProductDetailsFetcher) servicesRegistry.resolveService(new ServiceKey("", g12.b(ProductDetailsFetcher.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", g12.b(Logger.class))));
    }

    public static GetOmData p1(ServicesRegistry servicesRegistry) {
        return new CommonGetOmData((OpenMeasurementRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(OpenMeasurementRepository.class))));
    }

    public static GetTransactionData p2(ServicesRegistry servicesRegistry) {
        return new AndroidGetTransactionData((GetByteStringId) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetByteStringId.class))));
    }

    public static UniversalRequestTtlValidator p3() {
        return new CommonUniversalRequestTtlValidator();
    }

    public static OmImpressionOccurred q(ServicesRegistry servicesRegistry) {
        return new AndroidOmImpressionOccurred((OpenMeasurementRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(OpenMeasurementRepository.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))));
    }

    public static LifecycleEventObserver q0(ServicesRegistry servicesRegistry) {
        return new LifecycleEventObserver((GetUniversalRequestForPayLoad) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetUniversalRequestForPayLoad.class))), (o20) servicesRegistry.resolveService(new ServiceKey(NAMED_LIFECYCLE_SCOPE, g12.b(o20.class))), (LifecycleDataSource) servicesRegistry.resolveService(new ServiceKey("", g12.b(LifecycleDataSource.class))), (DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(DeviceInfoRepository.class))), (GatewayClient) servicesRegistry.resolveService(new ServiceKey("", g12.b(GatewayClient.class))), (GetRequestPolicy) servicesRegistry.resolveService(new ServiceKey(NAMED_OTHER_REQ, g12.b(GetRequestPolicy.class))), (GetByteStringId) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetByteStringId.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", g12.b(Logger.class))));
    }

    public static IntentCreation q1() {
        return new AndroidIntentCreation();
    }

    public static StaticDeviceInfoDataSource q2(ServicesRegistry servicesRegistry) {
        return new AndroidStaticDeviceInfoDataSource((Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))), (ByteStringDataSource) servicesRegistry.resolveService(new ServiceKey(DATA_STORE_GL_INFO, g12.b(ByteStringDataSource.class))), (AnalyticsDataSource) servicesRegistry.resolveService(new ServiceKey("", g12.b(AnalyticsDataSource.class))), (StoreDataSource) servicesRegistry.resolveService(new ServiceKey("", g12.b(StoreDataSource.class))), (UnityBootConfigDataSource) servicesRegistry.resolveService(new ServiceKey("", g12.b(UnityBootConfigDataSource.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", g12.b(Logger.class))), (ShouldUseLazyStaticDeviceInfo) servicesRegistry.resolveService(new ServiceKey("", g12.b(ShouldUseLazyStaticDeviceInfo.class))));
    }

    public static GetAdViewerRequest q3(ServicesRegistry servicesRegistry) {
        return new AndroidGetAdViewerRequest((GetUniversalRequestForPayLoad) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetUniversalRequestForPayLoad.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))), (DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(DeviceInfoRepository.class))), (CampaignRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(CampaignRepository.class))));
    }

    public static n40 r(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.webViewConfigurationDataStore((Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))), (h20) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, g12.b(h20.class))));
    }

    public static ByteStringDataSource r0(UnityAdsModule unityAdsModule, ServicesRegistry servicesRegistry) {
        return unityAdsModule.iapTransactionDataStore((n40) servicesRegistry.resolveService(new ServiceKey(DATA_STORE_IAP_TRANSACTION, g12.b(n40.class))));
    }

    public static GetInitializationState r1(ServicesRegistry servicesRegistry) {
        return new CommonGetInitializationState((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))), (SDKPropertiesManager) servicesRegistry.resolveService(new ServiceKey("", g12.b(SDKPropertiesManager.class))));
    }

    public static GetRequestPolicy r2(ServicesRegistry servicesRegistry) {
        return new GetOtherRequestPolicy((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))));
    }

    public static AdRefresh r3(ServicesRegistry servicesRegistry) {
        return new AndroidAdRefresh((AdRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(AdRepository.class))), (CacheAssets) servicesRegistry.resolveService(new ServiceKey("", g12.b(CacheAssets.class))), (Refresh) servicesRegistry.resolveService(new ServiceKey("", g12.b(Refresh.class))));
    }

    public static CleanupDirectory s(ServicesRegistry servicesRegistry) {
        return new CleanupDirectory((Logger) servicesRegistry.resolveService(new ServiceKey("", g12.b(Logger.class))));
    }

    public static o20 s0(ServicesRegistry servicesRegistry) {
        return p20.a(((h20) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, g12.b(h20.class)))).plus(at2.b(null, 1, null)).plus(new m20(NAMED_DEVICE_INFO_SCOPE)).plus((a20) servicesRegistry.resolveService(new ServiceKey(NAMED_SDK, g12.b(i20.class)))));
    }

    public static WebViewLessLoadStrategy s1(ServicesRegistry servicesRegistry) {
        return new AndroidWebViewLessLoadStrategy((AdRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(AdRepository.class))), (CampaignRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(CampaignRepository.class))), (CacheAssets) servicesRegistry.resolveService(new ServiceKey("", g12.b(CacheAssets.class))), (AdRefresh) servicesRegistry.resolveService(new ServiceKey("", g12.b(AdRefresh.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))));
    }

    public static CheckForGameIdAndTestModeChanges s2(ServicesRegistry servicesRegistry) {
        return new CommonCheckForGameIdAndTestModeChanges((GetGameId) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetGameId.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))));
    }

    public static PrivacyDeviceInfoDataSource s3(ServicesRegistry servicesRegistry) {
        return new AndroidPrivacyDeviceInfoDataSource((Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))), (FIdDataSource) servicesRegistry.resolveService(new ServiceKey("", g12.b(FIdDataSource.class))), (AndroidAppSetIdDataSource) servicesRegistry.resolveService(new ServiceKey("", g12.b(AndroidAppSetIdDataSource.class))));
    }

    public static h20 t(UnityAdsModule unityAdsModule) {
        return unityAdsModule.ioDispatcher();
    }

    public static WarmNonInitSignals t0(ServicesRegistry servicesRegistry) {
        return new AndroidWarmNonInitSignals((o20) servicesRegistry.resolveService(new ServiceKey(NAMED_DEVICE_INFO_SCOPE, g12.b(o20.class))), (h20) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, g12.b(h20.class))), (PrivacyDeviceInfoDataSource) servicesRegistry.resolveService(new ServiceKey("", g12.b(PrivacyDeviceInfoDataSource.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", g12.b(Logger.class))));
    }

    public static IsOMActivated t1(ServicesRegistry servicesRegistry) {
        return new CommonIsOMActivated((OpenMeasurementRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(OpenMeasurementRepository.class))));
    }

    public static CacheDataSource t2(ServicesRegistry servicesRegistry) {
        return new AndroidLocalCacheDataSource((CreateFile) servicesRegistry.resolveService(new ServiceKey("", g12.b(CreateFile.class))), (GetFileExtensionFromUrl) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetFileExtensionFromUrl.class))));
    }

    public static AwaitInitialization t3(ServicesRegistry servicesRegistry) {
        return new CommonAwaitInitialization((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))));
    }

    public static AdRepository u() {
        return new AndroidAdRepository();
    }

    public static GetGameId u0(ServicesRegistry servicesRegistry) {
        return new CommonGetGameId((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))));
    }

    public static CacheAssets u1(ServicesRegistry servicesRegistry) {
        return new AndroidCacheAssets((o20) servicesRegistry.resolveService(new ServiceKey(NAMED_LOAD_SCOPE, g12.b(o20.class))), (CacheFile) servicesRegistry.resolveService(new ServiceKey("", g12.b(CacheFile.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))));
    }

    public static ProductDetailsFetcher u2(ServicesRegistry servicesRegistry) {
        return new ProductDetailsFetcherWithFallback(new CommonProductDetailsFetcher((BillingClientAdapter) servicesRegistry.resolveService(new ServiceKey("", g12.b(BillingClientAdapter.class))), "inapp"), new CommonProductDetailsFetcher((BillingClientAdapter) servicesRegistry.resolveService(new ServiceKey("", g12.b(BillingClientAdapter.class))), "subs"));
    }

    public static ValidateExtrasSize u3(ServicesRegistry servicesRegistry) {
        return new ValidateExtrasSize((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))));
    }

    public static ExecuteAdViewerRequest v(ServicesRegistry servicesRegistry) {
        return new AndroidExecuteAdViewerRequest((h20) servicesRegistry.resolveService(new ServiceKey(IO_DISPATCHER, g12.b(h20.class))), (HttpClientProvider) servicesRegistry.resolveService(new ServiceKey("", g12.b(HttpClientProvider.class))), (GetCachedAsset) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetCachedAsset.class))));
    }

    public static GetAdRequest v0(ServicesRegistry servicesRegistry) {
        return new AndroidGetAdRequest((GetUniversalRequestForPayLoad) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetUniversalRequestForPayLoad.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))), (DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(DeviceInfoRepository.class))), (CampaignRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(CampaignRepository.class))), (WebviewConfigurationDataSource) servicesRegistry.resolveService(new ServiceKey("", g12.b(WebviewConfigurationDataSource.class))), (TcfRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(TcfRepository.class))));
    }

    public static TriggerInitializationCompletedRequest v1(ServicesRegistry servicesRegistry) {
        return new AndroidTriggerInitializationCompletedRequest((GetInitializationCompletedRequest) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetInitializationCompletedRequest.class))), (GetRequestPolicy) servicesRegistry.resolveService(new ServiceKey(NAMED_INIT_REQ, g12.b(GetRequestPolicy.class))), (GatewayClient) servicesRegistry.resolveService(new ServiceKey("", g12.b(GatewayClient.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))));
    }

    public static LegacyLoadUseCase v2(ServicesRegistry servicesRegistry) {
        return new LegacyLoadUseCase((Load) servicesRegistry.resolveService(new ServiceKey("", g12.b(Load.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))), (GetInitializationState) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetInitializationState.class))), (AwaitInitialization) servicesRegistry.resolveService(new ServiceKey("", g12.b(AwaitInitialization.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))), (AdRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(AdRepository.class))), (SafeCallbackInvoke) servicesRegistry.resolveService(new ServiceKey("", g12.b(SafeCallbackInvoke.class))), (CleanUpWhenOpportunityExpires) servicesRegistry.resolveService(new ServiceKey("", g12.b(CleanUpWhenOpportunityExpires.class))), (Logger) servicesRegistry.resolveService(new ServiceKey("", g12.b(Logger.class))));
    }

    public static OperativeEventObserver v3(ServicesRegistry servicesRegistry) {
        return new OperativeEventObserver((GetUniversalRequestForPayLoad) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetUniversalRequestForPayLoad.class))), (h20) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, g12.b(h20.class))), (OperativeEventRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(OperativeEventRepository.class))), (UniversalRequestDataSource) servicesRegistry.resolveService(new ServiceKey("", g12.b(UniversalRequestDataSource.class))), (BackgroundWorker) servicesRegistry.resolveService(new ServiceKey("", g12.b(BackgroundWorker.class))), (UniversalRequestEventSender) servicesRegistry.resolveService(new ServiceKey(OPERATIVE_EVENT_SENDER, g12.b(UniversalRequestEventSender.class))), (GetRequestPolicy) servicesRegistry.resolveService(new ServiceKey(NAMED_OPERATIVE_REQ, g12.b(GetRequestPolicy.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))));
    }

    public static StorageManager w() {
        return new AndroidStorageManager();
    }

    public static CampaignRepository w0(ServicesRegistry servicesRegistry) {
        return new AndroidCampaignRepository((GetSharedDataTimestamps) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetSharedDataTimestamps.class))));
    }

    public static GameServerIdReader w1(ServicesRegistry servicesRegistry) {
        return new GameServerIdReader((JsonStorage) servicesRegistry.resolveService(new ServiceKey("PUBLIC", g12.b(JsonStorage.class))));
    }

    public static BillingClientAdapter w2(ServicesRegistry servicesRegistry) {
        return new BillingClientAdapterFactory().createBillingClientAdapter((Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))));
    }

    public static EventObservers w3(ServicesRegistry servicesRegistry) {
        return new EventObservers((OperativeEventObserver) servicesRegistry.resolveService(new ServiceKey("", g12.b(OperativeEventObserver.class))), (DiagnosticEventObserver) servicesRegistry.resolveService(new ServiceKey("", g12.b(DiagnosticEventObserver.class))), (TransactionEventObserver) servicesRegistry.resolveService(new ServiceKey("", g12.b(TransactionEventObserver.class))));
    }

    public static IsCronetFallbackAvailable x() {
        return new IsCronetFallbackAvailable(null, 1, null);
    }

    public static GetUniversalRequestSharedData x0(ServicesRegistry servicesRegistry) {
        return new AndroidGetUniversalRequestSharedData((GetSharedDataTimestamps) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetSharedDataTimestamps.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))), (DeviceInfoRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(DeviceInfoRepository.class))), (GetLimitedSessionToken) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetLimitedSessionToken.class))), (DeveloperConsentRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(DeveloperConsentRepository.class))));
    }

    public static CacheWebViewAssets x1(ServicesRegistry servicesRegistry) {
        return new AndroidCacheWebViewAssets((CacheRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(CacheRepository.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))));
    }

    public static HandleOpenUrl x2(ServicesRegistry servicesRegistry) {
        return new AndroidHandleOpenUrl((Context) servicesRegistry.resolveService(new ServiceKey("", g12.b(Context.class))), (IntentCreation) servicesRegistry.resolveService(new ServiceKey("", g12.b(IntentCreation.class))));
    }

    public static ValidateGameId x3(ServicesRegistry servicesRegistry) {
        return new CommonValidateGameId((GetGameId) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetGameId.class))), (SetGameId) servicesRegistry.resolveService(new ServiceKey("", g12.b(SetGameId.class))));
    }

    public static GetUniversalRequestCommonAttributes y(ServicesRegistry servicesRegistry) {
        return new AndroidGetUniversalRequestCommonAttributes((SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))), (CoherenceLibraryManager) servicesRegistry.resolveService(new ServiceKey("", g12.b(CoherenceLibraryManager.class))));
    }

    public static Context y0() {
        return ClientProperties.getApplicationContext();
    }

    public static RemoveUrlQuery y1() {
        return new AndroidRemoveUrlQuery();
    }

    public static HandleInvocationsFromAdViewer y2() {
        return new HandleInvocationsFromAdViewer();
    }

    public static ForegroundDurationReader y3(ServicesRegistry servicesRegistry) {
        AppForegroundDurationObserver appForegroundDurationObserver = new AppForegroundDurationObserver((LifecycleDataSource) servicesRegistry.resolveService(new ServiceKey("", g12.b(LifecycleDataSource.class))), (h20) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, g12.b(h20.class))), null, null, 12, null);
        appForegroundDurationObserver.invoke();
        return appForegroundDurationObserver;
    }

    public static MediationDataSource z(ServicesRegistry servicesRegistry) {
        return new AndroidMediationDataSource((JsonStorage) servicesRegistry.resolveService(new ServiceKey("MEMORY", g12.b(JsonStorage.class))));
    }

    public static TcfDataSource z0() {
        return new AndroidTcfDataSource();
    }

    public static GetOperativeEventApi z1(ServicesRegistry servicesRegistry) {
        return new GetOperativeEventApi((OperativeEventRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(OperativeEventRepository.class))), (GetOperativeEventRequest) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetOperativeEventRequest.class))));
    }

    public static Load z2(ServicesRegistry servicesRegistry) {
        return new AndroidLoad((h20) servicesRegistry.resolveService(new ServiceKey(DEFAULT_DISPATCHER, g12.b(h20.class))), (GetAdRequest) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetAdRequest.class))), (GetAdPlayerConfigRequest) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetAdPlayerConfigRequest.class))), (GetRequestPolicy) servicesRegistry.resolveService(new ServiceKey(NAMED_AD_REQ, g12.b(GetRequestPolicy.class))), (HandleGatewayAdResponse) servicesRegistry.resolveService(new ServiceKey("", g12.b(HandleGatewayAdResponse.class))), (SessionRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(SessionRepository.class))), (GatewayClient) servicesRegistry.resolveService(new ServiceKey("", g12.b(GatewayClient.class))), (AdRepository) servicesRegistry.resolveService(new ServiceKey("", g12.b(AdRepository.class))), (SendDiagnosticEvent) servicesRegistry.resolveService(new ServiceKey("", g12.b(SendDiagnosticEvent.class))), (ValidateExtrasSize) servicesRegistry.resolveService(new ServiceKey("", g12.b(ValidateExtrasSize.class))));
    }

    public static ShouldAllowInitialization z3(ServicesRegistry servicesRegistry) {
        return new CommonShouldAllowInitialization((CheckForGameIdAndTestModeChanges) servicesRegistry.resolveService(new ServiceKey("", g12.b(CheckForGameIdAndTestModeChanges.class))), (GetInitializationState) servicesRegistry.resolveService(new ServiceKey("", g12.b(GetInitializationState.class))), (SetInitializationState) servicesRegistry.resolveService(new ServiceKey("", g12.b(SetInitializationState.class))), (ValidateGameId) servicesRegistry.resolveService(new ServiceKey("", g12.b(ValidateGameId.class))));
    }

    @Override // com.unity3d.services.core.di.IServiceProvider
    public IServicesRegistry getRegistry() {
        return serviceRegistry;
    }

    @Override // com.unity3d.services.core.di.IServiceProvider
    public IServicesRegistry initialize() {
        return ServicesRegistryKt.registry(new nm0() { // from class: fa2
            @Override // defpackage.nm0
            public final Object invoke(Object obj) {
                return ServiceProvider.initialize$lambda$246((ServicesRegistry) obj);
            }
        });
    }
}
