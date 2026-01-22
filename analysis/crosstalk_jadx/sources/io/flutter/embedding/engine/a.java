package io.flutter.embedding.engine;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import e7.i;
import e7.j;
import e7.k;
import e7.n;
import e7.o;
import e7.p;
import e7.q;
import e7.r;
import e7.s;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
import io.flutter.plugin.platform.y;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import m7.h;
import t6.a;
/* loaded from: classes.dex */
public class a implements h.a {

    /* renamed from: a  reason: collision with root package name */
    private final FlutterJNI f9961a;

    /* renamed from: b  reason: collision with root package name */
    private final FlutterRenderer f9962b;

    /* renamed from: c  reason: collision with root package name */
    private final t6.a f9963c;

    /* renamed from: d  reason: collision with root package name */
    private final c f9964d;

    /* renamed from: e  reason: collision with root package name */
    private final g7.b f9965e;

    /* renamed from: f  reason: collision with root package name */
    private final e7.a f9966f;

    /* renamed from: g  reason: collision with root package name */
    private final e7.c f9967g;

    /* renamed from: h  reason: collision with root package name */
    private final e7.g f9968h;

    /* renamed from: i  reason: collision with root package name */
    private final e7.h f9969i;

    /* renamed from: j  reason: collision with root package name */
    private final i f9970j;

    /* renamed from: k  reason: collision with root package name */
    private final j f9971k;

    /* renamed from: l  reason: collision with root package name */
    private final e7.b f9972l;

    /* renamed from: m  reason: collision with root package name */
    private final o f9973m;

    /* renamed from: n  reason: collision with root package name */
    private final k f9974n;

    /* renamed from: o  reason: collision with root package name */
    private final n f9975o;

    /* renamed from: p  reason: collision with root package name */
    private final p f9976p;

    /* renamed from: q  reason: collision with root package name */
    private final q f9977q;

    /* renamed from: r  reason: collision with root package name */
    private final r f9978r;

    /* renamed from: s  reason: collision with root package name */
    private final s f9979s;

    /* renamed from: t  reason: collision with root package name */
    private final y f9980t;

    /* renamed from: u  reason: collision with root package name */
    private final Set<b> f9981u;

    /* renamed from: v  reason: collision with root package name */
    private final b f9982v;

