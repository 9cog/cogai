package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class e implements Runnable {

    /* renamed from: i  reason: collision with root package name */
    static final ThreadLocal<e> f5092i = new ThreadLocal<>();

    /* renamed from: j  reason: collision with root package name */
    static Comparator<c> f5093j = new a();

    /* renamed from: f  reason: collision with root package name */
    long f5095f;

    /* renamed from: g  reason: collision with root package name */
    long f5096g;

    /* renamed from: e  reason: collision with root package name */
    ArrayList<RecyclerView> f5094e = new ArrayList<>();

    /* renamed from: h  reason: collision with root package name */
    private ArrayList<c> f5097h = new ArrayList<>();

    /* loaded from: classes.dex */
    static class a implements Comparator<c> {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(c cVar, c cVar2) {
            RecyclerView recyclerView = cVar.f5105d;
            if ((recyclerView == null) != (cVar2.f5105d == null)) {
                return recyclerView == null ? 1 : -1;
            }
            boolean z9 = cVar.f5102a;
            if (z9 != cVar2.f5102a) {
                return z9 ? -1 : 1;
            }
            int i10 = cVar2.f5103b - cVar.f5103b;
            if (i10 != 0) {
                return i10;
            }
            int i11 = cVar.f5104c - cVar2.f5104c;
            if (i11 != 0) {
                return i11;
            }
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SuppressLint({"VisibleForTests"})
    /* loaded from: classes.dex */
    public static class b implements RecyclerView.o.c {

        /* renamed from: a  reason: collision with root package name */
        int f5098a;

        /* renamed from: b  reason: collision with root package name */
        int f5099b;

        /* renamed from: c  reason: collision with root package name */
        int[] f5100c;

        /* renamed from: d  reason: collision with root package name */
        int f5101d;

        @Override // androidx.recyclerview.widget.RecyclerView.o.c
        public void a(int i10, int i11) {
            if (i10 < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i11 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i12 = this.f5101d * 2;
            int[] iArr = this.f5100c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f5100c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i12 >= iArr.length) {
                int[] iArr3 = new int[i12 * 2];
                this.f5100c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f5100c;
            iArr4[i12] = i10;
            iArr4[i12 + 1] = i11;
            this.f5101d++;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void b() {
            int[] iArr = this.f5100c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f5101d = 0;
        }

        void c(RecyclerView recyclerView, boolean z9) {
            this.f5101d = 0;
            int[] iArr = this.f5100c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.o oVar = recyclerView.f4813q;
            if (recyclerView.f4811p == null || oVar == null || !oVar.A0()) {
                return;
            }
            if (z9) {
                if (!recyclerView.f4795h.p()) {
                    oVar.u(recyclerView.f4811p.c(), this);
                }
            } else if (!recyclerView.l0()) {
                oVar.t(this.f5098a, this.f5099b, recyclerView.f4804l0, this);
            }
            int i10 = this.f5101d;
            if (i10 > oVar.f4906m) {
                oVar.f4906m = i10;
                oVar.f4907n = z9;
                recyclerView.f4791f.K();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean d(int i10) {
            if (this.f5100c != null) {
                int i11 = this.f5101d * 2;
                for (int i12 = 0; i12 < i11; i12 += 2) {
                    if (this.f5100c[i12] == i10) {
                        return true;
                    }
                }
            }
            return false;
        }

        void e(int i10, int i11) {
            this.f5098a = i10;
            this.f5099b = i11;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public boolean f5102a;

        /* renamed from: b  reason: collision with root package name */
        public int f5103b;

        /* renamed from: c  reason: collision with root package name */
        public int f5104c;

        /* renamed from: d  reason: collision with root package name */
        public RecyclerView f5105d;

        /* renamed from: e  reason: collision with root package name */
        public int f5106e;

        c() {
        }

        public void a() {
            this.f5102a = false;
            this.f5103b = 0;
            this.f5104c = 0;
            this.f5105d = null;
            this.f5106e = 0;
        }
    }

    private void b() {
        c cVar;
        int size = this.f5094e.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            RecyclerView recyclerView = this.f5094e.get(i11);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.f4802k0.c(recyclerView, false);
                i10 += recyclerView.f4802k0.f5101d;
            }
        }
        this.f5097h.ensureCapacity(i10);
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            RecyclerView recyclerView2 = this.f5094e.get(i13);
            if (recyclerView2.getWindowVisibility() == 0) {
                b bVar = recyclerView2.f4802k0;
                int abs = Math.abs(bVar.f5098a) + Math.abs(bVar.f5099b);
                for (int i14 = 0; i14 < bVar.f5101d * 2; i14 += 2) {
                    if (i12 >= this.f5097h.size()) {
                        cVar = new c();
                        this.f5097h.add(cVar);
                    } else {
                        cVar = this.f5097h.get(i12);
                    }
                    int[] iArr = bVar.f5100c;
                    int i15 = iArr[i14 + 1];
                    cVar.f5102a = i15 <= abs;
                    cVar.f5103b = abs;
                    cVar.f5104c = i15;
                    cVar.f5105d = recyclerView2;
                    cVar.f5106e = iArr[i14];
                    i12++;
                }
            }
        }
        Collections.sort(this.f5097h, f5093j);
    }

    private void c(c cVar, long j10) {
        RecyclerView.d0 i10 = i(cVar.f5105d, cVar.f5106e, cVar.f5102a ? Long.MAX_VALUE : j10);
        if (i10 == null || i10.f4862b == null || !i10.s() || i10.t()) {
            return;
        }
        h(i10.f4862b.get(), j10);
    }

    private void d(long j10) {
        for (int i10 = 0; i10 < this.f5097h.size(); i10++) {
            c cVar = this.f5097h.get(i10);
            if (cVar.f5105d == null) {
                return;
            }
            c(cVar, j10);
            cVar.a();
        }
    }

    static boolean e(RecyclerView recyclerView, int i10) {
        int j10 = recyclerView.f4797i.j();
        for (int i11 = 0; i11 < j10; i11++) {
            RecyclerView.d0 f02 = RecyclerView.f0(recyclerView.f4797i.i(i11));
            if (f02.f4863c == i10 && !f02.t()) {
                return true;
            }
        }
        return false;
    }

    private void h(RecyclerView recyclerView, long j10) {
        if (recyclerView == null) {
            return;
        }
        if (recyclerView.H && recyclerView.f4797i.j() != 0) {
            recyclerView.T0();
        }
        b bVar = recyclerView.f4802k0;
        bVar.c(recyclerView, true);
        if (bVar.f5101d != 0) {
            try {
                androidx.core.os.o.a("RV Nested Prefetch");
                recyclerView.f4804l0.f(recyclerView.f4811p);
                for (int i10 = 0; i10 < bVar.f5101d * 2; i10 += 2) {
                    i(recyclerView, bVar.f5100c[i10], j10);
                }
            } finally {
                androidx.core.os.o.b();
            }
        }
    }

    private RecyclerView.d0 i(RecyclerView recyclerView, int i10, long j10) {
        if (e(recyclerView, i10)) {
            return null;
        }
        RecyclerView.v vVar = recyclerView.f4791f;
        try {
            recyclerView.F0();
            RecyclerView.d0 I = vVar.I(i10, false, j10);
            if (I != null) {
                if (!I.s() || I.t()) {
                    vVar.a(I, false);
                } else {
                    vVar.B(I.f4861a);
                }
            }
            return I;
        } finally {
            recyclerView.H0(false);
        }
    }

    public void a(RecyclerView recyclerView) {
        this.f5094e.add(recyclerView);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(RecyclerView recyclerView, int i10, int i11) {
        if (recyclerView.isAttachedToWindow() && this.f5095f == 0) {
            this.f5095f = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.f4802k0.e(i10, i11);
    }

    void g(long j10) {
        b();
        d(j10);
    }

    public void j(RecyclerView recyclerView) {
        this.f5094e.remove(recyclerView);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            androidx.core.os.o.a("RV Prefetch");
            if (!this.f5094e.isEmpty()) {
                int size = this.f5094e.size();
                long j10 = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    RecyclerView recyclerView = this.f5094e.get(i10);
                    if (recyclerView.getWindowVisibility() == 0) {
                        j10 = Math.max(recyclerView.getDrawingTime(), j10);
                    }
                }
                if (j10 != 0) {
                    g(TimeUnit.MILLISECONDS.toNanos(j10) + this.f5096g);
                }
            }
        } finally {
            this.f5095f = 0L;
            androidx.core.os.o.b();
        }
    }
}
