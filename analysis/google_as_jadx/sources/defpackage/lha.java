package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Map;
/* compiled from: PG */
/* renamed from: lha  reason: default package */
/* loaded from: classes.dex */
abstract class lha extends lhz {
    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Use EntrySetSerializedForm");
    }

    public abstract lgy a();

    @Override // defpackage.lgh
    public final boolean bs() {
        return a().c();
    }

    @Override // defpackage.lgh, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = a().get(entry.getKey());
            if (obj2 != null && obj2.equals(entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.lhz, java.util.Collection, java.util.Set
    public final int hashCode() {
        return a().hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return a().size();
    }

    @Override // defpackage.lhz, defpackage.lgh
    public Object writeReplace() {
        return new lgz(a());
    }

    @Override // defpackage.lhz
    public final boolean x() {
        return false;
    }
}
