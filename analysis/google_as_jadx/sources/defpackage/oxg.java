package defpackage;

import android.util.Log;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;
/* compiled from: PG */
/* renamed from: oxg  reason: default package */
/* loaded from: classes.dex */
public final class oxg extends Handler {
    public static final oxg a = new oxg();

    private oxg() {
    }

    @Override // java.util.logging.Handler
    public final void publish(LogRecord logRecord) {
        int i;
        int min;
        ogo.e(logRecord, "record");
        CopyOnWriteArraySet copyOnWriteArraySet = oxf.a;
        String loggerName = logRecord.getLoggerName();
        ogo.d(loggerName, "getLoggerName(...)");
        if (logRecord.getLevel().intValue() > Level.INFO.intValue()) {
            i = 5;
        } else if (logRecord.getLevel().intValue() == Level.INFO.intValue()) {
            i = 4;
        } else {
            i = 3;
        }
        String message = logRecord.getMessage();
        ogo.d(message, "getMessage(...)");
        Throwable thrown = logRecord.getThrown();
        ogo.e(loggerName, "loggerName");
        ogo.e(message, "message");
        String str = (String) oxf.b.get(loggerName);
        if (str == null) {
            str = ogy.w(loggerName, 23);
        }
        if (Log.isLoggable(str, i)) {
            if (thrown != null) {
                message = message + "\n" + Log.getStackTraceString(thrown);
            }
            int length = message.length();
            int i2 = 0;
            while (i2 < length) {
                int E = ogy.E(message, '\n', i2, 4);
                if (E == -1) {
                    E = length;
                }
                while (true) {
                    min = Math.min(E, i2 + 4000);
                    String substring = message.substring(i2, min);
                    ogo.d(substring, "substring(...)");
                    Log.println(i, str, substring);
                    if (min >= E) {
                        break;
                    }
                    i2 = min;
                }
                i2 = min + 1;
            }
        }
    }

    @Override // java.util.logging.Handler
    public final void close() {
    }

    @Override // java.util.logging.Handler
    public final void flush() {
    }
}
