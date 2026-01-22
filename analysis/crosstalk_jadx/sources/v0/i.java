package v0;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
/* loaded from: classes.dex */
public class i {

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final int f15717a;

        /* renamed from: b  reason: collision with root package name */
        private final b[] f15718b;

        @Deprecated
        public a(int i10, b[] bVarArr) {
            this.f15717a = i10;
            this.f15718b = bVarArr;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static a a(int i10, b[] bVarArr) {
            return new a(i10, bVarArr);
        }

        public b[] b() {
            return this.f15718b;
        }

        public int c() {
            return this.f15717a;
        }
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final Uri f15719a;

        /* renamed from: b  reason: collision with root package name */
        private final int f15720b;

        /* renamed from: c  reason: collision with root package name */
        private final int f15721c;

        /* renamed from: d  reason: collision with root package name */
        private final boolean f15722d;

        /* renamed from: e  reason: collision with root package name */
        private final int f15723e;

        @Deprecated
        public b(Uri uri, int i10, int i11, boolean z9, int i12) {
            this.f15719a = (Uri) w0.h.k(uri);
            this.f15720b = i10;
            this.f15721c = i11;
            this.f15722d = z9;
            this.f15723e = i12;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static b a(Uri uri, int i10, int i11, boolean z9, int i12) {
            return new b(uri, i10, i11, z9, i12);
        }

        public int b() {
            return this.f15723e;
        }

        public int c() {
            return this.f15720b;
        }

        public Uri d() {
            return this.f15719a;
        }

        public int e() {
            return this.f15721c;
        }

        public boolean f() {
            return this.f15722d;
        }
    }

    /* loaded from: classes.dex */
    public static class c {
        public void a(int i10) {
            throw null;
        }

        public void b(Typeface typeface) {
            throw null;
        }
    }

    public static Typeface a(Context context, CancellationSignal cancellationSignal, b[] bVarArr) {
        return androidx.core.graphics.f.b(context, cancellationSignal, bVarArr, 0);
    }

    public static a b(Context context, CancellationSignal cancellationSignal, g gVar) {
        return e.e(context, gVar, cancellationSignal);
    }

    public static Typeface c(Context context, g gVar, int i10, boolean z9, int i11, Handler handler, c cVar) {
        v0.a aVar = new v0.a(cVar, handler);
        return z9 ? h.e(context, gVar, aVar, i10, i11) : h.d(context, gVar, i10, null, aVar);
    }
}
