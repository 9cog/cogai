package defpackage;

import android.content.DialogInterface;
/* compiled from: PG */
/* renamed from: adx  reason: default package */
/* loaded from: classes.dex */
final class adx implements DialogInterface.OnMultiChoiceClickListener {
    final /* synthetic */ ady a;

    public adx(ady adyVar) {
        this.a = adyVar;
    }

    @Override // android.content.DialogInterface.OnMultiChoiceClickListener
    public final void onClick(DialogInterface dialogInterface, int i, boolean z) {
        ady adyVar = this.a;
        boolean z2 = adyVar.af;
        if (z) {
            adyVar.af = z2 | adyVar.ae.add(adyVar.ah[i].toString());
            return;
        }
        adyVar.af = z2 | adyVar.ae.remove(adyVar.ah[i].toString());
    }
}
