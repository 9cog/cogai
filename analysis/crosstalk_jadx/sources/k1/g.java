package k1;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.emoji2.text.e;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
final class g implements TextWatcher {

    /* renamed from: e  reason: collision with root package name */
    private final EditText f11080e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f11081f;

    /* renamed from: g  reason: collision with root package name */
    private e.AbstractC0049e f11082g;

    /* renamed from: h  reason: collision with root package name */
    private int f11083h = Integer.MAX_VALUE;

    /* renamed from: i  reason: collision with root package name */
    private int f11084i = 0;

    /* renamed from: j  reason: collision with root package name */
    private boolean f11085j = true;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a extends e.AbstractC0049e {

        /* renamed from: a  reason: collision with root package name */
        private final Reference<EditText> f11086a;

        a(EditText editText) {
            this.f11086a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.e.AbstractC0049e
        public void b() {
            super.b();
            g.b(this.f11086a.get(), 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(EditText editText, boolean z9) {
        this.f11080e = editText;
        this.f11081f = z9;
    }

    private e.AbstractC0049e a() {
        if (this.f11082g == null) {
            this.f11082g = new a(this.f11080e);
        }
        return this.f11082g;
    }

    static void b(EditText editText, int i10) {
        if (i10 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            androidx.emoji2.text.e.b().o(editableText);
            d.b(editableText, selectionStart, selectionEnd);
        }
    }

    private boolean d() {
        return (this.f11085j && (this.f11081f || androidx.emoji2.text.e.h())) ? false : true;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    public void c(boolean z9) {
        if (this.f11085j != z9) {
            if (this.f11082g != null) {
                androidx.emoji2.text.e.b().t(this.f11082g);
            }
            this.f11085j = z9;
            if (z9) {
                b(this.f11080e, androidx.emoji2.text.e.b().d());
            }
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        if (this.f11080e.isInEditMode() || d() || i11 > i12 || !(charSequence instanceof Spannable)) {
            return;
        }
        int d10 = androidx.emoji2.text.e.b().d();
        if (d10 != 0) {
            if (d10 == 1) {
                androidx.emoji2.text.e.b().r((Spannable) charSequence, i10, i10 + i12, this.f11083h, this.f11084i);
                return;
            } else if (d10 != 3) {
                return;
            }
        }
        androidx.emoji2.text.e.b().s(a());
    }
}
