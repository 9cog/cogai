package defpackage;

import j$.util.Objects;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
/* compiled from: PG */
/* renamed from: osn  reason: default package */
/* loaded from: classes.dex */
public final class osn {
    public final otc a;
    public final SocketFactory b;
    public final SSLSocketFactory c;
    public final HostnameVerifier d;
    public final oss e;
    public final osp f;
    public final Proxy g;
    public final ProxySelector h;
    public final otj i;
    public final List j;
    public final List k;

    public osn(String str, int i, otc otcVar, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, oss ossVar, osp ospVar, Proxy proxy, List list, List list2, ProxySelector proxySelector) {
        String str2;
        ogo.e(socketFactory, "socketFactory");
        ogo.e(list, "protocols");
        ogo.e(list2, "connectionSpecs");
        ogo.e(proxySelector, "proxySelector");
        this.a = otcVar;
        this.b = socketFactory;
        this.c = sSLSocketFactory;
        this.d = hostnameVerifier;
        this.e = ossVar;
        this.f = ospVar;
        this.g = proxy;
        this.h = proxySelector;
        oti otiVar = new oti();
        if (sSLSocketFactory != null) {
            str2 = "https";
        } else {
            str2 = "http";
        }
        if (ogy.A(str2, "http")) {
            otiVar.a = "http";
        } else if (ogy.A(str2, "https")) {
            otiVar.a = "https";
        } else {
            throw new IllegalArgumentException("unexpected scheme: ".concat(str2));
        }
        char[] cArr = otj.a;
        String J = nxl.J(nxl.M(str, 0, 0, false, 7));
        if (J != null) {
            otiVar.d = J;
            if (i > 0) {
                otiVar.e = i;
                this.i = otiVar.a();
                this.j = oty.o(list);
                this.k = oty.o(list2);
                return;
            }
            throw new IllegalArgumentException(a.ak(i, "unexpected port: "));
        }
        throw new IllegalArgumentException("unexpected host: ".concat(str));
    }

    public final boolean a(osn osnVar) {
        ogo.e(osnVar, "that");
        if (ogo.i(this.a, osnVar.a) && ogo.i(this.f, osnVar.f) && ogo.i(this.j, osnVar.j) && ogo.i(this.k, osnVar.k) && ogo.i(this.h, osnVar.h) && ogo.i(this.g, osnVar.g) && ogo.i(this.c, osnVar.c) && ogo.i(this.d, osnVar.d) && ogo.i(this.e, osnVar.e)) {
            otj otjVar = this.i;
            if (otjVar.d == osnVar.i.d) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof osn) {
            osn osnVar = (osn) obj;
            if (ogo.i(this.i, osnVar.i) && a(osnVar)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((((((((this.i.hashCode() + 527) * 31) + this.a.hashCode()) * 31) + this.f.hashCode()) * 31) + this.j.hashCode()) * 31) + this.k.hashCode()) * 31) + this.h.hashCode()) * 31) + Objects.hashCode(this.g)) * 31) + Objects.hashCode(this.c)) * 31) + Objects.hashCode(this.d)) * 31) + Objects.hashCode(this.e);
    }

    public final String toString() {
        String valueOf;
        String str;
        Proxy proxy = this.g;
        if (proxy != null) {
            java.util.Objects.toString(proxy);
            valueOf = proxy.toString();
            str = "proxy=";
        } else {
            ProxySelector proxySelector = this.h;
            java.util.Objects.toString(proxySelector);
            valueOf = String.valueOf(proxySelector);
            str = "proxySelector=";
        }
        String concat = str.concat(valueOf);
        otj otjVar = this.i;
        return "Address{" + otjVar.c + ":" + otjVar.d + ", " + concat + "}";
    }
}
