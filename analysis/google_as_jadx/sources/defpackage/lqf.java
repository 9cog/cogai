package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: lqf  reason: default package */
/* loaded from: classes.dex */
final class lqf implements Iterator {
    final /* synthetic */ lqg a;
    private int b = 0;

    public lqf(lqg lqgVar) {
        this.a = lqgVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b < this.a.a.b) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        int i = this.b;
        this.b = i + 1;
        lqi lqiVar = this.a.a;
        return lqiVar.d(lqiVar.a[i] & 31);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
