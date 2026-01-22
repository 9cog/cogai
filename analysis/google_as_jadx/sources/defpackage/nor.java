package defpackage;

import java.text.MessageFormat;
import java.util.logging.Level;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nor  reason: default package */
/* loaded from: classes.dex */
public final class nor extends nfy {
    private final nos a;

    public nor(nos nosVar, nxv nxvVar) {
        a.x(nosVar, "tracer");
        this.a = nosVar;
        a.x(nxvVar, "time");
    }

    public static Level c(int i) {
        int i2 = i - 1;
        if (i2 != 1) {
            if (i2 != 2 && i2 != 3) {
                return Level.FINEST;
            }
            return Level.FINE;
        }
        return Level.FINER;
    }

    private final void d(int i) {
        if (i != 1) {
            synchronized (this.a.b) {
            }
        }
    }

    @Override // defpackage.nfy
    public final void a(int i, String str) {
        Level c = c(i);
        if (nos.a.isLoggable(c)) {
            nos.a(this.a.c, c, str);
        }
        d(i);
    }

    @Override // defpackage.nfy
    public final void b(int i, String str, Object... objArr) {
        String str2;
        Level c = c(i);
        d(i);
        if (nos.a.isLoggable(c)) {
            str2 = MessageFormat.format(str, objArr);
        } else {
            str2 = null;
        }
        a(i, str2);
    }
}
