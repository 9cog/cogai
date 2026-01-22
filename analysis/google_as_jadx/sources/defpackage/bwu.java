package defpackage;

import android.os.CancellationSignal;
import android.service.autofill.augmented.FillCallback;
import android.service.autofill.augmented.FillController;
import android.service.autofill.augmented.FillRequest;
/* compiled from: PG */
/* renamed from: bwu  reason: default package */
/* loaded from: classes.dex */
final class bwu extends ofb implements ofx {
    int a;
    final /* synthetic */ bwx b;
    final /* synthetic */ FillRequest c;
    final /* synthetic */ CancellationSignal d;
    final /* synthetic */ FillController e;
    final /* synthetic */ FillCallback f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bwu(bwx bwxVar, FillRequest fillRequest, CancellationSignal cancellationSignal, FillController fillController, FillCallback fillCallback, oei oeiVar) {
        super(2, oeiVar);
        this.b = bwxVar;
        this.c = fillRequest;
        this.d = cancellationSignal;
        this.e = fillController;
        this.f = fillCallback;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bwu) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            bwx bwxVar = this.b;
            abs absVar = new abs(this.c);
            bdx bdxVar = new bdx(this.d);
            bdy bdyVar = new bdy(this.e, (byte[]) null);
            bdx bdxVar2 = new bdx(this.f);
            bdy bdyVar2 = new bdy();
            this.a = 1;
            if (bwxVar.e(absVar, bdxVar, bdyVar, bdxVar2, bdyVar2, this) == oeqVar) {
                return oeqVar;
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new bwu(this.b, this.c, this.d, this.e, this.f, oeiVar);
    }
}
