package defpackage;

import android.content.DialogInterface;
/* compiled from: PG */
/* renamed from: adt  reason: default package */
/* loaded from: classes.dex */
final class adt implements DialogInterface.OnClickListener {
    final /* synthetic */ adu a;

    public adt(adu aduVar) {
        this.a = aduVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        adu aduVar = this.a;
        aduVar.ae = i;
        aduVar.onClick(dialogInterface, -1);
        dialogInterface.dismiss();
    }
}
