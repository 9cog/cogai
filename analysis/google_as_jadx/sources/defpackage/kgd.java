package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import com.google.android.as.R;
import com.google.android.material.card.MaterialCardView;
/* compiled from: PG */
/* renamed from: kgd  reason: default package */
/* loaded from: classes.dex */
public final class kgd extends w {
    private Integer ae;
    private mvt af;

    @Override // defpackage.ac
    public final View H(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2 = this.l;
        this.ae = Integer.valueOf(bundle2.getInt("DisplayLogoResId"));
        byte[] byteArray = bundle2.getByteArray("Completion");
        if (byteArray != null) {
            this.af = (mvt) kcu.c(mvt.b, byteArray);
        }
        ah C = C();
        View inflate = ((LayoutInflater) new ContextThemeWrapper(C, (int) R.style.SurveyTheme).getSystemService("layout_inflater")).inflate(R.layout.survey_thank_you_dialog, viewGroup, false);
        MaterialCardView materialCardView = (MaterialCardView) inflate.findViewById(R.id.survey_prompt_container);
        ViewGroup.LayoutParams layoutParams = materialCardView.getLayoutParams();
        layoutParams.width = kcl.a(materialCardView.getContext());
        materialCardView.setLayoutParams(layoutParams);
        if (!TextUtils.isEmpty(kcu.f(this.af.e))) {
            ImageButton imageButton = (ImageButton) inflate.findViewById(R.id.survey_close_button);
            imageButton.setVisibility(0);
            imageButton.setImageDrawable(kgj.p(C));
            imageButton.setOnClickListener(new View.OnClickListener() { // from class: kgb
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    kgd.this.dismissAllowingStateLoss();
                }
            });
        } else {
            ((ImageButton) inflate.findViewById(R.id.survey_close_button)).setVisibility(8);
            new Handler().postDelayed(new Runnable() { // from class: kgc
                @Override // java.lang.Runnable
                public final void run() {
                    kgd.this.dismissAllowingStateLoss();
                }
            }, 2400L);
        }
        return inflate;
    }

    @Override // defpackage.ac
    public final void W(View view, Bundle bundle) {
        kgg ax = kgg.ax(this.ae, this.af);
        d dVar = new d(E());
        dVar.u(R.id.survey_thank_you_fragment_container, ax);
        dVar.i();
    }
}
