package defpackage;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: key  reason: default package */
/* loaded from: classes.dex */
public final class key extends kev {
    public int ae = -1;
    public int aj;
    private LinearLayout ak;
    private kbq al;
    public String d;

    @Override // defpackage.kev
    public final View ax() {
        mxd mxdVar;
        View inflate = LayoutInflater.from(u()).inflate(R.layout.survey_scrollable_answer_content_container, (ViewGroup) null);
        this.ak = (LinearLayout) inflate.findViewById(R.id.survey_answers_container);
        kff kffVar = new kff(u());
        kffVar.a = new kfe() { // from class: kex
            @Override // defpackage.kfe
            public final void a(oa oaVar) {
                key keyVar = key.this;
                kfm b = keyVar.b();
                if (b == null) {
                    Log.w("SurveyMultiChoiceFrag", "Activity was null, finishing or destroyed while attempting to navigate to the next page. Likely the user rotated the device before the Runnable executed.");
                    return;
                }
                keyVar.aj = oaVar.b;
                keyVar.d = (String) oaVar.c;
                keyVar.ae = oaVar.a;
                if (oaVar.b == 4) {
                    b.ax(true);
                } else {
                    b.p();
                }
            }
        };
        mwt mwtVar = this.a;
        if (mwtVar.c == 4) {
            mxdVar = (mxd) mwtVar.d;
        } else {
            mxdVar = mxd.a;
        }
        kffVar.a(mxdVar);
        this.ak.addView(kffVar);
        if (!b().az()) {
            inflate.setPadding(inflate.getPaddingLeft(), inflate.getPaddingTop(), inflate.getPaddingRight(), w().getDimensionPixelSize(R.dimen.survey_bottom_padding));
        }
        return inflate;
    }

    @Override // defpackage.kev
    public final String ay() {
        boolean isEmpty = this.a.g.isEmpty();
        mwt mwtVar = this.a;
        if (isEmpty) {
            return mwtVar.f;
        }
        return mwtVar.g;
    }

    @Override // defpackage.kcz
    public final mwe e() {
        mns createBuilder = mwe.a.createBuilder();
        if (this.al.c() && this.d != null) {
            this.al.a();
            mns createBuilder2 = mwc.a.createBuilder();
            int i = this.ae;
            if (!createBuilder2.b.isMutable()) {
                createBuilder2.o();
            }
            mnz mnzVar = createBuilder2.b;
            ((mwc) mnzVar).c = i;
            int i2 = this.aj;
            if (!mnzVar.isMutable()) {
                createBuilder2.o();
            }
            ((mwc) createBuilder2.b).b = a.H(i2);
            String str = this.d;
            if (!createBuilder2.b.isMutable()) {
                createBuilder2.o();
            }
            str.getClass();
            ((mwc) createBuilder2.b).d = str;
            mwc mwcVar = (mwc) createBuilder2.m();
            mns createBuilder3 = mwd.a.createBuilder();
            if (!createBuilder3.b.isMutable()) {
                createBuilder3.o();
            }
            mwd mwdVar = (mwd) createBuilder3.b;
            mwcVar.getClass();
            mwdVar.c = mwcVar;
            mwdVar.b |= 1;
            mwd mwdVar2 = (mwd) createBuilder3.m();
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar2 = createBuilder.b;
            mwe mweVar = (mwe) mnzVar2;
            mwdVar2.getClass();
            mweVar.c = mwdVar2;
            mweVar.b = 2;
            int i3 = this.a.e;
            if (!mnzVar2.isMutable()) {
                createBuilder.o();
            }
            ((mwe) createBuilder.b).d = i3;
        }
        return (mwe) createBuilder.m();
    }

    @Override // defpackage.kcz, defpackage.ac
    public final void g(Bundle bundle) {
        super.g(bundle);
        if (bundle != null) {
            this.d = bundle.getString("SelectedResponse", null);
            this.al = (kbq) bundle.getParcelable("QuestionMetrics");
        }
        if (this.al == null) {
            this.al = new kbq();
        }
    }

    @Override // defpackage.kev, defpackage.ac
    public final void j(Bundle bundle) {
        super.j(bundle);
        bundle.putString("SelectedResponse", this.d);
        bundle.putParcelable("QuestionMetrics", this.al);
    }

    @Override // defpackage.kcz
    public final void o() {
        if (this.ak != null) {
            int i = 0;
            while (i < this.ak.getChildCount()) {
                View childAt = this.ak.getChildAt(i);
                childAt.setAlpha(0.0f);
                i++;
                childAt.animate().alpha(1.0f).setDuration(150L).setStartDelay(i * 80);
            }
        }
    }

    @Override // defpackage.kev, defpackage.kcz
    public final void p() {
        EditText editText;
        super.p();
        this.al.b();
        kfm b = b();
        if (b != null) {
            LinearLayout linearLayout = this.ak;
            boolean z = false;
            if (linearLayout != null && (editText = (EditText) linearLayout.findViewById(R.id.survey_other_option)) != null && editText.hasFocus()) {
                z = true;
            }
            b.aw(z, this);
        }
    }
}
