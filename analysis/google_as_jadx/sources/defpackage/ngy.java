package defpackage;

import j$.util.DesugarCollections;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* compiled from: PG */
/* renamed from: ngy  reason: default package */
/* loaded from: classes.dex */
public final class ngy {
    public static final nfr a = new nfr("io.grpc.EquivalentAddressGroup.ATTR_AUTHORITY_OVERRIDE");
    public final List b;
    public final nfs c;
    private final int d;

    public ngy(SocketAddress socketAddress) {
        this(socketAddress, nfs.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ngy)) {
            return false;
        }
        ngy ngyVar = (ngy) obj;
        if (this.b.size() != ngyVar.b.size()) {
            return false;
        }
        for (int i = 0; i < this.b.size(); i++) {
            if (!((SocketAddress) this.b.get(i)).equals(ngyVar.b.get(i))) {
                return false;
            }
        }
        if (this.c.equals(ngyVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.d;
    }

    public final String toString() {
        nfs nfsVar = this.c;
        String valueOf = String.valueOf(this.b);
        String obj = nfsVar.toString();
        return "[" + valueOf + "/" + obj + "]";
    }

    public ngy(SocketAddress socketAddress, nfs nfsVar) {
        this(Collections.singletonList(socketAddress), nfsVar);
    }

    public ngy(List list, nfs nfsVar) {
        hgz.ab(!list.isEmpty(), "addrs is empty");
        List unmodifiableList = DesugarCollections.unmodifiableList(new ArrayList(list));
        this.b = unmodifiableList;
        a.x(nfsVar, "attrs");
        this.c = nfsVar;
        this.d = unmodifiableList.hashCode();
    }
}
