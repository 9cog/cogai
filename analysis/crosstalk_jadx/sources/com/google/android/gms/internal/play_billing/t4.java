package com.google.android.gms.internal.play_billing;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
@Deprecated
/* loaded from: classes.dex */
public final class t4 extends AbstractList implements RandomAccess, u2 {

    /* renamed from: e  reason: collision with root package name */
    private final u2 f6936e;

    public t4(u2 u2Var) {
        this.f6936e = u2Var;
    }

    @Override // com.google.android.gms.internal.play_billing.u2
    public final u2 b() {
        return this;
    }

    @Override // com.google.android.gms.internal.play_billing.u2
    public final Object c(int i10) {
        return this.f6936e.c(i10);
    }

    @Override // com.google.android.gms.internal.play_billing.u2
    public final List f() {
        return this.f6936e.f();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        return ((t2) this.f6936e).get(i10);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new s4(this);
    }

    @Override // com.google.android.gms.internal.play_billing.u2
    public final void l(f1 f1Var) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i10) {
        return new r4(this, i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6936e.size();
    }
}
