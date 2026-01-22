package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
/* compiled from: PG */
/* renamed from: xp  reason: default package */
/* loaded from: classes.dex */
public final class xp {
    public static final xp a;
    public static final xp b;
    public static final xp c;
    public static final xp d;
    public static final xp e;
    public static final xp f;
    public static final xp g;
    public static final xp h;
    public static final xp i;
    public static final xp j;
    public final Object k;
    public final int l;
    public final Class m;
    public final yb n;

    static {
        new xp(1, (CharSequence) null);
        new xp(2, (CharSequence) null);
        new xp(4, (CharSequence) null);
        new xp(8, (CharSequence) null);
        a = new xp(16, (CharSequence) null);
        new xp(32, (CharSequence) null);
        new xp(64, (CharSequence) null);
        new xp(128, (CharSequence) null);
        new xp(256, xu.class);
        new xp(512, xu.class);
        new xp(1024, xv.class);
        new xp(2048, xv.class);
        b = new xp(4096, (CharSequence) null);
        c = new xp(8192, (CharSequence) null);
        new xp(16384, (CharSequence) null);
        new xp(32768, (CharSequence) null);
        new xp(65536, (CharSequence) null);
        new xp(131072, xz.class);
        d = new xp(262144, (CharSequence) null);
        e = new xp(524288, (CharSequence) null);
        f = new xp(1048576, (CharSequence) null);
        new xp(2097152, ya.class);
        new xp(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, 16908342, null, null, null);
        g = new xp(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, 16908343, null, null, xx.class);
        h = new xp(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, 16908344, null, null, null);
        new xp(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, 16908345, null, null, null);
        i = new xp(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, 16908346, null, null, null);
        new xp(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, 16908347, null, null, null);
        new xp(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP, 16908358, null, null, null);
        new xp(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN, 16908359, null, null, null);
        new xp(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT, 16908360, null, null, null);
        new xp(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT, 16908361, null, null, null);
        new xp(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, 16908348, null, null, null);
        new xp(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, 16908349, null, null, xy.class);
        new xp(AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW, 16908354, null, null, xw.class);
        new xp(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP, 16908356, null, null, null);
        new xp(AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP, 16908357, null, null, null);
        new xp(AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD, 16908362, null, null, null);
        new xp(AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER, 16908372, null, null, null);
        new xp(AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START, 16908373, null, null, null);
        new xp(AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP, 16908374, null, null, null);
        new xp(AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL, 16908375, null, null, null);
        new xp(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS, 16908376, null, null, null);
        j = new xp(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION, 16908382, null, null, null);
    }

    public xp(int i2, CharSequence charSequence) {
        this(null, i2, charSequence, null, null);
    }

    public final int a() {
        return ((AccessibilityNodeInfo.AccessibilityAction) this.k).getId();
    }

    public final CharSequence b() {
        return ((AccessibilityNodeInfo.AccessibilityAction) this.k).getLabel();
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof xp) || !this.k.equals(((xp) obj).k)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.k.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AccessibilityActionCompat: ");
        String f2 = xq.f(this.l);
        if (f2.equals("ACTION_UNKNOWN") && b() != null) {
            f2 = b().toString();
        }
        sb.append(f2);
        return sb.toString();
    }

    private xp(int i2, Class cls) {
        this(null, i2, null, null, cls);
    }

    public xp(Object obj, int i2, CharSequence charSequence, yb ybVar, Class cls) {
        this.l = i2;
        this.n = ybVar;
        this.k = obj == null ? new AccessibilityNodeInfo.AccessibilityAction(i2, charSequence) : obj;
        this.m = cls;
    }
}
