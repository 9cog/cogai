package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import com.google.android.as.R;
import com.google.android.libraries.surveys.internal.view.SurveyViewPager;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: PG */
/* renamed from: kfl  reason: default package */
/* loaded from: classes.dex */
public final class kfl {
    public static lgy a;
    public mwn b;
    public mxc c;
    public SurveyViewPager d;
    public kbo e;
    public ScrollView g;
    public MaterialCardView h;
    public LinearLayout i;
    public boolean j;
    public boolean k;
    public int l;
    public boolean m;
    public boolean n;
    public boolean o;
    public Integer r;
    public boolean s;
    public kbd t;
    public final Activity u;
    public final kfm v;
    public final bd w;
    public nzn x;
    public Bundle f = new Bundle();
    public final Handler p = new Handler();
    public final Runnable q = new Runnable() { // from class: kfi
        @Override // java.lang.Runnable
        public final void run() {
            kfl kflVar = kfl.this;
            kflVar.j = true;
            kflVar.u.finish();
        }
    };

    public kfl(Activity activity, bd bdVar, kfm kfmVar) {
        this.u = activity;
        this.w = bdVar;
        this.v = kfmVar;
    }

    private final int o() {
        SurveyViewPager surveyViewPager = this.d;
        if (surveyViewPager != null) {
            int i = surveyViewPager.c;
            kcr.c();
            return i + this.l;
        }
        return 0;
    }

    private final void p() {
        if (!this.d.y() && kgj.c(o(), this.b, this.e)) {
            r(this.d.c + 1);
        } else {
            s();
        }
    }

