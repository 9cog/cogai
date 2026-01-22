package com.google.android.gms.internal.play_billing;

import java.util.ListIterator;
/* loaded from: classes.dex */
final class r4 implements ListIterator {

    /* renamed from: e  reason: collision with root package name */
    final ListIterator f6911e;

    /* renamed from: f  reason: collision with root package name */
    final /* synthetic */ int f6912f;

    /* renamed from: g  reason: collision with root package name */
    final /* synthetic */ t4 f6913g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r4(t4 t4Var, int i10) {
        u2 u2Var;
        this.f6912f = i10;
        this.f6913g = t4Var;
        u2Var = t4Var.f6936e;
        this.f6911e = u2Var.listIterator(i10);
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void add(Object obj) {
        String str = (String) obj;
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f6911e.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f6911e.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return (String) this.f6911e.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f6911e.nextIndex();
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ Object previous() {
        return (String) this.f6911e.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f6911e.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void set(Object obj) {
        String str = (String) obj;
        throw new UnsupportedOperationException();
    }
}
