package defpackage;

import java.util.concurrent.atomic.AtomicLong;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: igw  reason: default package */
/* loaded from: classes.dex */
public final class igw implements jyj {
    public final hux a;
    public final AtomicLong b = new AtomicLong();
    final /* synthetic */ igx c;
    private final String d;

    public igw(igx igxVar, String str, hux huxVar) {
        this.c = igxVar;
        this.d = str;
        this.a = huxVar;
    }

    @Override // defpackage.jyj
    public final void a(long j) {
        this.b.getAndAdd(j);
        this.b.get();
        int i = iey.a;
    }

    @Override // defpackage.jyj
    public final void b() {
        synchronized (igx.class) {
            if (this.c.c.containsKey(this.d)) {
                this.c.a.execute(new Runnable() { // from class: igv
                    @Override // java.lang.Runnable
                    public final void run() {
                        igw igwVar = igw.this;
                        igwVar.a.c(igwVar.b.get());
                    }
                });
            }
        }
    }
}
