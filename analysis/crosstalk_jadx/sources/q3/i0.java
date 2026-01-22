package q3;

import java.util.List;
import java.util.ListIterator;
/* loaded from: classes.dex */
final class i0 extends g0 implements ListIterator {

    /* renamed from: h  reason: collision with root package name */
    final /* synthetic */ j0 f13141h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(j0 j0Var) {
        super(j0Var);
        this.f13141h = j0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(j0 j0Var, int i10) {
        super(j0Var, ((List) j0Var.f13103f).listIterator(i10));
        this.f13141h = j0Var;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        int i10;
        boolean isEmpty = this.f13141h.isEmpty();
        b();
        ((ListIterator) this.f13062e).add(obj);
        k0 k0Var = this.f13141h.f13173j;
        i10 = k0Var.f13211h;
        k0Var.f13211h = i10 + 1;
        if (isEmpty) {
            this.f13141h.g();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        b();
        return ((ListIterator) this.f13062e).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        b();
        return ((ListIterator) this.f13062e).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        b();
        return ((ListIterator) this.f13062e).previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        b();
        return ((ListIterator) this.f13062e).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        b();
        ((ListIterator) this.f13062e).set(obj);
    }
}
