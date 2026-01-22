package defpackage;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: kdq  reason: default package */
/* loaded from: classes.dex */
public final class kdq extends kev {
    private kbq ae;
    public String d;

    private final kdt az(String str) {
        mwm mwmVar;
        kdt kdtVar = new kdt(u());
        ((EditText) kdtVar.findViewById(R.id.survey_open_text)).setText(str);
        mwt mwtVar = this.a;
        if (mwtVar.c == 7) {
            mwmVar = (mwm) mwtVar.d;
        } else {
            mwmVar = mwm.a;
        }
        kdtVar.a(mwmVar);
        kdtVar.a = new kds() { // from class: kdp
            @Override // defpackage.kds
            public final void a(String str2) {
                kdq.this.d = str2;
            }
        };
        return kdtVar;
    }

    @Override // defpackage.ac
    public final void P(Bundle bundle) {
        super.P(bundle);
        kfm b = b();
        if (b != null) {
            b.aw(true, this);
        }
    }

    @Override // defpackage.kev
    public final View ax() {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(u()).inflate(R.layout.survey_scrollable_answer_content_container, (ViewGroup) null).findViewById(R.id.survey_answers_container);
        linearLayout.addView(az(""));
        return linearLayout;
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
        if (this.ae.c()) {
            this.ae.a();
            String ax = hgz.ax(this.d);
            mns createBuilder2 = mwa.a.createBuilder();
            if (!createBuilder2.b.isMutable()) {
                createBuilder2.o();
            }
            ((mwa) createBuilder2.b).b = ax;
            mwa mwaVar = (mwa) createBuilder2.m();
            int i = this.a.e;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar = createBuilder.b;
            ((mwe) mnzVar).d = i;
            if (!mnzVar.isMutable()) {
                createBuilder.o();
            }
            mwe mweVar = (mwe) createBuilder.b;
            mwaVar.getClass();
            mweVar.c = mwaVar;
            mweVar.b = 5;
        }
        return (mwe) createBuilder.m();
    }

    @Override // defpackage.kcz, defpackage.ac
    public final void g(Bundle bundle) {
        super.g(bundle);
        if (bundle == null) {
            this.ae = new kbq();
        } else {
            this.ae = (kbq) bundle.getParcelable("QuestionMetrics");
        }
    }

    @Override // defpackage.kev, defpackage.ac
    public final void j(Bundle bundle) {
        super.j(bundle);
        bundle.putParcelable("QuestionMetrics", this.ae);
    }

    @Override // defpackage.ac, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        View view;
        super.onConfigurationChanged(configuration);
        kgj kgjVar = kcr.c;
        if (configuration.orientation == 2 && (view = this.P) != null) {
            EditText editText = (EditText) view.findViewById(R.id.survey_open_text);
            LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.survey_answers_container);
            if (linearLayout != null && editText != null) {
                linearLayout.removeAllViews();
                linearLayout.addView(az(editText.getText().toString()));
            }
        }
    }

    @Override // defpackage.kev, defpackage.kcz
    public final void p() {
        super.p();
        this.ae.b();
        kfm b = b();
        if (b != null) {
            b.aw(true, this);
        }
    }
}
