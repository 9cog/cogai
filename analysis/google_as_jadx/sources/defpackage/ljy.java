package defpackage;
/* compiled from: PG */
/* renamed from: ljy  reason: default package */
/* loaded from: classes.dex */
class ljy extends ljf implements lkl {
    public volatile lkm c;

    public ljy(Object obj, int i) {
        super(obj, i);
        this.c = lkp.a;
    }

    @Override // defpackage.ljl
    public final Object d() {
        return this.c.get();
    }

    @Override // defpackage.lkl
    public final lkm e() {
        return this.c;
    }
}
