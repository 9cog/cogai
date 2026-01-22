package androidx.core.view;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContentInfo;
import android.view.Display;
import android.view.KeyEvent;
import android.view.OnReceiveContentListener;
import android.view.View;
import android.view.View$OnUnhandledKeyEventListener;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.core.view.a;
import androidx.core.view.e3;
import androidx.core.view.g3;
import androidx.core.view.v0;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import x0.n;
@SuppressLint({"PrivateConstructorForUtilityClass"})
/* loaded from: classes.dex */
public class v0 {

    /* renamed from: a  reason: collision with root package name */
    private static WeakHashMap<View, y2> f3682a = null;

    /* renamed from: b  reason: collision with root package name */
    private static Field f3683b = null;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f3684c = false;

    /* renamed from: d  reason: collision with root package name */
    private static ThreadLocal<Rect> f3685d;

    /* renamed from: e  reason: collision with root package name */
    private static final int[] f3686e = {s0.e.f15240b, s0.e.f15241c, s0.e.f15252n, s0.e.f15263y, s0.e.B, s0.e.C, s0.e.D, s0.e.E, s0.e.F, s0.e.G, s0.e.f15242d, s0.e.f15243e, s0.e.f15244f, s0.e.f15245g, s0.e.f15246h, s0.e.f15247i, s0.e.f15248j, s0.e.f15249k, s0.e.f15250l, s0.e.f15251m, s0.e.f15253o, s0.e.f15254p, s0.e.f15255q, s0.e.f15256r, s0.e.f15257s, s0.e.f15258t, s0.e.f15259u, s0.e.f15260v, s0.e.f15261w, s0.e.f15262x, s0.e.f15264z, s0.e.A};

    /* renamed from: f  reason: collision with root package name */
    private static final n0 f3687f = new n0() { // from class: androidx.core.view.u0
        @Override // androidx.core.view.n0
        public final c a(c cVar) {
            c Z;
            Z = v0.Z(cVar);
            return Z;
        }
    };

