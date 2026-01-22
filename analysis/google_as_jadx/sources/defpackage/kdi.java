package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.CheckBox;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: kdi  reason: default package */
/* loaded from: classes.dex */
public final class kdi implements TextWatcher {
    final /* synthetic */ int a;
    final /* synthetic */ CheckBox b;
    final /* synthetic */ kdl c;

    public kdi(kdl kdlVar, int i, CheckBox checkBox) {
        this.a = i;
        this.b = checkBox;
        this.c = kdlVar;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String trim = charSequence.toString().trim();
        if (!TextUtils.isEmpty(trim)) {
            kdl kdlVar = this.c;
            kdlVar.a[this.a] = true;
            this.b.setChecked(true);
            kdl kdlVar2 = this.c;
            kdlVar2.b = trim;
            kdlVar2.c.a(new icq(kdlVar2.b, kdlVar2.a));
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
