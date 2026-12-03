package gatewayprotocol.v1;

import com.google.protobuf.kotlin.DslList;
import com.google.protobuf.kotlin.DslProxy;
import defpackage.d50;
import defpackage.nm0;
import gatewayprotocol.v1.InitializationRequestOuterClass;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class QuickCapabilitiesKt {
    public static final QuickCapabilitiesKt INSTANCE = new QuickCapabilitiesKt();

    private QuickCapabilitiesKt() {
    }

    /* renamed from: -initializeandroid, reason: not valid java name */
    public final InitializationRequestOuterClass.QuickCapabilities.Android m156initializeandroid(nm0 nm0Var) {
        nm0Var.getClass();
        AndroidKt.Dsl.Companion companion = AndroidKt.Dsl.Companion;
        InitializationRequestOuterClass.QuickCapabilities.Android.Builder builderNewBuilder = InitializationRequestOuterClass.QuickCapabilities.Android.newBuilder();
        builderNewBuilder.getClass();
        AndroidKt.Dsl dsl_create = companion._create(builderNewBuilder);
        nm0Var.invoke(dsl_create);
        return dsl_create._build();
    }

    /* renamed from: -initializeios, reason: not valid java name */
    public final InitializationRequestOuterClass.QuickCapabilities.Ios m157initializeios(nm0 nm0Var) {
        nm0Var.getClass();
        IosKt.Dsl.Companion companion = IosKt.Dsl.Companion;
        InitializationRequestOuterClass.QuickCapabilities.Ios.Builder builderNewBuilder = InitializationRequestOuterClass.QuickCapabilities.Ios.newBuilder();
        builderNewBuilder.getClass();
        IosKt.Dsl dsl_create = companion._create(builderNewBuilder);
        nm0Var.invoke(dsl_create);
        return dsl_create._build();
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class AndroidKt {
        public static final AndroidKt INSTANCE = new AndroidKt();

        private AndroidKt() {
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class Dsl {
            public static final Companion Companion = new Companion(null);
            private final InitializationRequestOuterClass.QuickCapabilities.Android.Builder _builder;

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            public static final class CapabilitiesProxy extends DslProxy {
                private CapabilitiesProxy() {
                }
            }

            private Dsl(InitializationRequestOuterClass.QuickCapabilities.Android.Builder builder) {
                this._builder = builder;
            }

            public final /* synthetic */ InitializationRequestOuterClass.QuickCapabilities.Android _build() {
                InitializationRequestOuterClass.QuickCapabilities.Android androidBuild = this._builder.build();
                androidBuild.getClass();
                return androidBuild;
            }

            public final /* synthetic */ void addAllCapabilities(DslList dslList, Iterable iterable) {
                dslList.getClass();
                iterable.getClass();
                this._builder.addAllCapabilities(iterable);
            }

            public final /* synthetic */ void addCapabilities(DslList dslList, InitializationRequestOuterClass.QuickCapabilities.Android.Capability capability) {
                dslList.getClass();
                capability.getClass();
                this._builder.addCapabilities(capability);
            }

            public final /* synthetic */ void clearCapabilities(DslList dslList) {
                dslList.getClass();
                this._builder.clearCapabilities();
            }

            public final /* synthetic */ DslList getCapabilities() {
                List<InitializationRequestOuterClass.QuickCapabilities.Android.Capability> capabilitiesList = this._builder.getCapabilitiesList();
                capabilitiesList.getClass();
                return new DslList(capabilitiesList);
            }

            public final /* synthetic */ void plusAssignAllCapabilities(DslList<InitializationRequestOuterClass.QuickCapabilities.Android.Capability, CapabilitiesProxy> dslList, Iterable<? extends InitializationRequestOuterClass.QuickCapabilities.Android.Capability> iterable) {
                dslList.getClass();
                iterable.getClass();
                addAllCapabilities(dslList, iterable);
            }

            public final /* synthetic */ void plusAssignCapabilities(DslList<InitializationRequestOuterClass.QuickCapabilities.Android.Capability, CapabilitiesProxy> dslList, InitializationRequestOuterClass.QuickCapabilities.Android.Capability capability) {
                dslList.getClass();
                capability.getClass();
                addCapabilities(dslList, capability);
            }

            public final /* synthetic */ void setCapabilities(DslList dslList, int i, InitializationRequestOuterClass.QuickCapabilities.Android.Capability capability) {
                dslList.getClass();
                capability.getClass();
                this._builder.setCapabilities(i, capability);
            }

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            public static final class Companion {
                public /* synthetic */ Companion(d50 d50Var) {
                    this();
                }

                public final /* synthetic */ Dsl _create(InitializationRequestOuterClass.QuickCapabilities.Android.Builder builder) {
                    builder.getClass();
                    return new Dsl(builder, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ Dsl(InitializationRequestOuterClass.QuickCapabilities.Android.Builder builder, d50 d50Var) {
                this(builder);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class IosKt {
        public static final IosKt INSTANCE = new IosKt();

        private IosKt() {
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class Dsl {
            public static final Companion Companion = new Companion(null);
            private final InitializationRequestOuterClass.QuickCapabilities.Ios.Builder _builder;

            private Dsl(InitializationRequestOuterClass.QuickCapabilities.Ios.Builder builder) {
                this._builder = builder;
            }

            public final /* synthetic */ InitializationRequestOuterClass.QuickCapabilities.Ios _build() {
                InitializationRequestOuterClass.QuickCapabilities.Ios iosBuild = this._builder.build();
                iosBuild.getClass();
                return iosBuild;
            }

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            public static final class Companion {
                public /* synthetic */ Companion(d50 d50Var) {
                    this();
                }

                public final /* synthetic */ Dsl _create(InitializationRequestOuterClass.QuickCapabilities.Ios.Builder builder) {
                    builder.getClass();
                    return new Dsl(builder, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ Dsl(InitializationRequestOuterClass.QuickCapabilities.Ios.Builder builder, d50 d50Var) {
                this(builder);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Dsl {
        public static final Companion Companion = new Companion(null);
        private final InitializationRequestOuterClass.QuickCapabilities.Builder _builder;

        private Dsl(InitializationRequestOuterClass.QuickCapabilities.Builder builder) {
            this._builder = builder;
        }

        public final /* synthetic */ InitializationRequestOuterClass.QuickCapabilities _build() {
            InitializationRequestOuterClass.QuickCapabilities quickCapabilitiesBuild = this._builder.build();
            quickCapabilitiesBuild.getClass();
            return quickCapabilitiesBuild;
        }

        public final void clearAndroid() {
            this._builder.clearAndroid();
        }

        public final void clearIos() {
            this._builder.clearIos();
        }

        public final void clearPlatformSpecific() {
            this._builder.clearPlatformSpecific();
        }

        public final InitializationRequestOuterClass.QuickCapabilities.Android getAndroid() {
            InitializationRequestOuterClass.QuickCapabilities.Android android2 = this._builder.getAndroid();
            android2.getClass();
            return android2;
        }

        public final InitializationRequestOuterClass.QuickCapabilities.Ios getIos() {
            InitializationRequestOuterClass.QuickCapabilities.Ios ios = this._builder.getIos();
            ios.getClass();
            return ios;
        }

        public final InitializationRequestOuterClass.QuickCapabilities.PlatformSpecificCase getPlatformSpecificCase() {
            InitializationRequestOuterClass.QuickCapabilities.PlatformSpecificCase platformSpecificCase = this._builder.getPlatformSpecificCase();
            platformSpecificCase.getClass();
            return platformSpecificCase;
        }

        public final boolean hasAndroid() {
            return this._builder.hasAndroid();
        }

        public final boolean hasIos() {
            return this._builder.hasIos();
        }

        public final void setAndroid(InitializationRequestOuterClass.QuickCapabilities.Android android2) {
            android2.getClass();
            this._builder.setAndroid(android2);
        }

        public final void setIos(InitializationRequestOuterClass.QuickCapabilities.Ios ios) {
            ios.getClass();
            this._builder.setIos(ios);
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class Companion {
            public /* synthetic */ Companion(d50 d50Var) {
                this();
            }

            public final /* synthetic */ Dsl _create(InitializationRequestOuterClass.QuickCapabilities.Builder builder) {
                builder.getClass();
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(InitializationRequestOuterClass.QuickCapabilities.Builder builder, d50 d50Var) {
            this(builder);
        }
    }
}
