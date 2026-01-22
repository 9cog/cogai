package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;
/* loaded from: classes.dex */
final class k5 implements Iterator {

    /* renamed from: e  reason: collision with root package name */
    private final ArrayDeque f6586e;

    /* renamed from: f  reason: collision with root package name */
    private a2 f6587f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ k5(f2 f2Var, j5 j5Var) {
        a2 a2Var;
        f2 f2Var2;
        if (f2Var instanceof m5) {
            m5 m5Var = (m5) f2Var;
            ArrayDeque arrayDeque = new ArrayDeque(m5Var.v());
            this.f6586e = arrayDeque;
            arrayDeque.push(m5Var);
            f2Var2 = m5Var.f6594j;
            a2Var = c(f2Var2);
        } else {
            this.f6586e = null;
            a2Var = (a2) f2Var;
        }
        this.f6587f = a2Var;
    }

    private final a2 c(f2 f2Var) {
        while (f2Var instanceof m5) {
            m5 m5Var = (m5) f2Var;
            this.f6586e.push(m5Var);
            f2Var = m5Var.f6594j;
        }
        return (a2) f2Var;
    }

    @Override // java.util.Iterator
    /* renamed from: b */
    public final a2 next() {
        a2 a2Var;
        f2 f2Var;
        a2 a2Var2 = this.f6587f;
        if (a2Var2 != null) {
            do {
                ArrayDeque arrayDeque = this.f6586e;
                a2Var = null;
                if (arrayDeque == null || arrayDeque.isEmpty()) {
                    break;
                }
                f2Var = ((m5) this.f6586e.pop()).f6595k;
                a2Var = c(f2Var);
            } while (a2Var.s() == 0);
            this.f6587f = a2Var;
            return a2Var2;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6587f != null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
