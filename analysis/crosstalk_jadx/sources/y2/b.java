package y2;

import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
/* loaded from: classes.dex */
public class b extends DialogFragment {

    /* renamed from: e  reason: collision with root package name */
    private Dialog f16440e;

    /* renamed from: f  reason: collision with root package name */
    private DialogInterface.OnCancelListener f16441f;

    /* renamed from: g  reason: collision with root package name */
    private Dialog f16442g;

    public static b a(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        b bVar = new b();
        Dialog dialog2 = (Dialog) b3.r.l(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        bVar.f16440e = dialog2;
        if (onCancelListener != null) {
            bVar.f16441f = onCancelListener;
        }
        return bVar;
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f16441f;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.f16440e;
        if (dialog == null) {
            setShowsDialog(false);
            if (this.f16442g == null) {
                this.f16442g = new AlertDialog.Builder((Context) b3.r.k(getActivity())).create();
            }
            return this.f16442g;
        }
        return dialog;
    }

    @Override // android.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        super.show(fragmentManager, str);
    }
}
