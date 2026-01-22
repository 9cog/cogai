package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
/* compiled from: PG */
/* renamed from: odk  reason: default package */
/* loaded from: classes.dex */
public final class odk extends ocu {
    public final List a;

    public odk(List list) {
        this.a = list;
    }

    @Override // defpackage.ocq
    public final int a() {
        return this.a.size();
    }

    @Override // defpackage.ocu, java.util.List
    public final Object get(int i) {
        if (i >= 0 && i <= obr.O(this)) {
            return this.a.get(obr.O(this) - i);
        }
        ohj ohjVar = new ohj(0, obr.O(this));
        throw new IndexOutOfBoundsException("Element index " + i + " must be in range [" + ohjVar + "].");
    }

    @Override // defpackage.ocu, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new odj(this, 0);
    }

    @Override // defpackage.ocu, java.util.List
    public final ListIterator listIterator() {
        return new odj(this, 0);
    }

    @Override // defpackage.ocu, java.util.List
    public final ListIterator listIterator(int i) {
        return new odj(this, i);
    }
}
