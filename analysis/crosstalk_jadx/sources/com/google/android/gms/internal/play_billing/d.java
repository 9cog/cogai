package com.google.android.gms.internal.play_billing;

import java.util.NoSuchElementException;
/* loaded from: classes.dex */
abstract class d extends y {

    /* renamed from: e  reason: collision with root package name */
    private final int f6781e;

    /* renamed from: f  reason: collision with root package name */
    private int f6782f;

    /* JADX INFO: Access modifiers changed from: protected */
    public d(int i10, int i11) {
        b.b(i11, i10, "index");
        this.f6781e = i10;
        this.f6782f = i11;
    }

    protected abstract Object b(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f6782f < this.f6781e;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f6782f > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (hasNext()) {
            int i10 = this.f6782f;
            this.f6782f = i10 + 1;
            return b(i10);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f6782f;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (hasPrevious()) {
            int i10 = this.f6782f - 1;
            this.f6782f = i10;
            return b(i10);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f6782f - 1;
    }
}
