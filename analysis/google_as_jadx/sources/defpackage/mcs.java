package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: mcs  reason: default package */
/* loaded from: classes.dex */
public abstract class mcs implements Iterator {
    mct a;
    mct b = null;
    int c;
    final /* synthetic */ mcu d;

    public mcs(mcu mcuVar) {
        this.d = mcuVar;
        this.a = mcuVar.e.d;
        this.c = mcuVar.d;
    }

    public final mct a() {
        mcu mcuVar = this.d;
        mct mctVar = this.a;
        if (mctVar != mcuVar.e) {
            if (mcuVar.d == this.c) {
                this.a = mctVar.d;
                this.b = mctVar;
                return mctVar;
            }
            throw new ConcurrentModificationException();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.a != this.d.e) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final void remove() {
        mct mctVar = this.b;
        if (mctVar != null) {
            this.d.e(mctVar, true);
            this.b = null;
            this.c = this.d.d;
            return;
        }
        throw new IllegalStateException();
    }
}
