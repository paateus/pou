package com.google.common.util.concurrent;

import com.google.common.base.Function;
import com.google.common.collect.Ordering;
import java.lang.reflect.Constructor;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes2.dex */
final class FuturesGetChecked {
    public static final Ordering a = Ordering.e().i(new Function() { // from class: com.google.common.util.concurrent.c
        public final Object apply(Object obj) {
            return Boolean.valueOf(Arrays.asList(((Constructor) obj).getParameterTypes()).contains(String.class));
        }
    }).j();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface GetCheckedTypeValidator {
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class GetCheckedTypeValidatorHolder {
        public static final GetCheckedTypeValidator a = a();

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public enum WeakSetValidator implements GetCheckedTypeValidator {
            INSTANCE;

            public static final Set b = new CopyOnWriteArraySet();
        }

        public static GetCheckedTypeValidator a() {
            return FuturesGetChecked.b();
        }
    }

    private FuturesGetChecked() {
    }

    public static GetCheckedTypeValidator b() {
        return GetCheckedTypeValidatorHolder.WeakSetValidator.INSTANCE;
    }
}
