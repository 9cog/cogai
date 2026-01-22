package defpackage;

import java.net.SocketAddress;
import java.util.Collection;
import java.util.HashSet;
/* compiled from: PG */
/* renamed from: obi  reason: default package */
/* loaded from: classes.dex */
public final class obi {
    final Collection a;
    final int b;

    public obi(ngy ngyVar) {
        a.x(ngyVar, "eag");
        if (ngyVar.b.size() < 10) {
            this.a = ngyVar.b;
        } else {
            this.a = new HashSet(ngyVar.b);
        }
        int i = 0;
        for (SocketAddress socketAddress : ngyVar.b) {
            i += socketAddress.hashCode();
        }
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof obi)) {
            return false;
        }
        obi obiVar = (obi) obj;
        if (obiVar.b != this.b || obiVar.a.size() != this.a.size()) {
            return false;
        }
        return obiVar.a.containsAll(this.a);
    }

    public final int hashCode() {
        return this.b;
    }

    public final String toString() {
        return this.a.toString();
    }
}
