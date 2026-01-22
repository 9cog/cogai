package defpackage;

import java.net.Proxy;
import java.net.ProxySelector;
import java.security.KeyStore;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
/* compiled from: PG */
/* renamed from: otm  reason: default package */
/* loaded from: classes.dex */
public final class otm implements Cloneable {
    public static final List a = oty.n(otn.d, otn.b);
    public static final List b = oty.n(osw.a, osw.b);
    public final ftc A;
    public final ota c;
    public final List d;
    public final List e;
    public final boolean f;
    public final osp g;
    public final boolean h;
    public final osz i;
    public final otc j;
    public final Proxy k;
    public final ProxySelector l;
    public final osp m;
    public final SocketFactory n;
    public final SSLSocketFactory o;
    public final X509TrustManager p;
    public final List q;
    public final List r;
    public final HostnameVerifier s;
    public final oss t;
    public final oxo u;
    public final int v;
    public final int w;
    public final int x;
    public final pac y;
    public final ftc z;

    public otm() {
        this(new otl());
    }

    public final SSLSocketFactory a() {
        SSLSocketFactory sSLSocketFactory = this.o;
        if (sSLSocketFactory != null) {
            return sSLSocketFactory;
        }
        throw new IllegalStateException("CLEARTEXT-only client");
    }

    public final Object clone() {
        return super.clone();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public otm(otl otlVar) {
        ProxySelector proxySelector;
        List list;
        this.c = otlVar.a;
        this.A = otlVar.y;
        this.d = oty.o(otlVar.b);
        this.e = oty.o(otlVar.c);
        this.y = otlVar.w;
        this.f = otlVar.d;
        this.g = otlVar.e;
        this.h = otlVar.f;
        this.i = otlVar.g;
        this.j = otlVar.h;
        this.k = otlVar.i;
        if (otlVar.i != null) {
            proxySelector = oxk.a;
        } else {
            proxySelector = otlVar.j;
            if (proxySelector == null && (proxySelector = ProxySelector.getDefault()) == null) {
                proxySelector = oxk.a;
            }
        }
        this.l = proxySelector;
        this.m = otlVar.k;
        this.n = otlVar.l;
        List<osw> list2 = otlVar.o;
        this.q = list2;
        this.r = otlVar.p;
        this.s = otlVar.q;
        this.v = otlVar.t;
        this.w = otlVar.u;
        this.x = otlVar.v;
        ftc ftcVar = otlVar.x;
        this.z = ftcVar == null ? new ftc((byte[]) null) : ftcVar;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            for (osw oswVar : list2) {
                if (oswVar.c) {
                    SSLSocketFactory sSLSocketFactory = otlVar.m;
                    if (sSLSocketFactory != null) {
                        this.o = sSLSocketFactory;
                        oxo oxoVar = otlVar.s;
                        ogo.b(oxoVar);
                        this.u = oxoVar;
                        X509TrustManager x509TrustManager = otlVar.n;
                        ogo.b(x509TrustManager);
                        this.p = x509TrustManager;
                        oss ossVar = otlVar.r;
                        ogo.b(oxoVar);
                        this.t = ossVar.a(oxoVar);
                    } else {
                        oxc oxcVar = oxc.b;
                        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                        trustManagerFactory.init((KeyStore) null);
                        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                        ogo.b(trustManagers);
                        if (trustManagers.length == 1) {
                            TrustManager trustManager = trustManagers[0];
                            if (trustManager instanceof X509TrustManager) {
                                ogo.c(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
                                X509TrustManager x509TrustManager2 = (X509TrustManager) trustManager;
                                this.p = x509TrustManager2;
                                oxc oxcVar2 = oxc.b;
                                ogo.b(x509TrustManager2);
                                this.o = oxcVar2.k(x509TrustManager2);
                                ogo.b(x509TrustManager2);
                                ogo.e(x509TrustManager2, "trustManager");
                                oxo c = oxc.b.c(x509TrustManager2);
                                this.u = c;
                                oss ossVar2 = otlVar.r;
                                ogo.b(c);
                                this.t = ossVar2.a(c);
                            }
                        }
                        String arrays = Arrays.toString(trustManagers);
                        ogo.d(arrays, "toString(...)");
                        throw new IllegalStateException("Unexpected default trust managers: ".concat(String.valueOf(arrays)));
                    }
                    list = this.d;
                    ogo.c(list, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
                    if (list.contains(null)) {
                        List list3 = this.e;
                        ogo.c(list3, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
                        if (!list3.contains(null)) {
                            List<osw> list4 = this.q;
                            if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                                for (osw oswVar2 : list4) {
                                    if (oswVar2.c) {
                                        if (this.o != null) {
                                            if (this.u != null) {
                                                if (this.p == null) {
                                                    throw new IllegalStateException("x509TrustManager == null");
                                                }
                                                return;
                                            }
                                            throw new IllegalStateException("certificateChainCleaner == null");
                                        }
                                        throw new IllegalStateException("sslSocketFactory == null");
                                    }
                                }
                            }
                            if (this.o != null) {
                                throw new IllegalStateException("Check failed.");
                            }
                            if (this.u != null) {
                                throw new IllegalStateException("Check failed.");
                            }
                            if (this.p == null) {
                                if (!ogo.i(this.t, oss.a)) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                return;
                            }
                            throw new IllegalStateException("Check failed.");
                        }
                        List list5 = this.e;
                        Objects.toString(list5);
                        throw new IllegalStateException("Null network interceptor: ".concat(String.valueOf(list5)));
                    }
                    List list6 = this.d;
                    Objects.toString(list6);
                    throw new IllegalStateException("Null interceptor: ".concat(String.valueOf(list6)));
                }
            }
        }
        this.o = null;
        this.u = null;
        this.p = null;
        this.t = oss.a;
        list = this.d;
        ogo.c(list, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (list.contains(null)) {
        }
    }
}
