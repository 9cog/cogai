package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: aum  reason: default package */
/* loaded from: classes.dex */
public final class aum extends ogp implements ofi {
    final /* synthetic */ aup a;
    final /* synthetic */ aun b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aum(aup aupVar, aun aunVar) {
        super(0);
        this.a = aupVar;
        this.b = aunVar;
    }

    @Override // defpackage.ofi
    public final /* bridge */ /* synthetic */ Object a() {
        aun aunVar = this.b;
        avg avgVar = this.a.a;
        synchronized (avgVar.b) {
            if (avgVar.c.remove(aunVar) && avgVar.c.isEmpty()) {
                avgVar.e();
            }
        }
        return ocn.a;
    }
}