    private final void q(ViewGroup viewGroup, boolean z) {
        viewGroup.setEnabled(z);
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof ViewGroup) {
                q((ViewGroup) childAt, z);
            } else if (childAt.getId() == R.id.survey_next && z) {
                a(R.id.survey_next).setEnabled(this.k);
            } else {
                childAt.setEnabled(z);
            }
        }
    }

    private final void r(int i) {
        kgj kgjVar = kcr.c;
        Context context = kcr.b;
        kcr.b();
        i(l());
        g();
        m(5);
        this.d.v(i);
        k();
        j();
        this.d.s().P.sendAccessibilityEvent(32);
        long j = kcu.a;
    }

    private final void s() {
        long j = kcu.a;
        m(5);
        this.j = true;
        h(false);
        this.u.setResult(-1, new Intent());
        kgj kgjVar = kcr.c;
        Context context = kcr.b;
        kcr.d();
        if (this.t == kbd.CARD) {
            this.d.u();
            return;
        }
        this.h.setVisibility(8);
        kbd kbdVar = this.t;
        if (kbdVar == kbd.TOAST) {
            View findViewById = this.u.getWindow().findViewById(16908290);
            mvt mvtVar = this.b.d;
            if (mvtVar == null) {
                mvtVar = mvt.b;
            }
            kop.k(findViewById, mvtVar.c).f();
            d();
        } else if (kbdVar == kbd.SILENT) {
            this.u.finish();
        }
    }

    public final View a(int i) {
        return this.u.findViewById(i);
    }

    public final kbm b() {
        String stringExtra = this.u.getIntent().getStringExtra("TriggerId");
        mxc mxcVar = this.c;
        if (mxcVar != null && stringExtra != null) {
            nqj nqjVar = new nqj();
            nqjVar.e(mxcVar.b);
            nqjVar.g(stringExtra);
            nqjVar.f(kbt.POPUP);
            return nqjVar.d();
        }
        long j = kcu.a;
        return null;
    }

    public final mwe c() {
        return this.e.a;
    }

    public final void d() {
        this.u.setResult(-1, new Intent());
        this.p.postDelayed(this.q, 2400L);
    }

    public final void e() {
        mxd mxdVar;
        mxd mxdVar2;
        mwd mwdVar;
        mwb mwbVar;
        mwd mwdVar2;
        mvz mvzVar;
        mwb mwbVar2;
        SurveyViewPager surveyViewPager = this.d;
        if (surveyViewPager != null && surveyViewPager.x()) {
            mwj mwjVar = this.b.c;
            if (mwjVar == null) {
                mwjVar = mwj.a;
            }
            if (!mwjVar.b) {
                m(3);
            }
        }
        kcu.h(this.i);
        n();
        kbm b = b();
        int i = 1;
        if (b != null) {
            int J = mic.J(((mwt) this.b.g.get(o())).i);
            if (J == 0) {
                J = 1;
            }
            int i2 = J - 2;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            pac.Q(hfc.e, b);
                        }
                    } else {
                        mwe t = this.d.t();
                        if (t.b == 4) {
                            mwbVar2 = (mwb) t.c;
                        } else {
                            mwbVar2 = mwb.a;
                        }
                        mwc mwcVar = mwbVar2.c;
                        if (mwcVar == null) {
                            mwcVar = mwc.a;
                        }
                        int i3 = mwcVar.c;
                        pac.Q(hfc.e, b);
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    mwe t2 = this.d.t();
                    if (t2.b == 3) {
                        mvzVar = (mvz) t2.c;
                    } else {
                        mvzVar = mvz.a;
                    }
                    for (mwc mwcVar2 : mvzVar.b) {
                        arrayList.add(Integer.valueOf(mwcVar2.c - 1));
                    }
                    pac pacVar = hfc.e;
                    lgq.j(arrayList);
                    pac.Q(pacVar, b);
                }
            } else {
                mwe t3 = this.d.t();
                if (t3.b == 2) {
                    mwdVar2 = (mwd) t3.c;
                } else {
                    mwdVar2 = mwd.a;
                }
                mwc mwcVar3 = mwdVar2.c;
                if (mwcVar3 == null) {
                    mwcVar3 = mwc.a;
                }
                int i4 = mwcVar3.c;
                pac.Q(hfc.e, b);
            }
        }
        kgj kgjVar = kcr.c;
        Context context = kcr.b;
        kcr.b();
        mwe t4 = this.d.t();
        if (t4 != null) {
            this.e.a = t4;
        }
        kcr.c();
        SurveyViewPager surveyViewPager2 = this.d;
        if (surveyViewPager2 == null) {
            p();
            return;
        }
        mwt mwtVar = surveyViewPager2.s().a;
        mws mwsVar = mwtVar.k;
        if (mwsVar == null) {
            mwsVar = mws.a;
        }
        if ((mwsVar.b & 1) != 0) {
            mws mwsVar2 = mwtVar.k;
            if (mwsVar2 == null) {
                mwsVar2 = mws.a;
            }
            mvm mvmVar = mwsVar2.d;
            if (mvmVar == null) {
                mvmVar = mvm.a;
            }
            int C = dor.C(mvmVar.b);
            if (C != 0 && C == 5) {
                s();
                return;
            }
        }
        kgj kgjVar2 = kcr.c;
        Context context2 = kcr.b;
        kcr.d();
        int J2 = mic.J(mwtVar.i);
        int i5 = 0;
        if (J2 != 0 && J2 == 5) {
            mwe t5 = this.d.t();
            if (t5.b == 4) {
                mwbVar = (mwb) t5.c;
            } else {
                mwbVar = mwb.a;
            }
            mwc mwcVar4 = mwbVar.c;
            if (mwcVar4 == null) {
                mwcVar4 = mwc.a;
            }
            int b2 = new nze(null).b(a, this.b.g.size(), mwcVar4.c, mwtVar);
            if (b2 == -1) {
                p();
                return;
            } else if (b2 - 1 != this.b.g.size()) {
                alk alkVar = this.d.b;
                if (alkVar != null) {
                    i5 = ((kfv) alkVar).h(b2);
                }
                r(i5);
                return;
            } else {
                s();
                return;
            }
        }
        kgj kgjVar3 = kcr.c;
        Context context3 = kcr.b;
        kcr.d();
        int J3 = mic.J(mwtVar.i);
        if (J3 != 0 && J3 == 3) {
            mvk mvkVar = mvk.a;
            if (mwtVar.c == 4) {
                mxdVar = (mxd) mwtVar.d;
            } else {
                mxdVar = mxd.a;
            }
            mvl mvlVar = mxdVar.c;
            if (mvlVar == null) {
                mvlVar = mvl.a;
            }
            Iterator it = mvlVar.b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                mvk mvkVar2 = (mvk) it.next();
                int i6 = mvkVar2.d;
                mwe t6 = this.d.t();
                if (t6.b == 2) {
                    mwdVar = (mwd) t6.c;
                } else {
                    mwdVar = mwd.a;
                }
                mwc mwcVar5 = mwdVar.c;
                if (mwcVar5 == null) {
                    mwcVar5 = mwc.a;
                }
                if (i6 == mwcVar5.c) {
                    mvkVar = mvkVar2;
                    break;
                }
            }
            if (mwtVar.c == 4) {
                mxdVar2 = (mxd) mwtVar.d;
            } else {
                mxdVar2 = mxd.a;
            }
            if ((mxdVar2.b & 1) != 0 && (mvkVar.b & 1) != 0) {
                mvm mvmVar2 = mvkVar.g;
                if (mvmVar2 == null) {
                    mvmVar2 = mvm.a;
                }
                int C2 = dor.C(mvmVar2.b);
                if (C2 != 0) {
                    i = C2;
                }
                int i7 = i - 2;
                if (i7 != 2) {
                    if (i7 != 3) {
                        p();
                        return;
                    } else {
                        s();
                        return;
                    }
                }
                mvm mvmVar3 = mvkVar.g;
                if (mvmVar3 == null) {
                    mvmVar3 = mvm.a;
                }
                String str = mvmVar3.c;
                alk alkVar2 = this.d.b;
                if (alkVar2 != null && a.containsKey(str)) {
                    i5 = ((kfv) alkVar2).h(((Integer) a.get(str)).intValue());
                }
                r(i5);
                return;
            }
            p();
            return;
        }
        p();
    }

    public final void f(boolean z) {
        int i;
        float f;
        LinearLayout linearLayout = this.i;
        if (true != z) {
            i = 262144;
        } else {
            i = 393216;
        }
        linearLayout.setDescendantFocusability(i);
        LinearLayout linearLayout2 = this.i;
        if (true != z) {
            f = 1.0f;
        } else {
            f = 0.4f;
        }
        linearLayout2.setAlpha(f);
        if (z) {
            this.k = a(R.id.survey_next).isEnabled();
        }
        q(this.i, !z);
    }

    public final void g() {
        mwd mwdVar;
        int F = a.F(c().b);
        if (F != 0) {
            if (F == 1) {
                Bundle bundle = this.f;
                String valueOf = String.valueOf(c().d);
                mwe c = c();
                if (c.b == 2) {
                    mwdVar = (mwd) c.c;
                } else {
                    mwdVar = mwd.a;
                }
                mwc mwcVar = mwdVar.c;
                if (mwcVar == null) {
                    mwcVar = mwc.a;
                }
                bundle.putString(valueOf, mwcVar.d);
                return;
            }
            return;
        }
        throw null;
    }

    public final void h(boolean z) {
        MaterialButton materialButton = (MaterialButton) a(R.id.survey_next);
        if (materialButton != null && materialButton.isEnabled() != z) {
            materialButton.setEnabled(z);
        }
        this.k = z;
    }

    public final void i(boolean z) {
        int i;
        MaterialButton materialButton = (MaterialButton) a(R.id.survey_next);
        if (materialButton != null) {
            if (true != z) {
                i = 8;
            } else {
                i = 0;
            }
            materialButton.setVisibility(i);
        }
    }

    public final void j() {
        MaterialButton materialButton = (MaterialButton) a(R.id.survey_next);
        if (materialButton != null && this.d.y() && !this.m) {
            materialButton.setText(R.string.survey_submit);
        }
    }

    public final void k() {
        String str;
        mxe mxeVar;
        SurveyViewPager surveyViewPager = this.d;
        if (surveyViewPager != null && surveyViewPager.z()) {
            return;
        }
        mwn mwnVar = this.b;
        mwt mwtVar = (mwt) mwnVar.g.get(o());
        if (mwtVar.g.isEmpty()) {
            str = mwtVar.f;
        } else {
            str = mwtVar.g;
        }
        int size = mwtVar.h.size();
        String[] strArr = new String[size];
        String[] strArr2 = new String[size];
        for (int i = 0; i < size; i++) {
            mxf mxfVar = (mxf) mwtVar.h.get(i);
            int i2 = mxfVar.b;
            if (mic.I(i2) == 3) {
                if (i2 == 2) {
                    mxeVar = (mxe) mxfVar.c;
                } else {
                    mxeVar = mxe.a;
                }
                int i3 = mxeVar.b;
                String string = this.f.getString(String.valueOf(i3));
                if (string != null) {
                    strArr[i] = mxfVar.d;
                    strArr2[i] = string;
                } else {
                    Log.e("SurveyActivityImpl", a.ar(i3, "No single-select question with ordinal ", " was found."));
                }
            }
        }
        this.d.w(TextUtils.replace(str, strArr, strArr2).toString());
    }

    public final boolean l() {
        return kcu.n(this.b);
    }

    public final void m(int i) {
        kbo kboVar = this.e;
        kboVar.g = i;
        this.x.g(kboVar, kcu.l(this.b));
    }

    public final void n() {
        a(R.id.survey_controls_divider).setVisibility(8);
        a(R.id.survey_controls_legal_text).setVisibility(8);
    }
}
