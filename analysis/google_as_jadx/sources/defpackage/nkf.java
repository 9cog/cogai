package defpackage;

import j$.util.DesugarCollections;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
/* compiled from: PG */
/* renamed from: nkf  reason: default package */
/* loaded from: classes.dex */
public final class nkf {
    public static final List a;
    public static final nkf b;
    public static final nkf c;
    public static final nkf d;
    public static final nkf e;
    public static final nkf f;
    public static final nkf g;
    public static final nkf h;
    public static final nkf i;
    public static final nkf j;
    public static final nkf k;
    static final niu l;
    static final niu m;
    private static final nix q;
    public final nkc n;
    public final String o;
    public final Throwable p;

    static {
        nkc[] values;
        TreeMap treeMap = new TreeMap();
        for (nkc nkcVar : nkc.values()) {
            nkf nkfVar = (nkf) treeMap.put(Integer.valueOf(nkcVar.r), new nkf(nkcVar, null, null));
            if (nkfVar != null) {
                throw new IllegalStateException("Code value duplication between " + nkfVar.n.name() + " & " + nkcVar.name());
            }
        }
        a = DesugarCollections.unmodifiableList(new ArrayList(treeMap.values()));
        b = nkc.OK.a();
        c = nkc.CANCELLED.a();
        d = nkc.UNKNOWN.a();
        nkc.INVALID_ARGUMENT.a();
        e = nkc.DEADLINE_EXCEEDED.a();
        nkc.NOT_FOUND.a();
        nkc.ALREADY_EXISTS.a();
        f = nkc.PERMISSION_DENIED.a();
        nkc.UNAUTHENTICATED.a();
        g = nkc.RESOURCE_EXHAUSTED.a();
        h = nkc.FAILED_PRECONDITION.a();
        nkc.ABORTED.a();
        nkc.OUT_OF_RANGE.a();
        i = nkc.UNIMPLEMENTED.a();
        j = nkc.INTERNAL.a();
        k = nkc.UNAVAILABLE.a();
        nkc.DATA_LOSS.a();
        nkd nkdVar = new nkd();
        int i2 = niu.d;
        l = new niw("grpc-status", false, nkdVar);
        nke nkeVar = new nke();
        q = nkeVar;
        m = new niw("grpc-message", false, nkeVar);
    }

    private nkf(nkc nkcVar, String str, Throwable th) {
        a.x(nkcVar, "code");
        this.n = nkcVar;
        this.o = str;
        this.p = th;
    }

    public static niy a(Throwable th) {
        a.x(th, "t");
        while (th != null) {
            if (th instanceof nkg) {
                nkg nkgVar = (nkg) th;
                return null;
            } else if (th instanceof nki) {
                return ((nki) th).b;
            } else {
                th = th.getCause();
            }
        }
        return null;
    }

    public static nkf c(int i2) {
        if (i2 >= 0) {
            List list = a;
            if (i2 < list.size()) {
                return (nkf) list.get(i2);
            }
        }
        return d.f(a.ak(i2, "Unknown code "));
    }

    public static nkf d(Throwable th) {
        a.x(th, "t");
        for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
            if (th2 instanceof nkg) {
                return ((nkg) th2).a;
            }
            if (th2 instanceof nki) {
                return ((nki) th2).a;
            }
        }
        return d.e(th);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String g(nkf nkfVar) {
        String str = nkfVar.o;
        nkc nkcVar = nkfVar.n;
        if (str == null) {
            return nkcVar.toString();
        }
        String obj = nkcVar.toString();
        return obj + ": " + str;
    }

    public final nkf b(String str) {
        String str2 = this.o;
        if (str2 == null) {
            return new nkf(this.n, str, this.p);
        }
        return new nkf(this.n, a.ap(str, str2, "\n"), this.p);
    }

    public final nkf e(Throwable th) {
        if (a.m(this.p, th)) {
            return this;
        }
        return new nkf(this.n, this.o, th);
    }

    public final nkf f(String str) {
        if (a.m(this.o, str)) {
            return this;
        }
        return new nkf(this.n, str, this.p);
    }

    public final boolean h() {
        if (nkc.OK == this.n) {
            return true;
        }
        return false;
    }

    public final String toString() {
        kzh aA = hgz.aA(this);
        aA.b("code", this.n.name());
        aA.b("description", this.o);
        Throwable th = this.p;
        String str = th;
        if (th != null) {
            int i2 = lag.a;
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            str = stringWriter.toString();
        }
        aA.b("cause", str);
        return aA.toString();
    }
}
