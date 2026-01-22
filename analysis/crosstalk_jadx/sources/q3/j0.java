package q3;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class j0 extends h0 implements List {

    /* renamed from: j  reason: collision with root package name */
    final /* synthetic */ k0 f13173j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(k0 k0Var, Object obj, List list, h0 h0Var) {
        super(k0Var, obj, list, h0Var);
        this.f13173j = k0Var;
    }

    @Override // java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        zzb();
        boolean isEmpty = this.f13103f.isEmpty();
        ((List) this.f13103f).add(i10, obj);
        k0 k0Var = this.f13173j;
        i11 = k0Var.f13211h;
        k0Var.f13211h = i11 + 1;
        if (isEmpty) {
            g();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i10, Collection collection) {
        int i11;
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean addAll = ((List) this.f13103f).addAll(i10, collection);
        if (addAll) {
            int size2 = this.f13103f.size();
            k0 k0Var = this.f13173j;
            i11 = k0Var.f13211h;
            k0Var.f13211h = i11 + (size2 - size);
            if (size == 0) {
                g();
                return true;
            }
            return addAll;
        }
        return addAll;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        zzb();
        return ((List) this.f13103f).get(i10);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        zzb();
        return ((List) this.f13103f).indexOf(obj);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        zzb();
        return ((List) this.f13103f).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        zzb();
        return new i0(this);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i10) {
        zzb();
        return new i0(this, i10);
    }

    @Override // java.util.List
    public final Object remove(int i10) {
        int i11;
        zzb();
        Object remove = ((List) this.f13103f).remove(i10);
        k0 k0Var = this.f13173j;
        i11 = k0Var.f13211h;
        k0Var.f13211h = i11 - 1;
        m();
        return remove;
    }

    @Override // java.util.List
    public final Object set(int i10, Object obj) {
        zzb();
        return ((List) this.f13103f).set(i10, obj);
    }

    @Override // java.util.List
    public final List subList(int i10, int i11) {
        zzb();
        k0 k0Var = this.f13173j;
        Object obj = this.f13102e;
        List subList = ((List) this.f13103f).subList(i10, i11);
        h0 h0Var = this.f13104g;
        if (h0Var == null) {
            h0Var = this;
        }
        return k0Var.k(obj, subList, h0Var);
    }
}
