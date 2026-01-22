package defpackage;

import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lgn  reason: default package */
/* loaded from: classes.dex */
public final class lgn extends lgq {
    private final transient lgq a;

    public lgn(lgq lgqVar) {
        this.a = lgqVar;
    }

    private final int F(int i) {
        return (size() - 1) - i;
    }

    private final int G(int i) {
        return size() - i;
    }

    @Override // defpackage.lgq
    public final lgq b(int i, int i2) {
        hgz.al(i, i2, size());
        return this.a.subList(G(i2), G(i)).bv();
    }

    @Override // defpackage.lgh
    public final boolean bs() {
        return this.a.bs();
    }

    @Override // defpackage.lgq
    public final lgq bv() {
        return this.a;
    }

    @Override // defpackage.lgq, defpackage.lgh, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.a.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        hgz.as(i, size());
        return this.a.get(F(i));
    }

    @Override // defpackage.lgq, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.a.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return F(lastIndexOf);
        }
        return -1;
    }

    @Override // defpackage.lgq, java.util.List
    public final int lastIndexOf(Object obj) {
        int indexOf = this.a.indexOf(obj);
        if (indexOf >= 0) {
            return F(indexOf);
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // defpackage.lgq, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i, int i2) {
        return subList(i, i2);
    }

    @Override // defpackage.lgq, defpackage.lgh
    public Object writeReplace() {
        return super.writeReplace();
    }
}
