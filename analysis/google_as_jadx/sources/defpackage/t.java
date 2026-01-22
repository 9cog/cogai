package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: t  reason: default package */
/* loaded from: classes.dex */
public final class t implements DialogInterface.OnDismissListener {
    final /* synthetic */ w a;

    public t(w wVar) {
        this.a = wVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        w wVar = this.a;
        Dialog dialog = wVar.c;
        if (dialog != null) {
            wVar.onDismiss(dialog);
        }
    }
}
