package x0;

import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.lang.ref.WeakReference;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import x0.t;
/* loaded from: classes.dex */
public class n {

    /* renamed from: d  reason: collision with root package name */
    private static int f16071d;

    /* renamed from: a  reason: collision with root package name */
    private final AccessibilityNodeInfo f16072a;

    /* renamed from: b  reason: collision with root package name */
    public int f16073b = -1;

    /* renamed from: c  reason: collision with root package name */
    private int f16074c = -1;

    /* loaded from: classes.dex */
    public static class a {
        public static final a A;
        public static final a B;
        public static final a C;
        public static final a D;
        public static final a E;
        public static final a F;
        public static final a G;
        public static final a H;
        public static final a I;
        public static final a J;
        public static final a K;
        public static final a L;
        public static final a M;
        public static final a N;
        public static final a O;
        public static final a P;
        public static final a Q;
        public static final a R;
        public static final a S;
        public static final a T;
        public static final a U;
        public static final a V;

        /* renamed from: e  reason: collision with root package name */
        public static final a f16075e = new a(1, null);

        /* renamed from: f  reason: collision with root package name */
        public static final a f16076f = new a(2, null);

        /* renamed from: g  reason: collision with root package name */
        public static final a f16077g = new a(4, null);

        /* renamed from: h  reason: collision with root package name */
        public static final a f16078h = new a(8, null);

        /* renamed from: i  reason: collision with root package name */
        public static final a f16079i = new a(16, null);

        /* renamed from: j  reason: collision with root package name */
        public static final a f16080j = new a(32, null);

        /* renamed from: k  reason: collision with root package name */
        public static final a f16081k = new a(64, null);

        /* renamed from: l  reason: collision with root package name */
        public static final a f16082l = new a(RecognitionOptions.ITF, null);

        /* renamed from: m  reason: collision with root package name */
        public static final a f16083m = new a((int) RecognitionOptions.QR_CODE, (CharSequence) null, t.b.class);

        /* renamed from: n  reason: collision with root package name */
        public static final a f16084n = new a((int) RecognitionOptions.UPC_A, (CharSequence) null, t.b.class);

        /* renamed from: o  reason: collision with root package name */
        public static final a f16085o = new a((int) RecognitionOptions.UPC_E, (CharSequence) null, t.c.class);

        /* renamed from: p  reason: collision with root package name */
        public static final a f16086p = new a((int) RecognitionOptions.PDF417, (CharSequence) null, t.c.class);

        /* renamed from: q  reason: collision with root package name */
        public static final a f16087q = new a(RecognitionOptions.AZTEC, null);

        /* renamed from: r  reason: collision with root package name */
        public static final a f16088r = new a(8192, null);

        /* renamed from: s  reason: collision with root package name */
        public static final a f16089s = new a(16384, null);

        /* renamed from: t  reason: collision with root package name */
        public static final a f16090t = new a(RecognitionOptions.TEZ_CODE, null);

        /* renamed from: u  reason: collision with root package name */
        public static final a f16091u = new a(65536, null);

        /* renamed from: v  reason: collision with root package name */
        public static final a f16092v = new a(131072, (CharSequence) null, t.g.class);

        /* renamed from: w  reason: collision with root package name */
        public static final a f16093w = new a(262144, null);

        /* renamed from: x  reason: collision with root package name */
        public static final a f16094x = new a(524288, null);

        /* renamed from: y  reason: collision with root package name */
        public static final a f16095y = new a(1048576, null);

        /* renamed from: z  reason: collision with root package name */
        public static final a f16096z = new a(2097152, (CharSequence) null, t.h.class);

        /* renamed from: a  reason: collision with root package name */
        final Object f16097a;

        /* renamed from: b  reason: collision with root package name */
        private final int f16098b;

        /* renamed from: c  reason: collision with root package name */
        private final Class<? extends t.a> f16099c;

        /* renamed from: d  reason: collision with root package name */
        protected final t f16100d;

