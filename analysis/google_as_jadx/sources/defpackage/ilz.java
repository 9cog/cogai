package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
/* compiled from: PG */
/* renamed from: ilz  reason: default package */
/* loaded from: classes.dex */
public abstract class ilz {
    public static final mjx a = mjx.e(';').h().d();

    public static Set c(Collection collection) {
        if (collection.isEmpty()) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet();
        lnr listIterator = ((lgq) collection).listIterator();
        while (listIterator.hasNext()) {
            hashSet.add(((ilz) listIterator.next()).b());
        }
        return hashSet;
    }

    public abstract int a();

    public abstract ily b();

    public String toString() {
        kzh kzhVar = new kzh("");
        kzhVar.b("name", b());
        kzhVar.e("version", a());
        return kzhVar.toString();
    }
}
