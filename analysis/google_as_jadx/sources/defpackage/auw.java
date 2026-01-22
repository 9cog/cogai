package defpackage;
/* compiled from: PG */
/* renamed from: auw  reason: default package */
/* loaded from: classes.dex */
public final class auw extends aup {
    public auw(avg avgVar) {
        super(avgVar);
    }

    @Override // defpackage.aus
    public final boolean b(awp awpVar) {
        ogo.e(awpVar, "workSpec");
        apu apuVar = awpVar.j.b;
        if (apuVar != apu.UNMETERED && apuVar != apu.TEMPORARILY_UNMETERED) {
            return false;
        }
        return true;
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
        if (audVar.a && !audVar.c) {
            return false;
        }
        return true;
    }
}
