package defpackage;

import android.support.v7.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: gw  reason: default package */
/* loaded from: classes.dex */
public final class gw {
    final pac d;
    private final vr e = new vr(30);
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public int c = 0;

    public gw(pac pacVar) {
        this.d = pacVar;
    }

    private final int m(int i, int i2) {
        int size = this.b.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            gv gvVar = (gv) this.b.get(size);
            int i3 = gvVar.a;
            int i4 = gvVar.b;
            if (i4 <= i) {
                if (i3 == 1) {
                    i -= gvVar.d;
                } else if (i3 == 2) {
                    i += gvVar.d;
                }
            } else if (i2 == 1) {
                gvVar.b = i4 + 1;
            } else if (i2 == 2) {
                gvVar.b = i4 - 1;
            }
        }
        int size2 = this.b.size();
        while (true) {
            size2--;
            if (size2 >= 0) {
                gv gvVar2 = (gv) this.b.get(size2);
                int i5 = gvVar2.a;
                if (gvVar2.d <= 0) {
                    this.b.remove(size2);
                    h(gvVar2);
                }
            } else {
                return i;
            }
        }
    }

    private final void n(gv gvVar) {
        int i;
        int i2 = gvVar.a;
        if (i2 != 1) {
            int m = m(gvVar.b, i2);
            int i3 = gvVar.b;
            int i4 = gvVar.a;
            if (i4 != 2) {
                if (i4 == 4) {
                    i = 1;
                } else {
                    Objects.toString(gvVar);
                    throw new IllegalArgumentException("op should be remove or update.".concat(String.valueOf(gvVar)));
                }
            } else {
                i = 0;
            }
            int i5 = 1;
            for (int i6 = 1; i6 < gvVar.d; i6++) {
                int m2 = m(gvVar.b + (i * i6), gvVar.a);
                int i7 = gvVar.a;
                if (i7 == 2 ? m2 == m : !(i7 != 4 || m2 != m + 1)) {
                    i5++;
                } else {
                    gv c = c(i7, m, i5, gvVar.c);
                    f(c, i3);
                    h(c);
                    if (gvVar.a == 4) {
                        i3 += i5;
                    }
                    i5 = 1;
                    m = m2;
                }
            }
            Object obj = gvVar.c;
            h(gvVar);
            if (i5 > 0) {
                gv c2 = c(gvVar.a, m, i5, obj);
                f(c2, i3);
                h(c2);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("should not dispatch add or move for pre layout");
    }

    private final void o(gv gvVar) {
        this.b.add(gvVar);
        int i = gvVar.a;
        if (i != 1) {
            if (i != 2) {
                if (i == 4) {
                    this.d.E(gvVar.b, gvVar.d, gvVar.c);
                    return;
                } else {
                    Objects.toString(gvVar);
                    throw new IllegalArgumentException("Unknown update op type for ".concat(String.valueOf(gvVar)));
                }
            }
            pac pacVar = this.d;
            ((RecyclerView) pacVar.a).L(gvVar.b, gvVar.d, false);
            ((RecyclerView) pacVar.a).M = true;
            return;
        }
        this.d.F(gvVar.b, gvVar.d);
    }

    private final boolean p(int i) {
        int size = this.b.size();
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2 + 1;
            gv gvVar = (gv) this.b.get(i2);
            if (gvVar.a == 1) {
                int i4 = gvVar.b;
                int i5 = gvVar.d + i4;
                while (i4 < i5) {
                    if (b(i4, i3) == i) {
                        return true;
                    }
                    i4++;
                }
                continue;
            }
            i2 = i3;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int a(int i) {
        return b(i, 0);
    }

    final int b(int i, int i2) {
        int size = this.b.size();
        while (i2 < size) {
            gv gvVar = (gv) this.b.get(i2);
            int i3 = gvVar.a;
            int i4 = gvVar.b;
            if (i4 <= i) {
                if (i3 == 2) {
                    int i5 = gvVar.d;
                    if (i < i4 + i5) {
                        return -1;
                    }
                    i -= i5;
                } else if (i3 == 1) {
                    i += gvVar.d;
                }
            }
            i2++;
        }
        return i;
    }

    public final gv c(int i, int i2, int i3, Object obj) {
        gv gvVar = (gv) this.e.a();
        if (gvVar == null) {
            return new gv(i, i2, i3, obj);
        }
        gvVar.a = i;
        gvVar.b = i2;
        gvVar.d = i3;
        gvVar.c = obj;
        return gvVar;
    }

    public final void d() {
        int size = this.b.size();
        for (int i = 0; i < size; i++) {
            this.d.D((gv) this.b.get(i));
        }
        i(this.b);
        this.c = 0;
    }

    public final void e() {
        d();
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            gv gvVar = (gv) this.a.get(i);
            int i2 = gvVar.a;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 4) {
                        this.d.D(gvVar);
                        this.d.E(gvVar.b, gvVar.d, gvVar.c);
                    }
                } else {
                    this.d.D(gvVar);
                    this.d.G(gvVar.b, gvVar.d);
                }
            } else {
                this.d.D(gvVar);
                this.d.F(gvVar.b, gvVar.d);
            }
        }
        i(this.a);
        this.c = 0;
    }

    final void f(gv gvVar, int i) {
        this.d.D(gvVar);
        int i2 = gvVar.a;
        if (i2 != 2) {
            if (i2 == 4) {
                this.d.E(i, gvVar.d, gvVar.c);
                return;
            }
            throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
        }
        this.d.G(i, gvVar.d);
    }

    public final void g() {
        boolean z;
        boolean z2;
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            int i = ((gv) arrayList.get(size)).a;
        }
        int size2 = this.a.size();
        for (int i2 = 0; i2 < size2; i2++) {
            gv gvVar = (gv) this.a.get(i2);
            int i3 = gvVar.a;
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 == 4) {
                        int i4 = gvVar.b;
                        int i5 = gvVar.d + i4;
                        int i6 = 0;
                        boolean z3 = true;
                        int i7 = i4;
                        while (i4 < i5) {
                            if (this.d.C(i4) == null && !p(i4)) {
                                if (z3) {
                                    o(c(4, i7, i6, gvVar.c));
                                    i6 = 0;
                                    i7 = i4;
                                }
                                z3 = false;
                            } else {
                                if (!z3) {
                                    n(c(4, i7, i6, gvVar.c));
                                    i6 = 0;
                                    i7 = i4;
                                }
                                z3 = true;
                            }
                            i6++;
                            i4++;
                        }
                        if (i6 != gvVar.d) {
                            Object obj = gvVar.c;
                            h(gvVar);
                            gvVar = c(4, i7, i6, obj);
                        }
                        if (!z3) {
                            n(gvVar);
                        } else {
                            o(gvVar);
                        }
                    }
                } else {
                    int i8 = gvVar.b;
                    int i9 = gvVar.d + i8;
                    int i10 = 0;
                    boolean z4 = true;
                    int i11 = i8;
                    while (i11 < i9) {
                        if (this.d.C(i11) == null && !p(i11)) {
                            if (z4) {
                                o(c(2, i8, i10, null));
                                z = true;
                            } else {
                                z = false;
                            }
                            z2 = false;
                        } else {
                            if (!z4) {
                                n(c(2, i8, i10, null));
                                z = true;
                            } else {
                                z = false;
                            }
                            z2 = true;
                        }
                        if (z) {
                            i11 -= i10;
                            i9 -= i10;
                            i10 = 1;
                        } else {
                            i10++;
                        }
                        i11++;
                        z4 = z2;
                    }
                    if (i10 != gvVar.d) {
                        h(gvVar);
                        gvVar = c(2, i8, i10, null);
                    }
                    if (!z4) {
                        n(gvVar);
                    } else {
                        o(gvVar);
                    }
                }
            } else {
                o(gvVar);
            }
        }
        this.a.clear();
    }

    public final void h(gv gvVar) {
        gvVar.c = null;
        this.e.b(gvVar);
    }

    final void i(List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            h((gv) list.get(i));
        }
        list.clear();
    }

    public final void j() {
        i(this.a);
        i(this.b);
        this.c = 0;
    }

    public final boolean k(int i) {
        if ((this.c & i) != 0) {
            return true;
        }
        return false;
    }

    public final boolean l() {
        if (this.a.size() > 0) {
            return true;
        }
        return false;
    }
}
