package defpackage;

import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.google.android.as.R;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
/* compiled from: PG */
/* renamed from: wt  reason: default package */
/* loaded from: classes.dex */
public final class wt {
    public static final /* synthetic */ int a = 0;
    private static WeakHashMap b;
    private static final int[] c = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
    private static final wk d = new wk();

    public static int a(View view, CharSequence charSequence, yb ybVar) {
        int i;
        boolean z;
        List k = k(view);
        int i2 = 0;
        while (true) {
            if (i2 < k.size()) {
                if (TextUtils.equals(charSequence, ((xp) k.get(i2)).b())) {
                    i = ((xp) k.get(i2)).a();
                    break;
                }
                i2++;
            } else {
                int i3 = -1;
                for (int i4 = 0; i4 < 32 && i3 == -1; i4++) {
                    i3 = c[i4];
                    boolean z2 = true;
                    for (int i5 = 0; i5 < k.size(); i5++) {
                        if (((xp) k.get(i5)).a() != i3) {
                            z = true;
                        } else {
                            z = false;
                        }
                        z2 &= z;
                    }
                    if (true != z2) {
                        i3 = -1;
                    }
                }
                i = i3;
            }
        }
        if (i != -1) {
            l(view, new xp(null, i, charSequence, ybVar, null));
        }
        return i;
    }

    public static vu b(View view) {
        View.AccessibilityDelegate a2 = wr.a(view);
        if (a2 == null) {
            return null;
        }
        if (a2 instanceof vt) {
            return ((vt) a2).a;
        }
        return new vu(a2);
    }

    public static xn c(View view, xn xnVar) {
        WindowInsets e = xnVar.e();
        if (e != null) {
            WindowInsets a2 = ws.a(view, e);
            if (!a2.equals(e)) {
                return xn.n(a2, view);
            }
        }
        return xnVar;
    }

    public static xn d(View view, xn xnVar) {
        WindowInsets e = xnVar.e();
        if (e != null) {
            WindowInsets h = wl.h(view, e);
            if (!h.equals(e)) {
                return xn.n(h, view);
            }
        }
        return xnVar;
    }

    public static void e(View view, int i) {
        m(i, view);
        i(view);
    }

    public static void f(View view, xp xpVar, CharSequence charSequence, yb ybVar) {
        if (ybVar == null && charSequence == null) {
            e(view, xpVar.a());
        } else {
            l(view, new xp(null, xpVar.l, charSequence, ybVar, xpVar.m));
        }
    }

    public static void g(View view, vu vuVar) {
        View.AccessibilityDelegate accessibilityDelegate;
        if (vuVar == null && (wr.a(view) instanceof vt)) {
            vuVar = new vu();
        }
        n(view);
        if (vuVar == null) {
            accessibilityDelegate = null;
        } else {
            accessibilityDelegate = vuVar.c;
        }
        view.setAccessibilityDelegate(accessibilityDelegate);
    }

    public static void h(View view, CharSequence charSequence) {
        wq.b(view, charSequence);
        if (charSequence != null) {
            wk wkVar = d;
            WeakHashMap weakHashMap = wkVar.a;
            boolean z = false;
            if (view.isShown() && view.getWindowVisibility() == 0) {
                z = true;
            }
            weakHashMap.put(view, Boolean.valueOf(z));
            view.addOnAttachStateChangeListener(wkVar);
            if (view.isAttachedToWindow()) {
                wkVar.a(view);
                return;
            }
            return;
        }
        wk wkVar2 = d;
        wkVar2.a.remove(view);
        view.removeOnAttachStateChangeListener(wkVar2);
        view.getViewTreeObserver().removeOnGlobalLayoutListener(wkVar2);
    }

    static void i(View view) {
        boolean z;
        int i;
        if (((AccessibilityManager) view.getContext().getSystemService("accessibility")).isEnabled()) {
            if (wq.a(view) != null && view.isShown() && view.getWindowVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (view.getAccessibilityLiveRegion() == 0 && !z) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, 0);
                        return;
                    } catch (AbstractMethodError e) {
                        Log.e("ViewCompat", String.valueOf(view.getParent().getClass().getSimpleName()).concat(" does not fully implement ViewParent"), e);
                        return;
                    }
                }
                return;
            }
            if (true != z) {
                i = 2048;
            } else {
                i = 32;
            }
            AccessibilityEvent obtain = AccessibilityEvent.obtain();
            obtain.setEventType(i);
            obtain.setContentChangeTypes(0);
            if (z) {
                obtain.getText().add(wq.a(view));
                n(view);
            }
            view.sendAccessibilityEventUnchecked(obtain);
        }
    }

    @Deprecated
    public static bdx j(View view) {
        if (b == null) {
            b = new WeakHashMap();
        }
        bdx bdxVar = (bdx) b.get(view);
        if (bdxVar == null) {
            bdx bdxVar2 = new bdx(view);
            b.put(view, bdxVar2);
            return bdxVar2;
        }
        return bdxVar;
    }

    private static List k(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            view.setTag(R.id.tag_accessibility_actions, arrayList2);
            return arrayList2;
        }
        return arrayList;
    }

    private static void l(View view, xp xpVar) {
        vu b2 = b(view);
        if (b2 == null) {
            b2 = new vu();
        }
        g(view, b2);
        m(xpVar.a(), view);
        k(view).add(xpVar);
        i(view);
    }

    private static void m(int i, View view) {
        List k = k(view);
        for (int i2 = 0; i2 < k.size(); i2++) {
            if (((xp) k.get(i2)).a() == i) {
                k.remove(i2);
                return;
            }
        }
    }

    private static void n(View view) {
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }
}
