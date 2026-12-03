package com.google.protobuf;

import com.google.protobuf.Empty;
import defpackage.d50;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class EmptyKt {
    public static final EmptyKt INSTANCE = new EmptyKt();

    private EmptyKt() {
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Dsl {
        public static final Companion Companion = new Companion(null);
        private final Empty.Builder _builder;

        private Dsl(Empty.Builder builder) {
            this._builder = builder;
        }

        public final /* synthetic */ Empty _build() {
            Empty emptyBuild = this._builder.build();
            emptyBuild.getClass();
            return emptyBuild;
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class Companion {
            public /* synthetic */ Companion(d50 d50Var) {
                this();
            }

            public final /* synthetic */ Dsl _create(Empty.Builder builder) {
                builder.getClass();
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(Empty.Builder builder, d50 d50Var) {
            this(builder);
        }
    }
}
