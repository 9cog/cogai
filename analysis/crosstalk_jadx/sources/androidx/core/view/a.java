package androidx.core.view;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import x0.n;
/* loaded from: classes.dex */
public class a {

    /* renamed from: c  reason: collision with root package name */
    private static final View.AccessibilityDelegate f3538c = new View.AccessibilityDelegate();

    /* renamed from: a  reason: collision with root package name */
    private final View.AccessibilityDelegate f3539a;

    /* renamed from: b  reason: collision with root package name */
    private final View.AccessibilityDelegate f3540b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.core.view.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0037a extends View.AccessibilityDelegate {

        /* renamed from: a  reason: collision with root package name */
        final a f3541a;

        C0037a(a aVar) {
            this.f3541a = aVar;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.f3541a.a(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            x0.r b10 = this.f3541a.b(view);
            if (b10 != null) {
                return (AccessibilityNodeProvider) b10.e();
            }
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f3541a.f(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            x0.n J0 = x0.n.J0(accessibilityNodeInfo);
            J0.A0(v0.Y(view));
            J0.s0(v0.T(view));
            J0.x0(v0.q(view));
            J0.E0(v0.K(view));
            this.f3541a.g(view, J0);
            J0.e(accessibilityNodeInfo.getText(), view);
            List<n.a> c10 = a.c(view);
            for (int i10 = 0; i10 < c10.size(); i10++) {
                J0.b(c10.get(i10));
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f3541a.h(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.f3541a.i(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i10, Bundle bundle) {
            return this.f3541a.j(view, i10, bundle);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View view, int i10) {
            this.f3541a.l(view, i10);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.f3541a.m(view, accessibilityEvent);
        }
    }

    public a() {
        this(f3538c);
    }

    public a(View.AccessibilityDelegate accessibilityDelegate) {
        this.f3539a = accessibilityDelegate;
        this.f3540b = new C0037a(this);
    }

    static List<n.a> c(View view) {
        List<n.a> list = (List) view.getTag(s0.e.H);
        return list == null ? Collections.emptyList() : list;
    }

    private boolean e(ClickableSpan clickableSpan, View view) {
        if (clickableSpan != null) {
            ClickableSpan[] q10 = x0.n.q(view.createAccessibilityNodeInfo().getText());
            for (int i10 = 0; q10 != null && i10 < q10.length; i10++) {
                if (clickableSpan.equals(q10[i10])) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean k(int i10, View view) {
        WeakReference weakReference;
        SparseArray sparseArray = (SparseArray) view.getTag(s0.e.I);
        if (sparseArray == null || (weakReference = (WeakReference) sparseArray.get(i10)) == null) {
            return false;
        }
        ClickableSpan clickableSpan = (ClickableSpan) weakReference.get();
        if (e(clickableSpan, view)) {
            clickableSpan.onClick(view);
            return true;
        }
        return false;
    }

    public boolean a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f3539a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public x0.r b(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.f3539a.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new x0.r(accessibilityNodeProvider);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View.AccessibilityDelegate d() {
        return this.f3540b;
    }

    public void f(View view, AccessibilityEvent accessibilityEvent) {
        this.f3539a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void g(View view, x0.n nVar) {
        this.f3539a.onInitializeAccessibilityNodeInfo(view, nVar.I0());
    }

    public void h(View view, AccessibilityEvent accessibilityEvent) {
        this.f3539a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public boolean i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f3539a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    public boolean j(View view, int i10, Bundle bundle) {
        List<n.a> c10 = c(view);
        boolean z9 = false;
        int i11 = 0;
        while (true) {
            if (i11 >= c10.size()) {
                break;
            }
            n.a aVar = c10.get(i11);
            if (aVar.b() == i10) {
                z9 = aVar.d(view, bundle);
                break;
            }
            i11++;
        }
        if (!z9) {
            z9 = this.f3539a.performAccessibilityAction(view, i10, bundle);
        }
        return (z9 || i10 != s0.e.f15239a || bundle == null) ? z9 : k(bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1), view);
    }

    public void l(View view, int i10) {
        this.f3539a.sendAccessibilityEvent(view, i10);
    }

    public void m(View view, AccessibilityEvent accessibilityEvent) {
        this.f3539a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }
}
