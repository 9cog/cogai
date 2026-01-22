package defpackage;

import android.os.Trace;
import android.support.v7.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: jp  reason: default package */
/* loaded from: classes.dex */
public final class jp implements Runnable {
    public static final ThreadLocal a = new ThreadLocal();
    static final Comparator b = new jm();
    long d;
    public long e;
    public final ArrayList c = new ArrayList();
    private final ArrayList f = new ArrayList();

    private static final lk b(RecyclerView recyclerView, int i, long j) {
        int c = recyclerView.h.c();
        for (int i2 = 0; i2 < c; i2++) {
            lk g = RecyclerView.g(recyclerView.h.f(i2));
            if (g.c == i && !g.t()) {
                return null;
            }
        }
        la laVar = recyclerView.e;
        if (j == Long.MAX_VALUE) {
            try {
                if (Trace.isEnabled()) {
                    Trace.beginSection("RV Prefetch forced - needed next frame");
                }
            } finally {
                recyclerView.O(false);
                Trace.endSection();
            }
        }
        recyclerView.M();
        lk o = laVar.o(i, j);
        if (o != null) {
            if (o.s() && !o.t()) {
                laVar.j(o.a);
            } else {
                laVar.c(o, false);
            }
        }
        return o;
    }

    public final void a(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.s && this.d == 0) {
            this.d = RecyclerView.ak();
            recyclerView.post(this);
        }
        jn jnVar = recyclerView.J;
        jnVar.a = i;
        jnVar.b = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x00d2, code lost:
        continue;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        jo joVar;
        RecyclerView recyclerView;
        long j;
        WeakReference weakReference;
        RecyclerView recyclerView2;
        String str;
        jo joVar2;
        boolean z;
        long j2 = 0;
        try {
            Trace.beginSection("RV Prefetch");
            if (!this.c.isEmpty()) {
                int size = this.c.size();
                long j3 = 0;
                for (int i = 0; i < size; i++) {
                    try {
                        RecyclerView recyclerView3 = (RecyclerView) this.c.get(i);
                        if (recyclerView3.getWindowVisibility() == 0) {
                            j3 = Math.max(recyclerView3.getDrawingTime(), j3);
                        }
                    } catch (Throwable th) {
                        th = th;
                        this.d = j2;
                        Trace.endSection();
                        throw th;
                    }
                }
                if (j3 != 0) {
                    long nanos = TimeUnit.MILLISECONDS.toNanos(j3) + this.e;
                    int size2 = this.c.size();
                    int i2 = 0;
                    for (int i3 = 0; i3 < size2; i3++) {
                        RecyclerView recyclerView4 = (RecyclerView) this.c.get(i3);
                        if (recyclerView4.getWindowVisibility() == 0) {
                            recyclerView4.J.c(recyclerView4, false);
                            i2 += recyclerView4.J.d;
                        }
                    }
                    this.f.ensureCapacity(i2);
                    int i4 = 0;
                    int i5 = 0;
                    while (i4 < size2) {
                        RecyclerView recyclerView5 = (RecyclerView) this.c.get(i4);
                        if (recyclerView5.getWindowVisibility() == 0) {
                            jn jnVar = recyclerView5.J;
                            int abs = Math.abs(jnVar.a) + Math.abs(jnVar.b);
                            int i6 = 0;
                            while (true) {
                                int i7 = jnVar.d;
                                if (i6 < i7 + i7) {
                                    if (i5 >= this.f.size()) {
                                        joVar2 = new jo();
                                        this.f.add(joVar2);
                                    } else {
                                        joVar2 = (jo) this.f.get(i5);
                                    }
                                    int[] iArr = jnVar.c;
                                    int i8 = iArr[i6 + 1];
                                    if (i8 <= abs) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    joVar2.a = z;
                                    joVar2.b = abs;
                                    joVar2.c = i8;
                                    joVar2.d = recyclerView5;
                                    joVar2.e = iArr[i6];
                                    i5++;
                                    i6 += 2;
                                    j2 = 0;
                                }
                            }
                        }
                        i4++;
                        j2 = 0;
                    }
                    Collections.sort(this.f, b);
                    for (int i9 = 0; i9 < this.f.size() && (recyclerView = (joVar = (jo) this.f.get(i9)).d) != null; i9++) {
                        if (true != joVar.a) {
                            j = nanos;
                        } else {
                            j = Long.MAX_VALUE;
                        }
                        lk b2 = b(recyclerView, joVar.e, j);
                        if (b2 != null && (weakReference = b2.b) != null && b2.s() && !b2.t() && (recyclerView2 = (RecyclerView) weakReference.get()) != null) {
                            if (recyclerView2.y && recyclerView2.h.c() != 0) {
                                recyclerView2.R();
                            }
                            jn jnVar2 = recyclerView2.J;
                            jnVar2.c(recyclerView2, true);
                            if (jnVar2.d != 0) {
                                if (nanos == Long.MAX_VALUE) {
                                    str = "RV Nested Prefetch";
                                } else {
                                    str = "RV Nested Prefetch forced - needed next frame";
                                }
                                Trace.beginSection(str);
                                lh lhVar = recyclerView2.K;
                                kp kpVar = recyclerView2.m;
                                lhVar.d = 1;
                                lhVar.e = kpVar.b();
                                lhVar.g = false;
                                lhVar.h = false;
                                lhVar.i = false;
                                int i10 = 0;
                                while (true) {
                                    int i11 = jnVar2.d;
                                    if (i10 >= i11 + i11) {
                                        break;
                                    }
                                    b(recyclerView2, jnVar2.c[i10], nanos);
                                    i10 += 2;
                                }
                                Trace.endSection();
                            }
                        }
                        joVar.a = false;
                        joVar.b = 0;
                        joVar.c = 0;
                        joVar.d = null;
                        joVar.e = 0;
                    }
                    j2 = 0;
                }
            }
            this.d = j2;
            Trace.endSection();
        } catch (Throwable th2) {
            th = th2;
            j2 = 0;
        }
    }
}
