package androidx.fragment.app;

import android.util.Log;
import androidx.lifecycle.g0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class i0 extends androidx.lifecycle.f0 {

    /* renamed from: k  reason: collision with root package name */
    private static final g0.b f4352k = new a();

    /* renamed from: g  reason: collision with root package name */
    private final boolean f4356g;

    /* renamed from: d  reason: collision with root package name */
    private final HashMap<String, Fragment> f4353d = new HashMap<>();

    /* renamed from: e  reason: collision with root package name */
    private final HashMap<String, i0> f4354e = new HashMap<>();

    /* renamed from: f  reason: collision with root package name */
    private final HashMap<String, androidx.lifecycle.j0> f4355f = new HashMap<>();

    /* renamed from: h  reason: collision with root package name */
    private boolean f4357h = false;

    /* renamed from: i  reason: collision with root package name */
    private boolean f4358i = false;

    /* renamed from: j  reason: collision with root package name */
    private boolean f4359j = false;

    /* loaded from: classes.dex */
    class a implements g0.b {
        a() {
        }

        @Override // androidx.lifecycle.g0.b
        public <T extends androidx.lifecycle.f0> T a(Class<T> cls) {
            return new i0(true);
        }

        @Override // androidx.lifecycle.g0.b
        public /* synthetic */ androidx.lifecycle.f0 b(Class cls, p1.a aVar) {
            return androidx.lifecycle.h0.b(this, cls, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public i0(boolean z9) {
        this.f4356g = z9;
    }

    private void i(String str, boolean z9) {
        i0 i0Var = this.f4354e.get(str);
        if (i0Var != null) {
            if (z9) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(i0Var.f4354e.keySet());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    i0Var.h((String) it.next(), true);
                }
            }
            i0Var.d();
            this.f4354e.remove(str);
        }
        androidx.lifecycle.j0 j0Var = this.f4355f.get(str);
        if (j0Var != null) {
            j0Var.a();
            this.f4355f.remove(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static i0 l(androidx.lifecycle.j0 j0Var) {
        return (i0) new androidx.lifecycle.g0(j0Var, f4352k).a(i0.class);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.lifecycle.f0
    public void d() {
        if (f0.J0(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f4357h = true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i0.class != obj.getClass()) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return this.f4353d.equals(i0Var.f4353d) && this.f4354e.equals(i0Var.f4354e) && this.f4355f.equals(i0Var.f4355f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(Fragment fragment) {
        if (this.f4359j) {
            if (f0.J0(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
            }
        } else if (this.f4353d.containsKey(fragment.f4207j)) {
        } else {
            this.f4353d.put(fragment.f4207j, fragment);
            if (f0.J0(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(Fragment fragment, boolean z9) {
        if (f0.J0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        i(fragment.f4207j, z9);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(String str, boolean z9) {
        if (f0.J0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        i(str, z9);
    }

    public int hashCode() {
        return (((this.f4353d.hashCode() * 31) + this.f4354e.hashCode()) * 31) + this.f4355f.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment j(String str) {
        return this.f4353d.get(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public i0 k(Fragment fragment) {
        i0 i0Var = this.f4354e.get(fragment.f4207j);
        if (i0Var == null) {
            i0 i0Var2 = new i0(this.f4356g);
            this.f4354e.put(fragment.f4207j, i0Var2);
            return i0Var2;
        }
        return i0Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Collection<Fragment> m() {
        return new ArrayList(this.f4353d.values());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public androidx.lifecycle.j0 n(Fragment fragment) {
        androidx.lifecycle.j0 j0Var = this.f4355f.get(fragment.f4207j);
        if (j0Var == null) {
            androidx.lifecycle.j0 j0Var2 = new androidx.lifecycle.j0();
            this.f4355f.put(fragment.f4207j, j0Var2);
            return j0Var2;
        }
        return j0Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean o() {
        return this.f4357h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p(Fragment fragment) {
        if (this.f4359j) {
            if (f0.J0(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
                return;
            }
            return;
        }
        if ((this.f4353d.remove(fragment.f4207j) != null) && f0.J0(2)) {
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q(boolean z9) {
        this.f4359j = z9;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean r(Fragment fragment) {
        if (this.f4353d.containsKey(fragment.f4207j)) {
            return this.f4356g ? this.f4357h : !this.f4358i;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator<Fragment> it = this.f4353d.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator<String> it2 = this.f4354e.keySet().iterator();
        while (it2.hasNext()) {
            sb.append(it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator<String> it3 = this.f4355f.keySet().iterator();
        while (it3.hasNext()) {
            sb.append(it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
