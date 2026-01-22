package defpackage;
/* compiled from: PG */
/* renamed from: blm  reason: default package */
/* loaded from: classes.dex */
public final class blm extends afr {
    @Override // defpackage.afr
    protected final String a() {
        return "INSERT OR REPLACE INTO `action_invocation_meta` (`table_name`,`last_updated_time_in_millis`) VALUES (?,?)";
    }

    @Override // defpackage.afr
    public final /* synthetic */ void b(ajk ajkVar, Object obj) {
        blk blkVar = (blk) obj;
        ajkVar.i(1, blkVar.a);
        ajkVar.g(2, blkVar.b);
    }
}
