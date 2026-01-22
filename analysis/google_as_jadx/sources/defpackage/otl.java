package defpackage;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
/* compiled from: PG */
/* renamed from: otl  reason: default package */
/* loaded from: classes.dex */
public final class otl {
    public ota a;
    public final List b;
    public final List c;
    public boolean d;
    public final osp e;
    public boolean f;
    public final osz g;
    public final otc h;
    public Proxy i;
    public ProxySelector j;
    public final osp k;
    public final SocketFactory l;
    public SSLSocketFactory m;
    public X509TrustManager n;
    public final List o;
    public final List p;
    public HostnameVerifier q;
    public final oss r;
    public oxo s;
    public int t;
    public int u;
    public int v;
    public pac w;
    public ftc x;
    public final ftc y;

    public otl() {
        this.a = new ota();
        this.y = new ftc((char[]) null);
        this.b = new ArrayList();
        this.c = new ArrayList();
        otd otdVar = otd.b;
        byte[] bArr = oty.a;
        this.w = new pac(otdVar);
        this.d = true;
        osp ospVar = osp.a;
        this.e = ospVar;
        this.f = true;
        this.g = osz.a;
        this.h = otc.a;
        this.k = ospVar;
        SocketFactory socketFactory = SocketFactory.getDefault();
        ogo.d(socketFactory, "getDefault(...)");
        this.l = socketFactory;
        this.o = otm.b;
        this.p = otm.a;
        this.q = oxp.a;
        this.r = oss.a;
        this.t = 10000;
        this.u = 10000;
        this.v = 10000;
    }

    public final void a(long j, TimeUnit timeUnit) {
        ogo.e(timeUnit, "unit");
        this.t = oty.A(j, timeUnit);
    }

    public final void b(long j, TimeUnit timeUnit) {
        ogo.e(timeUnit, "unit");
        this.u = oty.A(j, timeUnit);
    }

    public otl(otm otmVar) {
        this();
        this.a = otmVar.c;
        this.y = otmVar.A;
        obr.aA(this.b, otmVar.d);
        obr.aA(this.c, otmVar.e);
        this.w = otmVar.y;
        this.d = otmVar.f;
        this.e = otmVar.g;
        this.f = otmVar.h;
        this.g = otmVar.i;
        this.h = otmVar.j;
        this.i = otmVar.k;
        this.j = otmVar.l;
        this.k = otmVar.m;
        this.l = otmVar.n;
        this.m = otmVar.o;
        this.n = otmVar.p;
        this.o = otmVar.q;
        this.p = otmVar.r;
        this.q = otmVar.s;
        this.r = otmVar.t;
        this.s = otmVar.u;
        this.t = otmVar.v;
        this.u = otmVar.w;
        this.v = otmVar.x;
        this.x = otmVar.z;
    }
}
