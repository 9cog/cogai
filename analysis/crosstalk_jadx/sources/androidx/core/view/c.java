package androidx.core.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Objects;
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final f f3545a;

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final InterfaceC0040c f3546a;

        public a(ClipData clipData, int i10) {
            this.f3546a = Build.VERSION.SDK_INT >= 31 ? new b(clipData, i10) : new d(clipData, i10);
        }

        public c a() {
            return this.f3546a.build();
        }

        public a b(Bundle bundle) {
            this.f3546a.setExtras(bundle);
            return this;
        }

        public a c(int i10) {
            this.f3546a.b(i10);
            return this;
        }

        public a d(Uri uri) {
            this.f3546a.a(uri);
            return this;
        }
    }

    /* loaded from: classes.dex */
    private static final class b implements InterfaceC0040c {

        /* renamed from: a  reason: collision with root package name */
        private final ContentInfo.Builder f3547a;

        b(ClipData clipData, int i10) {
            this.f3547a = new ContentInfo.Builder(clipData, i10);
        }

        @Override // androidx.core.view.c.InterfaceC0040c
        public void a(Uri uri) {
            this.f3547a.setLinkUri(uri);
        }

        @Override // androidx.core.view.c.InterfaceC0040c
        public void b(int i10) {
            this.f3547a.setFlags(i10);
        }

        @Override // androidx.core.view.c.InterfaceC0040c
        public c build() {
            return new c(new e(this.f3547a.build()));
        }

        @Override // androidx.core.view.c.InterfaceC0040c
        public void setExtras(Bundle bundle) {
            this.f3547a.setExtras(bundle);
        }
    }

    /* renamed from: androidx.core.view.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private interface InterfaceC0040c {
        void a(Uri uri);

        void b(int i10);

        c build();

        void setExtras(Bundle bundle);
    }

    /* loaded from: classes.dex */
    private static final class d implements InterfaceC0040c {

        /* renamed from: a  reason: collision with root package name */
        ClipData f3548a;

        /* renamed from: b  reason: collision with root package name */
        int f3549b;

        /* renamed from: c  reason: collision with root package name */
        int f3550c;

        /* renamed from: d  reason: collision with root package name */
        Uri f3551d;

        /* renamed from: e  reason: collision with root package name */
        Bundle f3552e;

        d(ClipData clipData, int i10) {
            this.f3548a = clipData;
            this.f3549b = i10;
        }

        @Override // androidx.core.view.c.InterfaceC0040c
        public void a(Uri uri) {
            this.f3551d = uri;
        }

        @Override // androidx.core.view.c.InterfaceC0040c
        public void b(int i10) {
            this.f3550c = i10;
        }

        @Override // androidx.core.view.c.InterfaceC0040c
        public c build() {
            return new c(new g(this));
        }

        @Override // androidx.core.view.c.InterfaceC0040c
        public void setExtras(Bundle bundle) {
            this.f3552e = bundle;
        }
    }

    /* loaded from: classes.dex */
    private static final class e implements f {

        /* renamed from: a  reason: collision with root package name */
        private final ContentInfo f3553a;

        e(ContentInfo contentInfo) {
            this.f3553a = (ContentInfo) w0.h.k(contentInfo);
        }

        @Override // androidx.core.view.c.f
        public ClipData a() {
            return this.f3553a.getClip();
        }

        @Override // androidx.core.view.c.f
        public ContentInfo b() {
            return this.f3553a;
        }

        @Override // androidx.core.view.c.f
        public int c() {
            return this.f3553a.getSource();
        }

        @Override // androidx.core.view.c.f
        public int k() {
            return this.f3553a.getFlags();
        }

        public String toString() {
            return "ContentInfoCompat{" + this.f3553a + "}";
        }
    }

    /* loaded from: classes.dex */
    private interface f {
        ClipData a();

        ContentInfo b();

        int c();

        int k();
    }

    /* loaded from: classes.dex */
    private static final class g implements f {

        /* renamed from: a  reason: collision with root package name */
        private final ClipData f3554a;

        /* renamed from: b  reason: collision with root package name */
        private final int f3555b;

        /* renamed from: c  reason: collision with root package name */
        private final int f3556c;

        /* renamed from: d  reason: collision with root package name */
        private final Uri f3557d;

        /* renamed from: e  reason: collision with root package name */
        private final Bundle f3558e;

        g(d dVar) {
            this.f3554a = (ClipData) w0.h.k(dVar.f3548a);
            this.f3555b = w0.h.f(dVar.f3549b, 0, 5, "source");
            this.f3556c = w0.h.j(dVar.f3550c, 1);
            this.f3557d = dVar.f3551d;
            this.f3558e = dVar.f3552e;
        }

        @Override // androidx.core.view.c.f
        public ClipData a() {
            return this.f3554a;
        }

        @Override // androidx.core.view.c.f
        public ContentInfo b() {
            return null;
        }

        @Override // androidx.core.view.c.f
        public int c() {
            return this.f3555b;
        }

        @Override // androidx.core.view.c.f
        public int k() {
            return this.f3556c;
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("ContentInfoCompat{clip=");
            sb.append(this.f3554a.getDescription());
            sb.append(", source=");
            sb.append(c.e(this.f3555b));
            sb.append(", flags=");
            sb.append(c.a(this.f3556c));
            if (this.f3557d == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + this.f3557d.toString().length() + ")";
            }
            sb.append(str);
            sb.append(this.f3558e != null ? ", hasExtras" : "");
            sb.append("}");
            return sb.toString();
        }
    }

    c(f fVar) {
        this.f3545a = fVar;
    }

    static String a(int i10) {
        return (i10 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i10);
    }

    static String e(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? String.valueOf(i10) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP";
    }

    public static c g(ContentInfo contentInfo) {
        return new c(new e(contentInfo));
    }

    public ClipData b() {
        return this.f3545a.a();
    }

    public int c() {
        return this.f3545a.k();
    }

    public int d() {
        return this.f3545a.c();
    }

    public ContentInfo f() {
        ContentInfo b10 = this.f3545a.b();
        Objects.requireNonNull(b10);
        return b10;
    }

    public String toString() {
        return this.f3545a.toString();
    }
}
