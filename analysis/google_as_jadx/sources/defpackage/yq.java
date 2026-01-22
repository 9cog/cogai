package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: yq  reason: default package */
/* loaded from: classes.dex */
public abstract class yq extends vu {
    private static final Rect f = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
    public final AccessibilityManager a;
    public final View b;
    private yp k;
    private final Rect g = new Rect();
    private final Rect h = new Rect();
    private final Rect i = new Rect();
    private final int[] j = new int[2];
    int d = Integer.MIN_VALUE;
    int e = Integer.MIN_VALUE;

    public yq(View view) {
        if (view != null) {
            this.b = view;
            this.a = (AccessibilityManager) view.getContext().getSystemService("accessibility");
            view.setFocusable(true);
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("View may not be null");
    }

    @Override // defpackage.vu
    public final xt a(View view) {
        if (this.k == null) {
            this.k = new yp(this);
        }
        return this.k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final xq j(int i) {
        boolean z;
        if (i == -1) {
            xq xqVar = new xq(AccessibilityNodeInfo.obtain(this.b));
            View view = this.b;
            int i2 = wt.a;
            view.onInitializeAccessibilityNodeInfo(xqVar.a);
            ArrayList arrayList = new ArrayList();
            k(arrayList);
            if (xqVar.a.getChildCount() > 0 && arrayList.size() > 0) {
                throw new RuntimeException("Views cannot have both real and virtual children");
            }
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                xqVar.a.addChild(this.b, ((Integer) arrayList.get(i3)).intValue());
            }
            return xqVar;
        }
        xq b = xq.b();
        b.a.setEnabled(true);
        b.A();
        b.o("android.view.View");
        Rect rect = f;
        b.l(rect);
        b.m(rect);
        View view2 = this.b;
        b.b = -1;
        b.a.setParent(view2);
        n(i, b);
        if (b.e() == null && b.d() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        b.i(this.h);
        b.j(this.g);
        if (this.h.equals(rect) && this.g.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds or screen bounds in populateNodeForVirtualViewId()");
        }
        int actions = b.a.getActions();
        if ((actions & 64) == 0) {
            if ((actions & 128) == 0) {
                b.a.setPackageName(this.b.getContext().getPackageName());
                View view3 = this.b;
                b.c = i;
                b.a.setSource(view3, i);
                if (this.d == i) {
                    b.k(true);
                    b.g(128);
                } else {
                    b.k(false);
                    b.g(64);
                }
                if (this.e == i) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    b.g(2);
                } else if (b.x()) {
                    b.g(1);
                }
                b.a.setFocused(z);
                this.b.getLocationOnScreen(this.j);
                if (this.g.equals(rect)) {
                    Rect rect2 = this.h;
                    b.l(rect2);
                    Rect rect3 = new Rect();
                    rect3.set(rect2);
                    if (b.b != -1) {
                        xq b2 = xq.b();
                        Rect rect4 = new Rect();
                        for (int i4 = b.b; i4 != -1; i4 = b2.b) {
                            View view4 = this.b;
                            b2.b = -1;
                            b2.a.setParent(view4, -1);
                            b2.l(f);
                            n(0, b2);
                            b2.i(rect4);
                            rect3.offset(rect4.left, rect4.top);
                        }
                    }
                    this.b.getLocationOnScreen(this.j);
                    rect3.offset(this.j[0] - this.b.getScrollX(), this.j[1] - this.b.getScrollY());
                    b.m(rect3);
                    b.j(this.g);
                }
                if (this.b.getLocalVisibleRect(this.i)) {
                    this.i.offset(this.j[0] - this.b.getScrollX(), this.j[1] - this.b.getScrollY());
                    if (this.g.intersect(this.i)) {
                        b.m(this.g);
                        Rect rect5 = this.g;
                        if (rect5 != null && !rect5.isEmpty() && this.b.getWindowVisibility() == 0) {
                            ViewParent parent = this.b.getParent();
                            while (true) {
                                if (parent instanceof View) {
                                    View view5 = (View) parent;
                                    if (view5.getAlpha() <= 0.0f || view5.getVisibility() != 0) {
                                        break;
                                    }
                                    parent = view5.getParent();
                                } else if (parent != null) {
                                    b.a.setVisibleToUser(true);
                                }
                            }
                        }
                    }
                }
                return b;
            }
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
    }

    protected abstract void k(List list);

    protected void m(int i, AccessibilityEvent accessibilityEvent) {
        throw null;
    }

    protected abstract void n(int i, xq xqVar);

    public final boolean o(int i) {
        if (this.d == i) {
            this.d = Integer.MIN_VALUE;
            this.b.invalidate();
            r(i, 65536);
            return true;
        }
        return false;
    }

    public final boolean p(int i) {
        if (this.e != i) {
            return false;
        }
        this.e = Integer.MIN_VALUE;
        r(i, 8);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract boolean q(int i, int i2);

    public final void r(int i, int i2) {
        ViewParent parent;
        AccessibilityEvent obtain;
        if (i != Integer.MIN_VALUE && this.a.isEnabled() && (parent = this.b.getParent()) != null) {
            if (i != -1) {
                obtain = AccessibilityEvent.obtain(i2);
                xq j = j(i);
                obtain.getText().add(j.e());
                obtain.setContentDescription(j.d());
                obtain.setScrollable(j.z());
                obtain.setPassword(j.y());
                obtain.setEnabled(j.w());
                obtain.setChecked(j.v());
                m(i, obtain);
                if (obtain.getText().isEmpty() && obtain.getContentDescription() == null) {
                    throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
                }
                obtain.setClassName(j.c());
                obtain.setSource(this.b, i);
                obtain.setPackageName(this.b.getContext().getPackageName());
            } else {
                obtain = AccessibilityEvent.obtain(i2);
                this.b.onInitializeAccessibilityEvent(obtain);
            }
            parent.requestSendAccessibilityEvent(this.b, obtain);
        }
    }
}
