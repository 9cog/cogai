package defpackage;

import j$.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PG */
/* renamed from: nul  reason: default package */
/* loaded from: classes.dex */
final class nul extends nig {
    final /* synthetic */ nun a;
    private final nun b;
    private final AtomicBoolean c = new AtomicBoolean(false);

    public nul(nun nunVar, nun nunVar2) {
        this.a = nunVar;
        this.b = nunVar2;
    }

    @Override // defpackage.nig
    public final nic a(nid nidVar) {
        if (this.c.compareAndSet(false, true)) {
            nun nunVar = this.a;
            nun nunVar2 = this.b;
            nkl c = nunVar.g.c();
            Objects.requireNonNull(nunVar2);
            c.execute(new nug(nunVar2, 2, null));
        }
        return nic.a;
    }
}
