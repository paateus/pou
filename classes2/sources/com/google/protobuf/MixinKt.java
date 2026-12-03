package com.google.protobuf;

import com.google.protobuf.Mixin;
import defpackage.d50;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class MixinKt {
    public static final MixinKt INSTANCE = new MixinKt();

    private MixinKt() {
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Dsl {
        public static final Companion Companion = new Companion(null);
        private final Mixin.Builder _builder;

        private Dsl(Mixin.Builder builder) {
            this._builder = builder;
        }

        public final /* synthetic */ Mixin _build() {
            Mixin mixinBuild = this._builder.build();
            mixinBuild.getClass();
            return mixinBuild;
        }

        public final void clearName() {
            this._builder.clearName();
        }

        public final void clearRoot() {
            this._builder.clearRoot();
        }

        public final String getName() {
            String name = this._builder.getName();
            name.getClass();
            return name;
        }

        public final String getRoot() {
            String root = this._builder.getRoot();
            root.getClass();
            return root;
        }

        public final void setName(String str) {
            str.getClass();
            this._builder.setName(str);
        }

        public final void setRoot(String str) {
            str.getClass();
            this._builder.setRoot(str);
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class Companion {
            public /* synthetic */ Companion(d50 d50Var) {
                this();
            }

            public final /* synthetic */ Dsl _create(Mixin.Builder builder) {
                builder.getClass();
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(Mixin.Builder builder, d50 d50Var) {
            this(builder);
        }
    }
}
