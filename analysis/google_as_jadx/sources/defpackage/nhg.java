package defpackage;

import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Arrays;
/* compiled from: PG */
/* renamed from: nhg  reason: default package */
/* loaded from: classes.dex */
public final class nhg extends njr {
    private static final long serialVersionUID = 0;
    public final SocketAddress a;
    public final InetSocketAddress b;
    public final String c;
    public final String d;

    public nhg(SocketAddress socketAddress, InetSocketAddress inetSocketAddress, String str, String str2) {
        a.x(socketAddress, "proxyAddress");
        a.x(inetSocketAddress, "targetAddress");
        if (socketAddress instanceof InetSocketAddress) {
            hgz.aq(!((InetSocketAddress) socketAddress).isUnresolved(), "The proxy address %s is not resolved", socketAddress);
        }
        this.a = socketAddress;
        this.b = inetSocketAddress;
        this.c = str;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nhg)) {
            return false;
        }
        nhg nhgVar = (nhg) obj;
        if (!a.m(this.a, nhgVar.a) || !a.m(this.b, nhgVar.b) || !a.m(this.c, nhgVar.c) || !a.m(this.d, nhgVar.d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d});
    }

    public final String toString() {
        boolean z;
        kzh aA = hgz.aA(this);
        aA.b("proxyAddr", this.a);
        aA.b("targetAddr", this.b);
        aA.b("username", this.c);
        if (this.d != null) {
            z = true;
        } else {
            z = false;
        }
        aA.g("hasPassword", z);
        return aA.toString();
    }
}
