package defpackage;

import java.util.logging.Level;
/* compiled from: PG */
/* renamed from: nuh  reason: default package */
/* loaded from: classes.dex */
final class nuh implements nih {
    public num a;
    final /* synthetic */ nun b;

    public nuh(nun nunVar) {
        this.b = nunVar;
    }

    @Override // defpackage.nih
    public final void a(ngj ngjVar) {
        if (!this.b.n) {
            nun.f.logp(Level.FINE, "io.grpc.internal.PickFirstLeafLoadBalancer$HealthListener", "onSubchannelState", "Received health status {0} for subchannel {1}", new Object[]{ngjVar, this.a.a});
            this.a.d = ngjVar;
            if (this.b.i.f()) {
                num numVar = this.a;
                nun nunVar = this.b;
                if (numVar == nunVar.h.get(nunVar.i.b())) {
                    this.b.i(this.a);
                    return;
                }
                return;
            }
            return;
        }
        nun.f.logp(Level.WARNING, "io.grpc.internal.PickFirstLeafLoadBalancer$HealthListener", "onSubchannelState", "Ignoring health status {0} for subchannel {1} as this is not under a petiole policy", new Object[]{ngjVar, this.a.a});
    }
}
