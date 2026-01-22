package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
/* compiled from: PG */
/* renamed from: kdr  reason: default package */
/* loaded from: classes.dex */
final class kdr implements TextWatcher {
    final /* synthetic */ kdt a;

    public kdr(kdt kdtVar) {
        this.a = kdtVar;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.a.a.a(charSequence.toString().trim());
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
