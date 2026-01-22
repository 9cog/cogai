package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nus  reason: default package */
/* loaded from: classes.dex */
public final class nus extends nig {
    public final nif a;
    final /* synthetic */ nut b;
    private final AtomicBoolean c = new AtomicBoolean(false);

    public nus(nut nutVar, nif nifVar) {
        this.b = nutVar;
        this.a = nifVar;
    }

    @Override // defpackage.nig
    public final nic a(nid nidVar) {
        if (this.c.compareAndSet(false, true)) {
            this.b.f.c().execute(new nur(this));
        }
        return nic.a;
    }
}
