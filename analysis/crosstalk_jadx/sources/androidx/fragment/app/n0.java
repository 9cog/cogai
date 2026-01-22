package androidx.fragment.app;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class n0 {

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<Fragment> f4430a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private final HashMap<String, m0> f4431b = new HashMap<>();

    /* renamed from: c  reason: collision with root package name */
    private final HashMap<String, Bundle> f4432c = new HashMap<>();

    /* renamed from: d  reason: collision with root package name */
    private i0 f4433d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public void A(i0 i0Var) {
        this.f4433d = i0Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Bundle B(String str, Bundle bundle) {
        return bundle != null ? this.f4432c.put(str, bundle) : this.f4432c.remove(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Fragment fragment) {
        if (this.f4430a.contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (this.f4430a) {
            this.f4430a.add(fragment);
        }
        fragment.f4213p = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        this.f4431b.values().removeAll(Collections.singleton(null));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c(String str) {
        return this.f4431b.get(str) != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(int i10) {
        for (m0 m0Var : this.f4431b.values()) {
            if (m0Var != null) {
                m0Var.s(i10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2 = str + "    ";
        if (!this.f4431b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (m0 m0Var : this.f4431b.values()) {
                printWriter.print(str);
                if (m0Var != null) {
                    Fragment k10 = m0Var.k();
                    printWriter.println(k10);
                    k10.I(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.f4430a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i10 = 0; i10 < size; i10++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(this.f4430a.get(i10).toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment f(String str) {
        m0 m0Var = this.f4431b.get(str);
        if (m0Var != null) {
            return m0Var.k();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment g(int i10) {
        for (int size = this.f4430a.size() - 1; size >= 0; size--) {
            Fragment fragment = this.f4430a.get(size);
            if (fragment != null && fragment.B == i10) {
                return fragment;
            }
        }
        for (m0 m0Var : this.f4431b.values()) {
            if (m0Var != null) {
                Fragment k10 = m0Var.k();
                if (k10.B == i10) {
                    return k10;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment h(String str) {
        if (str != null) {
            for (int size = this.f4430a.size() - 1; size >= 0; size--) {
                Fragment fragment = this.f4430a.get(size);
                if (fragment != null && str.equals(fragment.D)) {
                    return fragment;
                }
            }
        }
        if (str != null) {
            for (m0 m0Var : this.f4431b.values()) {
                if (m0Var != null) {
                    Fragment k10 = m0Var.k();
                    if (str.equals(k10.D)) {
                        return k10;
                    }
                }
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment i(String str) {
        Fragment K;
        for (m0 m0Var : this.f4431b.values()) {
            if (m0Var != null && (K = m0Var.k().K(str)) != null) {
                return K;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int j(Fragment fragment) {
        View view;
        View view2;
        ViewGroup viewGroup = fragment.L;
        if (viewGroup == null) {
            return -1;
        }
        int indexOf = this.f4430a.indexOf(fragment);
        for (int i10 = indexOf - 1; i10 >= 0; i10--) {
            Fragment fragment2 = this.f4430a.get(i10);
            if (fragment2.L == viewGroup && (view2 = fragment2.M) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            indexOf++;
            if (indexOf >= this.f4430a.size()) {
                return -1;
            }
            Fragment fragment3 = this.f4430a.get(indexOf);
            if (fragment3.L == viewGroup && (view = fragment3.M) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<m0> k() {
        ArrayList arrayList = new ArrayList();
        for (m0 m0Var : this.f4431b.values()) {
            if (m0Var != null) {
                arrayList.add(m0Var);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<Fragment> l() {
        ArrayList arrayList = new ArrayList();
        Iterator<m0> it = this.f4431b.values().iterator();
        while (it.hasNext()) {
            m0 next = it.next();
            arrayList.add(next != null ? next.k() : null);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public HashMap<String, Bundle> m() {
        return this.f4432c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public m0 n(String str) {
        return this.f4431b.get(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<Fragment> o() {
        ArrayList arrayList;
        if (this.f4430a.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.f4430a) {
            arrayList = new ArrayList(this.f4430a);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public i0 p() {
        return this.f4433d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Bundle q(String str) {
        return this.f4432c.get(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(m0 m0Var) {
        Fragment k10 = m0Var.k();
        if (c(k10.f4207j)) {
            return;
        }
        this.f4431b.put(k10.f4207j, m0Var);
        if (k10.H) {
            if (k10.G) {
                this.f4433d.f(k10);
            } else {
                this.f4433d.p(k10);
            }
            k10.H = false;
        }
        if (f0.J0(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + k10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(m0 m0Var) {
        Fragment k10 = m0Var.k();
        if (k10.G) {
            this.f4433d.p(k10);
        }
        if (this.f4431b.get(k10.f4207j) == m0Var && this.f4431b.put(k10.f4207j, null) != null && f0.J0(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + k10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void t() {
        Iterator<Fragment> it = this.f4430a.iterator();
        while (it.hasNext()) {
            m0 m0Var = this.f4431b.get(it.next().f4207j);
            if (m0Var != null) {
                m0Var.m();
            }
        }
        for (m0 m0Var2 : this.f4431b.values()) {
            if (m0Var2 != null) {
                m0Var2.m();
                Fragment k10 = m0Var2.k();
                if (k10.f4214q && !k10.y0()) {
                    if (k10.f4215r && !this.f4432c.containsKey(k10.f4207j)) {
                        B(k10.f4207j, m0Var2.q());
                    }
                    s(m0Var2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u(Fragment fragment) {
        synchronized (this.f4430a) {
            this.f4430a.remove(fragment);
        }
        fragment.f4213p = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v() {
        this.f4431b.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w(List<String> list) {
        this.f4430a.clear();
        if (list != null) {
            for (String str : list) {
                Fragment f10 = f(str);
                if (f10 == null) {
                    throw new IllegalStateException("No instantiated fragment for (" + str + ")");
                }
                if (f0.J0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + f10);
                }
                a(f10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void x(HashMap<String, Bundle> hashMap) {
        this.f4432c.clear();
        this.f4432c.putAll(hashMap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArrayList<String> y() {
        ArrayList<String> arrayList = new ArrayList<>(this.f4431b.size());
        for (m0 m0Var : this.f4431b.values()) {
            if (m0Var != null) {
                Fragment k10 = m0Var.k();
                B(k10.f4207j, m0Var.q());
                arrayList.add(k10.f4207j);
                if (f0.J0(2)) {
                    Log.v("FragmentManager", "Saved state of " + k10 + ": " + k10.f4202f);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArrayList<String> z() {
        synchronized (this.f4430a) {
            if (this.f4430a.isEmpty()) {
                return null;
            }
            ArrayList<String> arrayList = new ArrayList<>(this.f4430a.size());
            Iterator<Fragment> it = this.f4430a.iterator();
            while (it.hasNext()) {
                Fragment next = it.next();
                arrayList.add(next.f4207j);
                if (f0.J0(2)) {
                    Log.v("FragmentManager", "saveAllState: adding fragment (" + next.f4207j + "): " + next);
                }
            }
            return arrayList;
        }
    }
}
