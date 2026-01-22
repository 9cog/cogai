package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
/* loaded from: classes.dex */
final class s4 implements Iterator {

    /* renamed from: e  reason: collision with root package name */
    final Iterator f6925e;

    /* renamed from: f  reason: collision with root package name */
    final /* synthetic */ t4 f6926f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public s4(t4 t4Var) {
        u2 u2Var;
        this.f6926f = t4Var;
        u2Var = t4Var.f6936e;
        this.f6925e = u2Var.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6925e.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return (String) this.f6925e.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
