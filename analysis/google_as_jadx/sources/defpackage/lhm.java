package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Collection;
import java.util.Map;
/* compiled from: PG */
/* renamed from: lhm  reason: default package */
/* loaded from: classes.dex */
final class lhm extends lht {
    final /* synthetic */ lhp a;

    public lhm(lhp lhpVar) {
        this.a = lhpVar;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Use KeysSerializedForm");
    }

    @Override // defpackage.lln
    public final int a(Object obj) {
        Collection collection = (Collection) this.a.map.get(obj);
        if (collection == null) {
            return 0;
        }
        return collection.size();
    }

    @Override // defpackage.lht, defpackage.lln
    /* renamed from: b */
    public final lhz e() {
        return this.a.v();
    }

    @Override // defpackage.lgh
    public final boolean bs() {
        throw null;
    }

    @Override // defpackage.lht, defpackage.lgh, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.a.p(obj);
    }

    @Override // defpackage.lht
    public final llm j(int i) {
        Map.Entry entry = (Map.Entry) this.a.map.entrySet().w().get(i);
        return new llq(entry.getKey(), ((Collection) entry.getValue()).size());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, defpackage.lln
    public final int size() {
        return this.a.size;
    }

    @Override // defpackage.lht, defpackage.lgh
    public Object writeReplace() {
        return new lhn(this.a);
    }
}
