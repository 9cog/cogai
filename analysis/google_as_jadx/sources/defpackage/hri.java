package defpackage;

import java.util.concurrent.Delayed;
import java.util.concurrent.TimeUnit;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: hri  reason: default package */
/* loaded from: classes.dex */
public final class hri extends lzy implements map {
    public volatile map a;

    public hri(man manVar, map mapVar) {
        super(manVar);
        this.a = mapVar;
        manVar.c(new Runnable() { // from class: hrh
            @Override // java.lang.Runnable
            public final void run() {
                hri.this.a.cancel(false);
            }
        }, lzj.a);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Delayed delayed) {
        return this.a.compareTo(delayed);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.a.getDelay(timeUnit);
    }
}
