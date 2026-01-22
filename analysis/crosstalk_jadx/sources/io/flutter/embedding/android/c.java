package io.flutter.embedding.android;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import io.flutter.embedding.engine.d;
import io.flutter.plugin.platform.g;
import java.util.Arrays;
import java.util.List;
import t6.a;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class c implements io.flutter.embedding.android.b<Activity> {

    /* renamed from: a  reason: collision with root package name */
    private d f9820a;

    /* renamed from: b  reason: collision with root package name */
    private io.flutter.embedding.engine.a f9821b;

    /* renamed from: c  reason: collision with root package name */
    t f9822c;

    /* renamed from: d  reason: collision with root package name */
    private io.flutter.plugin.platform.g f9823d;

    /* renamed from: e  reason: collision with root package name */
    ViewTreeObserver.OnPreDrawListener f9824e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f9825f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f9826g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f9827h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f9828i;

    /* renamed from: j  reason: collision with root package name */
    private Integer f9829j;

    /* renamed from: k  reason: collision with root package name */
    private io.flutter.embedding.engine.d f9830k;

    /* renamed from: l  reason: collision with root package name */
    private final io.flutter.embedding.engine.renderer.d f9831l;

    /* loaded from: classes.dex */
    class a implements io.flutter.embedding.engine.renderer.d {
        a() {
        }

        @Override // io.flutter.embedding.engine.renderer.d
        public void b() {
            c.this.f9820a.b();
            c.this.f9826g = false;
        }

        @Override // io.flutter.embedding.engine.renderer.d
        public void e() {
            c.this.f9820a.e();
            c.this.f9826g = true;
            c.this.f9827h = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ t f9833e;

        b(t tVar) {
            this.f9833e = tVar;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (c.this.f9826g && c.this.f9824e != null) {
                this.f9833e.getViewTreeObserver().removeOnPreDrawListener(this);
                c.this.f9824e = null;
            }
            return c.this.f9826g;
        }
    }

    /* renamed from: io.flutter.embedding.android.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0140c {
        c B(d dVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface d extends f, e, g.d {
        String A();

        io.flutter.embedding.engine.g C();

        e0 D();

        f0 E();

        void b();

        void c();

        @Override // io.flutter.embedding.android.f
        io.flutter.embedding.engine.a d(Context context);

        void e();

        @Override // io.flutter.embedding.android.e
        void g(io.flutter.embedding.engine.a aVar);

        Activity getActivity();

        Context getContext();

        androidx.lifecycle.g getLifecycle();

        @Override // io.flutter.embedding.android.e
        void h(io.flutter.embedding.engine.a aVar);

        List<String> i();

        String k();

        boolean l();

        String m();

        io.flutter.plugin.platform.g n(Activity activity, io.flutter.embedding.engine.a aVar);

        boolean o();

        boolean p();

        void s(n nVar);

        String t();

        String u();

        boolean v();

        boolean w();

        boolean x();

        String y();

        void z(m mVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(d dVar) {
        this(dVar, null);
    }

    c(d dVar, io.flutter.embedding.engine.d dVar2) {
        this.f9831l = new a();
        this.f9820a = dVar;
        this.f9827h = false;
        this.f9830k = dVar2;
    }

    private d.b g(d.b bVar) {
        String A = this.f9820a.A();
        if (A == null || A.isEmpty()) {
            A = r6.a.e().c().j();
        }
        a.c cVar = new a.c(A, this.f9820a.m());
        String u9 = this.f9820a.u();
        if (u9 == null && (u9 = o(this.f9820a.getActivity().getIntent())) == null) {
            u9 = "/";
        }
        return bVar.i(cVar).k(u9).j(this.f9820a.i());
    }

    private void h(t tVar) {
        if (this.f9820a.D() != e0.surface) {
            throw new IllegalArgumentException("Cannot delay the first Android view draw when the render mode is not set to `RenderMode.surface`.");
        }
        if (this.f9824e != null) {
            tVar.getViewTreeObserver().removeOnPreDrawListener(this.f9824e);
        }
        this.f9824e = new b(tVar);
        tVar.getViewTreeObserver().addOnPreDrawListener(this.f9824e);
    }

    private void i() {
        String str;
        if (this.f9820a.k() == null && !this.f9821b.j().l()) {
            String u9 = this.f9820a.u();
            if (u9 == null && (u9 = o(this.f9820a.getActivity().getIntent())) == null) {
                u9 = "/";
            }
            String y9 = this.f9820a.y();
            if (("Executing Dart entrypoint: " + this.f9820a.m() + ", library uri: " + y9) == null) {
                str = "\"\"";
            } else {
                str = y9 + ", and sending initial route: " + u9;
            }
            r6.b.f("FlutterActivityAndFragmentDelegate", str);
            this.f9821b.n().c(u9);
            String A = this.f9820a.A();
            if (A == null || A.isEmpty()) {
                A = r6.a.e().c().j();
            }
            this.f9821b.j().k(y9 == null ? new a.c(A, this.f9820a.m()) : new a.c(A, y9, this.f9820a.m()), this.f9820a.i());
        }
    }

    private void j() {
        if (this.f9820a == null) {
            throw new IllegalStateException("Cannot execute method on a destroyed FlutterActivityAndFragmentDelegate.");
        }
    }

    private String o(Intent intent) {
        Uri data;
        if (!this.f9820a.o() || (data = intent.getData()) == null) {
            return null;
        }
        return data.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void A() {
        io.flutter.embedding.engine.a aVar;
        r6.b.f("FlutterActivityAndFragmentDelegate", "onResume()");
        j();
        if (!this.f9820a.x() || (aVar = this.f9821b) == null) {
            return;
        }
        aVar.k().e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void B(Bundle bundle) {
        r6.b.f("FlutterActivityAndFragmentDelegate", "onSaveInstanceState. Giving framework and plugins an opportunity to save state.");
        j();
        if (this.f9820a.l()) {
            bundle.putByteArray("framework", this.f9821b.t().h());
        }
        if (this.f9820a.v()) {
            Bundle bundle2 = new Bundle();
            this.f9821b.i().b(bundle2);
            bundle.putBundle("plugins", bundle2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void C() {
        r6.b.f("FlutterActivityAndFragmentDelegate", "onStart()");
        j();
        i();
        Integer num = this.f9829j;
        if (num != null) {
            this.f9822c.setVisibility(num.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void D() {
        io.flutter.embedding.engine.a aVar;
        r6.b.f("FlutterActivityAndFragmentDelegate", "onStop()");
        j();
        if (this.f9820a.x() && (aVar = this.f9821b) != null) {
            aVar.k().d();
        }
        this.f9829j = Integer.valueOf(this.f9822c.getVisibility());
        this.f9822c.setVisibility(8);
        io.flutter.embedding.engine.a aVar2 = this.f9821b;
        if (aVar2 != null) {
            aVar2.s().o(40);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void E(int i10) {
        j();
        io.flutter.embedding.engine.a aVar = this.f9821b;
        if (aVar != null) {
            if (this.f9827h && i10 >= 10) {
                aVar.j().m();
                this.f9821b.w().a();
            }
            this.f9821b.s().o(i10);
            this.f9821b.p().o0(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void F() {
        j();
        if (this.f9821b == null) {
            r6.b.g("FlutterActivityAndFragmentDelegate", "onUserLeaveHint() invoked before FlutterFragment was attached to an Activity.");
            return;
        }
        r6.b.f("FlutterActivityAndFragmentDelegate", "Forwarding onUserLeaveHint() to FlutterEngine.");
        this.f9821b.i().c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void G(boolean z9) {
        io.flutter.embedding.engine.a aVar;
        j();
        StringBuilder sb = new StringBuilder();
        sb.append("Received onWindowFocusChanged: ");
        sb.append(z9 ? "true" : "false");
        r6.b.f("FlutterActivityAndFragmentDelegate", sb.toString());
        if (!this.f9820a.x() || (aVar = this.f9821b) == null) {
            return;
        }
        if (z9) {
            aVar.k().a();
        } else {
            aVar.k().f();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void H() {
        this.f9820a = null;
        this.f9821b = null;
        this.f9822c = null;
        this.f9823d = null;
    }

    void I() {
        io.flutter.embedding.engine.d dVar;
        d.b l10;
        r6.b.f("FlutterActivityAndFragmentDelegate", "Setting up FlutterEngine.");
        String k10 = this.f9820a.k();
        if (k10 != null) {
            io.flutter.embedding.engine.a a10 = io.flutter.embedding.engine.b.b().a(k10);
            this.f9821b = a10;
            this.f9825f = true;
            if (a10 != null) {
                return;
            }
            throw new IllegalStateException("The requested cached FlutterEngine did not exist in the FlutterEngineCache: '" + k10 + "'");
        }
        d dVar2 = this.f9820a;
        io.flutter.embedding.engine.a d10 = dVar2.d(dVar2.getContext());
        this.f9821b = d10;
        if (d10 != null) {
            this.f9825f = true;
            return;
        }
        String t9 = this.f9820a.t();
        if (t9 != null) {
            dVar = io.flutter.embedding.engine.e.b().a(t9);
            if (dVar == null) {
                throw new IllegalStateException("The requested cached FlutterEngineGroup did not exist in the FlutterEngineGroupCache: '" + t9 + "'");
            }
            l10 = new d.b(this.f9820a.getContext());
        } else {
            r6.b.f("FlutterActivityAndFragmentDelegate", "No preferred FlutterEngine was provided. Creating a new FlutterEngine for this FlutterFragment.");
            dVar = this.f9830k;
            if (dVar == null) {
                dVar = new io.flutter.embedding.engine.d(this.f9820a.getContext(), this.f9820a.C().b());
            }
            l10 = new d.b(this.f9820a.getContext()).h(false).l(this.f9820a.l());
        }
        this.f9821b = dVar.a(g(l10));
        this.f9825f = false;
    }

    void J() {
        io.flutter.plugin.platform.g gVar = this.f9823d;
        if (gVar != null) {
            gVar.E();
        }
    }

    @Override // io.flutter.embedding.android.b
    public void c() {
        if (!this.f9820a.w()) {
            this.f9820a.c();
            return;
        }
        throw new AssertionError("The internal FlutterEngine created by " + this.f9820a + " has been attached to by another activity. To persist a FlutterEngine beyond the ownership of this activity, explicitly create a FlutterEngine");
    }

    @Override // io.flutter.embedding.android.b
    /* renamed from: k */
    public Activity d() {
        Activity activity = this.f9820a.getActivity();
        if (activity != null) {
            return activity;
        }
        throw new AssertionError("FlutterActivityAndFragmentDelegate's getAppComponent should only be queried after onAttach, when the host's activity should always be non-null");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public io.flutter.embedding.engine.a l() {
        return this.f9821b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean m() {
        return this.f9828i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean n() {
        return this.f9825f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p(int i10, int i11, Intent intent) {
        j();
        if (this.f9821b == null) {
            r6.b.g("FlutterActivityAndFragmentDelegate", "onActivityResult() invoked before FlutterFragment was attached to an Activity.");
            return;
        }
        r6.b.f("FlutterActivityAndFragmentDelegate", "Forwarding onActivityResult() to FlutterEngine:\nrequestCode: " + i10 + "\nresultCode: " + i11 + "\ndata: " + intent);
        this.f9821b.i().onActivityResult(i10, i11, intent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q(Context context) {
        j();
        if (this.f9821b == null) {
            I();
        }
        if (this.f9820a.v()) {
            r6.b.f("FlutterActivityAndFragmentDelegate", "Attaching FlutterEngine to the Activity that owns this delegate.");
            this.f9821b.i().e(this, this.f9820a.getLifecycle());
        }
        d dVar = this.f9820a;
        this.f9823d = dVar.n(dVar.getActivity(), this.f9821b);
        this.f9820a.g(this.f9821b);
        this.f9828i = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r() {
        j();
        if (this.f9821b == null) {
            r6.b.g("FlutterActivityAndFragmentDelegate", "Invoked onBackPressed() before FlutterFragment was attached to an Activity.");
            return;
        }
        r6.b.f("FlutterActivityAndFragmentDelegate", "Forwarding onBackPressed() to FlutterEngine.");
        this.f9821b.n().a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View s(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, int i10, boolean z9) {
        t tVar;
        r6.b.f("FlutterActivityAndFragmentDelegate", "Creating FlutterView.");
        j();
        if (this.f9820a.D() == e0.surface) {
            m mVar = new m(this.f9820a.getContext(), this.f9820a.E() == f0.transparent);
            this.f9820a.z(mVar);
            tVar = new t(this.f9820a.getContext(), mVar);
        } else {
            n nVar = new n(this.f9820a.getContext());
            nVar.setOpaque(this.f9820a.E() == f0.opaque);
            this.f9820a.s(nVar);
            tVar = new t(this.f9820a.getContext(), nVar);
        }
        this.f9822c = tVar;
        this.f9822c.k(this.f9831l);
        if (this.f9820a.p()) {
            r6.b.f("FlutterActivityAndFragmentDelegate", "Attaching FlutterEngine to FlutterView.");
            this.f9822c.n(this.f9821b);
        }
        this.f9822c.setId(i10);
        if (z9) {
            h(this.f9822c);
        }
        return this.f9822c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void t() {
        r6.b.f("FlutterActivityAndFragmentDelegate", "onDestroyView()");
        j();
        if (this.f9824e != null) {
            this.f9822c.getViewTreeObserver().removeOnPreDrawListener(this.f9824e);
            this.f9824e = null;
        }
        t tVar = this.f9822c;
        if (tVar != null) {
            tVar.s();
            this.f9822c.y(this.f9831l);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u() {
        io.flutter.embedding.engine.a aVar;
        if (this.f9828i) {
            r6.b.f("FlutterActivityAndFragmentDelegate", "onDetach()");
            j();
            this.f9820a.h(this.f9821b);
            if (this.f9820a.v()) {
                r6.b.f("FlutterActivityAndFragmentDelegate", "Detaching FlutterEngine from the Activity that owns this Fragment.");
                if (this.f9820a.getActivity().isChangingConfigurations()) {
                    this.f9821b.i().h();
                } else {
                    this.f9821b.i().f();
                }
            }
            io.flutter.plugin.platform.g gVar = this.f9823d;
            if (gVar != null) {
                gVar.q();
                this.f9823d = null;
            }
            if (this.f9820a.x() && (aVar = this.f9821b) != null) {
                aVar.k().b();
            }
            if (this.f9820a.w()) {
                this.f9821b.g();
                if (this.f9820a.k() != null) {
                    io.flutter.embedding.engine.b.b().d(this.f9820a.k());
                }
                this.f9821b = null;
            }
            this.f9828i = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v(Intent intent) {
        j();
        if (this.f9821b == null) {
            r6.b.g("FlutterActivityAndFragmentDelegate", "onNewIntent() invoked before FlutterFragment was attached to an Activity.");
            return;
        }
        r6.b.f("FlutterActivityAndFragmentDelegate", "Forwarding onNewIntent() to FlutterEngine and sending pushRouteInformation message.");
        this.f9821b.i().d(intent);
        String o10 = o(intent);
        if (o10 == null || o10.isEmpty()) {
            return;
        }
        this.f9821b.n().b(o10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w() {
        io.flutter.embedding.engine.a aVar;
        r6.b.f("FlutterActivityAndFragmentDelegate", "onPause()");
        j();
        if (!this.f9820a.x() || (aVar = this.f9821b) == null) {
            return;
        }
        aVar.k().c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void x() {
        r6.b.f("FlutterActivityAndFragmentDelegate", "onPostResume()");
        j();
        if (this.f9821b == null) {
            r6.b.g("FlutterActivityAndFragmentDelegate", "onPostResume() invoked before FlutterFragment was attached to an Activity.");
            return;
        }
        J();
        this.f9821b.p().n0();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void y(int i10, String[] strArr, int[] iArr) {
        j();
        if (this.f9821b == null) {
            r6.b.g("FlutterActivityAndFragmentDelegate", "onRequestPermissionResult() invoked before FlutterFragment was attached to an Activity.");
            return;
        }
        r6.b.f("FlutterActivityAndFragmentDelegate", "Forwarding onRequestPermissionsResult() to FlutterEngine:\nrequestCode: " + i10 + "\npermissions: " + Arrays.toString(strArr) + "\ngrantResults: " + Arrays.toString(iArr));
        this.f9821b.i().onRequestPermissionsResult(i10, strArr, iArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void z(Bundle bundle) {
        Bundle bundle2;
        r6.b.f("FlutterActivityAndFragmentDelegate", "onRestoreInstanceState. Giving framework and plugins an opportunity to restore state.");
        j();
        byte[] bArr = null;
        if (bundle != null) {
            Bundle bundle3 = bundle.getBundle("plugins");
            bArr = bundle.getByteArray("framework");
            bundle2 = bundle3;
        } else {
            bundle2 = null;
        }
        if (this.f9820a.l()) {
            this.f9821b.t().j(bArr);
        }
        if (this.f9820a.v()) {
            this.f9821b.i().a(bundle2);
        }
    }
}
