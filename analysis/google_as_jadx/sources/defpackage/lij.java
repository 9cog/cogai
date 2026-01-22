package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lij  reason: default package */
/* loaded from: classes.dex */
public abstract class lij extends lhz {
    @Override // defpackage.lhz
    public final lgq D() {
        return new lii(this);
    }

    public abstract Object a(int i);

    @Override // defpackage.lhz, defpackage.lgh, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    /* renamed from: br */
    public lnq iterator() {
        return w().listIterator();
    }

    @Override // defpackage.lhz, defpackage.lgh
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // defpackage.lgh
    public final int y(Object[] objArr, int i) {
        return w().y(objArr, i);
    }
}
