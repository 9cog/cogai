package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
/* compiled from: PG */
/* renamed from: kry  reason: default package */
/* loaded from: classes.dex */
final class kry implements Iterator {
    final /* synthetic */ ksa a;
    private boolean b;
    private int c;

    public kry(ksa ksaVar) {
        this.a = ksaVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.c < this.a.a) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        ksa ksaVar = this.a;
        int i = this.c;
        if (i != ksaVar.a) {
            this.c = i + 1;
            this.b = false;
            return new krx(ksaVar, i);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i = this.c - 1;
        if (!this.b && i >= 0) {
            this.a.c(i + i);
            this.c--;
            this.b = true;
            return;
        }
        throw new IllegalArgumentException();
    }
}
