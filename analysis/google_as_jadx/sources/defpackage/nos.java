package defpackage;

import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nos  reason: default package */
/* loaded from: classes.dex */
public final class nos {
    static final Logger a = Logger.getLogger(nfy.class.getName());
    public final Object b = new Object();
    public final nho c;

    public nos(nho nhoVar, long j, String str) {
        a.x(nhoVar, "logId");
        this.c = nhoVar;
        nhh nhhVar = new nhh();
        nhhVar.a = str.concat(" created");
        nhhVar.b = nhi.CT_INFO;
        nhhVar.b(j);
        b(nhhVar.a());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(nho nhoVar, Level level, String str) {
        Logger logger = a;
        if (logger.isLoggable(level)) {
            String obj = nhoVar.toString();
            LogRecord logRecord = new LogRecord(level, "[" + obj + "] " + str);
            logRecord.setLoggerName(logger.getName());
            logRecord.setSourceClassName(logger.getName());
            logRecord.setSourceMethodName("log");
            logger.log(logRecord);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b(nhj nhjVar) {
        Level level;
        int ordinal = nhjVar.b.ordinal();
        if (ordinal != 2) {
            if (ordinal != 3) {
                level = Level.FINEST;
            } else {
                level = Level.FINE;
            }
        } else {
            level = Level.FINER;
        }
        synchronized (this.b) {
        }
        a(this.c, level, nhjVar.a);
    }
}
