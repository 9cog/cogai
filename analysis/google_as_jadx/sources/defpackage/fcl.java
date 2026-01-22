package defpackage;
/* compiled from: PG */
/* renamed from: fcl  reason: default package */
/* loaded from: classes.dex */
public final class fcl extends afr {
    @Override // defpackage.afr
    protected final String a() {
        return "INSERT OR ABORT INTO `echo_events` (`event_id`,`entity_type`,`entity_version`,`trigger_time`,`blob`) VALUES (nullif(?, 0),?,?,?,?)";
    }

    @Override // defpackage.afr
    public final /* synthetic */ void b(ajk ajkVar, Object obj) {
        fcs fcsVar = (fcs) obj;
        ajkVar.g(1, fcsVar.a);
        ajkVar.g(2, fcsVar.b);
        ajkVar.g(3, fcsVar.c);
        ajkVar.g(4, fcsVar.d);
        ajkVar.o(fcsVar.e);
    }
}
