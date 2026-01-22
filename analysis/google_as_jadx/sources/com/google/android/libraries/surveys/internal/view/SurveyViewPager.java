package com.google.android.libraries.surveys.internal.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.as.R;
import com.google.android.libraries.surveys.internal.view.SurveyViewPager;
import java.util.ArrayList;
/* compiled from: PG */
/* loaded from: classes.dex */
public class SurveyViewPager extends alw {
    public kfm g;

    public SurveyViewPager(Context context) {
        super(context);
        A();
    }

    private final void A() {
        final kfu kfuVar = new kfu(this);
        if (this.f == null) {
            this.f = new ArrayList();
        }
        this.f.add(kfuVar);
        post(new Runnable() { // from class: kft
            @Override // java.lang.Runnable
            public final void run() {
                ws.this.j();
            }
        });
    }

    @Override // defpackage.alw, android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        switch (keyCode) {
            case 19:
            case 20:
            case 21:
            case 22:
                return false;
            default:
                switch (keyCode) {
                    case 268:
                    case 269:
                    case 270:
                    case 271:
                        return false;
                    default:
                        return super.dispatchKeyEvent(keyEvent);
                }
        }
    }

    @Override // defpackage.alw, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.alw, android.view.View
    public final void onMeasure(int i, int i2) {
        kcz s;
        View view;
        boolean z;
        kgj kgjVar = kcr.c;
        Context context = kcr.b;
        kcr.d();
        View view2 = null;
        if (this.b == null || (s = s()) == null) {
            view = null;
        } else {
            view = s.P;
        }
        if (view == null) {
            super.onMeasure(i, i2);
            return;
        }
        kfm kfmVar = this.g;
        if (kfmVar != null) {
            view2 = kfmVar.b().findViewById(R.id.survey_controls_container);
        }
        View view3 = view2;
        kfm kfmVar2 = this.g;
        if (kfmVar2 != null && !kfmVar2.ay()) {
            z = false;
        } else {
            z = true;
        }
        super.onMeasure(i, kcl.b(this, view, i, i2, view.findViewById(R.id.survey_question_header_logo_text), view3, z));
    }

    @Override // defpackage.alw, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public final kcz s() {
        kfm kfmVar = this.g;
        if (kfmVar != null) {
            int i = this.c;
            for (ac acVar : kfmVar.bj().j()) {
                if (kfv.g(acVar) == i && (acVar instanceof kcz)) {
                    return (kcz) acVar;
                }
            }
            return null;
        }
        return null;
    }

    public final mwe t() {
        kcz s = s();
        if (s == null) {
            return null;
        }
        return s.e();
    }

    public final void u() {
        r(this.b.e() - 1);
        s().o();
    }

    public final void v(int i) {
        r(i);
        s().o();
    }

    public final void w(final String str) {
        kcz s = s();
        if (s != null) {
            s.aw(str);
        } else {
            post(new Runnable() { // from class: kfs
                @Override // java.lang.Runnable
                public final void run() {
                    SurveyViewPager.this.s().aw(str);
                }
            });
        }
    }

    public final boolean x() {
        if (this.c == 0) {
            return true;
        }
        return false;
    }

    public final boolean y() {
        int i;
        alk alkVar = this.b;
        if (alkVar == null) {
            Log.e("SurveyViewPager", "Error, survey view pager adapter is null!");
            return false;
        }
        kcr.c();
        if (s() != null) {
            kfv kfvVar = (kfv) alkVar;
            if (kfvVar.i(this.c) != null && (kfvVar.i(this.c).b & 1) != 0) {
                mws mwsVar = ((kfv) this.b).i(this.c).k;
                if (mwsVar == null) {
                    mwsVar = mws.a;
                }
                mvm mvmVar = mwsVar.d;
                if (mvmVar == null) {
                    mvmVar = mvm.a;
                }
                int C = dor.C(mvmVar.b);
                if (C == 0 || C != 5) {
                    return false;
                }
                return true;
            }
        }
        kgj kgjVar = kcr.c;
        Context context = kcr.b;
        kcr.d();
        kfv kfvVar2 = (kfv) alkVar;
        if (kfvVar2.f == kbd.CARD) {
            i = 2;
        } else {
            i = 1;
        }
        if (this.c != kfvVar2.e() - i) {
            return false;
        }
        return true;
    }

    public final boolean z() {
        kgj kgjVar = kcr.c;
        Context context = kcr.b;
        kcr.d();
        alk alkVar = this.b;
        if (alkVar == null) {
            Log.e("SurveyViewPager", "Error, survey view pager adapter is null!");
            return false;
        }
        if (((kfn) ((kfv) alkVar).d.get(this.c)).b != 5) {
            return false;
        }
        return true;
    }

    public SurveyViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A();
    }
}
