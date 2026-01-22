package defpackage;
/* compiled from: PG */
/* renamed from: nog  reason: default package */
/* loaded from: classes.dex */
public final class nog {
    public final nia a;
    public nii b;
    public nij c;
    final /* synthetic */ par d;

    public nog(par parVar, nia niaVar) {
        this.d = parVar;
        this.a = niaVar;
        nij a = ((nil) parVar.a).a((String) parVar.b);
        this.c = a;
        if (a != null) {
            this.b = a.a(niaVar);
            return;
        }
        Object obj = parVar.b;
        throw new IllegalStateException("Could not find policy '" + ((String) obj) + "'. Make sure its implementation is either registered to LoadBalancerRegistry or included in META-INF/services/io.grpc.LoadBalancerProvider from your jar files.");
    }
}
