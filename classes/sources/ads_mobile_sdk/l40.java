package ads_mobile_sdk;

import com.unity3d.services.core.device.MimeTypes;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public enum l40 {
    b("definedByJavaScript"),
    c("htmlDisplay"),
    d("nativeDisplay"),
    e(MimeTypes.BASE_TYPE_VIDEO),
    /* JADX INFO: Fake field, exist only in values array */
    EF55(MimeTypes.BASE_TYPE_AUDIO);

    public final String a;

    l40(String str) {
        this.a = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.a;
    }
}
