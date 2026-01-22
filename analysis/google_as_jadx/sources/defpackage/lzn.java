package defpackage;

import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: lzn  reason: default package */
/* loaded from: classes.dex */
public final class lzn {
    private static final mam c = new mam(lzn.class);
    public lzm a;
    public boolean b;

    public static void a(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            Logger a = c.a();
            Level level = Level.SEVERE;
            String obj = runnable.toString();
            String valueOf = String.valueOf(executor);
            a.logp(level, "com.google.common.util.concurrent.ExecutionList", "executeListener", "RuntimeException while executing runnable " + obj + " with executor " + valueOf, (Throwable) e);
        }
    }
}
