package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: efr  reason: default package */
/* loaded from: classes.dex */
public final class efr extends ofb implements ofx {
    int a;
    final /* synthetic */ efs b;
    final /* synthetic */ ojt c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public efr(efs efsVar, ojt ojtVar, oei oeiVar) {
        super(2, oeiVar);
        this.b = efsVar;
        this.c = ojtVar;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((efr) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            efs efsVar = this.b;
            this.a = 1;
            obj = efsVar.h.y(this);
            if (obj == oeqVar) {
                return oeqVar;
            }
        }
        Context context = (Context) obj;
        if (!context.bindService((Intent) this.b.c.a(context), this.b.d, 1)) {
            this.b.f.a = 0;
            this.c.c(new RemoteException("Connection could not be initiated"));
        } else {
            this.b.f.a = 1;
        }
        return ocn.a;
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new efr(this.b, this.c, oeiVar);
    }
}
