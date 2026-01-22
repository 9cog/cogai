package defpackage;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: jja  reason: default package */
/* loaded from: classes.dex */
public final class jja implements jis {
    public static final long a = TimeUnit.MINUTES.toNanos(20);
    public final Deque b = new ArrayDeque();
    public final Object c = new Object();
    public final int d;
    public final jjw e;
    private final jjf f;

    /* JADX WARN: Type inference failed for: r5v4, types: [obt, java.lang.Object] */
    public jja(ict ictVar, kzi kziVar, kzi kziVar2, jjb jjbVar) {
        jjf jjfVar = (jjf) kziVar2.c(jjf.a());
        this.f = jjfVar;
        kzi kziVar3 = jjbVar.c;
        int i = jjfVar.a;
        Integer valueOf = Integer.valueOf(i);
        kziVar3.c(valueOf);
        valueOf.getClass();
        this.d = ((Integer) kziVar.c(0)).intValue();
        ((hnd) ictVar.a.a()).getClass();
        jjw jjwVar = new jjw((kzi) ((nee) ictVar.b).a, i);
        this.e = jjwVar;
        synchronized (jjwVar.a) {
            kzi.h(this);
        }
    }

    public static jjj a(jjv jjvVar) {
        int i = jjvVar.b;
        if (i != 0) {
            int i2 = i - 1;
            lgq lgqVar = jjvVar.a;
            if (i2 != 3) {
                return ((jjp) hgz.v(lgqVar)).e.b();
            }
            return ((jjp) lgqVar.get(0)).e.b();
        }
        throw null;
    }
}
