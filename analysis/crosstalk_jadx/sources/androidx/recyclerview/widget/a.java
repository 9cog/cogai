package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import java.util.ArrayList;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class a implements h.a {

    /* renamed from: a  reason: collision with root package name */
    private w0.e<b> f4993a;

    /* renamed from: b  reason: collision with root package name */
    final ArrayList<b> f4994b;

    /* renamed from: c  reason: collision with root package name */
    final ArrayList<b> f4995c;

    /* renamed from: d  reason: collision with root package name */
    final InterfaceC0063a f4996d;

    /* renamed from: e  reason: collision with root package name */
    Runnable f4997e;

    /* renamed from: f  reason: collision with root package name */
    final boolean f4998f;

    /* renamed from: g  reason: collision with root package name */
    final h f4999g;

    /* renamed from: h  reason: collision with root package name */
    private int f5000h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0063a {
        void a(int i10, int i11);

        void b(b bVar);

        void c(int i10, int i11, Object obj);

        void d(b bVar);

        RecyclerView.d0 e(int i10);

        void f(int i10, int i11);

        void g(int i10, int i11);

        void h(int i10, int i11);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        int f5001a;

        /* renamed from: b  reason: collision with root package name */
        int f5002b;

        /* renamed from: c  reason: collision with root package name */
        Object f5003c;

        /* renamed from: d  reason: collision with root package name */
        int f5004d;

        b(int i10, int i11, int i12, Object obj) {
            this.f5001a = i10;
            this.f5002b = i11;
            this.f5004d = i12;
            this.f5003c = obj;
        }

        String a() {
            int i10 = this.f5001a;
            return i10 != 1 ? i10 != 2 ? i10 != 4 ? i10 != 8 ? "??" : "mv" : "up" : "rm" : "add";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            int i10 = this.f5001a;
            if (i10 != bVar.f5001a) {
                return false;
            }
            if (i10 == 8 && Math.abs(this.f5004d - this.f5002b) == 1 && this.f5004d == bVar.f5002b && this.f5002b == bVar.f5004d) {
                return true;
            }
            if (this.f5004d == bVar.f5004d && this.f5002b == bVar.f5002b) {
                Object obj2 = this.f5003c;
                Object obj3 = bVar.f5003c;
                if (obj2 != null) {
                    if (!obj2.equals(obj3)) {
                        return false;
                    }
                } else if (obj3 != null) {
                    return false;
                }
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (((this.f5001a * 31) + this.f5002b) * 31) + this.f5004d;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + a() + ",s:" + this.f5002b + "c:" + this.f5004d + ",p:" + this.f5003c + "]";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(InterfaceC0063a interfaceC0063a) {
        this(interfaceC0063a, false);
    }

    a(InterfaceC0063a interfaceC0063a, boolean z9) {
        this.f4993a = new w0.f(30);
        this.f4994b = new ArrayList<>();
        this.f4995c = new ArrayList<>();
        this.f5000h = 0;
        this.f4996d = interfaceC0063a;
        this.f4998f = z9;
        this.f4999g = new h(this);
    }

    private void c(b bVar) {
        r(bVar);
    }

    private void d(b bVar) {
        r(bVar);
    }

    private void f(b bVar) {
        boolean z9;
        char c10;
        int i10 = bVar.f5002b;
        int i11 = bVar.f5004d + i10;
        char c11 = 65535;
        int i12 = i10;
        int i13 = 0;
        while (i12 < i11) {
            if (this.f4996d.e(i12) != null || h(i12)) {
                if (c11 == 0) {
                    k(b(2, i10, i13, null));
                    z9 = true;
                } else {
                    z9 = false;
                }
                c10 = 1;
            } else {
                if (c11 == 1) {
                    r(b(2, i10, i13, null));
                    z9 = true;
                } else {
                    z9 = false;
                }
                c10 = 0;
            }
            if (z9) {
                i12 -= i13;
                i11 -= i13;
                i13 = 1;
            } else {
                i13++;
            }
            i12++;
            c11 = c10;
        }
        if (i13 != bVar.f5004d) {
            a(bVar);
            bVar = b(2, i10, i13, null);
        }
        if (c11 == 0) {
            k(bVar);
        } else {
            r(bVar);
        }
    }

    private void g(b bVar) {
        int i10 = bVar.f5002b;
        int i11 = bVar.f5004d + i10;
        int i12 = i10;
        char c10 = 65535;
        int i13 = 0;
        while (i10 < i11) {
            if (this.f4996d.e(i10) != null || h(i10)) {
                if (c10 == 0) {
                    k(b(4, i12, i13, bVar.f5003c));
                    i12 = i10;
                    i13 = 0;
                }
                c10 = 1;
            } else {
                if (c10 == 1) {
                    r(b(4, i12, i13, bVar.f5003c));
                    i12 = i10;
                    i13 = 0;
                }
                c10 = 0;
            }
            i13++;
            i10++;
        }
        if (i13 != bVar.f5004d) {
            Object obj = bVar.f5003c;
            a(bVar);
            bVar = b(4, i12, i13, obj);
        }
        if (c10 == 0) {
            k(bVar);
        } else {
            r(bVar);
        }
    }

    private boolean h(int i10) {
        int size = this.f4995c.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = this.f4995c.get(i11);
            int i12 = bVar.f5001a;
            if (i12 == 8) {
                if (n(bVar.f5004d, i11 + 1) == i10) {
                    return true;
                }
            } else if (i12 == 1) {
                int i13 = bVar.f5002b;
                int i14 = bVar.f5004d + i13;
                while (i13 < i14) {
                    if (n(i13, i11 + 1) == i10) {
                        return true;
                    }
                    i13++;
                }
                continue;
            } else {
                continue;
            }
        }
        return false;
    }

    private void k(b bVar) {
        int i10;
        int i11 = bVar.f5001a;
        if (i11 == 1 || i11 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int v9 = v(bVar.f5002b, i11);
        int i12 = bVar.f5002b;
        int i13 = bVar.f5001a;
        if (i13 == 2) {
            i10 = 0;
        } else if (i13 != 4) {
            throw new IllegalArgumentException("op should be remove or update." + bVar);
        } else {
            i10 = 1;
        }
        int i14 = 1;
        for (int i15 = 1; i15 < bVar.f5004d; i15++) {
            int v10 = v(bVar.f5002b + (i10 * i15), bVar.f5001a);
            int i16 = bVar.f5001a;
            if (i16 == 2 ? v10 == v9 : i16 == 4 && v10 == v9 + 1) {
                i14++;
            } else {
                b b10 = b(i16, v9, i14, bVar.f5003c);
                l(b10, i12);
                a(b10);
                if (bVar.f5001a == 4) {
                    i12 += i14;
                }
                v9 = v10;
                i14 = 1;
            }
        }
        Object obj = bVar.f5003c;
        a(bVar);
        if (i14 > 0) {
            b b11 = b(bVar.f5001a, v9, i14, obj);
            l(b11, i12);
            a(b11);
        }
    }

    private void r(b bVar) {
        this.f4995c.add(bVar);
        int i10 = bVar.f5001a;
        if (i10 == 1) {
            this.f4996d.g(bVar.f5002b, bVar.f5004d);
        } else if (i10 == 2) {
            this.f4996d.f(bVar.f5002b, bVar.f5004d);
        } else if (i10 == 4) {
            this.f4996d.c(bVar.f5002b, bVar.f5004d, bVar.f5003c);
        } else if (i10 == 8) {
            this.f4996d.a(bVar.f5002b, bVar.f5004d);
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    private int v(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        for (int size = this.f4995c.size() - 1; size >= 0; size--) {
            b bVar = this.f4995c.get(size);
            int i18 = bVar.f5001a;
            if (i18 == 8) {
                int i19 = bVar.f5002b;
                int i20 = bVar.f5004d;
                if (i19 < i20) {
                    i14 = i19;
                    i13 = i20;
                } else {
                    i13 = i19;
                    i14 = i20;
                }
                if (i10 < i14 || i10 > i13) {
                    if (i10 < i19) {
                        if (i11 == 1) {
                            bVar.f5002b = i19 + 1;
                            i15 = i20 + 1;
                        } else if (i11 == 2) {
                            bVar.f5002b = i19 - 1;
                            i15 = i20 - 1;
                        }
                        bVar.f5004d = i15;
                    }
                } else if (i14 == i19) {
                    if (i11 == 1) {
                        i17 = i20 + 1;
                    } else {
                        if (i11 == 2) {
                            i17 = i20 - 1;
                        }
                        i10++;
                    }
                    bVar.f5004d = i17;
                    i10++;
                } else {
                    if (i11 == 1) {
                        i16 = i19 + 1;
                    } else {
                        if (i11 == 2) {
                            i16 = i19 - 1;
                        }
                        i10--;
                    }
                    bVar.f5002b = i16;
                    i10--;
                }
            } else {
                int i21 = bVar.f5002b;
                if (i21 > i10) {
                    if (i11 == 1) {
                        i12 = i21 + 1;
                    } else if (i11 == 2) {
                        i12 = i21 - 1;
                    }
                    bVar.f5002b = i12;
                } else if (i18 == 1) {
                    i10 -= bVar.f5004d;
                } else if (i18 == 2) {
                    i10 += bVar.f5004d;
                }
            }
        }
        for (int size2 = this.f4995c.size() - 1; size2 >= 0; size2--) {
            b bVar2 = this.f4995c.get(size2);
            if (bVar2.f5001a == 8) {
                int i22 = bVar2.f5004d;
                if (i22 != bVar2.f5002b && i22 >= 0) {
                }
                this.f4995c.remove(size2);
                a(bVar2);
            } else {
                if (bVar2.f5004d > 0) {
                }
                this.f4995c.remove(size2);
                a(bVar2);
            }
        }
        return i10;
    }

    @Override // androidx.recyclerview.widget.h.a
    public void a(b bVar) {
        if (this.f4998f) {
            return;
        }
        bVar.f5003c = null;
        this.f4993a.a(bVar);
    }

    @Override // androidx.recyclerview.widget.h.a
    public b b(int i10, int i11, int i12, Object obj) {
        b b10 = this.f4993a.b();
        if (b10 == null) {
            return new b(i10, i11, i12, obj);
        }
        b10.f5001a = i10;
        b10.f5002b = i11;
        b10.f5004d = i12;
        b10.f5003c = obj;
        return b10;
    }

    public int e(int i10) {
        int size = this.f4994b.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = this.f4994b.get(i11);
            int i12 = bVar.f5001a;
            if (i12 != 1) {
                if (i12 == 2) {
                    int i13 = bVar.f5002b;
                    if (i13 <= i10) {
                        int i14 = bVar.f5004d;
                        if (i13 + i14 > i10) {
                            return -1;
                        }
                        i10 -= i14;
                    } else {
                        continue;
                    }
                } else if (i12 == 8) {
                    int i15 = bVar.f5002b;
                    if (i15 == i10) {
                        i10 = bVar.f5004d;
                    } else {
                        if (i15 < i10) {
                            i10--;
                        }
                        if (bVar.f5004d <= i10) {
                            i10++;
                        }
                    }
                }
            } else if (bVar.f5002b <= i10) {
                i10 += bVar.f5004d;
            }
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i() {
        int size = this.f4995c.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f4996d.d(this.f4995c.get(i10));
        }
        t(this.f4995c);
        this.f5000h = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j() {
        i();
        int size = this.f4994b.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = this.f4994b.get(i10);
            int i11 = bVar.f5001a;
            if (i11 == 1) {
                this.f4996d.d(bVar);
                this.f4996d.g(bVar.f5002b, bVar.f5004d);
            } else if (i11 == 2) {
                this.f4996d.d(bVar);
                this.f4996d.h(bVar.f5002b, bVar.f5004d);
            } else if (i11 == 4) {
                this.f4996d.d(bVar);
                this.f4996d.c(bVar.f5002b, bVar.f5004d, bVar.f5003c);
            } else if (i11 == 8) {
                this.f4996d.d(bVar);
                this.f4996d.a(bVar.f5002b, bVar.f5004d);
            }
            Runnable runnable = this.f4997e;
            if (runnable != null) {
                runnable.run();
            }
        }
        t(this.f4994b);
        this.f5000h = 0;
    }

    void l(b bVar, int i10) {
        this.f4996d.b(bVar);
        int i11 = bVar.f5001a;
        if (i11 == 2) {
            this.f4996d.h(i10, bVar.f5004d);
        } else if (i11 != 4) {
            throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
        } else {
            this.f4996d.c(i10, bVar.f5004d, bVar.f5003c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int m(int i10) {
        return n(i10, 0);
    }

    int n(int i10, int i11) {
        int size = this.f4995c.size();
        while (i11 < size) {
            b bVar = this.f4995c.get(i11);
            int i12 = bVar.f5001a;
            if (i12 == 8) {
                int i13 = bVar.f5002b;
                if (i13 == i10) {
                    i10 = bVar.f5004d;
                } else {
                    if (i13 < i10) {
                        i10--;
                    }
                    if (bVar.f5004d <= i10) {
                        i10++;
                    }
                }
            } else {
                int i14 = bVar.f5002b;
                if (i14 > i10) {
                    continue;
                } else if (i12 == 2) {
                    int i15 = bVar.f5004d;
                    if (i10 < i14 + i15) {
                        return -1;
                    }
                    i10 -= i15;
                } else if (i12 == 1) {
                    i10 += bVar.f5004d;
                }
            }
            i11++;
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean o(int i10) {
        return (i10 & this.f5000h) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean p() {
        return this.f4994b.size() > 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean q() {
        return (this.f4995c.isEmpty() || this.f4994b.isEmpty()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s() {
        this.f4999g.b(this.f4994b);
        int size = this.f4994b.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = this.f4994b.get(i10);
            int i11 = bVar.f5001a;
            if (i11 == 1) {
                c(bVar);
            } else if (i11 == 2) {
                f(bVar);
            } else if (i11 == 4) {
                g(bVar);
            } else if (i11 == 8) {
                d(bVar);
            }
            Runnable runnable = this.f4997e;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f4994b.clear();
    }

    void t(List<b> list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            a(list.get(i10));
        }
        list.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u() {
        t(this.f4994b);
        t(this.f4995c);
        this.f5000h = 0;
    }
}
