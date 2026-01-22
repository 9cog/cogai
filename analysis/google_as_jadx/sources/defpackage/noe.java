package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;
/* compiled from: PG */
/* renamed from: noe  reason: default package */
/* loaded from: classes.dex */
public final class noe {
    public static final Logger a = Logger.getLogger(noe.class.getName());
    public final String b;
    public final AtomicLong c;

    public noe(long j) {
        boolean z;
        AtomicLong atomicLong = new AtomicLong();
        this.c = atomicLong;
        if (j > 0) {
            z = true;
        } else {
            z = false;
        }
        hgz.ab(z, "value must be positive");
        this.b = "keepalive time nanos";
        atomicLong.set(j);
    }
}
