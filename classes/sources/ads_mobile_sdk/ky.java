package ads_mobile_sdk;

import com.fyber.inneractive.sdk.external.NativeAdContent;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ky {
    public static final ky a;
    public static final ky b;
    public static final ky c;
    public static final /* synthetic */ ky[] d;

    static {
        ky kyVar = new ky("BACK_BUTTON", 0);
        a = kyVar;
        ky kyVar2 = new ky("CLOSE_BUTTON", 1);
        b = kyVar2;
        ky kyVar3 = new ky("CUSTOM", 2);
        c = kyVar3;
        ky[] kyVarArr = {kyVar, kyVar2, kyVar3, new ky(NativeAdContent.ViewTag.OTHER, 3), new ky("SWIPE_AWAY", 4)};
        d = kyVarArr;
        jc0.a(kyVarArr);
    }

    public ky(String str, int i) {
    }

    public static ky[] values() {
        return (ky[]) d.clone();
    }
}
