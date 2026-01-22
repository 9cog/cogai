package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: oax  reason: default package */
/* loaded from: classes.dex */
public final class oax {
    static final nfv a;
    public static final /* synthetic */ int b = 0;
    private static final Logger c = Logger.getLogger(oax.class.getName());

    static {
        if (!hgz.ay(System.getenv("GRPC_CLIENT_CALL_REJECT_RUNNABLE"))) {
            Boolean.parseBoolean(System.getenv("GRPC_CLIENT_CALL_REJECT_RUNNABLE"));
        }
        a = new nfv("internal-stub-type");
    }

    private oax() {
    }

    public static man a(nfz nfzVar, Object obj) {
        oas oasVar = new oas(nfzVar);
        e(nfzVar, obj, new oaw(oasVar));
        return oasVar;
    }

    public static void b(nfz nfzVar, Object obj, obe obeVar) {
        e(nfzVar, obj, new oau(obeVar, new oar(nfzVar)));
    }

    public static void c(nfz nfzVar, oat oatVar) {
        nfzVar.e(oatVar, new niy());
        oatVar.f();
    }

    private static RuntimeException d(nfz nfzVar, Throwable th) {
        try {
            nfzVar.a(null, th);
        } catch (Error | RuntimeException e) {
            c.logp(Level.SEVERE, "io.grpc.stub.ClientCalls", "cancelThrow", "RuntimeException encountered while closing call", e);
        }
        if (!(th instanceof RuntimeException)) {
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new AssertionError(th);
        }
        throw ((RuntimeException) th);
    }

    private static void e(nfz nfzVar, Object obj, oat oatVar) {
        c(nfzVar, oatVar);
        try {
            nfzVar.d(obj);
            nfzVar.b();
        } catch (Error | RuntimeException e) {
            throw d(nfzVar, e);
        }
    }
}
