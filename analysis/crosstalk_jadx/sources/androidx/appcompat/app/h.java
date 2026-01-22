package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.view.b;
import androidx.appcompat.view.f;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.appcompat.widget.k1;
import androidx.appcompat.widget.l2;
import androidx.appcompat.widget.w2;
import androidx.appcompat.widget.x2;
import androidx.core.content.res.h;
import androidx.core.view.a3;
import androidx.core.view.g3;
import androidx.core.view.j;
import androidx.core.view.l0;
import androidx.core.view.v0;
import androidx.core.view.y2;
import androidx.lifecycle.g;
import com.google.android.libraries.barhopper.RecognitionOptions;
import com.pichillilorenzo.flutter_inappwebview_android.R;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class h extends androidx.appcompat.app.g implements g.a, LayoutInflater.Factory2 {

    /* renamed from: n0  reason: collision with root package name */
    private static final l0.g<String, Integer> f412n0 = new l0.g<>();

    /* renamed from: o0  reason: collision with root package name */
    private static final boolean f413o0 = false;

    /* renamed from: p0  reason: collision with root package name */
    private static final int[] f414p0 = {16842836};

    /* renamed from: q0  reason: collision with root package name */
    private static final boolean f415q0 = !"robolectric".equals(Build.FINGERPRINT);

    /* renamed from: r0  reason: collision with root package name */
    private static final boolean f416r0 = true;
    PopupWindow A;
    Runnable B;
    y2 C;
    private boolean D;
    private boolean E;
    ViewGroup F;
    private TextView G;
    private View H;
    private boolean I;
    private boolean J;
    boolean K;
    boolean L;
    boolean M;
    boolean N;
    boolean O;
    private boolean P;
    private u[] Q;
    private u R;
    private boolean S;
    private boolean T;
    private boolean U;
    boolean V;
    private Configuration W;
    private int X;
    private int Y;
    private int Z;

    /* renamed from: a0  reason: collision with root package name */
    private boolean f417a0;

    /* renamed from: b0  reason: collision with root package name */
    private q f418b0;

    /* renamed from: c0  reason: collision with root package name */
    private q f419c0;

    /* renamed from: d0  reason: collision with root package name */
    boolean f420d0;

    /* renamed from: e0  reason: collision with root package name */
    int f421e0;

    /* renamed from: f0  reason: collision with root package name */
    private final Runnable f422f0;

    /* renamed from: g0  reason: collision with root package name */
    private boolean f423g0;

    /* renamed from: h0  reason: collision with root package name */
    private Rect f424h0;

    /* renamed from: i0  reason: collision with root package name */
    private Rect f425i0;

    /* renamed from: j0  reason: collision with root package name */
    private androidx.appcompat.app.n f426j0;

    /* renamed from: k0  reason: collision with root package name */
    private androidx.appcompat.app.r f427k0;

    /* renamed from: l0  reason: collision with root package name */
    private OnBackInvokedDispatcher f428l0;

    /* renamed from: m0  reason: collision with root package name */
    private OnBackInvokedCallback f429m0;

    /* renamed from: n  reason: collision with root package name */
    final Object f430n;

    /* renamed from: o  reason: collision with root package name */
    final Context f431o;

    /* renamed from: p  reason: collision with root package name */
    Window f432p;

    /* renamed from: q  reason: collision with root package name */
    private o f433q;

    /* renamed from: r  reason: collision with root package name */
    final androidx.appcompat.app.e f434r;

    /* renamed from: s  reason: collision with root package name */
    androidx.appcompat.app.a f435s;

    /* renamed from: t  reason: collision with root package name */
    MenuInflater f436t;

    /* renamed from: u  reason: collision with root package name */
    private CharSequence f437u;

    /* renamed from: v  reason: collision with root package name */
    private k1 f438v;

    /* renamed from: w  reason: collision with root package name */
    private C0009h f439w;

    /* renamed from: x  reason: collision with root package name */
    private v f440x;

    /* renamed from: y  reason: collision with root package name */
    androidx.appcompat.view.b f441y;

    /* renamed from: z  reason: collision with root package name */
    ActionBarContextView f442z;

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h hVar = h.this;
            if ((hVar.f421e0 & 1) != 0) {
                hVar.i0(0);
            }
            h hVar2 = h.this;
            if ((hVar2.f421e0 & RecognitionOptions.AZTEC) != 0) {
                hVar2.i0(108);
            }
            h hVar3 = h.this;
            hVar3.f420d0 = false;
            hVar3.f421e0 = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements l0 {
        b() {
        }

        @Override // androidx.core.view.l0
        public g3 a(View view, g3 g3Var) {
            int k10 = g3Var.k();
            int e12 = h.this.e1(g3Var, null);
            if (k10 != e12) {
                g3Var = g3Var.o(g3Var.i(), e12, g3Var.j(), g3Var.h());
            }
            return v0.d0(view, g3Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements ContentFrameLayout.a {
        c() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void a() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void onDetachedFromWindow() {
            h.this.g0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d implements Runnable {

        /* loaded from: classes.dex */
        class a extends a3 {
            a() {
            }

            @Override // androidx.core.view.z2
            public void b(View view) {
                h.this.f442z.setAlpha(1.0f);
                h.this.C.h(null);
                h.this.C = null;
            }

            @Override // androidx.core.view.a3, androidx.core.view.z2
            public void c(View view) {
                h.this.f442z.setVisibility(0);
            }
        }

        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h hVar = h.this;
            hVar.A.showAtLocation(hVar.f442z, 55, 0, 0);
            h.this.j0();
            if (!h.this.U0()) {
                h.this.f442z.setAlpha(1.0f);
                h.this.f442z.setVisibility(0);
                return;
            }
            h.this.f442z.setAlpha(0.0f);
            h hVar2 = h.this;
            hVar2.C = v0.e(hVar2.f442z).b(1.0f);
            h.this.C.h(new a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e extends a3 {
        e() {
        }

        @Override // androidx.core.view.z2
        public void b(View view) {
            h.this.f442z.setAlpha(1.0f);
            h.this.C.h(null);
            h.this.C = null;
        }

        @Override // androidx.core.view.a3, androidx.core.view.z2
        public void c(View view) {
            h.this.f442z.setVisibility(0);
            if (h.this.f442z.getParent() instanceof View) {
                v0.o0((View) h.this.f442z.getParent());
            }
        }
    }

    /* loaded from: classes.dex */
    private class f implements androidx.appcompat.app.b {
        f() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface g {
        boolean a(int i10);

        View onCreatePanelView(int i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.app.h$h  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public final class C0009h implements m.a {
        C0009h() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void b(androidx.appcompat.view.menu.g gVar, boolean z9) {
            h.this.Z(gVar);
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean c(androidx.appcompat.view.menu.g gVar) {
            Window.Callback v02 = h.this.v0();
            if (v02 != null) {
                v02.onMenuOpened(108, gVar);
                return true;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class i implements b.a {

        /* renamed from: a  reason: collision with root package name */
        private b.a f451a;

        /* loaded from: classes.dex */
        class a extends a3 {
            a() {
            }

            @Override // androidx.core.view.z2
            public void b(View view) {
                h.this.f442z.setVisibility(8);
                h hVar = h.this;
                PopupWindow popupWindow = hVar.A;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (hVar.f442z.getParent() instanceof View) {
                    v0.o0((View) h.this.f442z.getParent());
                }
                h.this.f442z.k();
                h.this.C.h(null);
                h hVar2 = h.this;
                hVar2.C = null;
                v0.o0(hVar2.F);
            }
        }

        public i(b.a aVar) {
            this.f451a = aVar;
        }

        @Override // androidx.appcompat.view.b.a
        public void a(androidx.appcompat.view.b bVar) {
            this.f451a.a(bVar);
            h hVar = h.this;
            if (hVar.A != null) {
                hVar.f432p.getDecorView().removeCallbacks(h.this.B);
            }
            h hVar2 = h.this;
            if (hVar2.f442z != null) {
                hVar2.j0();
                h hVar3 = h.this;
                hVar3.C = v0.e(hVar3.f442z).b(0.0f);
                h.this.C.h(new a());
            }
            h hVar4 = h.this;
            androidx.appcompat.app.e eVar = hVar4.f434r;
            if (eVar != null) {
                eVar.onSupportActionModeFinished(hVar4.f441y);
            }
            h hVar5 = h.this;
            hVar5.f441y = null;
            v0.o0(hVar5.F);
            h.this.c1();
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(androidx.appcompat.view.b bVar, Menu menu) {
            return this.f451a.b(bVar, menu);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean c(androidx.appcompat.view.b bVar, Menu menu) {
            v0.o0(h.this.F);
            return this.f451a.c(bVar, menu);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean d(androidx.appcompat.view.b bVar, MenuItem menuItem) {
            return this.f451a.d(bVar, menuItem);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class j {
        static Context a(Context context, Configuration configuration) {
            return context.createConfigurationContext(configuration);
        }

        static void b(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i10 = configuration.densityDpi;
            int i11 = configuration2.densityDpi;
            if (i10 != i11) {
                configuration3.densityDpi = i11;
            }
        }

        static void c(Configuration configuration, Locale locale) {
            configuration.setLayoutDirection(locale);
        }

        static void d(Configuration configuration, Locale locale) {
            configuration.setLocale(locale);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class k {
        static boolean a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }

        static String b(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class l {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            LocaleList locales;
            LocaleList locales2;
            locales = configuration.getLocales();
            locales2 = configuration2.getLocales();
            if (locales.equals(locales2)) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }

        static androidx.core.os.j b(Configuration configuration) {
            LocaleList locales;
            locales = configuration.getLocales();
            return androidx.core.os.j.c(locales.toLanguageTags());
        }

        public static void c(androidx.core.os.j jVar) {
            LocaleList.setDefault(LocaleList.forLanguageTags(jVar.h()));
        }

        static void d(Configuration configuration, androidx.core.os.j jVar) {
            configuration.setLocales(LocaleList.forLanguageTags(jVar.h()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class m {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i10 = configuration.colorMode & 3;
            int i11 = configuration2.colorMode;
            if (i10 != (i11 & 3)) {
                configuration3.colorMode |= i11 & 3;
            }
            int i12 = configuration.colorMode & 12;
            int i13 = configuration2.colorMode;
            if (i12 != (i13 & 12)) {
                configuration3.colorMode |= i13 & 12;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class n {
        static OnBackInvokedDispatcher a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }

        static OnBackInvokedCallback b(Object obj, final h hVar) {
            Objects.requireNonNull(hVar);
            OnBackInvokedCallback onBackInvokedCallback = new OnBackInvokedCallback() { // from class: androidx.appcompat.app.k
                public final void onBackInvoked() {
                    h.this.D0();
                }
            };
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, onBackInvokedCallback);
            return onBackInvokedCallback;
        }

        static void c(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class o extends androidx.appcompat.view.k {

        /* renamed from: f  reason: collision with root package name */
        private g f454f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f455g;

        /* renamed from: h  reason: collision with root package name */
        private boolean f456h;

        /* renamed from: i  reason: collision with root package name */
        private boolean f457i;

        o(Window.Callback callback) {
            super(callback);
        }

        public boolean b(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.f456h = true;
                return callback.dispatchKeyEvent(keyEvent);
            } finally {
                this.f456h = false;
            }
        }

        public void c(Window.Callback callback) {
            try {
                this.f455g = true;
                callback.onContentChanged();
            } finally {
                this.f455g = false;
            }
        }

        public void d(Window.Callback callback, int i10, Menu menu) {
            try {
                this.f457i = true;
                callback.onPanelClosed(i10, menu);
            } finally {
                this.f457i = false;
            }
        }

        @Override // androidx.appcompat.view.k, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return this.f456h ? a().dispatchKeyEvent(keyEvent) : h.this.h0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // androidx.appcompat.view.k, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || h.this.G0(keyEvent.getKeyCode(), keyEvent);
        }

        void e(g gVar) {
            this.f454f = gVar;
        }

        final ActionMode f(ActionMode.Callback callback) {
            f.a aVar = new f.a(h.this.f431o, callback);
            androidx.appcompat.view.b P = h.this.P(aVar);
            if (P != null) {
                return aVar.e(P);
            }
            return null;
        }

        @Override // android.view.Window.Callback
        public void onContentChanged() {
            if (this.f455g) {
                a().onContentChanged();
            }
        }

        @Override // androidx.appcompat.view.k, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i10, Menu menu) {
            if (i10 != 0 || (menu instanceof androidx.appcompat.view.menu.g)) {
                return super.onCreatePanelMenu(i10, menu);
            }
            return false;
        }

        @Override // androidx.appcompat.view.k, android.view.Window.Callback
        public View onCreatePanelView(int i10) {
            View onCreatePanelView;
            g gVar = this.f454f;
            return (gVar == null || (onCreatePanelView = gVar.onCreatePanelView(i10)) == null) ? super.onCreatePanelView(i10) : onCreatePanelView;
        }

        @Override // androidx.appcompat.view.k, android.view.Window.Callback
        public boolean onMenuOpened(int i10, Menu menu) {
            super.onMenuOpened(i10, menu);
            h.this.J0(i10);
            return true;
        }

        @Override // androidx.appcompat.view.k, android.view.Window.Callback
        public void onPanelClosed(int i10, Menu menu) {
            if (this.f457i) {
                a().onPanelClosed(i10, menu);
                return;
            }
            super.onPanelClosed(i10, menu);
            h.this.K0(i10);
        }

        @Override // androidx.appcompat.view.k, android.view.Window.Callback
        public boolean onPreparePanel(int i10, View view, Menu menu) {
            androidx.appcompat.view.menu.g gVar = menu instanceof androidx.appcompat.view.menu.g ? (androidx.appcompat.view.menu.g) menu : null;
            if (i10 == 0 && gVar == null) {
                return false;
            }
            boolean z9 = true;
            if (gVar != null) {
                gVar.b0(true);
            }
            g gVar2 = this.f454f;
            z9 = (gVar2 == null || !gVar2.a(i10)) ? false : false;
            if (!z9) {
                z9 = super.onPreparePanel(i10, view, menu);
            }
            if (gVar != null) {
                gVar.b0(false);
            }
            return z9;
        }

        @Override // androidx.appcompat.view.k, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i10) {
            androidx.appcompat.view.menu.g gVar;
            u t02 = h.this.t0(0, true);
            if (t02 == null || (gVar = t02.f476j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i10);
            } else {
                super.onProvideKeyboardShortcuts(list, gVar, i10);
            }
        }

        @Override // androidx.appcompat.view.k, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            if (Build.VERSION.SDK_INT >= 23) {
                return null;
            }
            return h.this.B0() ? f(callback) : super.onWindowStartingActionMode(callback);
        }

        @Override // androidx.appcompat.view.k, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i10) {
            return (h.this.B0() && i10 == 0) ? f(callback) : super.onWindowStartingActionMode(callback, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class p extends q {

        /* renamed from: c  reason: collision with root package name */
        private final PowerManager f459c;

        p(Context context) {
            super();
            this.f459c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.h.q
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.h.q
        public int c() {
            return k.a(this.f459c) ? 2 : 1;
        }

        @Override // androidx.appcompat.app.h.q
        public void d() {
            h.this.T();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public abstract class q {

        /* renamed from: a  reason: collision with root package name */
        private BroadcastReceiver f461a;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class a extends BroadcastReceiver {
            a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                q.this.d();
            }
        }

        q() {
        }

        void a() {
            BroadcastReceiver broadcastReceiver = this.f461a;
            if (broadcastReceiver != null) {
                try {
                    h.this.f431o.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f461a = null;
            }
        }

        abstract IntentFilter b();

        abstract int c();

        abstract void d();

        void e() {
            a();
            IntentFilter b10 = b();
            if (b10 == null || b10.countActions() == 0) {
                return;
            }
            if (this.f461a == null) {
                this.f461a = new a();
            }
            h.this.f431o.registerReceiver(this.f461a, b10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class r extends q {

        /* renamed from: c  reason: collision with root package name */
        private final w f464c;

        r(w wVar) {
            super();
            this.f464c = wVar;
        }

        @Override // androidx.appcompat.app.h.q
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.h.q
        public int c() {
            return this.f464c.d() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.h.q
        public void d() {
            h.this.T();
        }
    }

    /* loaded from: classes.dex */
    private static class s {
        static void a(ContextThemeWrapper contextThemeWrapper, Configuration configuration) {
            contextThemeWrapper.applyOverrideConfiguration(configuration);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class t extends ContentFrameLayout {
        public t(Context context) {
            super(context);
        }

        private boolean b(int i10, int i11) {
            return i10 < -5 || i11 < -5 || i10 > getWidth() + 5 || i11 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return h.this.h0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0 && b((int) motionEvent.getX(), (int) motionEvent.getY())) {
                h.this.b0(0);
                return true;
            }
            return super.onInterceptTouchEvent(motionEvent);
        }

        @Override // android.view.View
        public void setBackgroundResource(int i10) {
            setBackgroundDrawable(i.a.b(getContext(), i10));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static final class u {

        /* renamed from: a  reason: collision with root package name */
        int f467a;

        /* renamed from: b  reason: collision with root package name */
        int f468b;

        /* renamed from: c  reason: collision with root package name */
        int f469c;

        /* renamed from: d  reason: collision with root package name */
        int f470d;

        /* renamed from: e  reason: collision with root package name */
        int f471e;

        /* renamed from: f  reason: collision with root package name */
        int f472f;

        /* renamed from: g  reason: collision with root package name */
        ViewGroup f473g;

        /* renamed from: h  reason: collision with root package name */
        View f474h;

        /* renamed from: i  reason: collision with root package name */
        View f475i;

        /* renamed from: j  reason: collision with root package name */
        androidx.appcompat.view.menu.g f476j;

        /* renamed from: k  reason: collision with root package name */
        androidx.appcompat.view.menu.e f477k;

        /* renamed from: l  reason: collision with root package name */
        Context f478l;

        /* renamed from: m  reason: collision with root package name */
        boolean f479m;

        /* renamed from: n  reason: collision with root package name */
        boolean f480n;

        /* renamed from: o  reason: collision with root package name */
        boolean f481o;

        /* renamed from: p  reason: collision with root package name */
        public boolean f482p;

        /* renamed from: q  reason: collision with root package name */
        boolean f483q = false;

        /* renamed from: r  reason: collision with root package name */
        boolean f484r;

        /* renamed from: s  reason: collision with root package name */
        Bundle f485s;

        u(int i10) {
            this.f467a = i10;
        }

        androidx.appcompat.view.menu.n a(m.a aVar) {
            if (this.f476j == null) {
                return null;
            }
            if (this.f477k == null) {
                androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(this.f478l, h.g.f9226j);
                this.f477k = eVar;
                eVar.h(aVar);
                this.f476j.b(this.f477k);
            }
            return this.f477k.c(this.f473g);
        }

        public boolean b() {
            if (this.f474h == null) {
                return false;
            }
            return this.f475i != null || this.f477k.a().getCount() > 0;
        }

        void c(androidx.appcompat.view.menu.g gVar) {
            androidx.appcompat.view.menu.e eVar;
            androidx.appcompat.view.menu.g gVar2 = this.f476j;
            if (gVar == gVar2) {
                return;
            }
            if (gVar2 != null) {
                gVar2.O(this.f477k);
            }
            this.f476j = gVar;
            if (gVar == null || (eVar = this.f477k) == null) {
                return;
            }
            gVar.b(eVar);
        }

        void d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme newTheme = context.getResources().newTheme();
            newTheme.setTo(context.getTheme());
            newTheme.resolveAttribute(h.a.f9115a, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                newTheme.applyStyle(i10, true);
            }
            newTheme.resolveAttribute(h.a.F, typedValue, true);
            int i11 = typedValue.resourceId;
            if (i11 == 0) {
                i11 = h.i.f9250b;
            }
            newTheme.applyStyle(i11, true);
            androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
            dVar.getTheme().setTo(newTheme);
            this.f478l = dVar;
            TypedArray obtainStyledAttributes = dVar.obtainStyledAttributes(h.j.f9375y0);
            this.f468b = obtainStyledAttributes.getResourceId(h.j.B0, 0);
            this.f472f = obtainStyledAttributes.getResourceId(h.j.A0, 0);
            obtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class v implements m.a {
        v() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void b(androidx.appcompat.view.menu.g gVar, boolean z9) {
            androidx.appcompat.view.menu.g D = gVar.D();
            boolean z10 = D != gVar;
            h hVar = h.this;
            if (z10) {
                gVar = D;
            }
            u m02 = hVar.m0(gVar);
            if (m02 != null) {
                if (!z10) {
                    h.this.c0(m02, z9);
                    return;
                }
                h.this.Y(m02.f467a, m02, D);
                h.this.c0(m02, true);
            }
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean c(androidx.appcompat.view.menu.g gVar) {
            Window.Callback v02;
            if (gVar == gVar.D()) {
                h hVar = h.this;
                if (!hVar.K || (v02 = hVar.v0()) == null || h.this.V) {
                    return true;
                }
                v02.onMenuOpened(108, gVar);
                return true;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(Activity activity, androidx.appcompat.app.e eVar) {
        this(activity, null, eVar, activity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(Dialog dialog, androidx.appcompat.app.e eVar) {
        this(dialog.getContext(), dialog.getWindow(), eVar, dialog);
    }

    private h(Context context, Window window, androidx.appcompat.app.e eVar, Object obj) {
        l0.g<String, Integer> gVar;
        Integer num;
        androidx.appcompat.app.d Z0;
        this.C = null;
        this.D = true;
        this.X = -100;
        this.f422f0 = new a();
        this.f431o = context;
        this.f434r = eVar;
        this.f430n = obj;
        if (this.X == -100 && (obj instanceof Dialog) && (Z0 = Z0()) != null) {
            this.X = Z0.getDelegate().o();
        }
        if (this.X == -100 && (num = (gVar = f412n0).get(obj.getClass().getName())) != null) {
            this.X = num.intValue();
            gVar.remove(obj.getClass().getName());
        }
        if (window != null) {
            V(window);
        }
        androidx.appcompat.widget.k.h();
    }

    private void A0(int i10) {
        this.f421e0 = (1 << i10) | this.f421e0;
        if (this.f420d0) {
            return;
        }
        v0.j0(this.f432p.getDecorView(), this.f422f0);
        this.f420d0 = true;
    }

    private boolean F0(int i10, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() == 0) {
            u t02 = t0(i10, true);
            if (t02.f481o) {
                return false;
            }
            return P0(t02, keyEvent);
        }
        return false;
    }

    private boolean I0(int i10, KeyEvent keyEvent) {
        boolean z9;
        k1 k1Var;
        if (this.f441y != null) {
            return false;
        }
        boolean z10 = true;
        u t02 = t0(i10, true);
        if (i10 != 0 || (k1Var = this.f438v) == null || !k1Var.e() || ViewConfiguration.get(this.f431o).hasPermanentMenuKey()) {
            boolean z11 = t02.f481o;
            if (z11 || t02.f480n) {
                c0(t02, true);
                z10 = z11;
            } else {
                if (t02.f479m) {
                    if (t02.f484r) {
                        t02.f479m = false;
                        z9 = P0(t02, keyEvent);
                    } else {
                        z9 = true;
                    }
                    if (z9) {
                        M0(t02, keyEvent);
                    }
                }
                z10 = false;
            }
        } else if (this.f438v.c()) {
            z10 = this.f438v.g();
        } else {
            if (!this.V && P0(t02, keyEvent)) {
                z10 = this.f438v.h();
            }
            z10 = false;
        }
        if (z10) {
            AudioManager audioManager = (AudioManager) this.f431o.getApplicationContext().getSystemService("audio");
            if (audioManager != null) {
                audioManager.playSoundEffect(0);
            } else {
                Log.w("AppCompatDelegate", "Couldn't get audio manager");
            }
        }
        return z10;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void M0(u uVar, KeyEvent keyEvent) {
        int i10;
        ViewGroup.LayoutParams layoutParams;
        if (uVar.f481o || this.V) {
            return;
        }
        if (uVar.f467a == 0) {
            if ((this.f431o.getResources().getConfiguration().screenLayout & 15) == 4) {
                return;
            }
        }
        Window.Callback v02 = v0();
        if (v02 != null && !v02.onMenuOpened(uVar.f467a, uVar.f476j)) {
            c0(uVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f431o.getSystemService("window");
        if (windowManager == null || !P0(uVar, keyEvent)) {
            return;
        }
        ViewGroup viewGroup = uVar.f473g;
        if (viewGroup == null || uVar.f483q) {
            if (viewGroup == null) {
                if (!y0(uVar) || uVar.f473g == null) {
                    return;
                }
            } else if (uVar.f483q && viewGroup.getChildCount() > 0) {
                uVar.f473g.removeAllViews();
            }
            if (!x0(uVar) || !uVar.b()) {
                uVar.f483q = true;
                return;
            }
            ViewGroup.LayoutParams layoutParams2 = uVar.f474h.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = new ViewGroup.LayoutParams(-2, -2);
            }
            uVar.f473g.setBackgroundResource(uVar.f468b);
            ViewParent parent = uVar.f474h.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(uVar.f474h);
            }
            uVar.f473g.addView(uVar.f474h, layoutParams2);
            if (!uVar.f474h.hasFocus()) {
                uVar.f474h.requestFocus();
            }
        } else {
            View view = uVar.f475i;
            if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                i10 = -1;
                uVar.f480n = false;
                WindowManager.LayoutParams layoutParams3 = new WindowManager.LayoutParams(i10, -2, uVar.f470d, uVar.f471e, 1002, 8519680, -3);
                layoutParams3.gravity = uVar.f469c;
                layoutParams3.windowAnimations = uVar.f472f;
                windowManager.addView(uVar.f473g, layoutParams3);
                uVar.f481o = true;
                if (uVar.f467a != 0) {
                    c1();
                    return;
                }
                return;
            }
        }
        i10 = -2;
        uVar.f480n = false;
        WindowManager.LayoutParams layoutParams32 = new WindowManager.LayoutParams(i10, -2, uVar.f470d, uVar.f471e, 1002, 8519680, -3);
        layoutParams32.gravity = uVar.f469c;
        layoutParams32.windowAnimations = uVar.f472f;
        windowManager.addView(uVar.f473g, layoutParams32);
        uVar.f481o = true;
        if (uVar.f467a != 0) {
        }
    }

    private boolean O0(u uVar, int i10, KeyEvent keyEvent, int i11) {
        androidx.appcompat.view.menu.g gVar;
        boolean z9 = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((uVar.f479m || P0(uVar, keyEvent)) && (gVar = uVar.f476j) != null) {
            z9 = gVar.performShortcut(i10, keyEvent, i11);
        }
        if (z9 && (i11 & 1) == 0 && this.f438v == null) {
            c0(uVar, true);
        }
        return z9;
    }

    private boolean P0(u uVar, KeyEvent keyEvent) {
        k1 k1Var;
        k1 k1Var2;
        k1 k1Var3;
        if (this.V) {
            return false;
        }
        if (uVar.f479m) {
            return true;
        }
        u uVar2 = this.R;
        if (uVar2 != null && uVar2 != uVar) {
            c0(uVar2, false);
        }
        Window.Callback v02 = v0();
        if (v02 != null) {
            uVar.f475i = v02.onCreatePanelView(uVar.f467a);
        }
        int i10 = uVar.f467a;
        boolean z9 = i10 == 0 || i10 == 108;
        if (z9 && (k1Var3 = this.f438v) != null) {
            k1Var3.d();
        }
        if (uVar.f475i == null && (!z9 || !(N0() instanceof androidx.appcompat.app.u))) {
            androidx.appcompat.view.menu.g gVar = uVar.f476j;
            if (gVar == null || uVar.f484r) {
                if (gVar == null && (!z0(uVar) || uVar.f476j == null)) {
                    return false;
                }
                if (z9 && this.f438v != null) {
                    if (this.f439w == null) {
                        this.f439w = new C0009h();
                    }
                    this.f438v.a(uVar.f476j, this.f439w);
                }
                uVar.f476j.e0();
                if (!v02.onCreatePanelMenu(uVar.f467a, uVar.f476j)) {
                    uVar.c(null);
                    if (z9 && (k1Var = this.f438v) != null) {
                        k1Var.a(null, this.f439w);
                    }
                    return false;
                }
                uVar.f484r = false;
            }
            uVar.f476j.e0();
            Bundle bundle = uVar.f485s;
            if (bundle != null) {
                uVar.f476j.P(bundle);
                uVar.f485s = null;
            }
            if (!v02.onPreparePanel(0, uVar.f475i, uVar.f476j)) {
                if (z9 && (k1Var2 = this.f438v) != null) {
                    k1Var2.a(null, this.f439w);
                }
                uVar.f476j.d0();
                return false;
            }
            boolean z10 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            uVar.f482p = z10;
            uVar.f476j.setQwertyMode(z10);
            uVar.f476j.d0();
        }
        uVar.f479m = true;
        uVar.f480n = false;
        this.R = uVar;
        return true;
    }

    private void Q0(boolean z9) {
        k1 k1Var = this.f438v;
        if (k1Var == null || !k1Var.e() || (ViewConfiguration.get(this.f431o).hasPermanentMenuKey() && !this.f438v.f())) {
            u t02 = t0(0, true);
            t02.f483q = true;
            c0(t02, false);
            M0(t02, null);
            return;
        }
        Window.Callback v02 = v0();
        if (this.f438v.c() && z9) {
            this.f438v.g();
            if (this.V) {
                return;
            }
            v02.onPanelClosed(108, t0(0, true).f476j);
        } else if (v02 == null || this.V) {
        } else {
            if (this.f420d0 && (this.f421e0 & 1) != 0) {
                this.f432p.getDecorView().removeCallbacks(this.f422f0);
                this.f422f0.run();
            }
            u t03 = t0(0, true);
            androidx.appcompat.view.menu.g gVar = t03.f476j;
            if (gVar == null || t03.f484r || !v02.onPreparePanel(0, t03.f475i, gVar)) {
                return;
            }
            v02.onMenuOpened(108, t03.f476j);
            this.f438v.h();
        }
    }

    private boolean R(boolean z9) {
        return S(z9, true);
    }

    private int R0(int i10) {
        if (i10 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return 108;
        } else if (i10 == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            return R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu;
        } else {
            return i10;
        }
    }

    private boolean S(boolean z9, boolean z10) {
        if (this.V) {
            return false;
        }
        int X = X();
        int C0 = C0(this.f431o, X);
        androidx.core.os.j W = Build.VERSION.SDK_INT < 33 ? W(this.f431o) : null;
        if (!z10 && W != null) {
            W = s0(this.f431o.getResources().getConfiguration());
        }
        boolean b12 = b1(C0, W, z9);
        if (X == 0) {
            r0(this.f431o).e();
        } else {
            q qVar = this.f418b0;
            if (qVar != null) {
                qVar.a();
            }
        }
        if (X == 3) {
            q0(this.f431o).e();
        } else {
            q qVar2 = this.f419c0;
            if (qVar2 != null) {
                qVar2.a();
            }
        }
        return b12;
    }

    private void U() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.F.findViewById(16908290);
        View decorView = this.f432p.getDecorView();
        contentFrameLayout.a(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray obtainStyledAttributes = this.f431o.obtainStyledAttributes(h.j.f9375y0);
        obtainStyledAttributes.getValue(h.j.K0, contentFrameLayout.getMinWidthMajor());
        obtainStyledAttributes.getValue(h.j.L0, contentFrameLayout.getMinWidthMinor());
        int i10 = h.j.I0;
        if (obtainStyledAttributes.hasValue(i10)) {
            obtainStyledAttributes.getValue(i10, contentFrameLayout.getFixedWidthMajor());
        }
        int i11 = h.j.J0;
        if (obtainStyledAttributes.hasValue(i11)) {
            obtainStyledAttributes.getValue(i11, contentFrameLayout.getFixedWidthMinor());
        }
        int i12 = h.j.G0;
        if (obtainStyledAttributes.hasValue(i12)) {
            obtainStyledAttributes.getValue(i12, contentFrameLayout.getFixedHeightMajor());
        }
        int i13 = h.j.H0;
        if (obtainStyledAttributes.hasValue(i13)) {
            obtainStyledAttributes.getValue(i13, contentFrameLayout.getFixedHeightMinor());
        }
        obtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    private void V(Window window) {
        if (this.f432p != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof o) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        o oVar = new o(callback);
        this.f433q = oVar;
        window.setCallback(oVar);
        l2 u9 = l2.u(this.f431o, null, f414p0);
        Drawable h10 = u9.h(0);
        if (h10 != null) {
            window.setBackgroundDrawable(h10);
        }
        u9.w();
        this.f432p = window;
        if (Build.VERSION.SDK_INT < 33 || this.f428l0 != null) {
            return;
        }
        L(null);
    }

    private boolean V0(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f432p.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || v0.U((View) viewParent)) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    private int X() {
        int i10 = this.X;
        return i10 != -100 ? i10 : androidx.appcompat.app.g.m();
    }

    private void Y0() {
        if (this.E) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    private androidx.appcompat.app.d Z0() {
        for (Context context = this.f431o; context != null; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof androidx.appcompat.app.d) {
                return (androidx.appcompat.app.d) context;
            }
            if (!(context instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    private void a0() {
        q qVar = this.f418b0;
        if (qVar != null) {
            qVar.a();
        }
        q qVar2 = this.f419c0;
        if (qVar2 != null) {
            qVar2.a();
        }
    }

    private void a1(Configuration configuration) {
        Activity activity = (Activity) this.f430n;
        if (activity instanceof androidx.lifecycle.l) {
            if (!((androidx.lifecycle.l) activity).getLifecycle().b().i(g.b.CREATED)) {
                return;
            }
        } else if (!this.U || this.V) {
            return;
        }
        activity.onConfigurationChanged(configuration);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean b1(int i10, androidx.core.os.j jVar, boolean z9) {
        boolean z10;
        Configuration d02 = d0(this.f431o, i10, jVar, null, false);
        int p02 = p0(this.f431o);
        Configuration configuration = this.W;
        if (configuration == null) {
            configuration = this.f431o.getResources().getConfiguration();
        }
        int i11 = configuration.uiMode & 48;
        int i12 = d02.uiMode & 48;
        androidx.core.os.j s02 = s0(configuration);
        androidx.core.os.j s03 = jVar == null ? null : s0(d02);
        int i13 = i11 != i12 ? RecognitionOptions.UPC_A : 0;
        if (s03 != null && !s02.equals(s03)) {
            i13 = i13 | 4 | 8192;
        }
        boolean z11 = true;
        if (((~p02) & i13) != 0 && z9 && this.T && (f415q0 || this.U)) {
            Object obj = this.f430n;
            if ((obj instanceof Activity) && !((Activity) obj).isChild()) {
                androidx.core.app.b.t((Activity) this.f430n);
                z10 = true;
                if (!z10 || i13 == 0) {
                    z11 = z10;
                } else {
                    d1(i12, s03, (i13 & p02) == i13, null);
                }
                if (z11) {
                    Object obj2 = this.f430n;
                    if (obj2 instanceof androidx.appcompat.app.d) {
                        if ((i13 & RecognitionOptions.UPC_A) != 0) {
                            ((androidx.appcompat.app.d) obj2).onNightModeChanged(i10);
                        }
                        if ((i13 & 4) != 0) {
                            ((androidx.appcompat.app.d) this.f430n).onLocalesChanged(jVar);
                        }
                    }
                }
                if (z11 && s03 != null) {
                    T0(s0(this.f431o.getResources().getConfiguration()));
                }
                return z11;
            }
        }
        z10 = false;
        if (z10) {
        }
        z11 = z10;
        if (z11) {
        }
        if (z11) {
            T0(s0(this.f431o.getResources().getConfiguration()));
        }
        return z11;
    }

    private Configuration d0(Context context, int i10, androidx.core.os.j jVar, Configuration configuration, boolean z9) {
        int i11 = i10 != 1 ? i10 != 2 ? z9 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i11 | (configuration2.uiMode & (-49));
        if (jVar != null) {
            S0(configuration2, jVar);
        }
        return configuration2;
    }

    private void d1(int i10, androidx.core.os.j jVar, boolean z9, Configuration configuration) {
        Resources resources = this.f431o.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i10 | (resources.getConfiguration().uiMode & (-49));
        if (jVar != null) {
            S0(configuration2, jVar);
        }
        resources.updateConfiguration(configuration2, null);
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 26) {
            androidx.appcompat.app.t.a(resources);
        }
        int i12 = this.Y;
        if (i12 != 0) {
            this.f431o.setTheme(i12);
            if (i11 >= 23) {
                this.f431o.getTheme().applyStyle(this.Y, true);
            }
        }
        if (z9 && (this.f430n instanceof Activity)) {
            a1(configuration2);
        }
    }

    private ViewGroup e0() {
        ViewGroup viewGroup;
        TypedArray obtainStyledAttributes = this.f431o.obtainStyledAttributes(h.j.f9375y0);
        int i10 = h.j.D0;
        if (!obtainStyledAttributes.hasValue(i10)) {
            obtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (obtainStyledAttributes.getBoolean(h.j.M0, false)) {
            H(1);
        } else if (obtainStyledAttributes.getBoolean(i10, false)) {
            H(108);
        }
        if (obtainStyledAttributes.getBoolean(h.j.E0, false)) {
            H(R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu);
        }
        if (obtainStyledAttributes.getBoolean(h.j.F0, false)) {
            H(10);
        }
        this.N = obtainStyledAttributes.getBoolean(h.j.f9380z0, false);
        obtainStyledAttributes.recycle();
        l0();
        this.f432p.getDecorView();
        LayoutInflater from = LayoutInflater.from(this.f431o);
        if (this.O) {
            viewGroup = (ViewGroup) from.inflate(this.M ? h.g.f9231o : h.g.f9230n, (ViewGroup) null);
        } else if (this.N) {
            viewGroup = (ViewGroup) from.inflate(h.g.f9222f, (ViewGroup) null);
            this.L = false;
            this.K = false;
        } else if (this.K) {
            TypedValue typedValue = new TypedValue();
            this.f431o.getTheme().resolveAttribute(h.a.f9120f, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new androidx.appcompat.view.d(this.f431o, typedValue.resourceId) : this.f431o).inflate(h.g.f9232p, (ViewGroup) null);
            k1 k1Var = (k1) viewGroup.findViewById(h.f.f9206p);
            this.f438v = k1Var;
            k1Var.setWindowCallback(v0());
            if (this.L) {
                this.f438v.i(R.styleable.AppCompatTheme_textAppearanceSmallPopupMenu);
            }
            if (this.I) {
                this.f438v.i(2);
            }
            if (this.J) {
                this.f438v.i(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.K + ", windowActionBarOverlay: " + this.L + ", android:windowIsFloating: " + this.N + ", windowActionModeOverlay: " + this.M + ", windowNoTitle: " + this.O + " }");
        }
        v0.F0(viewGroup, new b());
        if (this.f438v == null) {
            this.G = (TextView) viewGroup.findViewById(h.f.M);
        }
        x2.c(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(h.f.f9192b);
        ViewGroup viewGroup2 = (ViewGroup) this.f432p.findViewById(16908290);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(16908290);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f432p.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new c());
        return viewGroup;
    }

    private void f1(View view) {
        Context context;
        int i10;
        if ((v0.N(view) & 8192) != 0) {
            context = this.f431o;
            i10 = h.c.f9143b;
        } else {
            context = this.f431o;
            i10 = h.c.f9142a;
        }
        view.setBackgroundColor(androidx.core.content.a.b(context, i10));
    }

    private void k0() {
        if (this.E) {
            return;
        }
        this.F = e0();
        CharSequence u02 = u0();
        if (!TextUtils.isEmpty(u02)) {
            k1 k1Var = this.f438v;
            if (k1Var != null) {
                k1Var.setWindowTitle(u02);
            } else if (N0() != null) {
                N0().x(u02);
            } else {
                TextView textView = this.G;
                if (textView != null) {
                    textView.setText(u02);
                }
            }
        }
        U();
        L0(this.F);
        this.E = true;
        u t02 = t0(0, false);
        if (this.V) {
            return;
        }
        if (t02 == null || t02.f476j == null) {
            A0(108);
        }
    }

    private void l0() {
        if (this.f432p == null) {
            Object obj = this.f430n;
            if (obj instanceof Activity) {
                V(((Activity) obj).getWindow());
            }
        }
        if (this.f432p == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    private static Configuration n0(Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f10 = configuration.fontScale;
            float f11 = configuration2.fontScale;
            if (f10 != f11) {
                configuration3.fontScale = f11;
            }
            int i10 = configuration.mcc;
            int i11 = configuration2.mcc;
            if (i10 != i11) {
                configuration3.mcc = i11;
            }
            int i12 = configuration.mnc;
            int i13 = configuration2.mnc;
            if (i12 != i13) {
                configuration3.mnc = i13;
            }
            int i14 = Build.VERSION.SDK_INT;
            if (i14 >= 24) {
                l.a(configuration, configuration2, configuration3);
            } else if (!w0.c.a(configuration.locale, configuration2.locale)) {
                configuration3.locale = configuration2.locale;
            }
            int i15 = configuration.touchscreen;
            int i16 = configuration2.touchscreen;
            if (i15 != i16) {
                configuration3.touchscreen = i16;
            }
            int i17 = configuration.keyboard;
            int i18 = configuration2.keyboard;
            if (i17 != i18) {
                configuration3.keyboard = i18;
            }
            int i19 = configuration.keyboardHidden;
            int i20 = configuration2.keyboardHidden;
            if (i19 != i20) {
                configuration3.keyboardHidden = i20;
            }
            int i21 = configuration.navigation;
            int i22 = configuration2.navigation;
            if (i21 != i22) {
                configuration3.navigation = i22;
            }
            int i23 = configuration.navigationHidden;
            int i24 = configuration2.navigationHidden;
            if (i23 != i24) {
                configuration3.navigationHidden = i24;
            }
            int i25 = configuration.orientation;
            int i26 = configuration2.orientation;
            if (i25 != i26) {
                configuration3.orientation = i26;
            }
            int i27 = configuration.screenLayout & 15;
            int i28 = configuration2.screenLayout;
            if (i27 != (i28 & 15)) {
                configuration3.screenLayout |= i28 & 15;
            }
            int i29 = configuration.screenLayout & 192;
            int i30 = configuration2.screenLayout;
            if (i29 != (i30 & 192)) {
                configuration3.screenLayout |= i30 & 192;
            }
            int i31 = configuration.screenLayout & 48;
            int i32 = configuration2.screenLayout;
            if (i31 != (i32 & 48)) {
                configuration3.screenLayout |= i32 & 48;
            }
            int i33 = configuration.screenLayout & 768;
            int i34 = configuration2.screenLayout;
            if (i33 != (i34 & 768)) {
                configuration3.screenLayout |= i34 & 768;
            }
            if (i14 >= 26) {
                m.a(configuration, configuration2, configuration3);
            }
            int i35 = configuration.uiMode & 15;
            int i36 = configuration2.uiMode;
            if (i35 != (i36 & 15)) {
                configuration3.uiMode |= i36 & 15;
            }
            int i37 = configuration.uiMode & 48;
            int i38 = configuration2.uiMode;
            if (i37 != (i38 & 48)) {
                configuration3.uiMode |= i38 & 48;
            }
            int i39 = configuration.screenWidthDp;
            int i40 = configuration2.screenWidthDp;
            if (i39 != i40) {
                configuration3.screenWidthDp = i40;
            }
            int i41 = configuration.screenHeightDp;
            int i42 = configuration2.screenHeightDp;
            if (i41 != i42) {
                configuration3.screenHeightDp = i42;
            }
            int i43 = configuration.smallestScreenWidthDp;
            int i44 = configuration2.smallestScreenWidthDp;
            if (i43 != i44) {
                configuration3.smallestScreenWidthDp = i44;
            }
            j.b(configuration, configuration2, configuration3);
        }
        return configuration3;
    }

    private int p0(Context context) {
        if (!this.f417a0 && (this.f430n instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                int i10 = Build.VERSION.SDK_INT;
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.f430n.getClass()), i10 >= 29 ? 269221888 : i10 >= 24 ? 786432 : 0);
                if (activityInfo != null) {
                    this.Z = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException e10) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e10);
                this.Z = 0;
            }
        }
        this.f417a0 = true;
        return this.Z;
    }

    private q q0(Context context) {
        if (this.f419c0 == null) {
            this.f419c0 = new p(context);
        }
        return this.f419c0;
    }

    private q r0(Context context) {
        if (this.f418b0 == null) {
            this.f418b0 = new r(w.a(context));
        }
        return this.f418b0;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void w0() {
        x xVar;
        androidx.appcompat.app.a aVar;
        k0();
        if (!this.K || this.f435s != null) {
            return;
        }
        Object obj = this.f430n;
        if (!(obj instanceof Activity)) {
            if (obj instanceof Dialog) {
                xVar = new x((Dialog) this.f430n);
            }
            aVar = this.f435s;
            if (aVar == null) {
                aVar.t(this.f423g0);
                return;
            }
            return;
        }
        xVar = new x((Activity) this.f430n, this.L);
        this.f435s = xVar;
        aVar = this.f435s;
        if (aVar == null) {
        }
    }

    private boolean x0(u uVar) {
        View view = uVar.f475i;
        if (view != null) {
            uVar.f474h = view;
            return true;
        } else if (uVar.f476j == null) {
            return false;
        } else {
            if (this.f440x == null) {
                this.f440x = new v();
            }
            View view2 = (View) uVar.a(this.f440x);
            uVar.f474h = view2;
            return view2 != null;
        }
    }

    private boolean y0(u uVar) {
        uVar.d(o0());
        uVar.f473g = new t(uVar.f478l);
        uVar.f469c = 81;
        return true;
    }

    private boolean z0(u uVar) {
        Context context = this.f431o;
        int i10 = uVar.f467a;
        if ((i10 == 0 || i10 == 108) && this.f438v != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(h.a.f9120f, typedValue, true);
            Resources.Theme theme2 = null;
            if (typedValue.resourceId != 0) {
                theme2 = context.getResources().newTheme();
                theme2.setTo(theme);
                theme2.applyStyle(typedValue.resourceId, true);
                theme2.resolveAttribute(h.a.f9121g, typedValue, true);
            } else {
                theme.resolveAttribute(h.a.f9121g, typedValue, true);
            }
            if (typedValue.resourceId != 0) {
                if (theme2 == null) {
                    theme2 = context.getResources().newTheme();
                    theme2.setTo(theme);
                }
                theme2.applyStyle(typedValue.resourceId, true);
            }
            if (theme2 != null) {
                androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
                dVar.getTheme().setTo(theme2);
                context = dVar;
            }
        }
        androidx.appcompat.view.menu.g gVar = new androidx.appcompat.view.menu.g(context);
        gVar.R(this);
        uVar.c(gVar);
        return true;
    }

    @Override // androidx.appcompat.app.g
    public void A(Bundle bundle) {
        k0();
    }

    @Override // androidx.appcompat.app.g
    public void B() {
        androidx.appcompat.app.a s9 = s();
        if (s9 != null) {
            s9.v(true);
        }
    }

    public boolean B0() {
        return this.D;
    }

    @Override // androidx.appcompat.app.g
    public void C(Bundle bundle) {
    }

    int C0(Context context, int i10) {
        q r02;
        if (i10 != -100) {
            if (i10 != -1) {
                if (i10 != 0) {
                    if (i10 != 1 && i10 != 2) {
                        if (i10 != 3) {
                            throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                        }
                        r02 = q0(context);
                    }
                } else if (Build.VERSION.SDK_INT >= 23 && ((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                } else {
                    r02 = r0(context);
                }
                return r02.c();
            }
            return i10;
        }
        return -1;
    }

    @Override // androidx.appcompat.app.g
    public void D() {
        S(true, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean D0() {
        boolean z9 = this.S;
        this.S = false;
        u t02 = t0(0, false);
        if (t02 != null && t02.f481o) {
            if (!z9) {
                c0(t02, true);
            }
            return true;
        }
        androidx.appcompat.view.b bVar = this.f441y;
        if (bVar != null) {
            bVar.c();
            return true;
        }
        androidx.appcompat.app.a s9 = s();
        return s9 != null && s9.g();
    }

    @Override // androidx.appcompat.app.g
    public void E() {
        androidx.appcompat.app.a s9 = s();
        if (s9 != null) {
            s9.v(false);
        }
    }

    boolean E0(int i10, KeyEvent keyEvent) {
        if (i10 == 4) {
            this.S = (keyEvent.getFlags() & RecognitionOptions.ITF) != 0;
        } else if (i10 == 82) {
            F0(0, keyEvent);
            return true;
        }
        return false;
    }

    boolean G0(int i10, KeyEvent keyEvent) {
        androidx.appcompat.app.a s9 = s();
        if (s9 == null || !s9.p(i10, keyEvent)) {
            u uVar = this.R;
            if (uVar != null && O0(uVar, keyEvent.getKeyCode(), keyEvent, 1)) {
                u uVar2 = this.R;
                if (uVar2 != null) {
                    uVar2.f480n = true;
                }
                return true;
            }
            if (this.R == null) {
                u t02 = t0(0, true);
                P0(t02, keyEvent);
                boolean O0 = O0(t02, keyEvent.getKeyCode(), keyEvent, 1);
                t02.f479m = false;
                if (O0) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    @Override // androidx.appcompat.app.g
    public boolean H(int i10) {
        int R0 = R0(i10);
        if (this.O && R0 == 108) {
            return false;
        }
        if (this.K && R0 == 1) {
            this.K = false;
        }
        if (R0 == 1) {
            Y0();
            this.O = true;
            return true;
        } else if (R0 == 2) {
            Y0();
            this.I = true;
            return true;
        } else if (R0 == 5) {
            Y0();
            this.J = true;
            return true;
        } else if (R0 == 10) {
            Y0();
            this.M = true;
            return true;
        } else if (R0 == 108) {
            Y0();
            this.K = true;
            return true;
        } else if (R0 != 109) {
            return this.f432p.requestFeature(R0);
        } else {
            Y0();
            this.L = true;
            return true;
        }
    }

    boolean H0(int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            if (i10 == 82) {
                I0(0, keyEvent);
                return true;
            }
        } else if (D0()) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.g
    public void I(int i10) {
        k0();
        ViewGroup viewGroup = (ViewGroup) this.F.findViewById(16908290);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f431o).inflate(i10, viewGroup);
        this.f433q.c(this.f432p.getCallback());
    }

    @Override // androidx.appcompat.app.g
    public void J(View view) {
        k0();
        ViewGroup viewGroup = (ViewGroup) this.F.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f433q.c(this.f432p.getCallback());
    }

    void J0(int i10) {
        androidx.appcompat.app.a s9;
        if (i10 != 108 || (s9 = s()) == null) {
            return;
        }
        s9.h(true);
    }

    @Override // androidx.appcompat.app.g
    public void K(View view, ViewGroup.LayoutParams layoutParams) {
        k0();
        ViewGroup viewGroup = (ViewGroup) this.F.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f433q.c(this.f432p.getCallback());
    }

    void K0(int i10) {
        if (i10 == 108) {
            androidx.appcompat.app.a s9 = s();
            if (s9 != null) {
                s9.h(false);
            }
        } else if (i10 == 0) {
            u t02 = t0(i10, true);
            if (t02.f481o) {
                c0(t02, false);
            }
        }
    }

    @Override // androidx.appcompat.app.g
    public void L(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        OnBackInvokedCallback onBackInvokedCallback;
        super.L(onBackInvokedDispatcher);
        OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.f428l0;
        if (onBackInvokedDispatcher2 != null && (onBackInvokedCallback = this.f429m0) != null) {
            n.c(onBackInvokedDispatcher2, onBackInvokedCallback);
            this.f429m0 = null;
        }
        if (onBackInvokedDispatcher == null) {
            Object obj = this.f430n;
            if ((obj instanceof Activity) && ((Activity) obj).getWindow() != null) {
                onBackInvokedDispatcher = n.a((Activity) this.f430n);
            }
        }
        this.f428l0 = onBackInvokedDispatcher;
        c1();
    }

    void L0(ViewGroup viewGroup) {
    }

    @Override // androidx.appcompat.app.g
    public void M(Toolbar toolbar) {
        if (this.f430n instanceof Activity) {
            androidx.appcompat.app.a s9 = s();
            if (s9 instanceof x) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            this.f436t = null;
            if (s9 != null) {
                s9.o();
            }
            this.f435s = null;
            if (toolbar != null) {
                androidx.appcompat.app.u uVar = new androidx.appcompat.app.u(toolbar, u0(), this.f433q);
                this.f435s = uVar;
                this.f433q.e(uVar.f520c);
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                this.f433q.e(null);
            }
            u();
        }
    }

    @Override // androidx.appcompat.app.g
    public void N(int i10) {
        this.Y = i10;
    }

    final androidx.appcompat.app.a N0() {
        return this.f435s;
    }

    @Override // androidx.appcompat.app.g
    public final void O(CharSequence charSequence) {
        this.f437u = charSequence;
        k1 k1Var = this.f438v;
        if (k1Var != null) {
            k1Var.setWindowTitle(charSequence);
        } else if (N0() != null) {
            N0().x(charSequence);
        } else {
            TextView textView = this.G;
            if (textView != null) {
                textView.setText(charSequence);
            }
        }
    }

    @Override // androidx.appcompat.app.g
    public androidx.appcompat.view.b P(b.a aVar) {
        androidx.appcompat.app.e eVar;
        if (aVar != null) {
            androidx.appcompat.view.b bVar = this.f441y;
            if (bVar != null) {
                bVar.c();
            }
            i iVar = new i(aVar);
            androidx.appcompat.app.a s9 = s();
            if (s9 != null) {
                androidx.appcompat.view.b z9 = s9.z(iVar);
                this.f441y = z9;
                if (z9 != null && (eVar = this.f434r) != null) {
                    eVar.onSupportActionModeStarted(z9);
                }
            }
            if (this.f441y == null) {
                this.f441y = X0(iVar);
            }
            c1();
            return this.f441y;
        }
        throw new IllegalArgumentException("ActionMode callback can not be null.");
    }

    void S0(Configuration configuration, androidx.core.os.j jVar) {
        if (Build.VERSION.SDK_INT >= 24) {
            l.d(configuration, jVar);
            return;
        }
        j.d(configuration, jVar.d(0));
        j.c(configuration, jVar.d(0));
    }

    public boolean T() {
        return R(true);
    }

    void T0(androidx.core.os.j jVar) {
        if (Build.VERSION.SDK_INT >= 24) {
            l.c(jVar);
        } else {
            Locale.setDefault(jVar.d(0));
        }
    }

    final boolean U0() {
        ViewGroup viewGroup;
        return this.E && (viewGroup = this.F) != null && v0.V(viewGroup);
    }

    androidx.core.os.j W(Context context) {
        androidx.core.os.j r9;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 33 && (r9 = androidx.appcompat.app.g.r()) != null) {
            androidx.core.os.j s02 = s0(context.getApplicationContext().getResources().getConfiguration());
            androidx.core.os.j b10 = i10 >= 24 ? androidx.appcompat.app.s.b(r9, s02) : r9.f() ? androidx.core.os.j.e() : androidx.core.os.j.c(r9.d(0).toString());
            return b10.f() ? s02 : b10;
        }
        return null;
    }

    boolean W0() {
        if (this.f428l0 == null) {
            return false;
        }
        u t02 = t0(0, false);
        return (t02 != null && t02.f481o) || this.f441y != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    androidx.appcompat.view.b X0(b.a aVar) {
        androidx.appcompat.view.b bVar;
        Context context;
        androidx.appcompat.view.b bVar2;
        androidx.appcompat.app.e eVar;
        j0();
        androidx.appcompat.view.b bVar3 = this.f441y;
        if (bVar3 != null) {
            bVar3.c();
        }
        if (!(aVar instanceof i)) {
            aVar = new i(aVar);
        }
        androidx.appcompat.app.e eVar2 = this.f434r;
        if (eVar2 != null && !this.V) {
            try {
                bVar = eVar2.onWindowStartingSupportActionMode(aVar);
            } catch (AbstractMethodError unused) {
            }
            if (bVar == null) {
                this.f441y = bVar;
            } else {
                if (this.f442z == null) {
                    if (this.N) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme = this.f431o.getTheme();
                        theme.resolveAttribute(h.a.f9120f, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            Resources.Theme newTheme = this.f431o.getResources().newTheme();
                            newTheme.setTo(theme);
                            newTheme.applyStyle(typedValue.resourceId, true);
                            context = new androidx.appcompat.view.d(this.f431o, 0);
                            context.getTheme().setTo(newTheme);
                        } else {
                            context = this.f431o;
                        }
                        this.f442z = new ActionBarContextView(context);
                        PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, h.a.f9123i);
                        this.A = popupWindow;
                        androidx.core.widget.o.b(popupWindow, 2);
                        this.A.setContentView(this.f442z);
                        this.A.setWidth(-1);
                        context.getTheme().resolveAttribute(h.a.f9116b, typedValue, true);
                        this.f442z.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                        this.A.setHeight(-2);
                        this.B = new d();
                    } else {
                        ViewStubCompat viewStubCompat = (ViewStubCompat) this.F.findViewById(h.f.f9198h);
                        if (viewStubCompat != null) {
                            viewStubCompat.setLayoutInflater(LayoutInflater.from(o0()));
                            this.f442z = (ActionBarContextView) viewStubCompat.a();
                        }
                    }
                }
                if (this.f442z != null) {
                    j0();
                    this.f442z.k();
                    androidx.appcompat.view.e eVar3 = new androidx.appcompat.view.e(this.f442z.getContext(), this.f442z, aVar, this.A == null);
                    if (aVar.b(eVar3, eVar3.e())) {
                        eVar3.k();
                        this.f442z.h(eVar3);
                        this.f441y = eVar3;
                        if (U0()) {
                            this.f442z.setAlpha(0.0f);
                            y2 b10 = v0.e(this.f442z).b(1.0f);
                            this.C = b10;
                            b10.h(new e());
                        } else {
                            this.f442z.setAlpha(1.0f);
                            this.f442z.setVisibility(0);
                            if (this.f442z.getParent() instanceof View) {
                                v0.o0((View) this.f442z.getParent());
                            }
                        }
                        if (this.A != null) {
                            this.f432p.getDecorView().post(this.B);
                        }
                    } else {
                        this.f441y = null;
                    }
                }
            }
            bVar2 = this.f441y;
            if (bVar2 != null && (eVar = this.f434r) != null) {
                eVar.onSupportActionModeStarted(bVar2);
            }
            c1();
            return this.f441y;
        }
        bVar = null;
        if (bVar == null) {
        }
        bVar2 = this.f441y;
        if (bVar2 != null) {
            eVar.onSupportActionModeStarted(bVar2);
        }
        c1();
        return this.f441y;
    }

    void Y(int i10, u uVar, Menu menu) {
        if (menu == null) {
            if (uVar == null && i10 >= 0) {
                u[] uVarArr = this.Q;
                if (i10 < uVarArr.length) {
                    uVar = uVarArr[i10];
                }
            }
            if (uVar != null) {
                menu = uVar.f476j;
            }
        }
        if ((uVar == null || uVar.f481o) && !this.V) {
            this.f433q.d(this.f432p.getCallback(), i10, menu);
        }
    }

    void Z(androidx.appcompat.view.menu.g gVar) {
        if (this.P) {
            return;
        }
        this.P = true;
        this.f438v.j();
        Window.Callback v02 = v0();
        if (v02 != null && !this.V) {
            v02.onPanelClosed(108, gVar);
        }
        this.P = false;
    }

    @Override // androidx.appcompat.view.menu.g.a
    public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
        u m02;
        Window.Callback v02 = v0();
        if (v02 == null || this.V || (m02 = m0(gVar.D())) == null) {
            return false;
        }
        return v02.onMenuItemSelected(m02.f467a, menuItem);
    }

    @Override // androidx.appcompat.view.menu.g.a
    public void b(androidx.appcompat.view.menu.g gVar) {
        Q0(true);
    }

    void b0(int i10) {
        c0(t0(i10, true), true);
    }

    void c0(u uVar, boolean z9) {
        ViewGroup viewGroup;
        k1 k1Var;
        if (z9 && uVar.f467a == 0 && (k1Var = this.f438v) != null && k1Var.c()) {
            Z(uVar.f476j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f431o.getSystemService("window");
        if (windowManager != null && uVar.f481o && (viewGroup = uVar.f473g) != null) {
            windowManager.removeView(viewGroup);
            if (z9) {
                Y(uVar.f467a, uVar, null);
            }
        }
        uVar.f479m = false;
        uVar.f480n = false;
        uVar.f481o = false;
        uVar.f474h = null;
        uVar.f483q = true;
        if (this.R == uVar) {
            this.R = null;
        }
        if (uVar.f467a == 0) {
            c1();
        }
    }

    void c1() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean W0 = W0();
            if (W0 && this.f429m0 == null) {
                this.f429m0 = n.b(this.f428l0, this);
            } else if (W0 || (onBackInvokedCallback = this.f429m0) == null) {
            } else {
                n.c(this.f428l0, onBackInvokedCallback);
            }
        }
    }

    @Override // androidx.appcompat.app.g
    public void e(View view, ViewGroup.LayoutParams layoutParams) {
        k0();
        ((ViewGroup) this.F.findViewById(16908290)).addView(view, layoutParams);
        this.f433q.c(this.f432p.getCallback());
    }

    final int e1(g3 g3Var, Rect rect) {
        boolean z9;
        boolean z10;
        int k10 = g3Var != null ? g3Var.k() : rect != null ? rect.top : 0;
        ActionBarContextView actionBarContextView = this.f442z;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z9 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f442z.getLayoutParams();
            if (this.f442z.isShown()) {
                if (this.f424h0 == null) {
                    this.f424h0 = new Rect();
                    this.f425i0 = new Rect();
                }
                Rect rect2 = this.f424h0;
                Rect rect3 = this.f425i0;
                if (g3Var == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(g3Var.i(), g3Var.k(), g3Var.j(), g3Var.h());
                }
                x2.a(this.F, rect2, rect3);
                int i10 = rect2.top;
                int i11 = rect2.left;
                int i12 = rect2.right;
                g3 J = v0.J(this.F);
                int i13 = J == null ? 0 : J.i();
                int j10 = J == null ? 0 : J.j();
                if (marginLayoutParams.topMargin == i10 && marginLayoutParams.leftMargin == i11 && marginLayoutParams.rightMargin == i12) {
                    z10 = false;
                } else {
                    marginLayoutParams.topMargin = i10;
                    marginLayoutParams.leftMargin = i11;
                    marginLayoutParams.rightMargin = i12;
                    z10 = true;
                }
                if (i10 <= 0 || this.H != null) {
                    View view = this.H;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i14 = marginLayoutParams2.height;
                        int i15 = marginLayoutParams.topMargin;
                        if (i14 != i15 || marginLayoutParams2.leftMargin != i13 || marginLayoutParams2.rightMargin != j10) {
                            marginLayoutParams2.height = i15;
                            marginLayoutParams2.leftMargin = i13;
                            marginLayoutParams2.rightMargin = j10;
                            this.H.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.f431o);
                    this.H = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = i13;
                    layoutParams.rightMargin = j10;
                    this.F.addView(this.H, -1, layoutParams);
                }
                View view3 = this.H;
                r5 = view3 != null;
                if (r5 && view3.getVisibility() != 0) {
                    f1(this.H);
                }
                if (!this.M && r5) {
                    k10 = 0;
                }
                z9 = r5;
                r5 = z10;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z9 = false;
            } else {
                z9 = false;
                r5 = false;
            }
            if (r5) {
                this.f442z.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.H;
        if (view4 != null) {
            view4.setVisibility(z9 ? 0 : 8);
        }
        return k10;
    }

    public View f0(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z9;
        androidx.appcompat.app.n nVar;
        boolean z10 = false;
        if (this.f426j0 == null) {
            String string = this.f431o.obtainStyledAttributes(h.j.f9375y0).getString(h.j.C0);
            if (string == null) {
                nVar = new androidx.appcompat.app.n();
            } else {
                try {
                    this.f426j0 = (androidx.appcompat.app.n) this.f431o.getClassLoader().loadClass(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    nVar = new androidx.appcompat.app.n();
                }
            }
            this.f426j0 = nVar;
        }
        boolean z11 = f413o0;
        if (z11) {
            if (this.f427k0 == null) {
                this.f427k0 = new androidx.appcompat.app.r();
            }
            if (this.f427k0.a(attributeSet)) {
                z9 = true;
            } else {
                if (!(attributeSet instanceof XmlPullParser)) {
                    z10 = V0((ViewParent) view);
                } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    z10 = true;
                }
                z9 = z10;
            }
        } else {
            z9 = false;
        }
        return this.f426j0.r(view, str, context, attributeSet, z9, z11, true, w2.c());
    }

    @Override // androidx.appcompat.app.g
    public Context g(Context context) {
        this.T = true;
        int C0 = C0(context, X());
        if (androidx.appcompat.app.g.v(context)) {
            androidx.appcompat.app.g.Q(context);
        }
        androidx.core.os.j W = W(context);
        if (f416r0 && (context instanceof ContextThemeWrapper)) {
            try {
                s.a((ContextThemeWrapper) context, d0(context, C0, W, null, false));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof androidx.appcompat.view.d) {
            try {
                ((androidx.appcompat.view.d) context).a(d0(context, C0, W, null, false));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (f415q0) {
            Configuration configuration = new Configuration();
            configuration.uiMode = -1;
            configuration.fontScale = 0.0f;
            Configuration configuration2 = j.a(context, configuration).getResources().getConfiguration();
            Configuration configuration3 = context.getResources().getConfiguration();
            configuration2.uiMode = configuration3.uiMode;
            Configuration d02 = d0(context, C0, W, configuration2.equals(configuration3) ? null : n0(configuration2, configuration3), true);
            androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, h.i.f9252d);
            dVar.a(d02);
            boolean z9 = false;
            try {
                z9 = context.getTheme() != null;
            } catch (NullPointerException unused3) {
            }
            if (z9) {
                h.f.a(dVar.getTheme());
            }
            return super.g(dVar);
        }
        return super.g(context);
    }

    void g0() {
        androidx.appcompat.view.menu.g gVar;
        k1 k1Var = this.f438v;
        if (k1Var != null) {
            k1Var.j();
        }
        if (this.A != null) {
            this.f432p.getDecorView().removeCallbacks(this.B);
            if (this.A.isShowing()) {
                try {
                    this.A.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.A = null;
        }
        j0();
        u t02 = t0(0, false);
        if (t02 == null || (gVar = t02.f476j) == null) {
            return;
        }
        gVar.close();
    }

    boolean h0(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f430n;
        if (((obj instanceof j.a) || (obj instanceof androidx.appcompat.app.m)) && (decorView = this.f432p.getDecorView()) != null && androidx.core.view.j.d(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f433q.b(this.f432p.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? E0(keyCode, keyEvent) : H0(keyCode, keyEvent);
    }

    void i0(int i10) {
        u t02;
        u t03 = t0(i10, true);
        if (t03.f476j != null) {
            Bundle bundle = new Bundle();
            t03.f476j.Q(bundle);
            if (bundle.size() > 0) {
                t03.f485s = bundle;
            }
            t03.f476j.e0();
            t03.f476j.clear();
        }
        t03.f484r = true;
        t03.f483q = true;
        if ((i10 != 108 && i10 != 0) || this.f438v == null || (t02 = t0(0, false)) == null) {
            return;
        }
        t02.f479m = false;
        P0(t02, null);
    }

    @Override // androidx.appcompat.app.g
    public <T extends View> T j(int i10) {
        k0();
        return (T) this.f432p.findViewById(i10);
    }

    void j0() {
        y2 y2Var = this.C;
        if (y2Var != null) {
            y2Var.c();
        }
    }

    @Override // androidx.appcompat.app.g
    public Context l() {
        return this.f431o;
    }

    u m0(Menu menu) {
        u[] uVarArr = this.Q;
        int length = uVarArr != null ? uVarArr.length : 0;
        for (int i10 = 0; i10 < length; i10++) {
            u uVar = uVarArr[i10];
            if (uVar != null && uVar.f476j == menu) {
                return uVar;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.app.g
    public final androidx.appcompat.app.b n() {
        return new f();
    }

    @Override // androidx.appcompat.app.g
    public int o() {
        return this.X;
    }

    final Context o0() {
        androidx.appcompat.app.a s9 = s();
        Context j10 = s9 != null ? s9.j() : null;
        return j10 == null ? this.f431o : j10;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return f0(view, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // androidx.appcompat.app.g
    public MenuInflater q() {
        if (this.f436t == null) {
            w0();
            androidx.appcompat.app.a aVar = this.f435s;
            this.f436t = new androidx.appcompat.view.g(aVar != null ? aVar.j() : this.f431o);
        }
        return this.f436t;
    }

    @Override // androidx.appcompat.app.g
    public androidx.appcompat.app.a s() {
        w0();
        return this.f435s;
    }

    androidx.core.os.j s0(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? l.b(configuration) : androidx.core.os.j.c(k.b(configuration.locale));
    }

    @Override // androidx.appcompat.app.g
    public void t() {
        LayoutInflater from = LayoutInflater.from(this.f431o);
        if (from.getFactory() == null) {
            androidx.core.view.k.a(from, this);
        } else if (from.getFactory2() instanceof h) {
        } else {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    protected u t0(int i10, boolean z9) {
        u[] uVarArr = this.Q;
        if (uVarArr == null || uVarArr.length <= i10) {
            u[] uVarArr2 = new u[i10 + 1];
            if (uVarArr != null) {
                System.arraycopy(uVarArr, 0, uVarArr2, 0, uVarArr.length);
            }
            this.Q = uVarArr2;
            uVarArr = uVarArr2;
        }
        u uVar = uVarArr[i10];
        if (uVar == null) {
            u uVar2 = new u(i10);
            uVarArr[i10] = uVar2;
            return uVar2;
        }
        return uVar;
    }

    @Override // androidx.appcompat.app.g
    public void u() {
        if (N0() == null || s().l()) {
            return;
        }
        A0(0);
    }

    final CharSequence u0() {
        Object obj = this.f430n;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.f437u;
    }

    final Window.Callback v0() {
        return this.f432p.getCallback();
    }

    @Override // androidx.appcompat.app.g
    public void x(Configuration configuration) {
        androidx.appcompat.app.a s9;
        if (this.K && this.E && (s9 = s()) != null) {
            s9.n(configuration);
        }
        androidx.appcompat.widget.k.b().g(this.f431o);
        this.W = new Configuration(this.f431o.getResources().getConfiguration());
        S(false, false);
    }

    @Override // androidx.appcompat.app.g
    public void y(Bundle bundle) {
        this.T = true;
        R(false);
        l0();
        Object obj = this.f430n;
        if (obj instanceof Activity) {
            String str = null;
            try {
                str = androidx.core.app.u.c((Activity) obj);
            } catch (IllegalArgumentException unused) {
            }
            if (str != null) {
                androidx.appcompat.app.a N0 = N0();
                if (N0 == null) {
                    this.f423g0 = true;
                } else {
                    N0.t(true);
                }
            }
            androidx.appcompat.app.g.d(this);
        }
        this.W = new Configuration(this.f431o.getResources().getConfiguration());
        this.U = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
    @Override // androidx.appcompat.app.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void z() {
        androidx.appcompat.app.a aVar;
        if (this.f430n instanceof Activity) {
            androidx.appcompat.app.g.F(this);
        }
        if (this.f420d0) {
            this.f432p.getDecorView().removeCallbacks(this.f422f0);
        }
        this.V = true;
        if (this.X != -100) {
            Object obj = this.f430n;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f412n0.put(this.f430n.getClass().getName(), Integer.valueOf(this.X));
                aVar = this.f435s;
                if (aVar != null) {
                    aVar.o();
                }
                a0();
            }
        }
        f412n0.remove(this.f430n.getClass().getName());
        aVar = this.f435s;
        if (aVar != null) {
        }
        a0();
    }
}
