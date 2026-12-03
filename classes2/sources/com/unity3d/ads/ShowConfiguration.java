package com.unity3d.ads;

import defpackage.d50;
import defpackage.dc1;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ShowConfiguration {
    private final String customRewardString;
    private final Map<String, String> extras;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        private String customRewardString;
        private Map<String, String> extras = dc1.i();

        public final ShowConfiguration build() {
            return new ShowConfiguration(this.customRewardString, this.extras, null);
        }

        public final Builder withCustomRewardString(String str) {
            str.getClass();
            this.customRewardString = str;
            return this;
        }

        public final Builder withExtras(Map<String, String> map) {
            map.getClass();
            this.extras = map;
            return this;
        }
    }

    public /* synthetic */ ShowConfiguration(String str, Map map, int i, d50 d50Var) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? dc1.i() : map);
    }

    public final String getCustomRewardString() {
        return this.customRewardString;
    }

    public final Map<String, String> getExtras() {
        return this.extras;
    }

    private ShowConfiguration(String str, Map<String, String> map) {
        this.customRewardString = str;
        this.extras = map;
    }

    public /* synthetic */ ShowConfiguration(String str, Map map, d50 d50Var) {
        this(str, map);
    }
}
