package defpackage;
/* compiled from: PG */
/* renamed from: aut  reason: default package */
/* loaded from: classes.dex */
public final class aut extends aup {
    public aut(avg avgVar) {
        super(avgVar);
    }

    @Override // defpackage.aus
    public final boolean b(awp awpVar) {
        ogo.e(awpVar, "workSpec");
        if (awpVar.j.b == apu.CONNECTED) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.aup
    public final int d() {
        return 7;
    }

    @Override // defpackage.aup
    public final /* bridge */ /* synthetic */ boolean e(Object obj) {
        aud audVar = (aud) obj;
        ogo.e(audVar, "value");
        if (audVar.a && audVar.b) {
            return false;
        }
        return true;
    }
}
