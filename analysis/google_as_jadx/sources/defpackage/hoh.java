package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
/* compiled from: PG */
/* renamed from: hoh  reason: default package */
/* loaded from: classes.dex */
public final class hoh extends hlz {
    public hoh(Context context, Looper looper, hlq hlqVar, hjs hjsVar, hjt hjtVar) {
        super(context, looper, 51, hlqVar, hjsVar, hjtVar);
    }

    @Override // defpackage.hlz, defpackage.hjo
    public final int a() {
        return 9410000;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.hlo
    public final /* synthetic */ IInterface p(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.phenotype.internal.IPhenotypeService");
        if (queryLocalInterface instanceof hog) {
            return (hog) queryLocalInterface;
        }
        return new hog(iBinder);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.hlo
    public final String r() {
        return "com.google.android.gms.phenotype.internal.IPhenotypeService";
    }

    @Override // defpackage.hlo
    protected final String s() {
        return "com.google.android.gms.phenotype.service.START";
    }

    @Override // defpackage.hlo
    public final hiv[] x() {
        return hnp.j;
    }
}
