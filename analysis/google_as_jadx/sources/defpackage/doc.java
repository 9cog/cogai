package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
/* compiled from: PG */
/* renamed from: doc  reason: default package */
/* loaded from: classes.dex */
final class doc implements TextWatcher {
    final /* synthetic */ dod a;

    public doc(dod dodVar) {
        this.a = dodVar;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ((lpe) ((lpe) dod.a.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/typingimpl/TypingSectionAttacherImpl$4", "onTextChanged", 459, "TypingSectionAttacherImpl.java")).K("onTextChanged start %s, count %s, before %s", Integer.valueOf(i), Integer.valueOf(i3), Integer.valueOf(i2));
        if (i3 == 1) {
            this.a.g.o(1);
        } else if (i3 > 1) {
            this.a.g.o(2);
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
