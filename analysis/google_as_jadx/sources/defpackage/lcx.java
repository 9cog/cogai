package defpackage;

import j$.util.Objects;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
/* compiled from: PG */
/* renamed from: lcx  reason: default package */
/* loaded from: classes.dex */
final class lcx extends lkv {
    final /* synthetic */ lcz a;

    public lcx(lcz lczVar) {
        this.a = lczVar;
    }

    @Override // defpackage.lkv
    public final Map a() {
        return this.a;
    }

    @Override // defpackage.lkv, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return hgz.P(this.a.a.entrySet(), obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new lcy(this.a);
    }

    @Override // defpackage.lkv, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!contains(obj)) {
            return false;
        }
        lcz lczVar = this.a;
        Object key = ((Map.Entry) Objects.requireNonNull((Map.Entry) obj)).getKey();
        ldj ldjVar = lczVar.b;
        Collection collection = (Collection) hie.I(ldjVar.a, key);
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            ldjVar.b -= size;
            return true;
        }
        return true;
    }
}
