package defpackage;

import java.util.ArrayList;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nqh  reason: default package */
/* loaded from: classes.dex */
public final class nqh implements npd {
    public final npd a;
    public volatile boolean b;
    public List c = new ArrayList();

    public nqh(npd npdVar) {
        this.a = npdVar;
    }

    private final void b(Runnable runnable) {
        synchronized (this) {
            if (!this.b) {
                this.c.add(runnable);
            } else {
                runnable.run();
            }
        }
    }

    @Override // defpackage.npd
    public final void a(nkf nkfVar, npc npcVar, niy niyVar) {
        b(new nqg(this, nkfVar, npcVar, niyVar));
    }

    @Override // defpackage.npd
    public final void c(niy niyVar) {
        b(new nqd(this, niyVar, 6));
    }

    @Override // defpackage.nxu
    public final void d(nxt nxtVar) {
        if (this.b) {
            this.a.d(nxtVar);
        } else {
            b(new nqd(this, nxtVar, 5, null));
        }
    }

    @Override // defpackage.nxu
    public final void e() {
        if (this.b) {
            this.a.e();
        } else {
            b(new nqf(this, 4));
        }
    }
}
