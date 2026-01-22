package defpackage;
/* compiled from: PG */
/* renamed from: blc  reason: default package */
/* loaded from: classes.dex */
public final class blc extends afr {
    @Override // defpackage.afr
    protected final String a() {
        return "INSERT OR REPLACE INTO `action_invocations` (`app_key`,`frequency_score`,`last_invoke_time_in_millis`) VALUES (?,?,?)";
    }

    @Override // defpackage.afr
    public final /* synthetic */ void b(ajk ajkVar, Object obj) {
        bla blaVar = (bla) obj;
        ajkVar.i(1, blaVar.a);
        ajkVar.f(2, blaVar.b);
        ajkVar.g(3, blaVar.c);
    }
}
