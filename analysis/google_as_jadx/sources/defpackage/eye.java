package defpackage;

import android.app.prediction.AppPredictionSessionId;
import android.app.prediction.AppTargetId;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: eye  reason: default package */
/* loaded from: classes.dex */
public final class eye extends ofb implements ofx {
    final /* synthetic */ AppPredictionSessionId a;
    final /* synthetic */ String b;
    final /* synthetic */ List c;
    final /* synthetic */ fqf d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eye(fqf fqfVar, AppPredictionSessionId appPredictionSessionId, String str, List list, oei oeiVar) {
        super(2, oeiVar);
        this.d = fqfVar;
        this.a = appPredictionSessionId;
        this.b = str;
        this.c = list;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((eye) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Type inference failed for: r5v6, types: [fjf, java.lang.Object] */
    @Override // defpackage.oev
    public final Object b(Object obj) {
        obr.k(obj);
        AppPredictionSessionId appPredictionSessionId = this.a;
        ogo.e(appPredictionSessionId, "sessionId");
        String str = this.b;
        ogo.e(str, "launchLocation");
        List<AppTargetId> list = this.c;
        ogo.e(list, "targetIds");
        eya eyaVar = (eya) this.d.a;
        String b = eyaVar.i.b(appPredictionSessionId);
        if (b != null) {
            jzm jzmVar = eyaVar.j;
            ogo.e(str, "launchLocation");
            ogo.e(list, "targetIds");
            if (ogo.i(b, "share")) {
                ?? r5 = jzmVar.a;
                ogo.e(list, "<this>");
                Parcel obtain = Parcel.obtain();
                ogo.d(obtain, "obtain(...)");
                ArrayList arrayList = new ArrayList();
                for (AppTargetId appTargetId : list) {
                    String m = fha.m(appTargetId, obtain);
                    if (m != null) {
                        arrayList.add(m);
                    }
                }
                obtain.recycle();
                r5.g(str, arrayList);
            }
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new eye(this.d, this.a, this.b, this.c, oeiVar);
    }
}
