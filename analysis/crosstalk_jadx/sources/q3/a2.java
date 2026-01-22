package q3;

import java.util.AbstractMap;
/* loaded from: classes.dex */
final class a2 extends k1 {

    /* renamed from: h  reason: collision with root package name */
    final /* synthetic */ b2 f12804h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a2(b2 b2Var) {
        this.f12804h = b2Var;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        int i11;
        Object[] objArr;
        Object[] objArr2;
        i11 = this.f12804h.f12851i;
        w.a(i10, i11, "index");
        b2 b2Var = this.f12804h;
        objArr = b2Var.f12850h;
        int i12 = i10 + i10;
        Object obj = objArr[i12];
        obj.getClass();
        objArr2 = b2Var.f12850h;
        Object obj2 = objArr2[i12 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        int i10;
        i10 = this.f12804h.f12851i;
        return i10;
    }
}
