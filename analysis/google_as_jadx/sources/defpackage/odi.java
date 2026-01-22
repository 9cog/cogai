package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
/* compiled from: PG */
/* renamed from: odi  reason: default package */
/* loaded from: classes.dex */
public final class odi implements Iterator, ogz {
    private final long a;
    private boolean b;
    private long c;

    public odi() {
        throw null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        long j = this.c;
        if (j == this.a) {
            if (this.b) {
                this.b = false;
            } else {
                throw new NoSuchElementException();
            }
        } else {
            this.c = 1 + j;
        }
        return Long.valueOf(j);
    }

    @Override // java.util.Iterator
    public final void remove() {
        a.b();
    }

    public odi(long j) {
        this.a = j;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        this.b = i >= 0;
        this.c = i >= 0 ? 0L : j;
    }
}
