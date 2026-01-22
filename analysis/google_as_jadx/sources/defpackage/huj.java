package defpackage;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
/* compiled from: PG */
/* renamed from: huj  reason: default package */
/* loaded from: classes.dex */
public final class huj extends Exception {
    public final lgq a;

    private huj(String str, Throwable th, lgq lgqVar) {
        super(str, th);
        this.a = lgqVar;
    }

    static Throwable a(Throwable th) {
        Throwable cause = th.getCause();
        if (cause != null && th.getClass().equals(ExecutionException.class)) {
            return a(cause);
        }
        return th;
    }

    public static void b(Collection collection, Object... objArr) {
        Iterator it = collection.iterator();
        lgl lglVar = null;
        while (it.hasNext()) {
            try {
                mgb.P((man) it.next());
            } catch (CancellationException | ExecutionException e) {
                if (lglVar == null) {
                    int i = lgq.d;
                    lglVar = new lgl();
                }
                lglVar.h(a(e));
            }
        }
        if (lglVar == null) {
            return;
        }
        lgq f = lglVar.f();
        String format = String.format(Locale.US, "Failed to download file group %s", objArr);
        int i2 = ((lmc) f).c;
        if (i2 > 1) {
            String str = format + "\n" + i2 + " failure(s) in total:\n";
            try {
                StringWriter stringWriter = new StringWriter();
                PrintWriter printWriter = new PrintWriter(stringWriter);
                try {
                    printWriter.println(str);
                    int i3 = 0;
                    while (i3 < ((lmc) f).c) {
                        i3++;
                        printWriter.printf("--- Failure %d ----------------------------\n", Integer.valueOf(i3));
                        printWriter.println(c((Throwable) f.get(i3), 1));
                    }
                    printWriter.println("-------------------------------------------");
                    format = stringWriter.toString();
                    printWriter.close();
                    stringWriter.close();
                } catch (Throwable th) {
                    try {
                        printWriter.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                format = "Failed to build string from throwables: ".concat(th3.toString());
            }
        }
        throw new huj(format, (Throwable) f.get(0), f);
    }

    private static String c(Throwable th, int i) {
        String str = th.getClass().getName() + ": " + th.getMessage();
        Throwable cause = th.getCause();
        if (cause != null) {
            if (i >= 5) {
                return str.concat("\n(...)");
            }
            return str + "\nCaused by: " + c(cause, i + 1);
        }
        return str;
    }
}
