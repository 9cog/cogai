package defpackage;
/* compiled from: PG */
/* renamed from: him  reason: default package */
/* loaded from: classes.dex */
public final class him extends hdv {
    static final heb a = new heb("PcsSurvey__enable_survey", false);
    public final hei b;

    public him(hei heiVar) {
        this.b = heiVar;
    }

    @Override // defpackage.hdv
    public final /* synthetic */ Object a() {
        hij hijVar = new hij();
        hijVar.a(false);
        hijVar.a(hfc.c(this.b, a).booleanValue());
        if (hijVar.b == 1) {
            return new hik(hijVar.a);
        }
        throw new IllegalStateException("Missing required properties: enableSurvey");
    }
}
