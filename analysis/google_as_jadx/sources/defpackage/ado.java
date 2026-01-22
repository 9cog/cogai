package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import androidx.preference.EditTextPreference;
/* compiled from: PG */
/* renamed from: ado  reason: default package */
/* loaded from: classes.dex */
public final class ado extends aeg {
    public EditText ae;
    public final Runnable af = new adn(this);
    public long ag = -1;
    private CharSequence ah;

    private final EditTextPreference aB() {
        return (EditTextPreference) aA();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.aeg
    public final void aw(View view) {
        super.aw(view);
        EditText editText = (EditText) view.findViewById(16908291);
        this.ae = editText;
        if (editText != null) {
            editText.requestFocus();
            this.ae.setText(this.ah);
            EditText editText2 = this.ae;
            editText2.setSelection(editText2.getText().length());
            aB();
            return;
        }
        throw new IllegalStateException("Dialog view must contain an EditText with id @android:id/edit");
    }

    @Override // defpackage.aeg
    public final void ax(boolean z) {
        if (z) {
            String editable = this.ae.getText().toString();
            EditTextPreference aB = aB();
            if (aB.P(editable)) {
                aB.j(editable);
            }
        }
    }

    @Override // defpackage.aeg
    protected final boolean ay() {
        return true;
    }

    public final void az() {
        this.ag = -1L;
    }

    @Override // defpackage.aeg, defpackage.w, defpackage.ac
    public final void g(Bundle bundle) {
        super.g(bundle);
        if (bundle == null) {
            this.ah = aB().f;
        } else {
            this.ah = bundle.getCharSequence("EditTextPreferenceDialogFragment.text");
        }
    }

    @Override // defpackage.aeg, defpackage.w, defpackage.ac
    public final void j(Bundle bundle) {
        super.j(bundle);
        bundle.putCharSequence("EditTextPreferenceDialogFragment.text", this.ah);
    }
}
