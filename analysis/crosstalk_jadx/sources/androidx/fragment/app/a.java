package androidx.fragment.app;

import android.util.Log;
import androidx.fragment.app.f0;
import androidx.fragment.app.o0;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.PrintWriter;
import java.util.ArrayList;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class a extends o0 implements f0.m {

    /* renamed from: t  reason: collision with root package name */
    final f0 f4262t;

    /* renamed from: u  reason: collision with root package name */
    boolean f4263u;

    /* renamed from: v  reason: collision with root package name */
    int f4264v;

    /* renamed from: w  reason: collision with root package name */
    boolean f4265w;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(f0 f0Var) {
        super(f0Var.u0(), f0Var.w0() != null ? f0Var.w0().f().getClassLoader() : null);
        this.f4264v = -1;
        this.f4265w = false;
        this.f4262t = f0Var;
    }

    @Override // androidx.fragment.app.f0.m
    public boolean a(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2) {
        if (f0.J0(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (this.f4443i) {
            this.f4262t.i(this);
            return true;
        }
        return true;
    }

    @Override // androidx.fragment.app.o0
    public int f() {
        return q(false);
    }

    @Override // androidx.fragment.app.o0
    public int g() {
        return q(true);
    }

    @Override // androidx.fragment.app.o0
    public void h() {
        j();
        this.f4262t.c0(this, false);
    }

    @Override // androidx.fragment.app.o0
    public void i() {
        j();
        this.f4262t.c0(this, true);
    }

    @Override // androidx.fragment.app.o0
    void k(int i10, Fragment fragment, String str, int i11) {
        super.k(i10, fragment, str, i11);
        fragment.f4221x = this.f4262t;
    }

    @Override // androidx.fragment.app.o0
    public o0 l(Fragment fragment) {
        f0 f0Var = fragment.f4221x;
        if (f0Var == null || f0Var == this.f4262t) {
            return super.l(fragment);
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p(int i10) {
        o0.a aVar;
        if (this.f4443i) {
            if (f0.J0(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i10);
            }
            int size = this.f4437c.size();
            for (int i11 = 0; i11 < size; i11++) {
                Fragment fragment = this.f4437c.get(i11).f4455b;
                if (fragment != null) {
                    fragment.f4220w += i10;
                    if (f0.J0(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + aVar.f4455b + " to " + aVar.f4455b.f4220w);
                    }
                }
            }
        }
    }

    int q(boolean z9) {
        if (this.f4263u) {
            throw new IllegalStateException("commit already called");
        }
        if (f0.J0(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new t0("FragmentManager"));
            r("  ", printWriter);
            printWriter.close();
        }
        this.f4263u = true;
        this.f4264v = this.f4443i ? this.f4262t.l() : -1;
        this.f4262t.Z(this, z9);
        return this.f4264v;
    }

    public void r(String str, PrintWriter printWriter) {
        s(str, printWriter, true);
    }

    public void s(String str, PrintWriter printWriter, boolean z9) {
        String str2;
        if (z9) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f4445k);
            printWriter.print(" mIndex=");
            printWriter.print(this.f4264v);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f4263u);
            if (this.f4442h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f4442h));
            }
            if (this.f4438d != 0 || this.f4439e != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f4438d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f4439e));
            }
            if (this.f4440f != 0 || this.f4441g != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f4440f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f4441g));
            }
            if (this.f4446l != 0 || this.f4447m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f4446l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f4447m);
            }
            if (this.f4448n != 0 || this.f4449o != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f4448n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f4449o);
            }
        }
        if (this.f4437c.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f4437c.size();
        for (int i10 = 0; i10 < size; i10++) {
            o0.a aVar = this.f4437c.get(i10);
            switch (aVar.f4454a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + aVar.f4454a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i10);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.f4455b);
            if (z9) {
                if (aVar.f4457d != 0 || aVar.f4458e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f4457d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f4458e));
                }
                if (aVar.f4459f != 0 || aVar.f4460g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f4459f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f4460g));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void t() {
        f0 f0Var;
        int size = this.f4437c.size();
        for (int i10 = 0; i10 < size; i10++) {
            o0.a aVar = this.f4437c.get(i10);
            Fragment fragment = aVar.f4455b;
            if (fragment != null) {
                fragment.f4215r = this.f4265w;
                fragment.V1(false);
                fragment.U1(this.f4442h);
                fragment.X1(this.f4450p, this.f4451q);
            }
            switch (aVar.f4454a) {
                case 1:
                    fragment.R1(aVar.f4457d, aVar.f4458e, aVar.f4459f, aVar.f4460g);
                    this.f4262t.o1(fragment, false);
                    this.f4262t.j(fragment);
                    continue;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f4454a);
                case 3:
                    fragment.R1(aVar.f4457d, aVar.f4458e, aVar.f4459f, aVar.f4460g);
                    this.f4262t.h1(fragment);
                    continue;
                case 4:
                    fragment.R1(aVar.f4457d, aVar.f4458e, aVar.f4459f, aVar.f4460g);
                    this.f4262t.G0(fragment);
                    continue;
                case 5:
                    fragment.R1(aVar.f4457d, aVar.f4458e, aVar.f4459f, aVar.f4460g);
                    this.f4262t.o1(fragment, false);
                    this.f4262t.s1(fragment);
                    continue;
                case 6:
                    fragment.R1(aVar.f4457d, aVar.f4458e, aVar.f4459f, aVar.f4460g);
                    this.f4262t.x(fragment);
                    continue;
                case 7:
                    fragment.R1(aVar.f4457d, aVar.f4458e, aVar.f4459f, aVar.f4460g);
                    this.f4262t.o1(fragment, false);
                    this.f4262t.n(fragment);
                    continue;
                case 8:
                    f0Var = this.f4262t;
                    break;
                case 9:
                    f0Var = this.f4262t;
                    fragment = null;
                    break;
                case 10:
                    this.f4262t.p1(fragment, aVar.f4462i);
                    continue;
            }
            f0Var.q1(fragment);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((int) RecognitionOptions.ITF);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f4264v >= 0) {
            sb.append(" #");
            sb.append(this.f4264v);
        }
        if (this.f4445k != null) {
            sb.append(" ");
            sb.append(this.f4445k);
        }
        sb.append("}");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u() {
        f0 f0Var;
        for (int size = this.f4437c.size() - 1; size >= 0; size--) {
            o0.a aVar = this.f4437c.get(size);
            Fragment fragment = aVar.f4455b;
            if (fragment != null) {
                fragment.f4215r = this.f4265w;
                fragment.V1(true);
                fragment.U1(f0.l1(this.f4442h));
                fragment.X1(this.f4451q, this.f4450p);
            }
            switch (aVar.f4454a) {
                case 1:
                    fragment.R1(aVar.f4457d, aVar.f4458e, aVar.f4459f, aVar.f4460g);
                    this.f4262t.o1(fragment, true);
                    this.f4262t.h1(fragment);
                    continue;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f4454a);
                case 3:
                    fragment.R1(aVar.f4457d, aVar.f4458e, aVar.f4459f, aVar.f4460g);
                    this.f4262t.j(fragment);
                    continue;
                case 4:
                    fragment.R1(aVar.f4457d, aVar.f4458e, aVar.f4459f, aVar.f4460g);
                    this.f4262t.s1(fragment);
                    continue;
                case 5:
                    fragment.R1(aVar.f4457d, aVar.f4458e, aVar.f4459f, aVar.f4460g);
                    this.f4262t.o1(fragment, true);
                    this.f4262t.G0(fragment);
                    continue;
                case 6:
                    fragment.R1(aVar.f4457d, aVar.f4458e, aVar.f4459f, aVar.f4460g);
                    this.f4262t.n(fragment);
                    continue;
                case 7:
                    fragment.R1(aVar.f4457d, aVar.f4458e, aVar.f4459f, aVar.f4460g);
                    this.f4262t.o1(fragment, true);
                    this.f4262t.x(fragment);
                    continue;
                case 8:
                    f0Var = this.f4262t;
                    fragment = null;
                    break;
                case 9:
                    f0Var = this.f4262t;
                    break;
                case 10:
                    this.f4262t.p1(fragment, aVar.f4461h);
                    continue;
            }
            f0Var.q1(fragment);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment v(ArrayList<Fragment> arrayList, Fragment fragment) {
        Fragment fragment2 = fragment;
        int i10 = 0;
        while (i10 < this.f4437c.size()) {
            o0.a aVar = this.f4437c.get(i10);
            int i11 = aVar.f4454a;
            if (i11 != 1) {
                if (i11 == 2) {
                    Fragment fragment3 = aVar.f4455b;
                    int i12 = fragment3.C;
                    boolean z9 = false;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        Fragment fragment4 = arrayList.get(size);
                        if (fragment4.C == i12) {
                            if (fragment4 == fragment3) {
                                z9 = true;
                            } else {
                                if (fragment4 == fragment2) {
                                    this.f4437c.add(i10, new o0.a(9, fragment4, true));
                                    i10++;
                                    fragment2 = null;
                                }
                                o0.a aVar2 = new o0.a(3, fragment4, true);
                                aVar2.f4457d = aVar.f4457d;
                                aVar2.f4459f = aVar.f4459f;
                                aVar2.f4458e = aVar.f4458e;
                                aVar2.f4460g = aVar.f4460g;
                                this.f4437c.add(i10, aVar2);
                                arrayList.remove(fragment4);
                                i10++;
                            }
                        }
                    }
                    if (z9) {
                        this.f4437c.remove(i10);
                        i10--;
                    } else {
                        aVar.f4454a = 1;
                        aVar.f4456c = true;
                        arrayList.add(fragment3);
                    }
                } else if (i11 == 3 || i11 == 6) {
                    arrayList.remove(aVar.f4455b);
                    Fragment fragment5 = aVar.f4455b;
                    if (fragment5 == fragment2) {
                        this.f4437c.add(i10, new o0.a(9, fragment5));
                        i10++;
                        fragment2 = null;
                    }
                } else if (i11 != 7) {
                    if (i11 == 8) {
                        this.f4437c.add(i10, new o0.a(9, fragment2, true));
                        aVar.f4456c = true;
                        i10++;
                        fragment2 = aVar.f4455b;
                    }
                }
                i10++;
            }
            arrayList.add(aVar.f4455b);
            i10++;
        }
        return fragment2;
    }

    public String w() {
        return this.f4445k;
    }

    public void x() {
        if (this.f4453s != null) {
            for (int i10 = 0; i10 < this.f4453s.size(); i10++) {
                this.f4453s.get(i10).run();
            }
            this.f4453s = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment y(ArrayList<Fragment> arrayList, Fragment fragment) {
        for (int size = this.f4437c.size() - 1; size >= 0; size--) {
            o0.a aVar = this.f4437c.get(size);
            int i10 = aVar.f4454a;
            if (i10 != 1) {
                if (i10 != 3) {
                    switch (i10) {
                        case 8:
                            fragment = null;
                            break;
                        case 9:
                            fragment = aVar.f4455b;
                            break;
                        case 10:
                            aVar.f4462i = aVar.f4461h;
                            break;
                    }
                }
                arrayList.add(aVar.f4455b);
            }
            arrayList.remove(aVar.f4455b);
        }
        return fragment;
    }
}
