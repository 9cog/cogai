package defpackage;

import java.util.ListIterator;
/* compiled from: PG */
/* renamed from: ldg  reason: default package */
/* loaded from: classes.dex */
final class ldg extends lde implements ListIterator {
    final /* synthetic */ ldh d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ldg(ldh ldhVar) {
        super(ldhVar);
        this.d = ldhVar;
    }

    private final ListIterator b() {
        a();
        return (ListIterator) this.a;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        boolean isEmpty = this.d.isEmpty();
        b().add(obj);
        ldh ldhVar = this.d;
        ldhVar.f.b++;
        if (isEmpty) {
            ldhVar.a();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return b().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return b().nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return b().previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return b().previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        b().set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ldg(ldh ldhVar, int i) {
        super(ldhVar, ldhVar.d().listIterator(i));
        this.d = ldhVar;
    }
}
