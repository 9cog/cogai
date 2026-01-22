package defpackage;

import java.util.ListIterator;
import java.util.NoSuchElementException;
/* compiled from: PG */
/* renamed from: ocs  reason: default package */
/* loaded from: classes.dex */
final class ocs extends ocr implements ListIterator, ogz {
    final /* synthetic */ ocu c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ocs(ocu ocuVar, int i) {
        super(ocuVar);
        this.c = ocuVar;
        obr.g(i, ocuVar.a());
        this.a = i;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        a.e();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        if (this.a > 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.a;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (hasPrevious()) {
            ocu ocuVar = this.c;
            int i = this.a - 1;
            this.a = i;
            return ocuVar.get(i);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.a - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        a.e();
    }
}
