package defpackage;

import android.content.Context;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ars  reason: default package */
/* loaded from: classes.dex */
public final class ars extends ofb implements ofx {
    /* synthetic */ boolean a;
    final /* synthetic */ Context b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ars(Context context, oei oeiVar) {
        super(2, oeiVar);
        this.b = context;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((ars) c(bool, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        obr.k(obj);
        axw.a(this.b, RescheduleReceiver.class, this.a);
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        ars arsVar = new ars(this.b, oeiVar);
        arsVar.a = ((Boolean) obj).booleanValue();
        return arsVar;
    }
}
