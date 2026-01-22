package defpackage;

import j$.time.Instant;
import java.util.UUID;
/* compiled from: PG */
/* renamed from: fzi  reason: default package */
/* loaded from: classes.dex */
public final class fzi extends ofb implements ofx {
    int a;
    final /* synthetic */ fzl b;
    final /* synthetic */ String c;
    final /* synthetic */ long d;
    final /* synthetic */ long e;
    final /* synthetic */ String f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fzi(fzl fzlVar, String str, long j, long j2, String str2, oei oeiVar) {
        super(2, oeiVar);
        this.b = fzlVar;
        this.c = str;
        this.d = j;
        this.e = j2;
        this.f = str2;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((fzi) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            dpe dpeVar = this.b.e;
            if (dpeVar != null) {
                String uuid = UUID.randomUUID().toString();
                ogo.d(uuid, "toString(...)");
                String str = this.c;
                Instant now = Instant.now();
                ogo.d(now, "instant(...)");
                new dpd(uuid, str, now, this.d - this.e, this.f);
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
        return new fzi(this.b, this.c, this.d, this.e, this.f, oeiVar);
    }
}
