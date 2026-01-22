package t6;

import android.content.res.AssetManager;
import f7.c;
import f7.t;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.FlutterCallbackInformation;
import java.nio.ByteBuffer;
import java.util.List;
/* loaded from: classes.dex */
public class a implements f7.c {

    /* renamed from: e  reason: collision with root package name */
    private final FlutterJNI f15534e;

    /* renamed from: f  reason: collision with root package name */
    private final AssetManager f15535f;

    /* renamed from: g  reason: collision with root package name */
    private final t6.c f15536g;

    /* renamed from: h  reason: collision with root package name */
    private final f7.c f15537h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f15538i;

    /* renamed from: j  reason: collision with root package name */
    private String f15539j;

    /* renamed from: k  reason: collision with root package name */
    private e f15540k;

    /* renamed from: l  reason: collision with root package name */
    private final c.a f15541l;

    /* renamed from: t6.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0214a implements c.a {
        C0214a() {
        }

        @Override // f7.c.a
        public void a(ByteBuffer byteBuffer, c.b bVar) {
            a.this.f15539j = t.f8881b.b(byteBuffer);
            if (a.this.f15540k != null) {
                a.this.f15540k.a(a.this.f15539j);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public final AssetManager f15543a;

        /* renamed from: b  reason: collision with root package name */
        public final String f15544b;

        /* renamed from: c  reason: collision with root package name */
        public final FlutterCallbackInformation f15545c;

        public b(AssetManager assetManager, String str, FlutterCallbackInformation flutterCallbackInformation) {
            this.f15543a = assetManager;
            this.f15544b = str;
            this.f15545c = flutterCallbackInformation;
        }

        public String toString() {
            return "DartCallback( bundle path: " + this.f15544b + ", library path: " + this.f15545c.callbackLibraryPath + ", function: " + this.f15545c.callbackName + " )";
        }
    }

    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public final String f15546a;

        /* renamed from: b  reason: collision with root package name */
        public final String f15547b;

        /* renamed from: c  reason: collision with root package name */
        public final String f15548c;

        public c(String str, String str2) {
            this.f15546a = str;
            this.f15547b = null;
            this.f15548c = str2;
        }

        public c(String str, String str2, String str3) {
            this.f15546a = str;
            this.f15547b = str2;
            this.f15548c = str3;
        }

        public static c a() {
            v6.f c10 = r6.a.e().c();
            if (c10.n()) {
                return new c(c10.j(), "main");
            }
            throw new AssertionError("DartEntrypoints can only be created once a FlutterEngine is created.");
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            c cVar = (c) obj;
            if (this.f15546a.equals(cVar.f15546a)) {
                return this.f15548c.equals(cVar.f15548c);
            }
            return false;
        }

        public int hashCode() {
            return (this.f15546a.hashCode() * 31) + this.f15548c.hashCode();
        }

        public String toString() {
            return "DartEntrypoint( bundle path: " + this.f15546a + ", function: " + this.f15548c + " )";
        }
    }

    /* loaded from: classes.dex */
    private static class d implements f7.c {

        /* renamed from: e  reason: collision with root package name */
        private final t6.c f15549e;

        private d(t6.c cVar) {
            this.f15549e = cVar;
        }

        /* synthetic */ d(t6.c cVar, C0214a c0214a) {
            this(cVar);
        }

        @Override // f7.c
        public c.InterfaceC0125c a(c.d dVar) {
            return this.f15549e.a(dVar);
        }

        @Override // f7.c
        public /* synthetic */ c.InterfaceC0125c b() {
            return f7.b.a(this);
        }

        @Override // f7.c
        public void d(String str, ByteBuffer byteBuffer, c.b bVar) {
            this.f15549e.d(str, byteBuffer, bVar);
        }

        @Override // f7.c
        public void e(String str, ByteBuffer byteBuffer) {
            this.f15549e.d(str, byteBuffer, null);
        }

        @Override // f7.c
        public void h(String str, c.a aVar, c.InterfaceC0125c interfaceC0125c) {
            this.f15549e.h(str, aVar, interfaceC0125c);
        }

        @Override // f7.c
        public void i(String str, c.a aVar) {
            this.f15549e.i(str, aVar);
        }
    }

    /* loaded from: classes.dex */
    public interface e {
        void a(String str);
    }

    public a(FlutterJNI flutterJNI, AssetManager assetManager) {
        this.f15538i = false;
        C0214a c0214a = new C0214a();
        this.f15541l = c0214a;
        this.f15534e = flutterJNI;
        this.f15535f = assetManager;
        t6.c cVar = new t6.c(flutterJNI);
        this.f15536g = cVar;
        cVar.i("flutter/isolate", c0214a);
        this.f15537h = new d(cVar, null);
        if (flutterJNI.isAttached()) {
            this.f15538i = true;
        }
    }

    @Override // f7.c
    @Deprecated
    public c.InterfaceC0125c a(c.d dVar) {
        return this.f15537h.a(dVar);
    }

    @Override // f7.c
    public /* synthetic */ c.InterfaceC0125c b() {
        return f7.b.a(this);
    }

    @Override // f7.c
    @Deprecated
    public void d(String str, ByteBuffer byteBuffer, c.b bVar) {
        this.f15537h.d(str, byteBuffer, bVar);
    }

    @Override // f7.c
    @Deprecated
    public void e(String str, ByteBuffer byteBuffer) {
        this.f15537h.e(str, byteBuffer);
    }

    @Override // f7.c
    @Deprecated
    public void h(String str, c.a aVar, c.InterfaceC0125c interfaceC0125c) {
        this.f15537h.h(str, aVar, interfaceC0125c);
    }

    @Override // f7.c
    @Deprecated
    public void i(String str, c.a aVar) {
        this.f15537h.i(str, aVar);
    }

    public void j(b bVar) {
        if (this.f15538i) {
            r6.b.g("DartExecutor", "Attempted to run a DartExecutor that is already running.");
            return;
        }
        m7.e i10 = m7.e.i("DartExecutor#executeDartCallback");
        try {
            r6.b.f("DartExecutor", "Executing Dart callback: " + bVar);
            FlutterJNI flutterJNI = this.f15534e;
            String str = bVar.f15544b;
            FlutterCallbackInformation flutterCallbackInformation = bVar.f15545c;
            flutterJNI.runBundleAndSnapshotFromLibrary(str, flutterCallbackInformation.callbackName, flutterCallbackInformation.callbackLibraryPath, bVar.f15543a, null);
            this.f15538i = true;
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

    public void k(c cVar, List<String> list) {
        if (this.f15538i) {
            r6.b.g("DartExecutor", "Attempted to run a DartExecutor that is already running.");
            return;
        }
        m7.e i10 = m7.e.i("DartExecutor#executeDartEntrypoint");
        try {
            r6.b.f("DartExecutor", "Executing Dart entrypoint: " + cVar);
            this.f15534e.runBundleAndSnapshotFromLibrary(cVar.f15546a, cVar.f15548c, cVar.f15547b, this.f15535f, list);
            this.f15538i = true;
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

    public boolean l() {
        return this.f15538i;
    }

    public void m() {
        if (this.f15534e.isAttached()) {
            this.f15534e.notifyLowMemoryWarning();
        }
    }

    public void n() {
        r6.b.f("DartExecutor", "Attached to JNI. Registering the platform message handler for this Dart execution context.");
        this.f15534e.setPlatformMessageHandler(this.f15536g);
    }

    public void o() {
        r6.b.f("DartExecutor", "Detached from JNI. De-registering the platform message handler for this Dart execution context.");
        this.f15534e.setPlatformMessageHandler(null);
    }
}
