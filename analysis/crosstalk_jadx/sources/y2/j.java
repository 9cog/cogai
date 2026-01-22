package y2;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.f0;
/* loaded from: classes.dex */
public class j extends androidx.fragment.app.m {

    /* renamed from: x0  reason: collision with root package name */
    private Dialog f16458x0;

    /* renamed from: y0  reason: collision with root package name */
    private DialogInterface.OnCancelListener f16459y0;

    /* renamed from: z0  reason: collision with root package name */
    private Dialog f16460z0;

    public static j r2(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        j jVar = new j();
        Dialog dialog2 = (Dialog) b3.r.l(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        jVar.f16458x0 = dialog2;
        if (onCancelListener != null) {
            jVar.f16459y0 = onCancelListener;
        }
        return jVar;
    }

    @Override // androidx.fragment.app.m
    public Dialog j2(Bundle bundle) {
        Dialog dialog = this.f16458x0;
        if (dialog == null) {
            o2(false);
            if (this.f16460z0 == null) {
                this.f16460z0 = new AlertDialog.Builder((Context) b3.r.k(getContext())).create();
            }
            return this.f16460z0;
        }
        return dialog;
    }

    @Override // androidx.fragment.app.m, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f16459y0;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.m
    public void q2(f0 f0Var, String str) {
        super.q2(f0Var, str);
    }
}
