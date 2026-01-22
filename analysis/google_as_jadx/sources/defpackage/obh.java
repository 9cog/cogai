package defpackage;

import java.util.logging.Level;
/* compiled from: PG */
/* renamed from: obh  reason: default package */
/* loaded from: classes.dex */
public class obh {
    public final Object a;
    public final nii b;
    final /* synthetic */ obj e;
    public nig d = new nhz(nic.a);
    public ngi c = ngi.CONNECTING;

    public obh(obj objVar, Object obj, nhy nhyVar) {
        this.e = objVar;
        this.a = obj;
        this.b = nhyVar.a(a());
    }

    protected obg a() {
        return new obg(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void b() {
        this.b.e();
        this.c = ngi.SHUTDOWN;
        obj.f.logp(Level.FINE, "io.grpc.util.MultiChildLoadBalancer$ChildLbState", "shutdown", "Child balancer {0} deleted", this.a);
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.c);
        String valueOf3 = String.valueOf(this.d.getClass());
        String valueOf4 = String.valueOf(this.b);
        return "Address = " + valueOf + ", state = " + valueOf2 + ", picker type: " + valueOf3 + ", lb: " + valueOf4;
    }
}
