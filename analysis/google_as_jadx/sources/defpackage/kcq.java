package defpackage;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
/* compiled from: PG */
/* renamed from: kcq  reason: default package */
/* loaded from: classes.dex */
public final class kcq extends vu {
    final /* synthetic */ EditText a;
    final /* synthetic */ TextView b;

    public kcq(EditText editText, TextView textView) {
        this.a = editText;
        this.b = textView;
    }

    @Override // defpackage.vu
    public final void c(View view, xq xqVar) {
        String str;
        String str2;
        super.c(view, xqVar);
        String str3 = "";
        if (this.a.getText() == null) {
            str = "";
        } else {
            str = this.a.getText().toString();
        }
        EditText editText = this.a;
        TextView textView = this.b;
        if (editText.getHint() == null) {
            str2 = "";
        } else {
            str2 = editText.getHint().toString();
        }
        if (textView.getText() != null) {
            str3 = textView.getText().toString();
        }
        CharSequence ap = a.ap(str3, str2, " ");
        xqVar.a.setHintText(ap);
        xqVar.a.setShowingHintText(str.isEmpty());
        if (str.isEmpty()) {
            xqVar.u(ap);
        } else {
            xqVar.u(str);
        }
    }
}
