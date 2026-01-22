package x0;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class r {

    /* renamed from: a  reason: collision with root package name */
    private final Object f16103a;

    /* loaded from: classes.dex */
    static class a extends AccessibilityNodeProvider {

        /* renamed from: a  reason: collision with root package name */
        final r f16104a;

        a(r rVar) {
            this.f16104a = rVar;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i10) {
            n b10 = this.f16104a.b(i10);
            if (b10 == null) {
                return null;
            }
            return b10.I0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i10) {
            List<n> c10 = this.f16104a.c(str, i10);
            if (c10 == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = c10.size();
            for (int i11 = 0; i11 < size; i11++) {
                arrayList.add(c10.get(i11).I0());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i10) {
            n d10 = this.f16104a.d(i10);
            if (d10 == null) {
                return null;
            }
            return d10.I0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i10, int i11, Bundle bundle) {
            return this.f16104a.f(i10, i11, bundle);
        }
    }

    /* loaded from: classes.dex */
    static class b extends a {
        b(r rVar) {
            super(rVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int i10, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.f16104a.a(i10, n.J0(accessibilityNodeInfo), str, bundle);
        }
    }

    public r() {
        this.f16103a = Build.VERSION.SDK_INT >= 26 ? new b(this) : new a(this);
    }

    public r(Object obj) {
        this.f16103a = obj;
    }

    public void a(int i10, n nVar, String str, Bundle bundle) {
    }

    public n b(int i10) {
        return null;
    }

    public List<n> c(String str, int i10) {
        return null;
    }

    public n d(int i10) {
        return null;
    }

    public Object e() {
        return this.f16103a;
    }

    public boolean f(int i10, int i11, Bundle bundle) {
        return false;
    }
}
