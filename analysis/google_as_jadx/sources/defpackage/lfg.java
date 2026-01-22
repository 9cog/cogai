package defpackage;

import java.util.Comparator;
import java.util.NavigableSet;
/* compiled from: PG */
/* renamed from: lfg  reason: default package */
/* loaded from: classes.dex */
final class lfg extends lif {
    private final lif a;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public lfg(lif lifVar) {
        super(r0.a());
        lls lepVar;
        Comparator comparator = lifVar.b;
        if (comparator instanceof lls) {
            lepVar = (lls) comparator;
        } else {
            lepVar = new lep(comparator);
        }
        this.a = lifVar;
    }

    @Override // defpackage.lif
    public final lif bp() {
        return this.a;
    }

    @Override // defpackage.lif, java.util.NavigableSet
    /* renamed from: bq */
    public final lnq descendingIterator() {
        return this.a.iterator();
    }

    @Override // defpackage.lif, defpackage.lhz, defpackage.lgh, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    /* renamed from: br */
    public final lnq iterator() {
        return this.a.descendingIterator();
    }

    @Override // defpackage.lgh
    public final boolean bs() {
        return this.a.bs();
    }

    @Override // defpackage.lif, java.util.NavigableSet
    public final Object ceiling(Object obj) {
        return this.a.floor(obj);
    }

    @Override // defpackage.lgh, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.a.contains(obj);
    }

    @Override // defpackage.lif, java.util.NavigableSet
    public final /* synthetic */ NavigableSet descendingSet() {
        return this.a;
    }

    @Override // defpackage.lif, java.util.NavigableSet
    public final Object floor(Object obj) {
        return this.a.ceiling(obj);
    }

    @Override // defpackage.lif, java.util.NavigableSet
    public final Object higher(Object obj) {
        return this.a.lower(obj);
    }

    @Override // defpackage.lif
    public final lif k() {
        throw new AssertionError("should never be called");
    }

    @Override // defpackage.lif, java.util.NavigableSet
    public final Object lower(Object obj) {
        return this.a.higher(obj);
    }

    @Override // defpackage.lif
    public final lif n(Object obj, boolean z) {
        return this.a.tailSet(obj, z).descendingSet();
    }

    @Override // defpackage.lif
    public final lif q(Object obj, boolean z, Object obj2, boolean z2) {
        return this.a.subSet(obj2, z2, obj, z).descendingSet();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.a.size();
    }

    @Override // defpackage.lif
    public final lif t(Object obj, boolean z) {
        return this.a.headSet(obj, z).descendingSet();
    }

    @Override // defpackage.lif, defpackage.lhz, defpackage.lgh
    public Object writeReplace() {
        return super.writeReplace();
    }
}
