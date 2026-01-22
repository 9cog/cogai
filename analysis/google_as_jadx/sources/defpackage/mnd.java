package defpackage;

import android.view.View;
import com.google.android.libraries.barhopper.Barcode;
import java.util.List;
/* compiled from: PG */
/* renamed from: mnd  reason: default package */
/* loaded from: classes.dex */
public final class mnd {
    public int a;
    public int b;
    public final Object c;
    private int d;

    public mnd(View view) {
        this.c = view;
    }

    private final void T(Object obj, mpz mpzVar, mnl mnlVar) {
        int i = this.d;
        this.d = mqt.c(mqt.a(this.a), 4);
        try {
            mpzVar.l(obj, this, mnlVar);
            if (this.a == this.d) {
                return;
            }
            throw new mor("Failed to parse the message.");
        } finally {
            this.d = i;
        }
    }

    private final void U(Object obj, mpz mpzVar, mnl mnlVar) {
        mnc mncVar;
        mnc mncVar2 = (mnc) this.c;
        int n = mncVar2.n();
        if (mncVar2.a < mncVar2.b) {
            int e = mncVar2.e(n);
            ((mnc) this.c).a++;
            mpzVar.l(obj, this, mnlVar);
            ((mnc) this.c).z(0);
            mncVar.a--;
            ((mnc) this.c).A(e);
            return;
        }
        throw new mor("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    private final void V(int i) {
        if (((mnc) this.c).d() == i) {
            return;
        }
        throw new mor("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    private static final void W(int i) {
        if ((i & 3) == 0) {
            return;
        }
        throw new mor("Failed to parse the message.");
    }

    private static final void X(int i) {
        if ((i & 7) == 0) {
            return;
        }
        throw new mor("Failed to parse the message.");
    }

    public static mnd p(mnc mncVar) {
        mnd mndVar = mncVar.d;
        if (mndVar != null) {
            return mndVar;
        }
        return new mnd(mncVar);
    }

    public final void A(List list) {
        int m;
        int i;
        if (list instanceof moa) {
            moa moaVar = (moa) list;
            int b = mqt.b(this.a);
            if (b != 0) {
                if (b == 2) {
                    mnc mncVar = (mnc) this.c;
                    int d = mncVar.d() + mncVar.n();
                    do {
                        moaVar.g(((mnc) this.c).f());
                    } while (((mnc) this.c).d() < d);
                    V(d);
                    return;
                }
                throw new moq();
            }
            do {
                moaVar.g(((mnc) this.c).f());
                if (!((mnc) this.c).C()) {
                    i = ((mnc) this.c).m();
                } else {
                    return;
                }
            } while (i == this.a);
        } else {
            int b2 = mqt.b(this.a);
            if (b2 != 0) {
                if (b2 == 2) {
                    mnc mncVar2 = (mnc) this.c;
                    int d2 = mncVar2.d() + mncVar2.n();
                    do {
                        list.add(Integer.valueOf(((mnc) this.c).f()));
                    } while (((mnc) this.c).d() < d2);
                    V(d2);
                    return;
                }
                throw new moq();
            }
            do {
                list.add(Integer.valueOf(((mnc) this.c).f()));
                if (!((mnc) this.c).C()) {
                    m = ((mnc) this.c).m();
                } else {
                    return;
                }
            } while (m == this.a);
            i = m;
        }
        this.b = i;
    }

    public final void B(List list) {
        int m;
        int i;
        if (list instanceof moa) {
            moa moaVar = (moa) list;
            int b = mqt.b(this.a);
            if (b != 2) {
                if (b == 5) {
                    do {
                        moaVar.g(((mnc) this.c).g());
                        if (!((mnc) this.c).C()) {
                            i = ((mnc) this.c).m();
                        } else {
                            return;
                        }
                    } while (i == this.a);
                } else {
                    throw new moq();
                }
            } else {
                int n = ((mnc) this.c).n();
                W(n);
                int d = ((mnc) this.c).d() + n;
                do {
                    moaVar.g(((mnc) this.c).g());
                } while (((mnc) this.c).d() < d);
                return;
            }
        } else {
            int b2 = mqt.b(this.a);
            if (b2 != 2) {
                if (b2 == 5) {
                    do {
                        list.add(Integer.valueOf(((mnc) this.c).g()));
                        if (!((mnc) this.c).C()) {
                            m = ((mnc) this.c).m();
                        } else {
                            return;
                        }
                    } while (m == this.a);
                    i = m;
                } else {
                    throw new moq();
                }
            } else {
                int n2 = ((mnc) this.c).n();
                W(n2);
                int d2 = ((mnc) this.c).d() + n2;
                do {
                    list.add(Integer.valueOf(((mnc) this.c).g()));
                } while (((mnc) this.c).d() < d2);
                return;
            }
        }
        this.b = i;
    }

    public final void C(List list) {
        int m;
        int i;
        if (list instanceof mpa) {
            mpa mpaVar = (mpa) list;
            int b = mqt.b(this.a);
            if (b != 1) {
                if (b == 2) {
                    int n = ((mnc) this.c).n();
                    X(n);
                    int d = ((mnc) this.c).d() + n;
                    do {
                        mpaVar.f(((mnc) this.c).o());
                    } while (((mnc) this.c).d() < d);
                    return;
                }
                throw new moq();
            }
            do {
                mpaVar.f(((mnc) this.c).o());
                if (!((mnc) this.c).C()) {
                    i = ((mnc) this.c).m();
                } else {
                    return;
                }
            } while (i == this.a);
        } else {
            int b2 = mqt.b(this.a);
            if (b2 != 1) {
                if (b2 == 2) {
                    int n2 = ((mnc) this.c).n();
                    X(n2);
                    int d2 = ((mnc) this.c).d() + n2;
                    do {
                        list.add(Long.valueOf(((mnc) this.c).o()));
                    } while (((mnc) this.c).d() < d2);
                    return;
                }
                throw new moq();
            }
            do {
                list.add(Long.valueOf(((mnc) this.c).o()));
                if (!((mnc) this.c).C()) {
                    m = ((mnc) this.c).m();
                } else {
                    return;
                }
            } while (m == this.a);
            i = m;
        }
        this.b = i;
    }

    public final void D(List list) {
        int m;
        int i;
        if (list instanceof mnp) {
            mnp mnpVar = (mnp) list;
            int b = mqt.b(this.a);
            if (b != 2) {
                if (b == 5) {
                    do {
                        mnpVar.g(((mnc) this.c).c());
                        if (!((mnc) this.c).C()) {
                            i = ((mnc) this.c).m();
                        } else {
                            return;
                        }
                    } while (i == this.a);
                } else {
                    throw new moq();
                }
            } else {
                int n = ((mnc) this.c).n();
                W(n);
                int d = ((mnc) this.c).d() + n;
                do {
                    mnpVar.g(((mnc) this.c).c());
                } while (((mnc) this.c).d() < d);
                return;
            }
        } else {
            int b2 = mqt.b(this.a);
            if (b2 != 2) {
                if (b2 == 5) {
                    do {
                        list.add(Float.valueOf(((mnc) this.c).c()));
                        if (!((mnc) this.c).C()) {
                            m = ((mnc) this.c).m();
                        } else {
                            return;
                        }
                    } while (m == this.a);
                    i = m;
                } else {
                    throw new moq();
                }
            } else {
                int n2 = ((mnc) this.c).n();
                W(n2);
                int d2 = ((mnc) this.c).d() + n2;
                do {
                    list.add(Float.valueOf(((mnc) this.c).c()));
                } while (((mnc) this.c).d() < d2);
                return;
            }
        }
        this.b = i;
    }

    public final void E(List list) {
        int m;
        int i;
        if (list instanceof moa) {
            moa moaVar = (moa) list;
            int b = mqt.b(this.a);
            if (b != 0) {
                if (b == 2) {
                    mnc mncVar = (mnc) this.c;
                    int d = mncVar.d() + mncVar.n();
                    do {
                        moaVar.g(((mnc) this.c).h());
                    } while (((mnc) this.c).d() < d);
                    V(d);
                    return;
                }
                throw new moq();
            }
            do {
                moaVar.g(((mnc) this.c).h());
                if (!((mnc) this.c).C()) {
                    i = ((mnc) this.c).m();
                } else {
                    return;
                }
            } while (i == this.a);
        } else {
            int b2 = mqt.b(this.a);
            if (b2 != 0) {
                if (b2 == 2) {
                    mnc mncVar2 = (mnc) this.c;
                    int d2 = mncVar2.d() + mncVar2.n();
                    do {
                        list.add(Integer.valueOf(((mnc) this.c).h()));
                    } while (((mnc) this.c).d() < d2);
                    V(d2);
                    return;
                }
                throw new moq();
            }
            do {
                list.add(Integer.valueOf(((mnc) this.c).h()));
                if (!((mnc) this.c).C()) {
                    m = ((mnc) this.c).m();
                } else {
                    return;
                }
            } while (m == this.a);
            i = m;
        }
        this.b = i;
    }

    public final void F(List list) {
        int m;
        int i;
        if (list instanceof mpa) {
            mpa mpaVar = (mpa) list;
            int b = mqt.b(this.a);
            if (b != 0) {
                if (b == 2) {
                    mnc mncVar = (mnc) this.c;
                    int d = mncVar.d() + mncVar.n();
                    do {
                        mpaVar.f(((mnc) this.c).p());
                    } while (((mnc) this.c).d() < d);
                    V(d);
                    return;
                }
                throw new moq();
            }
            do {
                mpaVar.f(((mnc) this.c).p());
                if (!((mnc) this.c).C()) {
                    i = ((mnc) this.c).m();
                } else {
                    return;
                }
            } while (i == this.a);
        } else {
            int b2 = mqt.b(this.a);
            if (b2 != 0) {
                if (b2 == 2) {
                    mnc mncVar2 = (mnc) this.c;
                    int d2 = mncVar2.d() + mncVar2.n();
                    do {
                        list.add(Long.valueOf(((mnc) this.c).p()));
                    } while (((mnc) this.c).d() < d2);
                    V(d2);
                    return;
                }
                throw new moq();
            }
            do {
                list.add(Long.valueOf(((mnc) this.c).p()));
                if (!((mnc) this.c).C()) {
                    m = ((mnc) this.c).m();
                } else {
                    return;
                }
            } while (m == this.a);
            i = m;
        }
        this.b = i;
    }

    public final void G(List list) {
        int m;
        int i;
        if (list instanceof moa) {
            moa moaVar = (moa) list;
            int b = mqt.b(this.a);
            if (b != 2) {
                if (b == 5) {
                    do {
                        moaVar.g(((mnc) this.c).k());
                        if (!((mnc) this.c).C()) {
                            i = ((mnc) this.c).m();
                        } else {
                            return;
                        }
                    } while (i == this.a);
                } else {
                    throw new moq();
                }
            } else {
                int n = ((mnc) this.c).n();
                W(n);
                int d = ((mnc) this.c).d() + n;
                do {
                    moaVar.g(((mnc) this.c).k());
                } while (((mnc) this.c).d() < d);
                return;
            }
        } else {
            int b2 = mqt.b(this.a);
            if (b2 != 2) {
                if (b2 == 5) {
                    do {
                        list.add(Integer.valueOf(((mnc) this.c).k()));
                        if (!((mnc) this.c).C()) {
                            m = ((mnc) this.c).m();
                        } else {
                            return;
                        }
                    } while (m == this.a);
                    i = m;
                } else {
                    throw new moq();
                }
            } else {
                int n2 = ((mnc) this.c).n();
                W(n2);
                int d2 = ((mnc) this.c).d() + n2;
                do {
                    list.add(Integer.valueOf(((mnc) this.c).k()));
                } while (((mnc) this.c).d() < d2);
                return;
            }
        }
        this.b = i;
    }

    public final void H(List list) {
        int m;
        int i;
        if (list instanceof mpa) {
            mpa mpaVar = (mpa) list;
            int b = mqt.b(this.a);
            if (b != 1) {
                if (b == 2) {
                    int n = ((mnc) this.c).n();
                    X(n);
                    int d = ((mnc) this.c).d() + n;
                    do {
                        mpaVar.f(((mnc) this.c).t());
                    } while (((mnc) this.c).d() < d);
                    return;
                }
                throw new moq();
            }
            do {
                mpaVar.f(((mnc) this.c).t());
                if (!((mnc) this.c).C()) {
                    i = ((mnc) this.c).m();
                } else {
                    return;
                }
            } while (i == this.a);
        } else {
            int b2 = mqt.b(this.a);
            if (b2 != 1) {
                if (b2 == 2) {
                    int n2 = ((mnc) this.c).n();
                    X(n2);
                    int d2 = ((mnc) this.c).d() + n2;
                    do {
                        list.add(Long.valueOf(((mnc) this.c).t()));
                    } while (((mnc) this.c).d() < d2);
                    return;
                }
                throw new moq();
            }
            do {
                list.add(Long.valueOf(((mnc) this.c).t()));
                if (!((mnc) this.c).C()) {
                    m = ((mnc) this.c).m();
                } else {
                    return;
                }
            } while (m == this.a);
            i = m;
        }
        this.b = i;
    }

    public final void I(List list) {
        int m;
        int i;
        if (list instanceof moa) {
            moa moaVar = (moa) list;
            int b = mqt.b(this.a);
            if (b != 0) {
                if (b == 2) {
                    mnc mncVar = (mnc) this.c;
                    int d = mncVar.d() + mncVar.n();
                    do {
                        moaVar.g(((mnc) this.c).l());
                    } while (((mnc) this.c).d() < d);
                    V(d);
                    return;
                }
                throw new moq();
            }
            do {
                moaVar.g(((mnc) this.c).l());
                if (!((mnc) this.c).C()) {
                    i = ((mnc) this.c).m();
                } else {
                    return;
                }
            } while (i == this.a);
        } else {
            int b2 = mqt.b(this.a);
            if (b2 != 0) {
                if (b2 == 2) {
                    mnc mncVar2 = (mnc) this.c;
                    int d2 = mncVar2.d() + mncVar2.n();
                    do {
                        list.add(Integer.valueOf(((mnc) this.c).l()));
                    } while (((mnc) this.c).d() < d2);
                    V(d2);
                    return;
                }
                throw new moq();
            }
            do {
                list.add(Integer.valueOf(((mnc) this.c).l()));
                if (!((mnc) this.c).C()) {
                    m = ((mnc) this.c).m();
                } else {
                    return;
                }
            } while (m == this.a);
            i = m;
        }
        this.b = i;
    }

    public final void J(List list) {
        int m;
        int i;
        if (list instanceof mpa) {
            mpa mpaVar = (mpa) list;
            int b = mqt.b(this.a);
            if (b != 0) {
                if (b == 2) {
                    mnc mncVar = (mnc) this.c;
                    int d = mncVar.d() + mncVar.n();
                    do {
                        mpaVar.f(((mnc) this.c).u());
                    } while (((mnc) this.c).d() < d);
                    V(d);
                    return;
                }
                throw new moq();
            }
            do {
                mpaVar.f(((mnc) this.c).u());
                if (!((mnc) this.c).C()) {
                    i = ((mnc) this.c).m();
                } else {
                    return;
                }
            } while (i == this.a);
        } else {
            int b2 = mqt.b(this.a);
            if (b2 != 0) {
                if (b2 == 2) {
                    mnc mncVar2 = (mnc) this.c;
                    int d2 = mncVar2.d() + mncVar2.n();
                    do {
                        list.add(Long.valueOf(((mnc) this.c).u()));
                    } while (((mnc) this.c).d() < d2);
                    V(d2);
                    return;
                }
                throw new moq();
            }
            do {
                list.add(Long.valueOf(((mnc) this.c).u()));
                if (!((mnc) this.c).C()) {
                    m = ((mnc) this.c).m();
                } else {
                    return;
                }
            } while (m == this.a);
            i = m;
        }
        this.b = i;
    }

    public final void K(List list, boolean z) {
        String u;
        int m;
        int i;
        if (mqt.b(this.a) == 2) {
            if ((list instanceof moy) && !z) {
                moy moyVar = (moy) list;
                do {
                    o();
                    moyVar.b();
                    if (!((mnc) this.c).C()) {
                        i = ((mnc) this.c).m();
                    } else {
                        return;
                    }
                } while (i == this.a);
            } else {
                do {
                    if (z) {
                        u = v();
                    } else {
                        u = u();
                    }
                    list.add(u);
                    if (((mnc) this.c).C()) {
                        return;
                    }
                    m = ((mnc) this.c).m();
                } while (m == this.a);
                i = m;
            }
            this.b = i;
            return;
        }
        throw new moq();
    }

    public final void L(List list) {
        int m;
        int i;
        if (list instanceof moa) {
            moa moaVar = (moa) list;
            int b = mqt.b(this.a);
            if (b != 0) {
                if (b == 2) {
                    mnc mncVar = (mnc) this.c;
                    int d = mncVar.d() + mncVar.n();
                    do {
                        moaVar.g(((mnc) this.c).n());
                    } while (((mnc) this.c).d() < d);
                    V(d);
                    return;
                }
                throw new moq();
            }
            do {
                moaVar.g(((mnc) this.c).n());
                if (!((mnc) this.c).C()) {
                    i = ((mnc) this.c).m();
                } else {
                    return;
                }
            } while (i == this.a);
        } else {
            int b2 = mqt.b(this.a);
            if (b2 != 0) {
                if (b2 == 2) {
                    mnc mncVar2 = (mnc) this.c;
                    int d2 = mncVar2.d() + mncVar2.n();
                    do {
                        list.add(Integer.valueOf(((mnc) this.c).n()));
                    } while (((mnc) this.c).d() < d2);
                    V(d2);
                    return;
                }
                throw new moq();
            }
            do {
                list.add(Integer.valueOf(((mnc) this.c).n()));
                if (!((mnc) this.c).C()) {
                    m = ((mnc) this.c).m();
                } else {
                    return;
                }
            } while (m == this.a);
            i = m;
        }
        this.b = i;
    }

    public final void M(List list) {
        int m;
        int i;
        if (list instanceof mpa) {
            mpa mpaVar = (mpa) list;
            int b = mqt.b(this.a);
            if (b != 0) {
                if (b == 2) {
                    mnc mncVar = (mnc) this.c;
                    int d = mncVar.d() + mncVar.n();
                    do {
                        mpaVar.f(((mnc) this.c).v());
                    } while (((mnc) this.c).d() < d);
                    V(d);
                    return;
                }
                throw new moq();
            }
            do {
                mpaVar.f(((mnc) this.c).v());
                if (!((mnc) this.c).C()) {
                    i = ((mnc) this.c).m();
                } else {
                    return;
                }
            } while (i == this.a);
        } else {
            int b2 = mqt.b(this.a);
            if (b2 != 0) {
                if (b2 == 2) {
                    mnc mncVar2 = (mnc) this.c;
                    int d2 = mncVar2.d() + mncVar2.n();
                    do {
                        list.add(Long.valueOf(((mnc) this.c).v()));
                    } while (((mnc) this.c).d() < d2);
                    V(d2);
                    return;
                }
                throw new moq();
            }
            do {
                list.add(Long.valueOf(((mnc) this.c).v()));
                if (!((mnc) this.c).C()) {
                    m = ((mnc) this.c).m();
                } else {
                    return;
                }
            } while (m == this.a);
            i = m;
        }
        this.b = i;
    }

    public final void N(int i) {
        if (mqt.b(this.a) == i) {
            return;
        }
        throw new moq();
    }

    public final boolean O() {
        N(0);
        return ((mnc) this.c).D();
    }

    public final boolean P() {
        int i;
        if (!((mnc) this.c).C() && (i = this.a) != this.d) {
            return ((mnc) this.c).E(i);
        }
        return false;
    }

    public final void Q() {
        View view = (View) this.c;
        int top = this.a - (view.getTop() - this.b);
        int i = wt.a;
        view.offsetTopAndBottom(top);
        View view2 = (View) this.c;
        view2.offsetLeftAndRight(-(view2.getLeft() - this.d));
    }

    public final void R() {
        this.b = ((View) this.c).getTop();
        this.d = ((View) this.c).getLeft();
    }

    public final boolean S(int i) {
        if (this.a != i) {
            this.a = i;
            Q();
            return true;
        }
        return false;
    }

    public final double a() {
        N(1);
        return ((mnc) this.c).b();
    }

    public final float b() {
        N(5);
        return ((mnc) this.c).c();
    }

    public final int c() {
        int i = this.b;
        if (i != 0) {
            this.a = i;
            this.b = 0;
        } else {
            i = ((mnc) this.c).m();
            this.a = i;
        }
        if (i != 0 && i != this.d) {
            return mqt.a(i);
        }
        return Integer.MAX_VALUE;
    }

    public final int d() {
        N(0);
        return ((mnc) this.c).f();
    }

    public final int e() {
        N(5);
        return ((mnc) this.c).g();
    }

    public final int f() {
        N(0);
        return ((mnc) this.c).h();
    }

    public final int g() {
        N(5);
        return ((mnc) this.c).k();
    }

    public final int h() {
        N(0);
        return ((mnc) this.c).l();
    }

    public final int i() {
        N(0);
        return ((mnc) this.c).n();
    }

    public final long j() {
        N(1);
        return ((mnc) this.c).o();
    }

    public final long k() {
        N(0);
        return ((mnc) this.c).p();
    }

    public final long l() {
        N(1);
        return ((mnc) this.c).t();
    }

    public final long m() {
        N(0);
        return ((mnc) this.c).u();
    }

    public final long n() {
        N(0);
        return ((mnc) this.c).v();
    }

    public final mmy o() {
        N(2);
        return ((mnc) this.c).w();
    }

    public final Object q(mqr mqrVar, Class cls, mnl mnlVar) {
        mqr mqrVar2 = mqr.DOUBLE;
        switch (mqrVar.ordinal()) {
            case 0:
                return Double.valueOf(a());
            case 1:
                return Float.valueOf(b());
            case 2:
                return Long.valueOf(k());
            case 3:
                return Long.valueOf(n());
            case 4:
                return Integer.valueOf(f());
            case Barcode.PRODUCT /* 5 */:
                return Long.valueOf(j());
            case Barcode.SMS /* 6 */:
                return Integer.valueOf(e());
            case Barcode.TEXT /* 7 */:
                return Boolean.valueOf(O());
            case 8:
                return v();
            case Barcode.WIFI /* 9 */:
            default:
                throw new IllegalArgumentException("unsupported field type.");
            case Barcode.GEO /* 10 */:
                return t(cls, mnlVar);
            case Barcode.CALENDAR_EVENT /* 11 */:
                return o();
            case Barcode.DRIVER_LICENSE /* 12 */:
                return Integer.valueOf(i());
            case Barcode.BOARDING_PASS /* 13 */:
                return Integer.valueOf(d());
            case 14:
                return Integer.valueOf(g());
            case 15:
                return Long.valueOf(l());
            case 16:
                return Integer.valueOf(h());
            case 17:
                return Long.valueOf(m());
        }
    }

    public final Object r(mpz mpzVar, mnl mnlVar) {
        Object e = mpzVar.e();
        T(e, mpzVar, mnlVar);
        mpzVar.g(e);
        return e;
    }

    public final Object s(mpz mpzVar, mnl mnlVar) {
        Object e = mpzVar.e();
        U(e, mpzVar, mnlVar);
        mpzVar.g(e);
        return e;
    }

    public final Object t(Class cls, mnl mnlVar) {
        N(2);
        return s(mpt.a.a(cls), mnlVar);
    }

    public final String u() {
        N(2);
        return ((mnc) this.c).x();
    }

    public final String v() {
        N(2);
        return ((mnc) this.c).y();
    }

    public final void w(Object obj, mpz mpzVar, mnl mnlVar) {
        N(3);
        T(obj, mpzVar, mnlVar);
    }

    public final void x(Object obj, mpz mpzVar, mnl mnlVar) {
        N(2);
        U(obj, mpzVar, mnlVar);
    }

    public final void y(List list) {
        int m;
        int i;
        if (list instanceof mmq) {
            mmq mmqVar = (mmq) list;
            int b = mqt.b(this.a);
            if (b != 0) {
                if (b == 2) {
                    mnc mncVar = (mnc) this.c;
                    int d = mncVar.d() + mncVar.n();
                    do {
                        mmqVar.e(((mnc) this.c).D());
                    } while (((mnc) this.c).d() < d);
                    V(d);
                    return;
                }
                throw new moq();
            }
            do {
                mmqVar.e(((mnc) this.c).D());
                if (!((mnc) this.c).C()) {
                    i = ((mnc) this.c).m();
                } else {
                    return;
                }
            } while (i == this.a);
        } else {
            int b2 = mqt.b(this.a);
            if (b2 != 0) {
                if (b2 == 2) {
                    mnc mncVar2 = (mnc) this.c;
                    int d2 = mncVar2.d() + mncVar2.n();
                    do {
                        list.add(Boolean.valueOf(((mnc) this.c).D()));
                    } while (((mnc) this.c).d() < d2);
                    V(d2);
                    return;
                }
                throw new moq();
            }
            do {
                list.add(Boolean.valueOf(((mnc) this.c).D()));
                if (!((mnc) this.c).C()) {
                    m = ((mnc) this.c).m();
                } else {
                    return;
                }
            } while (m == this.a);
            i = m;
        }
        this.b = i;
    }

    public final void z(List list) {
        int m;
        int i;
        if (list instanceof mni) {
            mni mniVar = (mni) list;
            int b = mqt.b(this.a);
            if (b != 1) {
                if (b == 2) {
                    int n = ((mnc) this.c).n();
                    X(n);
                    int d = ((mnc) this.c).d() + n;
                    do {
                        mniVar.f(((mnc) this.c).b());
                    } while (((mnc) this.c).d() < d);
                    return;
                }
                throw new moq();
            }
            do {
                mniVar.f(((mnc) this.c).b());
                if (!((mnc) this.c).C()) {
                    i = ((mnc) this.c).m();
                } else {
                    return;
                }
            } while (i == this.a);
        } else {
            int b2 = mqt.b(this.a);
            if (b2 != 1) {
                if (b2 == 2) {
                    int n2 = ((mnc) this.c).n();
                    X(n2);
                    int d2 = ((mnc) this.c).d() + n2;
                    do {
                        list.add(Double.valueOf(((mnc) this.c).b()));
                    } while (((mnc) this.c).d() < d2);
                    return;
                }
                throw new moq();
            }
            do {
                list.add(Double.valueOf(((mnc) this.c).b()));
                if (!((mnc) this.c).C()) {
                    m = ((mnc) this.c).m();
                } else {
                    return;
                }
            } while (m == this.a);
            i = m;
        }
        this.b = i;
    }

    private mnd(mnc mncVar) {
        this.b = 0;
        byte[] bArr = mop.b;
        this.c = mncVar;
        mncVar.d = this;
    }
}
