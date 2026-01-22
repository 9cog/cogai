package v6;

import android.app.ActivityManager;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import com.google.android.libraries.barhopper.RecognitionOptions;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.q;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import v6.f;
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    private boolean f15777a;

    /* renamed from: b  reason: collision with root package name */
    private c f15778b;

    /* renamed from: c  reason: collision with root package name */
    private long f15779c;

    /* renamed from: d  reason: collision with root package name */
    private v6.b f15780d;

    /* renamed from: e  reason: collision with root package name */
    private FlutterJNI f15781e;

    /* renamed from: f  reason: collision with root package name */
    private ExecutorService f15782f;

    /* renamed from: g  reason: collision with root package name */
    Future<b> f15783g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Callable<b> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f15784a;

        a(Context context) {
            this.f15784a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c() {
            f.this.f15781e.prefetchDefaultFontManager();
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: b */
        public b call() {
            m7.e i10 = m7.e.i("FlutterLoader initTask");
            try {
                f.c(f.this, this.f15784a);
                try {
                    f.this.f15781e.loadLibrary();
                    f.this.f15781e.updateRefreshRate();
                    f.this.f15782f.execute(new Runnable() { // from class: v6.e
                        @Override // java.lang.Runnable
                        public final void run() {
                            f.a.this.c();
                        }
                    });
                    b bVar = new b(m7.b.d(this.f15784a), m7.b.a(this.f15784a), m7.b.c(this.f15784a), null);
                    if (i10 != null) {
                        i10.close();
                    }
                    return bVar;
                } catch (UnsatisfiedLinkError e10) {
                    if (!e10.toString().contains("couldn't find \"libflutter.so\"") && !e10.toString().contains("dlopen failed: library \"libflutter.so\" not found")) {
                        throw e10;
                    }
                    String property = System.getProperty("os.arch");
                    File file = new File(f.this.f15780d.f15764f);
                    String[] list = file.list();
                    throw new UnsupportedOperationException("Could not load libflutter.so this is possibly because the application is running on an architecture that Flutter Android does not support (e.g. x86) see https://docs.flutter.dev/deployment/android#what-are-the-supported-target-architectures for more detail.\nApp is using cpu architecture: " + property + ", and the native libraries directory (with path " + file.getAbsolutePath() + ") contains the following files: " + Arrays.toString(list), e10);
                }
            } catch (Throwable th) {
                if (i10 != null) {
                    try {
                        i10.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        final String f15786a;

        /* renamed from: b  reason: collision with root package name */
        final String f15787b;

        /* renamed from: c  reason: collision with root package name */
        final String f15788c;

        private b(String str, String str2, String str3) {
            this.f15786a = str;
            this.f15787b = str2;
            this.f15788c = str3;
        }

        /* synthetic */ b(String str, String str2, String str3, a aVar) {
            this(str, str2, str3);
        }
    }

    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        private String f15789a;

        public String a() {
            return this.f15789a;
        }
    }

    public f() {
        this(r6.a.e().d().a());
    }

    public f(FlutterJNI flutterJNI) {
        this(flutterJNI, r6.a.e().b());
    }

    public f(FlutterJNI flutterJNI, ExecutorService executorService) {
        this.f15777a = false;
        this.f15781e = flutterJNI;
        this.f15782f = executorService;
    }

    static /* synthetic */ g c(f fVar, Context context) {
        fVar.m(context);
        return null;
    }

    private String k(String str) {
        return this.f15780d.f15762d + File.separator + str;
    }

    private g m(Context context) {
        return null;
    }

    private static boolean o(Bundle bundle) {
        if (bundle == null) {
            return true;
        }
        return bundle.getBoolean("io.flutter.embedding.android.LeakVM", true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(Context context, String[] strArr, Handler handler, Runnable runnable) {
        h(context.getApplicationContext(), strArr);
        handler.post(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(final Context context, final String[] strArr, final Handler handler, final Runnable runnable) {
        try {
            this.f15783g.get();
            m7.a.a(Looper.getMainLooper()).post(new Runnable() { // from class: v6.d
                @Override // java.lang.Runnable
                public final void run() {
                    f.this.p(context, strArr, handler, runnable);
                }
            });
        } catch (Exception e10) {
            r6.b.c("FlutterLoader", "Flutter initialization failed.", e10);
            throw new RuntimeException(e10);
        }
    }

    public boolean g() {
        return this.f15780d.f15765g;
    }

    public void h(Context context, String[] strArr) {
        if (this.f15777a) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("ensureInitializationComplete must be called on the main thread");
        }
        if (this.f15778b == null) {
            throw new IllegalStateException("ensureInitializationComplete must be called after startInitialization");
        }
        try {
            m7.e i10 = m7.e.i("FlutterLoader#ensureInitializationComplete");
            b bVar = this.f15783g.get();
            ArrayList arrayList = new ArrayList();
            arrayList.add("--icu-symbol-prefix=_binary_icudtl_dat");
            StringBuilder sb = new StringBuilder();
            sb.append("--icu-native-lib-path=");
            sb.append(this.f15780d.f15764f);
            String str = File.separator;
            sb.append(str);
            sb.append("libflutter.so");
            arrayList.add(sb.toString());
            if (strArr != null) {
                Collections.addAll(arrayList, strArr);
            }
            arrayList.add("--aot-shared-library-name=" + this.f15780d.f15759a);
            arrayList.add("--aot-shared-library-name=" + this.f15780d.f15764f + str + this.f15780d.f15759a);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("--cache-dir-path=");
            sb2.append(bVar.f15787b);
            arrayList.add(sb2.toString());
            if (this.f15780d.f15763e != null) {
                arrayList.add("--domain-network-policy=" + this.f15780d.f15763e);
            }
            if (this.f15778b.a() != null) {
                arrayList.add("--log-tag=" + this.f15778b.a());
            }
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), RecognitionOptions.ITF).metaData;
            int i11 = bundle != null ? bundle.getInt("io.flutter.embedding.android.OldGenHeapSize") : 0;
            if (i11 == 0) {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
                i11 = (int) ((memoryInfo.totalMem / 1000000.0d) / 2.0d);
            }
            arrayList.add("--old-gen-heap-size=" + i11);
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            arrayList.add("--resource-cache-max-bytes-threshold=" + (displayMetrics.widthPixels * displayMetrics.heightPixels * 12 * 4));
            arrayList.add("--prefetched-default-font-manager");
            if (bundle != null) {
                if (bundle.getBoolean("io.flutter.embedding.android.EnableImpeller", false)) {
                    arrayList.add("--enable-impeller");
                }
                if (bundle.getBoolean("io.flutter.embedding.android.EnableVulkanValidation", false)) {
                    arrayList.add("--enable-vulkan-validation");
                }
                if (bundle.getBoolean("io.flutter.embedding.android.EnableOpenGLGPUTracing", false)) {
                    arrayList.add("--enable-opengl-gpu-tracing");
                }
                if (bundle.getBoolean("io.flutter.embedding.android.EnableVulkanGPUTracing", false)) {
                    arrayList.add("--enable-vulkan-gpu-tracing");
                }
                String string = bundle.getString("io.flutter.embedding.android.ImpellerBackend");
                if (string != null) {
                    arrayList.add("--impeller-backend=" + string);
                }
            }
            String str2 = o(bundle) ? "true" : "false";
            arrayList.add("--leak-vm=" + str2);
            this.f15781e.init(context, (String[]) arrayList.toArray(new String[0]), null, bVar.f15786a, bVar.f15787b, SystemClock.uptimeMillis() - this.f15779c);
            this.f15777a = true;
            if (i10 != null) {
                i10.close();
            }
        } catch (Exception e10) {
            r6.b.c("FlutterLoader", "Flutter initialization failed.", e10);
            throw new RuntimeException(e10);
        }
    }

    public void i(final Context context, final String[] strArr, final Handler handler, final Runnable runnable) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("ensureInitializationComplete must be called on the main thread");
        }
        if (this.f15778b == null) {
            throw new IllegalStateException("ensureInitializationComplete must be called after startInitialization");
        }
        if (this.f15777a) {
            handler.post(runnable);
        } else {
            this.f15782f.execute(new Runnable() { // from class: v6.c
                @Override // java.lang.Runnable
                public final void run() {
                    f.this.q(context, strArr, handler, runnable);
                }
            });
        }
    }

    public String j() {
        return this.f15780d.f15762d;
    }

    public String l(String str) {
        return k(str);
    }

    public boolean n() {
        return this.f15777a;
    }

    public void r(Context context) {
        s(context, new c());
    }

    public void s(Context context, c cVar) {
        if (this.f15778b != null) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("startInitialization must be called on the main thread");
        }
        m7.e i10 = m7.e.i("FlutterLoader#startInitialization");
        try {
            Context applicationContext = context.getApplicationContext();
            this.f15778b = cVar;
            this.f15779c = SystemClock.uptimeMillis();
            this.f15780d = v6.a.e(applicationContext);
            q.f((DisplayManager) applicationContext.getSystemService("display"), this.f15781e).g();
            this.f15783g = this.f15782f.submit(new a(applicationContext));
            if (i10 != null) {
                i10.close();
            }
        } catch (Throwable th) {
            if (i10 != null) {
                try {
                    i10.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
