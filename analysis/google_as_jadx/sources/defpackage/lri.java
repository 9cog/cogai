package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
/* compiled from: PG */
/* renamed from: lri  reason: default package */
/* loaded from: classes.dex */
public final class lri implements Iterator {
    final /* synthetic */ lrj a;
    private int b = 0;

    public lri(lrj lrjVar) {
        this.a = lrjVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b < this.a.size()) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.b;
        if (i < this.a.size()) {
            lrj lrjVar = this.a;
            Object obj = lrjVar.b.b[lrjVar.b() + i];
            this.b = i + 1;
            return obj;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
