package com.fyber.inneractive.sdk.flow.vast;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.model.vast.r;
import com.fyber.inneractive.sdk.model.vast.t;
import java.util.Comparator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class g implements Comparator {
    public final int a;
    public final int b;
    public final int c;

    public g(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Integer num = 2;
        r rVar = (r) obj;
        r rVar2 = (r) obj2;
        if (!TextUtils.equals("VPAID", rVar2.f)) {
            if (!TextUtils.equals("VPAID", rVar.f)) {
                Integer num2 = rVar.e;
                int iIntValue = num2 == null ? 0 : num2.intValue();
                Integer num3 = rVar2.e;
                int iIntValue2 = num3 == null ? 0 : num3.intValue();
                int i = this.a;
                if (iIntValue2 <= i || iIntValue > i) {
                    if (iIntValue <= i || iIntValue2 > i) {
                        t tVarA = t.a(rVar2.d);
                        t tVar = t.MEDIA_TYPE_MP4;
                        Integer num4 = tVarA == tVar ? 3 : tVarA == t.MEDIA_TYPE_3GPP ? num : tVarA == t.MEDIA_TYPE_WEBM ? 1 : -1;
                        t tVarA2 = t.a(rVar.d);
                        if (tVarA2 == tVar) {
                            num = 3;
                        } else if (tVarA2 != t.MEDIA_TYPE_3GPP) {
                            num = tVarA2 == t.MEDIA_TYPE_WEBM ? 1 : -1;
                        }
                        int iCompareTo = num4.compareTo(num);
                        if (iCompareTo != 0) {
                            return iCompareTo;
                        }
                        if (iIntValue >= iIntValue2) {
                            if (iIntValue <= iIntValue2) {
                                Integer num5 = rVar.b;
                                int iIntValue3 = num5 == null ? 0 : num5.intValue();
                                Integer num6 = rVar.c;
                                int iIntValue4 = num6 == null ? 0 : num6.intValue();
                                Integer num7 = rVar2.b;
                                int iIntValue5 = num7 == null ? 0 : num7.intValue();
                                Integer num8 = rVar2.c;
                                int iIntValue6 = num8 == null ? 0 : num8.intValue();
                                int i2 = iIntValue3 * iIntValue4;
                                int i3 = this.b * this.c;
                                int iAbs = Math.abs(i2 - i3);
                                int iAbs2 = Math.abs((iIntValue5 * iIntValue6) - i3);
                                if (iAbs >= iAbs2) {
                                    if (iAbs <= iAbs2) {
                                        return 0;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return 1;
        }
        return -1;
    }
}
