package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: d  reason: default package */
/* loaded from: classes.dex */
public final class d extends bp implements ba {
    final bd a;
    boolean b;
    int c;

    public d(bd bdVar) {
        bdVar.g();
        am amVar = bdVar.l;
        if (amVar != null) {
            amVar.c.getClassLoader();
        }
        this.c = -1;
        this.a = bdVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(int i) {
        if (this.j) {
            if (bd.V(2)) {
                toString();
            }
            int size = this.d.size();
            for (int i2 = 0; i2 < size; i2++) {
                bo boVar = (bo) this.d.get(i2);
                ac acVar = boVar.b;
                if (acVar != null) {
                    acVar.z += i;
                    if (bd.V(2)) {
                        Objects.toString(boVar.b);
                        int i3 = boVar.b.z;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b() {
        int size = this.d.size();
        while (true) {
            size--;
            if (size >= 0) {
                bo boVar = (bo) this.d.get(size);
                if (boVar.c) {
                    int i = size - 1;
                    if (boVar.a == 8) {
                        boVar.c = false;
                        this.d.remove(i);
                        size = i;
                    } else {
                        int i2 = boVar.b.F;
                        boVar.a = 2;
                        boVar.c = false;
                        while (i >= 0) {
                            bo boVar2 = (bo) this.d.get(i);
                            if (boVar2.c && boVar2.b.F == i2) {
                                this.d.remove(i);
                                size--;
                            }
                            i--;
                        }
                    }
                }
            } else {
                return;
            }
        }
    }

    @Override // defpackage.bp
    public final void c() {
        r();
        this.a.H(this, false);
    }

    @Override // defpackage.bp
    public final void d() {
        r();
        this.a.H(this, true);
    }

    @Override // defpackage.bp
    public final void e(int i, ac acVar, String str, int i2) {
        String str2 = acVar.W;
        if (str2 != null) {
            zz.a(acVar, str2);
        }
        Class<?> cls = acVar.getClass();
        int modifiers = cls.getModifiers();
        if (!cls.isAnonymousClass() && Modifier.isPublic(modifiers) && (!cls.isMemberClass() || Modifier.isStatic(modifiers))) {
            if (str != null) {
                String str3 = acVar.G;
                if (str3 != null && !str.equals(str3)) {
                    throw new IllegalStateException("Can't change tag of fragment " + acVar + ": was " + acVar.G + " now " + str);
                }
                acVar.G = str;
            }
            if (i != 0) {
                if (i != -1) {
                    int i3 = acVar.E;
                    if (i3 != 0 && i3 != i) {
                        throw new IllegalStateException("Can't change container ID of fragment " + acVar + ": was " + acVar.E + " now " + i);
                    }
                    acVar.E = i;
                    acVar.F = i;
                } else {
                    throw new IllegalArgumentException("Can't add fragment " + acVar + " with tag " + str + " to container view with no id");
                }
            }
            m(new bo(i2, acVar));
            acVar.A = this.a;
            return;
        }
        throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
    }

    public final void f(String str, PrintWriter printWriter) {
        g(str, printWriter, true);
    }

    public final void g(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.l);
            printWriter.print(" mIndex=");
            printWriter.print(this.c);
            printWriter.print(" mCommitted=");
            printWriter.println(this.b);
            if (this.i != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.i));
            }
            if (this.e != 0 || this.f != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.e));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f));
            }
            if (this.g != 0 || this.h != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.g));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.h));
            }
            if (this.m != 0 || this.n != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.m));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.n);
            }
            if (this.o != 0 || this.p != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.o));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.p);
            }
        }
        if (!this.d.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Operations:");
            int size = this.d.size();
            for (int i = 0; i < size; i++) {
                bo boVar = (bo) this.d.get(i);
                switch (boVar.a) {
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
                    case Barcode.PRODUCT /* 5 */:
                        str2 = "SHOW";
                        break;
                    case Barcode.SMS /* 6 */:
                        str2 = "DETACH";
                        break;
                    case Barcode.TEXT /* 7 */:
                        str2 = "ATTACH";
                        break;
                    case 8:
                        str2 = "SET_PRIMARY_NAV";
                        break;
                    case Barcode.WIFI /* 9 */:
                        str2 = "UNSET_PRIMARY_NAV";
                        break;
                    case Barcode.GEO /* 10 */:
                        str2 = "OP_SET_MAX_LIFECYCLE";
                        break;
                    default:
                        str2 = "cmd=" + boVar.a;
                        break;
                }
                printWriter.print(str);
                printWriter.print("  Op #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.print(str2);
                printWriter.print(" ");
                printWriter.println(boVar.b);
                if (z) {
                    if (boVar.d != 0 || boVar.e != 0) {
                        printWriter.print(str);
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(boVar.d));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(boVar.e));
                    }
                    if (boVar.f != 0 || boVar.g != 0) {
                        printWriter.print(str);
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(boVar.f));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(boVar.g));
                    }
                }
            }
        }
    }

    @Override // defpackage.ba
    public final boolean h(ArrayList arrayList, ArrayList arrayList2) {
        if (bd.V(2)) {
            toString();
        }
        arrayList.add(this);
        arrayList2.add(false);
        if (this.j) {
            this.a.b.add(this);
            return true;
        }
        return true;
    }

    @Override // defpackage.bp
    public final void i() {
        k(false, true);
    }

    @Override // defpackage.bp
    public final void j() {
        k(true, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void k(boolean z, boolean z2) {
        if (!this.b) {
            if (bd.V(2)) {
                toString();
                PrintWriter printWriter = new PrintWriter(new bw());
                f("  ", printWriter);
                printWriter.close();
            }
            this.b = true;
            if (this.j) {
                this.c = this.a.h.getAndIncrement();
            } else {
                this.c = -1;
            }
            if (z2) {
                this.a.G(this, z);
                return;
            }
            return;
        }
        throw new IllegalStateException("commit already called");
    }

    @Override // defpackage.bp
    public final void l(ac acVar) {
        bd bdVar = acVar.A;
        if (bdVar != null && bdVar != this.a) {
            throw new IllegalStateException("Cannot hide Fragment attached to a different FragmentManager. Fragment " + acVar.toString() + " is already attached to a FragmentManager.");
        }
        m(new bo(4, acVar));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.c >= 0) {
            sb.append(" #");
            sb.append(this.c);
        }
        if (this.l != null) {
            sb.append(" ");
            sb.append(this.l);
        }
        sb.append("}");
        return sb.toString();
    }
}
