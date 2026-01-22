package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URI;
import java.util.ArrayList;
import java.util.logging.Level;
/* compiled from: PG */
/* renamed from: ngz  reason: default package */
/* loaded from: classes.dex */
public abstract class ngz extends nio {
    /* JADX WARN: Can't wrap try/catch for region: R(12:11|12|(10:34|35|(1:16)|17|18|19|20|(1:22)|23|24)|14|(0)|17|18|19|20|(0)|23|24) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00c4, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00c5, code lost:
        defpackage.ntm.a.logp(java.util.logging.Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (java.lang.Throwable) r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00d5, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00d6, code lost:
        defpackage.ntm.a.logp(java.util.logging.Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (java.lang.Throwable) r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00e6, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00e7, code lost:
        defpackage.ntm.a.logp(java.util.logging.Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (java.lang.Throwable) r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00f7, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00f8, code lost:
        defpackage.ntm.a.logp(java.util.logging.Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (java.lang.Throwable) r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0109  */
    @Override // defpackage.nio
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public nim a() {
        nga ngaVar;
        nio b = b();
        ntm ntmVar = (ntm) b;
        npg a = ntmVar.x.a();
        par e = ntm.e(ntmVar.k, ntmVar.i, a.b());
        Object obj = e.a;
        Object obj2 = e.b;
        nxq nxqVar = new nxq(nrh.n);
        Object obj3 = e.a;
        lab labVar = nrh.p;
        ((URI) obj3).toString();
        ArrayList arrayList = new ArrayList(ntmVar.h);
        int i = 0;
        while (true) {
            nga ngaVar2 = null;
            if (i < arrayList.size()) {
                if (!(arrayList.get(i) instanceof ntl)) {
                    i++;
                } else {
                    nin ninVar = ((ntl) arrayList.get(i)).a;
                    throw null;
                }
            } else {
                ogl.P();
                boolean z = ntmVar.s;
                Method method = ntm.e;
                if (method != null) {
                    try {
                        ngaVar = (nga) method.invoke(null, Boolean.valueOf(((ntm) b).t), Boolean.valueOf(((ntm) b).u), false, Boolean.valueOf(((ntm) b).v));
                    } catch (IllegalAccessException e2) {
                        ntm.a.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e2);
                    } catch (InvocationTargetException e3) {
                        ntm.a.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e3);
                    }
                    if (ngaVar != null) {
                        arrayList.add(0, ngaVar);
                    }
                    boolean z2 = ntmVar.w;
                    ngaVar2 = (nga) Class.forName("nnc").getDeclaredMethod("getClientInterceptor", null).invoke(null, null);
                    if (ngaVar2 != null) {
                        arrayList.add(0, ngaVar2);
                    }
                    return new nto(new ntg(ntmVar, a, (URI) obj, (njk) obj2, nxqVar, labVar, arrayList, nxv.a));
                }
                ngaVar = null;
                if (ngaVar != null) {
                }
                boolean z22 = ntmVar.w;
                ngaVar2 = (nga) Class.forName("nnc").getDeclaredMethod("getClientInterceptor", null).invoke(null, null);
                if (ngaVar2 != null) {
                }
                return new nto(new ntg(ntmVar, a, (URI) obj, (njk) obj2, nxqVar, labVar, arrayList, nxv.a));
            }
        }
    }

    public abstract nio b();

    public final String toString() {
        kzh aA = hgz.aA(this);
        aA.b("delegate", b());
        return aA.toString();
    }
}
