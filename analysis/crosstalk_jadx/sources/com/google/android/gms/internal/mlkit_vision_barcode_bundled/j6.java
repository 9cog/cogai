package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.Iterator;
/* loaded from: classes.dex */
final class j6 implements Iterator {

    /* renamed from: e  reason: collision with root package name */
    final Iterator f6577e;

    /* renamed from: f  reason: collision with root package name */
    final /* synthetic */ k6 f6578f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j6(k6 k6Var) {
        a4 a4Var;
        this.f6578f = k6Var;
        a4Var = k6Var.f6588e;
        this.f6577e = a4Var.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6577e.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return (String) this.f6577e.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
