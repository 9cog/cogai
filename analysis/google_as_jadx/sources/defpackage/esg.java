package defpackage;
/* compiled from: PG */
/* renamed from: esg  reason: default package */
/* loaded from: classes.dex */
public final class esg extends ogp implements oft {
    final /* synthetic */ oft a;
    private final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public esg(oft oftVar, int i) {
        super(1);
        this.b = i;
        this.a = oftVar;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    evb evbVar = (evb) obj;
                    ogo.e(evbVar, "it");
                    return (Boolean) this.a.a(evbVar.a());
                }
                eur eurVar = (eur) obj;
                ogo.e(eurVar, "it");
                return (Boolean) this.a.a(eurVar.a());
            }
            etl etlVar = (etl) obj;
            ogo.e(etlVar, "it");
            return (Boolean) this.a.a(etlVar.a());
        }
        ets etsVar = (ets) obj;
        ogo.e(etsVar, "it");
        return (Boolean) this.a.a(etsVar.a());
    }
}
