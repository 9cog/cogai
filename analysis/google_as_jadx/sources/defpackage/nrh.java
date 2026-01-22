package defpackage;

import j$.util.DesugarCollections;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: nrh  reason: default package */
/* loaded from: classes.dex */
public final class nrh {
    public static final niu b;
    public static final niu c;
    public static final niu d;
    public static final niu e;
    public static final niu f;
    public static final niu g;
    public static final niu h;
    public static final niu i;
    public static final niu j;
    public static final long k;
    public static final njs l;
    public static final nfv m;
    public static final nxo n;
    public static final nxo o;
    public static final lab p;
    public static final mjx q;
    private static final ngc t;
    private static final Logger r = Logger.getLogger(nrh.class.getName());
    private static final Set s = DesugarCollections.unmodifiableSet(EnumSet.of(nkc.OK, nkc.INVALID_ARGUMENT, nkc.NOT_FOUND, nkc.ALREADY_EXISTS, nkc.FAILED_PRECONDITION, nkc.ABORTED, nkc.OUT_OF_RANGE, nkc.DATA_LOSS));
    public static final Charset a = Charset.forName("US-ASCII");

    static {
        nrg nrgVar = new nrg();
        int i2 = niu.d;
        b = new niq("grpc-timeout", nrgVar);
        c = new niq("grpc-encoding", niy.b);
        d = nhq.a("grpc-accept-encoding", new nre());
        e = new niq("content-encoding", niy.b);
        f = nhq.a("accept-encoding", new nre());
        g = new niq("content-length", niy.b);
        h = new niq("content-type", niy.b);
        i = new niq("te", niy.b);
        j = new niq("user-agent", niy.b);
        q = mjx.e(',').h();
        k = TimeUnit.SECONDS.toNanos(20L);
        TimeUnit.HOURS.toNanos(2L);
        TimeUnit.SECONDS.toNanos(20L);
        l = new nuw();
        m = new nfv("io.grpc.internal.CALL_OPTIONS_RPC_OWNED_BY_BALANCER");
        t = new ngc();
        n = new nrb();
        o = new nrc();
        p = new nrd();
    }

    private nrh() {
    }

    public static nkf a(int i2) {
        nkc nkcVar;
        if (i2 >= 100 && i2 < 200) {
            nkcVar = nkc.INTERNAL;
        } else {
            if (i2 != 400) {
                if (i2 != 401) {
                    if (i2 != 403) {
                        if (i2 != 404) {
                            if (i2 != 429) {
                                if (i2 != 431) {
                                    switch (i2) {
                                        case 502:
                                        case 503:
                                        case 504:
                                            break;
                                        default:
                                            nkcVar = nkc.UNKNOWN;
                                            break;
                                    }
                                }
                            }
                            nkcVar = nkc.UNAVAILABLE;
                        } else {
                            nkcVar = nkc.UNIMPLEMENTED;
                        }
                    } else {
                        nkcVar = nkc.PERMISSION_DENIED;
                    }
                } else {
                    nkcVar = nkc.UNAUTHENTICATED;
                }
            }
            nkcVar = nkc.INTERNAL;
        }
        return nkcVar.a().f(a.ak(i2, "HTTP status code "));
    }

    public static nkf b(nkf nkfVar) {
        hgz.aa(true);
        if (s.contains(nkfVar.n)) {
            nkc nkcVar = nkfVar.n;
            String str = nkfVar.o;
            nkf nkfVar2 = nkf.j;
            String obj = nkcVar.toString();
            return nkfVar2.f("Inappropriate status code from control plane: " + obj + " " + str).e(nkfVar.p);
        }
        return nkfVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static npe c(nic nicVar, boolean z) {
        npe npeVar;
        nif nifVar = nicVar.b;
        if (nifVar != null) {
            noc nocVar = (noc) nifVar;
            hgz.an(nocVar.g, "Subchannel is not started");
            npeVar = nocVar.f.a();
        } else {
            npeVar = null;
        }
        if (npeVar == null) {
            nkf nkfVar = nicVar.c;
            if (!nkfVar.h()) {
                if (nicVar.d) {
                    return new nqt(b(nkfVar), npc.DROPPED);
                }
                if (!z) {
                    return new nqt(b(nkfVar), npc.PROCESSED);
                }
            }
            return null;
        }
        return npeVar;
    }

    public static String d(String str, int i2) {
        try {
            return new URI(null, null, str, i2, null, null, null).getAuthority();
        } catch (URISyntaxException e2) {
            throw new IllegalArgumentException("Invalid host or port: " + str + " " + i2, e2);
        }
    }

    public static URI e(String str) {
        a.x(str, "authority");
        try {
            return new URI(null, str, null, null, null);
        } catch (URISyntaxException e2) {
            throw new IllegalArgumentException("Invalid authority: ".concat(String.valueOf(str)), e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void f(nxt nxtVar) {
        while (true) {
            InputStream g2 = nxtVar.g();
            if (g2 != null) {
                g(g2);
            } else {
                return;
            }
        }
    }

    public static void g(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e2) {
            r.logp(Level.WARNING, "io.grpc.internal.GrpcUtil", "closeQuietly", "exception caught in closeQuietly", (Throwable) e2);
        }
    }

    public static boolean h(nfw nfwVar) {
        if (!Boolean.TRUE.equals(nfwVar.e(m))) {
            return true;
        }
        return false;
    }

    public static boolean i(String str) {
        String str2 = System.getenv(str);
        if (str2 == null) {
            str2 = System.getProperty(str);
        }
        if (str2 != null) {
            str2 = str2.trim();
        }
        if (!hgz.ay(str2) && Boolean.parseBoolean(str2)) {
            return true;
        }
        return false;
    }

    public static String j(String str) {
        return a.am(str, "grpc-java-", "/1.69.0-SNAPSHOT");
    }

    public static ThreadFactory k(String str) {
        nhh nhhVar = new nhh(null, null);
        nhhVar.g();
        nhhVar.h(str);
        return nhh.j(nhhVar);
    }

    public static ngc[] l(nfw nfwVar, int i2, boolean z) {
        List list = nfwVar.d;
        int size = list.size();
        ngc[] ngcVarArr = new ngc[size + 1];
        a.x(nfwVar, "callOptions cannot be null");
        for (int i3 = 0; i3 < list.size(); i3++) {
            ngcVarArr[i3] = ((ogl) list.get(i3)).e();
        }
        ngcVarArr[size] = t;
        return ngcVarArr;
    }
}
