package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: kgg  reason: default package */
/* loaded from: classes.dex */
public final class kgg extends kcz {
    private LinearLayout d;

    public static kgg ax(Integer num, mvt mvtVar) {
        kgg kggVar = new kgg();
        Bundle bundle = new Bundle();
        if (num != null) {
            bundle.putInt("DisplayLogoResId", num.intValue());
        }
        bundle.putByteArray("Completion", mvtVar.toByteArray());
        kggVar.aa(bundle);
        return kggVar;
    }

    @Override // defpackage.ac
    public final View H(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.d = (LinearLayout) layoutInflater.inflate(R.layout.survey_thank_you_fragment, viewGroup, false);
        int i = this.l.getInt("DisplayLogoResId", 0);
        kcl.c((ImageView) this.d.findViewById(R.id.survey_prompt_banner_logo), Integer.valueOf(i));
        TextView textView = (TextView) this.d.findViewById(R.id.survey_question_text);
        Spanned a = vn.a(this.b.c);
        textView.setText(a);
        textView.setContentDescription(a.toString());
        textView.announceForAccessibility(textView.getContentDescription());
        String f = kcu.f(this.b.e);
        if (!TextUtils.isEmpty(f)) {
            TextView textView2 = (TextView) this.d.findViewById(R.id.survey_follow_up_url);
            kgj kgjVar = kcr.c;
            v();
            if (i == 0 && (textView2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                ((ViewGroup.MarginLayoutParams) textView2.getLayoutParams()).setMarginStart(w().getDimensionPixelOffset(R.dimen.survey_thank_you_url_start_margin_state_no_icon));
            }
            String str = this.b.d;
            if (TextUtils.isEmpty(str)) {
                str = w().getString(R.string.survey_thank_you_followup_message);
            }
            textView2.setContentDescription(str);
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(new kgf(this, f), 0, str.length(), 0);
            textView2.setMovementMethod(LinkMovementMethod.getInstance());
            textView2.setText(spannableString);
            if (kcu.k(u())) {
                textView2.setClickable(false);
                textView2.setLongClickable(false);
            }
            textView2.setOnTouchListener(new View.OnTouchListener() { // from class: kge
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    if (motionEvent.getAction() == 0) {
                        view.setPressed(true);
                    } else if (motionEvent.getAction() == 1) {
                        view.performClick();
                        view.setPressed(false);
                    }
                    return false;
                }
            });
            textView2.setVisibility(0);
        }
        return this.d;
    }

    @Override // defpackage.kcz
    public final mwe e() {
        return null;
    }

    @Override // defpackage.kcz
    public final void o() {
        if (this.d != null) {
            int i = 0;
            while (i < this.d.getChildCount()) {
                View childAt = this.d.getChildAt(i);
                childAt.setAlpha(0.0f);
                i++;
                childAt.animate().alpha(1.0f).setDuration(150L).setStartDelay(i * 80);
            }
        }
    }

    @Override // defpackage.kcz
    public final void p() {
        b().aA();
        b().aw(true, this);
        if (TextUtils.isEmpty(kcu.f(this.b.e)) && b() != null) {
            kgj kgjVar = kcr.c;
            Context context = kcr.b;
            kcr.b();
            b().o();
            b().e();
        }
    }

    @Override // defpackage.kcz
    public final void aw(String str) {
    }
}
