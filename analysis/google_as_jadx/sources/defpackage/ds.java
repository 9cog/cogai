package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.support.v7.app.AppCompatViewInflater;
import android.support.v7.view.menu.ExpandedMenuView;
import android.support.v7.widget.ActionBarContextView;
import android.support.v7.widget.ContentFrameLayout;
import android.support.v7.widget.Toolbar;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.google.android.as.R;
import com.google.android.libraries.barhopper.Barcode;
import j$.util.Objects;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Calendar;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: ds  reason: default package */
/* loaded from: classes.dex */
public final class ds extends dc implements LayoutInflater.Factory2, fe {
    private static final qa J = new qa();
    private static final int[] K = {16842836};
    public static final boolean f = !"robolectric".equals(Build.FINGERPRINT);
    public boolean A;
    boolean B;
    public Configuration C;
    public int D;
    boolean E;
    int F;
    public Rect G;
    public Rect H;
    private dk L;
    private CharSequence M;
    private dr N;
    private TextView O;
    private boolean P;
    private boolean Q;
    private boolean R;
    private dq[] S;
    private boolean T;
    private boolean U;
    private int V;
    private int W;
    private boolean X;
    private dn Y;
    private dn Z;
    private boolean ab;
    private AppCompatViewInflater ac;
    private OnBackInvokedDispatcher ad;
    private OnBackInvokedCallback ae;
    private dr af;
    final Object g;
    final Context h;
    public Window i;
    ck j;
    MenuInflater k;
    public iq l;
    ei m;
    ActionBarContextView n;
    public PopupWindow o;
    public Runnable p;
    public boolean r;
    ViewGroup s;
    public View t;
    boolean u;
    boolean v;
    boolean w;
    boolean x;
    boolean y;
    public dq z;
    bdx I = null;
    public boolean q = true;
    private final Runnable aa = new df(this, 1);

