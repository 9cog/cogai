package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.TextView;
import androidx.preference.DialogPreference;
/* compiled from: PG */
/* renamed from: aeg  reason: default package */
/* loaded from: classes.dex */
public abstract class aeg extends w implements DialogInterface.OnClickListener {
    private DialogPreference ae;
    private CharSequence af;
    private CharSequence ag;
    private CharSequence ah;
    private CharSequence ai;
    private int aj;
    private BitmapDrawable ak;
    private int al;

    @Override // defpackage.w
    public Dialog a(Bundle bundle) {
        this.al = -2;
        ct ctVar = new ct(v());
        ctVar.i(this.af);
        ctVar.c(this.ak);
        ctVar.h(this.ag, this);
        ctVar.f(this.ah, this);
        v();
        int i = this.aj;
        View view = null;
        if (i != 0) {
            LayoutInflater layoutInflater = this.U;
            if (layoutInflater == null) {
                layoutInflater = G(null);
            }
            view = layoutInflater.inflate(i, (ViewGroup) null);
        }
        if (view != null) {
            aw(view);
            ctVar.k(view);
        } else {
            ctVar.d(this.ai);
        }
        aP(ctVar);
        cu b = ctVar.b();
        if (ay()) {
            b.getWindow().getDecorView().getWindowInsetsController().show(WindowInsets.Type.ime());
        }
        return b;
    }

    public final DialogPreference aA() {
        if (this.ae == null) {
            this.ae = (DialogPreference) ((adi) z()).a(x().getString("key"));
        }
        return this.ae;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void aw(View view) {
        int i;
        View findViewById = view.findViewById(16908299);
        if (findViewById != null) {
            CharSequence charSequence = this.ai;
            if (!TextUtils.isEmpty(charSequence)) {
                i = 0;
                if (findViewById instanceof TextView) {
                    ((TextView) findViewById).setText(charSequence);
                }
            } else {
                i = 8;
            }
            if (findViewById.getVisibility() != i) {
                findViewById.setVisibility(i);
            }
        }
    }

    public abstract void ax(boolean z);

    protected boolean ay() {
        return false;
    }

    @Override // defpackage.w, defpackage.ac
    public void g(Bundle bundle) {
        super.g(bundle);
        ac z = z();
        if (z instanceof adi) {
            adi adiVar = (adi) z;
            String string = x().getString("key");
            if (bundle == null) {
                DialogPreference dialogPreference = (DialogPreference) adiVar.a(string);
                this.ae = dialogPreference;
                this.af = dialogPreference.a;
                this.ag = dialogPreference.d;
                this.ah = dialogPreference.e;
                this.ai = dialogPreference.b;
                this.aj = dialogPreference.c();
                Drawable drawable = this.ae.c;
                if (drawable != null && !(drawable instanceof BitmapDrawable)) {
                    Bitmap createBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                    drawable.draw(canvas);
                    this.ak = new BitmapDrawable(w(), createBitmap);
                    return;
                }
                this.ak = (BitmapDrawable) drawable;
                return;
            }
            this.af = bundle.getCharSequence("PreferenceDialogFragment.title");
            this.ag = bundle.getCharSequence("PreferenceDialogFragment.positiveText");
            this.ah = bundle.getCharSequence("PreferenceDialogFragment.negativeText");
            this.ai = bundle.getCharSequence("PreferenceDialogFragment.message");
            this.aj = bundle.getInt("PreferenceDialogFragment.layout", 0);
            Bitmap bitmap = (Bitmap) bundle.getParcelable("PreferenceDialogFragment.icon");
            if (bitmap != null) {
                this.ak = new BitmapDrawable(w(), bitmap);
                return;
            }
            return;
        }
        throw new IllegalStateException("Target fragment must implement TargetFragment interface");
    }

    @Override // defpackage.w, defpackage.ac
    public void j(Bundle bundle) {
        super.j(bundle);
        bundle.putCharSequence("PreferenceDialogFragment.title", this.af);
        bundle.putCharSequence("PreferenceDialogFragment.positiveText", this.ag);
        bundle.putCharSequence("PreferenceDialogFragment.negativeText", this.ah);
        bundle.putCharSequence("PreferenceDialogFragment.message", this.ai);
        bundle.putInt("PreferenceDialogFragment.layout", this.aj);
        BitmapDrawable bitmapDrawable = this.ak;
        if (bitmapDrawable != null) {
            bundle.putParcelable("PreferenceDialogFragment.icon", bitmapDrawable.getBitmap());
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.al = i;
    }

    @Override // defpackage.w, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        boolean z;
        super.onDismiss(dialogInterface);
        if (this.al == -1) {
            z = true;
        } else {
            z = false;
        }
        ax(z);
    }

    protected void aP(ct ctVar) {
    }
}
