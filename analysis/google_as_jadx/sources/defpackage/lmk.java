package defpackage;
/* compiled from: PG */
/* renamed from: lmk  reason: default package */
/* loaded from: classes.dex */
final class lmk extends lij {
    final /* synthetic */ lmm a;

    public lmk(lmm lmmVar) {
        this.a = lmmVar;
    }

    @Override // defpackage.lij
    public final /* bridge */ /* synthetic */ Object a(int i) {
        return this.a.l(i);
    }

    @Override // defpackage.lgh
    public final boolean bs() {
        return false;
    }

    @Override // defpackage.lgh, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof lnk) {
            lnk lnkVar = (lnk) obj;
            Object a = this.a.a(lnkVar.b(), lnkVar.a());
            if (a != null && a.equals(lnkVar.c())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.a.i();
    }

    @Override // defpackage.lij, defpackage.lhz, defpackage.lgh
    public Object writeReplace() {
        return super.writeReplace();
    }
}
