package p3;

import java.util.AbstractMap;
/* loaded from: classes.dex */
final class u extends n {

    /* renamed from: h  reason: collision with root package name */
    final /* synthetic */ v f12579h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public u(v vVar) {
        this.f12579h = vVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        int i11;
        Object[] objArr;
        Object[] objArr2;
        i11 = this.f12579h.f12582i;
        d.a(i10, i11, "index");
        v vVar = this.f12579h;
        objArr = vVar.f12581h;
        int i12 = i10 + i10;
        Object obj = objArr[i12];
        obj.getClass();
        objArr2 = vVar.f12581h;
        Object obj2 = objArr2[i12 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        int i10;
        i10 = this.f12579h.f12582i;
        return i10;
    }
}
