package b2;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import android.webkit.WebResourceResponse;
import androidx.webkit.internal.j0;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public final class r {

    /* renamed from: a  reason: collision with root package name */
    private final List<e> f5520a;

    /* loaded from: classes.dex */
    public static final class a implements d {

        /* renamed from: e  reason: collision with root package name */
        private j0 f5521e;

        public a(Context context) {
            this.f5521e = new j0(context);
        }

        @Override // b2.r.d
        public WebResourceResponse handle(String str) {
            try {
                return new WebResourceResponse(j0.f(str), null, this.f5521e.h(str));
            } catch (IOException e10) {
                Log.e("WebViewAssetLoader", "Error opening asset path: " + str, e10);
                return new WebResourceResponse(null, null, null);
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private boolean f5522a;

        /* renamed from: b  reason: collision with root package name */
        private String f5523b = "appassets.androidplatform.net";

        /* renamed from: c  reason: collision with root package name */
        private final List<w0.d<String, d>> f5524c = new ArrayList();

        public b a(String str, d dVar) {
            this.f5524c.add(w0.d.a(str, dVar));
            return this;
        }

        public r b() {
            ArrayList arrayList = new ArrayList();
            for (w0.d<String, d> dVar : this.f5524c) {
                arrayList.add(new e(this.f5523b, dVar.f15826a, this.f5522a, dVar.f15827b));
            }
            return new r(arrayList);
        }

        public b c(String str) {
            this.f5523b = str;
            return this;
        }

        public b d(boolean z9) {
            this.f5522a = z9;
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static final class c implements d {

        /* renamed from: f  reason: collision with root package name */
        private static final String[] f5525f = {"app_webview/", "databases/", "lib/", "shared_prefs/", "code_cache/"};

        /* renamed from: e  reason: collision with root package name */
        private final File f5526e;

        public c(Context context, File file) {
            try {
                this.f5526e = new File(j0.a(file));
                if (a(context)) {
                    return;
                }
                throw new IllegalArgumentException("The given directory \"" + file + "\" doesn't exist under an allowed app internal storage directory");
            } catch (IOException e10) {
                throw new IllegalArgumentException("Failed to resolve the canonical path for the given directory: " + file.getPath(), e10);
            }
        }

        private boolean a(Context context) {
            String[] strArr;
            String a10 = j0.a(this.f5526e);
            String a11 = j0.a(context.getCacheDir());
            String a12 = j0.a(j0.c(context));
            if ((!a10.startsWith(a11) && !a10.startsWith(a12)) || a10.equals(a11) || a10.equals(a12)) {
                return false;
            }
            for (String str : f5525f) {
                if (a10.startsWith(a12 + str)) {
                    return false;
                }
            }
            return true;
        }

        @Override // b2.r.d
        public WebResourceResponse handle(String str) {
            File b10;
            try {
                b10 = j0.b(this.f5526e, str);
            } catch (IOException e10) {
                Log.e("WebViewAssetLoader", "Error opening the requested path: " + str, e10);
            }
            if (b10 != null) {
                return new WebResourceResponse(j0.f(str), null, j0.i(b10));
            }
            Log.e("WebViewAssetLoader", String.format("The requested file: %s is outside the mounted directory: %s", str, this.f5526e));
            return new WebResourceResponse(null, null, null);
        }
    }

    /* loaded from: classes.dex */
    public interface d {
        WebResourceResponse handle(String str);
    }

    /* loaded from: classes.dex */
    static class e {

        /* renamed from: a  reason: collision with root package name */
        final boolean f5527a;

        /* renamed from: b  reason: collision with root package name */
        final String f5528b;

        /* renamed from: c  reason: collision with root package name */
        final String f5529c;

        /* renamed from: d  reason: collision with root package name */
        final d f5530d;

        e(String str, String str2, boolean z9, d dVar) {
            if (str2.isEmpty() || str2.charAt(0) != '/') {
                throw new IllegalArgumentException("Path should start with a slash '/'.");
            }
            if (!str2.endsWith("/")) {
                throw new IllegalArgumentException("Path should end with a slash '/'");
            }
            this.f5528b = str;
            this.f5529c = str2;
            this.f5527a = z9;
            this.f5530d = dVar;
        }

        public String a(String str) {
            return str.replaceFirst(this.f5529c, "");
        }

        public d b(Uri uri) {
            if (!uri.getScheme().equals("http") || this.f5527a) {
                if ((uri.getScheme().equals("http") || uri.getScheme().equals("https")) && uri.getAuthority().equals(this.f5528b) && uri.getPath().startsWith(this.f5529c)) {
                    return this.f5530d;
                }
                return null;
            }
            return null;
        }
    }

    /* loaded from: classes.dex */
    public static final class f implements d {

        /* renamed from: e  reason: collision with root package name */
        private j0 f5531e;

        public f(Context context) {
            this.f5531e = new j0(context);
        }

        @Override // b2.r.d
        public WebResourceResponse handle(String str) {
            StringBuilder sb;
            String str2;
            try {
                return new WebResourceResponse(j0.f(str), null, this.f5531e.j(str));
            } catch (Resources.NotFoundException e10) {
                e = e10;
                sb = new StringBuilder();
                str2 = "Resource not found from the path: ";
                sb.append(str2);
                sb.append(str);
                Log.e("WebViewAssetLoader", sb.toString(), e);
                return new WebResourceResponse(null, null, null);
            } catch (IOException e11) {
                e = e11;
                sb = new StringBuilder();
                str2 = "Error opening resource from the path: ";
                sb.append(str2);
                sb.append(str);
                Log.e("WebViewAssetLoader", sb.toString(), e);
                return new WebResourceResponse(null, null, null);
            }
        }
    }

    r(List<e> list) {
        this.f5520a = list;
    }

    public WebResourceResponse a(Uri uri) {
        WebResourceResponse handle;
        for (e eVar : this.f5520a) {
            d b10 = eVar.b(uri);
            if (b10 != null && (handle = b10.handle(eVar.a(uri.getPath()))) != null) {
                return handle;
            }
        }
        return null;
    }
}
