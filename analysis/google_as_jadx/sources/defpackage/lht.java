package defpackage;

import j$.util.Collection;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.Set;
/* compiled from: PG */
/* renamed from: lht  reason: default package */
/* loaded from: classes.dex */
public abstract class lht extends lhu implements Collection, lln {
    private static final long serialVersionUID = 912559;
    private transient lgq a;
    private transient lhz b;

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public abstract lhz b();

    @Override // defpackage.lgh, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    /* renamed from: br */
    public final lnq iterator() {
        return new lhq(f().iterator());
    }

    @Override // defpackage.lgh, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (a(obj) > 0) {
            return true;
        }
        return false;
    }

    @Override // defpackage.lln
    @Deprecated
    public final int d(Object obj, int i) {
        throw null;
    }

    public /* bridge */ /* synthetic */ Set e() {
        throw null;
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        return hie.E(this, obj);
    }

    @Override // defpackage.lln
    @Deprecated
    public final void g() {
        throw null;
    }

    @Override // defpackage.lln
    @Deprecated
    public final void h(Object obj) {
        throw null;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return hie.q(f());
    }

    @Override // defpackage.lln
    @Deprecated
    public final boolean i(Object obj, int i) {
        throw null;
    }

    public abstract llm j(int i);

    @Override // defpackage.lln
    /* renamed from: k */
    public final lhz f() {
        lhz lhzVar = this.b;
        if (lhzVar == null) {
            if (isEmpty()) {
                lhzVar = lmi.a;
            } else {
                lhzVar = new lhr(this);
            }
            this.b = lhzVar;
        }
        return lhzVar;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return f().toString();
    }

    @Override // defpackage.lgh
    public final lgq w() {
        lgq lgqVar = this.a;
        if (lgqVar == null) {
            lgq w = super.w();
            this.a = w;
            return w;
        }
        return lgqVar;
    }

    @Override // defpackage.lgh
    public abstract Object writeReplace();

    @Override // defpackage.lgh
    public final int y(Object[] objArr, int i) {
        lnq it = f().iterator();
        while (it.hasNext()) {
            llm llmVar = (llm) it.next();
            Arrays.fill(objArr, i, llmVar.a() + i, llmVar.b());
            i += llmVar.a();
        }
        return i;
    }
}
