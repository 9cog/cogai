package defpackage;

import java.io.IOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLPeerUnverifiedException;
/* compiled from: PG */
/* renamed from: oup  reason: default package */
/* loaded from: classes.dex */
public final class oup extends ovw {
    public final otv a;
    public Socket b;
    public Socket c;
    public otg d;
    public otn e;
    public owj f;
    public oyl g;
    public oyk h;
    public boolean i;
    public int j;
    public int k;
    public final List l;
    public long m;
    private boolean o;
    private int p;
    private int q;

    public oup(otv otvVar) {
        ogo.e(otvVar, "route");
        this.a = otvVar;
        this.k = 1;
        this.l = new ArrayList();
        this.m = Long.MAX_VALUE;
    }

    public final Socket a() {
        Socket socket = this.c;
        ogo.b(socket);
        return socket;
    }

    public final void b() {
        Socket socket = this.b;
        if (socket != null) {
            oty.r(socket);
        }
    }

    public final synchronized void c() {
        this.p++;
    }

    public final synchronized void d() {
        this.o = true;
    }

    public final synchronized void e() {
        this.i = true;
    }

    @Override // defpackage.ovw
    public final void f(owq owqVar) {
        owqVar.g(ovo.h, null);
    }

    public final synchronized void g(oum oumVar, IOException iOException) {
        if (iOException instanceof oww) {
            oww owwVar = (oww) iOException;
            if (owwVar.a == ovo.h) {
                int i = this.q + 1;
                this.q = i;
                if (i > 1) {
                    this.i = true;
                    this.j++;
                }
            } else if (owwVar.a != ovo.i || !oumVar.l) {
                this.i = true;
                this.j++;
            }
        } else if (!i() || (iOException instanceof ovn)) {
            this.i = true;
            if (this.p == 0) {
                otm otmVar = oumVar.a;
                otv otvVar = this.a;
                ogo.e(otvVar, "failedRoute");
                if (otvVar.b.type() != Proxy.Type.DIRECT) {
                    osn osnVar = otvVar.a;
                    osnVar.h.connectFailed(osnVar.i.f(), otvVar.b.address(), iOException);
                }
                otmVar.z.P(otvVar);
                this.j++;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b5, code lost:
        if (defpackage.oxp.b(r7, (java.security.cert.X509Certificate) r0) != false) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(osn osnVar, List list) {
        otg otgVar;
        byte[] bArr = oty.a;
        if (this.l.size() < this.k && !this.i && this.a.a.a(osnVar)) {
            if (ogo.i(osnVar.i.c, this.a.a.i.c)) {
                return true;
            }
            if (this.f != null && list != null && !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    otv otvVar = (otv) it.next();
                    if (otvVar.b.type() == Proxy.Type.DIRECT && this.a.b.type() == Proxy.Type.DIRECT && ogo.i(this.a.c, otvVar.c)) {
                        if (osnVar.d == oxp.a) {
                            otj otjVar = osnVar.i;
                            otj otjVar2 = this.a.a.i;
                            if (otjVar.d == otjVar2.d) {
                                if (!ogo.i(otjVar.c, otjVar2.c)) {
                                    if (!this.o && (otgVar = this.d) != null) {
                                        List a = otgVar.a();
                                        if (!a.isEmpty()) {
                                            String str = otjVar.c;
                                            Object obj = a.get(0);
                                            ogo.c(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                                        }
                                    }
                                }
                                try {
                                    oss ossVar = osnVar.e;
                                    ogo.b(ossVar);
                                    otg otgVar2 = this.d;
                                    ogo.b(otgVar2);
                                    ogo.e(otgVar2.a(), "peerCertificates");
                                    ossVar.b();
                                    return true;
                                } catch (SSLPeerUnverifiedException unused) {
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean i() {
        if (this.f != null) {
            return true;
        }
        return false;
    }

    public final void j(int i, int i2) {
        Socket socket;
        int i3;
        otv otvVar = this.a;
        Proxy proxy = otvVar.b;
        Proxy.Type type = proxy.type();
        if (type == null || ((i3 = oun.a[type.ordinal()]) != 1 && i3 != 2)) {
            socket = new Socket(proxy);
        } else {
            socket = otvVar.a.b.createSocket();
            ogo.b(socket);
        }
        this.b = socket;
        ogo.e(this.a.c, "inetSocketAddress");
        ogo.e(proxy, "proxy");
        socket.setSoTimeout(i2);
        try {
            oxc.b.f(socket, this.a.c, i);
            try {
                this.g = new ozc(oyt.d(socket));
                this.h = obr.br(oyt.b(socket));
            } catch (NullPointerException e) {
                if (!ogo.i(e.getMessage(), "throw with null exception")) {
                    return;
                }
                throw new IOException(e);
            }
        } catch (ConnectException e2) {
            InetSocketAddress inetSocketAddress = this.a.c;
            Objects.toString(inetSocketAddress);
            ConnectException connectException = new ConnectException("Failed to connect to ".concat(String.valueOf(inetSocketAddress)));
            connectException.initCause(e2);
            throw connectException;
        }
    }

    @Override // defpackage.ovw
    public final synchronized void k(owv owvVar) {
        ogo.e(owvVar, "settings");
        this.k = owvVar.d();
    }

    public final void l() {
        this.i = true;
    }

    public final void m() {
        Socket socket = this.c;
        ogo.b(socket);
        oyl oylVar = this.g;
        ogo.b(oylVar);
        oyk oykVar = this.h;
        ogo.b(oykVar);
        socket.setSoTimeout(0);
        ovu ovuVar = new ovu(oue.a);
        otj otjVar = this.a.a.i;
        ogo.e(socket, "socket");
        ogo.e(oylVar, "source");
        ogo.e(oykVar, "sink");
        ogo.e(socket, "<set-?>");
        ovuVar.b = socket;
        String str = oty.e;
        ovuVar.c = str + " " + otjVar.c;
        ogo.e(oylVar, "<set-?>");
        ovuVar.d = oylVar;
        ogo.e(oykVar, "<set-?>");
        ovuVar.e = oykVar;
        ovuVar.f = this;
        owj owjVar = new owj(ovuVar);
        this.f = owjVar;
        this.k = owj.a.d();
        oue oueVar = oue.a;
        ogo.e(oueVar, "taskRunner");
        owjVar.u.b();
        owjVar.u.i(owjVar.q);
        int c = owjVar.q.c();
        if (c != 65535) {
            owjVar.u.j(0, c - 65535);
        }
        oueVar.a().e(new oub(owjVar.d, owjVar.v));
    }

    public final String toString() {
        Object obj;
        otv otvVar = this.a;
        otj otjVar = otvVar.a.i;
        otg otgVar = this.d;
        if (otgVar != null) {
            obj = otgVar.b;
        } else {
            obj = "none";
        }
        InetSocketAddress inetSocketAddress = otvVar.c;
        Proxy proxy = otvVar.b;
        int i = otjVar.d;
        String str = otjVar.c;
        otn otnVar = this.e;
        return "Connection{" + str + ":" + i + ", proxy=" + proxy + " hostAddress=" + inetSocketAddress + " cipherSuite=" + obj + " protocol=" + otnVar + "}";
    }
}