    /* renamed from: g  reason: collision with root package name */
    private static final e f3688g = new e();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends f<Boolean> {
        a(int i10, Class cls, int i11) {
            super(i10, cls, i11);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.v0.f
        /* renamed from: h */
        public Boolean c(View view) {
            return Boolean.valueOf(k.d(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.v0.f
        /* renamed from: i */
        public void d(View view, Boolean bool) {
            k.j(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.v0.f
        /* renamed from: j */
        public boolean g(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends f<CharSequence> {
        b(int i10, Class cls, int i11, int i12) {
            super(i10, cls, i11, i12);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.v0.f
        /* renamed from: h */
        public CharSequence c(View view) {
            return k.b(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.v0.f
        /* renamed from: i */
        public void d(View view, CharSequence charSequence) {
            k.h(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.v0.f
        /* renamed from: j */
        public boolean g(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c extends f<CharSequence> {
        c(int i10, Class cls, int i11, int i12) {
            super(i10, cls, i11, i12);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.v0.f
        /* renamed from: h */
        public CharSequence c(View view) {
            return m.b(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.v0.f
        /* renamed from: i */
        public void d(View view, CharSequence charSequence) {
            m.f(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.v0.f
        /* renamed from: j */
        public boolean g(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d extends f<Boolean> {
        d(int i10, Class cls, int i11) {
            super(i10, cls, i11);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.v0.f
        /* renamed from: h */
        public Boolean c(View view) {
            return Boolean.valueOf(k.c(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.v0.f
        /* renamed from: i */
        public void d(View view, Boolean bool) {
            k.g(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.v0.f
        /* renamed from: j */
        public boolean g(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    /* loaded from: classes.dex */
    static class e implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

        /* renamed from: e  reason: collision with root package name */
        private final WeakHashMap<View, Boolean> f3689e = new WeakHashMap<>();

        e() {
        }

        private void b(Map.Entry<View, Boolean> entry) {
            View key = entry.getKey();
            boolean booleanValue = entry.getValue().booleanValue();
            boolean z9 = key.isShown() && key.getWindowVisibility() == 0;
            if (booleanValue != z9) {
                v0.a0(key, z9 ? 16 : 32);
                entry.setValue(Boolean.valueOf(z9));
            }
        }

        private void c(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        private void e(View view) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }

        void a(View view) {
            this.f3689e.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(this);
            if (view.isAttachedToWindow()) {
                c(view);
            }
        }

        void d(View view) {
            this.f3689e.remove(view);
            view.removeOnAttachStateChangeListener(this);
            e(view);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT < 28) {
                for (Map.Entry<View, Boolean> entry : this.f3689e.entrySet()) {
                    b(entry);
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            c(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class f<T> {

        /* renamed from: a  reason: collision with root package name */
        private final int f3690a;

        /* renamed from: b  reason: collision with root package name */
        private final Class<T> f3691b;

        /* renamed from: c  reason: collision with root package name */
        private final int f3692c;

        /* renamed from: d  reason: collision with root package name */
        private final int f3693d;

        f(int i10, Class<T> cls, int i11) {
            this(i10, cls, 0, i11);
        }

        f(int i10, Class<T> cls, int i11, int i12) {
            this.f3690a = i10;
            this.f3691b = cls;
            this.f3693d = i11;
            this.f3692c = i12;
        }

        private boolean b() {
            return Build.VERSION.SDK_INT >= this.f3692c;
        }

        boolean a(Boolean bool, Boolean bool2) {
            return (bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue());
        }

        abstract T c(View view);

        abstract void d(View view, T t9);

        T e(View view) {
            if (b()) {
                return c(view);
            }
            T t9 = (T) view.getTag(this.f3690a);
            if (this.f3691b.isInstance(t9)) {
                return t9;
            }
            return null;
        }

        void f(View view, T t9) {
            if (b()) {
                d(view, t9);
            } else if (g(e(view), t9)) {
                v0.l(view);
                view.setTag(this.f3690a, t9);
                v0.a0(view, this.f3693d);
            }
        }

        abstract boolean g(T t9, T t10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class g {
        static WindowInsets a(View view, WindowInsets windowInsets) {
            return view.dispatchApplyWindowInsets(windowInsets);
        }

        static WindowInsets b(View view, WindowInsets windowInsets) {
            return view.onApplyWindowInsets(windowInsets);
        }

        static void c(View view) {
            view.requestApplyInsets();
        }
    }

    /* loaded from: classes.dex */
    private static class h {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class a implements View.OnApplyWindowInsetsListener {

            /* renamed from: a  reason: collision with root package name */
            g3 f3694a = null;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ View f3695b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ l0 f3696c;

            a(View view, l0 l0Var) {
                this.f3695b = view;
                this.f3696c = l0Var;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                g3 v9 = g3.v(windowInsets, view);
                int i10 = Build.VERSION.SDK_INT;
                if (i10 < 30) {
                    h.a(windowInsets, this.f3695b);
                    if (v9.equals(this.f3694a)) {
                        return this.f3696c.a(view, v9).t();
                    }
                }
                this.f3694a = v9;
                g3 a10 = this.f3696c.a(view, v9);
                if (i10 >= 30) {
                    return a10.t();
                }
                v0.o0(view);
                return a10.t();
            }
        }

        static void a(WindowInsets windowInsets, View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(s0.e.S);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        static g3 b(View view, g3 g3Var, Rect rect) {
            WindowInsets t9 = g3Var.t();
            if (t9 != null) {
                return g3.v(view.computeSystemWindowInsets(t9, rect), view);
            }
            rect.setEmpty();
            return g3Var;
        }

        static boolean c(View view, float f10, float f11, boolean z9) {
            return view.dispatchNestedFling(f10, f11, z9);
        }

        static boolean d(View view, float f10, float f11) {
            return view.dispatchNestedPreFling(f10, f11);
        }

        static boolean e(View view, int i10, int i11, int[] iArr, int[] iArr2) {
            return view.dispatchNestedPreScroll(i10, i11, iArr, iArr2);
        }

        static boolean f(View view, int i10, int i11, int i12, int i13, int[] iArr) {
            return view.dispatchNestedScroll(i10, i11, i12, i13, iArr);
        }

        static ColorStateList g(View view) {
            return view.getBackgroundTintList();
        }

        static PorterDuff.Mode h(View view) {
            return view.getBackgroundTintMode();
        }

        static float i(View view) {
            return view.getElevation();
        }

        public static g3 j(View view) {
            return g3.a.a(view);
        }

        static String k(View view) {
            return view.getTransitionName();
        }

        static float l(View view) {
            return view.getTranslationZ();
        }

        static float m(View view) {
            return view.getZ();
        }

        static boolean n(View view) {
            return view.hasNestedScrollingParent();
        }

        static boolean o(View view) {
            return view.isImportantForAccessibility();
        }

        static boolean p(View view) {
            return view.isNestedScrollingEnabled();
        }

        static void q(View view, ColorStateList colorStateList) {
            view.setBackgroundTintList(colorStateList);
        }

        static void r(View view, PorterDuff.Mode mode) {
            view.setBackgroundTintMode(mode);
        }

        static void s(View view, float f10) {
            view.setElevation(f10);
        }

        static void t(View view, boolean z9) {
            view.setNestedScrollingEnabled(z9);
        }

        static void u(View view, l0 l0Var) {
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(s0.e.L, l0Var);
            }
            if (l0Var == null) {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(s0.e.S));
            } else {
                view.setOnApplyWindowInsetsListener(new a(view, l0Var));
            }
        }

        static void v(View view, String str) {
            view.setTransitionName(str);
        }

        static void w(View view, float f10) {
            view.setTranslationZ(f10);
        }

        static void x(View view, float f10) {
            view.setZ(f10);
        }

        static boolean y(View view, int i10) {
            return view.startNestedScroll(i10);
        }

        static void z(View view) {
            view.stopNestedScroll();
        }
    }

    /* loaded from: classes.dex */
    private static class i {
        public static g3 a(View view) {
            WindowInsets rootWindowInsets;
            rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            g3 u9 = g3.u(rootWindowInsets);
            u9.r(u9);
            u9.d(view.getRootView());
            return u9;
        }

        static int b(View view) {
            int scrollIndicators;
            scrollIndicators = view.getScrollIndicators();
            return scrollIndicators;
        }

        static void c(View view, int i10) {
            view.setScrollIndicators(i10);
        }

        static void d(View view, int i10, int i11) {
            view.setScrollIndicators(i10, i11);
        }
    }

    /* loaded from: classes.dex */
    static class j {
        static void a(View view, Collection<View> collection, int i10) {
            view.addKeyboardNavigationClusters(collection, i10);
        }

        public static AutofillId b(View view) {
            AutofillId autofillId;
            autofillId = view.getAutofillId();
            return autofillId;
        }

        static int c(View view) {
            int importantForAutofill;
            importantForAutofill = view.getImportantForAutofill();
            return importantForAutofill;
        }

        static int d(View view) {
            int nextClusterForwardId;
            nextClusterForwardId = view.getNextClusterForwardId();
            return nextClusterForwardId;
        }

        static boolean e(View view) {
            boolean hasExplicitFocusable;
            hasExplicitFocusable = view.hasExplicitFocusable();
            return hasExplicitFocusable;
        }

        static boolean f(View view) {
            boolean isFocusedByDefault;
            isFocusedByDefault = view.isFocusedByDefault();
            return isFocusedByDefault;
        }

        static boolean g(View view) {
            boolean isImportantForAutofill;
            isImportantForAutofill = view.isImportantForAutofill();
            return isImportantForAutofill;
        }

        static boolean h(View view) {
            boolean isKeyboardNavigationCluster;
            isKeyboardNavigationCluster = view.isKeyboardNavigationCluster();
            return isKeyboardNavigationCluster;
        }

        static View i(View view, View view2, int i10) {
            View keyboardNavigationClusterSearch;
            keyboardNavigationClusterSearch = view.keyboardNavigationClusterSearch(view2, i10);
            return keyboardNavigationClusterSearch;
        }

        static boolean j(View view) {
            boolean restoreDefaultFocus;
            restoreDefaultFocus = view.restoreDefaultFocus();
            return restoreDefaultFocus;
        }

        static void k(View view, String... strArr) {
            view.setAutofillHints(strArr);
        }

        static void l(View view, boolean z9) {
            view.setFocusedByDefault(z9);
        }

        static void m(View view, int i10) {
            view.setImportantForAutofill(i10);
        }

        static void n(View view, boolean z9) {
            view.setKeyboardNavigationCluster(z9);
        }

        static void o(View view, int i10) {
            view.setNextClusterForwardId(i10);
        }

        static void p(View view, CharSequence charSequence) {
            view.setTooltipText(charSequence);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class k {
        static void a(View view, final p pVar) {
            int i10 = s0.e.R;
            l0.g gVar = (l0.g) view.getTag(i10);
            if (gVar == null) {
                gVar = new l0.g();
                view.setTag(i10, gVar);
            }
            Objects.requireNonNull(pVar);
            View$OnUnhandledKeyEventListener view$OnUnhandledKeyEventListener = new View$OnUnhandledKeyEventListener() { // from class: androidx.core.view.z1
                public final boolean onUnhandledKeyEvent(View view2, KeyEvent keyEvent) {
                    return v0.p.this.onUnhandledKeyEvent(view2, keyEvent);
                }
            };
            gVar.put(pVar, view$OnUnhandledKeyEventListener);
            view.addOnUnhandledKeyEventListener(view$OnUnhandledKeyEventListener);
        }

        static CharSequence b(View view) {
            CharSequence accessibilityPaneTitle;
            accessibilityPaneTitle = view.getAccessibilityPaneTitle();
            return accessibilityPaneTitle;
        }

        static boolean c(View view) {
            boolean isAccessibilityHeading;
            isAccessibilityHeading = view.isAccessibilityHeading();
            return isAccessibilityHeading;
        }

        static boolean d(View view) {
            boolean isScreenReaderFocusable;
            isScreenReaderFocusable = view.isScreenReaderFocusable();
            return isScreenReaderFocusable;
        }

        static void e(View view, p pVar) {
            View$OnUnhandledKeyEventListener view$OnUnhandledKeyEventListener;
            l0.g gVar = (l0.g) view.getTag(s0.e.R);
            if (gVar == null || (view$OnUnhandledKeyEventListener = (View$OnUnhandledKeyEventListener) gVar.get(pVar)) == null) {
                return;
            }
            view.removeOnUnhandledKeyEventListener(view$OnUnhandledKeyEventListener);
        }

        static <T> T f(View view, int i10) {
            View requireViewById;
            requireViewById = view.requireViewById(i10);
            return (T) requireViewById;
        }

        static void g(View view, boolean z9) {
            view.setAccessibilityHeading(z9);
        }

        static void h(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        public static void i(View view, y0.a aVar) {
            view.setAutofillId(null);
        }

        static void j(View view, boolean z9) {
            view.setScreenReaderFocusable(z9);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class l {
        static View.AccessibilityDelegate a(View view) {
            View.AccessibilityDelegate accessibilityDelegate;
            accessibilityDelegate = view.getAccessibilityDelegate();
            return accessibilityDelegate;
        }

        static ContentCaptureSession b(View view) {
            ContentCaptureSession contentCaptureSession;
            contentCaptureSession = view.getContentCaptureSession();
            return contentCaptureSession;
        }

        static List<Rect> c(View view) {
            List<Rect> systemGestureExclusionRects;
            systemGestureExclusionRects = view.getSystemGestureExclusionRects();
            return systemGestureExclusionRects;
        }

        static void d(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i10, int i11) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i10, i11);
        }

        static void e(View view, z0.a aVar) {
            view.setContentCaptureSession(null);
        }

        static void f(View view, List<Rect> list) {
            view.setSystemGestureExclusionRects(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class m {
        static int a(View view) {
            int importantForContentCapture;
            importantForContentCapture = view.getImportantForContentCapture();
            return importantForContentCapture;
        }

        static CharSequence b(View view) {
            CharSequence stateDescription;
            stateDescription = view.getStateDescription();
            return stateDescription;
        }

        public static p3 c(View view) {
            WindowInsetsController windowInsetsController;
            windowInsetsController = view.getWindowInsetsController();
            if (windowInsetsController != null) {
                return p3.d(windowInsetsController);
            }
            return null;
        }

        static boolean d(View view) {
            boolean isImportantForContentCapture;
            isImportantForContentCapture = view.isImportantForContentCapture();
            return isImportantForContentCapture;
        }

        static void e(View view, int i10) {
            view.setImportantForContentCapture(i10);
        }

        static void f(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }
    }

    /* loaded from: classes.dex */
    private static final class n {
        public static String[] a(View view) {
            String[] receiveContentMimeTypes;
            receiveContentMimeTypes = view.getReceiveContentMimeTypes();
            return receiveContentMimeTypes;
        }

        public static androidx.core.view.c b(View view, androidx.core.view.c cVar) {
            ContentInfo performReceiveContent;
            ContentInfo f10 = cVar.f();
            performReceiveContent = view.performReceiveContent(f10);
            if (performReceiveContent == null) {
                return null;
            }
            return performReceiveContent == f10 ? cVar : androidx.core.view.c.g(performReceiveContent);
        }

        public static void c(View view, String[] strArr, m0 m0Var) {
            if (m0Var == null) {
                view.setOnReceiveContentListener(strArr, null);
            } else {
                view.setOnReceiveContentListener(strArr, new o(m0Var));
            }
        }
    }

    /* loaded from: classes.dex */
    private static final class o implements OnReceiveContentListener {

        /* renamed from: a  reason: collision with root package name */
        private final m0 f3697a;

        o(m0 m0Var) {
            this.f3697a = m0Var;
        }

        public ContentInfo onReceiveContent(View view, ContentInfo contentInfo) {
            androidx.core.view.c g10 = androidx.core.view.c.g(contentInfo);
            androidx.core.view.c a10 = this.f3697a.a(view, g10);
            if (a10 == null) {
                return null;
            }
            return a10 == g10 ? contentInfo : a10.f();
        }
    }

    /* loaded from: classes.dex */
    public interface p {
        boolean onUnhandledKeyEvent(View view, KeyEvent keyEvent);
    }

    /* loaded from: classes.dex */
    static class q {

        /* renamed from: d  reason: collision with root package name */
        private static final ArrayList<WeakReference<View>> f3698d = new ArrayList<>();

        /* renamed from: a  reason: collision with root package name */
        private WeakHashMap<View, Boolean> f3699a = null;

        /* renamed from: b  reason: collision with root package name */
        private SparseArray<WeakReference<View>> f3700b = null;

        /* renamed from: c  reason: collision with root package name */
        private WeakReference<KeyEvent> f3701c = null;

        q() {
        }

        static q a(View view) {
            int i10 = s0.e.Q;
            q qVar = (q) view.getTag(i10);
            if (qVar == null) {
                q qVar2 = new q();
                view.setTag(i10, qVar2);
                return qVar2;
            }
            return qVar;
        }

        private View c(View view, KeyEvent keyEvent) {
            WeakHashMap<View, Boolean> weakHashMap = this.f3699a;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View c10 = c(viewGroup.getChildAt(childCount), keyEvent);
                        if (c10 != null) {
                            return c10;
                        }
                    }
                }
                if (e(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }

        private SparseArray<WeakReference<View>> d() {
            if (this.f3700b == null) {
                this.f3700b = new SparseArray<>();
            }
            return this.f3700b;
        }

        private boolean e(View view, KeyEvent keyEvent) {
            ArrayList arrayList = (ArrayList) view.getTag(s0.e.R);
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    if (((p) arrayList.get(size)).onUnhandledKeyEvent(view, keyEvent)) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        }

        private void g() {
            WeakHashMap<View, Boolean> weakHashMap = this.f3699a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList<WeakReference<View>> arrayList = f3698d;
            if (arrayList.isEmpty()) {
                return;
            }
            synchronized (arrayList) {
                if (this.f3699a == null) {
                    this.f3699a = new WeakHashMap<>();
                }
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ArrayList<WeakReference<View>> arrayList2 = f3698d;
                    View view = arrayList2.get(size).get();
                    if (view == null) {
                        arrayList2.remove(size);
                    } else {
                        this.f3699a.put(view, Boolean.TRUE);
                        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                            this.f3699a.put((View) parent, Boolean.TRUE);
                        }
                    }
                }
            }
        }

        boolean b(View view, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0) {
                g();
            }
            View c10 = c(view, keyEvent);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (c10 != null && !KeyEvent.isModifierKey(keyCode)) {
                    d().put(keyCode, new WeakReference<>(c10));
                }
            }
            return c10 != null;
        }

        boolean f(KeyEvent keyEvent) {
            int indexOfKey;
            WeakReference<KeyEvent> weakReference = this.f3701c;
            if (weakReference == null || weakReference.get() != keyEvent) {
                this.f3701c = new WeakReference<>(keyEvent);
                WeakReference<View> weakReference2 = null;
                SparseArray<WeakReference<View>> d10 = d();
                if (keyEvent.getAction() == 1 && (indexOfKey = d10.indexOfKey(keyEvent.getKeyCode())) >= 0) {
                    weakReference2 = d10.valueAt(indexOfKey);
                    d10.removeAt(indexOfKey);
                }
                if (weakReference2 == null) {
                    weakReference2 = d10.get(keyEvent.getKeyCode());
                }
                if (weakReference2 != null) {
                    View view = weakReference2.get();
                    if (view != null && view.isAttachedToWindow()) {
                        e(view, keyEvent);
                    }
                    return true;
                }
                return false;
            }
            return false;
        }
    }

    @Deprecated
    public static boolean A(View view) {
        return view.getFitsSystemWindows();
    }

    @Deprecated
    public static void A0(View view, boolean z9) {
        view.setHasTransientState(z9);
    }

    @Deprecated
    public static int B(View view) {
        return view.getImportantForAccessibility();
    }

    @Deprecated
    public static void B0(View view, int i10) {
        view.setImportantForAccessibility(i10);
    }

    @SuppressLint({"InlinedApi"})
    public static int C(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return j.c(view);
        }
        return 0;
    }

    private static void C0(View view) {
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    @Deprecated
    public static int D(View view) {
        return view.getLayoutDirection();
    }

    public static void D0(View view, int i10) {
        if (Build.VERSION.SDK_INT >= 26) {
            j.m(view, i10);
        }
    }

    @Deprecated
    public static int E(View view) {
        return view.getMinimumHeight();
    }

    @Deprecated
    public static void E0(View view, int i10) {
        view.setLabelFor(i10);
    }

    @Deprecated
    public static int F(View view) {
        return view.getMinimumWidth();
    }

    public static void F0(View view, l0 l0Var) {
        h.u(view, l0Var);
    }

    public static String[] G(View view) {
        return Build.VERSION.SDK_INT >= 31 ? n.a(view) : (String[]) view.getTag(s0.e.N);
    }

    @Deprecated
    public static void G0(View view, int i10, int i11, int i12, int i13) {
        view.setPaddingRelative(i10, i11, i12, i13);
    }

    @Deprecated
    public static int H(View view) {
        return view.getPaddingEnd();
    }

    public static void H0(View view, boolean z9) {
        q0().f(view, Boolean.valueOf(z9));
    }

    @Deprecated
    public static int I(View view) {
        return view.getPaddingStart();
    }

    public static void I0(View view, int i10, int i11) {
        if (Build.VERSION.SDK_INT >= 23) {
            i.d(view, i10, i11);
        }
    }

    public static g3 J(View view) {
        return Build.VERSION.SDK_INT >= 23 ? i.a(view) : h.j(view);
    }

    public static void J0(View view, String str) {
        h.v(view, str);
    }

    public static CharSequence K(View view) {
        return L0().e(view);
    }

    public static void K0(View view, e3.b bVar) {
        e3.d(view, bVar);
    }

    public static String L(View view) {
        return h.k(view);
    }

    private static f<CharSequence> L0() {
        return new c(s0.e.P, CharSequence.class, 64, 30);
    }

    @Deprecated
    public static p3 M(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return m.c(view);
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                Window window = ((Activity) context).getWindow();
                if (window != null) {
                    return c3.a(window, view);
                }
                return null;
            }
        }
        return null;
    }

    public static void M0(View view) {
        h.z(view);
    }

    @Deprecated
    public static int N(View view) {
        return view.getWindowSystemUiVisibility();
    }

    private static void N0(View view) {
        float translationY = view.getTranslationY();
        view.setTranslationY(1.0f + translationY);
        view.setTranslationY(translationY);
    }

    public static float O(View view) {
        return h.m(view);
    }

    public static boolean P(View view) {
        return o(view) != null;
    }

    @Deprecated
    public static boolean Q(View view) {
        return view.hasOnClickListeners();
    }

    @Deprecated
    public static boolean R(View view) {
        return view.hasOverlappingRendering();
    }

    @Deprecated
    public static boolean S(View view) {
        return view.hasTransientState();
    }

    public static boolean T(View view) {
        Boolean e10 = b().e(view);
        return e10 != null && e10.booleanValue();
    }

    @Deprecated
    public static boolean U(View view) {
        return view.isAttachedToWindow();
    }

    @Deprecated
    public static boolean V(View view) {
        return view.isLaidOut();
    }

    public static boolean W(View view) {
        return h.p(view);
    }

    @Deprecated
    public static boolean X(View view) {
        return view.isPaddingRelative();
    }

    public static boolean Y(View view) {
        Boolean e10 = q0().e(view);
        return e10 != null && e10.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ androidx.core.view.c Z(androidx.core.view.c cVar) {
        return cVar;
    }

    static void a0(View view, int i10) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z9 = q(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z9) {
                AccessibilityEvent obtain = AccessibilityEvent.obtain();
                obtain.setEventType(z9 ? 32 : RecognitionOptions.PDF417);
                obtain.setContentChangeTypes(i10);
                if (z9) {
                    obtain.getText().add(q(view));
                    C0(view);
                }
                view.sendAccessibilityEventUnchecked(obtain);
            } else if (i10 == 32) {
                AccessibilityEvent obtain2 = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(obtain2);
                obtain2.setEventType(32);
                obtain2.setContentChangeTypes(i10);
                obtain2.setSource(view);
                view.onPopulateAccessibilityEvent(obtain2);
                obtain2.getText().add(q(view));
                accessibilityManager.sendAccessibilityEvent(obtain2);
            } else if (view.getParent() != null) {
                try {
                    view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i10);
                } catch (AbstractMethodError e10) {
                    Log.e("ViewCompat", view.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e10);
                }
            }
        }
    }

    private static f<Boolean> b() {
        return new d(s0.e.J, Boolean.class, 28);
    }

    public static void b0(View view, int i10) {
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetLeftAndRight(i10);
            return;
        }
        Rect y9 = y();
        boolean z9 = false;
        ViewParent parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            y9.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z9 = !y9.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
        f(view, i10);
        if (z9 && y9.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent).invalidate(y9);
        }
    }

    public static int c(View view, CharSequence charSequence, x0.t tVar) {
        int s9 = s(view, charSequence);
        if (s9 != -1) {
            d(view, new n.a(s9, charSequence, tVar));
        }
        return s9;
    }

    public static void c0(View view, int i10) {
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetTopAndBottom(i10);
            return;
        }
        Rect y9 = y();
        boolean z9 = false;
        ViewParent parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            y9.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z9 = !y9.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
        g(view, i10);
        if (z9 && y9.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent).invalidate(y9);
        }
    }

    private static void d(View view, n.a aVar) {
        l(view);
        m0(aVar.b(), view);
        r(view).add(aVar);
        a0(view, 0);
    }

    public static g3 d0(View view, g3 g3Var) {
        WindowInsets t9 = g3Var.t();
        if (t9 != null) {
            WindowInsets b10 = g.b(view, t9);
            if (!b10.equals(t9)) {
                return g3.v(b10, view);
            }
        }
        return g3Var;
    }

    @Deprecated
    public static y2 e(View view) {
        if (f3682a == null) {
            f3682a = new WeakHashMap<>();
        }
        y2 y2Var = f3682a.get(view);
        if (y2Var == null) {
            y2 y2Var2 = new y2(view);
            f3682a.put(view, y2Var2);
            return y2Var2;
        }
        return y2Var;
    }

    @Deprecated
    public static void e0(View view, x0.n nVar) {
        view.onInitializeAccessibilityNodeInfo(nVar.I0());
    }

    private static void f(View view, int i10) {
        view.offsetLeftAndRight(i10);
        if (view.getVisibility() == 0) {
            N0(view);
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                N0((View) parent);
            }
        }
    }

    private static f<CharSequence> f0() {
        return new b(s0.e.K, CharSequence.class, 8, 28);
    }

    private static void g(View view, int i10) {
        view.offsetTopAndBottom(i10);
        if (view.getVisibility() == 0) {
            N0(view);
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                N0((View) parent);
            }
        }
    }

    @Deprecated
    public static boolean g0(View view, int i10, Bundle bundle) {
        return view.performAccessibilityAction(i10, bundle);
    }

    public static g3 h(View view, g3 g3Var, Rect rect) {
        return h.b(view, g3Var, rect);
    }

    public static androidx.core.view.c h0(View view, androidx.core.view.c cVar) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + cVar + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return n.b(view, cVar);
        }
        m0 m0Var = (m0) view.getTag(s0.e.M);
        if (m0Var != null) {
            androidx.core.view.c a10 = m0Var.a(view, cVar);
            if (a10 == null) {
                return null;
            }
            return z(view).a(a10);
        }
        return z(view).a(cVar);
    }

    public static g3 i(View view, g3 g3Var) {
        WindowInsets t9 = g3Var.t();
        if (t9 != null) {
            WindowInsets a10 = g.a(view, t9);
            if (!a10.equals(t9)) {
                return g3.v(a10, view);
            }
        }
        return g3Var;
    }

    @Deprecated
    public static void i0(View view) {
        view.postInvalidateOnAnimation();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean j(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return q.a(view).b(view, keyEvent);
    }

    @Deprecated
    public static void j0(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean k(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return q.a(view).f(keyEvent);
    }

    @SuppressLint({"LambdaLast"})
    @Deprecated
    public static void k0(View view, Runnable runnable, long j10) {
        view.postOnAnimationDelayed(runnable, j10);
    }

    static void l(View view) {
        androidx.core.view.a n10 = n(view);
        if (n10 == null) {
            n10 = new androidx.core.view.a();
        }
        r0(view, n10);
    }

    public static void l0(View view, int i10) {
        m0(i10, view);
        a0(view, 0);
    }

    @Deprecated
    public static int m() {
        return View.generateViewId();
    }

    private static void m0(int i10, View view) {
        List<n.a> r9 = r(view);
        for (int i11 = 0; i11 < r9.size(); i11++) {
            if (r9.get(i11).b() == i10) {
                r9.remove(i11);
                return;
            }
        }
    }

    public static androidx.core.view.a n(View view) {
        View.AccessibilityDelegate o10 = o(view);
        if (o10 == null) {
            return null;
        }
        return o10 instanceof a.C0037a ? ((a.C0037a) o10).f3541a : new androidx.core.view.a(o10);
    }

    public static void n0(View view, n.a aVar, CharSequence charSequence, x0.t tVar) {
        if (tVar == null && charSequence == null) {
            l0(view, aVar.b());
        } else {
            d(view, aVar.a(charSequence, tVar));
        }
    }

    private static View.AccessibilityDelegate o(View view) {
        return Build.VERSION.SDK_INT >= 29 ? l.a(view) : p(view);
    }

    public static void o0(View view) {
        g.c(view);
    }

    private static View.AccessibilityDelegate p(View view) {
        if (f3684c) {
            return null;
        }
        if (f3683b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f3683b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f3684c = true;
                return null;
            }
        }
        try {
            Object obj = f3683b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f3684c = true;
            return null;
        }
    }

    public static void p0(View view, @SuppressLint({"ContextFirst"}) Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i10, int i11) {
        if (Build.VERSION.SDK_INT >= 29) {
            l.d(view, context, iArr, attributeSet, typedArray, i10, i11);
        }
    }

    public static CharSequence q(View view) {
        return f0().e(view);
    }

    private static f<Boolean> q0() {
        return new a(s0.e.O, Boolean.class, 28);
    }

    private static List<n.a> r(View view) {
        int i10 = s0.e.H;
        ArrayList arrayList = (ArrayList) view.getTag(i10);
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            view.setTag(i10, arrayList2);
            return arrayList2;
        }
        return arrayList;
    }

    public static void r0(View view, androidx.core.view.a aVar) {
        if (aVar == null && (o(view) instanceof a.C0037a)) {
            aVar = new androidx.core.view.a();
        }
        C0(view);
        view.setAccessibilityDelegate(aVar == null ? null : aVar.d());
    }

    private static int s(View view, CharSequence charSequence) {
        List<n.a> r9 = r(view);
        for (int i10 = 0; i10 < r9.size(); i10++) {
            if (TextUtils.equals(charSequence, r9.get(i10).c())) {
                return r9.get(i10).b();
            }
        }
        int i11 = 0;
        int i12 = -1;
        while (true) {
            int[] iArr = f3686e;
            if (i11 >= iArr.length || i12 != -1) {
                break;
            }
            int i13 = iArr[i11];
            boolean z9 = true;
            for (int i14 = 0; i14 < r9.size(); i14++) {
                z9 &= r9.get(i14).b() != i13;
            }
            if (z9) {
                i12 = i13;
            }
            i11++;
        }
        return i12;
    }

    public static void s0(View view, boolean z9) {
        b().f(view, Boolean.valueOf(z9));
    }

    public static ColorStateList t(View view) {
        return h.g(view);
    }

    @Deprecated
    public static void t0(View view, int i10) {
        view.setAccessibilityLiveRegion(i10);
    }

    public static PorterDuff.Mode u(View view) {
        return h.h(view);
    }

    public static void u0(View view, CharSequence charSequence) {
        f0().f(view, charSequence);
        if (charSequence != null) {
            f3688g.a(view);
        } else {
            f3688g.d(view);
        }
    }

    @Deprecated
    public static Rect v(View view) {
        return view.getClipBounds();
    }

    @Deprecated
    public static void v0(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    @Deprecated
    public static Display w(View view) {
        return view.getDisplay();
    }

    public static void w0(View view, ColorStateList colorStateList) {
        int i10 = Build.VERSION.SDK_INT;
        h.q(view, colorStateList);
        if (i10 == 21) {
            Drawable background = view.getBackground();
            boolean z9 = (h.g(view) == null && h.h(view) == null) ? false : true;
            if (background == null || !z9) {
                return;
            }
            if (background.isStateful()) {
                background.setState(view.getDrawableState());
            }
            view.setBackground(background);
        }
    }

    public static float x(View view) {
        return h.i(view);
    }

    public static void x0(View view, PorterDuff.Mode mode) {
        int i10 = Build.VERSION.SDK_INT;
        h.r(view, mode);
        if (i10 == 21) {
            Drawable background = view.getBackground();
            boolean z9 = (h.g(view) == null && h.h(view) == null) ? false : true;
            if (background == null || !z9) {
                return;
            }
            if (background.isStateful()) {
                background.setState(view.getDrawableState());
            }
            view.setBackground(background);
        }
    }

    private static Rect y() {
        if (f3685d == null) {
            f3685d = new ThreadLocal<>();
        }
        Rect rect = f3685d.get();
        if (rect == null) {
            rect = new Rect();
            f3685d.set(rect);
        }
        rect.setEmpty();
        return rect;
    }

    @Deprecated
    public static void y0(View view, Rect rect) {
        view.setClipBounds(rect);
    }

    private static n0 z(View view) {
        return view instanceof n0 ? (n0) view : f3687f;
    }

    public static void z0(View view, float f10) {
        h.s(view, f10);
    }
}
