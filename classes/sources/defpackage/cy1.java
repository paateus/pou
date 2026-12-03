package defpackage;

import androidx.webkit.Profile;
import org.chromium.support_lib_boundary.ProfileBoundaryInterface;
import org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class cy1 implements by1 {
    public static by1 b;
    public final ProfileStoreBoundaryInterface a;

    public cy1(ProfileStoreBoundaryInterface profileStoreBoundaryInterface) {
        this.a = profileStoreBoundaryInterface;
    }

    public static by1 a() {
        if (b == null) {
            b = new cy1(j63.d().getProfileStore());
        }
        return b;
    }

    @Override // defpackage.by1
    public Profile getOrCreateProfile(String str) {
        if (i63.e0.c()) {
            return new vx1((ProfileBoundaryInterface) dn.a(ProfileBoundaryInterface.class, this.a.getOrCreateProfile(str)));
        }
        throw i63.a();
    }
}
