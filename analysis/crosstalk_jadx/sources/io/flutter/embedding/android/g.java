package io.flutter.embedding.android;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import io.flutter.embedding.android.c;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class g extends Fragment implements c.d, ComponentCallbacks2, c.InterfaceC0140c {

    /* renamed from: l0  reason: collision with root package name */
    public static final int f9851l0 = View.generateViewId();

    /* renamed from: i0  reason: collision with root package name */
    io.flutter.embedding.android.c f9853i0;

    /* renamed from: h0  reason: collision with root package name */
    private final ViewTreeObserver.OnWindowFocusChangeListener f9852h0 = new a();

    /* renamed from: j0  reason: collision with root package name */
    private c.InterfaceC0140c f9854j0 = this;

    /* renamed from: k0  reason: collision with root package name */
    private final androidx.activity.t f9855k0 = new b(true);

    /* loaded from: classes.dex */
    class a implements ViewTreeObserver.OnWindowFocusChangeListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
        public void onWindowFocusChanged(boolean z9) {
            if (g.this.j2("onWindowFocusChanged")) {
                g.this.f9853i0.G(z9);
            }
        }
    }

    /* loaded from: classes.dex */
    class b extends androidx.activity.t {
        b(boolean z9) {
            super(z9);
        }

        @Override // androidx.activity.t
        public void d() {
            g.this.e2();
        }
    }

    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        private final Class<? extends g> f9858a;

        /* renamed from: b  reason: collision with root package name */
        private final String f9859b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f9860c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f9861d;

        /* renamed from: e  reason: collision with root package name */
        private e0 f9862e;

        /* renamed from: f  reason: collision with root package name */
        private f0 f9863f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f9864g;

        /* renamed from: h  reason: collision with root package name */
        private boolean f9865h;

        /* renamed from: i  reason: collision with root package name */
        private boolean f9866i;

        public c(Class<? extends g> cls, String str) {
            this.f9860c = false;
            this.f9861d = false;
            this.f9862e = e0.surface;
            this.f9863f = f0.transparent;
            this.f9864g = true;
            this.f9865h = false;
            this.f9866i = false;
            this.f9858a = cls;
            this.f9859b = str;
        }

        private c(String str) {
            this(g.class, str);
        }

        /* synthetic */ c(String str, a aVar) {
            this(str);
        }

        public <T extends g> T a() {
            try {
                T t9 = (T) this.f9858a.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                if (t9 != null) {
                    t9.S1(b());
                    return t9;
                }
                throw new RuntimeException("The FlutterFragment subclass sent in the constructor (" + this.f9858a.getCanonicalName() + ") does not match the expected return type.");
            } catch (Exception e10) {
                throw new RuntimeException("Could not instantiate FlutterFragment subclass (" + this.f9858a.getName() + ")", e10);
            }
        }

        protected Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putString("cached_engine_id", this.f9859b);
            bundle.putBoolean("destroy_engine_with_fragment", this.f9860c);
            bundle.putBoolean("handle_deeplinking", this.f9861d);
            e0 e0Var = this.f9862e;
            if (e0Var == null) {
                e0Var = e0.surface;
            }
            bundle.putString("flutterview_render_mode", e0Var.name());
            f0 f0Var = this.f9863f;
            if (f0Var == null) {
                f0Var = f0.transparent;
            }
            bundle.putString("flutterview_transparency_mode", f0Var.name());
            bundle.putBoolean("should_attach_engine_to_activity", this.f9864g);
            bundle.putBoolean("should_automatically_handle_on_back_pressed", this.f9865h);
            bundle.putBoolean("should_delay_first_android_view_draw", this.f9866i);
            return bundle;
        }

        public c c(boolean z9) {
            this.f9860c = z9;
            return this;
        }

        public c d(Boolean bool) {
            this.f9861d = bool.booleanValue();
            return this;
        }

        public c e(e0 e0Var) {
            this.f9862e = e0Var;
            return this;
        }

        public c f(boolean z9) {
            this.f9864g = z9;
            return this;
        }

        public c g(boolean z9) {
            this.f9866i = z9;
            return this;
        }

        public c h(f0 f0Var) {
            this.f9863f = f0Var;
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: d  reason: collision with root package name */
        private List<String> f9870d;

        /* renamed from: b  reason: collision with root package name */
        private String f9868b = "main";

        /* renamed from: c  reason: collision with root package name */
        private String f9869c = null;

        /* renamed from: e  reason: collision with root package name */
        private String f9871e = "/";

        /* renamed from: f  reason: collision with root package name */
        private boolean f9872f = false;

        /* renamed from: g  reason: collision with root package name */
        private String f9873g = null;

        /* renamed from: h  reason: collision with root package name */
        private io.flutter.embedding.engine.g f9874h = null;

        /* renamed from: i  reason: collision with root package name */
        private e0 f9875i = e0.surface;

        /* renamed from: j  reason: collision with root package name */
        private f0 f9876j = f0.transparent;

        /* renamed from: k  reason: collision with root package name */
        private boolean f9877k = true;

        /* renamed from: l  reason: collision with root package name */
        private boolean f9878l = false;

        /* renamed from: m  reason: collision with root package name */
        private boolean f9879m = false;

        /* renamed from: a  reason: collision with root package name */
        private final Class<? extends g> f9867a = g.class;

        public d a(String str) {
            this.f9873g = str;
            return this;
        }

        public <T extends g> T b() {
            try {
                T t9 = (T) this.f9867a.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                if (t9 != null) {
                    t9.S1(c());
                    return t9;
                }
                throw new RuntimeException("The FlutterFragment subclass sent in the constructor (" + this.f9867a.getCanonicalName() + ") does not match the expected return type.");
            } catch (Exception e10) {
                throw new RuntimeException("Could not instantiate FlutterFragment subclass (" + this.f9867a.getName() + ")", e10);
            }
        }

        protected Bundle c() {
            Bundle bundle = new Bundle();
            bundle.putString("initial_route", this.f9871e);
            bundle.putBoolean("handle_deeplinking", this.f9872f);
            bundle.putString("app_bundle_path", this.f9873g);
            bundle.putString("dart_entrypoint", this.f9868b);
            bundle.putString("dart_entrypoint_uri", this.f9869c);
            bundle.putStringArrayList("dart_entrypoint_args", this.f9870d != null ? new ArrayList<>(this.f9870d) : null);
            io.flutter.embedding.engine.g gVar = this.f9874h;
            if (gVar != null) {
                bundle.putStringArray("initialization_args", gVar.b());
            }
            e0 e0Var = this.f9875i;
            if (e0Var == null) {
                e0Var = e0.surface;
            }
            bundle.putString("flutterview_render_mode", e0Var.name());
            f0 f0Var = this.f9876j;
            if (f0Var == null) {
                f0Var = f0.transparent;
            }
            bundle.putString("flutterview_transparency_mode", f0Var.name());
            bundle.putBoolean("should_attach_engine_to_activity", this.f9877k);
            bundle.putBoolean("destroy_engine_with_fragment", true);
            bundle.putBoolean("should_automatically_handle_on_back_pressed", this.f9878l);
            bundle.putBoolean("should_delay_first_android_view_draw", this.f9879m);
            return bundle;
        }

        public d d(String str) {
            this.f9868b = str;
            return this;
        }

        public d e(List<String> list) {
            this.f9870d = list;
            return this;
        }

        public d f(String str) {
            this.f9869c = str;
            return this;
        }

        public d g(io.flutter.embedding.engine.g gVar) {
            this.f9874h = gVar;
            return this;
        }

        public d h(Boolean bool) {
            this.f9872f = bool.booleanValue();
            return this;
        }

        public d i(String str) {
            this.f9871e = str;
            return this;
        }

        public d j(e0 e0Var) {
            this.f9875i = e0Var;
            return this;
        }

        public d k(boolean z9) {
            this.f9877k = z9;
            return this;
        }

        public d l(boolean z9) {
            this.f9879m = z9;
            return this;
        }

        public d m(f0 f0Var) {
            this.f9876j = f0Var;
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        private final Class<? extends g> f9880a;

        /* renamed from: b  reason: collision with root package name */
        private final String f9881b;

        /* renamed from: c  reason: collision with root package name */
        private String f9882c;

        /* renamed from: d  reason: collision with root package name */
        private String f9883d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f9884e;

        /* renamed from: f  reason: collision with root package name */
        private e0 f9885f;

        /* renamed from: g  reason: collision with root package name */
        private f0 f9886g;

        /* renamed from: h  reason: collision with root package name */
        private boolean f9887h;

        /* renamed from: i  reason: collision with root package name */
        private boolean f9888i;

        /* renamed from: j  reason: collision with root package name */
        private boolean f9889j;

        public e(Class<? extends g> cls, String str) {
            this.f9882c = "main";
            this.f9883d = "/";
            this.f9884e = false;
            this.f9885f = e0.surface;
            this.f9886g = f0.transparent;
            this.f9887h = true;
            this.f9888i = false;
            this.f9889j = false;
            this.f9880a = cls;
            this.f9881b = str;
        }

        public e(String str) {
            this(g.class, str);
        }

        public <T extends g> T a() {
            try {
                T t9 = (T) this.f9880a.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                if (t9 != null) {
                    t9.S1(b());
                    return t9;
                }
                throw new RuntimeException("The FlutterFragment subclass sent in the constructor (" + this.f9880a.getCanonicalName() + ") does not match the expected return type.");
            } catch (Exception e10) {
                throw new RuntimeException("Could not instantiate FlutterFragment subclass (" + this.f9880a.getName() + ")", e10);
            }
        }

        protected Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putString("cached_engine_group_id", this.f9881b);
            bundle.putString("dart_entrypoint", this.f9882c);
            bundle.putString("initial_route", this.f9883d);
            bundle.putBoolean("handle_deeplinking", this.f9884e);
            e0 e0Var = this.f9885f;
            if (e0Var == null) {
                e0Var = e0.surface;
            }
            bundle.putString("flutterview_render_mode", e0Var.name());
            f0 f0Var = this.f9886g;
            if (f0Var == null) {
                f0Var = f0.transparent;
            }
            bundle.putString("flutterview_transparency_mode", f0Var.name());
            bundle.putBoolean("should_attach_engine_to_activity", this.f9887h);
            bundle.putBoolean("destroy_engine_with_fragment", true);
            bundle.putBoolean("should_automatically_handle_on_back_pressed", this.f9888i);
            bundle.putBoolean("should_delay_first_android_view_draw", this.f9889j);
            return bundle;
        }

        public e c(String str) {
            this.f9882c = str;
            return this;
        }

        public e d(boolean z9) {
            this.f9884e = z9;
            return this;
        }

        public e e(String str) {
            this.f9883d = str;
            return this;
        }

        public e f(e0 e0Var) {
            this.f9885f = e0Var;
            return this;
        }

        public e g(boolean z9) {
            this.f9887h = z9;
            return this;
        }

        public e h(boolean z9) {
            this.f9889j = z9;
            return this;
        }

        public e i(f0 f0Var) {
            this.f9886g = f0Var;
            return this;
        }
    }

    public g() {
        S1(new Bundle());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j2(String str) {
        StringBuilder sb;
        String str2;
        io.flutter.embedding.android.c cVar = this.f9853i0;
        if (cVar == null) {
            sb = new StringBuilder();
            sb.append("FlutterFragment ");
            sb.append(hashCode());
            sb.append(" ");
            sb.append(str);
            str2 = " called after release.";
        } else if (cVar.m()) {
            return true;
        } else {
            sb = new StringBuilder();
            sb.append("FlutterFragment ");
            sb.append(hashCode());
            sb.append(" ");
            sb.append(str);
            str2 = " called after detach.";
        }
        sb.append(str2);
        r6.b.g("FlutterFragment", sb.toString());
        return false;
    }

    public static c k2(String str) {
        return new c(str, (a) null);
    }

    public static d l2() {
        return new d();
    }

    public static e m2(String str) {
        return new e(str);
    }

    @Override // io.flutter.embedding.android.c.d
    public String A() {
        return P().getString("app_bundle_path");
    }

    @Override // io.flutter.embedding.android.c.InterfaceC0140c
    public io.flutter.embedding.android.c B(c.d dVar) {
        return new io.flutter.embedding.android.c(dVar);
    }

    @Override // io.flutter.embedding.android.c.d
    public io.flutter.embedding.engine.g C() {
        String[] stringArray = P().getStringArray("initialization_args");
        if (stringArray == null) {
            stringArray = new String[0];
        }
        return new io.flutter.embedding.engine.g(stringArray);
    }

    @Override // io.flutter.embedding.android.c.d
    public e0 D() {
        return e0.valueOf(P().getString("flutterview_render_mode", e0.surface.name()));
    }

    @Override // io.flutter.embedding.android.c.d
    public f0 E() {
        return f0.valueOf(P().getString("flutterview_transparency_mode", f0.transparent.name()));
    }

    @Override // androidx.fragment.app.Fragment
    public void G0(int i10, int i11, Intent intent) {
        if (j2("onActivityResult")) {
            this.f9853i0.p(i10, i11, intent);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void I0(Context context) {
        super.I0(context);
        io.flutter.embedding.android.c B = this.f9854j0.B(this);
        this.f9853i0 = B;
        B.q(context);
        if (P().getBoolean("should_automatically_handle_on_back_pressed", false)) {
            L1().getOnBackPressedDispatcher().h(this, this.f9855k0);
        }
        context.registerComponentCallbacks(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void L0(Bundle bundle) {
        super.L0(bundle);
        this.f9853i0.z(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View P0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.f9853i0.s(layoutInflater, viewGroup, bundle, f9851l0, i2());
    }

    @Override // androidx.fragment.app.Fragment
    public void S0() {
        super.S0();
        N1().getViewTreeObserver().removeOnWindowFocusChangeListener(this.f9852h0);
        if (j2("onDestroyView")) {
            this.f9853i0.t();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void T0() {
        getContext().unregisterComponentCallbacks(this);
        super.T0();
        io.flutter.embedding.android.c cVar = this.f9853i0;
        if (cVar != null) {
            cVar.u();
            this.f9853i0.H();
            this.f9853i0 = null;
            return;
        }
        r6.b.f("FlutterFragment", "FlutterFragment " + this + " onDetach called after release.");
    }

    @Override // io.flutter.plugin.platform.g.d
    public boolean a() {
        androidx.fragment.app.s L;
        if (!P().getBoolean("should_automatically_handle_on_back_pressed", false) || (L = L()) == null) {
            return false;
        }
        this.f9855k0.j(false);
        L.getOnBackPressedDispatcher().k();
        this.f9855k0.j(true);
        return true;
    }

    @Override // io.flutter.embedding.android.c.d
    public void b() {
        androidx.fragment.app.s L = L();
        if (L instanceof io.flutter.embedding.engine.renderer.d) {
            ((io.flutter.embedding.engine.renderer.d) L).b();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void b1() {
        super.b1();
        if (j2("onPause")) {
            this.f9853i0.w();
        }
    }

    @Override // io.flutter.embedding.android.c.d
    public void c() {
        r6.b.g("FlutterFragment", "FlutterFragment " + this + " connection to the engine " + c2() + " evicted by another attaching activity");
        io.flutter.embedding.android.c cVar = this.f9853i0;
        if (cVar != null) {
            cVar.t();
            this.f9853i0.u();
        }
    }

    public io.flutter.embedding.engine.a c2() {
        return this.f9853i0.l();
    }

    @Override // io.flutter.embedding.android.c.d, io.flutter.embedding.android.f
    public io.flutter.embedding.engine.a d(Context context) {
        androidx.fragment.app.s L = L();
        if (L instanceof f) {
            r6.b.f("FlutterFragment", "Deferring to attached Activity to provide a FlutterEngine.");
            return ((f) L).d(getContext());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d2() {
        return this.f9853i0.n();
    }

    @Override // io.flutter.embedding.android.c.d
    public void e() {
        androidx.fragment.app.s L = L();
        if (L instanceof io.flutter.embedding.engine.renderer.d) {
            ((io.flutter.embedding.engine.renderer.d) L).e();
        }
    }

    public void e2() {
        if (j2("onBackPressed")) {
            this.f9853i0.r();
        }
    }

    @Override // io.flutter.plugin.platform.g.d
    public /* synthetic */ void f(boolean z9) {
        io.flutter.plugin.platform.i.a(this, z9);
    }

    @Override // androidx.fragment.app.Fragment
    public void f1(int i10, String[] strArr, int[] iArr) {
        if (j2("onRequestPermissionsResult")) {
            this.f9853i0.y(i10, strArr, iArr);
        }
    }

    public void f2(Intent intent) {
        if (j2("onNewIntent")) {
            this.f9853i0.v(intent);
        }
    }

    @Override // io.flutter.embedding.android.c.d, io.flutter.embedding.android.e
    public void g(io.flutter.embedding.engine.a aVar) {
        androidx.fragment.app.s L = L();
        if (L instanceof io.flutter.embedding.android.e) {
            ((io.flutter.embedding.android.e) L).g(aVar);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void g1() {
        super.g1();
        if (j2("onResume")) {
            this.f9853i0.A();
        }
    }

    public void g2() {
        if (j2("onPostResume")) {
            this.f9853i0.x();
        }
    }

    @Override // io.flutter.embedding.android.c.d
    public /* bridge */ /* synthetic */ Activity getActivity() {
        return super.L();
    }

    @Override // io.flutter.embedding.android.c.d, io.flutter.embedding.android.e
    public void h(io.flutter.embedding.engine.a aVar) {
        androidx.fragment.app.s L = L();
        if (L instanceof io.flutter.embedding.android.e) {
            ((io.flutter.embedding.android.e) L).h(aVar);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void h1(Bundle bundle) {
        super.h1(bundle);
        if (j2("onSaveInstanceState")) {
            this.f9853i0.B(bundle);
        }
    }

    public void h2() {
        if (j2("onUserLeaveHint")) {
            this.f9853i0.F();
        }
    }

    @Override // io.flutter.embedding.android.c.d
    public List<String> i() {
        return P().getStringArrayList("dart_entrypoint_args");
    }

    @Override // androidx.fragment.app.Fragment
    public void i1() {
        super.i1();
        if (j2("onStart")) {
            this.f9853i0.C();
        }
    }

    boolean i2() {
        return P().getBoolean("should_delay_first_android_view_draw");
    }

    @Override // androidx.fragment.app.Fragment
    public void j1() {
        super.j1();
        if (j2("onStop")) {
            this.f9853i0.D();
        }
    }

    @Override // io.flutter.embedding.android.c.d
    public String k() {
        return P().getString("cached_engine_id", null);
    }

    @Override // androidx.fragment.app.Fragment
    public void k1(View view, Bundle bundle) {
        super.k1(view, bundle);
        view.getViewTreeObserver().addOnWindowFocusChangeListener(this.f9852h0);
    }

    @Override // io.flutter.embedding.android.c.d
    public boolean l() {
        return P().containsKey("enable_state_restoration") ? P().getBoolean("enable_state_restoration") : k() == null;
    }

    @Override // io.flutter.embedding.android.c.d
    public String m() {
        return P().getString("dart_entrypoint", "main");
    }

    @Override // io.flutter.embedding.android.c.d
    public io.flutter.plugin.platform.g n(Activity activity, io.flutter.embedding.engine.a aVar) {
        if (activity != null) {
            return new io.flutter.plugin.platform.g(L(), aVar.o(), this);
        }
        return null;
    }

    @Override // io.flutter.embedding.android.c.d
    public boolean o() {
        return P().getBoolean("handle_deeplinking");
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        if (j2("onTrimMemory")) {
            this.f9853i0.E(i10);
        }
    }

    @Override // io.flutter.embedding.android.c.d
    public boolean p() {
        return true;
    }

    @Override // io.flutter.embedding.android.c.d
    public void s(n nVar) {
    }

    @Override // io.flutter.embedding.android.c.d
    public String t() {
        return P().getString("cached_engine_group_id", null);
    }

    @Override // io.flutter.embedding.android.c.d
    public String u() {
        return P().getString("initial_route");
    }

    @Override // io.flutter.embedding.android.c.d
    public boolean v() {
        return P().getBoolean("should_attach_engine_to_activity");
    }

    @Override // io.flutter.embedding.android.c.d
    public boolean w() {
        boolean z9 = P().getBoolean("destroy_engine_with_fragment", false);
        return (k() != null || this.f9853i0.n()) ? z9 : P().getBoolean("destroy_engine_with_fragment", true);
    }

    @Override // io.flutter.embedding.android.c.d
    public boolean x() {
        return true;
    }

    @Override // io.flutter.embedding.android.c.d
    public String y() {
        return P().getString("dart_entrypoint_uri");
    }

    @Override // io.flutter.embedding.android.c.d
    public void z(m mVar) {
    }
}
