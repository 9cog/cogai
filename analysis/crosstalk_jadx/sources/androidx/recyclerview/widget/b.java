package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    final InterfaceC0064b f5005a;

    /* renamed from: b  reason: collision with root package name */
    final a f5006b = new a();

    /* renamed from: c  reason: collision with root package name */
    final List<View> f5007c = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        long f5008a = 0;

        /* renamed from: b  reason: collision with root package name */
        a f5009b;

        a() {
        }

        private void c() {
            if (this.f5009b == null) {
                this.f5009b = new a();
            }
        }

        void a(int i10) {
            if (i10 < 64) {
                this.f5008a &= ~(1 << i10);
                return;
            }
            a aVar = this.f5009b;
            if (aVar != null) {
                aVar.a(i10 - 64);
            }
        }

        int b(int i10) {
            a aVar = this.f5009b;
            return aVar == null ? i10 >= 64 ? Long.bitCount(this.f5008a) : Long.bitCount(this.f5008a & ((1 << i10) - 1)) : i10 < 64 ? Long.bitCount(this.f5008a & ((1 << i10) - 1)) : aVar.b(i10 - 64) + Long.bitCount(this.f5008a);
        }

        boolean d(int i10) {
            if (i10 < 64) {
                return (this.f5008a & (1 << i10)) != 0;
            }
            c();
            return this.f5009b.d(i10 - 64);
        }

        void e(int i10, boolean z9) {
            if (i10 >= 64) {
                c();
                this.f5009b.e(i10 - 64, z9);
                return;
            }
            long j10 = this.f5008a;
            boolean z10 = (Long.MIN_VALUE & j10) != 0;
            long j11 = (1 << i10) - 1;
            this.f5008a = ((j10 & (~j11)) << 1) | (j10 & j11);
            if (z9) {
                h(i10);
            } else {
                a(i10);
            }
            if (z10 || this.f5009b != null) {
                c();
                this.f5009b.e(0, z10);
            }
        }

        boolean f(int i10) {
            if (i10 >= 64) {
                c();
                return this.f5009b.f(i10 - 64);
            }
            long j10 = 1 << i10;
            long j11 = this.f5008a;
            boolean z9 = (j11 & j10) != 0;
            long j12 = j11 & (~j10);
            this.f5008a = j12;
            long j13 = j10 - 1;
            this.f5008a = (j12 & j13) | Long.rotateRight((~j13) & j12, 1);
            a aVar = this.f5009b;
            if (aVar != null) {
                if (aVar.d(0)) {
                    h(63);
                }
                this.f5009b.f(0);
            }
            return z9;
        }

        void g() {
            this.f5008a = 0L;
            a aVar = this.f5009b;
            if (aVar != null) {
                aVar.g();
            }
        }

        void h(int i10) {
            if (i10 < 64) {
                this.f5008a |= 1 << i10;
                return;
            }
            c();
            this.f5009b.h(i10 - 64);
        }

        public String toString() {
            if (this.f5009b == null) {
                return Long.toBinaryString(this.f5008a);
            }
            return this.f5009b.toString() + "xx" + Long.toBinaryString(this.f5008a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.recyclerview.widget.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0064b {
        View a(int i10);

        void b(View view);

        int c();

        void d();

        int e(View view);

        RecyclerView.d0 f(View view);

        void g(int i10);

        void h(View view);

        void i(View view, int i10);

        void j(int i10);

        void k(View view, int i10, ViewGroup.LayoutParams layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(InterfaceC0064b interfaceC0064b) {
        this.f5005a = interfaceC0064b;
    }

    private int h(int i10) {
        if (i10 < 0) {
            return -1;
        }
        int c10 = this.f5005a.c();
        int i11 = i10;
        while (i11 < c10) {
            int b10 = i10 - (i11 - this.f5006b.b(i11));
            if (b10 == 0) {
                while (this.f5006b.d(i11)) {
                    i11++;
                }
                return i11;
            }
            i11 += b10;
        }
        return -1;
    }

    private void l(View view) {
        this.f5007c.add(view);
        this.f5005a.b(view);
    }

    private boolean t(View view) {
        if (this.f5007c.remove(view)) {
            this.f5005a.h(view);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(View view, int i10, boolean z9) {
        int c10 = i10 < 0 ? this.f5005a.c() : h(i10);
        this.f5006b.e(c10, z9);
        if (z9) {
            l(view);
        }
        this.f5005a.i(view, c10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(View view, boolean z9) {
        a(view, -1, z9);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(View view, int i10, ViewGroup.LayoutParams layoutParams, boolean z9) {
        int c10 = i10 < 0 ? this.f5005a.c() : h(i10);
        this.f5006b.e(c10, z9);
        if (z9) {
            l(view);
        }
        this.f5005a.k(view, c10, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(int i10) {
        int h10 = h(i10);
        this.f5006b.f(h10);
        this.f5005a.g(h10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View e(int i10) {
        int size = this.f5007c.size();
        for (int i11 = 0; i11 < size; i11++) {
            View view = this.f5007c.get(i11);
            RecyclerView.d0 f10 = this.f5005a.f(view);
            if (f10.m() == i10 && !f10.t() && !f10.v()) {
                return view;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View f(int i10) {
        return this.f5005a.a(h(i10));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int g() {
        return this.f5005a.c() - this.f5007c.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View i(int i10) {
        return this.f5005a.a(i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int j() {
        return this.f5005a.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(View view) {
        int e10 = this.f5005a.e(view);
        if (e10 >= 0) {
            this.f5006b.h(e10);
            l(view);
            return;
        }
        throw new IllegalArgumentException("view is not a child, cannot hide " + view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int m(View view) {
        int e10 = this.f5005a.e(view);
        if (e10 == -1 || this.f5006b.d(e10)) {
            return -1;
        }
        return e10 - this.f5006b.b(e10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean n(View view) {
        return this.f5007c.contains(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o() {
        this.f5006b.g();
        for (int size = this.f5007c.size() - 1; size >= 0; size--) {
            this.f5005a.h(this.f5007c.get(size));
            this.f5007c.remove(size);
        }
        this.f5005a.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p(View view) {
        int e10 = this.f5005a.e(view);
        if (e10 < 0) {
            return;
        }
        if (this.f5006b.f(e10)) {
            t(view);
        }
        this.f5005a.j(e10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q(int i10) {
        int h10 = h(i10);
        View a10 = this.f5005a.a(h10);
        if (a10 == null) {
            return;
        }
        if (this.f5006b.f(h10)) {
            t(a10);
        }
        this.f5005a.j(h10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean r(View view) {
        int e10 = this.f5005a.e(view);
        if (e10 == -1) {
            t(view);
            return true;
        } else if (this.f5006b.d(e10)) {
            this.f5006b.f(e10);
            t(view);
            this.f5005a.j(e10);
            return true;
        } else {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(View view) {
        int e10 = this.f5005a.e(view);
        if (e10 < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        } else if (this.f5006b.d(e10)) {
            this.f5006b.a(e10);
            t(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public String toString() {
        return this.f5006b.toString() + ", hidden list:" + this.f5007c.size();
    }
}
