package defpackage;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
/* compiled from: PG */
/* renamed from: lns  reason: default package */
/* loaded from: classes.dex */
public abstract class lns {
    public final lpp a;

    /* JADX INFO: Access modifiers changed from: protected */
    public lns(lpp lppVar) {
        this.a = lppVar;
    }

    public static void j(String str, lpo lpoVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ").format(new Date(TimeUnit.NANOSECONDS.toMillis(lpoVar.e()))));
        sb.append(": logging error [");
        lre.f(1, lpoVar.f(), sb);
        sb.append("]: ");
        sb.append(str);
        System.err.println(sb);
        System.err.flush();
    }

    public abstract loq a(Level level);

    public final loq b() {
        return a(Level.CONFIG);
    }

    public final loq c() {
        return a(Level.FINE);
    }

    public final loq d() {
        return a(Level.FINER);
    }

    public final loq e() {
        return a(Level.FINEST);
    }

    public final loq f() {
        return a(Level.INFO);
    }

    public final loq g() {
        return a(Level.SEVERE);
    }

    public final loq h() {
        return a(Level.WARNING);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final String i() {
        return this.a.d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean k(Level level) {
        return this.a.b(level);
    }
}
