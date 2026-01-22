package r3;

import java.util.AbstractMap;
/* loaded from: classes.dex */
final class sc extends mc {

    /* renamed from: g  reason: collision with root package name */
    final /* synthetic */ tc f14724g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public sc(tc tcVar) {
        this.f14724g = tcVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        int i11;
        Object[] objArr;
        Object[] objArr2;
        i11 = this.f14724g.f14796i;
        f4.a(i10, i11, "index");
        tc tcVar = this.f14724g;
        objArr = tcVar.f14795h;
        int i12 = i10 + i10;
        Object obj = objArr[i12];
        obj.getClass();
        objArr2 = tcVar.f14795h;
        Object obj2 = objArr2[i12 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        int i10;
        i10 = this.f14724g.f14796i;
        return i10;
    }
}
