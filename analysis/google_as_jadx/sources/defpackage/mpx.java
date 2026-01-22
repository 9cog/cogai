package defpackage;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: mpx  reason: default package */
/* loaded from: classes.dex */
public final class mpx implements Iterator {
    private final ArrayDeque a;
    private mmw b;

    public mpx(mmy mmyVar) {
        if (mmyVar instanceof mpy) {
            mpy mpyVar = (mpy) mmyVar;
            ArrayDeque arrayDeque = new ArrayDeque(mpyVar.g);
            this.a = arrayDeque;
            arrayDeque.push(mpyVar);
            this.b = b(mpyVar.e);
            return;
        }
        this.a = null;
        this.b = (mmw) mmyVar;
    }

    private final mmw b(mmy mmyVar) {
        while (mmyVar instanceof mpy) {
            mpy mpyVar = (mpy) mmyVar;
            this.a.push(mpyVar);
            int[] iArr = mpy.a;
            mmyVar = mpyVar.e;
        }
        return (mmw) mmyVar;
    }

    @Override // java.util.Iterator
    /* renamed from: a */
    public final mmw next() {
        mmw mmwVar;
        mmw mmwVar2 = this.b;
        if (mmwVar2 != null) {
            do {
                ArrayDeque arrayDeque = this.a;
                mmwVar = null;
                if (arrayDeque == null || arrayDeque.isEmpty()) {
                    break;
                }
                int[] iArr = mpy.a;
                mmwVar = b(((mpy) this.a.pop()).f);
            } while (mmwVar.u());
            this.b = mmwVar;
            return mmwVar2;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b != null) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