    /* renamed from: io.flutter.embedding.engine.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0141a implements b {
        C0141a() {
        }

        @Override // io.flutter.embedding.engine.a.b
        public void a() {
        }

        @Override // io.flutter.embedding.engine.a.b
        public void b() {
            r6.b.f("FlutterEngine", "onPreEngineRestart()");
            for (b bVar : a.this.f9981u) {
                bVar.b();
            }
            a.this.f9980t.m0();
            a.this.f9973m.g();
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a();

        void b();
    }

    public a(Context context) {
        this(context, null);
    }

    public a(Context context, v6.f fVar, FlutterJNI flutterJNI, y yVar, String[] strArr, boolean z9) {
        this(context, fVar, flutterJNI, yVar, strArr, z9, false);
    }

    public a(Context context, v6.f fVar, FlutterJNI flutterJNI, y yVar, String[] strArr, boolean z9, boolean z10) {
        this(context, fVar, flutterJNI, yVar, strArr, z9, z10, null);
    }

    public a(Context context, v6.f fVar, FlutterJNI flutterJNI, y yVar, String[] strArr, boolean z9, boolean z10, d dVar) {
        AssetManager assets;
        this.f9981u = new HashSet();
        this.f9982v = new C0141a();
        try {
            assets = context.createPackageContext(context.getPackageName(), 0).getAssets();
        } catch (PackageManager.NameNotFoundException unused) {
            assets = context.getAssets();
        }
        r6.a e10 = r6.a.e();
        flutterJNI = flutterJNI == null ? e10.d().a() : flutterJNI;
        this.f9961a = flutterJNI;
        t6.a aVar = new t6.a(flutterJNI, assets);
        this.f9963c = aVar;
        aVar.n();
        u6.a a10 = r6.a.e().a();
        this.f9966f = new e7.a(aVar, flutterJNI);
        e7.c cVar = new e7.c(aVar);
        this.f9967g = cVar;
        this.f9968h = new e7.g(aVar);
        e7.h hVar = new e7.h(aVar);
        this.f9969i = hVar;
        this.f9970j = new i(aVar);
        this.f9971k = new j(aVar);
        this.f9972l = new e7.b(aVar);
        this.f9974n = new k(aVar);
        this.f9975o = new n(aVar, context.getPackageManager());
        this.f9973m = new o(aVar, z10);
        this.f9976p = new p(aVar);
        this.f9977q = new q(aVar);
        this.f9978r = new r(aVar);
        this.f9979s = new s(aVar);
        if (a10 != null) {
            a10.e(cVar);
        }
        g7.b bVar = new g7.b(context, hVar);
        this.f9965e = bVar;
        fVar = fVar == null ? e10.c() : fVar;
        if (!flutterJNI.isAttached()) {
            fVar.r(context.getApplicationContext());
            fVar.h(context, strArr);
        }
        flutterJNI.addEngineLifecycleListener(this.f9982v);
        flutterJNI.setPlatformViewsController(yVar);
        flutterJNI.setLocalizationPlugin(bVar);
        flutterJNI.setDeferredComponentManager(e10.a());
        if (!flutterJNI.isAttached()) {
            f();
        }
        this.f9962b = new FlutterRenderer(flutterJNI);
        this.f9980t = yVar;
        yVar.g0();
        c cVar2 = new c(context.getApplicationContext(), this, fVar, dVar);
        this.f9964d = cVar2;
        bVar.d(context.getResources().getConfiguration());
        if (z9 && fVar.g()) {
            d7.a.a(this);
        }
        h.c(context, this);
        cVar2.g(new i7.a(r()));
    }

    public a(Context context, v6.f fVar, FlutterJNI flutterJNI, String[] strArr, boolean z9) {
        this(context, fVar, flutterJNI, new y(), strArr, z9);
    }

    public a(Context context, String[] strArr) {
        this(context, null, null, strArr, true);
    }

    private void f() {
        r6.b.f("FlutterEngine", "Attaching to JNI.");
        this.f9961a.attachToNative();
        if (!y()) {
            throw new RuntimeException("FlutterEngine failed to attach to its native Object reference.");
        }
    }

    private boolean y() {
        return this.f9961a.isAttached();
    }

    @Override // m7.h.a
    public void a(float f10, float f11, float f12) {
        this.f9961a.updateDisplayMetrics(0, f10, f11, f12);
    }

    public void e(b bVar) {
        this.f9981u.add(bVar);
    }

    public void g() {
        r6.b.f("FlutterEngine", "Destroying.");
        for (b bVar : this.f9981u) {
            bVar.a();
        }
        this.f9964d.j();
        this.f9980t.i0();
        this.f9963c.o();
        this.f9961a.removeEngineLifecycleListener(this.f9982v);
        this.f9961a.setDeferredComponentManager(null);
        this.f9961a.detachFromNativeAndReleaseResources();
        if (r6.a.e().a() != null) {
            r6.a.e().a().destroy();
            this.f9967g.c(null);
        }
    }

    public e7.a h() {
        return this.f9966f;
    }

    public y6.b i() {
        return this.f9964d;
    }

    public t6.a j() {
        return this.f9963c;
    }

    public e7.g k() {
        return this.f9968h;
    }

    public g7.b l() {
        return this.f9965e;
    }

    public i m() {
        return this.f9970j;
    }

    public j n() {
        return this.f9971k;
    }

    public k o() {
        return this.f9974n;
    }

    public y p() {
        return this.f9980t;
    }

    public x6.b q() {
        return this.f9964d;
    }

    public n r() {
        return this.f9975o;
    }

    public FlutterRenderer s() {
        return this.f9962b;
    }

    public o t() {
        return this.f9973m;
    }

    public p u() {
        return this.f9976p;
    }

    public q v() {
        return this.f9977q;
    }

    public r w() {
        return this.f9978r;
    }

    public s x() {
        return this.f9979s;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a z(Context context, a.c cVar, String str, List<String> list, y yVar, boolean z9, boolean z10) {
        if (y()) {
            return new a(context, null, this.f9961a.spawn(cVar.f15548c, cVar.f15547b, str, list), yVar, null, z9, z10);
        }
        throw new IllegalStateException("Spawn can only be called on a fully constructed FlutterEngine");
    }
}
