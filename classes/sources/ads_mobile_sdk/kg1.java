package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.RequestConfiguration;
import defpackage.o54;
import defpackage.z94;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class kg1 implements o54 {
    public final z94 a;
    public final l43 b;
    public final km c;

    public kg1(z94 z94Var, l43 l43Var, km kmVar) {
        z94Var.getClass();
        l43Var.getClass();
        kmVar.getClass();
        this.a = z94Var;
        this.b = l43Var;
        this.c = kmVar;
    }

    @Override // defpackage.o54
    public final Object a(r31 r31Var, Map map, r10 r10Var) throws NumberFormatException {
        Object obj;
        Object next;
        String str = (String) map.get("applicationMuted");
        if (str != null) {
            this.c.a(vz0.a(str, "1"));
        }
        String str2 = (String) map.get("applicationVolume");
        if (str2 != null) {
            try {
                this.c.a(Float.parseFloat(str2));
            } catch (NumberFormatException e) {
                ((as3) this.a).a("Failed to parse application volume: " + str2 + ".", (Throwable) e);
            }
        }
        RequestConfiguration.Builder builderB = this.b.a().b();
        Iterator it = RequestConfiguration.MaxAdContentRating.d().iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (vz0.a(((RequestConfiguration.MaxAdContentRating) next).e(), map.get("maxAdContentRating"))) {
                break;
            }
        }
        RequestConfiguration.MaxAdContentRating maxAdContentRating = (RequestConfiguration.MaxAdContentRating) next;
        if (maxAdContentRating != null) {
            builderB.d(maxAdContentRating);
        }
        String str3 = (String) map.get("publisherPrivacyPersonalizationState");
        if (str3 != null) {
            try {
                int i = Integer.parseInt(str3);
                Iterator it2 = RequestConfiguration.PublisherPrivacyPersonalizationState.d().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (((RequestConfiguration.PublisherPrivacyPersonalizationState) next2).e() == i) {
                        obj = next2;
                        break;
                    }
                }
                RequestConfiguration.PublisherPrivacyPersonalizationState publisherPrivacyPersonalizationState = (RequestConfiguration.PublisherPrivacyPersonalizationState) obj;
                if (publisherPrivacyPersonalizationState != null) {
                    builderB.e(publisherPrivacyPersonalizationState);
                }
            } catch (NumberFormatException e2) {
                ((as3) this.a).a("Failed to parse publisher privacy personalization state: " + str3 + ".", (Throwable) e2);
                j03 j03Var = j03.a;
            }
        }
        this.b.a(builderB.b());
        return j03.a;
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_INSPECTOR_SET_APPLICATION_STATE;
    }
}
