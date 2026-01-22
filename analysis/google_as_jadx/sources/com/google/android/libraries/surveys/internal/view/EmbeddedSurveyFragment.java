package com.google.android.libraries.surveys.internal.view;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import com.google.android.as.R;
import com.google.android.libraries.surveys.internal.view.EmbeddedSurveyFragment;
import com.google.android.material.button.MaterialButton;
/* compiled from: PG */
/* loaded from: classes.dex */
public class EmbeddedSurveyFragment extends ac implements kfm {
    private kbh a;

    @Override // defpackage.ac
    public final View H(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kbo kboVar;
        mwn mwnVar;
        mxc mxcVar;
        kfp kfpVar;
        boolean z;
        final String str;
        int i;
        kbd kbdVar;
        boolean z2;
        Integer num;
        mwn mwnVar2;
        kbo kboVar2;
        String str2;
        mxc mxcVar2;
        kbd kbdVar2;
        kbt kbtVar;
        Bundle bundle2;
        Bundle bundle3 = this.l;
        if (bundle != null) {
            kboVar = (kbo) bundle.getParcelable("Answer");
        } else {
            kboVar = (kbo) bundle3.getParcelable("Answer");
        }
        String string = bundle3.getString("TriggerId");
        byte[] byteArray = bundle3.getByteArray("SurveyPayload");
        if (byteArray != null) {
            mwnVar = (mwn) kcu.c(mwn.a, byteArray);
        } else {
            mwnVar = null;
        }
        byte[] byteArray2 = bundle3.getByteArray("SurveySession");
        if (byteArray2 != null) {
            mxcVar = (mxc) kcu.c(mxc.a, byteArray2);
        } else {
            mxcVar = null;
        }
        if (string != null && mwnVar != null && mwnVar.g.size() != 0 && kboVar != null && mxcVar != null) {
            kfo kfoVar = new kfo();
            kfoVar.n = (byte) (kfoVar.n | 2);
            kfoVar.a(false);
            kfoVar.b(false);
            kfoVar.d(0);
            kfoVar.c(false);
            kfoVar.m = new Bundle();
            kfoVar.a = mwnVar;
            kfoVar.b = kboVar;
            kfoVar.f = mxcVar;
            kfoVar.e = string;
            if (bundle != null) {
                z2 = bundle.getBoolean("IsSubmitting");
            } else {
                z2 = bundle3.getBoolean("IsSubmitting", false);
            }
            kfoVar.b(z2);
            if (bundle3.containsKey("LogoResId")) {
                kfoVar.d = Integer.valueOf(bundle3.getInt("LogoResId", 0));
            }
            if (bundle3.containsKey("keepNextButtonForLastQuestion")) {
                kfoVar.c(bundle3.getBoolean("keepNextButtonForLastQuestion", false));
            }
            if (bundle != null) {
                num = Integer.valueOf(bundle.getInt("CurrentQuestionIndexForViewPager"));
            } else {
                num = null;
            }
            kfoVar.h = num;
            if (bundle != null) {
                Bundle bundle4 = bundle.getBundle("SingleSelectOrdinalAnswerMappings");
                if (bundle4 == null) {
                    bundle4 = new Bundle();
                }
                kfoVar.m = bundle4;
            }
            kbd kbdVar3 = (kbd) bundle3.getSerializable("SurveyCompletionCode");
            if (kbdVar3 != null) {
                kfoVar.i = kbdVar3;
                kfoVar.a(true);
                kbt kbtVar2 = kbt.EMBEDDED;
                if (kbtVar2 != null) {
                    kfoVar.l = kbtVar2;
                    kfoVar.d(bundle3.getInt("StartingQuestionIndex"));
                    if (kfoVar.n == 31 && (mwnVar2 = kfoVar.a) != null && (kboVar2 = kfoVar.b) != null && (str2 = kfoVar.e) != null && (mxcVar2 = kfoVar.f) != null && (kbdVar2 = kfoVar.i) != null && (kbtVar = kfoVar.l) != null && (bundle2 = kfoVar.m) != null) {
                        kfpVar = new kfp(mwnVar2, kboVar2, kfoVar.c, kfoVar.d, str2, mxcVar2, kfoVar.g, kfoVar.h, kbdVar2, kfoVar.j, kfoVar.k, kbtVar, bundle2);
                    } else {
                        StringBuilder sb = new StringBuilder();
                        if (kfoVar.a == null) {
                            sb.append(" surveyPayload");
                        }
                        if (kfoVar.b == null) {
                            sb.append(" answer");
                        }
                        if ((kfoVar.n & 1) == 0) {
                            sb.append(" isSubmitting");
                        }
                        if ((kfoVar.n & 2) == 0) {
                            sb.append(" ignoreFirstQuestion");
                        }
                        if (kfoVar.e == null) {
                            sb.append(" triggerId");
                        }
                        if (kfoVar.f == null) {
                            sb.append(" surveySession");
                        }
                        if ((kfoVar.n & 4) == 0) {
                            sb.append(" startingQuestionIndex");
                        }
                        if (kfoVar.i == null) {
                            sb.append(" surveyCompletionStyle");
                        }
                        if ((kfoVar.n & 8) == 0) {
                            sb.append(" hideCloseButton");
                        }
                        if ((kfoVar.n & 16) == 0) {
                            sb.append(" keepNextButtonForLastQuestion");
                        }
                        if (kfoVar.l == null) {
                            sb.append(" surveyStyle");
                        }
                        if (kfoVar.m == null) {
                            sb.append(" singleSelectOrdinalAnswerMappings");
                        }
                        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
                    }
                } else {
                    throw new NullPointerException("Null surveyStyle");
                }
            } else {
                throw new NullPointerException("Null surveyCompletionStyle");
            }
        } else {
            kfpVar = null;
        }
        if (kfpVar == null) {
            Log.e("EmbeddedSurveyFragment", "Required EXTRAS not found in the intent, bailing out.");
            return null;
        }
        kbh kbhVar = new kbh(layoutInflater, E(), this, kfpVar);
        this.a = kbhVar;
        kbhVar.b.add(this);
        final kbh kbhVar2 = this.a;
        if (kbhVar2.j) {
            kfp kfpVar2 = kbhVar2.k;
            if (kfpVar2.l == kbt.EMBEDDED && ((kbdVar = kfpVar2.i) == kbd.TOAST || kbdVar == kbd.SILENT)) {
                kbhVar2.b(R.id.survey_main_scroll_view).setVisibility(8);
                return this.a.a;
            }
        }
        kfp kfpVar3 = kbhVar2.k;
        if (kfpVar3.l == kbt.EMBEDDED && kfpVar3.h == null) {
            z = true;
        } else {
            z = false;
        }
        mwj mwjVar = kbhVar2.c.c;
        if (mwjVar == null) {
            mwjVar = mwj.a;
        }
        boolean z3 = mwjVar.b;
        kbm e = kbhVar2.e();
        if (!z3 || z) {
            hfc.e.k(e);
        }
        if (kbhVar2.k.l == kbt.EMBEDDED) {
            FrameLayout frameLayout = (FrameLayout) kbhVar2.b(R.id.fl_card_container);
            frameLayout.setClipToPadding(false);
            frameLayout.setClipChildren(false);
            frameLayout.setPadding(0, kbhVar2.a.getResources().getDimensionPixelOffset(R.dimen.card_container_top_padding), 0, 0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) kbhVar2.h.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.gravity = 8388659;
            kbhVar2.h.setLayoutParams(layoutParams);
        }
        if (kbhVar2.k.l != kbt.EMBEDDED) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) kbhVar2.h.getLayoutParams();
            if (kcl.d(kbhVar2.h.getContext())) {
                layoutParams2.width = -2;
            } else {
                layoutParams2.width = kcl.a(kbhVar2.h.getContext());
            }
            kbhVar2.h.setLayoutParams(layoutParams2);
        }
        if (TextUtils.isEmpty(kbhVar2.f.b)) {
            str = null;
        } else {
            str = kbhVar2.f.b;
        }
        ImageButton imageButton = (ImageButton) kbhVar2.b(R.id.survey_close_button);
        imageButton.setImageDrawable(kgj.p(kbhVar2.a()));
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: kfq
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (r3 != 0) {
                    kcs kcsVar = new kcs();
                    kbh kbhVar3 = kbhVar2;
                    kbhVar3.m(6);
                    kcu.h(kbhVar3.i);
                    for (EmbeddedSurveyFragment embeddedSurveyFragment : kbhVar3.c()) {
                    }
                    kgj.h(kcsVar, kbhVar3.a());
                    return;
                }
                kcs kcsVar2 = new kcs();
                kbh kbhVar4 = kbhVar2;
                kbhVar4.g();
                kgj.i(kcsVar2, kbhVar4.a());
            }
        });
        kbhVar2.b(R.id.survey_main_scroll_view).setFocusable(false);
        boolean l = kbhVar2.l();
        kbhVar2.d.inflate(R.layout.survey_controls, kbhVar2.i);
        kgj kgjVar = kcr.c;
        Context context = kcr.b;
        kcr.b();
        kbhVar2.j(l);
        kfp kfpVar4 = kbhVar2.k;
        if (kfpVar4.l == kbt.EMBEDDED) {
            Integer num2 = kfpVar4.h;
            if (num2 != null && num2.intValue() != 0) {
                kbhVar2.n();
            } else {
                kbhVar2.i(str);
            }
        } else {
            mwj mwjVar2 = kbhVar2.c.c;
            if (mwjVar2 == null) {
                mwjVar2 = mwj.a;
            }
            if (!mwjVar2.b) {
                kbhVar2.i(str);
            } else {
                kbhVar2.n();
            }
        }
        kfp kfpVar5 = kbhVar2.k;
        Integer num3 = kfpVar5.h;
        kbd kbdVar4 = kfpVar5.i;
        bd bdVar = kbhVar2.m;
        mwn mwnVar3 = kbhVar2.c;
        kfv kfvVar = new kfv(bdVar, mwnVar3, kfpVar5.d, false, kgj.d(false, mwnVar3, kbhVar2.f), kbdVar4, kbhVar2.k.g);
        kbhVar2.e = (SurveyViewPager) kbhVar2.b(R.id.survey_viewpager);
        SurveyViewPager surveyViewPager = kbhVar2.e;
        surveyViewPager.g = kbhVar2.l;
        surveyViewPager.g(kfvVar);
        kbhVar2.e.setImportantForAccessibility(2);
        if (num3 != null) {
            kbhVar2.e.h(num3.intValue());
        }
        if (l) {
            kbhVar2.k();
        }
        kbhVar2.i.setVisibility(0);
        kbhVar2.i.forceLayout();
        if (l) {
            ((MaterialButton) kbhVar2.b(R.id.survey_next)).setOnClickListener(new View.OnClickListener() { // from class: kfq
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (r3 != 0) {
                        kcs kcsVar = new kcs();
                        kbh kbhVar3 = kbhVar2;
                        kbhVar3.m(6);
                        kcu.h(kbhVar3.i);
                        for (EmbeddedSurveyFragment embeddedSurveyFragment : kbhVar3.c()) {
                        }
                        kgj.h(kcsVar, kbhVar3.a());
                        return;
                    }
                    kcs kcsVar2 = new kcs();
                    kbh kbhVar4 = kbhVar2;
                    kbhVar4.g();
                    kgj.i(kcsVar2, kbhVar4.a());
                }
            });
        }
        for (EmbeddedSurveyFragment embeddedSurveyFragment : kbhVar2.c()) {
        }
        View b = kbhVar2.b(R.id.survey_close_button);
        if (true != kbhVar2.k.j) {
            i = 0;
        } else {
            i = 8;
        }
        b.setVisibility(i);
        SurveyViewPager surveyViewPager2 = kbhVar2.e;
        if (surveyViewPager2 != null && surveyViewPager2.x()) {
            mwj mwjVar3 = kbhVar2.c.c;
            if (mwjVar3 == null) {
                mwjVar3 = mwj.a;
            }
            if (!mwjVar3.b) {
                kbhVar2.m(2);
            }
        }
        return this.a.a;
    }

    @Override // defpackage.kdm
    public final void aA() {
        this.a.j(false);
    }

    @Override // defpackage.kdn
    public final void aw(boolean z, ac acVar) {
        kbh kbhVar = this.a;
        if (!kbhVar.j && kfv.g(acVar) == kbhVar.e.c && !kbhVar.k.k) {
            kbhVar.h(z);
        }
    }

    @Override // defpackage.kdm
    public final void ax(boolean z) {
        this.a.h(z);
    }

    @Override // defpackage.kfh
    public final boolean ay() {
        return true;
    }

    @Override // defpackage.kfh
    public final boolean az() {
        return this.a.l();
    }

    @Override // defpackage.kfm
    public final /* bridge */ /* synthetic */ Activity b() {
        return super.C();
    }

    @Override // defpackage.kfh
    public final bd bj() {
        return E();
    }

    @Override // defpackage.ac
    public final void j(Bundle bundle) {
        int i;
        SurveyViewPager surveyViewPager = this.a.e;
        if (surveyViewPager != null) {
            i = surveyViewPager.c;
        } else {
            i = 0;
        }
        bundle.putInt("CurrentQuestionIndexForViewPager", i);
        bundle.putBoolean("IsSubmitting", this.a.j);
        bundle.putParcelable("Answer", this.a.f);
        bundle.putBundle("SingleSelectOrdinalAnswerMappings", this.a.g);
    }

    @Override // defpackage.kfh
    public final void o() {
        ImageButton imageButton = (ImageButton) this.a.b(R.id.survey_close_button);
        if (imageButton != null) {
            imageButton.setVisibility(8);
        }
    }

    @Override // defpackage.kdm
    public final void p() {
        this.a.g();
    }

    @Override // defpackage.kfh
    public final void e() {
    }
}
