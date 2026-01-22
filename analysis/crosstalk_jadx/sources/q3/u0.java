package q3;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
final class u0 extends AbstractSet {

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ a1 f13692e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public u0(a1 a1Var) {
        this.f13692e = a1Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f13692e.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        int q10;
        Map j10 = this.f13692e.j();
        if (j10 != null) {
            return j10.entrySet().contains(obj);
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            q10 = this.f13692e.q(entry.getKey());
            if (q10 != -1) {
                Object[] objArr = this.f13692e.f12798h;
                objArr.getClass();
                if (r.a(objArr[q10], entry.getValue())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        a1 a1Var = this.f13692e;
        Map j10 = a1Var.j();
        return j10 != null ? j10.entrySet().iterator() : new s0(a1Var);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int p10;
        int i10;
        Map j10 = this.f13692e.j();
        if (j10 != null) {
            return j10.entrySet().remove(obj);
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            a1 a1Var = this.f13692e;
            if (a1Var.o()) {
                return false;
            }
            p10 = a1Var.p();
            Object key = entry.getKey();
            Object value = entry.getValue();
            Object h10 = a1.h(this.f13692e);
            a1 a1Var2 = this.f13692e;
            int[] iArr = a1Var2.f12796f;
            iArr.getClass();
            Object[] objArr = a1Var2.f12797g;
            objArr.getClass();
            Object[] objArr2 = a1Var2.f12798h;
            objArr2.getClass();
            int b10 = b1.b(key, value, p10, h10, iArr, objArr, objArr2);
            if (b10 == -1) {
                return false;
            }
            this.f13692e.n(b10, p10);
            a1 a1Var3 = this.f13692e;
            i10 = a1Var3.f12800j;
            a1Var3.f12800j = i10 - 1;
            this.f13692e.l();
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f13692e.size();
    }
}
