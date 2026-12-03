package com.unity3d.ads.core.data.datasource;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import android.webkit.WebSettings;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import com.unity3d.ads.core.domain.ShouldUseLazyStaticDeviceInfo;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.ads.core.utils.GetExternalStorageDirKt;
import com.unity3d.ads.core.utils.GetMemoryValueFromStringKt;
import com.unity3d.ads.datastore.ByteStringStoreOuterClass;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.device.AdvertisingId;
import com.unity3d.services.core.device.Device;
import com.unity3d.services.core.device.OpenAdvertisingId;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.preferences.AndroidPreferences;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.properties.MadeWithUnityDetector;
import com.unity3d.services.core.properties.SdkProperties;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.as2;
import defpackage.bw;
import defpackage.cj;
import defpackage.d50;
import defpackage.dd1;
import defpackage.es2;
import defpackage.fu;
import defpackage.i12;
import defpackage.i81;
import defpackage.j03;
import defpackage.lm0;
import defpackage.n32;
import defpackage.r10;
import defpackage.r40;
import defpackage.s10;
import defpackage.tg1;
import defpackage.tv;
import defpackage.vz0;
import defpackage.xz0;
import gatewayprotocol.v1.StaticDeviceInfoKt;
import gatewayprotocol.v1.StaticDeviceInfoOuterClass;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.UUID;
import javax.security.auth.x500.X500Principal;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidStaticDeviceInfoDataSource implements StaticDeviceInfoDataSource {
    public static final String ALGORITHM_SHA1 = "SHA-1";
    public static final String APP_VERSION_FAKE = "FakeVersionName";
    public static final String BINARY_SU = "su";
    public static final String CERTIFICATE_TYPE_X509 = "X.509";
    public static final Companion Companion = new Companion(null);
    public static final String ENVIRONMENT_VARIABLE_PATH = "PATH";
    public static final String PLATFORM_ANDROID = "android";
    public static final String STORE_GOOGLE = "google";
    private final X500Principal DEBUG_CERT;
    private final AnalyticsDataSource analyticsDataSource;
    private final g81 baseStaticDeviceInfo$delegate;
    private final g81 cachedAppVersion$delegate;
    private final g81 cachedDiskSpace$delegate;
    private final g81 cachedInstaller$delegate;
    private final g81 cachedRamMemory$delegate;
    private final Context context;
    private volatile StaticDeviceInfoOuterClass.StaticDeviceInfo enrichedStaticDeviceInfo;
    private final ng1 fetchMutex;
    private final ByteStringDataSource glInfoStore;
    private final Logger logger;
    private final StoreDataSource storeDataSource;
    private final UnityBootConfigDataSource unityBootConfigDataSource;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Device.MemoryInfoType.values().length];
            try {
                iArr[Device.MemoryInfoType.TOTAL_MEMORY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Device.MemoryInfoType.FREE_MEMORY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource", f = "AndroidStaticDeviceInfoDataSource.kt", l = {914, Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE}, m = "fetch")
    /* renamed from: com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource$fetch$1, reason: invalid class name */
    public static final class AnonymousClass1 extends s10 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidStaticDeviceInfoDataSource.this.fetch(null, this);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource", f = "AndroidStaticDeviceInfoDataSource.kt", l = {536}, m = "getGPUModel")
    /* renamed from: com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource$getGPUModel$1, reason: invalid class name and case insensitive filesystem */
    public static final class C00761 extends s10 {
        int label;
        /* synthetic */ Object result;

        public C00761(r10 r10Var) {
            super(r10Var);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidStaticDeviceInfoDataSource.this.getGPUModel(this);
        }
    }

    public AndroidStaticDeviceInfoDataSource(Context context, ByteStringDataSource byteStringDataSource, AnalyticsDataSource analyticsDataSource, StoreDataSource storeDataSource, UnityBootConfigDataSource unityBootConfigDataSource, Logger logger, ShouldUseLazyStaticDeviceInfo shouldUseLazyStaticDeviceInfo) {
        context.getClass();
        byteStringDataSource.getClass();
        analyticsDataSource.getClass();
        storeDataSource.getClass();
        unityBootConfigDataSource.getClass();
        logger.getClass();
        shouldUseLazyStaticDeviceInfo.getClass();
        this.context = context;
        this.glInfoStore = byteStringDataSource;
        this.analyticsDataSource = analyticsDataSource;
        this.storeDataSource = storeDataSource;
        this.unityBootConfigDataSource = unityBootConfigDataSource;
        this.logger = logger;
        this.DEBUG_CERT = new X500Principal("CN=Android Debug,O=Android,C=US");
        this.baseStaticDeviceInfo$delegate = i81.a(new lm0() { // from class: xb
            @Override // defpackage.lm0
            public final Object invoke() {
                return AndroidStaticDeviceInfoDataSource.a(this.a);
            }
        });
        this.fetchMutex = tg1.b(false, 1, null);
        this.cachedAppVersion$delegate = i81.a(new lm0() { // from class: yb
            @Override // defpackage.lm0
            public final Object invoke() {
                return AndroidStaticDeviceInfoDataSource.e(this.a);
            }
        });
        this.cachedDiskSpace$delegate = i81.a(new lm0() { // from class: zb
            @Override // defpackage.lm0
            public final Object invoke() {
                return Long.valueOf(AndroidStaticDeviceInfoDataSource.c(this.a));
            }
        });
        this.cachedRamMemory$delegate = i81.a(new lm0() { // from class: ac
            @Override // defpackage.lm0
            public final Object invoke() {
                return Long.valueOf(AndroidStaticDeviceInfoDataSource.b(this.a));
            }
        });
        this.cachedInstaller$delegate = i81.a(new lm0() { // from class: bc
            @Override // defpackage.lm0
            public final Object invoke() {
                return AndroidStaticDeviceInfoDataSource.d(this.a);
            }
        });
        if (shouldUseLazyStaticDeviceInfo.invoke()) {
            return;
        }
        getBaseStaticDeviceInfo();
    }

    public static StaticDeviceInfoOuterClass.StaticDeviceInfo a(AndroidStaticDeviceInfoDataSource androidStaticDeviceInfoDataSource) {
        StaticDeviceInfoKt.Dsl.Companion companion = StaticDeviceInfoKt.Dsl.Companion;
        StaticDeviceInfoOuterClass.StaticDeviceInfo.Builder builderNewBuilder = StaticDeviceInfoOuterClass.StaticDeviceInfo.newBuilder();
        builderNewBuilder.getClass();
        StaticDeviceInfoKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setBundleId(androidStaticDeviceInfoDataSource.getAppName());
        dsl_create.setBundleVersion(androidStaticDeviceInfoDataSource.getBundleVersion());
        dsl_create.setAppDebuggable(androidStaticDeviceInfoDataSource.isAppDebuggable());
        dsl_create.setRooted(androidStaticDeviceInfoDataSource.isRooted());
        dsl_create.setOsVersion(androidStaticDeviceInfoDataSource.getOsVersion());
        dsl_create.setDeviceMake(androidStaticDeviceInfoDataSource.getManufacturer());
        dsl_create.setDeviceModel(androidStaticDeviceInfoDataSource.getModel());
        dsl_create.setWebviewUa(androidStaticDeviceInfoDataSource.getWebViewUserAgent());
        dsl_create.setScreenDensity(androidStaticDeviceInfoDataSource.getScreenDensity());
        dsl_create.setScreenWidth(androidStaticDeviceInfoDataSource.getScreenWidth());
        dsl_create.setScreenHeight(androidStaticDeviceInfoDataSource.getScreenHeight());
        dsl_create.setScreenSize(androidStaticDeviceInfoDataSource.getScreenLayout());
        dsl_create.addAllStores(dsl_create.getStores(), getStores$default(androidStaticDeviceInfoDataSource, null, 1, null));
        dsl_create.setTotalDiskSpace(androidStaticDeviceInfoDataSource.getTotalDiskSpace());
        dsl_create.setTotalDiskSpaceBytes(androidStaticDeviceInfoDataSource.getTotalSpaceBytes(GetExternalStorageDirKt.getExternalStorageDir(androidStaticDeviceInfoDataSource.context)));
        dsl_create.addAllKeyboardLanguages(dsl_create.getKeyboardLanguages(), androidStaticDeviceInfoDataSource.getKeyboardLanguages());
        dsl_create.setTotalRamMemory(androidStaticDeviceInfoDataSource.getTotalRamMemory());
        dsl_create.setCpuModel(androidStaticDeviceInfoDataSource.getCPUModel());
        dsl_create.setCpuCount(androidStaticDeviceInfoDataSource.getCPUCount());
        dsl_create.setAndroid(androidStaticDeviceInfoDataSource.fetchAndroidStaticDeviceInfo());
        dsl_create.setMadeWithUnity(MadeWithUnityDetector.isMadeWithUnity());
        return dsl_create._build();
    }

    public static long b(AndroidStaticDeviceInfoDataSource androidStaticDeviceInfoDataSource) {
        return androidStaticDeviceInfoDataSource.getTotalMemory();
    }

    public static long c(AndroidStaticDeviceInfoDataSource androidStaticDeviceInfoDataSource) {
        return androidStaticDeviceInfoDataSource.getTotalSpace(GetExternalStorageDirKt.getExternalStorageDir(androidStaticDeviceInfoDataSource.context));
    }

    public static String d(AndroidStaticDeviceInfoDataSource androidStaticDeviceInfoDataSource) {
        return androidStaticDeviceInfoDataSource.getInstallerPackageName();
    }

    public static String e(AndroidStaticDeviceInfoDataSource androidStaticDeviceInfoDataSource) {
        return androidStaticDeviceInfoDataSource.getAppVersion();
    }

    private final StaticDeviceInfoOuterClass.StaticDeviceInfo.Android fetchAndroidStaticDeviceInfo() {
        StaticDeviceInfoKt staticDeviceInfoKt = StaticDeviceInfoKt.INSTANCE;
        StaticDeviceInfoKt.AndroidKt.Dsl.Companion companion = StaticDeviceInfoKt.AndroidKt.Dsl.Companion;
        StaticDeviceInfoOuterClass.StaticDeviceInfo.Android.Builder builderNewBuilder = StaticDeviceInfoOuterClass.StaticDeviceInfo.Android.newBuilder();
        builderNewBuilder.getClass();
        StaticDeviceInfoKt.AndroidKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setApiLevel(getApiLevel());
        dsl_create.setVersionCode(getVersionCode());
        dsl_create.setAndroidFingerprint(getFingerprint());
        dsl_create.setAppInstaller(getInstallSource());
        dsl_create.setApkDeveloperSigningCertificateHash(getCertificateFingerprint());
        dsl_create.setBuildBoard(getBoard());
        dsl_create.setBuildBrand(getBrand());
        dsl_create.setBuildDevice(getDevice());
        dsl_create.setBuildDisplay(getDisplay());
        dsl_create.setBuildFingerprint(getFingerprint());
        dsl_create.setBuildHardware(getHardware());
        dsl_create.setBuildHost(getHost());
        dsl_create.setBuildBootloader(getBootloader());
        dsl_create.setBuildProduct(getProduct());
        dsl_create.setExtensionVersion(getExtensionVersion());
        String buildId = getBuildId();
        if (buildId != null) {
            dsl_create.setBuildId(buildId);
        }
        dsl_create.setPhoneType(getPhoneType());
        dsl_create.setSimOperator(getSimOperator());
        dsl_create.setJvmMaxMemory(getJvmMaxMemory());
        return dsl_create._build();
    }

    private final int getApiLevel() {
        return Build.VERSION.SDK_INT;
    }

    private final long getAppStartTime() {
        return SdkProperties.getInitializationTimeEpoch();
    }

    private final String getAppVersion() {
        String packageName = this.context.getPackageName();
        PackageManager packageManager = this.context.getPackageManager();
        try {
            String str = packageManager.getPackageInfo(packageName, 0).versionName == null ? APP_VERSION_FAKE : packageManager.getPackageInfo(packageName, 0).versionName;
            str.getClass();
            return str;
        } catch (PackageManager.NameNotFoundException e) {
            this.logger.error("Error getting package info", e);
            return "";
        }
    }

    private final StaticDeviceInfoOuterClass.StaticDeviceInfo getBaseStaticDeviceInfo() {
        return (StaticDeviceInfoOuterClass.StaticDeviceInfo) this.baseStaticDeviceInfo$delegate.getValue();
    }

    private final long getCPUCount() {
        return Runtime.getRuntime().availableProcessors();
    }

    private final String getCPUModel() {
        if (Build.VERSION.SDK_INT >= 31) {
            String str = Build.SOC_MODEL;
            str.getClass();
            return str;
        }
        try {
            return (String) bw.e0(mg0.h(new File("/proc/cpuinfo"), (Charset) null, 1, (Object) null));
        } catch (FileNotFoundException e) {
            this.logger.error("Error reading CPU model", e);
            return "";
        }
    }

    private final String getCachedAppVersion() {
        return (String) this.cachedAppVersion$delegate.getValue();
    }

    private final long getCachedDiskSpace() {
        return ((Number) this.cachedDiskSpace$delegate.getValue()).longValue();
    }

    private final String getCachedInstaller() {
        return (String) this.cachedInstaller$delegate.getValue();
    }

    private final long getCachedRamMemory() {
        return ((Number) this.cachedRamMemory$delegate.getValue()).longValue();
    }

    private final String getCertificateFingerprint() throws CertificateException {
        try {
            Signature[] signatureArr = this.context.getPackageManager().getPackageInfo(this.context.getPackageName(), 64).signatures;
            if (signatureArr == null) {
                return "";
            }
            if (signatureArr.length == 0) {
                return "";
            }
            Certificate certificateGenerateCertificate = CertificateFactory.getInstance(CERTIFICATE_TYPE_X509).generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()));
            certificateGenerateCertificate.getClass();
            String hexString = Utilities.toHexString(MessageDigest.getInstance(ALGORITHM_SHA1).digest(((X509Certificate) certificateGenerateCertificate).getEncoded()));
            hexString.getClass();
            return hexString;
        } catch (Exception e) {
            this.logger.error("Exception when signing certificate fingerprint", e);
            return "";
        }
    }

    private final float getDisplayMetricDensity() {
        DisplayMetrics displayMetrics;
        Resources resources = this.context.getResources();
        return (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : displayMetrics.density;
    }

    private final int getExtensionVersion() {
        if (Build.VERSION.SDK_INT >= 30) {
            return sk3.a(30);
        }
        return -1;
    }

    private final String getFingerprint() {
        String str = Build.FINGERPRINT;
        return str == null ? "" : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getGPUModel(r10 r10Var) throws Throwable {
        C00761 c00761;
        if (r10Var instanceof C00761) {
            c00761 = (C00761) r10Var;
            int i = c00761.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00761.label = i - Integer.MIN_VALUE;
            } else {
                c00761 = new C00761(r10Var);
            }
        }
        Object obj = c00761.result;
        Object objF = xz0.f();
        int i2 = c00761.label;
        if (i2 == 0) {
            n32.b(obj);
            ByteStringDataSource byteStringDataSource = this.glInfoStore;
            c00761.label = 1;
            obj = byteStringDataSource.get(c00761);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        return ((ByteStringStoreOuterClass.ByteStringStore) obj).getData().toString(zs.b);
    }

    private final String getGameId() {
        String gameId = ClientProperties.getGameId();
        return gameId == null ? "" : gameId;
    }

    private final String getInstallerPackageName() {
        String installerPackageName = this.context.getPackageManager().getInstallerPackageName(this.context.getPackageName());
        return installerPackageName == null ? "" : installerPackageName;
    }

    private final long getJvmMaxMemory() {
        return Runtime.getRuntime().maxMemory();
    }

    private final List<String> getKeyboardLanguages() {
        try {
            Object systemService = this.context.getSystemService("input_method");
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            if (inputMethodManager == null) {
                return tv.l();
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            List<InputMethodInfo> inputMethodList = inputMethodManager.getInputMethodList();
            inputMethodList.getClass();
            Iterator<T> it = inputMethodList.iterator();
            while (it.hasNext()) {
                List<InputMethodSubtype> enabledInputMethodSubtypeList = inputMethodManager.getEnabledInputMethodSubtypeList((InputMethodInfo) it.next(), true);
                enabledInputMethodSubtypeList.getClass();
                Iterator<T> it2 = enabledInputMethodSubtypeList.iterator();
                while (it2.hasNext()) {
                    String locale = ((InputMethodSubtype) it2.next()).getLocale();
                    locale.getClass();
                    if (locale.length() > 0) {
                        linkedHashSet.add(locale);
                    }
                }
            }
            return bw.v0(linkedHashSet);
        } catch (Exception e) {
            this.logger.error("Error getting keyboard languages", e);
            return tv.l();
        }
    }

    private final long getMemoryInfo(Device.MemoryInfoType memoryInfoType) throws IOException {
        String line;
        FileNotFoundException e;
        int i = WhenMappings.$EnumSwitchMapping$0[memoryInfoType.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                iq3.a();
                return 0L;
            }
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MEM_INFO, AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ);
            line = null;
            for (int i3 = 0; i3 < i2; i3++) {
                try {
                    try {
                        line = randomAccessFile.readLine();
                    } finally {
                    }
                } catch (FileNotFoundException e2) {
                    e = e2;
                    this.logger.error("Error reading memory info", e);
                    return GetMemoryValueFromStringKt.getMemoryValueFromString(line);
                }
            }
            j03 j03Var = j03.a;
            fu.a(randomAccessFile, null);
        } catch (FileNotFoundException e3) {
            line = null;
            e = e3;
        }
        return GetMemoryValueFromStringKt.getMemoryValueFromString(line);
    }

    private final ArrayList<String> getNewAbiList() {
        ArrayList<String> arrayList = new ArrayList<>();
        String[] strArr = Build.SUPPORTED_ABIS;
        arrayList.addAll(tv.o(Arrays.copyOf(strArr, strArr.length)));
        return arrayList;
    }

    private final List<String> getOldAbiList() {
        ArrayList arrayList = new ArrayList();
        String str = Build.CPU_ABI;
        str.getClass();
        arrayList.add(str);
        String str2 = Build.CPU_ABI2;
        str2.getClass();
        arrayList.add(str2);
        return arrayList;
    }

    private final String getOpenAdvertisingTrackingId() {
        String openAdvertisingTrackingId = OpenAdvertisingId.getOpenAdvertisingTrackingId();
        return openAdvertisingTrackingId == null ? "" : openAdvertisingTrackingId;
    }

    private final int getPhoneType() {
        Object systemService = this.context.getSystemService("phone");
        systemService.getClass();
        return ((TelephonyManager) systemService).getPhoneType();
    }

    private final String getPlatform() {
        return PLATFORM_ANDROID;
    }

    private final int getScreenDensity() {
        DisplayMetrics displayMetrics;
        Resources resources = this.context.getResources();
        if (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            return -1;
        }
        return displayMetrics.densityDpi;
    }

    private final int getScreenHeight() {
        DisplayMetrics displayMetrics;
        Resources resources = this.context.getResources();
        if (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            return -1;
        }
        return displayMetrics.heightPixels;
    }

    private final int getScreenLayout() {
        return this.context.getResources().getConfiguration().screenLayout;
    }

    private final int getScreenWidth() {
        DisplayMetrics displayMetrics;
        Resources resources = this.context.getResources();
        if (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            return -1;
        }
        return displayMetrics.widthPixels;
    }

    private final String getSimOperator() {
        Object systemService = this.context.getSystemService("phone");
        systemService.getClass();
        String simOperator = ((TelephonyManager) systemService).getSimOperator();
        simOperator.getClass();
        return simOperator;
    }

    private final List<String> getStores(List<String> list) {
        return this.storeDataSource.fetchStores(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List getStores$default(AndroidStaticDeviceInfoDataSource androidStaticDeviceInfoDataSource, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = tv.l();
        }
        return androidStaticDeviceInfoDataSource.getStores(list);
    }

    private final long getTotalSpaceBytes(File file) {
        if (file == null || !file.exists()) {
            return -1L;
        }
        return file.getTotalSpace();
    }

    private final int getVersionCode() {
        return 42100;
    }

    private final String getVersionName() {
        return "4.21.0";
    }

    private final String getWebViewUserAgent() {
        try {
            String defaultUserAgent = WebSettings.getDefaultUserAgent(this.context);
            defaultUserAgent.getClass();
            return defaultUserAgent;
        } catch (Exception e) {
            this.logger.error("Exception getting webview user agent", e);
            return "";
        }
    }

    private final boolean isAppDebuggable() throws PackageManager.NameNotFoundException, CertificateException {
        PackageManager packageManager = this.context.getPackageManager();
        packageManager.getClass();
        String packageName = this.context.getPackageName();
        packageName.getClass();
        boolean z = true;
        boolean zA = false;
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(packageName, 0);
            applicationInfo.getClass();
            int i = applicationInfo.flags & 2;
            applicationInfo.flags = i;
            if (i != 0) {
                zA = true;
                z = false;
            } else {
                z = false;
            }
        } catch (PackageManager.NameNotFoundException e) {
            this.logger.error("Could not find name", e);
        }
        if (z) {
            try {
                Iterator itA = cj.a(packageManager.getPackageInfo(packageName, 64).signatures);
                while (itA.hasNext()) {
                    Certificate certificateGenerateCertificate = CertificateFactory.getInstance(CERTIFICATE_TYPE_X509).generateCertificate(new ByteArrayInputStream(((Signature) itA.next()).toByteArray()));
                    certificateGenerateCertificate.getClass();
                    zA = vz0.a(((X509Certificate) certificateGenerateCertificate).getSubjectX500Principal(), this.DEBUG_CERT);
                    if (zA) {
                        break;
                    }
                }
            } catch (PackageManager.NameNotFoundException e2) {
                this.logger.error("Could not find name", e2);
            } catch (CertificateException e3) {
                this.logger.error("Certificate exception", e3);
            }
        }
        return zA;
    }

    private final boolean isHardwareAccelerated(MediaCodecInfo mediaCodecInfo, String str) {
        return getApiLevel() >= 29 ? isHardwareAcceleratedV29(mediaCodecInfo) : !isSoftwareOnly(mediaCodecInfo, str);
    }

    private final boolean isHardwareAcceleratedV29(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isHardwareAccelerated();
    }

    private final boolean isRooted() {
        try {
            return searchPathForBinary(BINARY_SU);
        } catch (Exception e) {
            this.logger.error("Rooted check failed", e);
            return false;
        }
    }

    private final boolean isSoftwareOnly(MediaCodecInfo mediaCodecInfo, String str) {
        if (getApiLevel() >= 29) {
            return isSoftwareOnlyV29(mediaCodecInfo);
        }
        String name = mediaCodecInfo.getName();
        name.getClass();
        String lowerCase = name.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (as2.L(lowerCase, "arc.", false, 2, null)) {
            return false;
        }
        if (as2.L(lowerCase, "omx.google.", false, 2, null) || as2.L(lowerCase, "omx.ffmpeg.", false, 2, null)) {
            return true;
        }
        if ((as2.L(lowerCase, "omx.sec.", false, 2, null) && es2.R(lowerCase, ".sw.", false, 2, null)) || vz0.a(lowerCase, "omx.qcom.video.decoder.hevcswvdec") || as2.L(lowerCase, "c2.android.", false, 2, null) || as2.L(lowerCase, "c2.google.", false, 2, null)) {
            return true;
        }
        return (as2.L(lowerCase, "omx.", false, 2, null) || as2.L(lowerCase, "c2.", false, 2, null)) ? false : true;
    }

    private final boolean isSoftwareOnlyV29(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isSoftwareOnly();
    }

    private final boolean isTestMode() {
        return SdkProperties.isTestMode();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean searchPathForBinary(String str) {
        List listH;
        List listL;
        String[] strArr;
        File[] fileArrListFiles;
        String str2 = System.getenv(ENVIRONMENT_VARIABLE_PATH);
        if (str2 != null && (listH = new i12(":").h(str2, 0)) != null) {
            if (listH.isEmpty()) {
                listL = tv.l();
                if (listL != null) {
                    while (i < r1) {
                    }
                }
            } else {
                ListIterator listIterator = listH.listIterator(listH.size());
                while (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        listL = bw.q0(listH, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                listL = tv.l();
                if (listL != null && (strArr = (String[]) listL.toArray(new String[0])) != null) {
                    for (String str3 : strArr) {
                        File file = new File(str3);
                        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                            Iterator itA = cj.a(fileArrListFiles);
                            while (itA.hasNext()) {
                                if (vz0.a(((File) itA.next()).getName(), str)) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    private final List<MediaCodecInfo> selectAllDecodeCodecs(String str) {
        ArrayList arrayList = new ArrayList();
        int codecCount = MediaCodecList.getCodecCount();
        for (int i = 0; i < codecCount; i++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
            if (!codecInfoAt.isEncoder()) {
                for (String str2 : codecInfoAt.getSupportedTypes()) {
                    if (as2.z(str2, str, true) && isHardwareAccelerated(codecInfoAt, str)) {
                        arrayList.add(codecInfoAt);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00b6 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x0031, B:33:0x0079, B:35:0x007d, B:38:0x0084, B:40:0x00b6), top: B:48:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object fetch(List<String> list, r10 r10Var) throws Throwable {
        AnonymousClass1 anonymousClass1;
        ng1 ng1Var;
        ng1 ng1Var2;
        StaticDeviceInfoOuterClass.StaticDeviceInfo baseStaticDeviceInfo;
        List<String> list2;
        String str;
        if (r10Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) r10Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(r10Var);
            }
        }
        Object obj = anonymousClass1.result;
        Object objF = xz0.f();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                n32.b(obj);
                StaticDeviceInfoOuterClass.StaticDeviceInfo staticDeviceInfo = this.enrichedStaticDeviceInfo;
                if (staticDeviceInfo != null) {
                    return staticDeviceInfo;
                }
                ng1Var = this.fetchMutex;
                anonymousClass1.L$0 = list;
                anonymousClass1.L$1 = ng1Var;
                anonymousClass1.label = 1;
                if (ng1Var.c((Object) null, anonymousClass1) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1Var2 = (ng1) anonymousClass1.L$1;
                list2 = (List) anonymousClass1.L$0;
                try {
                    n32.b(obj);
                    str = (String) obj;
                    if (str != null || str.length() == 0) {
                        baseStaticDeviceInfo = getBaseStaticDeviceInfo();
                    } else {
                        StaticDeviceInfoOuterClass.StaticDeviceInfo baseStaticDeviceInfo2 = getBaseStaticDeviceInfo();
                        StaticDeviceInfoKt.Dsl.Companion companion = StaticDeviceInfoKt.Dsl.Companion;
                        StaticDeviceInfoOuterClass.StaticDeviceInfo.Builder builder = baseStaticDeviceInfo2.toBuilder();
                        builder.getClass();
                        StaticDeviceInfoKt.Dsl dsl_create = companion._create(builder);
                        dsl_create.setGpuModel(str);
                        dsl_create.clearStores(dsl_create.getStores());
                        dsl_create.addAllStores(dsl_create.getStores(), getStores(list2));
                        baseStaticDeviceInfo = dsl_create._build();
                        this.enrichedStaticDeviceInfo = baseStaticDeviceInfo;
                    }
                    ng1Var = ng1Var2;
                    ng1Var.b((Object) null);
                    return baseStaticDeviceInfo;
                } catch (Throwable th) {
                    th = th;
                    ng1Var2.b((Object) null);
                    throw th;
                }
            }
            ng1 ng1Var3 = (ng1) anonymousClass1.L$1;
            List<String> list3 = (List) anonymousClass1.L$0;
            n32.b(obj);
            ng1Var = ng1Var3;
            list = list3;
            baseStaticDeviceInfo = this.enrichedStaticDeviceInfo;
            if (baseStaticDeviceInfo != null) {
                ng1Var.b((Object) null);
                return baseStaticDeviceInfo;
            }
            anonymousClass1.L$0 = list;
            anonymousClass1.L$1 = ng1Var;
            anonymousClass1.label = 2;
            Object gPUModel = getGPUModel(anonymousClass1);
            if (gPUModel != objF) {
                list2 = list;
                ng1Var2 = ng1Var;
                obj = gPUModel;
                str = (String) obj;
                if (str != null) {
                    baseStaticDeviceInfo = getBaseStaticDeviceInfo();
                    ng1Var = ng1Var2;
                }
                ng1Var.b((Object) null);
                return baseStaticDeviceInfo;
            }
            return objF;
        } catch (Throwable th2) {
            th = th2;
            ng1Var2 = ng1Var;
            ng1Var2.b((Object) null);
            throw th;
        }
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public StaticDeviceInfoOuterClass.StaticDeviceInfo fetchCached() {
        StaticDeviceInfoOuterClass.StaticDeviceInfo staticDeviceInfo = this.enrichedStaticDeviceInfo;
        return staticDeviceInfo == null ? getBaseStaticDeviceInfo() : staticDeviceInfo;
    }

    public final String getAdvertisingTrackingId() {
        String advertisingTrackingId = AdvertisingId.getAdvertisingTrackingId();
        return advertisingTrackingId == null ? "" : advertisingTrackingId;
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public String getAnalyticsUserId() {
        return this.analyticsDataSource.getUserId();
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public String getAppName() {
        String packageName = this.context.getPackageName();
        packageName.getClass();
        return packageName;
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public Object getAuid(r10 r10Var) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        String string = AndroidPreferences.getString(UnityAdsConstants.Preferences.PREF_NAME_AUID, UnityAdsConstants.Preferences.PREF_KEY_AUID);
        if (string == null) {
            return null;
        }
        return string;
    }

    public final String getBoard() {
        String str = Build.BOARD;
        return str == null ? "" : str;
    }

    public final String getBootloader() {
        String str = Build.BOOTLOADER;
        return str == null ? "" : str;
    }

    public final String getBrand() {
        String str = Build.BRAND;
        return str == null ? "" : str;
    }

    public final String getBuildId() {
        return Build.ID;
    }

    public final String getBuildVersionIncremental() {
        return Build.VERSION.INCREMENTAL;
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public String getBundleVersion() {
        return getCachedAppVersion();
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getDevice() {
        String str = Build.DEVICE;
        return str == null ? "" : str;
    }

    public final String getDisplay() {
        String str = Build.DISPLAY;
        return str == null ? "" : str;
    }

    public final String getHardware() {
        String str = Build.HARDWARE;
        return str == null ? "" : str;
    }

    public final String getHost() {
        String str = Build.HOST;
        return str == null ? "" : str;
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public Object getIdfi(r10 r10Var) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        String string = AndroidPreferences.getString(UnityAdsConstants.Preferences.PREF_NAME_IDFI, UnityAdsConstants.Preferences.PREF_KEY_IDFI);
        if (string == null) {
            string = null;
        }
        if (string != null) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        AndroidPreferences.setString(UnityAdsConstants.Preferences.PREF_NAME_IDFI, UnityAdsConstants.Preferences.PREF_KEY_IDFI, string2);
        return string2;
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public String getInstallSource() {
        return getCachedInstaller();
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public String getManufacturer() {
        String str = Build.MANUFACTURER;
        return str == null ? "" : str;
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public String getModel() {
        String str = Build.MODEL;
        return str == null ? "" : str;
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public String getOsVersion() {
        String str = Build.VERSION.RELEASE;
        return str == null ? "" : str;
    }

    public final String getProduct() {
        String str = Build.PRODUCT;
        return str == null ? "" : str;
    }

    public final List<Sensor> getSensorList() {
        Object systemService = this.context.getSystemService("sensor");
        systemService.getClass();
        List<Sensor> sensorList = ((SensorManager) systemService).getSensorList(-1);
        sensorList.getClass();
        return sensorList;
    }

    public final List<String> getSupportedAbis() {
        return getApiLevel() < 21 ? getOldAbiList() : getNewAbiList();
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public long getSystemBootTime() {
        return (System.currentTimeMillis() - SystemClock.elapsedRealtime()) / 1000;
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public long getTotalDiskSpace() {
        return getCachedDiskSpace();
    }

    public final long getTotalMemory() {
        return getMemoryInfo(Device.MemoryInfoType.TOTAL_MEMORY);
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public long getTotalRamMemory() {
        return getCachedRamMemory();
    }

    public final long getTotalSpace(File file) {
        if (file == null || !file.exists()) {
            return -1L;
        }
        return dd1.d(file.getTotalSpace() / 1024);
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public Object getUnityBuildGuid(r10 r10Var) {
        return this.unityBootConfigDataSource.getValue("build-guid");
    }

    public final boolean hasX264Decoder() {
        return !selectAllDecodeCodecs("video/avc").isEmpty();
    }

    public final boolean hasX265Decoder() {
        return !selectAllDecodeCodecs("video/hevc").isEmpty();
    }

    public final boolean isLimitOpenAdTrackingEnabled() {
        return OpenAdvertisingId.getLimitedOpenAdTracking();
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
