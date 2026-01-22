package k8;

import i8.o2;
import java.util.concurrent.atomic.AtomicReferenceArray;
import n8.e0;
import n8.h0;
import n8.z;
import o7.r;
/* loaded from: classes.dex */
public final class i<E> extends e0<i<E>> {

    /* renamed from: i  reason: collision with root package name */
    private final b<E> f11420i;

    /* renamed from: j  reason: collision with root package name */
    private final AtomicReferenceArray f11421j;

    public i(long j10, i<E> iVar, b<E> bVar, int i10) {
        super(j10, iVar, i10);
        this.f11420i = bVar;
        this.f11421j = new AtomicReferenceArray(c.f11394b * 2);
    }

    private final void z(int i10, Object obj) {
        this.f11421j.lazySet(i10 * 2, obj);
    }

    public final void A(int i10, Object obj) {
        this.f11421j.set((i10 * 2) + 1, obj);
    }

    public final void B(int i10, E e10) {
        z(i10, e10);
    }

    @Override // n8.e0
    public int n() {
        return c.f11394b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0063, code lost:
        s(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0066, code lost:
        if (r0 == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0068, code lost:
        r4 = u().f11382c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x006e, code lost:
        if (r4 == null) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0070, code lost:
        n8.z.b(r4, r5, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0073, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:?, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:?, code lost:
        return;
     */
    @Override // n8.e0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void o(int i10, Throwable th, q7.g gVar) {
        y7.l<E, r> lVar;
        h0 h0Var;
        h0 h0Var2;
        h0 h0Var3;
        h0 h0Var4;
        h0 h0Var5;
        int i11 = c.f11394b;
        boolean z9 = i10 >= i11;
        if (z9) {
            i10 -= i11;
        }
        E v9 = v(i10);
        while (true) {
            Object w9 = w(i10);
            if (!(w9 instanceof o2) && !(w9 instanceof p)) {
                h0Var = c.f11402j;
                if (w9 == h0Var) {
                    break;
                }
                h0Var2 = c.f11403k;
                if (w9 == h0Var2) {
                    break;
                }
                h0Var3 = c.f11399g;
                if (w9 != h0Var3) {
                    h0Var4 = c.f11398f;
                    if (w9 != h0Var4) {
                        h0Var5 = c.f11401i;
                        if (w9 == h0Var5 || w9 == c.f11396d || w9 == c.z()) {
                            return;
                        }
                        throw new IllegalStateException(("unexpected state: " + w9).toString());
                    }
                } else {
                    continue;
                }
            } else {
                if (r(i10, w9, z9 ? c.f11402j : c.f11403k)) {
                    s(i10);
                    x(i10, !z9);
                    if (!z9 || (lVar = u().f11382c) == null) {
                        return;
                    }
                    z.b(lVar, v9, gVar);
                    return;
                }
            }
        }
    }

    public final boolean r(int i10, Object obj, Object obj2) {
        return h.a(this.f11421j, (i10 * 2) + 1, obj, obj2);
    }

    public final void s(int i10) {
        z(i10, null);
    }

    public final Object t(int i10, Object obj) {
        return this.f11421j.getAndSet((i10 * 2) + 1, obj);
    }

    public final b<E> u() {
        b<E> bVar = this.f11420i;
        kotlin.jvm.internal.k.b(bVar);
        return bVar;
    }

    public final E v(int i10) {
        return (E) this.f11421j.get(i10 * 2);
    }

    public final Object w(int i10) {
        return this.f11421j.get((i10 * 2) + 1);
    }

    public final void x(int i10, boolean z9) {
        if (z9) {
            u().x0((this.f12117g * c.f11394b) + i10);
        }
        p();
    }

    public final E y(int i10) {
        E v9 = v(i10);
        s(i10);
        return v9;
    }
}
