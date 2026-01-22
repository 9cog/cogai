package defpackage;
/* compiled from: PG */
/* renamed from: lml  reason: default package */
/* loaded from: classes.dex */
final class lml extends lgq {
    final /* synthetic */ lmm a;

    public lml(lmm lmmVar) {
        this.a = lmmVar;
    }

    @Override // defpackage.lgh
    public final boolean bs() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return this.a.m(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.i();
    }

    @Override // defpackage.lgq, defpackage.lgh
    public Object writeReplace() {
        return super.writeReplace();
    }
}
