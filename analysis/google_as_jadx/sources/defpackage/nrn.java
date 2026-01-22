package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: nrn  reason: default package */
/* loaded from: classes.dex */
public final class nrn {
    private static final Logger f = Logger.getLogger(nrn.class.getName());
    public final long a;
    public final kzz b;
    public Map c = new LinkedHashMap();
    public boolean d;
    public Throwable e;

    public nrn(long j, kzz kzzVar) {
        this.a = j;
        this.b = kzzVar;
    }

    public static void a(Executor executor, Runnable runnable) {
        try {
            executor.execute(runnable);
        } catch (Throwable th) {
            f.logp(Level.SEVERE, "io.grpc.internal.Http2Ping", "doExecute", "Failed to execute PingCallback", th);
        }
    }

    public static void b(pac pacVar, Executor executor) {
        a(executor, new nrm(pacVar));
    }
}
