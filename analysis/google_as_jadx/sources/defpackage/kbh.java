package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.as.R;
import com.google.android.libraries.surveys.internal.view.EmbeddedSurveyFragment;
import com.google.android.libraries.surveys.internal.view.SurveyViewPager;
import com.google.android.libraries.surveys.internal.view.SystemInfoDialogFragment;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
/* compiled from: PG */
/* renamed from: kbh  reason: default package */
/* loaded from: classes.dex */
public final class kbh {
    public View a;
    public final Set b = new HashSet();
    public final mwn c;
    public final LayoutInflater d;
    public SurveyViewPager e;
    public final kbo f;
    public final Bundle g;
    public final MaterialCardView h;
    public final LinearLayout i;
    public boolean j;
    public final kfp k;
    public final kfm l;
    public final bd m;
    private lgy n;
    private final nzn o;

    public kbh() {
    }

    private final void o() {
        if (!this.e.y() && kgj.c(d(), this.c, this.f)) {
            p(this.e.c + 1);
        } else {
            q();
        }
    }

    private final void p(int i) {
        String str;
        mxe mxeVar;
        mwd mwdVar;
        kgj kgjVar = kcr.c;
        Context context = kcr.b;
        kcr.b();
        j(l());
        int F = a.F(f().b);
        if (F != 0) {
            if (F == 1) {
                Bundle bundle = this.g;
                String valueOf = String.valueOf(f().d);
                mwe f = f();
                if (f.b == 2) {
                    mwdVar = (mwd) f.c;
                } else {
                    mwdVar = mwd.a;
                }
                mwc mwcVar = mwdVar.c;
                if (mwcVar == null) {
                    mwcVar = mwc.a;
                }
                bundle.putString(valueOf, mwcVar.d);
            }
            m(5);
            this.e.v(i);
            SurveyViewPager surveyViewPager = this.e;
            if (surveyViewPager == null || !surveyViewPager.z()) {
                mwn mwnVar = this.c;
                mwt mwtVar = (mwt) mwnVar.g.get(d());
                if (mwtVar.g.isEmpty()) {
                    str = mwtVar.f;
                } else {
                    str = mwtVar.g;
                }
                int size = mwtVar.h.size();
                String[] strArr = new String[size];
                String[] strArr2 = new String[size];
                for (int i2 = 0; i2 < size; i2++) {
                    mxf mxfVar = (mxf) mwtVar.h.get(i2);
                    int i3 = mxfVar.b;
                    if (mic.I(i3) == 3) {
                        if (i3 == 2) {
                            mxeVar = (mxe) mxfVar.c;
                        } else {
                            mxeVar = mxe.a;
                        }
                        Bundle bundle2 = this.g;
                        int i4 = mxeVar.b;
                        String string = bundle2.getString(String.valueOf(i4));
                        if (string != null) {
                            strArr[i2] = mxfVar.d;
                            strArr2[i2] = string;
                        } else {
                            Log.e("SurveyContainer", a.ar(i4, "No single-select question with ordinal ", " was found."));
                        }
                    }
                }
                this.e.w(TextUtils.replace(str, strArr, strArr2).toString());
            }
            k();
            this.e.s().P.sendAccessibilityEvent(32);
            long j = kcu.a;
            return;
        }
        throw null;
    }

    private final void q() {
        long j = kcu.a;
        m(5);
        this.j = true;
        h(false);
        for (EmbeddedSurveyFragment embeddedSurveyFragment : c()) {
        }
        kgj kgjVar = kcr.c;
        Context context = kcr.b;
        kcr.d();
        if (this.k.i == kbd.CARD) {
            this.e.u();
            return;
        }
        b(R.id.survey_main_scroll_view).setVisibility(8);
        for (EmbeddedSurveyFragment embeddedSurveyFragment2 : c()) {
            mvt mvtVar = this.c.d;
            if (mvtVar == null) {
                mvtVar = mvt.b;
            }
            kop.k(embeddedSurveyFragment2.D().getWindow().findViewById(16908290), mvtVar.c).f();
        }
    }

    public final Context a() {
        return this.a.getContext();
    }

    public final View b(int i) {
        return this.a.findViewById(i);
    }

    public final Set c() {
        return lhz.G(this.b);
    }

    public final int d() {
        SurveyViewPager surveyViewPager = this.e;
        if (surveyViewPager != null) {
            int i = surveyViewPager.c;
            kcr.c();
            return i + this.k.g;
        }
        return 0;
    }

    public final kbm e() {
        nqj nqjVar = new nqj();
        nqjVar.e(this.k.f.b);
        nqjVar.g(this.k.e);
        nqjVar.f(this.k.l);
        return nqjVar.d();
    }

    public final mwe f() {
        return this.f.a;
    }

