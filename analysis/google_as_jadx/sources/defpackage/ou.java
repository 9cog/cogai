package defpackage;

import android.os.Looper;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: ou  reason: default package */
/* loaded from: classes.dex */
public final class ou extends a {
    public static final Executor a = new ot();
    private static volatile ou c;
    public final a b;
    private final a d;

    private ou() {
        super(null, null);
        ow owVar = new ow();
        this.d = owVar;
        this.b = owVar;
    }

    public static ou au() {
        if (c == null) {
            synchronized (ou.class) {
                if (c == null) {
                    c = new ou();
                }
            }
        }
        return c;
    }

    public final boolean av() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return true;
        }
        return false;
    }
}
