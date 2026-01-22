package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.Spanned;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: kek  reason: default package */
/* loaded from: classes.dex */
public final class kek extends kcz {
    public int ae;
    public kbq af;
    private TextView ag;
    public String d;

    @Override // defpackage.ac
    public final View H(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Integer num;
        mwv mwvVar;
        String str;
        View inflate = layoutInflater.inflate(R.layout.survey_question_rating_fragment, viewGroup, false);
        Bundle bundle2 = this.l;
        CharSequence charSequence = null;
        if (bundle2.containsKey("DisplayLogoResId")) {
            num = Integer.valueOf(bundle2.getInt("DisplayLogoResId", 0));
        } else {
            num = null;
        }
        kcl.c((ImageView) inflate.findViewById(R.id.survey_prompt_banner_logo), num);
        if (bundle != null) {
            charSequence = bundle.getCharSequence("QuestionTextFromHtml");
        }
        if (charSequence == null) {
            if (this.a.g.isEmpty()) {
                str = this.a.f;
            } else {
                str = this.a.g;
            }
            charSequence = vn.a(str);
        }
        TextView textView = (TextView) inflate.findViewById(R.id.survey_question_text);
        this.ag = textView;
        textView.setText(charSequence);
        this.ag.setContentDescription(charSequence.toString());
        ket ketVar = new ket(u());
        mwt mwtVar = this.a;
        if (mwtVar.c == 6) {
            mwvVar = (mwv) mwtVar.d;
        } else {
            mwvVar = mwv.a;
        }
        ketVar.d(mwvVar);
        ketVar.a = new kes() { // from class: kej
            @Override // defpackage.kes
            public final void a(int i) {
                kek kekVar = kek.this;
                kekVar.d = Integer.toString(i);
                kekVar.ae = i;
                kekVar.af.a();
                int J = mic.J(kekVar.a.i);
                if (J == 0) {
                    J = 1;
                }
                kfm b = kekVar.b();
                if (b == null) {
                    Log.w("SurveyRatingFragment", "Activity was null, finishing or destroyed while attempting to navigate to the next page. Likely the user rotated the device before the Runnable executed.");
                } else if (J == 5) {
                    b.p();
                } else {
                    b.aw(kekVar.ax(), kekVar);
                }
            }
        };
        ((ViewGroup) inflate.findViewById(R.id.survey_rating_container)).addView(ketVar);
        return inflate;
    }

    @Override // defpackage.kcz
    public final void aw(String str) {
        kgj kgjVar = kcr.c;
        Context context = kcr.b;
        kcr.b();
        if (u() != null && this.ag != null) {
            Spanned a = vn.a(str);
            this.ag.setText(a);
            this.ag.setContentDescription(a.toString());
        }
    }

    public final boolean ax() {
        if (this.d != null) {
            return true;
        }
        return false;
    }

    @Override // defpackage.kcz
    public final mwe e() {
        mns createBuilder = mwe.a.createBuilder();
        if (this.af.c() && this.d != null) {
            mns createBuilder2 = mwc.a.createBuilder();
            int i = this.ae;
            if (!createBuilder2.b.isMutable()) {
                createBuilder2.o();
            }
            mnz mnzVar = createBuilder2.b;
            ((mwc) mnzVar).c = i;
            if (!mnzVar.isMutable()) {
                createBuilder2.o();
            }
            ((mwc) createBuilder2.b).b = a.H(3);
            String str = this.d;
            if (!createBuilder2.b.isMutable()) {
                createBuilder2.o();
            }
            str.getClass();
            ((mwc) createBuilder2.b).d = str;
            mwc mwcVar = (mwc) createBuilder2.m();
            mns createBuilder3 = mwb.a.createBuilder();
            if (!createBuilder3.b.isMutable()) {
                createBuilder3.o();
            }
            mwb mwbVar = (mwb) createBuilder3.b;
            mwcVar.getClass();
            mwbVar.c = mwcVar;
            mwbVar.b |= 1;
            mwb mwbVar2 = (mwb) createBuilder3.m();
            int i2 = this.a.e;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar2 = createBuilder.b;
            ((mwe) mnzVar2).d = i2;
            if (!mnzVar2.isMutable()) {
                createBuilder.o();
            }
            mwe mweVar = (mwe) createBuilder.b;
            mwbVar2.getClass();
            mweVar.c = mwbVar2;
            mweVar.b = 4;
            long j = kcu.a;
        }
        return (mwe) createBuilder.m();
    }

    @Override // defpackage.kcz, defpackage.ac
    public final void g(Bundle bundle) {
        super.g(bundle);
        if (bundle != null) {
            this.d = bundle.getString("SelectedResponse", null);
            this.af = (kbq) bundle.getParcelable("QuestionMetrics");
        }
        if (this.af == null) {
            this.af = new kbq();
        }
    }

    @Override // defpackage.ac
    public final void j(Bundle bundle) {
        bundle.putString("SelectedResponse", this.d);
        bundle.putParcelable("QuestionMetrics", this.af);
        TextView textView = this.ag;
        if (textView != null) {
            bundle.putCharSequence("QuestionTextFromHtml", textView.getText());
        }
    }

    @Override // defpackage.kcz
    public final void p() {
        TextView textView;
        this.af.b();
        if (b() != null) {
            b().aA();
        }
        b().aw(ax(), this);
        if (kcu.k(u()) && (textView = this.ag) != null) {
            textView.requestFocus();
            this.ag.sendAccessibilityEvent(8);
        }
    }
}