    public ds(Context context, Window window, Object obj) {
        cx cxVar = null;
        this.V = -100;
        this.h = context;
        this.g = obj;
        if (obj instanceof Dialog) {
            while (true) {
                if (context != null) {
                    if (context instanceof cx) {
                        cxVar = (cx) context;
                        break;
                    } else if (!(context instanceof ContextWrapper)) {
                        break;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                } else {
                    break;
                }
            }
            if (cxVar != null) {
                this.V = ((ds) cxVar.f()).V;
            }
        }
        if (this.V == -100) {
            qa qaVar = J;
            Integer num = (Integer) qaVar.get(this.g.getClass().getName());
            if (num != null) {
                this.V = num.intValue();
                qaVar.remove(this.g.getClass().getName());
            }
        }
        if (window != null) {
            R(window);
        }
        hd.f();
    }

    private final dn P(Context context) {
        if (this.Z == null) {
            this.Z = new dl(this, context);
        }
        return this.Z;
    }

    private final dn Q(Context context) {
        if (this.Y == null) {
            if (nzn.d == null) {
                Context applicationContext = context.getApplicationContext();
                nzn.d = new nzn(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.Y = new C0000do(this, nzn.d);
        }
        return this.Y;
    }

    private final void R(Window window) {
        if (this.i == null) {
            Window.Callback callback = window.getCallback();
            if (!(callback instanceof dk)) {
                dk dkVar = new dk(this, callback);
                this.L = dkVar;
                window.setCallback(dkVar);
                iru s = iru.s(this.h, null, K);
                Drawable l = s.l(0);
                if (l != null) {
                    window.setBackgroundDrawable(l);
                }
                s.o();
                this.i = window;
                if (this.ad == null) {
                    Object obj = this.g;
                    if ((obj instanceof Activity) && ((Activity) obj).getWindow() != null) {
                        this.ad = ((Activity) this.g).getOnBackInvokedDispatcher();
                    } else {
                        this.ad = null;
                    }
                    D();
                    return;
                }
                return;
            }
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        throw new IllegalStateException("AppCompat has already installed itself into the Window");
    }

    private final void S() {
        if (this.i == null) {
            Object obj = this.g;
            if (obj instanceof Activity) {
                R(((Activity) obj).getWindow());
            }
        }
        if (this.i != null) {
            return;
        }
        throw new IllegalStateException("We have not been given a Window");
    }

    private final void T(int i) {
        this.F = (1 << i) | this.F;
        if (!this.E) {
            View decorView = this.i.getDecorView();
            Runnable runnable = this.aa;
            int i2 = wt.a;
            decorView.postOnAnimation(runnable);
            this.E = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x014c, code lost:
        if (r13.f != null) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void U(dq dqVar, KeyEvent keyEvent) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        if (!dqVar.m && !this.B) {
            if (dqVar.a != 0 || (this.h.getResources().getConfiguration().screenLayout & 15) != 4) {
                Window.Callback u = u();
                if (u != null && !u.onMenuOpened(dqVar.a, dqVar.h)) {
                    x(dqVar, true);
                    return;
                }
                WindowManager windowManager = (WindowManager) this.h.getSystemService("window");
                if (windowManager != null && H(dqVar, keyEvent)) {
                    ViewGroup viewGroup = dqVar.e;
                    if (viewGroup != null && !dqVar.n) {
                        View view = dqVar.g;
                        if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                            i = -1;
                            dqVar.l = false;
                            WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
                            layoutParams2.gravity = dqVar.c;
                            layoutParams2.windowAnimations = dqVar.d;
                            windowManager.addView(dqVar.e, layoutParams2);
                            dqVar.m = true;
                            if (dqVar.a != 0) {
                                D();
                                return;
                            }
                            return;
                        }
                    } else {
                        if (viewGroup == null) {
                            Context s = s();
                            TypedValue typedValue = new TypedValue();
                            Resources.Theme newTheme = s.getResources().newTheme();
                            newTheme.setTo(s.getTheme());
                            newTheme.resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true);
                            if (typedValue.resourceId != 0) {
                                newTheme.applyStyle(typedValue.resourceId, true);
                            }
                            newTheme.resolveAttribute(R.attr.panelMenuListTheme, typedValue, true);
                            if (typedValue.resourceId != 0) {
                                newTheme.applyStyle(typedValue.resourceId, true);
                            } else {
                                newTheme.applyStyle(2132018483, true);
                            }
                            os osVar = new os(s, 0);
                            osVar.getTheme().setTo(newTheme);
                            dqVar.j = osVar;
                            TypedArray obtainStyledAttributes = osVar.obtainStyledAttributes(ed.j);
                            dqVar.b = obtainStyledAttributes.getResourceId(86, 0);
                            dqVar.d = obtainStyledAttributes.getResourceId(1, 0);
                            obtainStyledAttributes.recycle();
                            dqVar.e = new dp(this, dqVar.j);
                            dqVar.c = 81;
                            if (dqVar.e == null) {
                                return;
                            }
                        } else if (dqVar.n && viewGroup.getChildCount() > 0) {
                            dqVar.e.removeAllViews();
                        }
                        View view2 = dqVar.g;
                        if (view2 != null) {
                            dqVar.f = view2;
                        } else {
                            if (dqVar.h != null) {
                                if (this.N == null) {
                                    this.N = new dr(this, 0);
                                }
                                dr drVar = this.N;
                                if (dqVar.i == null) {
                                    dqVar.i = new fc(dqVar.j);
                                    fc fcVar = dqVar.i;
                                    fcVar.e = drVar;
                                    dqVar.h.g(fcVar);
                                }
                                fc fcVar2 = dqVar.i;
                                ViewGroup viewGroup2 = dqVar.e;
                                if (fcVar2.d == null) {
                                    fcVar2.d = (ExpandedMenuView) fcVar2.b.inflate(R.layout.abc_expanded_menu_layout, viewGroup2, false);
                                    if (fcVar2.f == null) {
                                        fcVar2.f = new fb(fcVar2);
                                    }
                                    fcVar2.d.setAdapter((ListAdapter) fcVar2.f);
                                    fcVar2.d.setOnItemClickListener(fcVar2);
                                }
                                dqVar.f = fcVar2.d;
                            }
                            dqVar.n = true;
                            return;
                        }
                        if (dqVar.f != null && (dqVar.g != null || dqVar.i.a().getCount() > 0)) {
                            ViewGroup.LayoutParams layoutParams3 = dqVar.f.getLayoutParams();
                            if (layoutParams3 == null) {
                                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
                            }
                            dqVar.e.setBackgroundResource(dqVar.b);
                            ViewParent parent = dqVar.f.getParent();
                            if (parent instanceof ViewGroup) {
                                ((ViewGroup) parent).removeView(dqVar.f);
                            }
                            dqVar.e.addView(dqVar.f, layoutParams3);
                            if (!dqVar.f.hasFocus()) {
                                dqVar.f.requestFocus();
                            }
                        }
                        dqVar.n = true;
                        return;
                    }
                    i = -2;
                    dqVar.l = false;
                    WindowManager.LayoutParams layoutParams22 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
                    layoutParams22.gravity = dqVar.c;
                    layoutParams22.windowAnimations = dqVar.d;
                    windowManager.addView(dqVar.e, layoutParams22);
                    dqVar.m = true;
                    if (dqVar.a != 0) {
                    }
                }
            }
        }
    }

    private final void V() {
        if (!this.r) {
            return;
        }
        throw new AndroidRuntimeException("Window feature must be requested before adding content");
    }

    public final void A() {
        ViewGroup viewGroup;
        CharSequence charSequence;
        Context context;
        if (!this.r) {
            TypedArray obtainStyledAttributes = this.h.obtainStyledAttributes(ed.j);
            if (obtainStyledAttributes.hasValue(117)) {
                if (obtainStyledAttributes.getBoolean(126, false)) {
                    p(1);
                } else if (obtainStyledAttributes.getBoolean(117, false)) {
                    p(108);
                }
                if (obtainStyledAttributes.getBoolean(118, false)) {
                    p(109);
                }
                if (obtainStyledAttributes.getBoolean(119, false)) {
                    p(10);
                }
                this.x = obtainStyledAttributes.getBoolean(0, false);
                obtainStyledAttributes.recycle();
                S();
                this.i.getDecorView();
                LayoutInflater from = LayoutInflater.from(this.h);
                if (!this.y) {
                    if (this.x) {
                        viewGroup = (ViewGroup) from.inflate(R.layout.abc_dialog_title_material, (ViewGroup) null);
                        this.v = false;
                        this.u = false;
                    } else if (this.u) {
                        TypedValue typedValue = new TypedValue();
                        this.h.getTheme().resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            context = new os(this.h, typedValue.resourceId);
                        } else {
                            context = this.h;
                        }
                        viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(R.layout.abc_screen_toolbar, (ViewGroup) null);
                        iq iqVar = (iq) viewGroup.findViewById(R.id.decor_content_parent);
                        this.l = iqVar;
                        iqVar.n(u());
                        if (this.v) {
                            this.l.c(109);
                        }
                        if (this.P) {
                            this.l.c(2);
                        }
                        if (this.Q) {
                            this.l.c(5);
                        }
                    } else {
                        viewGroup = null;
                    }
                } else {
                    viewGroup = this.w ? (ViewGroup) from.inflate(R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) from.inflate(R.layout.abc_screen_simple, (ViewGroup) null);
                }
                if (viewGroup != null) {
                    dd ddVar = new dd(this);
                    int i = wt.a;
                    wn.i(viewGroup, ddVar);
                    if (this.l == null) {
                        this.O = (TextView) viewGroup.findViewById(R.id.title);
                    }
                    try {
                        Method method = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
                        if (!method.isAccessible()) {
                            method.setAccessible(true);
                        }
                        method.invoke(viewGroup, null);
                    } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                    }
                    ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(R.id.action_bar_activity_content);
                    ViewGroup viewGroup2 = (ViewGroup) this.i.findViewById(16908290);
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
                    this.i.setContentView(viewGroup);
                    contentFrameLayout.i = new pac(this, null);
                    this.s = viewGroup;
                    Object obj = this.g;
                    if (obj instanceof Activity) {
                        charSequence = ((Activity) obj).getTitle();
                    } else {
                        charSequence = this.M;
                    }
                    if (!TextUtils.isEmpty(charSequence)) {
                        iq iqVar2 = this.l;
                        if (iqVar2 != null) {
                            iqVar2.o(charSequence);
                        } else {
                            ck ckVar = this.j;
                            if (ckVar != null) {
                                ckVar.f(charSequence);
                            } else {
                                TextView textView = this.O;
                                if (textView != null) {
                                    textView.setText(charSequence);
                                }
                            }
                        }
                    }
                    ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.s.findViewById(16908290);
                    View decorView = this.i.getDecorView();
                    contentFrameLayout2.h.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
                    if (contentFrameLayout2.isLaidOut()) {
                        contentFrameLayout2.requestLayout();
                    }
                    TypedArray obtainStyledAttributes2 = this.h.obtainStyledAttributes(ed.j);
                    if (contentFrameLayout2.b == null) {
                        contentFrameLayout2.b = new TypedValue();
                    }
                    obtainStyledAttributes2.getValue(124, contentFrameLayout2.b);
                    if (contentFrameLayout2.c == null) {
                        contentFrameLayout2.c = new TypedValue();
                    }
                    obtainStyledAttributes2.getValue(125, contentFrameLayout2.c);
                    if (obtainStyledAttributes2.hasValue(122)) {
                        if (contentFrameLayout2.d == null) {
                            contentFrameLayout2.d = new TypedValue();
                        }
                        obtainStyledAttributes2.getValue(122, contentFrameLayout2.d);
                    }
                    if (obtainStyledAttributes2.hasValue(123)) {
                        if (contentFrameLayout2.e == null) {
                            contentFrameLayout2.e = new TypedValue();
                        }
                        obtainStyledAttributes2.getValue(123, contentFrameLayout2.e);
                    }
                    if (obtainStyledAttributes2.hasValue(120)) {
                        if (contentFrameLayout2.f == null) {
                            contentFrameLayout2.f = new TypedValue();
                        }
                        obtainStyledAttributes2.getValue(120, contentFrameLayout2.f);
                    }
                    if (obtainStyledAttributes2.hasValue(121)) {
                        if (contentFrameLayout2.g == null) {
                            contentFrameLayout2.g = new TypedValue();
                        }
                        obtainStyledAttributes2.getValue(121, contentFrameLayout2.g);
                    }
                    obtainStyledAttributes2.recycle();
                    contentFrameLayout2.requestLayout();
                    this.r = true;
                    dq L = L(0);
                    if (!this.B && L.h == null) {
                        T(108);
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.u + ", windowActionBarOverlay: " + this.v + ", android:windowIsFloating: " + this.x + ", windowActionModeOverlay: " + this.w + ", windowNoTitle: " + this.y + " }");
            }
            obtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
    }

    public final void B() {
        A();
        if (this.u && this.j == null) {
            Object obj = this.g;
            if (obj instanceof Activity) {
                this.j = new ec((Activity) obj, this.v);
            } else if (obj instanceof Dialog) {
                this.j = new ec((Dialog) obj);
            }
            ck ckVar = this.j;
            if (ckVar != null) {
                ckVar.c(this.ab);
            }
        }
    }

    @Override // defpackage.fe
    public final void C(fg fgVar) {
        iq iqVar = this.l;
        if (iqVar != null && iqVar.p() && (!ViewConfiguration.get(this.h).hasPermanentMenuKey() || this.l.r())) {
            Window.Callback u = u();
            if (this.l.s()) {
                this.l.q();
                if (!this.B) {
                    u.onPanelClosed(108, L(0).h);
                    return;
                }
                return;
            } else if (u != null && !this.B) {
                if (this.E && (1 & this.F) != 0) {
                    this.i.getDecorView().removeCallbacks(this.aa);
                    this.aa.run();
                }
                dq L = L(0);
                fg fgVar2 = L.h;
                if (fgVar2 != null && !L.o && u.onPreparePanel(0, L.g, fgVar2)) {
                    u.onMenuOpened(108, L.h);
                    this.l.u();
                    return;
                }
                return;
            } else {
                return;
            }
        }
        dq L2 = L(0);
        L2.n = true;
        x(L2, false);
        U(L2, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void D() {
        if (this.ad != null && (L(0).m || this.m != null)) {
            if (this.ae == null) {
                OnBackInvokedDispatcher onBackInvokedDispatcher = this.ad;
                Objects.requireNonNull(this);
                OnBackInvokedCallback onBackInvokedCallback = new OnBackInvokedCallback() { // from class: dj
                    public final void onBackInvoked() {
                        ds.this.F();
                    }
                };
                onBackInvokedDispatcher.registerOnBackInvokedCallback(1000000, onBackInvokedCallback);
                this.ae = onBackInvokedCallback;
                return;
            }
            return;
        }
        OnBackInvokedCallback onBackInvokedCallback2 = this.ae;
        if (onBackInvokedCallback2 != null) {
            this.ad.unregisterOnBackInvokedCallback(onBackInvokedCallback2);
            this.ae = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00c5, code lost:
        if (H(r0, r7) != false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00cf, code lost:
        if (r7 == false) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean E(KeyEvent keyEvent) {
        boolean z;
        Object obj = this.g;
        if (((obj instanceof vy) || (obj instanceof du)) && this.i.getDecorView() != null) {
            int i = wt.a;
        }
        boolean z2 = true;
        if (keyEvent.getKeyCode() == 82) {
            dk dkVar = this.L;
            Window.Callback callback = this.i.getCallback();
            try {
                dkVar.a = true;
                if (callback.dispatchKeyEvent(keyEvent)) {
                    return true;
                }
            } finally {
                dkVar.a = false;
            }
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() == 0) {
            if (keyCode != 4) {
                if (keyCode != 82) {
                    return false;
                }
                if (keyEvent.getRepeatCount() == 0) {
                    dq L = L(0);
                    if (!L.m) {
                        H(L, keyEvent);
                        return true;
                    }
                }
            } else {
                if ((keyEvent.getFlags() & 128) == 0) {
                    z2 = false;
                }
                this.T = z2;
                return false;
            }
        } else if (keyCode != 4) {
            if (keyCode != 82) {
                return false;
            }
            if (this.m == null) {
                dq L2 = L(0);
                iq iqVar = this.l;
                if (iqVar != null && iqVar.p() && !ViewConfiguration.get(this.h).hasPermanentMenuKey()) {
                    if (!this.l.s()) {
                        if (!this.B && H(L2, keyEvent)) {
                            z = this.l.u();
                        }
                    } else {
                        z = this.l.q();
                    }
                } else {
                    boolean z3 = L2.m;
                    if (!z3 && !L2.l) {
                        if (L2.k) {
                            if (L2.o) {
                                L2.k = false;
                            }
                            U(L2, keyEvent);
                            AudioManager audioManager = (AudioManager) this.h.getApplicationContext().getSystemService("audio");
                            if (audioManager != null) {
                                audioManager.playSoundEffect(0);
                            } else {
                                Log.w("AppCompatDelegate", "Couldn't get audio manager");
                            }
                        }
                    } else {
                        x(L2, true);
                        z = z3;
                    }
                }
            }
        } else if (!F()) {
            return false;
        } else {
            return true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean F() {
        mm mmVar;
        boolean z = this.T;
        this.T = false;
        dq L = L(0);
        if (L.m) {
            if (!z) {
                x(L, true);
            }
            return true;
        }
        ei eiVar = this.m;
        if (eiVar != null) {
            eiVar.f();
            return true;
        }
        ck b = b();
        if (b != null && (mmVar = ((ec) b).p) != null) {
            Toolbar toolbar = mmVar.a;
            if (toolbar.v()) {
                toolbar.j();
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.fe
    public final boolean G(fg fgVar, MenuItem menuItem) {
        dq t;
        Window.Callback u = u();
        if (u != null && !this.B && (t = t(fgVar.a())) != null) {
            return u.onMenuItemSelected(t.a, menuItem);
        }
        return false;
    }

    public final boolean H(dq dqVar, KeyEvent keyEvent) {
        boolean z;
        iq iqVar;
        iq iqVar2;
        Resources.Theme theme;
        int i;
        boolean z2;
        iq iqVar3;
        iq iqVar4;
        if (this.B) {
            return false;
        }
        if (dqVar.k) {
            return true;
        }
        dq dqVar2 = this.z;
        if (dqVar2 != null && dqVar2 != dqVar) {
            x(dqVar2, false);
        }
        Window.Callback u = u();
        if (u != null) {
            dqVar.g = u.onCreatePanelView(dqVar.a);
        }
        int i2 = dqVar.a;
        if (i2 != 0 && i2 != 108) {
            z = false;
        } else {
            z = true;
        }
        if (z && (iqVar4 = this.l) != null) {
            iqVar4.m();
        }
        if (dqVar.g == null) {
            fg fgVar = dqVar.h;
            if (fgVar == null || dqVar.o) {
                if (fgVar == null) {
                    Context context = this.h;
                    int i3 = dqVar.a;
                    if ((i3 == 0 || i3 == 108) && this.l != null) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme2 = context.getTheme();
                        theme2.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            theme = context.getResources().newTheme();
                            theme.setTo(theme2);
                            theme.applyStyle(typedValue.resourceId, true);
                            theme.resolveAttribute(R.attr.actionBarWidgetTheme, typedValue, true);
                        } else {
                            theme2.resolveAttribute(R.attr.actionBarWidgetTheme, typedValue, true);
                            theme = null;
                        }
                        if (typedValue.resourceId != 0) {
                            if (theme == null) {
                                theme = context.getResources().newTheme();
                                theme.setTo(theme2);
                            }
                            theme.applyStyle(typedValue.resourceId, true);
                        }
                        if (theme != null) {
                            os osVar = new os(context, 0);
                            osVar.getTheme().setTo(theme);
                            context = osVar;
                        }
                    }
                    fg fgVar2 = new fg(context);
                    fgVar2.b = this;
                    dqVar.a(fgVar2);
                    if (dqVar.h == null) {
                        return false;
                    }
                }
                if (z && (iqVar2 = this.l) != null) {
                    if (this.af == null) {
                        this.af = new dr(this, 1);
                    }
                    iqVar2.l(dqVar.h, this.af);
                }
                dqVar.h.s();
                if (!u.onCreatePanelMenu(dqVar.a, dqVar.h)) {
                    dqVar.a(null);
                    if (z && (iqVar = this.l) != null) {
                        iqVar.l(null, this.af);
                    }
                    return false;
                }
                dqVar.o = false;
            }
            dqVar.h.s();
            Bundle bundle = dqVar.p;
            if (bundle != null) {
                dqVar.h.n(bundle);
                dqVar.p = null;
            }
            if (!u.onPreparePanel(0, dqVar.g, dqVar.h)) {
                if (z && (iqVar3 = this.l) != null) {
                    iqVar3.l(null, this.af);
                }
                dqVar.h.r();
                return false;
            }
            if (keyEvent != null) {
                i = keyEvent.getDeviceId();
            } else {
                i = -1;
            }
            if (KeyCharacterMap.load(i).getKeyboardType() != 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            dqVar.h.setQwertyMode(z2);
            dqVar.h.r();
        }
        dqVar.k = true;
        dqVar.l = false;
        this.z = dqVar;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean I() {
        ViewGroup viewGroup;
        if (this.r && (viewGroup = this.s) != null && viewGroup.isLaidOut()) {
            return true;
        }
        return false;
    }

    public final void J() {
        N(true);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d9, code lost:
        if (r9.equals("Spinner") != false) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View K(String str, Context context, AttributeSet attributeSet) {
        Context context2;
        View e;
        View view = null;
        if (this.ac == null) {
            TypedArray obtainStyledAttributes = this.h.obtainStyledAttributes(ed.j);
            String string = obtainStyledAttributes.getString(116);
            obtainStyledAttributes.recycle();
            if (string == null) {
                this.ac = new AppCompatViewInflater();
            } else {
                try {
                    this.ac = (AppCompatViewInflater) this.h.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", a.am(string, "Failed to instantiate custom view inflater ", ". Falling back to default."), th);
                    this.ac = new AppCompatViewInflater();
                }
            }
        }
        AppCompatViewInflater appCompatViewInflater = this.ac;
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, ed.y, 0, 0);
        char c = 4;
        int resourceId = obtainStyledAttributes2.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        obtainStyledAttributes2.recycle();
        if (resourceId != 0 && (!(context instanceof os) || ((os) context).a != resourceId)) {
            context2 = new os(context, resourceId);
        } else {
            context2 = context;
        }
        switch (str.hashCode()) {
            case -1946472170:
                if (str.equals("RatingBar")) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case -1455429095:
                if (str.equals("CheckedTextView")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case -1346021293:
                if (str.equals("MultiAutoCompleteTextView")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case -938935918:
                if (str.equals("TextView")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -937446323:
                if (str.equals("ImageButton")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -658531749:
                if (str.equals("SeekBar")) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case -339785223:
                break;
            case 776382189:
                if (str.equals("RadioButton")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 799298502:
                if (str.equals("ToggleButton")) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case 1125864064:
                if (str.equals("ImageView")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1413872058:
                if (str.equals("AutoCompleteTextView")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 1601505219:
                if (str.equals("CheckBox")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 1666676343:
                if (str.equals("EditText")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 2001146706:
                if (str.equals("Button")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                e = appCompatViewInflater.e(context2, attributeSet);
                break;
            case 1:
                e = new hg(context2, attributeSet);
                break;
            case 2:
                e = appCompatViewInflater.b(context2, attributeSet);
                break;
            case 3:
                e = new he(context2, attributeSet);
                break;
            case 4:
                e = new hy(context2, attributeSet);
                break;
            case Barcode.PRODUCT /* 5 */:
                e = new hf(context2, attributeSet);
                break;
            case Barcode.SMS /* 6 */:
                e = appCompatViewInflater.c(context2, attributeSet);
                break;
            case Barcode.TEXT /* 7 */:
                e = appCompatViewInflater.d(context2, attributeSet);
                break;
            case '\b':
                e = new ha(context2, attributeSet);
                break;
            case Barcode.WIFI /* 9 */:
                e = appCompatViewInflater.a(context2, attributeSet);
                break;
            case Barcode.GEO /* 10 */:
                e = new hh(context2, attributeSet);
                break;
            case Barcode.CALENDAR_EVENT /* 11 */:
                e = new hl(context2, attributeSet);
                break;
            case Barcode.DRIVER_LICENSE /* 12 */:
                e = new hm(context2, attributeSet);
                break;
            case Barcode.BOARDING_PASS /* 13 */:
                e = new ii(context2, attributeSet);
                break;
            default:
                e = null;
                break;
        }
        if (e == null && context != context2) {
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                Object[] objArr = appCompatViewInflater.c;
                objArr[0] = context2;
                objArr[1] = attributeSet;
                if (str.indexOf(46) == -1) {
                    int i = 0;
                    while (true) {
                        if (i < 3) {
                            View f2 = appCompatViewInflater.f(context2, str, AppCompatViewInflater.b[i]);
                            if (f2 != null) {
                                Object[] objArr2 = appCompatViewInflater.c;
                                objArr2[0] = null;
                                objArr2[1] = null;
                                view = f2;
                            } else {
                                i++;
                            }
                        }
                    }
                } else {
                    View f3 = appCompatViewInflater.f(context2, str, null);
                    Object[] objArr3 = appCompatViewInflater.c;
                    objArr3[0] = null;
                    objArr3[1] = null;
                    view = f3;
                }
            } catch (Exception unused) {
            } finally {
                Object[] objArr4 = appCompatViewInflater.c;
                objArr4[0] = null;
                objArr4[1] = null;
            }
            e = view;
        }
        if (e != null) {
            Context context3 = e.getContext();
            if ((context3 instanceof ContextWrapper) && e.hasOnClickListeners()) {
                TypedArray obtainStyledAttributes3 = context3.obtainStyledAttributes(attributeSet, AppCompatViewInflater.a);
                String string2 = obtainStyledAttributes3.getString(0);
                if (string2 != null) {
                    e.setOnClickListener(new dv(e, string2));
                }
                obtainStyledAttributes3.recycle();
            }
        }
        return e;
    }

    public final dq L(int i) {
        dq[] dqVarArr = this.S;
        if (dqVarArr == null || dqVarArr.length <= i) {
            dq[] dqVarArr2 = new dq[i + 1];
            if (dqVarArr != null) {
                System.arraycopy(dqVarArr, 0, dqVarArr2, 0, dqVarArr.length);
            }
            this.S = dqVarArr2;
            dqVarArr = dqVarArr2;
        }
        dq dqVar = dqVarArr[i];
        if (dqVar == null) {
            dq dqVar2 = new dq(i);
            dqVarArr[i] = dqVar2;
            return dqVar2;
        }
        return dqVar;
    }

    public final boolean M(dq dqVar, int i, KeyEvent keyEvent) {
        fg fgVar;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((!dqVar.k && !H(dqVar, keyEvent)) || (fgVar = dqVar.h) == null) {
            return false;
        }
        return fgVar.performShortcut(i, keyEvent, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0081 A[LOOP:0: B:27:0x007f->B:28:0x0081, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N(boolean z) {
        int i;
        Configuration configuration;
        int i2;
        int i3;
        String languageTags;
        dn dnVar;
        Object obj;
        Object obj2;
        int length;
        int i4;
        if (!this.B) {
            int q = q();
            int i5 = 0;
            Configuration O = O(this.h, r(this.h, q), null, false);
            Context context = this.h;
            if (!this.X && (this.g instanceof Activity)) {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    i = 0;
                    configuration = this.C;
                    if (configuration == null) {
                        configuration = this.h.getResources().getConfiguration();
                    }
                    i2 = configuration.uiMode & 48;
                    i3 = O.uiMode & 48;
                    languageTags = configuration.getLocales().toLanguageTags();
                    uu uuVar = uu.a;
                    if (languageTags != null && !languageTags.isEmpty()) {
                        String[] split = languageTags.split(",", -1);
                        length = split.length;
                        Locale[] localeArr = new Locale[length];
                        for (i4 = 0; i4 < length; i4++) {
                            String str = split[i4];
                            int i6 = ut.a;
                            localeArr[i4] = Locale.forLanguageTag(str);
                        }
                        uu.a(localeArr);
                    }
                    if (i2 != i3) {
                        i5 = 512;
                    }
                    if (((~i) & i5) != 0 && z && this.A && (f || this.U)) {
                        obj2 = this.g;
                        if ((obj2 instanceof Activity) && !((Activity) obj2).isChild()) {
                            ((Activity) this.g).recreate();
                            obj = this.g;
                            if (obj instanceof cx) {
                                cx cxVar = (cx) obj;
                            }
                            if (q != 0) {
                                Q(this.h).d();
                            } else {
                                dn dnVar2 = this.Y;
                                if (dnVar2 != null) {
                                    dnVar2.c();
                                }
                                if (q == 3) {
                                    P(this.h).d();
                                    return;
                                }
                            }
                            dnVar = this.Z;
                            if (dnVar == null) {
                                dnVar.c();
                                return;
                            }
                            return;
                        }
                    }
                    if (i5 != 0) {
                        int i7 = i & 512;
                        Resources resources = this.h.getResources();
                        Configuration configuration2 = new Configuration(resources.getConfiguration());
                        configuration2.uiMode = i3 | (resources.getConfiguration().uiMode & (-49));
                        resources.updateConfiguration(configuration2, null);
                        int i8 = this.D;
                        if (i8 != 0) {
                            this.h.setTheme(i8);
                            this.h.getTheme().applyStyle(this.D, true);
                        }
                        if (i7 == 512) {
                            Object obj3 = this.g;
                            if (obj3 instanceof Activity) {
                                Activity activity = (Activity) obj3;
                                if (activity instanceof abc) {
                                    if (((abc) activity).J().a.a(aay.CREATED)) {
                                        activity.onConfigurationChanged(configuration2);
                                    }
                                } else if (this.U && !this.B) {
                                    activity.onConfigurationChanged(configuration2);
                                }
                            }
                        }
                        obj = this.g;
                        if (obj instanceof cx) {
                        }
                    }
                    if (q != 0) {
                    }
                    dnVar = this.Z;
                    if (dnVar == null) {
                    }
                } else {
                    try {
                        ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.g.getClass()), 269221888);
                        if (activityInfo != null) {
                            this.W = activityInfo.configChanges;
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                        this.W = 0;
                    }
                }
            }
            this.X = true;
            i = this.W;
            configuration = this.C;
            if (configuration == null) {
            }
            i2 = configuration.uiMode & 48;
            i3 = O.uiMode & 48;
            languageTags = configuration.getLocales().toLanguageTags();
            uu uuVar2 = uu.a;
            if (languageTags != null) {
                String[] split2 = languageTags.split(",", -1);
                length = split2.length;
                Locale[] localeArr2 = new Locale[length];
                while (i4 < length) {
                }
                uu.a(localeArr2);
            }
            if (i2 != i3) {
            }
            if (((~i) & i5) != 0) {
                obj2 = this.g;
                if (obj2 instanceof Activity) {
                    ((Activity) this.g).recreate();
                    obj = this.g;
                    if (obj instanceof cx) {
                    }
                    if (q != 0) {
                    }
                    dnVar = this.Z;
                    if (dnVar == null) {
                    }
                }
            }
            if (i5 != 0) {
            }
            if (q != 0) {
            }
            dnVar = this.Z;
            if (dnVar == null) {
            }
        }
    }

    public final Configuration O(Context context, int i, Configuration configuration, boolean z) {
        int i2;
        if (i != 1) {
            if (i != 2) {
                if (z) {
                    i2 = 0;
                } else {
                    i2 = context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
                }
            } else {
                i2 = 32;
            }
        } else {
            i2 = 16;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i2 | (configuration2.uiMode & (-49));
        return configuration2;
    }

    @Override // defpackage.dc
    public final Context a() {
        return this.h;
    }

    @Override // defpackage.dc
    public final ck b() {
        B();
        return this.j;
    }

    @Override // defpackage.dc
    public final View c(int i) {
        A();
        return this.i.findViewById(i);
    }

    @Override // defpackage.dc
    public final void d(View view, ViewGroup.LayoutParams layoutParams) {
        A();
        ((ViewGroup) this.s.findViewById(16908290)).addView(view, layoutParams);
        this.L.a(this.i.getCallback());
    }

    @Override // defpackage.dc
    public final void e() {
        LayoutInflater from = LayoutInflater.from(this.h);
        if (from.getFactory() == null) {
            from.setFactory2(this);
        } else if (!(from.getFactory2() instanceof ds)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // defpackage.dc
    public final void f() {
        if (this.j != null) {
            b();
            T(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.dc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g() {
        dn dnVar;
        dn dnVar2;
        if (this.g instanceof Activity) {
            synchronized (dc.e) {
                dc.i(this);
            }
        }
        if (this.E) {
            this.i.getDecorView().removeCallbacks(this.aa);
        }
        this.B = true;
        if (this.V != -100) {
            Object obj = this.g;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                J.put(this.g.getClass().getName(), Integer.valueOf(this.V));
                dnVar = this.Y;
                if (dnVar != null) {
                    dnVar.c();
                }
                dnVar2 = this.Z;
                if (dnVar2 == null) {
                    dnVar2.c();
                    return;
                }
                return;
            }
        }
        J.remove(this.g.getClass().getName());
        dnVar = this.Y;
        if (dnVar != null) {
        }
        dnVar2 = this.Z;
        if (dnVar2 == null) {
        }
    }

    @Override // defpackage.dc
    public final void h() {
        ck b = b();
        if (b != null) {
            b.e(false);
        }
    }

    @Override // defpackage.dc
    public final void j(int i) {
        A();
        ViewGroup viewGroup = (ViewGroup) this.s.findViewById(16908290);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.h).inflate(i, viewGroup);
        this.L.a(this.i.getCallback());
    }

    @Override // defpackage.dc
    public final void k(View view) {
        A();
        ViewGroup viewGroup = (ViewGroup) this.s.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.L.a(this.i.getCallback());
    }

    @Override // defpackage.dc
    public final void l(View view, ViewGroup.LayoutParams layoutParams) {
        A();
        ViewGroup viewGroup = (ViewGroup) this.s.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.L.a(this.i.getCallback());
    }

    @Override // defpackage.dc
    public final void m(CharSequence charSequence) {
        this.M = charSequence;
        iq iqVar = this.l;
        if (iqVar == null) {
            ck ckVar = this.j;
            if (ckVar != null) {
                ckVar.f(charSequence);
                return;
            }
            TextView textView = this.O;
            if (textView != null) {
                textView.setText(charSequence);
                return;
            }
            return;
        }
        iqVar.o(charSequence);
    }

    @Override // defpackage.dc
    public final void o() {
        String str;
        this.A = true;
        N(false);
        S();
        Object obj = this.g;
        if (obj instanceof Activity) {
            try {
                str = ta.v((Activity) obj);
            } catch (IllegalArgumentException unused) {
                str = null;
            }
            if (str != null) {
                ck ckVar = this.j;
                if (ckVar == null) {
                    this.ab = true;
                } else {
                    ckVar.c(true);
                }
            }
            synchronized (dc.e) {
                dc.i(this);
                dc.d.add(new WeakReference(this));
            }
        }
        this.C = new Configuration(this.h.getResources().getConfiguration());
        this.U = true;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return K(str, context, attributeSet);
    }

    @Override // defpackage.dc
    public final void p(int i) {
        if (i == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i = 108;
        } else if (i == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i = 109;
        }
        if (this.y && i == 108) {
            return;
        }
        if (this.u && i == 1) {
            this.u = false;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 5) {
                    if (i != 10) {
                        if (i != 108) {
                            if (i != 109) {
                                this.i.requestFeature(i);
                                return;
                            }
                            V();
                            this.v = true;
                            return;
                        }
                        V();
                        this.u = true;
                        return;
                    }
                    V();
                    this.w = true;
                    return;
                }
                V();
                this.Q = true;
                return;
            }
            V();
            this.P = true;
            return;
        }
        V();
        this.y = true;
    }

    public final int q() {
        int i = this.V;
        if (i != -100) {
            return i;
        }
        return dc.b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int r(Context context, int i) {
        Location location;
        long j;
        boolean z;
        boolean z2;
        if (i == -100) {
            return -1;
        }
        if (i != -1) {
            if (i != 0) {
                if (i != 1 && i != 2) {
                    if (i == 3) {
                        if (((dl) P(context)).a.isPowerSaveMode()) {
                            return 2;
                        }
                        return 1;
                    }
                    throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                }
            } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                return -1;
            } else {
                nzn nznVar = ((C0000do) Q(context)).b;
                long j2 = ((dy) nznVar.a).b;
                Object obj = nznVar.a;
                if (j2 > System.currentTimeMillis()) {
                    z2 = ((dy) obj).a;
                } else {
                    Location location2 = null;
                    if (ta.B((Context) nznVar.b, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                        location = nznVar.ab("network");
                    } else {
                        location = null;
                    }
                    if (ta.B((Context) nznVar.b, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                        location2 = nznVar.ab("gps");
                    }
                    if (location2 == null || location == null ? location2 != null : location2.getTime() > location.getTime()) {
                        location = location2;
                    }
                    if (location != null) {
                        Object obj2 = nznVar.a;
                        long currentTimeMillis = System.currentTimeMillis();
                        if (dx.a == null) {
                            dx.a = new dx();
                        }
                        dx dxVar = dx.a;
                        dxVar.a(currentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
                        dxVar.a(currentTimeMillis, location.getLatitude(), location.getLongitude());
                        int i2 = dxVar.d;
                        long j3 = dxVar.c;
                        long j4 = dxVar.b;
                        dxVar.a(currentTimeMillis + 86400000, location.getLatitude(), location.getLongitude());
                        long j5 = dxVar.c;
                        if (j3 != -1 && j4 != -1) {
                            if (currentTimeMillis <= j4) {
                                if (currentTimeMillis > j3) {
                                    j5 = j4;
                                } else {
                                    j5 = j3;
                                }
                            }
                            j = j5 + 60000;
                        } else {
                            j = currentTimeMillis + 43200000;
                        }
                        if (1 != i2) {
                            z = false;
                        } else {
                            z = true;
                        }
                        dy dyVar = (dy) obj2;
                        dyVar.a = z;
                        dyVar.b = j;
                        z2 = ((dy) obj).a;
                    } else {
                        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                        int i3 = Calendar.getInstance().get(11);
                        if (i3 < 6 || i3 >= 22) {
                            return 2;
                        }
                        return 1;
                    }
                }
                if (z2) {
                    return 2;
                }
                return 1;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Context s() {
        Context context;
        ck b = b();
        if (b != null) {
            context = b.a();
        } else {
            context = null;
        }
        if (context == null) {
            return this.h;
        }
        return context;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final dq t(Menu menu) {
        int i;
        dq[] dqVarArr = this.S;
        if (dqVarArr != null) {
            i = dqVarArr.length;
        } else {
            i = 0;
        }
        for (int i2 = 0; i2 < i; i2++) {
            dq dqVar = dqVarArr[i2];
            if (dqVar != null && dqVar.h == menu) {
                return dqVar;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Window.Callback u() {
        return this.i.getCallback();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void v(int i, dq dqVar, Menu menu) {
        if (menu == null) {
            menu = dqVar.h;
        }
        if (dqVar.m && !this.B) {
            dk dkVar = this.L;
            Window.Callback callback = this.i.getCallback();
            try {
                dkVar.b = true;
                callback.onPanelClosed(i, menu);
            } finally {
                dkVar.b = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void w(fg fgVar) {
        if (this.R) {
            return;
        }
        this.R = true;
        this.l.a();
        Window.Callback u = u();
        if (u != null && !this.B) {
            u.onPanelClosed(108, fgVar);
        }
        this.R = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void x(dq dqVar, boolean z) {
        ViewGroup viewGroup;
        iq iqVar;
        if (z && dqVar.a == 0 && (iqVar = this.l) != null && iqVar.s()) {
            w(dqVar.h);
            return;
        }
        WindowManager windowManager = (WindowManager) this.h.getSystemService("window");
        if (windowManager != null && dqVar.m && (viewGroup = dqVar.e) != null) {
            windowManager.removeView(viewGroup);
            if (z) {
                v(dqVar.a, dqVar, null);
            }
        }
        dqVar.k = false;
        dqVar.l = false;
        dqVar.m = false;
        dqVar.f = null;
        dqVar.n = true;
        if (this.z == dqVar) {
            this.z = null;
        }
        if (dqVar.a == 0) {
            D();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void y(int i) {
        dq L = L(i);
        if (L.h != null) {
            Bundle bundle = new Bundle();
            L.h.o(bundle);
            if (bundle.size() > 0) {
                L.p = bundle;
            }
            L.h.s();
            L.h.clear();
        }
        L.o = true;
        L.n = true;
        if ((i == 108 || i == 0) && this.l != null) {
            dq L2 = L(0);
            L2.k = false;
            H(L2, null);
        }
    }

    public final void z() {
        bdx bdxVar = this.I;
        if (bdxVar != null) {
            bdxVar.v();
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return K(str, context, attributeSet);
    }
}
