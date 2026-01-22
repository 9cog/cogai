package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: kdd  reason: default package */
/* loaded from: classes.dex */
public final class kdd extends kev {
    public icq ae;
    private boolean[] aj;
    private ViewGroup ak;
    public kbq d;

    @Override // defpackage.ac
    public final void P(Bundle bundle) {
        super.P(bundle);
        b().aw(az(), this);
    }

    @Override // defpackage.kev
    public final View ax() {
        mwl mwlVar;
        this.ak = (LinearLayout) LayoutInflater.from(u()).inflate(R.layout.survey_scrollable_answer_content_container, (ViewGroup) null).findViewById(R.id.survey_answers_container);
        kdl kdlVar = new kdl(u());
        kdlVar.c = new kdk() { // from class: kdc
            @Override // defpackage.kdk
            public final void a(icq icqVar) {
                kdd kddVar = kdd.this;
                kfm b = kddVar.b();
                if (b == null) {
                    Log.w("SurveyMultiSelectFrag", "Activity was null, finishing or destroyed while attempting to navigate to the next page. Likely the user rotated the device before the Runnable executed.");
                } else if (!icqVar.d()) {
                    b.ax(false);
                } else {
                    kddVar.ae = icqVar;
                    kddVar.d.a();
                    b.aw(kddVar.az(), kddVar);
                }
            }
        };
        mwt mwtVar = this.a;
        if (mwtVar.c == 5) {
            mwlVar = (mwl) mwtVar.d;
        } else {
            mwlVar = mwl.a;
        }
        kdlVar.a(mwlVar, this.aj);
        this.ak.addView(kdlVar);
        return this.ak;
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

    public final boolean az() {
        icq icqVar = this.ae;
        if (icqVar == null) {
            return false;
        }
        return icqVar.d();
    }

    /* JADX WARN: Type inference failed for: r7v15, types: [java.lang.CharSequence, java.lang.Object] */
    @Override // defpackage.kcz
    public final mwe e() {
        mwl mwlVar;
        mns createBuilder = mwe.a.createBuilder();
        if (this.d.c()) {
            mns createBuilder2 = mvz.a.createBuilder();
            mwt mwtVar = this.a;
            if (mwtVar.c == 5) {
                mwlVar = (mwl) mwtVar.d;
            } else {
                mwlVar = mwl.a;
            }
            mvl mvlVar = mwlVar.c;
            if (mvlVar == null) {
                mvlVar = mvl.a;
            }
            moo mooVar = mvlVar.b;
            int i = 0;
            while (true) {
                boolean[] zArr = (boolean[]) this.ae.b;
                if (i >= zArr.length) {
                    break;
                }
                if (zArr[i]) {
                    Object obj = ((mvk) mooVar.get(i)).e;
                    int C = dor.C(((mvk) mooVar.get(i)).c);
                    int i2 = 4;
                    if (C != 0 && C == 4 && !TextUtils.isEmpty(this.ae.a)) {
                        obj = this.ae.a;
                    }
                    mns createBuilder3 = mwc.a.createBuilder();
                    int i3 = ((mvk) mooVar.get(i)).d;
                    if (!createBuilder3.b.isMutable()) {
                        createBuilder3.o();
                    }
                    mnz mnzVar = createBuilder3.b;
                    ((mwc) mnzVar).c = i3;
                    if (!mnzVar.isMutable()) {
                        createBuilder3.o();
                    }
                    obj.getClass();
                    ((mwc) createBuilder3.b).d = (String) obj;
                    int C2 = dor.C(((mvk) mooVar.get(i)).c);
                    if (C2 == 0) {
                        C2 = 1;
                    }
                    int i4 = C2 - 2;
                    if (i4 != 1) {
                        if (i4 != 2) {
                            if (i4 != 3) {
                                i2 = 2;
                            } else {
                                i2 = 5;
                            }
                        }
                    } else {
                        i2 = 3;
                    }
                    if (!createBuilder3.b.isMutable()) {
                        createBuilder3.o();
                    }
                    ((mwc) createBuilder3.b).b = a.H(i2);
                    createBuilder2.ae((mwc) createBuilder3.m());
                    this.d.a();
                }
                int i5 = this.a.e;
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                ((mwe) createBuilder.b).d = i5;
                mvz mvzVar = (mvz) createBuilder2.m();
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                mwe mweVar = (mwe) createBuilder.b;
                mvzVar.getClass();
                mweVar.c = mvzVar;
                mweVar.b = 3;
                i++;
            }
        }
        return (mwe) createBuilder.m();
    }

    @Override // defpackage.kcz, defpackage.ac
    public final void g(Bundle bundle) {
        mwl mwlVar;
        mwl mwlVar2;
        mwl mwlVar3;
        super.g(bundle);
        if (bundle != null) {
            this.d = (kbq) bundle.getParcelable("QuestionMetrics");
            this.aj = bundle.getBooleanArray("ResponsesAsArray");
        }
        if (this.d == null) {
            this.d = new kbq();
        }
        boolean[] zArr = this.aj;
        if (zArr == null) {
            mwt mwtVar = this.a;
            if (mwtVar.c == 5) {
                mwlVar3 = (mwl) mwtVar.d;
            } else {
                mwlVar3 = mwl.a;
            }
            mvl mvlVar = mwlVar3.c;
            if (mvlVar == null) {
                mvlVar = mvl.a;
            }
            this.aj = new boolean[mvlVar.b.size()];
            return;
        }
        mwt mwtVar2 = this.a;
        if (mwtVar2.c == 5) {
            mwlVar = (mwl) mwtVar2.d;
        } else {
            mwlVar = mwl.a;
        }
        mvl mvlVar2 = mwlVar.c;
        if (mvlVar2 == null) {
            mvlVar2 = mvl.a;
        }
        if (zArr.length != mvlVar2.b.size()) {
            int length = this.aj.length;
            Log.e("SurveyMultiSelectFrag", "Saved instance state responses had incorrect length: " + length);
            mwt mwtVar3 = this.a;
            if (mwtVar3.c == 5) {
                mwlVar2 = (mwl) mwtVar3.d;
            } else {
                mwlVar2 = mwl.a;
            }
            mvl mvlVar3 = mwlVar2.c;
            if (mvlVar3 == null) {
                mvlVar3 = mvl.a;
            }
            this.aj = new boolean[mvlVar3.b.size()];
        }
    }

    @Override // defpackage.kev, defpackage.ac
    public final void j(Bundle bundle) {
        super.j(bundle);
        bundle.putParcelable("QuestionMetrics", this.d);
        bundle.putBooleanArray("ResponsesAsArray", this.aj);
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
        super.p();
        this.d.b();
        kfm b = b();
        if (b != null) {
            b.aw(az(), this);
        }
    }
}
