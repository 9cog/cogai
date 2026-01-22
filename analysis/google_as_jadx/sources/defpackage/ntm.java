package defpackage;

import java.lang.reflect.Method;
import java.net.SocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;
/* compiled from: PG */
/* renamed from: ntm  reason: default package */
/* loaded from: classes.dex */
public final class ntm extends nio {
    public static final Method e;
    nud f;
    public nud g;
    public final List h;
    public njm i;
    final List j;
    public final String k;
    public final SocketAddress l;
    final String m;
    public ngx n;
    public ngg o;
    public long p;
    public boolean q;
    final nhl r;
    public final boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public final boolean w;
    public final nti x;
    public final nth y;
    public static final Logger a = Logger.getLogger(ntm.class.getName());
    static final long b = TimeUnit.MINUTES.toMillis(30);
    public static final long c = TimeUnit.SECONDS.toMillis(1);
    private static final nud z = new nxq(nrh.n);
    private static final ngx A = ngx.b;
    private static final ngg B = ngg.a;
    static final Pattern d = Pattern.compile("[a-zA-Z][a-zA-Z0-9+.-]*:/.*");

    static {
        Method method = null;
        try {
            method = Class.forName("nnb").getDeclaredMethod("getClientInterceptor", Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE);
        } catch (ClassNotFoundException e2) {
            a.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "<clinit>", "Unable to apply census stats", (Throwable) e2);
        } catch (NoSuchMethodException e3) {
            a.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "<clinit>", "Unable to apply census stats", (Throwable) e3);
        }
        e = method;
    }

    public ntm(String str, nti ntiVar, nth nthVar) {
        nud nudVar = z;
        this.f = nudVar;
        this.g = nudVar;
        this.h = new ArrayList();
        this.i = njm.b();
        this.j = new ArrayList();
        this.m = "pick_first";
        this.n = A;
        this.o = B;
        this.p = b;
        this.q = true;
        this.r = nhl.b;
        this.s = true;
        this.t = true;
        this.u = true;
        this.v = true;
        this.w = true;
        new ArrayList();
        a.x(str, "target");
        this.k = str;
        this.x = ntiVar;
        this.l = null;
        if (nthVar != null) {
            this.y = nthVar;
        } else {
            this.y = new nyi();
        }
        ogl.Q();
    }

    static String b(SocketAddress socketAddress) {
        try {
            String obj = socketAddress.toString();
            return new URI("directaddress", "", "/" + obj, null).toString();
        } catch (URISyntaxException e2) {
            throw new RuntimeException(e2);
        }
    }

    public static par e(String str, njm njmVar, Collection collection) {
        URI uri;
        njk njkVar;
        StringBuilder sb = new StringBuilder();
        try {
            uri = new URI(str);
        } catch (URISyntaxException e2) {
            sb.append(e2.getMessage());
            uri = null;
        }
        if (uri != null) {
            njkVar = njmVar.a(uri.getScheme());
        } else {
            njkVar = null;
        }
        String str2 = "";
        if (njkVar == null && !d.matcher(str).matches()) {
            try {
                uri = new URI(njmVar.c(), "", a.aq(str, "/"), null);
                njkVar = njmVar.a(uri.getScheme());
            } catch (URISyntaxException e3) {
                throw new IllegalArgumentException(e3);
            }
        }
        if (njkVar == null) {
            if (sb.length() > 0) {
                str2 = bfn.c(sb, " (", ")");
            }
            throw new IllegalArgumentException(String.format("Could not find a NameResolverProvider for %s%s", str, str2));
        } else if (collection != null && !collection.containsAll(njkVar.c())) {
            throw new IllegalArgumentException(String.format("Address types of NameResolver '%s' for '%s' not supported by transport", uri.getScheme(), str));
        } else {
            return new par(uri, njkVar);
        }
    }

    @Override // defpackage.nio
    public final nim a() {
        throw null;
    }

    public final void c(Executor executor) {
        if (executor != null) {
            this.f = new nqu(executor);
        } else {
            this.f = z;
        }
    }

    public final void d(Executor executor) {
        if (executor != null) {
            this.g = new nqu(executor);
        } else {
            this.g = z;
        }
    }

    public ntm(SocketAddress socketAddress, String str, nti ntiVar) {
        nud nudVar = z;
        this.f = nudVar;
        this.g = nudVar;
        this.h = new ArrayList();
        this.i = njm.b();
        this.j = new ArrayList();
        this.m = "pick_first";
        this.n = A;
        this.o = B;
        this.p = b;
        this.q = true;
        this.r = nhl.b;
        this.s = true;
        this.t = true;
        this.u = true;
        this.v = true;
        this.w = true;
        new ArrayList();
        this.k = b(socketAddress);
        this.x = ntiVar;
        this.l = socketAddress;
        njm njmVar = new njm();
        njmVar.e(new ntk(socketAddress, str));
        this.i = njmVar;
        this.y = new nyi();
        ogl.Q();
    }
}
