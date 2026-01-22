package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.ListIterator;
/* loaded from: classes.dex */
final class i6 implements ListIterator {

    /* renamed from: e  reason: collision with root package name */
    final ListIterator f6571e;

    /* renamed from: f  reason: collision with root package name */
    final /* synthetic */ int f6572f;

    /* renamed from: g  reason: collision with root package name */
    final /* synthetic */ k6 f6573g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i6(k6 k6Var, int i10) {
        a4 a4Var;
        this.f6573g = k6Var;
        this.f6572f = i10;
        a4Var = k6Var.f6588e;
        this.f6571e = a4Var.listIterator(i10);
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void add(Object obj) {
        String str = (String) obj;
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f6571e.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f6571e.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return (String) this.f6571e.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f6571e.nextIndex();
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ Object previous() {
        return (String) this.f6571e.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f6571e.previousIndex();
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
