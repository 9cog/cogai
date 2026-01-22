package defpackage;

import java.util.AbstractList;
/* compiled from: PG */
/* renamed from: moh  reason: default package */
/* loaded from: classes.dex */
public final class moh extends AbstractList {
    private final mof a;
    private final mog b;

    public moh(mof mofVar, mog mogVar) {
        this.a = mofVar;
        this.b = mogVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return this.b.a(this.a.e(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }
}
