package defpackage;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: nfw  reason: default package */
/* loaded from: classes.dex */
public final class nfw {
    public static final nfw a;
    public final ngu b;
    public final Executor c;
    public final List d;
    public final Integer e;
    public final Integer f;
    private final Object[][] g;
    private final Boolean h;

    static {
        nfu nfuVar = new nfu();
        nfuVar.c = (Object[][]) Array.newInstance(Object.class, 0, 2);
        nfuVar.d = Collections.emptyList();
        a = new nfw(nfuVar);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.concurrent.Executor, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.List, java.lang.Object] */
    public nfw(nfu nfuVar) {
        this.b = (ngu) nfuVar.a;
        this.c = nfuVar.b;
        this.g = (Object[][]) nfuVar.c;
        this.d = nfuVar.d;
        this.h = (Boolean) nfuVar.e;
        this.e = (Integer) nfuVar.f;
        this.f = (Integer) nfuVar.g;
    }

    public static nfu a(nfw nfwVar) {
        nfu nfuVar = new nfu();
        nfuVar.a = nfwVar.b;
        nfuVar.b = nfwVar.c;
        nfuVar.c = nfwVar.g;
        nfuVar.d = nfwVar.d;
        nfuVar.e = nfwVar.h;
        nfuVar.f = nfwVar.e;
        nfuVar.g = nfwVar.f;
        return nfuVar;
    }

    public final nfw b(int i) {
        boolean z;
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        hgz.ad(z, "invalid maxsize %s", i);
        nfu a2 = a(this);
        a2.f = Integer.valueOf(i);
        return new nfw(a2);
    }

    public final nfw c(int i) {
        boolean z;
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        hgz.ad(z, "invalid maxsize %s", i);
        nfu a2 = a(this);
        a2.g = Integer.valueOf(i);
        return new nfw(a2);
    }

    public final nfw d(nfv nfvVar, Object obj) {
        int i;
        a.x(nfvVar, "key");
        a.x(obj, "value");
        nfu a2 = a(this);
        int i2 = 0;
        while (true) {
            Object[][] objArr = this.g;
            if (i2 < objArr.length) {
                if (nfvVar.equals(objArr[i2][0])) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        Object[][] objArr2 = this.g;
        if (i2 == -1) {
            i = 1;
        } else {
            i = 0;
        }
        a2.c = (Object[][]) Array.newInstance(Object.class, objArr2.length + i, 2);
        Object[][] objArr3 = this.g;
        System.arraycopy(objArr3, 0, a2.c, 0, objArr3.length);
        if (i2 == -1) {
            ((Object[][]) a2.c)[this.g.length] = new Object[]{nfvVar, obj};
        } else {
            ((Object[][]) a2.c)[i2] = new Object[]{nfvVar, obj};
        }
        return new nfw(a2);
    }

    public final Object e(nfv nfvVar) {
        a.x(nfvVar, "key");
        int i = 0;
        while (true) {
            Object[][] objArr = this.g;
            if (i < objArr.length) {
                if (nfvVar.equals(objArr[i][0])) {
                    return this.g[i][1];
                }
                i++;
            } else {
                Object obj = nfvVar.a;
                return null;
            }
        }
    }

    public final boolean f() {
        return Boolean.TRUE.equals(this.h);
    }

    public final String toString() {
        Class<?> cls;
        kzh aA = hgz.aA(this);
        aA.b("deadline", this.b);
        aA.b("authority", null);
        aA.b("callCredentials", null);
        Executor executor = this.c;
        if (executor != null) {
            cls = executor.getClass();
        } else {
            cls = null;
        }
        aA.b("executor", cls);
        aA.b("compressorName", null);
        aA.b("customOptions", Arrays.deepToString(this.g));
        aA.g("waitForReady", f());
        aA.b("maxInboundMessageSize", this.e);
        aA.b("maxOutboundMessageSize", this.f);
        aA.b("onReadyThreshold", null);
        aA.b("streamTracerFactories", this.d);
        return aA.toString();
    }
}
