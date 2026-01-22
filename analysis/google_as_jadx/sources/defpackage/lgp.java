package defpackage;

import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lgp  reason: default package */
/* loaded from: classes.dex */
public final class lgp extends lgq {
    final transient int a;
    final transient int b;
    final /* synthetic */ lgq c;

    public lgp(lgq lgqVar, int i, int i2) {
        this.c = lgqVar;
        this.a = i;
        this.b = i2;
    }

    @Override // defpackage.lgh
    public final int A() {
        return this.c.A() + this.a;
    }

    @Override // defpackage.lgh
    public final Object[] B() {
        return this.c.B();
    }

    @Override // defpackage.lgq
    public final lgq b(int i, int i2) {
        hgz.al(i, i2, this.b);
        int i3 = this.a;
        return this.c.subList(i + i3, i2 + i3);
    }

    @Override // defpackage.lgh
    public final boolean bs() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        hgz.as(i, this.b);
        return this.c.get(i + this.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b;
    }

    @Override // defpackage.lgq, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i, int i2) {
        return subList(i, i2);
    }

    @Override // defpackage.lgq, defpackage.lgh
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // defpackage.lgh
    public final int z() {
        return this.c.A() + this.a + this.b;
    }
}
