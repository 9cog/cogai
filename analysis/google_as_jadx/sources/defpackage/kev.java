package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.as.R;
import com.google.android.libraries.surveys.internal.view.ScrollViewWithSizeCallback;
/* compiled from: PG */
/* renamed from: kev  reason: default package */
/* loaded from: classes.dex */
public abstract class kev extends kcz {
    public View af;
    public View ag;
    public View ah;
    public ScrollViewWithSizeCallback ai;
    private TextView d;
    private final keu ae = new keu(this);
    private boolean aj = false;

    @Override // defpackage.ac
    public final View H(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        CharSequence charSequence;
        View inflate = layoutInflater.inflate(R.layout.survey_question_with_scrollable_content, viewGroup, false);
        this.af = inflate.findViewById(R.id.survey_question_header_logo_text);
        this.d = (TextView) inflate.findViewById(R.id.survey_question_text);
        if (bundle != null) {
            charSequence = bundle.getCharSequence("QuestionTextFromHtml");
        } else {
            charSequence = null;
        }
        if (charSequence == null) {
            charSequence = vn.a(ay());
        }
        this.d.setText(charSequence);
        this.d.setContentDescription(charSequence.toString());
        this.ah = ax();
        ScrollViewWithSizeCallback scrollViewWithSizeCallback = (ScrollViewWithSizeCallback) inflate.findViewById(R.id.survey_question_scroll_view);
        this.ai = scrollViewWithSizeCallback;
        scrollViewWithSizeCallback.addView(this.ah);
        ScrollViewWithSizeCallback scrollViewWithSizeCallback2 = this.ai;
        keu keuVar = this.ae;
        scrollViewWithSizeCallback2.a = keuVar;
        if (!this.aj && scrollViewWithSizeCallback2 != null) {
            scrollViewWithSizeCallback2.getViewTreeObserver().addOnScrollChangedListener(keuVar);
            this.aj = true;
        }
        kcl.c((ImageView) inflate.findViewById(R.id.survey_prompt_banner_logo), this.c);
        kfm b = b();
        if (b != null) {
            this.ag = b.b().findViewById(R.id.survey_controls_container);
        }
        wt.h(inflate, null);
        return inflate;
    }

    public final boolean aA() {
        if (u() != null && this.d != null && this.af != null && this.ag != null && this.ah != null && this.ai != null) {
            return true;
        }
        return false;
    }

    @Override // defpackage.kcz
    public final void aw(String str) {
        kgj kgjVar = kcr.c;
        Context context = kcr.b;
        kcr.b();
        if (!aA()) {
            return;
        }
        Spanned a = vn.a(str);
        this.d.setText(a);
        this.d.setContentDescription(a.toString());
    }

    public abstract View ax();

    public abstract String ay();

    @Override // defpackage.ac
    public final void h() {
        ScrollViewWithSizeCallback scrollViewWithSizeCallback;
        if (this.aj && (scrollViewWithSizeCallback = this.ai) != null) {
            scrollViewWithSizeCallback.getViewTreeObserver().removeOnScrollChangedListener(this.ae);
            this.aj = false;
        }
        super.h();
    }

    @Override // defpackage.ac
    public void j(Bundle bundle) {
        TextView textView = this.d;
        if (textView != null) {
            bundle.putCharSequence("QuestionTextFromHtml", textView.getText());
        }
    }

    @Override // defpackage.kcz
    public void p() {
        View view;
        kgj kgjVar = kcr.c;
        Context context = kcr.b;
        kcr.b();
        if (aA() && kcu.k(u()) && (view = this.af) != null) {
            view.requestFocus();
            this.af.sendAccessibilityEvent(8);
        }
    }
}
