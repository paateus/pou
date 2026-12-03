package defpackage;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class cz0 {
    public final c a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface c {
        Uri a();

        void b();

        Uri c();

        Object d();

        ClipDescription getDescription();
    }

    public cz0(Uri uri, ClipDescription clipDescription, Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.a = new a(uri, clipDescription, uri2);
        } else {
            this.a = new b(uri, clipDescription, uri2);
        }
    }

    public static cz0 f(Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 25) {
            return new cz0(new a(obj));
        }
        return null;
    }

    public Uri a() {
        return this.a.a();
    }

    public ClipDescription b() {
        return this.a.getDescription();
    }

    public Uri c() {
        return this.a.c();
    }

    public void d() {
        this.a.b();
    }

    public Object e() {
        return this.a.d();
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements c {
        public final InputContentInfo a;

        public a(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.a = new InputContentInfo(uri, clipDescription, uri2);
        }

        @Override // cz0.c
        public Uri a() {
            return this.a.getContentUri();
        }

        @Override // cz0.c
        public void b() {
            this.a.requestPermission();
        }

        @Override // cz0.c
        public Uri c() {
            return this.a.getLinkUri();
        }

        @Override // cz0.c
        public Object d() {
            return this.a;
        }

        @Override // cz0.c
        public ClipDescription getDescription() {
            return this.a.getDescription();
        }

        public a(Object obj) {
            this.a = (InputContentInfo) obj;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b implements c {
        public final Uri a;
        public final ClipDescription b;
        public final Uri c;

        public b(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.a = uri;
            this.b = clipDescription;
            this.c = uri2;
        }

        @Override // cz0.c
        public Uri a() {
            return this.a;
        }

        @Override // cz0.c
        public Uri c() {
            return this.c;
        }

        @Override // cz0.c
        public Object d() {
            return null;
        }

        @Override // cz0.c
        public ClipDescription getDescription() {
            return this.b;
        }

        @Override // cz0.c
        public void b() {
        }
    }

    public cz0(c cVar) {
        this.a = cVar;
    }
}
