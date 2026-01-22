package defpackage;

import java.net.InetSocketAddress;
import java.net.Proxy;
/* compiled from: PG */
/* renamed from: otv  reason: default package */
/* loaded from: classes.dex */
public final class otv {
    public final osn a;
    public final Proxy b;
    public final InetSocketAddress c;

    public otv(osn osnVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        ogo.e(proxy, "proxy");
        ogo.e(inetSocketAddress, "socketAddress");
        this.a = osnVar;
        this.b = proxy;
        this.c = inetSocketAddress;
    }

    public final boolean a() {
        if (this.a.c != null && this.b.type() == Proxy.Type.HTTP) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof otv) {
            otv otvVar = (otv) obj;
            if (ogo.i(otvVar.a, this.a) && ogo.i(otvVar.b, this.b) && ogo.i(otvVar.c, this.c)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() + 527) * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    public final String toString() {
        return "Route{" + this.c + "}";
    }
}
