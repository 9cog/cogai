package defpackage;

import java.util.Map;
/* compiled from: PG */
/* renamed from: lhe  reason: default package */
/* loaded from: classes.dex */
final class lhe extends lgq {
    final /* synthetic */ lgq a;

    public lhe(lgq lgqVar) {
        this.a = lgqVar;
    }

    @Override // defpackage.lgh
    public final boolean bs() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return ((Map.Entry) this.a.get(i)).getValue();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // defpackage.lgq, defpackage.lgh
    public Object writeReplace() {
        return super.writeReplace();
    }
}
