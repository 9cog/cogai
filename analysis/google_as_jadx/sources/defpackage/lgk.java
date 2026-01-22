package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Iterator;
/* compiled from: PG */
/* renamed from: lgk  reason: default package */
/* loaded from: classes.dex */
public final class lgk extends lhz {
    private final transient EnumSet a;
    private transient int b;

    public lgk(EnumSet enumSet) {
        this.a = enumSet;
    }

    public static lhz a(EnumSet enumSet) {
        int size = enumSet.size();
        if (size != 0) {
            if (size != 1) {
                return new lgk(enumSet);
            }
            return new lmy((Enum) hgz.w(enumSet));
        }
        return lmi.a;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // defpackage.lhz, defpackage.lgh, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    /* renamed from: br */
    public final lnq iterator() {
        Iterator it = this.a.iterator();
        hgz.at(it);
        if (it instanceof lnq) {
            return (lnq) it;
        }
        return new lim(it);
    }

    @Override // defpackage.lgh
    public final boolean bs() {
        return false;
    }

    @Override // defpackage.lgh, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.a.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        if (collection instanceof lgk) {
            collection = ((lgk) collection).a;
        }
        return this.a.containsAll(collection);
    }

    @Override // defpackage.lhz, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof lgk) {
            obj = ((lgk) obj).a;
        }
        return this.a.equals(obj);
    }

    @Override // defpackage.lhz, java.util.Collection, java.util.Set
    public final int hashCode() {
        int i = this.b;
        if (i == 0) {
            int hashCode = this.a.hashCode();
            this.b = hashCode;
            return hashCode;
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.a.size();
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return this.a.toString();
    }

    @Override // defpackage.lhz, defpackage.lgh
    public Object writeReplace() {
        return new lgj(this.a);
    }

    @Override // defpackage.lhz
    public final boolean x() {
        return true;
    }
}
