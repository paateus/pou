package defpackage;

import android.content.res.Configuration;
import androidx.activity.ComponentActivity;
import com.google.android.libraries.ads.mobile.sdk.common.FullScreenContentError;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface vp3 {
    default Object a(FullScreenContentError fullScreenContentError, r10 r10Var) {
        return j03.a;
    }

    void a(ComponentActivity componentActivity);

    default void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
    }

    void onDestroy();

    default void a() {
    }

    default void b() {
    }

    default void c() {
    }

    default void e() {
    }

    default void onPause() {
    }

    default void onResume() {
    }

    default void onStop() {
    }
}
