package q3;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
/* loaded from: classes.dex */
abstract class w0 implements Iterator {

    /* renamed from: e  reason: collision with root package name */
    int f13795e;

    /* renamed from: f  reason: collision with root package name */
    int f13796f;

    /* renamed from: g  reason: collision with root package name */
    int f13797g;

    /* renamed from: h  reason: collision with root package name */
    final /* synthetic */ a1 f13798h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ w0(a1 a1Var, v0 v0Var) {
        int i10;
        this.f13798h = a1Var;
        i10 = a1Var.f12799i;
        this.f13795e = i10;
        this.f13796f = a1Var.e();
        this.f13797g = -1;
    }

    private final void c() {
        int i10;
        i10 = this.f13798h.f12799i;
        if (i10 != this.f13795e) {
            throw new ConcurrentModificationException();
        }
    }

    abstract Object b(int i10);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f13796f >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        c();
        if (hasNext()) {
            int i10 = this.f13796f;
            this.f13797g = i10;
            Object b10 = b(i10);
            this.f13796f = this.f13798h.f(this.f13796f);
            return b10;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        c();
        w.e(this.f13797g >= 0, "no calls to next() since the last call to remove()");
        this.f13795e += 32;
        a1 a1Var = this.f13798h;
        int i10 = this.f13797g;
        Object[] objArr = a1Var.f12797g;
        objArr.getClass();
        a1Var.remove(objArr[i10]);
        this.f13796f--;
        this.f13797g = -1;
    }
}
