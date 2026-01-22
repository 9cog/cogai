package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ldt  reason: default package */
/* loaded from: classes.dex */
public final class ldt extends AbstractSet {
    final /* synthetic */ ldu a;

    public ldt(ldu lduVar) {
        this.a = lduVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.a.f();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof lnk) {
            lnk lnkVar = (lnk) obj;
            Map map = (Map) hie.H(this.a.n(), lnkVar.b());
            if (map != null && hgz.P(map.entrySet(), new lgi(lnkVar.a(), lnkVar.c()))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return this.a.c();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (obj instanceof lnk) {
            lnk lnkVar = (lnk) obj;
            Map map = (Map) hie.H(this.a.n(), lnkVar.b());
            if (map != null) {
                Set entrySet = map.entrySet();
                lgi lgiVar = new lgi(lnkVar.a(), lnkVar.c());
                hgz.at(entrySet);
                try {
                    if (entrySet.remove(lgiVar)) {
                        return true;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.a.i();
    }
}
