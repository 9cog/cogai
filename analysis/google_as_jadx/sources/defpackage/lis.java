package defpackage;

import java.util.NoSuchElementException;
/* compiled from: PG */
/* renamed from: lis  reason: default package */
/* loaded from: classes.dex */
final class lis extends lnq {
    private final Object a;
    private boolean b;

    public lis(Object obj) {
        this.a = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.b) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.b) {
            this.b = true;
            return this.a;
        }
        throw new NoSuchElementException();
    }
}
