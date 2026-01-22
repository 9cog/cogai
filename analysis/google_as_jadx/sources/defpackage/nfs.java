package defpackage;

import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.Map;
/* compiled from: PG */
/* renamed from: nfs  reason: default package */
/* loaded from: classes.dex */
public final class nfs {
    public static final nfs a;
    private static final IdentityHashMap c;
    public final IdentityHashMap b;

    static {
        IdentityHashMap identityHashMap = new IdentityHashMap();
        c = identityHashMap;
        a = new nfs(identityHashMap);
    }

    public nfs(IdentityHashMap identityHashMap) {
        this.b = identityHashMap;
    }

    public final Object a(nfr nfrVar) {
        return this.b.get(nfrVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        nfs nfsVar = (nfs) obj;
        if (this.b.size() != nfsVar.b.size()) {
            return false;
        }
        for (Map.Entry entry : this.b.entrySet()) {
            if (!nfsVar.b.containsKey(entry.getKey()) || !a.m(entry.getValue(), nfsVar.b.get(entry.getKey()))) {
                return false;
            }
            while (r5.hasNext()) {
            }
        }
        return true;
    }

    public final int hashCode() {
        int i = 0;
        for (Map.Entry entry : this.b.entrySet()) {
            i += Arrays.hashCode(new Object[]{entry.getKey(), entry.getValue()});
        }
        return i;
    }

    public final String toString() {
        return this.b.toString();
    }
}
