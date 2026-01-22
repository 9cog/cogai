package com.google.android.libraries.surveys.internal.view;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.google.android.as.R;
import com.google.android.libraries.surveys.internal.view.SystemInfoDialogFragment;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
/* compiled from: PG */
/* loaded from: classes.dex */
public class SurveyActivity extends cx implements kfm {
    public kfl p;
    private final nq q = new kfg(this);

    @Override // defpackage.kdm
    public final void aA() {
        this.p.i(false);
    }

    @Override // defpackage.kdn
    public final void aw(boolean z, ac acVar) {
        kfl kflVar = this.p;
        if (!kflVar.j && kfv.g(acVar) == kflVar.d.c) {
            kflVar.h(z);
        }
    }

    @Override // defpackage.kdm
    public final void ax(boolean z) {
        this.p.h(z);
    }

    @Override // defpackage.kfh
    public final boolean ay() {
        return false;
    }

    @Override // defpackage.kfh
    public final boolean az() {
        return this.p.l();
    }

    @Override // defpackage.kfh
    public final void e() {
        this.p.d();
    }

    @Override // defpackage.kfh
    public final void o() {
        ImageButton imageButton = (ImageButton) this.p.a(R.id.survey_close_button);
        if (imageButton != null) {
            imageButton.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0291  */
    @Override // defpackage.ah, defpackage.ni, defpackage.ch, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate(Bundle bundle) {
        Integer num;
        mwn mwnVar;
        boolean z;
        final String str;
        String str2;
        mwk mwkVar;
        mwk mwkVar2;
        String str3;
        mwk mwkVar3;
        mwk mwkVar4;
        String str4;
        int i;
        boolean z2;
        SurveyViewPager surveyViewPager;
        mwj mwjVar;
        int i2;
        FrameLayout frameLayout;
        super.onCreate(bundle);
        final kfl kflVar = new kfl(this, bj(), this);
        this.p = kflVar;
        if (kcr.b == null) {
            kflVar.u.finish();
        } else {
            Intent intent = kflVar.u.getIntent();
            if (intent.getBooleanExtra("IsDismissing", false)) {
                kflVar.u.finish();
            } else {
                kflVar.u.setTitle("");
                String stringExtra = intent.getStringExtra("TriggerId");
                kflVar.c = null;
                kflVar.b = null;
                kgj kgjVar = kcr.c;
                Context context = kcr.b;
                kcr.b();
                byte[] byteArrayExtra = intent.getByteArrayExtra("SurveyPayload");
                if (byteArrayExtra != null) {
                    kflVar.b = (mwn) kcu.c(mwn.a, byteArrayExtra);
                }
                byte[] byteArrayExtra2 = intent.getByteArrayExtra("SurveySession");
                if (byteArrayExtra2 != null) {
                    kflVar.c = (mxc) kcu.c(mxc.a, byteArrayExtra2);
                }
                if (bundle != null) {
                    kflVar.e = (kbo) bundle.getParcelable("Answer");
                    kflVar.j = bundle.getBoolean("IsSubmitting");
                    kflVar.f = bundle.getBundle("SingleSelectOrdinalAnswerMappings");
                    if (kflVar.f == null) {
                        kflVar.f = new Bundle();
                    }
                } else {
                    kflVar.e = (kbo) intent.getParcelableExtra("Answer");
                    kflVar.j = intent.getBooleanExtra("IsSubmitting", false);
                }
                kflVar.s = intent.getBooleanExtra("IgnoreFirstQuestion", false);
                kflVar.m = intent.getBooleanExtra("keepNextButtonForLastQuestion", false);
                kflVar.n = intent.getBooleanExtra("isCarDisplayFullyReachable", true);
                kflVar.o = intent.getBooleanExtra("isCarDisplayRightOfUser", true);
                if (intent.hasExtra("LogoResId")) {
                    num = Integer.valueOf(intent.getIntExtra("LogoResId", 0));
                } else {
                    num = null;
                }
                kflVar.r = num;
                if (stringExtra != null && (mwnVar = kflVar.b) != null && mwnVar.g.size() != 0 && kflVar.e != null && kflVar.c != null) {
                    mwj mwjVar2 = kflVar.b.c;
                    if (mwjVar2 == null) {
                        mwjVar2 = mwj.a;
                    }
                    if (!mwjVar2.b && !kflVar.s) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (kcr.a()) {
                        kbm b = kflVar.b();
                        if (b != null) {
                            if (bundle == null) {
                                if (!z) {
                                    z = false;
                                }
                                z = true;
                            }
                            hfc.e.k(b);
                        }
                        long j = kcu.a;
                        Activity activity = kflVar.u;
                        kflVar.x = new nzn(activity, stringExtra, kflVar.c, (char[]) null);
                        activity.setContentView(R.layout.survey_container);
                        kflVar.g = (ScrollView) kflVar.a(R.id.survey_main_scroll_view);
                        kflVar.i = (LinearLayout) kflVar.a(R.id.survey_container);
                        kflVar.h = (MaterialCardView) kflVar.a(R.id.survey_overall_container);
                        if (Build.VERSION.SDK_INT >= 35) {
                            final FrameLayout frameLayout2 = (FrameLayout) kflVar.a(R.id.fl_card_container);
                            kcx[] kcxVarArr = {kcx.d};
                            ogo.e(frameLayout2, "view");
                            final boolean aX = obr.aX(kcxVarArr, kcx.a);
                            final boolean aX2 = obr.aX(kcxVarArr, kcx.c);
                            final boolean aX3 = obr.aX(kcxVarArr, kcx.b);
                            final boolean aX4 = obr.aX(kcxVarArr, kcx.d);
                            ogo.e(frameLayout2, "view");
                            frameLayout2.setFitsSystemWindows(false);
                            if (true != (frameLayout2 instanceof ViewGroup)) {
                                frameLayout = null;
                            } else {
                                frameLayout = frameLayout2;
                            }
                            if (frameLayout != null) {
                                frameLayout.setClipToPadding(false);
                            }
                            final um b2 = um.b(frameLayout2.getPaddingLeft(), frameLayout2.getPaddingTop(), frameLayout2.getPaddingRight(), frameLayout2.getPaddingBottom());
                            wd wdVar = new wd() { // from class: kcw
                                @Override // defpackage.wd
                                public final xn a(View view, xn xnVar) {
                                    int i3;
                                    int i4;
                                    int i5;
                                    ogo.e(view, "<unused var>");
                                    boolean z3 = aX;
                                    um f = xnVar.f(143);
                                    int i6 = 0;
                                    if (z3) {
                                        i3 = f.b;
                                    } else {
                                        i3 = 0;
                                    }
                                    if (aX2) {
                                        i4 = f.c;
                                    } else {
                                        i4 = 0;
                                    }
                                    if (aX3) {
                                        i5 = f.d;
                                    } else {
                                        i5 = 0;
                                    }
                                    if (aX4) {
                                        i6 = f.e;
                                    }
                                    View view2 = frameLayout2;
                                    um umVar = b2;
                                    um b3 = um.b(i3, i4, i5, i6);
                                    um b4 = um.b(umVar.b + b3.b, umVar.c + b3.c, umVar.d + b3.d, umVar.e + b3.e);
                                    view2.setPadding(b4.b, b4.c, b4.d, b4.e);
                                    return xnVar.l(b3.b, b3.c, b3.d, b3.e);
                                }
                            };
                            int i3 = wt.a;
                            wn.i(frameLayout2, wdVar);
                            if (frameLayout2.isAttachedToWindow()) {
                                frameLayout2.requestApplyInsets();
                            } else {
                                frameLayout2.addOnAttachStateChangeListener(new kcy());
                            }
                        }
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) kflVar.g.getLayoutParams();
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) kflVar.h.getLayoutParams();
                        if (kcl.d(kflVar.g.getContext())) {
                            if (!kflVar.n) {
                                layoutParams.width = kflVar.g.getContext().getResources().getDimensionPixelOffset(R.dimen.survey_container_max_width_wide_screen);
                                if (true != kflVar.o) {
                                    i2 = 85;
                                } else {
                                    i2 = 83;
                                }
                                layoutParams.gravity = i2;
                            }
                            layoutParams2.width = -2;
                        } else {
                            layoutParams2.width = kcl.a(kflVar.h.getContext());
                        }
                        kflVar.g.setLayoutParams(layoutParams);
                        kflVar.h.setLayoutParams(layoutParams2);
                        kflVar.g.setFocusable(false);
                        if (TextUtils.isEmpty(kflVar.e.b)) {
                            str = null;
                        } else {
                            str = kflVar.e.b;
                        }
                        ImageButton imageButton = (ImageButton) kflVar.a(R.id.survey_close_button);
                        imageButton.setImageDrawable(kgj.p(kflVar.u));
                        imageButton.setOnClickListener(new View.OnClickListener() { // from class: kfk
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                if (r3 != 0) {
                                    kcs kcsVar = new kcs();
                                    kfl kflVar2 = kflVar;
                                    kflVar2.m(6);
                                    kcu.h(kflVar2.i);
                                    kflVar2.u.finish();
                                    kgj.h(kcsVar, kflVar2.u);
                                    return;
                                }
                                kcs kcsVar2 = new kcs();
                                kfl kflVar3 = kflVar;
                                kflVar3.e();
                                kgj.i(kcsVar2, kflVar3.u);
                            }
                        });
                        kflVar.l = intent.getIntExtra("StartingQuestionIndex", 1);
                        boolean l = kflVar.l();
                        kflVar.u.getLayoutInflater().inflate(R.layout.survey_controls, kflVar.i);
                        kgj kgjVar2 = kcr.c;
                        Context context2 = kcr.b;
                        kcr.b();
                        kflVar.i(l);
                        if (z) {
                            kflVar.n();
                            i = 2;
                            z2 = l;
                        } else {
                            kcp kcpVar = new kcp() { // from class: kfj
                                @Override // defpackage.kcp
                                public final void a() {
                                    kcs kcsVar = new kcs();
                                    SystemInfoDialogFragment systemInfoDialogFragment = new SystemInfoDialogFragment();
                                    Bundle bundle2 = new Bundle(2);
                                    bundle2.putString("EXTRA_ACCOUNT_NAME", str);
                                    kfl kflVar2 = kfl.this;
                                    bundle2.putBundle("EXTRA_PSD_BUNDLE", kcu.b(kflVar2.e.c));
                                    systemInfoDialogFragment.aa(bundle2);
                                    bd bdVar = kflVar2.w;
                                    systemInfoDialogFragment.o(bdVar, "com.google.android.libraries.surveys.internal.view.SystemInfoDialogFragment");
                                    bdVar.aa();
                                    kgj.g(kcsVar, kflVar2.u);
                                }
                            };
                            mwk mwkVar5 = kflVar.b.i;
                            if (mwkVar5 == null) {
                                mwkVar5 = mwk.a;
                            }
                            if ((1 & mwkVar5.b) != 0) {
                                mwk mwkVar6 = kflVar.b.i;
                                if (mwkVar6 == null) {
                                    mwkVar6 = mwk.a;
                                }
                                if (mwkVar6.c.length() > 0) {
                                    mwk mwkVar7 = kflVar.b.i;
                                    if (mwkVar7 == null) {
                                        mwkVar7 = mwk.a;
                                    }
                                    str2 = mwkVar7.c;
                                    mwkVar = kflVar.b.i;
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
                                            mwk mwkVar8 = kflVar.b.i;
                                            if (mwkVar8 == null) {
                                                mwkVar8 = mwk.a;
                                            }
                                            str3 = mwkVar8.d;
                                            mwkVar3 = kflVar.b.i;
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
                                                    mwk mwkVar9 = kflVar.b.i;
                                                    if (mwkVar9 == null) {
                                                        mwkVar9 = mwk.a;
                                                    }
                                                    str4 = mwkVar9.e;
                                                    i = 2;
                                                    String str5 = str4;
                                                    z2 = l;
                                                    kgj.m(kflVar.u, (TextView) kflVar.a(R.id.survey_controls_legal_text), str, str2, str3, str5, kcpVar);
                                                }
                                            }
                                            str4 = null;
                                            i = 2;
                                            String str52 = str4;
                                            z2 = l;
                                            kgj.m(kflVar.u, (TextView) kflVar.a(R.id.survey_controls_legal_text), str, str2, str3, str52, kcpVar);
                                        }
                                    }
                                    str3 = null;
                                    mwkVar3 = kflVar.b.i;
                                    if (mwkVar3 == null) {
                                    }
                                    if ((mwkVar4.b & 4) != 0) {
                                    }
                                    str4 = null;
                                    i = 2;
                                    String str522 = str4;
                                    z2 = l;
                                    kgj.m(kflVar.u, (TextView) kflVar.a(R.id.survey_controls_legal_text), str, str2, str3, str522, kcpVar);
                                }
                            }
                            str2 = null;
                            mwkVar = kflVar.b.i;
                            if (mwkVar != null) {
                            }
                            if ((mwkVar2.b & 2) != 0) {
                            }
                            str3 = null;
                            mwkVar3 = kflVar.b.i;
                            if (mwkVar3 == null) {
                            }
                            if ((mwkVar4.b & 4) != 0) {
                            }
                            str4 = null;
                            i = 2;
                            String str5222 = str4;
                            z2 = l;
                            kgj.m(kflVar.u, (TextView) kflVar.a(R.id.survey_controls_legal_text), str, str2, str3, str5222, kcpVar);
                        }
                        kflVar.t = (kbd) intent.getSerializableExtra("SurveyCompletionStyle");
                        kbd kbdVar = kflVar.t;
                        bd bdVar = kflVar.w;
                        mwn mwnVar2 = kflVar.b;
                        Integer num2 = kflVar.r;
                        boolean z3 = kflVar.s;
                        kfv kfvVar = new kfv(bdVar, mwnVar2, num2, z3, kgj.d(z3, mwnVar2, kflVar.e), kbdVar, kflVar.l);
                        kflVar.d = (SurveyViewPager) kflVar.a(R.id.survey_viewpager);
                        SurveyViewPager surveyViewPager2 = kflVar.d;
                        surveyViewPager2.g = kflVar.v;
                        surveyViewPager2.g(kfvVar);
                        kflVar.d.setImportantForAccessibility(i);
                        if (bundle != null) {
                            kflVar.d.h(bundle.getInt("CurrentQuestionIndexForViewPager"));
                        }
                        if (z2) {
                            kflVar.j();
                        }
                        kflVar.i.setVisibility(0);
                        kflVar.i.forceLayout();
                        if (kflVar.s) {
                            kflVar.g();
                            kflVar.k();
                            kflVar.m(5);
                        }
                        if (z2) {
                            ((MaterialButton) kflVar.a(R.id.survey_next)).setOnClickListener(new View.OnClickListener() { // from class: kfk
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    if (r3 != 0) {
                                        kcs kcsVar = new kcs();
                                        kfl kflVar2 = kflVar;
                                        kflVar2.m(6);
                                        kcu.h(kflVar2.i);
                                        kflVar2.u.finish();
                                        kgj.h(kcsVar, kflVar2.u);
                                        return;
                                    }
                                    kcs kcsVar2 = new kcs();
                                    kfl kflVar3 = kflVar;
                                    kflVar3.e();
                                    kgj.i(kcsVar2, kflVar3.u);
                                }
                            });
                        }
                        Window window = kflVar.u.getWindow();
                        window.addFlags(i);
                        window.clearFlags(32);
                        window.addFlags(262144);
                        window.setDimAmount(0.4f);
                        kflVar.a(R.id.survey_close_button).setVisibility(0);
                        surveyViewPager = kflVar.d;
                        if (surveyViewPager != null && surveyViewPager.x()) {
                            mwjVar = kflVar.b.c;
                            if (mwjVar == null) {
                                mwjVar = mwj.a;
                            }
                            if (!mwjVar.b) {
                                kflVar.m(i);
                            }
                        }
                        if (intent.hasExtra("IsPausing")) {
                            MaterialButton materialButton = (MaterialButton) kflVar.a(R.id.survey_next);
                            if (materialButton != null) {
                                kflVar.k = materialButton.isEnabled();
                            }
                            kflVar.f(intent.getBooleanExtra("IsPausing", false));
                        }
                    } else {
                        if (bundle == null) {
                            if (!z) {
                                z = false;
                            }
                            z = true;
                            long j2 = kcu.a;
                            Activity activity2 = kflVar.u;
                            kflVar.x = new nzn(activity2, stringExtra, kflVar.c, (char[]) null);
                            activity2.setContentView(R.layout.survey_container);
                            kflVar.g = (ScrollView) kflVar.a(R.id.survey_main_scroll_view);
                            kflVar.i = (LinearLayout) kflVar.a(R.id.survey_container);
                            kflVar.h = (MaterialCardView) kflVar.a(R.id.survey_overall_container);
                            if (Build.VERSION.SDK_INT >= 35) {
                            }
                            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) kflVar.g.getLayoutParams();
                            FrameLayout.LayoutParams layoutParams22 = (FrameLayout.LayoutParams) kflVar.h.getLayoutParams();
                            if (kcl.d(kflVar.g.getContext())) {
                            }
                            kflVar.g.setLayoutParams(layoutParams3);
                            kflVar.h.setLayoutParams(layoutParams22);
                            kflVar.g.setFocusable(false);
                            if (TextUtils.isEmpty(kflVar.e.b)) {
                            }
                            ImageButton imageButton2 = (ImageButton) kflVar.a(R.id.survey_close_button);
                            imageButton2.setImageDrawable(kgj.p(kflVar.u));
                            imageButton2.setOnClickListener(new View.OnClickListener() { // from class: kfk
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    if (r3 != 0) {
                                        kcs kcsVar = new kcs();
                                        kfl kflVar2 = kflVar;
                                        kflVar2.m(6);
                                        kcu.h(kflVar2.i);
                                        kflVar2.u.finish();
                                        kgj.h(kcsVar, kflVar2.u);
                                        return;
                                    }
                                    kcs kcsVar2 = new kcs();
                                    kfl kflVar3 = kflVar;
                                    kflVar3.e();
                                    kgj.i(kcsVar2, kflVar3.u);
                                }
                            });
                            kflVar.l = intent.getIntExtra("StartingQuestionIndex", 1);
                            boolean l2 = kflVar.l();
                            kflVar.u.getLayoutInflater().inflate(R.layout.survey_controls, kflVar.i);
                            kgj kgjVar22 = kcr.c;
                            Context context22 = kcr.b;
                            kcr.b();
                            kflVar.i(l2);
                            if (z) {
                            }
                            kflVar.t = (kbd) intent.getSerializableExtra("SurveyCompletionStyle");
                            kbd kbdVar2 = kflVar.t;
                            bd bdVar2 = kflVar.w;
                            mwn mwnVar22 = kflVar.b;
                            Integer num22 = kflVar.r;
                            boolean z32 = kflVar.s;
                            kfv kfvVar2 = new kfv(bdVar2, mwnVar22, num22, z32, kgj.d(z32, mwnVar22, kflVar.e), kbdVar2, kflVar.l);
                            kflVar.d = (SurveyViewPager) kflVar.a(R.id.survey_viewpager);
                            SurveyViewPager surveyViewPager22 = kflVar.d;
                            surveyViewPager22.g = kflVar.v;
                            surveyViewPager22.g(kfvVar2);
                            kflVar.d.setImportantForAccessibility(i);
                            if (bundle != null) {
                            }
                            if (z2) {
                            }
                            kflVar.i.setVisibility(0);
                            kflVar.i.forceLayout();
                            if (kflVar.s) {
                            }
                            if (z2) {
                            }
                            Window window2 = kflVar.u.getWindow();
                            window2.addFlags(i);
                            window2.clearFlags(32);
                            window2.addFlags(262144);
                            window2.setDimAmount(0.4f);
                            kflVar.a(R.id.survey_close_button).setVisibility(0);
                            surveyViewPager = kflVar.d;
                            if (surveyViewPager != null) {
                                mwjVar = kflVar.b.c;
                                if (mwjVar == null) {
                                }
                                if (!mwjVar.b) {
                                }
                            }
                            if (intent.hasExtra("IsPausing")) {
                            }
                        }
                        hfc.e.j();
                        long j22 = kcu.a;
                        Activity activity22 = kflVar.u;
                        kflVar.x = new nzn(activity22, stringExtra, kflVar.c, (char[]) null);
                        activity22.setContentView(R.layout.survey_container);
                        kflVar.g = (ScrollView) kflVar.a(R.id.survey_main_scroll_view);
                        kflVar.i = (LinearLayout) kflVar.a(R.id.survey_container);
                        kflVar.h = (MaterialCardView) kflVar.a(R.id.survey_overall_container);
                        if (Build.VERSION.SDK_INT >= 35) {
                        }
                        FrameLayout.LayoutParams layoutParams32 = (FrameLayout.LayoutParams) kflVar.g.getLayoutParams();
                        FrameLayout.LayoutParams layoutParams222 = (FrameLayout.LayoutParams) kflVar.h.getLayoutParams();
                        if (kcl.d(kflVar.g.getContext())) {
                        }
                        kflVar.g.setLayoutParams(layoutParams32);
                        kflVar.h.setLayoutParams(layoutParams222);
                        kflVar.g.setFocusable(false);
                        if (TextUtils.isEmpty(kflVar.e.b)) {
                        }
                        ImageButton imageButton22 = (ImageButton) kflVar.a(R.id.survey_close_button);
                        imageButton22.setImageDrawable(kgj.p(kflVar.u));
                        imageButton22.setOnClickListener(new View.OnClickListener() { // from class: kfk
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                if (r3 != 0) {
                                    kcs kcsVar = new kcs();
                                    kfl kflVar2 = kflVar;
                                    kflVar2.m(6);
                                    kcu.h(kflVar2.i);
                                    kflVar2.u.finish();
                                    kgj.h(kcsVar, kflVar2.u);
                                    return;
                                }
                                kcs kcsVar2 = new kcs();
                                kfl kflVar3 = kflVar;
                                kflVar3.e();
                                kgj.i(kcsVar2, kflVar3.u);
                            }
                        });
                        kflVar.l = intent.getIntExtra("StartingQuestionIndex", 1);
                        boolean l22 = kflVar.l();
                        kflVar.u.getLayoutInflater().inflate(R.layout.survey_controls, kflVar.i);
                        kgj kgjVar222 = kcr.c;
                        Context context222 = kcr.b;
                        kcr.b();
                        kflVar.i(l22);
                        if (z) {
                        }
                        kflVar.t = (kbd) intent.getSerializableExtra("SurveyCompletionStyle");
                        kbd kbdVar22 = kflVar.t;
                        bd bdVar22 = kflVar.w;
                        mwn mwnVar222 = kflVar.b;
                        Integer num222 = kflVar.r;
                        boolean z322 = kflVar.s;
                        kfv kfvVar22 = new kfv(bdVar22, mwnVar222, num222, z322, kgj.d(z322, mwnVar222, kflVar.e), kbdVar22, kflVar.l);
                        kflVar.d = (SurveyViewPager) kflVar.a(R.id.survey_viewpager);
                        SurveyViewPager surveyViewPager222 = kflVar.d;
                        surveyViewPager222.g = kflVar.v;
                        surveyViewPager222.g(kfvVar22);
                        kflVar.d.setImportantForAccessibility(i);
                        if (bundle != null) {
                        }
                        if (z2) {
                        }
                        kflVar.i.setVisibility(0);
                        kflVar.i.forceLayout();
                        if (kflVar.s) {
                        }
                        if (z2) {
                        }
                        Window window22 = kflVar.u.getWindow();
                        window22.addFlags(i);
                        window22.clearFlags(32);
                        window22.addFlags(262144);
                        window22.setDimAmount(0.4f);
                        kflVar.a(R.id.survey_close_button).setVisibility(0);
                        surveyViewPager = kflVar.d;
                        if (surveyViewPager != null) {
                        }
                        if (intent.hasExtra("IsPausing")) {
                        }
                    }
                } else {
                    Log.e("SurveyActivityImpl", "Required EXTRAS not found in the intent, bailing out.");
                    kflVar.u.finish();
                }
            }
        }
        i().a(this, this.q);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.cx, defpackage.ah, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        kfl kflVar = this.p;
        if (kcr.b == null) {
            return;
        }
        if (kcr.a()) {
            kbm b = kflVar.b();
            if (kflVar.u.isFinishing() && b != null) {
                hfc.e.i(b);
            }
        } else if (kflVar.u.isFinishing()) {
            hfc.e.h();
        }
        kflVar.p.removeCallbacks(kflVar.q);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ni, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        kfl kflVar = this.p;
        if (intent.getBooleanExtra("IsDismissing", false)) {
            kflVar.u.finish();
        }
        if (intent.hasExtra("IsPausing")) {
            kflVar.f(intent.getBooleanExtra("IsPausing", false));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ni, defpackage.ch, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        int i;
        super.onSaveInstanceState(bundle);
        kfl kflVar = this.p;
        kgj kgjVar = kcr.c;
        Context context = kcr.b;
        kcr.b();
        SurveyViewPager surveyViewPager = kflVar.d;
        if (surveyViewPager != null) {
            i = surveyViewPager.c;
        } else {
            i = 0;
        }
        bundle.putInt("CurrentQuestionIndexForViewPager", i);
        bundle.putBoolean("IsSubmitting", kflVar.j);
        bundle.putParcelable("Answer", kflVar.e);
        bundle.putBundle("SingleSelectOrdinalAnswerMappings", kflVar.f);
    }

    @Override // android.app.Activity
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        kgj kgjVar = kcr.c;
        kfl kflVar = this.p;
        if (motionEvent.getAction() == 0) {
            Rect rect = new Rect();
            kflVar.h.getGlobalVisibleRect(rect);
            if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY()) && kflVar.j) {
                long j = kcu.a;
                kflVar.u.finish();
                return true;
            }
        }
        kgj kgjVar2 = kcr.c;
        Activity activity = kflVar.u;
        return super.onTouchEvent(motionEvent);
    }

    @Override // defpackage.kdm
    public final void p() {
        this.p.e();
    }

    @Override // defpackage.kfm
    public final Activity b() {
        return this;
    }
}
