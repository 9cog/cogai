package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
/* compiled from: PG */
/* renamed from: fik  reason: default package */
/* loaded from: classes.dex */
final class fik extends ofb implements ofx {
    int a;
    final /* synthetic */ fil b;
    private /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fik(fil filVar, oei oeiVar) {
        super(2, oeiVar);
        this.b = filVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((fik) c((onn) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            onn onnVar = (onn) this.c;
            fij fijVar = new fij(onnVar, this.b, new Handler(Looper.getMainLooper()));
            fil filVar = this.b;
            filVar.a.getContentResolver().registerContentObserver(Settings.Secure.getUriFor("selected_search_engine"), false, fijVar);
            fii fiiVar = new fii(this.b, fijVar);
            this.a = 1;
            if (ogo.z(onnVar, fiiVar, this) == oeqVar) {
                return oeqVar;
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        fik fikVar = new fik(this.b, oeiVar);
        fikVar.c = obj;
        return fikVar;
    }
}
