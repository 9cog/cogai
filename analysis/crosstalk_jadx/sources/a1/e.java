package a1;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private final c f34a;

    /* loaded from: classes.dex */
    private static final class a implements c {

        /* renamed from: a  reason: collision with root package name */
        final InputContentInfo f35a;

        a(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f35a = new InputContentInfo(uri, clipDescription, uri2);
        }

        a(Object obj) {
            this.f35a = (InputContentInfo) obj;
        }

        @Override // a1.e.c
        public Uri a() {
            return this.f35a.getContentUri();
        }

        @Override // a1.e.c
        public void b() {
            this.f35a.requestPermission();
        }

        @Override // a1.e.c
        public Uri c() {
            return this.f35a.getLinkUri();
        }

        @Override // a1.e.c
        public Object d() {
            return this.f35a;
        }

        @Override // a1.e.c
        public ClipDescription getDescription() {
            return this.f35a.getDescription();
        }
    }

    /* loaded from: classes.dex */
    private static final class b implements c {

        /* renamed from: a  reason: collision with root package name */
        private final Uri f36a;

        /* renamed from: b  reason: collision with root package name */
        private final ClipDescription f37b;

        /* renamed from: c  reason: collision with root package name */
        private final Uri f38c;

        b(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f36a = uri;
            this.f37b = clipDescription;
            this.f38c = uri2;
        }

        @Override // a1.e.c
        public Uri a() {
            return this.f36a;
        }

        @Override // a1.e.c
        public void b() {
        }

        @Override // a1.e.c
        public Uri c() {
            return this.f38c;
        }

        @Override // a1.e.c
        public Object d() {
            return null;
        }

        @Override // a1.e.c
        public ClipDescription getDescription() {
            return this.f37b;
        }
    }

    /* loaded from: classes.dex */
    private interface c {
        Uri a();

        void b();

        Uri c();

        Object d();

        ClipDescription getDescription();
    }

    private e(c cVar) {
        this.f34a = cVar;
    }

    public e(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f34a = Build.VERSION.SDK_INT >= 25 ? new a(uri, clipDescription, uri2) : new b(uri, clipDescription, uri2);
    }

    public static e f(Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 25) {
            return new e(new a(obj));
        }
        return null;
    }

    public Uri a() {
        return this.f34a.a();
    }

    public ClipDescription b() {
        return this.f34a.getDescription();
    }

    public Uri c() {
        return this.f34a.c();
    }

    public void d() {
        this.f34a.b();
    }

    public Object e() {
        return this.f34a.d();
    }
}
