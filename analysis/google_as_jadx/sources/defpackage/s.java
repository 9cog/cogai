package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: s  reason: default package */
/* loaded from: classes.dex */
public final class s implements DialogInterface.OnCancelListener {
    final /* synthetic */ w a;

    public s(w wVar) {
        this.a = wVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        w wVar = this.a;
        Dialog dialog = wVar.c;
        if (dialog != null) {
            wVar.onCancel(dialog);
        }
    }
}
