package defpackage;

import j$.time.Instant;
import java.util.UUID;
/* compiled from: PG */
/* renamed from: fyv  reason: default package */
/* loaded from: classes.dex */
public final class fyv extends ofb implements ofx {
    int a;
    final /* synthetic */ fyw b;
    final /* synthetic */ String c;
    final /* synthetic */ long d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fyv(fyw fywVar, String str, long j, oei oeiVar) {
        super(2, oeiVar);
        this.b = fywVar;
        this.c = str;
        this.d = j;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((fyv) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            dpe dpeVar = this.b.b;
            if (dpeVar != null) {
                String uuid = UUID.randomUUID().toString();
                ogo.d(uuid, "toString(...)");
                String str = this.c;
                Instant now = Instant.now();
                ogo.d(now, "instant(...)");
                new dpd(uuid, str, now, this.d, "ConversationProcessorImpl");
                this.a = 1;
                obj = dpeVar.a();
                if (obj == oeqVar) {
                    return oeqVar;
                }
            }
            return ocn.a;
        }
        Boolean bool = (Boolean) obj;
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new fyv(this.b, this.c, this.d, oeiVar);
    }
}