        static {
            int i10 = Build.VERSION.SDK_INT;
            A = new a(i10 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN : null, 16908342, null, null, null);
            B = new a(i10 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION : null, 16908343, null, null, t.e.class);
            C = new a(i10 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP : null, 16908344, null, null, null);
            D = new a(i10 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT : null, 16908345, null, null, null);
            E = new a(i10 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN : null, 16908346, null, null, null);
            F = new a(i10 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT : null, 16908347, null, null, null);
            G = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, 16908358, null, null, null);
            H = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, 16908359, null, null, null);
            I = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, 16908360, null, null, null);
            J = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, 16908361, null, null, null);
            K = new a(i10 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK : null, 16908348, null, null, null);
            L = new a(i10 >= 24 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS : null, 16908349, null, null, t.f.class);
            M = new a(i10 >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, 16908354, null, null, t.d.class);
            N = new a(i10 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, 16908356, null, null, null);
            O = new a(i10 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, 16908357, null, null, null);
            P = new a(i10 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, 16908362, null, null, null);
            Q = new a(i10 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, 16908372, null, null, null);
            R = new a(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, 16908373, null, null, null);
            S = new a(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, 16908374, null, null, null);
            T = new a(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, 16908375, null, null, null);
            U = new a(i10 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, 16908376, null, null, null);
            V = new a(i10 >= 34 ? d.a() : null, 16908382, null, null, null);
        }

        public a(int i10, CharSequence charSequence) {
            this(null, i10, charSequence, null, null);
        }

        private a(int i10, CharSequence charSequence, Class<? extends t.a> cls) {
            this(null, i10, charSequence, null, cls);
        }

        public a(int i10, CharSequence charSequence, t tVar) {
            this(null, i10, charSequence, tVar, null);
        }

        a(Object obj) {
            this(obj, 0, null, null, null);
        }

        a(Object obj, int i10, CharSequence charSequence, t tVar, Class<? extends t.a> cls) {
            this.f16098b = i10;
            this.f16100d = tVar;
            this.f16097a = obj == null ? new AccessibilityNodeInfo.AccessibilityAction(i10, charSequence) : obj;
            this.f16099c = cls;
        }

        public a a(CharSequence charSequence, t tVar) {
            return new a(null, this.f16098b, charSequence, tVar, this.f16099c);
        }

        public int b() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f16097a).getId();
        }

        public CharSequence c() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f16097a).getLabel();
        }

        public boolean d(View view, Bundle bundle) {
            t.a newInstance;
            if (this.f16100d != null) {
                t.a aVar = null;
                Class<? extends t.a> cls = this.f16099c;
                if (cls != null) {
                    try {
                        newInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    } catch (Exception e10) {
                        e = e10;
                    }
                    try {
                        newInstance.a(bundle);
                        aVar = newInstance;
                    } catch (Exception e11) {
                        e = e11;
                        aVar = newInstance;
                        Class<? extends t.a> cls2 = this.f16099c;
                        String name = cls2 == null ? "null" : cls2.getName();
                        Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: " + name, e);
                        return this.f16100d.a(view, aVar);
                    }
                }
                return this.f16100d.a(view, aVar);
            }
            return false;
        }

        public boolean equals(Object obj) {
            if (obj != null && (obj instanceof a)) {
                Object obj2 = this.f16097a;
                Object obj3 = ((a) obj).f16097a;
                return obj2 == null ? obj3 == null : obj2.equals(obj3);
            }
            return false;
        }

        public int hashCode() {
            Object obj = this.f16097a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("AccessibilityActionCompat: ");
            String i10 = n.i(this.f16098b);
            if (i10.equals("ACTION_UNKNOWN") && c() != null) {
                i10 = c().toString();
            }
            sb.append(i10);
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b {
        public static Object a(int i10, float f10, float f11, float f12) {
            return new AccessibilityNodeInfo.RangeInfo(i10, f10, f11, f12);
        }

        public static CharSequence b(AccessibilityNodeInfo accessibilityNodeInfo) {
            CharSequence stateDescription;
            stateDescription = accessibilityNodeInfo.getStateDescription();
            return stateDescription;
        }

        public static void c(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
            accessibilityNodeInfo.setStateDescription(charSequence);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c {
        public static f a(boolean z9, int i10, int i11, int i12, int i13, boolean z10, String str, String str2) {
            return new f(new AccessibilityNodeInfo.CollectionItemInfo.Builder().setHeading(z9).setColumnIndex(i10).setRowIndex(i11).setColumnSpan(i12).setRowSpan(i13).setSelected(z10).setRowTitle(str).setColumnTitle(str2).build());
        }

        public static n b(AccessibilityNodeInfo accessibilityNodeInfo, int i10, int i11) {
            return n.K0(accessibilityNodeInfo.getChild(i10, i11));
        }

        public static String c(Object obj) {
            return ((AccessibilityNodeInfo.CollectionItemInfo) obj).getColumnTitle();
        }

        public static String d(Object obj) {
            return ((AccessibilityNodeInfo.CollectionItemInfo) obj).getRowTitle();
        }

        public static AccessibilityNodeInfo.ExtraRenderingInfo e(AccessibilityNodeInfo accessibilityNodeInfo) {
            AccessibilityNodeInfo.ExtraRenderingInfo extraRenderingInfo;
            extraRenderingInfo = accessibilityNodeInfo.getExtraRenderingInfo();
            return extraRenderingInfo;
        }

        public static n f(AccessibilityNodeInfo accessibilityNodeInfo, int i10) {
            return n.K0(accessibilityNodeInfo.getParent(i10));
        }

        public static String g(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getUniqueId();
        }

        public static boolean h(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isTextSelectable();
        }

        public static void i(AccessibilityNodeInfo accessibilityNodeInfo, boolean z9) {
            accessibilityNodeInfo.setTextSelectable(z9);
        }

        public static void j(AccessibilityNodeInfo accessibilityNodeInfo, String str) {
            accessibilityNodeInfo.setUniqueId(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class d {
        public static AccessibilityNodeInfo.AccessibilityAction a() {
            return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
        }

        public static void b(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
            accessibilityNodeInfo.getBoundsInWindow(rect);
        }

        public static CharSequence c(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getContainerTitle();
        }

        public static long d(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getMinDurationBetweenContentChanges().toMillis();
        }

        public static boolean e(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.hasRequestInitialAccessibilityFocus();
        }

        public static boolean f(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isAccessibilityDataSensitive();
        }

        public static void g(AccessibilityNodeInfo accessibilityNodeInfo, boolean z9) {
            accessibilityNodeInfo.setAccessibilityDataSensitive(z9);
        }

        public static void h(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
            accessibilityNodeInfo.setBoundsInWindow(rect);
        }

        public static void i(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
            accessibilityNodeInfo.setContainerTitle(charSequence);
        }

        public static void j(AccessibilityNodeInfo accessibilityNodeInfo, long j10) {
            accessibilityNodeInfo.setMinDurationBetweenContentChanges(Duration.ofMillis(j10));
        }

        public static void k(AccessibilityNodeInfo accessibilityNodeInfo, View view, boolean z9) {
            accessibilityNodeInfo.setQueryFromAppProcessEnabled(view, z9);
        }

        public static void l(AccessibilityNodeInfo accessibilityNodeInfo, boolean z9) {
            accessibilityNodeInfo.setRequestInitialAccessibilityFocus(z9);
        }
    }

    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        final Object f16101a;

        e(Object obj) {
            this.f16101a = obj;
        }

        public static e a(int i10, int i11, boolean z9, int i12) {
            return new e(AccessibilityNodeInfo.CollectionInfo.obtain(i10, i11, z9, i12));
        }
    }

    /* loaded from: classes.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        final Object f16102a;

        f(Object obj) {
            this.f16102a = obj;
        }

        public static f a(int i10, int i11, int i12, int i13, boolean z9, boolean z10) {
            return new f(AccessibilityNodeInfo.CollectionItemInfo.obtain(i10, i11, i12, i13, z9, z10));
        }
    }

    private n(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f16072a = accessibilityNodeInfo;
    }

    @Deprecated
    public n(Object obj) {
        this.f16072a = (AccessibilityNodeInfo) obj;
    }

    private boolean E() {
        return !g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    private int F(ClickableSpan clickableSpan, SparseArray<WeakReference<ClickableSpan>> sparseArray) {
        if (sparseArray != null) {
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                if (clickableSpan.equals(sparseArray.valueAt(i10).get())) {
                    return sparseArray.keyAt(i10);
                }
            }
        }
        int i11 = f16071d;
        f16071d = i11 + 1;
        return i11;
    }

    public static n J0(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new n(accessibilityNodeInfo);
    }

    static n K0(Object obj) {
        if (obj != null) {
            return new n(obj);
        }
        return null;
    }

    public static n X() {
        return J0(AccessibilityNodeInfo.obtain());
    }

    public static n Y(View view) {
        return J0(AccessibilityNodeInfo.obtain(view));
    }

    public static n Z(n nVar) {
        return J0(AccessibilityNodeInfo.obtain(nVar.f16072a));
    }

    private void c0(View view) {
        SparseArray<WeakReference<ClickableSpan>> y9 = y(view);
        if (y9 != null) {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < y9.size(); i10++) {
                if (y9.valueAt(i10).get() == null) {
                    arrayList.add(Integer.valueOf(i10));
                }
            }
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                y9.remove(((Integer) arrayList.get(i11)).intValue());
            }
        }
    }

    private void d(ClickableSpan clickableSpan, Spanned spanned, int i10) {
        g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
        g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan)));
        g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan)));
        g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(i10));
    }

    private void e0(int i10, boolean z9) {
        Bundle u9 = u();
        if (u9 != null) {
            int i11 = u9.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~i10);
            if (!z9) {
                i10 = 0;
            }
            u9.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i10 | i11);
        }
    }

    private void f() {
        this.f16072a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        this.f16072a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        this.f16072a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        this.f16072a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
    }

    private List<Integer> g(String str) {
        ArrayList<Integer> integerArrayList = this.f16072a.getExtras().getIntegerArrayList(str);
        if (integerArrayList == null) {
            ArrayList<Integer> arrayList = new ArrayList<>();
            this.f16072a.getExtras().putIntegerArrayList(str, arrayList);
            return arrayList;
        }
        return integerArrayList;
    }

    static String i(int i10) {
        if (i10 != 1) {
            if (i10 != 2) {
                switch (i10) {
                    case 4:
                        return "ACTION_SELECT";
                    case 8:
                        return "ACTION_CLEAR_SELECTION";
                    case 16:
                        return "ACTION_CLICK";
                    case 32:
                        return "ACTION_LONG_CLICK";
                    case 64:
                        return "ACTION_ACCESSIBILITY_FOCUS";
                    case RecognitionOptions.ITF /* 128 */:
                        return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
                    case RecognitionOptions.QR_CODE /* 256 */:
                        return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
                    case RecognitionOptions.UPC_A /* 512 */:
                        return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
                    case RecognitionOptions.UPC_E /* 1024 */:
                        return "ACTION_NEXT_HTML_ELEMENT";
                    case RecognitionOptions.PDF417 /* 2048 */:
                        return "ACTION_PREVIOUS_HTML_ELEMENT";
                    case RecognitionOptions.AZTEC /* 4096 */:
                        return "ACTION_SCROLL_FORWARD";
                    case 8192:
                        return "ACTION_SCROLL_BACKWARD";
                    case 16384:
                        return "ACTION_COPY";
                    case RecognitionOptions.TEZ_CODE /* 32768 */:
                        return "ACTION_PASTE";
                    case 65536:
                        return "ACTION_CUT";
                    case 131072:
                        return "ACTION_SET_SELECTION";
                    case 262144:
                        return "ACTION_EXPAND";
                    case 524288:
                        return "ACTION_COLLAPSE";
                    case 2097152:
                        return "ACTION_SET_TEXT";
                    case 16908354:
                        return "ACTION_MOVE_WINDOW";
                    case 16908382:
                        return "ACTION_SCROLL_IN_DIRECTION";
                    default:
                        switch (i10) {
                            case 16908342:
                                return "ACTION_SHOW_ON_SCREEN";
                            case 16908343:
                                return "ACTION_SCROLL_TO_POSITION";
                            case 16908344:
                                return "ACTION_SCROLL_UP";
                            case 16908345:
                                return "ACTION_SCROLL_LEFT";
                            case 16908346:
                                return "ACTION_SCROLL_DOWN";
                            case 16908347:
                                return "ACTION_SCROLL_RIGHT";
                            case 16908348:
                                return "ACTION_CONTEXT_CLICK";
                            case 16908349:
                                return "ACTION_SET_PROGRESS";
                            default:
                                switch (i10) {
                                    case 16908356:
                                        return "ACTION_SHOW_TOOLTIP";
                                    case 16908357:
                                        return "ACTION_HIDE_TOOLTIP";
                                    case 16908358:
                                        return "ACTION_PAGE_UP";
                                    case 16908359:
                                        return "ACTION_PAGE_DOWN";
                                    case 16908360:
                                        return "ACTION_PAGE_LEFT";
                                    case 16908361:
                                        return "ACTION_PAGE_RIGHT";
                                    case 16908362:
                                        return "ACTION_PRESS_AND_HOLD";
                                    default:
                                        switch (i10) {
                                            case 16908372:
                                                return "ACTION_IME_ENTER";
                                            case 16908373:
                                                return "ACTION_DRAG_START";
                                            case 16908374:
                                                return "ACTION_DRAG_DROP";
                                            case 16908375:
                                                return "ACTION_DRAG_CANCEL";
                                            default:
                                                return "ACTION_UNKNOWN";
                                        }
                                }
                        }
                }
            }
            return "ACTION_CLEAR_FOCUS";
        }
        return "ACTION_FOCUS";
    }

    private boolean k(int i10) {
        Bundle u9 = u();
        return u9 != null && (u9.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i10) == i10;
    }

    public static ClickableSpan[] q(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    private SparseArray<WeakReference<ClickableSpan>> w(View view) {
        SparseArray<WeakReference<ClickableSpan>> y9 = y(view);
        if (y9 == null) {
            SparseArray<WeakReference<ClickableSpan>> sparseArray = new SparseArray<>();
            view.setTag(s0.e.I, sparseArray);
            return sparseArray;
        }
        return y9;
    }

    private SparseArray<WeakReference<ClickableSpan>> y(View view) {
        return (SparseArray) view.getTag(s0.e.I);
    }

    public CharSequence A() {
        if (E()) {
            List<Integer> g10 = g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
            List<Integer> g11 = g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
            List<Integer> g12 = g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
            List<Integer> g13 = g("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
            SpannableString spannableString = new SpannableString(TextUtils.substring(this.f16072a.getText(), 0, this.f16072a.getText().length()));
            for (int i10 = 0; i10 < g10.size(); i10++) {
                spannableString.setSpan(new x0.a(g13.get(i10).intValue(), this, u().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), g10.get(i10).intValue(), g11.get(i10).intValue(), g12.get(i10).intValue());
            }
            return spannableString;
        }
        return this.f16072a.getText();
    }

    public void A0(boolean z9) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f16072a.setScreenReaderFocusable(z9);
        } else {
            e0(1, z9);
        }
    }

    public CharSequence B() {
        CharSequence tooltipText;
        if (Build.VERSION.SDK_INT >= 28) {
            tooltipText = this.f16072a.getTooltipText();
            return tooltipText;
        }
        return this.f16072a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY");
    }

    public void B0(boolean z9) {
        this.f16072a.setScrollable(z9);
    }

    public String C() {
        return Build.VERSION.SDK_INT >= 33 ? c.g(this.f16072a) : this.f16072a.getExtras().getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY");
    }

    public void C0(boolean z9) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f16072a.setShowingHintText(z9);
        } else {
            e0(4, z9);
        }
    }

    public String D() {
        return this.f16072a.getViewIdResourceName();
    }

    public void D0(View view, int i10) {
        this.f16074c = i10;
        this.f16072a.setSource(view, i10);
    }

    public void E0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 30) {
            b.c(this.f16072a, charSequence);
        } else {
            this.f16072a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    public void F0(CharSequence charSequence) {
        this.f16072a.setText(charSequence);
    }

    public boolean G() {
        return Build.VERSION.SDK_INT >= 34 ? d.f(this.f16072a) : k(64);
    }

    public void G0(View view) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.f16072a.setTraversalAfter(view);
        }
    }

    public boolean H() {
        return this.f16072a.isCheckable();
    }

    public void H0(boolean z9) {
        this.f16072a.setVisibleToUser(z9);
    }

    public boolean I() {
        return this.f16072a.isChecked();
    }

    public AccessibilityNodeInfo I0() {
        return this.f16072a;
    }

    public boolean J() {
        return this.f16072a.isClickable();
    }

    public boolean K() {
        boolean isContextClickable;
        if (Build.VERSION.SDK_INT >= 23) {
            isContextClickable = this.f16072a.isContextClickable();
            return isContextClickable;
        }
        return false;
    }

    public boolean L() {
        return this.f16072a.isEnabled();
    }

    public boolean M() {
        return this.f16072a.isFocusable();
    }

    public boolean N() {
        return this.f16072a.isFocused();
    }

    public boolean O() {
        return k(67108864);
    }

    public boolean P() {
        boolean isImportantForAccessibility;
        if (Build.VERSION.SDK_INT >= 24) {
            isImportantForAccessibility = this.f16072a.isImportantForAccessibility();
            return isImportantForAccessibility;
        }
        return true;
    }

    public boolean Q() {
        return this.f16072a.isLongClickable();
    }

    public boolean R() {
        return this.f16072a.isPassword();
    }

    public boolean S() {
        return this.f16072a.isScrollable();
    }

    public boolean T() {
        return this.f16072a.isSelected();
    }

    public boolean U() {
        boolean isShowingHintText;
        if (Build.VERSION.SDK_INT >= 26) {
            isShowingHintText = this.f16072a.isShowingHintText();
            return isShowingHintText;
        }
        return k(4);
    }

    public boolean V() {
        return Build.VERSION.SDK_INT >= 33 ? c.h(this.f16072a) : k(8388608);
    }

    public boolean W() {
        return this.f16072a.isVisibleToUser();
    }

    public void a(int i10) {
        this.f16072a.addAction(i10);
    }

    public boolean a0(int i10, Bundle bundle) {
        return this.f16072a.performAction(i10, bundle);
    }

    public void b(a aVar) {
        this.f16072a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f16097a);
    }

    @Deprecated
    public void b0() {
    }

    public void c(View view, int i10) {
        this.f16072a.addChild(view, i10);
    }

    public void d0(boolean z9) {
        this.f16072a.setAccessibilityFocused(z9);
    }

    public void e(CharSequence charSequence, View view) {
        if (Build.VERSION.SDK_INT < 26) {
            f();
            c0(view);
            ClickableSpan[] q10 = q(charSequence);
            if (q10 == null || q10.length <= 0) {
                return;
            }
            u().putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", s0.e.f15239a);
            SparseArray<WeakReference<ClickableSpan>> w9 = w(view);
            for (int i10 = 0; i10 < q10.length; i10++) {
                int F = F(q10[i10], w9);
                w9.put(F, new WeakReference<>(q10[i10]));
                d(q10[i10], (Spanned) charSequence, F);
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof n)) {
            n nVar = (n) obj;
            AccessibilityNodeInfo accessibilityNodeInfo = this.f16072a;
            if (accessibilityNodeInfo == null) {
                if (nVar.f16072a != null) {
                    return false;
                }
            } else if (!accessibilityNodeInfo.equals(nVar.f16072a)) {
                return false;
            }
            return this.f16074c == nVar.f16074c && this.f16073b == nVar.f16073b;
        }
        return false;
    }

    @Deprecated
    public void f0(Rect rect) {
        this.f16072a.setBoundsInParent(rect);
    }

    public void g0(Rect rect) {
        this.f16072a.setBoundsInScreen(rect);
    }

    public List<a> h() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.f16072a.getActionList();
        if (actionList != null) {
            ArrayList arrayList = new ArrayList();
            int size = actionList.size();
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.add(new a(actionList.get(i10)));
            }
            return arrayList;
        }
        return Collections.emptyList();
    }

    public void h0(boolean z9) {
        this.f16072a.setCheckable(z9);
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f16072a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public void i0(boolean z9) {
        this.f16072a.setChecked(z9);
    }

    @Deprecated
    public int j() {
        return this.f16072a.getActions();
    }

    public void j0(CharSequence charSequence) {
        this.f16072a.setClassName(charSequence);
    }

    public void k0(boolean z9) {
        this.f16072a.setClickable(z9);
    }

    @Deprecated
    public void l(Rect rect) {
        this.f16072a.getBoundsInParent(rect);
    }

    public void l0(Object obj) {
        this.f16072a.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((e) obj).f16101a);
    }

    public void m(Rect rect) {
        this.f16072a.getBoundsInScreen(rect);
    }

    public void m0(Object obj) {
        this.f16072a.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((f) obj).f16102a);
    }

    public void n(Rect rect) {
        if (Build.VERSION.SDK_INT >= 34) {
            d.b(this.f16072a, rect);
            return;
        }
        Rect rect2 = (Rect) this.f16072a.getExtras().getParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY");
        if (rect2 != null) {
            rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
    }

    public void n0(CharSequence charSequence) {
        this.f16072a.setContentDescription(charSequence);
    }

    public int o() {
        return this.f16072a.getChildCount();
    }

    public void o0(boolean z9) {
        this.f16072a.setEnabled(z9);
    }

    public CharSequence p() {
        return this.f16072a.getClassName();
    }

    public void p0(CharSequence charSequence) {
        this.f16072a.setError(charSequence);
    }

    public void q0(boolean z9) {
        this.f16072a.setFocusable(z9);
    }

    public CharSequence r() {
        return Build.VERSION.SDK_INT >= 34 ? d.c(this.f16072a) : this.f16072a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY");
    }

    public void r0(boolean z9) {
        this.f16072a.setFocused(z9);
    }

    public CharSequence s() {
        return this.f16072a.getContentDescription();
    }

    public void s0(boolean z9) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f16072a.setHeading(z9);
        } else {
            e0(2, z9);
        }
    }

    public CharSequence t() {
        return this.f16072a.getError();
    }

    public void t0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f16072a.setHintText(charSequence);
        } else {
            this.f16072a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY", charSequence);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        l(rect);
        sb.append("; boundsInParent: " + rect);
        m(rect);
        sb.append("; boundsInScreen: " + rect);
        n(rect);
        sb.append("; boundsInWindow: " + rect);
        sb.append("; packageName: ");
        sb.append(x());
        sb.append("; className: ");
        sb.append(p());
        sb.append("; text: ");
        sb.append(A());
        sb.append("; error: ");
        sb.append(t());
        sb.append("; maxTextLength: ");
        sb.append(v());
        sb.append("; stateDescription: ");
        sb.append(z());
        sb.append("; contentDescription: ");
        sb.append(s());
        sb.append("; tooltipText: ");
        sb.append(B());
        sb.append("; viewIdResName: ");
        sb.append(D());
        sb.append("; uniqueId: ");
        sb.append(C());
        sb.append("; checkable: ");
        sb.append(H());
        sb.append("; checked: ");
        sb.append(I());
        sb.append("; focusable: ");
        sb.append(M());
        sb.append("; focused: ");
        sb.append(N());
        sb.append("; selected: ");
        sb.append(T());
        sb.append("; clickable: ");
        sb.append(J());
        sb.append("; longClickable: ");
        sb.append(Q());
        sb.append("; contextClickable: ");
        sb.append(K());
        sb.append("; enabled: ");
        sb.append(L());
        sb.append("; password: ");
        sb.append(R());
        sb.append("; scrollable: " + S());
        sb.append("; containerTitle: ");
        sb.append(r());
        sb.append("; granularScrollingSupported: ");
        sb.append(O());
        sb.append("; importantForAccessibility: ");
        sb.append(P());
        sb.append("; visible: ");
        sb.append(W());
        sb.append("; isTextSelectable: ");
        sb.append(V());
        sb.append("; accessibilityDataSensitive: ");
        sb.append(G());
        sb.append("; [");
        List<a> h10 = h();
        for (int i10 = 0; i10 < h10.size(); i10++) {
            a aVar = h10.get(i10);
            String i11 = i(aVar.b());
            if (i11.equals("ACTION_UNKNOWN") && aVar.c() != null) {
                i11 = aVar.c().toString();
            }
            sb.append(i11);
            if (i10 != h10.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public Bundle u() {
        return this.f16072a.getExtras();
    }

    public void u0(View view) {
        this.f16072a.setLabelFor(view);
    }

    public int v() {
        return this.f16072a.getMaxTextLength();
    }

    public void v0(int i10) {
        this.f16072a.setMaxTextLength(i10);
    }

    public void w0(CharSequence charSequence) {
        this.f16072a.setPackageName(charSequence);
    }

    public CharSequence x() {
        return this.f16072a.getPackageName();
    }

    public void x0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f16072a.setPaneTitle(charSequence);
        } else {
            this.f16072a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
        }
    }

    public void y0(View view) {
        this.f16073b = -1;
        this.f16072a.setParent(view);
    }

    public CharSequence z() {
        return Build.VERSION.SDK_INT >= 30 ? b.b(this.f16072a) : this.f16072a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY");
    }

    public void z0(View view, int i10) {
        this.f16073b = i10;
        this.f16072a.setParent(view, i10);
    }
}
