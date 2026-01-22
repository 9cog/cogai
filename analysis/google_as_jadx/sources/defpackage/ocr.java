package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
/* compiled from: PG */
/* renamed from: ocr  reason: default package */
/* loaded from: classes.dex */
class ocr implements Iterator, ogz {
    public int a;
    final /* synthetic */ ocu b;

    public ocr(ocu ocuVar) {
        this.b = ocuVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.a < this.b.a()) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (hasNext()) {
            ocu ocuVar = this.b;
            int i = this.a;
            this.a = i + 1;
            return ocuVar.get(i);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        a.b();
    }
}
