package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import java.util.List;
/* compiled from: PG */
/* renamed from: kfd  reason: default package */
/* loaded from: classes.dex */
final class kfd implements TextWatcher {
    final /* synthetic */ List a;
    final /* synthetic */ int b;
    final /* synthetic */ kff c;

    public kfd(kff kffVar, List list, int i) {
        this.a = list;
        this.b = i;
        this.c = kffVar;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String trim = charSequence.toString().trim();
        if (!TextUtils.isEmpty(trim)) {
            this.c.a.a(new oa(4, trim, ((mvk) this.a.get(this.b)).d));
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