    public final void g() {
        mwd mwdVar;
        mxd mxdVar;
        mxd mxdVar2;
        mwd mwdVar2;
        mwb mwbVar;
        mvz mvzVar;
        mwb mwbVar2;
        SurveyViewPager surveyViewPager = this.e;
        if (surveyViewPager != null && surveyViewPager.x()) {
            mwj mwjVar = this.c.c;
            if (mwjVar == null) {
                mwjVar = mwj.a;
            }
            if (!mwjVar.b) {
                m(3);
            }
        }
        kcu.h(this.i);
        n();
        kbm e = e();
        int J = mic.J(((mwt) this.c.g.get(d())).i);
        int i = 1;
        if (J == 0) {
            J = 1;
        }
        int i2 = J - 2;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 == 4) {
                        pac.Q(hfc.e, e);
                    }
                } else {
                    mwe t = this.e.t();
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
                    pac.Q(hfc.e, e);
                }
            } else {
                ArrayList arrayList = new ArrayList();
                mwe t2 = this.e.t();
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
                pac.Q(pacVar, e);
            }
        } else {
            mwe t3 = this.e.t();
            if (t3.b == 2) {
                mwdVar = (mwd) t3.c;
            } else {
                mwdVar = mwd.a;
            }
            mwc mwcVar3 = mwdVar.c;
            if (mwcVar3 == null) {
                mwcVar3 = mwc.a;
            }
            int i4 = mwcVar3.c;
            pac.Q(hfc.e, e);
        }
        kgj kgjVar = kcr.c;
        Context context = kcr.b;
        kcr.b();
        mwe t4 = this.e.t();
        if (t4 != null) {
            this.f.a = t4;
        }
        kcr.c();
        SurveyViewPager surveyViewPager2 = this.e;
        if (surveyViewPager2 == null) {
            o();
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
                q();
                return;
            }
        }
        kgj kgjVar2 = kcr.c;
        Context context2 = kcr.b;
        kcr.d();
        int J2 = mic.J(mwtVar.i);
        int i5 = 0;
        if (J2 != 0 && J2 == 5) {
            mwe t5 = this.e.t();
            if (t5.b == 4) {
                mwbVar = (mwb) t5.c;
            } else {
                mwbVar = mwb.a;
            }
            mwc mwcVar4 = mwbVar.c;
            if (mwcVar4 == null) {
                mwcVar4 = mwc.a;
            }
            int b = new nze(null).b(this.n, this.c.g.size(), mwcVar4.c, mwtVar);
            if (b == -1) {
                o();
                return;
            } else if (b - 1 != this.c.g.size()) {
                alk alkVar = this.e.b;
                if (alkVar != null) {
                    i5 = ((kfv) alkVar).h(b);
                }
                p(i5);
                return;
            } else {
                q();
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
                mwe t6 = this.e.t();
                if (t6.b == 2) {
                    mwdVar2 = (mwd) t6.c;
                } else {
                    mwdVar2 = mwd.a;
                }
                mwc mwcVar5 = mwdVar2.c;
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
                        o();
                        return;
                    } else {
                        q();
                        return;
                    }
                }
                mvm mvmVar3 = mvkVar.g;
                if (mvmVar3 == null) {
                    mvmVar3 = mvm.a;
                }
                String str = mvmVar3.c;
                alk alkVar2 = this.e.b;
                if (alkVar2 != null && this.n.containsKey(str)) {
                    i5 = ((kfv) alkVar2).h(((Integer) this.n.get(str)).intValue());
                }
                p(i5);
                return;
            }
            o();
            return;
        }
        o();
    }

    public final void h(boolean z) {
        MaterialButton materialButton = (MaterialButton) b(R.id.survey_next);
        if (materialButton != null && materialButton.isEnabled() != z) {
            materialButton.setEnabled(z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(final String str) {
        String str2;
        mwk mwkVar;
        mwk mwkVar2;
        String str3;
        mwk mwkVar3;
        mwk mwkVar4;
        String str4;
        kcp kcpVar = new kcp() { // from class: kfr
            @Override // defpackage.kcp
            public final void a() {
                kcs kcsVar = new kcs();
                SystemInfoDialogFragment systemInfoDialogFragment = new SystemInfoDialogFragment();
                Bundle bundle = new Bundle(2);
                bundle.putString("EXTRA_ACCOUNT_NAME", str);
                kbh kbhVar = kbh.this;
                bundle.putBundle("EXTRA_PSD_BUNDLE", kcu.b(kbhVar.f.c));
                systemInfoDialogFragment.aa(bundle);
                bd bdVar = kbhVar.m;
                systemInfoDialogFragment.o(bdVar, "com.google.android.libraries.surveys.internal.view.SystemInfoDialogFragment");
                bdVar.aa();
                kgj.g(kcsVar, kbhVar.a());
            }
        };
        mwk mwkVar5 = this.c.i;
        if (mwkVar5 == null) {
            mwkVar5 = mwk.a;
        }
        if ((mwkVar5.b & 1) != 0) {
            mwk mwkVar6 = this.c.i;
            if (mwkVar6 == null) {
                mwkVar6 = mwk.a;
            }
            if (mwkVar6.c.length() > 0) {
                mwk mwkVar7 = this.c.i;
                if (mwkVar7 == null) {
                    mwkVar7 = mwk.a;
                }
                str2 = mwkVar7.c;
                mwkVar = this.c.i;
                if (mwkVar != null) {
                    mwkVar2 = mwk.a;
                } else {
                    mwkVar2 = mwkVar;
                }
                if ((mwkVar2.b & 2) != 0) {
                    if (mwkVar == null) {
                        mwkVar = mwk.a;
                    }
                    if (mwkVar.d.length() > 0) {
                        mwk mwkVar8 = this.c.i;
                        if (mwkVar8 == null) {
                            mwkVar8 = mwk.a;
                        }
                        str3 = mwkVar8.d;
                        mwkVar3 = this.c.i;
                        if (mwkVar3 == null) {
                            mwkVar4 = mwk.a;
                        } else {
                            mwkVar4 = mwkVar3;
                        }
                        if ((mwkVar4.b & 4) != 0) {
                            if (mwkVar3 == null) {
                                mwkVar3 = mwk.a;
                            }
                            if (mwkVar3.e.length() > 0) {
                                mwk mwkVar9 = this.c.i;
                                if (mwkVar9 == null) {
                                    mwkVar9 = mwk.a;
                                }
                                str4 = mwkVar9.e;
                                kgj.m((Activity) a(), (TextView) b(R.id.survey_controls_legal_text), str, str2, str3, str4, kcpVar);
                            }
                        }
                        str4 = null;
                        kgj.m((Activity) a(), (TextView) b(R.id.survey_controls_legal_text), str, str2, str3, str4, kcpVar);
                    }
                }
                str3 = null;
                mwkVar3 = this.c.i;
                if (mwkVar3 == null) {
                }
                if ((mwkVar4.b & 4) != 0) {
                }
                str4 = null;
                kgj.m((Activity) a(), (TextView) b(R.id.survey_controls_legal_text), str, str2, str3, str4, kcpVar);
            }
        }
        str2 = null;
        mwkVar = this.c.i;
        if (mwkVar != null) {
        }
        if ((mwkVar2.b & 2) != 0) {
        }
        str3 = null;
        mwkVar3 = this.c.i;
        if (mwkVar3 == null) {
        }
        if ((mwkVar4.b & 4) != 0) {
        }
        str4 = null;
        kgj.m((Activity) a(), (TextView) b(R.id.survey_controls_legal_text), str, str2, str3, str4, kcpVar);
    }

    public final void j(boolean z) {
        int i;
        MaterialButton materialButton = (MaterialButton) b(R.id.survey_next);
        if (materialButton != null) {
            if (true != z) {
                i = 8;
            } else {
                i = 0;
            }
            materialButton.setVisibility(i);
        }
    }

    public final void k() {
        MaterialButton materialButton = (MaterialButton) b(R.id.survey_next);
        if (materialButton != null && this.e.y()) {
            materialButton.setText(R.string.survey_submit);
        }
    }

    public final boolean l() {
        return kcu.n(this.c);
    }

    public final void m(int i) {
        kbo kboVar = this.f;
        kboVar.g = i;
        this.o.g(kboVar, kcu.l(this.c));
    }

    public final void n() {
        b(R.id.survey_controls_divider).setVisibility(8);
        b(R.id.survey_controls_legal_text).setVisibility(8);
    }

    public kbh(LayoutInflater layoutInflater, bd bdVar, kfm kfmVar, kfp kfpVar) {
        this.a = layoutInflater.inflate(R.layout.survey_container, (ViewGroup) null, false);
        this.d = layoutInflater;
        this.m = bdVar;
        mwn mwnVar = kfpVar.a;
        this.c = mwnVar;
        this.f = kfpVar.b;
        this.j = kfpVar.c;
        this.k = kfpVar;
        this.l = kfmVar;
        this.g = kfpVar.m;
        HashMap hashMap = new HashMap();
        for (mwt mwtVar : mwnVar.g) {
            if ((mwtVar.b & 1) != 0) {
                mws mwsVar = mwtVar.k;
                if (!hashMap.containsKey((mwsVar == null ? mws.a : mwsVar).c)) {
                    mws mwsVar2 = mwtVar.k;
                    hashMap.put((mwsVar2 == null ? mws.a : mwsVar2).c, Integer.valueOf(mwtVar.e - 1));
                }
            }
        }
        this.n = lgy.h(hashMap);
        this.o = new nzn(a(), kfpVar.e, kfpVar.f, (char[]) null);
        this.i = (LinearLayout) b(R.id.survey_container);
        this.h = (MaterialCardView) b(R.id.survey_overall_container);
    }
}
