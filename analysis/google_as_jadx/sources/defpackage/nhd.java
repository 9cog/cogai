package defpackage;

import j$.util.DesugarCollections;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.logging.Level;
/* compiled from: PG */
/* renamed from: nhd  reason: default package */
/* loaded from: classes.dex */
public abstract class nhd extends ogl {
    /* JADX WARN: Removed duplicated region for block: B:16:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0098 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public nju a() {
        njy njyVar;
        ogl d = d();
        nxd nxdVar = (nxd) d;
        nxb nxbVar = nxdVar.g;
        ogl.P();
        ArrayList arrayList = new ArrayList();
        njy njyVar2 = null;
        if (nxdVar.m) {
            try {
                njyVar = (njy) Class.forName("nnb").getDeclaredMethod("getServerStreamTracerFactory", Boolean.TYPE, Boolean.TYPE, Boolean.TYPE).invoke(null, Boolean.valueOf(((nxd) d).n), Boolean.valueOf(((nxd) d).o), false);
            } catch (ClassNotFoundException e) {
                nxd.a.logp(Level.FINE, "io.grpc.internal.ServerImplBuilder", "getTracerFactories", "Unable to apply census stats", (Throwable) e);
                njyVar = null;
                if (njyVar != null) {
                }
                if (nxdVar.p) {
                }
                arrayList.addAll(nxdVar.f);
                arrayList.trimToSize();
                return new nxa(nxdVar, nxbVar.a(DesugarCollections.unmodifiableList(arrayList)), ngt.d);
            } catch (IllegalAccessException e2) {
                nxd.a.logp(Level.FINE, "io.grpc.internal.ServerImplBuilder", "getTracerFactories", "Unable to apply census stats", (Throwable) e2);
                njyVar = null;
                if (njyVar != null) {
                }
                if (nxdVar.p) {
                }
                arrayList.addAll(nxdVar.f);
                arrayList.trimToSize();
                return new nxa(nxdVar, nxbVar.a(DesugarCollections.unmodifiableList(arrayList)), ngt.d);
            } catch (NoSuchMethodException e3) {
                nxd.a.logp(Level.FINE, "io.grpc.internal.ServerImplBuilder", "getTracerFactories", "Unable to apply census stats", (Throwable) e3);
                njyVar = null;
                if (njyVar != null) {
                }
                if (nxdVar.p) {
                }
                arrayList.addAll(nxdVar.f);
                arrayList.trimToSize();
                return new nxa(nxdVar, nxbVar.a(DesugarCollections.unmodifiableList(arrayList)), ngt.d);
            } catch (InvocationTargetException e4) {
                nxd.a.logp(Level.FINE, "io.grpc.internal.ServerImplBuilder", "getTracerFactories", "Unable to apply census stats", (Throwable) e4);
                njyVar = null;
                if (njyVar != null) {
                }
                if (nxdVar.p) {
                }
                arrayList.addAll(nxdVar.f);
                arrayList.trimToSize();
                return new nxa(nxdVar, nxbVar.a(DesugarCollections.unmodifiableList(arrayList)), ngt.d);
            }
            if (njyVar != null) {
                arrayList.add(njyVar);
            }
        }
        if (nxdVar.p) {
            try {
                njyVar2 = (njy) Class.forName("nnc").getDeclaredMethod("getServerStreamTracerFactory", null).invoke(null, null);
            } catch (ClassNotFoundException e5) {
                nxd.a.logp(Level.FINE, "io.grpc.internal.ServerImplBuilder", "getTracerFactories", "Unable to apply census stats", (Throwable) e5);
            } catch (IllegalAccessException e6) {
                nxd.a.logp(Level.FINE, "io.grpc.internal.ServerImplBuilder", "getTracerFactories", "Unable to apply census stats", (Throwable) e6);
            } catch (NoSuchMethodException e7) {
                nxd.a.logp(Level.FINE, "io.grpc.internal.ServerImplBuilder", "getTracerFactories", "Unable to apply census stats", (Throwable) e7);
            } catch (InvocationTargetException e8) {
                nxd.a.logp(Level.FINE, "io.grpc.internal.ServerImplBuilder", "getTracerFactories", "Unable to apply census stats", (Throwable) e8);
            }
            if (njyVar2 != null) {
                arrayList.add(njyVar2);
            }
        }
        arrayList.addAll(nxdVar.f);
        arrayList.trimToSize();
        return new nxa(nxdVar, nxbVar.a(DesugarCollections.unmodifiableList(arrayList)), ngt.d);
    }

    public final void b(Executor executor) {
        nud nudVar;
        ogl d = d();
        if (executor != null) {
            nudVar = new nqu(executor);
        } else {
            nudVar = nxd.b;
        }
        ((nxd) d).i = nudVar;
    }

    public final void c(nhf nhfVar) {
        ogl d = d();
        if (nhfVar == null) {
            nhfVar = nxd.c;
        }
        ((nxd) d).h = nhfVar;
    }

    public abstract ogl d();

    public final String toString() {
        kzh aA = hgz.aA(this);
        aA.b("delegate", d());
        return aA.toString();
    }
}
