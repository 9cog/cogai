package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
/* compiled from: PG */
/* renamed from: dyi  reason: default package */
/* loaded from: classes.dex */
public final class dyi implements Iterator {
    final /* synthetic */ dyj a;
    private int b;
    private int c;

    public dyi(dyj dyjVar) {
        this.a = dyjVar;
        if (dyjVar.a.size() == 5) {
            this.b = dyjVar.b;
            this.c = 5;
            return;
        }
        this.b = 0;
        this.c = dyjVar.b;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.c > 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.c;
        if (i != 0) {
            this.c = i - 1;
            dyj dyjVar = this.a;
            Object obj = dyjVar.a.get(this.b);
            this.b = (this.b + 1) % 5;
            return obj;
        }
        throw new NoSuchElementException();
    }
}
