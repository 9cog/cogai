package defpackage;

import android.app.Activity;
import android.app.FragmentTransaction;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.google.android.as.R;
import com.google.android.libraries.surveys.internal.view.PlatformSystemInfoDialogFragment;
import com.google.android.libraries.surveys.internal.view.SystemInfoDialogFragment;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
/* compiled from: PG */
/* renamed from: keh  reason: default package */
/* loaded from: classes.dex */
public final class keh {
    public static lgy a;
    public final keg b;
    public kbo c;
    public Context d;
    public Activity e;
    public mwn f;
    public kbq g;
    public mxc h;
    public kda i;
    public boolean j;
    public String k;
    public String l;
    public oa n;
    public icq o;
    private View p;
    private ViewGroup q;
    private int s;
    private Integer t;
    private kbd u;
    private String v;
    private boolean r = false;
    private boolean w = false;
    private boolean x = true;
    private boolean y = true;
    public int m = 0;

    public keh(keg kegVar) {
        this.b = kegVar;
    }

    private final void m(View.OnClickListener onClickListener, String str) {
        ((MaterialButton) this.q.findViewById(R.id.survey_next)).setOnClickListener(new keb(this, onClickListener, str, 2));
    }

    private final void n() {
        ((LayoutInflater) this.d.getSystemService("layout_inflater")).inflate(R.layout.survey_controls, this.q);
        if (!kcu.n(this.f)) {
            this.q.findViewById(R.id.survey_next).setVisibility(8);
        } else {
            f(false);
            MaterialButton materialButton = (MaterialButton) this.q.findViewById(R.id.survey_next);
            if (materialButton != null && this.f.g.size() == 1 && !this.w) {
                materialButton.setText(R.string.survey_submit);
            }
            kcl.e(this.q.findViewById(R.id.survey_controls_container), this.q.findViewById(R.id.survey_next), R.dimen.survey_button_accessibility_padding, 0);
        }
        this.q.findViewById(R.id.survey_controls_divider).setVisibility(8);
        this.q.findViewById(R.id.survey_controls_legal_text).setVisibility(8);
    }

    private final void o(Context context, String str, mxc mxcVar, boolean z) {
        kbo kboVar = this.c;
        kboVar.g = 3;
        new nzn(context, str, mxcVar, (char[]) null).g(kboVar, z);
    }

    private final boolean p() {
        if (this.r) {
            return false;
        }
        kgj kgjVar = kcr.c;
        Context context = kcr.b;
        kcr.b();
        Activity activity = this.b.getActivity();
        if (activity != null && activity.isChangingConfigurations()) {
            return false;
        }
        return true;
    }

    private static final void q(View view, String str) {
        TextView textView = (TextView) view.findViewById(R.id.survey_prompt_title_text);
        Spanned a2 = vn.a(str);
        textView.setText(a2);
        textView.announceForAccessibility(a2.toString());
    }

    public final kbm a() {
        mxc mxcVar = this.h;
        if (mxcVar != null && this.k != null) {
            nqj nqjVar = new nqj();
            nqjVar.e(mxcVar.b);
            nqjVar.g(this.k);
            nqjVar.f(kbt.POPUP);
            return nqjVar.d();
        }
        long j = kcu.a;
        return null;
    }

    public final void b(mwt mwtVar) {
        kcr.c();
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
            if (C == 0) {
                C = 1;
            }
            if (C - 2 != 3) {
                this.m = 1;
                return;
            } else {
                this.m = this.f.g.size();
                return;
            }
        }
        this.m = 1;
    }

    public final void c() {
        this.g.a();
        kgj kgjVar = kcr.c;
        Context context = kcr.b;
        kcr.d();
        kbd kbdVar = this.u;
        if ((kbdVar != kbd.TOAST && kbdVar != kbd.SILENT) || (this.f.g.size() != 1 && !kgj.d(this.j, this.f, this.c) && this.m != this.f.g.size())) {
            h();
            return;
        }
        if (this.u == kbd.TOAST) {
            View view = this.p;
            mvt mvtVar = this.f.d;
            if (mvtVar == null) {
                mvtVar = mvt.b;
            }
            kop.k(view, mvtVar.c).f();
        }
        Context context2 = this.d;
        String str = this.k;
        mxc mxcVar = this.h;
        boolean l = kcu.l(this.f);
        kbo kboVar = this.c;
        kboVar.g = 5;
        new nzn(context2, str, mxcVar, (char[]) null).g(kboVar, l);
        o(this.d, this.k, this.h, kcu.l(this.f));
        this.b.dismissAllowingStateLoss();
    }

    public final void d() {
        if (kcr.b != null) {
            if (kcr.a()) {
                kbm a2 = a();
                if (p() && a2 != null) {
                    hfc.e.i(a2);
                }
            } else if (p()) {
                hfc.e.h();
            }
        }
    }

    public final void e(View view) {
        View findViewById = view.findViewById(R.id.survey_prompt_title_text);
        kgj kgjVar = kcr.c;
        Context context = kcr.b;
        kcr.b();
        if (((AccessibilityManager) this.d.getSystemService("accessibility")).isTouchExplorationEnabled() && findViewById != null && !findViewById.isAccessibilityFocused()) {
            findViewById.performAccessibilityAction(64, null);
        }
    }

    public final void f(boolean z) {
        MaterialButton materialButton = (MaterialButton) this.q.findViewById(R.id.survey_next);
        if (materialButton != null && materialButton.isEnabled() != z) {
            materialButton.setEnabled(z);
        }
    }

    public final void g(mwt mwtVar) {
        mxd mxdVar;
        int i;
        oa oaVar = this.n;
        mns createBuilder = mwe.a.createBuilder();
        if (this.g.c() && oaVar.c != null) {
            mns createBuilder2 = mwc.a.createBuilder();
            int i2 = oaVar.a;
            if (!createBuilder2.b.isMutable()) {
                createBuilder2.o();
            }
            mnz mnzVar = createBuilder2.b;
            ((mwc) mnzVar).c = i2;
            int i3 = oaVar.b;
            if (!mnzVar.isMutable()) {
                createBuilder2.o();
            }
            ((mwc) createBuilder2.b).b = a.H(i3);
            Object obj = oaVar.c;
            if (!createBuilder2.b.isMutable()) {
                createBuilder2.o();
            }
            obj.getClass();
            ((mwc) createBuilder2.b).d = (String) obj;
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
            int i4 = mwtVar.e;
            if (!mnzVar2.isMutable()) {
                createBuilder.o();
            }
            ((mwe) createBuilder.b).d = i4;
        }
        mwe mweVar2 = (mwe) createBuilder.m();
        if (mweVar2 != null) {
            this.c.a = mweVar2;
        }
        b(mwtVar);
        oa oaVar2 = this.n;
        kgj kgjVar = kcr.c;
        Context context = kcr.b;
        kcr.d();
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
            if (mvkVar2.d == oaVar2.a) {
                mvkVar = mvkVar2;
                break;
            }
        }
        if ((mvkVar.b & 1) != 0) {
            mvm mvmVar = mvkVar.g;
            if (mvmVar == null) {
                mvmVar = mvm.a;
            }
            int C = dor.C(mvmVar.b);
            if (C == 0) {
                C = 1;
            }
            int i5 = C - 2;
            if (i5 != 2) {
                if (i5 != 3) {
                    this.m = 1;
                } else {
                    this.m = this.f.g.size();
                }
            } else {
                mvm mvmVar2 = mvkVar.g;
                if (mvmVar2 == null) {
                    mvmVar2 = mvm.a;
                }
                String str = mvmVar2.c;
                if (a.containsKey(str)) {
                    i = ((Integer) a.get(str)).intValue();
                } else {
                    i = 0;
                }
                this.m = i;
            }
        }
        c();
    }

    public final void h() {
        Integer num;
        Activity activity = this.b.getActivity();
        String str = this.k;
        mwn mwnVar = this.f;
        mxc mxcVar = this.h;
        kbo kboVar = this.c;
        int i = this.s;
        Integer valueOf = Integer.valueOf(i);
        boolean z = this.j;
        Integer num2 = this.t;
        kbd kbdVar = this.u;
        String str2 = this.v;
        int i2 = this.m;
        boolean z2 = this.w;
        boolean z3 = this.x;
        boolean z4 = this.y;
        HashMap hashMap = new HashMap();
        Iterator it = mwnVar.g.iterator();
        while (true) {
            num = valueOf;
            if (!it.hasNext()) {
                break;
            }
            Iterator it2 = it;
            mwt mwtVar = (mwt) it.next();
            boolean z5 = z4;
            if ((1 & mwtVar.b) != 0) {
                mws mwsVar = mwtVar.k;
                if (mwsVar == null) {
                    mwsVar = mws.a;
                }
                if (!hashMap.containsKey(mwsVar.c)) {
                    mws mwsVar2 = mwtVar.k;
                    if (mwsVar2 == null) {
                        mwsVar2 = mws.a;
                    }
                    hashMap.put(mwsVar2.c, Integer.valueOf(mwtVar.e - 1));
                }
            }
            z4 = z5;
            valueOf = num;
            it = it2;
        }
        boolean z6 = z4;
        kfl.a = lgy.h(hashMap);
        Intent intent = new Intent(activity, kfl.class);
        intent.setClassName(activity, str2);
        intent.putExtra("TriggerId", str);
        intent.putExtra("SurveyPayload", mwnVar.toByteArray());
        intent.putExtra("SurveySession", mxcVar.toByteArray());
        intent.putExtra("Answer", kboVar);
        intent.putExtra("IsFullWidth", false);
        intent.putExtra("IgnoreFirstQuestion", z);
        if (num2 != null) {
            intent.putExtra("LogoResId", num2);
        }
        intent.putExtra("IsSubmitting", false);
        intent.putExtra("SurveyCompletionStyle", kbdVar);
        intent.putExtra("StartingQuestionIndex", i2);
        intent.putExtra("keepNextButtonForLastQuestion", z2);
        intent.putExtra("isCarDisplayFullyReachable", z3);
        intent.putExtra("isCarDisplayRightOfUser", z6);
        long j = kcu.a;
        num.getClass();
        activity.startActivityForResult(intent, i);
        this.r = true;
        o(this.d, this.k, this.h, kcu.l(this.f));
        this.b.dismissAllowingStateLoss();
    }

    public final void i(Context context, String str, mxc mxcVar, boolean z) {
        kbo kboVar = this.c;
        kboVar.g = 4;
        new nzn(context, str, mxcVar, (char[]) null).g(kboVar, z);
    }

    public final void j(Context context, String str, mxc mxcVar, boolean z) {
        kbo kboVar = this.c;
        kboVar.g = 6;
        new nzn(context, str, mxcVar, (char[]) null).g(kboVar, z);
    }

    public final void k() {
        if (kcr.b == null) {
            this.b.dismissAllowingStateLoss();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0479  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View l(ViewGroup viewGroup) {
        mwn mwnVar;
        Integer valueOf;
        final String str;
        String str2;
        mxd mxdVar;
        mwl mwlVar;
        mwv mwvVar;
        mwm mwmVar;
        String str3;
        mwk mwkVar;
        mwk mwkVar2;
        String str4;
        mwk mwkVar3;
        mwk mwkVar4;
        int i;
        this.e = this.b.getActivity();
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(this.e, (int) R.style.SurveyTheme);
        this.d = contextThemeWrapper;
        LayoutInflater layoutInflater = (LayoutInflater) contextThemeWrapper.getSystemService("layout_inflater");
        Bundle arguments = this.b.getArguments();
        this.k = arguments.getString("TriggerId");
        this.s = arguments.getInt("RequestCode", -1);
        this.c = (kbo) arguments.getParcelable("Answer");
        this.v = arguments.getString("SurveyActivityClassName");
        this.u = (kbd) arguments.getSerializable("SurveyCompletionCode");
        kbe kbeVar = (kbe) arguments.getSerializable("SurveyPromptCode");
        this.w = arguments.getBoolean("keepNextButtonForLastQuestion");
        this.x = arguments.getBoolean("isCarDisplayFullyReachable");
        this.y = arguments.getBoolean("isCarDisplayRightOfUser");
        kgj kgjVar = kcr.c;
        Context context = kcr.b;
        kcr.b();
        String str5 = null;
        this.f = null;
        byte[] byteArray = arguments.getByteArray("SurveyPayload");
        if (byteArray != null) {
            this.f = (mwn) kcu.c(mwn.a, byteArray);
        }
        this.h = null;
        byte[] byteArray2 = arguments.getByteArray("SurveySession");
        if (byteArray2 != null) {
            this.h = (mxc) kcu.c(mxc.a, byteArray2);
        }
        if (this.k != null && (mwnVar = this.f) != null && mwnVar.g.size() != 0 && this.c != null && this.h != null) {
            mwn mwnVar2 = this.f;
            int i2 = arguments.getInt("LogoResId");
            mvx mvxVar = mwnVar2.e;
            if (mvxVar == null) {
                mvxVar = mvx.b;
            }
            int C = dor.C(mvxVar.e);
            if (C == 0) {
                C = 1;
            }
            int i3 = C - 2;
            if (i3 != 2) {
                if (i3 != 3) {
                    valueOf = null;
                } else {
                    if (i2 == 0) {
                        i2 = R.drawable.google_g_logo;
                    }
                    valueOf = Integer.valueOf(i2);
                }
            } else {
                valueOf = Integer.valueOf((int) R.drawable.google_g_logo);
            }
            this.t = valueOf;
            mwn mwnVar3 = this.f;
            HashMap hashMap = new HashMap();
            for (mwt mwtVar : mwnVar3.g) {
                if ((mwtVar.b & 1) != 0) {
                    mws mwsVar = mwtVar.k;
                    if (mwsVar == null) {
                        mwsVar = mws.a;
                    }
                    if (!hashMap.containsKey(mwsVar.c)) {
                        mws mwsVar2 = mwtVar.k;
                        if (mwsVar2 == null) {
                            mwsVar2 = mws.a;
                        }
                        hashMap.put(mwsVar2.c, Integer.valueOf(mwtVar.e - 1));
                    }
                }
            }
            a = lgy.h(hashMap);
            if (this.b.getShowsDialog()) {
                this.b.getDialog().requestWindowFeature(1);
            }
            Context context2 = this.d;
            String str6 = this.k;
            mxc mxcVar = this.h;
            boolean l = kcu.l(this.f);
            kbo kboVar = this.c;
            kboVar.g = 2;
            new nzn(context2, str6, mxcVar, (char[]) null).g(kboVar, l);
            View inflate = layoutInflater.inflate(R.layout.survey_prompt_banner, viewGroup, false);
            this.p = inflate;
            MaterialCardView materialCardView = (MaterialCardView) inflate.findViewById(R.id.survey_prompt_container);
            ViewGroup.LayoutParams layoutParams = materialCardView.getLayoutParams();
            layoutParams.width = kcl.a(materialCardView.getContext());
            materialCardView.setLayoutParams(layoutParams);
            NestedScrollView nestedScrollView = (NestedScrollView) this.p.findViewById(R.id.survey_prompt_container_wrapper);
            if (kcl.d(nestedScrollView.getContext())) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) nestedScrollView.getLayoutParams();
                if (true != this.y) {
                    i = 85;
                } else {
                    i = 83;
                }
                layoutParams2.gravity = i;
                nestedScrollView.setLayoutParams(layoutParams2);
            }
            this.q = (ViewGroup) this.p.findViewById(R.id.survey_prompt_banner_container);
            kcl.c((ImageView) this.p.findViewById(R.id.survey_prompt_banner_logo), this.t);
            kbo kboVar2 = this.c;
            if (kboVar2 != null && !TextUtils.isEmpty(kboVar2.b)) {
                str = this.c.b;
            } else {
                str = null;
            }
            kgj kgjVar2 = kcr.c;
            Context context3 = kcr.b;
            kcr.d();
            if (kbeVar != kbe.FIRST_CARD_MODAL) {
                if (kcr.a()) {
                    kbm a2 = a();
                    if (a2 != null) {
                        hfc.e.k(a2);
                    }
                } else {
                    hfc.e.j();
                }
                mwj mwjVar = this.f.c;
                if (mwjVar == null) {
                    mwjVar = mwj.a;
                }
                if (mwjVar.b) {
                    this.j = false;
                    View view = this.p;
                    mwj mwjVar2 = this.f.c;
                    if (mwjVar2 == null) {
                        mwjVar2 = mwj.a;
                    }
                    q(view, mwjVar2.c);
                    kda kdaVar = new kda(this.d);
                    this.i = kdaVar;
                    kdaVar.a.setOnClickListener(new View.OnClickListener(this) { // from class: kef
                        public final /* synthetic */ keh a;

                        {
                            this.a = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            if (r2 != 0) {
                                keh kehVar = this.a;
                                kehVar.c.e = true;
                                kbm a3 = kehVar.a();
                                if (a3 != null) {
                                    pac.Q(hfc.e, a3);
                                }
                                kehVar.i(kehVar.d, kehVar.k, kehVar.h, kcu.l(kehVar.f));
                                kehVar.h();
                                return;
                            }
                            keh kehVar2 = this.a;
                            kehVar2.c.e = false;
                            kbm a4 = kehVar2.a();
                            if (a4 != null) {
                                pac.Q(hfc.e, a4);
                            }
                            kehVar2.j(kehVar2.d, kehVar2.k, kehVar2.h, kcu.l(kehVar2.f));
                            kehVar2.i(kehVar2.d, kehVar2.k, kehVar2.h, kcu.l(kehVar2.f));
                            kehVar2.b.dismissAllowingStateLoss();
                        }
                    });
                    this.i.b.setOnClickListener(new View.OnClickListener(this) { // from class: kef
                        public final /* synthetic */ keh a;

                        {
                            this.a = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            if (r2 != 0) {
                                keh kehVar = this.a;
                                kehVar.c.e = true;
                                kbm a3 = kehVar.a();
                                if (a3 != null) {
                                    pac.Q(hfc.e, a3);
                                }
                                kehVar.i(kehVar.d, kehVar.k, kehVar.h, kcu.l(kehVar.f));
                                kehVar.h();
                                return;
                            }
                            keh kehVar2 = this.a;
                            kehVar2.c.e = false;
                            kbm a4 = kehVar2.a();
                            if (a4 != null) {
                                pac.Q(hfc.e, a4);
                            }
                            kehVar2.j(kehVar2.d, kehVar2.k, kehVar2.h, kcu.l(kehVar2.f));
                            kehVar2.i(kehVar2.d, kehVar2.k, kehVar2.h, kcu.l(kehVar2.f));
                            kehVar2.b.dismissAllowingStateLoss();
                        }
                    });
                    this.q.addView(this.i);
                    ImageButton imageButton = (ImageButton) this.p.findViewById(R.id.survey_close_button);
                    imageButton.setImageDrawable(kgj.p(this.d));
                    imageButton.setOnClickListener(new View.OnClickListener(this) { // from class: kdy
                        public final /* synthetic */ keh a;

                        {
                            this.a = this;
                        }

                        /* JADX WARN: Type inference failed for: r13v7, types: [java.lang.CharSequence, java.lang.Object] */
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            mwl mwlVar2;
                            int i4;
                            int i5 = r3;
                            if (i5 != 0) {
                                if (i5 != 1) {
                                    if (i5 != 2) {
                                        if (i5 != 3) {
                                            keh kehVar = this.a;
                                            kbm a3 = kehVar.a();
                                            int i6 = 0;
                                            if (a3 != null) {
                                                ArrayList arrayList = new ArrayList();
                                                int i7 = 0;
                                                while (true) {
                                                    boolean[] zArr = (boolean[]) kehVar.o.b;
                                                    if (i7 >= zArr.length) {
                                                        break;
                                                    }
                                                    if (zArr[i7]) {
                                                        arrayList.add(Integer.valueOf(i7));
                                                    }
                                                    i7++;
                                                }
                                                pac pacVar = hfc.e;
                                                lgq.j(arrayList);
                                                pac.Q(pacVar, a3);
                                            }
                                            Object obj = str;
                                            icq icqVar = kehVar.o;
                                            mns createBuilder = mwe.a.createBuilder();
                                            if (kehVar.g.c()) {
                                                mns createBuilder2 = mvz.a.createBuilder();
                                                mwt mwtVar2 = (mwt) obj;
                                                if (mwtVar2.c == 5) {
                                                    mwlVar2 = (mwl) mwtVar2.d;
                                                } else {
                                                    mwlVar2 = mwl.a;
                                                }
                                                mvl mvlVar = mwlVar2.c;
                                                if (mvlVar == null) {
                                                    mvlVar = mvl.a;
                                                }
                                                moo mooVar = mvlVar.b;
                                                while (true) {
                                                    boolean[] zArr2 = (boolean[]) icqVar.b;
                                                    if (i6 >= zArr2.length) {
                                                        break;
                                                    }
                                                    if (zArr2[i6]) {
                                                        Object obj2 = ((mvk) mooVar.get(i6)).e;
                                                        int C2 = dor.C(((mvk) mooVar.get(i6)).c);
                                                        if (C2 != 0 && C2 == 4 && !TextUtils.isEmpty(icqVar.a)) {
                                                            obj2 = icqVar.a;
                                                        }
                                                        mns createBuilder3 = mwc.a.createBuilder();
                                                        int i8 = ((mvk) mooVar.get(i6)).d;
                                                        if (!createBuilder3.b.isMutable()) {
                                                            createBuilder3.o();
                                                        }
                                                        mnz mnzVar = createBuilder3.b;
                                                        ((mwc) mnzVar).c = i8;
                                                        if (!mnzVar.isMutable()) {
                                                            createBuilder3.o();
                                                        }
                                                        obj2.getClass();
                                                        ((mwc) createBuilder3.b).d = (String) obj2;
                                                        int C3 = dor.C(((mvk) mooVar.get(i6)).c);
                                                        if (C3 == 0) {
                                                            C3 = 1;
                                                        }
                                                        int i9 = C3 - 2;
                                                        if (i9 != 1) {
                                                            if (i9 != 2) {
                                                                if (i9 != 3) {
                                                                    i4 = 2;
                                                                } else {
                                                                    i4 = 5;
                                                                }
                                                            } else {
                                                                i4 = 4;
                                                            }
                                                        } else {
                                                            i4 = 3;
                                                        }
                                                        if (!createBuilder3.b.isMutable()) {
                                                            createBuilder3.o();
                                                        }
                                                        ((mwc) createBuilder3.b).b = a.H(i4);
                                                        createBuilder2.ae((mwc) createBuilder3.m());
                                                        kehVar.g.a();
                                                    }
                                                    int i10 = mwtVar2.e;
                                                    if (!createBuilder.b.isMutable()) {
                                                        createBuilder.o();
                                                    }
                                                    ((mwe) createBuilder.b).d = i10;
                                                    mvz mvzVar = (mvz) createBuilder2.m();
                                                    if (!createBuilder.b.isMutable()) {
                                                        createBuilder.o();
                                                    }
                                                    mwe mweVar = (mwe) createBuilder.b;
                                                    mvzVar.getClass();
                                                    mweVar.c = mvzVar;
                                                    mweVar.b = 3;
                                                    i6++;
                                                }
                                            }
                                            mwe mweVar2 = (mwe) createBuilder.m();
                                            if (mweVar2 != null) {
                                                kehVar.c.a = mweVar2;
                                            }
                                            kehVar.b((mwt) obj);
                                            kehVar.c();
                                            return;
                                        }
                                        kcs kcsVar = new kcs();
                                        keh kehVar2 = this.a;
                                        kehVar2.j(kehVar2.d, kehVar2.k, kehVar2.h, kcu.l(kehVar2.f));
                                        kehVar2.b.dismissAllowingStateLoss();
                                        kgj.h(kcsVar, kehVar2.d);
                                        return;
                                    }
                                    keh kehVar3 = this.a;
                                    String str7 = kehVar3.l;
                                    mns createBuilder4 = mwe.a.createBuilder();
                                    boolean c = kehVar3.g.c();
                                    Object obj3 = str;
                                    if (c) {
                                        String ax = hgz.ax(str7);
                                        mns createBuilder5 = mwa.a.createBuilder();
                                        if (!createBuilder5.b.isMutable()) {
                                            createBuilder5.o();
                                        }
                                        ((mwa) createBuilder5.b).b = ax;
                                        mwa mwaVar = (mwa) createBuilder5.m();
                                        int i11 = ((mwt) obj3).e;
                                        if (!createBuilder4.b.isMutable()) {
                                            createBuilder4.o();
                                        }
                                        mnz mnzVar2 = createBuilder4.b;
                                        ((mwe) mnzVar2).d = i11;
                                        if (!mnzVar2.isMutable()) {
                                            createBuilder4.o();
                                        }
                                        mwe mweVar3 = (mwe) createBuilder4.b;
                                        mwaVar.getClass();
                                        mweVar3.c = mwaVar;
                                        mweVar3.b = 5;
                                    }
                                    mwe mweVar4 = (mwe) createBuilder4.m();
                                    if (mweVar4 != null) {
                                        kehVar3.c.a = mweVar4;
                                    }
                                    kehVar3.b((mwt) obj3);
                                    kehVar3.c();
                                    return;
                                }
                                kcs kcsVar2 = new kcs();
                                keh kehVar4 = this.a;
                                kehVar4.j(kehVar4.d, kehVar4.k, kehVar4.h, kcu.l(kehVar4.f));
                                kehVar4.b.dismissAllowingStateLoss();
                                kgj.h(kcsVar2, kehVar4.d);
                                return;
                            }
                            this.a.g((mwt) str);
                        }
                    });
                } else {
                    this.j = true;
                    mwt mwtVar2 = (mwt) this.f.g.get(0);
                    View view2 = this.p;
                    if (mwtVar2.g.isEmpty()) {
                        str2 = mwtVar2.f;
                    } else {
                        str2 = mwtVar2.g;
                    }
                    q(view2, str2);
                    int J = mic.J(mwtVar2.i);
                    if (J == 0) {
                        J = 1;
                    }
                    int i4 = J - 2;
                    if (i4 != 1) {
                        if (i4 != 2) {
                            if (i4 != 3) {
                                if (i4 != 4) {
                                    Log.e("SurveyPromptDialogDel", "Error, unknown question type encountered.");
                                } else {
                                    kbq kbqVar = new kbq();
                                    this.g = kbqVar;
                                    kbqVar.b();
                                    final mwt mwtVar3 = (mwt) this.f.g.get(0);
                                    kdt kdtVar = new kdt(this.d);
                                    if (mwtVar3.c == 7) {
                                        mwmVar = (mwm) mwtVar3.d;
                                    } else {
                                        mwmVar = mwm.a;
                                    }
                                    kdtVar.a(mwmVar);
                                    kdtVar.a = new kds() { // from class: kea
                                        @Override // defpackage.kds
                                        public final void a(String str7) {
                                            keh kehVar = keh.this;
                                            kehVar.l = str7;
                                            kbm a3 = kehVar.a();
                                            if (a3 != null) {
                                                pac.Q(hfc.e, a3);
                                            }
                                        }
                                    };
                                    this.q.addView(kdtVar);
                                    n();
                                    f(true);
                                    m(new View.OnClickListener(this) { // from class: kdy
                                        public final /* synthetic */ keh a;

                                        {
                                            this.a = this;
                                        }

                                        /* JADX WARN: Type inference failed for: r13v7, types: [java.lang.CharSequence, java.lang.Object] */
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view22) {
                                            mwl mwlVar2;
                                            int i42;
                                            int i5 = r3;
                                            if (i5 != 0) {
                                                if (i5 != 1) {
                                                    if (i5 != 2) {
                                                        if (i5 != 3) {
                                                            keh kehVar = this.a;
                                                            kbm a3 = kehVar.a();
                                                            int i6 = 0;
                                                            if (a3 != null) {
                                                                ArrayList arrayList = new ArrayList();
                                                                int i7 = 0;
                                                                while (true) {
                                                                    boolean[] zArr = (boolean[]) kehVar.o.b;
                                                                    if (i7 >= zArr.length) {
                                                                        break;
                                                                    }
                                                                    if (zArr[i7]) {
                                                                        arrayList.add(Integer.valueOf(i7));
                                                                    }
                                                                    i7++;
                                                                }
                                                                pac pacVar = hfc.e;
                                                                lgq.j(arrayList);
                                                                pac.Q(pacVar, a3);
                                                            }
                                                            Object obj = mwtVar3;
                                                            icq icqVar = kehVar.o;
                                                            mns createBuilder = mwe.a.createBuilder();
                                                            if (kehVar.g.c()) {
                                                                mns createBuilder2 = mvz.a.createBuilder();
                                                                mwt mwtVar22 = (mwt) obj;
                                                                if (mwtVar22.c == 5) {
                                                                    mwlVar2 = (mwl) mwtVar22.d;
                                                                } else {
                                                                    mwlVar2 = mwl.a;
                                                                }
                                                                mvl mvlVar = mwlVar2.c;
                                                                if (mvlVar == null) {
                                                                    mvlVar = mvl.a;
                                                                }
                                                                moo mooVar = mvlVar.b;
                                                                while (true) {
                                                                    boolean[] zArr2 = (boolean[]) icqVar.b;
                                                                    if (i6 >= zArr2.length) {
                                                                        break;
                                                                    }
                                                                    if (zArr2[i6]) {
                                                                        Object obj2 = ((mvk) mooVar.get(i6)).e;
                                                                        int C2 = dor.C(((mvk) mooVar.get(i6)).c);
                                                                        if (C2 != 0 && C2 == 4 && !TextUtils.isEmpty(icqVar.a)) {
                                                                            obj2 = icqVar.a;
                                                                        }
                                                                        mns createBuilder3 = mwc.a.createBuilder();
                                                                        int i8 = ((mvk) mooVar.get(i6)).d;
                                                                        if (!createBuilder3.b.isMutable()) {
                                                                            createBuilder3.o();
                                                                        }
                                                                        mnz mnzVar = createBuilder3.b;
                                                                        ((mwc) mnzVar).c = i8;
                                                                        if (!mnzVar.isMutable()) {
                                                                            createBuilder3.o();
                                                                        }
                                                                        obj2.getClass();
                                                                        ((mwc) createBuilder3.b).d = (String) obj2;
                                                                        int C3 = dor.C(((mvk) mooVar.get(i6)).c);
                                                                        if (C3 == 0) {
                                                                            C3 = 1;
                                                                        }
                                                                        int i9 = C3 - 2;
                                                                        if (i9 != 1) {
                                                                            if (i9 != 2) {
                                                                                if (i9 != 3) {
                                                                                    i42 = 2;
                                                                                } else {
                                                                                    i42 = 5;
                                                                                }
                                                                            } else {
                                                                                i42 = 4;
                                                                            }
                                                                        } else {
                                                                            i42 = 3;
                                                                        }
                                                                        if (!createBuilder3.b.isMutable()) {
                                                                            createBuilder3.o();
                                                                        }
                                                                        ((mwc) createBuilder3.b).b = a.H(i42);
                                                                        createBuilder2.ae((mwc) createBuilder3.m());
                                                                        kehVar.g.a();
                                                                    }
                                                                    int i10 = mwtVar22.e;
                                                                    if (!createBuilder.b.isMutable()) {
                                                                        createBuilder.o();
                                                                    }
                                                                    ((mwe) createBuilder.b).d = i10;
                                                                    mvz mvzVar = (mvz) createBuilder2.m();
                                                                    if (!createBuilder.b.isMutable()) {
                                                                        createBuilder.o();
                                                                    }
                                                                    mwe mweVar = (mwe) createBuilder.b;
                                                                    mvzVar.getClass();
                                                                    mweVar.c = mvzVar;
                                                                    mweVar.b = 3;
                                                                    i6++;
                                                                }
                                                            }
                                                            mwe mweVar2 = (mwe) createBuilder.m();
                                                            if (mweVar2 != null) {
                                                                kehVar.c.a = mweVar2;
                                                            }
                                                            kehVar.b((mwt) obj);
                                                            kehVar.c();
                                                            return;
                                                        }
                                                        kcs kcsVar = new kcs();
                                                        keh kehVar2 = this.a;
                                                        kehVar2.j(kehVar2.d, kehVar2.k, kehVar2.h, kcu.l(kehVar2.f));
                                                        kehVar2.b.dismissAllowingStateLoss();
                                                        kgj.h(kcsVar, kehVar2.d);
                                                        return;
                                                    }
                                                    keh kehVar3 = this.a;
                                                    String str7 = kehVar3.l;
                                                    mns createBuilder4 = mwe.a.createBuilder();
                                                    boolean c = kehVar3.g.c();
                                                    Object obj3 = mwtVar3;
                                                    if (c) {
                                                        String ax = hgz.ax(str7);
                                                        mns createBuilder5 = mwa.a.createBuilder();
                                                        if (!createBuilder5.b.isMutable()) {
                                                            createBuilder5.o();
                                                        }
                                                        ((mwa) createBuilder5.b).b = ax;
                                                        mwa mwaVar = (mwa) createBuilder5.m();
                                                        int i11 = ((mwt) obj3).e;
                                                        if (!createBuilder4.b.isMutable()) {
                                                            createBuilder4.o();
                                                        }
                                                        mnz mnzVar2 = createBuilder4.b;
                                                        ((mwe) mnzVar2).d = i11;
                                                        if (!mnzVar2.isMutable()) {
                                                            createBuilder4.o();
                                                        }
                                                        mwe mweVar3 = (mwe) createBuilder4.b;
                                                        mwaVar.getClass();
                                                        mweVar3.c = mwaVar;
                                                        mweVar3.b = 5;
                                                    }
                                                    mwe mweVar4 = (mwe) createBuilder4.m();
                                                    if (mweVar4 != null) {
                                                        kehVar3.c.a = mweVar4;
                                                    }
                                                    kehVar3.b((mwt) obj3);
                                                    kehVar3.c();
                                                    return;
                                                }
                                                kcs kcsVar2 = new kcs();
                                                keh kehVar4 = this.a;
                                                kehVar4.j(kehVar4.d, kehVar4.k, kehVar4.h, kcu.l(kehVar4.f));
                                                kehVar4.b.dismissAllowingStateLoss();
                                                kgj.h(kcsVar2, kehVar4.d);
                                                return;
                                            }
                                            this.a.g((mwt) mwtVar3);
                                        }
                                    }, str);
                                    ImageButton imageButton2 = (ImageButton) this.p.findViewById(R.id.survey_close_button);
                                    imageButton2.setImageDrawable(kgj.p(this.d));
                                    imageButton2.setOnClickListener(new View.OnClickListener(this) { // from class: kdy
                                        public final /* synthetic */ keh a;

                                        {
                                            this.a = this;
                                        }

                                        /* JADX WARN: Type inference failed for: r13v7, types: [java.lang.CharSequence, java.lang.Object] */
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view22) {
                                            mwl mwlVar2;
                                            int i42;
                                            int i5 = r3;
                                            if (i5 != 0) {
                                                if (i5 != 1) {
                                                    if (i5 != 2) {
                                                        if (i5 != 3) {
                                                            keh kehVar = this.a;
                                                            kbm a3 = kehVar.a();
                                                            int i6 = 0;
                                                            if (a3 != null) {
                                                                ArrayList arrayList = new ArrayList();
                                                                int i7 = 0;
                                                                while (true) {
                                                                    boolean[] zArr = (boolean[]) kehVar.o.b;
                                                                    if (i7 >= zArr.length) {
                                                                        break;
                                                                    }
                                                                    if (zArr[i7]) {
                                                                        arrayList.add(Integer.valueOf(i7));
                                                                    }
                                                                    i7++;
                                                                }
                                                                pac pacVar = hfc.e;
                                                                lgq.j(arrayList);
                                                                pac.Q(pacVar, a3);
                                                            }
                                                            Object obj = str;
                                                            icq icqVar = kehVar.o;
                                                            mns createBuilder = mwe.a.createBuilder();
                                                            if (kehVar.g.c()) {
                                                                mns createBuilder2 = mvz.a.createBuilder();
                                                                mwt mwtVar22 = (mwt) obj;
                                                                if (mwtVar22.c == 5) {
                                                                    mwlVar2 = (mwl) mwtVar22.d;
                                                                } else {
                                                                    mwlVar2 = mwl.a;
                                                                }
                                                                mvl mvlVar = mwlVar2.c;
                                                                if (mvlVar == null) {
                                                                    mvlVar = mvl.a;
                                                                }
                                                                moo mooVar = mvlVar.b;
                                                                while (true) {
                                                                    boolean[] zArr2 = (boolean[]) icqVar.b;
                                                                    if (i6 >= zArr2.length) {
                                                                        break;
                                                                    }
                                                                    if (zArr2[i6]) {
                                                                        Object obj2 = ((mvk) mooVar.get(i6)).e;
                                                                        int C2 = dor.C(((mvk) mooVar.get(i6)).c);
                                                                        if (C2 != 0 && C2 == 4 && !TextUtils.isEmpty(icqVar.a)) {
                                                                            obj2 = icqVar.a;
                                                                        }
                                                                        mns createBuilder3 = mwc.a.createBuilder();
                                                                        int i8 = ((mvk) mooVar.get(i6)).d;
                                                                        if (!createBuilder3.b.isMutable()) {
                                                                            createBuilder3.o();
                                                                        }
                                                                        mnz mnzVar = createBuilder3.b;
                                                                        ((mwc) mnzVar).c = i8;
                                                                        if (!mnzVar.isMutable()) {
                                                                            createBuilder3.o();
                                                                        }
                                                                        obj2.getClass();
                                                                        ((mwc) createBuilder3.b).d = (String) obj2;
                                                                        int C3 = dor.C(((mvk) mooVar.get(i6)).c);
                                                                        if (C3 == 0) {
                                                                            C3 = 1;
                                                                        }
                                                                        int i9 = C3 - 2;
                                                                        if (i9 != 1) {
                                                                            if (i9 != 2) {
                                                                                if (i9 != 3) {
                                                                                    i42 = 2;
                                                                                } else {
                                                                                    i42 = 5;
                                                                                }
                                                                            } else {
                                                                                i42 = 4;
                                                                            }
                                                                        } else {
                                                                            i42 = 3;
                                                                        }
                                                                        if (!createBuilder3.b.isMutable()) {
                                                                            createBuilder3.o();
                                                                        }
                                                                        ((mwc) createBuilder3.b).b = a.H(i42);
                                                                        createBuilder2.ae((mwc) createBuilder3.m());
                                                                        kehVar.g.a();
                                                                    }
                                                                    int i10 = mwtVar22.e;
                                                                    if (!createBuilder.b.isMutable()) {
                                                                        createBuilder.o();
                                                                    }
                                                                    ((mwe) createBuilder.b).d = i10;
                                                                    mvz mvzVar = (mvz) createBuilder2.m();
                                                                    if (!createBuilder.b.isMutable()) {
                                                                        createBuilder.o();
                                                                    }
                                                                    mwe mweVar = (mwe) createBuilder.b;
                                                                    mvzVar.getClass();
                                                                    mweVar.c = mvzVar;
                                                                    mweVar.b = 3;
                                                                    i6++;
                                                                }
                                                            }
                                                            mwe mweVar2 = (mwe) createBuilder.m();
                                                            if (mweVar2 != null) {
                                                                kehVar.c.a = mweVar2;
                                                            }
                                                            kehVar.b((mwt) obj);
                                                            kehVar.c();
                                                            return;
                                                        }
                                                        kcs kcsVar = new kcs();
                                                        keh kehVar2 = this.a;
                                                        kehVar2.j(kehVar2.d, kehVar2.k, kehVar2.h, kcu.l(kehVar2.f));
                                                        kehVar2.b.dismissAllowingStateLoss();
                                                        kgj.h(kcsVar, kehVar2.d);
                                                        return;
                                                    }
                                                    keh kehVar3 = this.a;
                                                    String str7 = kehVar3.l;
                                                    mns createBuilder4 = mwe.a.createBuilder();
                                                    boolean c = kehVar3.g.c();
                                                    Object obj3 = str;
                                                    if (c) {
                                                        String ax = hgz.ax(str7);
                                                        mns createBuilder5 = mwa.a.createBuilder();
                                                        if (!createBuilder5.b.isMutable()) {
                                                            createBuilder5.o();
                                                        }
                                                        ((mwa) createBuilder5.b).b = ax;
                                                        mwa mwaVar = (mwa) createBuilder5.m();
                                                        int i11 = ((mwt) obj3).e;
                                                        if (!createBuilder4.b.isMutable()) {
                                                            createBuilder4.o();
                                                        }
                                                        mnz mnzVar2 = createBuilder4.b;
                                                        ((mwe) mnzVar2).d = i11;
                                                        if (!mnzVar2.isMutable()) {
                                                            createBuilder4.o();
                                                        }
                                                        mwe mweVar3 = (mwe) createBuilder4.b;
                                                        mwaVar.getClass();
                                                        mweVar3.c = mwaVar;
                                                        mweVar3.b = 5;
                                                    }
                                                    mwe mweVar4 = (mwe) createBuilder4.m();
                                                    if (mweVar4 != null) {
                                                        kehVar3.c.a = mweVar4;
                                                    }
                                                    kehVar3.b((mwt) obj3);
                                                    kehVar3.c();
                                                    return;
                                                }
                                                kcs kcsVar2 = new kcs();
                                                keh kehVar4 = this.a;
                                                kehVar4.j(kehVar4.d, kehVar4.k, kehVar4.h, kcu.l(kehVar4.f));
                                                kehVar4.b.dismissAllowingStateLoss();
                                                kgj.h(kcsVar2, kehVar4.d);
                                                return;
                                            }
                                            this.a.g((mwt) str);
                                        }
                                    });
                                }
                            } else {
                                kbq kbqVar2 = new kbq();
                                this.g = kbqVar2;
                                kbqVar2.b();
                                final mwt mwtVar4 = (mwt) this.f.g.get(0);
                                ket ketVar = new ket(this.d);
                                if (mwtVar4.c == 6) {
                                    mwvVar = (mwv) mwtVar4.d;
                                } else {
                                    mwvVar = mwv.a;
                                }
                                ketVar.d(mwvVar);
                                ketVar.a = new kes() { // from class: kdw
                                    @Override // defpackage.kes
                                    public final void a(int i5) {
                                        keh kehVar = keh.this;
                                        if (kehVar.b.getActivity() == null) {
                                            return;
                                        }
                                        kbm a3 = kehVar.a();
                                        if (a3 != null) {
                                            pac.Q(hfc.e, a3);
                                        }
                                        mwt mwtVar5 = mwtVar4;
                                        mns createBuilder = mwe.a.createBuilder();
                                        String num = Integer.toString(i5);
                                        if (kehVar.g.c()) {
                                            mns createBuilder2 = mwc.a.createBuilder();
                                            if (!createBuilder2.b.isMutable()) {
                                                createBuilder2.o();
                                            }
                                            mnz mnzVar = createBuilder2.b;
                                            ((mwc) mnzVar).c = i5;
                                            if (!mnzVar.isMutable()) {
                                                createBuilder2.o();
                                            }
                                            mnz mnzVar2 = createBuilder2.b;
                                            num.getClass();
                                            ((mwc) mnzVar2).d = num;
                                            if (!mnzVar2.isMutable()) {
                                                createBuilder2.o();
                                            }
                                            ((mwc) createBuilder2.b).b = a.H(3);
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
                                            int i6 = mwtVar5.e;
                                            if (!createBuilder.b.isMutable()) {
                                                createBuilder.o();
                                            }
                                            mnz mnzVar3 = createBuilder.b;
                                            ((mwe) mnzVar3).d = i6;
                                            if (!mnzVar3.isMutable()) {
                                                createBuilder.o();
                                            }
                                            mwe mweVar = (mwe) createBuilder.b;
                                            mwbVar2.getClass();
                                            mweVar.c = mwbVar2;
                                            mweVar.b = 4;
                                            if (num != null) {
                                                long j = kcu.a;
                                            }
                                        }
                                        mwe mweVar2 = (mwe) createBuilder.m();
                                        if (mweVar2 != null) {
                                            kehVar.c.a = mweVar2;
                                        }
                                        kehVar.b(mwtVar5);
                                        kgj kgjVar3 = kcr.c;
                                        Context context4 = kcr.b;
                                        kcr.d();
                                        if (kehVar.m <= 1) {
                                            int b = new nze(null).b(keh.a, kehVar.f.g.size(), i5, mwtVar5);
                                            if (b == -1) {
                                                kehVar.m = 1;
                                            } else {
                                                int i7 = b - 1;
                                                if (i7 == kehVar.f.g.size()) {
                                                    b = i7;
                                                }
                                                kehVar.m = b;
                                            }
                                        }
                                        kehVar.c();
                                    }
                                };
                                this.q.addView(ketVar);
                                n();
                                this.q.findViewById(R.id.survey_next).setVisibility(8);
                                ImageButton imageButton3 = (ImageButton) this.p.findViewById(R.id.survey_close_button);
                                imageButton3.setImageDrawable(kgj.p(this.d));
                                imageButton3.setOnClickListener(new keb(this, (LinearLayout) ketVar, str, 0));
                            }
                        } else {
                            kbq kbqVar3 = new kbq();
                            this.g = kbqVar3;
                            kbqVar3.b();
                            final mwt mwtVar5 = (mwt) this.f.g.get(0);
                            kdl kdlVar = new kdl(this.d);
                            kdlVar.c = new kdk() { // from class: kec
                                @Override // defpackage.kdk
                                public final void a(icq icqVar) {
                                    keh kehVar = keh.this;
                                    if (!icqVar.d()) {
                                        kehVar.f(false);
                                        return;
                                    }
                                    kehVar.o = icqVar;
                                    kehVar.g.a();
                                    kehVar.f(true);
                                }
                            };
                            if (mwtVar5.c == 5) {
                                mwlVar = (mwl) mwtVar5.d;
                            } else {
                                mwlVar = mwl.a;
                            }
                            kdlVar.a(mwlVar, null);
                            this.q.addView(kdlVar);
                            n();
                            m(new View.OnClickListener(this) { // from class: kdy
                                public final /* synthetic */ keh a;

                                {
                                    this.a = this;
                                }

                                /* JADX WARN: Type inference failed for: r13v7, types: [java.lang.CharSequence, java.lang.Object] */
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view22) {
                                    mwl mwlVar2;
                                    int i42;
                                    int i5 = r3;
                                    if (i5 != 0) {
                                        if (i5 != 1) {
                                            if (i5 != 2) {
                                                if (i5 != 3) {
                                                    keh kehVar = this.a;
                                                    kbm a3 = kehVar.a();
                                                    int i6 = 0;
                                                    if (a3 != null) {
                                                        ArrayList arrayList = new ArrayList();
                                                        int i7 = 0;
                                                        while (true) {
                                                            boolean[] zArr = (boolean[]) kehVar.o.b;
                                                            if (i7 >= zArr.length) {
                                                                break;
                                                            }
                                                            if (zArr[i7]) {
                                                                arrayList.add(Integer.valueOf(i7));
                                                            }
                                                            i7++;
                                                        }
                                                        pac pacVar = hfc.e;
                                                        lgq.j(arrayList);
                                                        pac.Q(pacVar, a3);
                                                    }
                                                    Object obj = mwtVar5;
                                                    icq icqVar = kehVar.o;
                                                    mns createBuilder = mwe.a.createBuilder();
                                                    if (kehVar.g.c()) {
                                                        mns createBuilder2 = mvz.a.createBuilder();
                                                        mwt mwtVar22 = (mwt) obj;
                                                        if (mwtVar22.c == 5) {
                                                            mwlVar2 = (mwl) mwtVar22.d;
                                                        } else {
                                                            mwlVar2 = mwl.a;
                                                        }
                                                        mvl mvlVar = mwlVar2.c;
                                                        if (mvlVar == null) {
                                                            mvlVar = mvl.a;
                                                        }
                                                        moo mooVar = mvlVar.b;
                                                        while (true) {
                                                            boolean[] zArr2 = (boolean[]) icqVar.b;
                                                            if (i6 >= zArr2.length) {
                                                                break;
                                                            }
                                                            if (zArr2[i6]) {
                                                                Object obj2 = ((mvk) mooVar.get(i6)).e;
                                                                int C2 = dor.C(((mvk) mooVar.get(i6)).c);
                                                                if (C2 != 0 && C2 == 4 && !TextUtils.isEmpty(icqVar.a)) {
                                                                    obj2 = icqVar.a;
                                                                }
                                                                mns createBuilder3 = mwc.a.createBuilder();
                                                                int i8 = ((mvk) mooVar.get(i6)).d;
                                                                if (!createBuilder3.b.isMutable()) {
                                                                    createBuilder3.o();
                                                                }
                                                                mnz mnzVar = createBuilder3.b;
                                                                ((mwc) mnzVar).c = i8;
                                                                if (!mnzVar.isMutable()) {
                                                                    createBuilder3.o();
                                                                }
                                                                obj2.getClass();
                                                                ((mwc) createBuilder3.b).d = (String) obj2;
                                                                int C3 = dor.C(((mvk) mooVar.get(i6)).c);
                                                                if (C3 == 0) {
                                                                    C3 = 1;
                                                                }
                                                                int i9 = C3 - 2;
                                                                if (i9 != 1) {
                                                                    if (i9 != 2) {
                                                                        if (i9 != 3) {
                                                                            i42 = 2;
                                                                        } else {
                                                                            i42 = 5;
                                                                        }
                                                                    } else {
                                                                        i42 = 4;
                                                                    }
                                                                } else {
                                                                    i42 = 3;
                                                                }
                                                                if (!createBuilder3.b.isMutable()) {
                                                                    createBuilder3.o();
                                                                }
                                                                ((mwc) createBuilder3.b).b = a.H(i42);
                                                                createBuilder2.ae((mwc) createBuilder3.m());
                                                                kehVar.g.a();
                                                            }
                                                            int i10 = mwtVar22.e;
                                                            if (!createBuilder.b.isMutable()) {
                                                                createBuilder.o();
                                                            }
                                                            ((mwe) createBuilder.b).d = i10;
                                                            mvz mvzVar = (mvz) createBuilder2.m();
                                                            if (!createBuilder.b.isMutable()) {
                                                                createBuilder.o();
                                                            }
                                                            mwe mweVar = (mwe) createBuilder.b;
                                                            mvzVar.getClass();
                                                            mweVar.c = mvzVar;
                                                            mweVar.b = 3;
                                                            i6++;
                                                        }
                                                    }
                                                    mwe mweVar2 = (mwe) createBuilder.m();
                                                    if (mweVar2 != null) {
                                                        kehVar.c.a = mweVar2;
                                                    }
                                                    kehVar.b((mwt) obj);
                                                    kehVar.c();
                                                    return;
                                                }
                                                kcs kcsVar = new kcs();
                                                keh kehVar2 = this.a;
                                                kehVar2.j(kehVar2.d, kehVar2.k, kehVar2.h, kcu.l(kehVar2.f));
                                                kehVar2.b.dismissAllowingStateLoss();
                                                kgj.h(kcsVar, kehVar2.d);
                                                return;
                                            }
                                            keh kehVar3 = this.a;
                                            String str7 = kehVar3.l;
                                            mns createBuilder4 = mwe.a.createBuilder();
                                            boolean c = kehVar3.g.c();
                                            Object obj3 = mwtVar5;
                                            if (c) {
                                                String ax = hgz.ax(str7);
                                                mns createBuilder5 = mwa.a.createBuilder();
                                                if (!createBuilder5.b.isMutable()) {
                                                    createBuilder5.o();
                                                }
                                                ((mwa) createBuilder5.b).b = ax;
                                                mwa mwaVar = (mwa) createBuilder5.m();
                                                int i11 = ((mwt) obj3).e;
                                                if (!createBuilder4.b.isMutable()) {
                                                    createBuilder4.o();
                                                }
                                                mnz mnzVar2 = createBuilder4.b;
                                                ((mwe) mnzVar2).d = i11;
                                                if (!mnzVar2.isMutable()) {
                                                    createBuilder4.o();
                                                }
                                                mwe mweVar3 = (mwe) createBuilder4.b;
                                                mwaVar.getClass();
                                                mweVar3.c = mwaVar;
                                                mweVar3.b = 5;
                                            }
                                            mwe mweVar4 = (mwe) createBuilder4.m();
                                            if (mweVar4 != null) {
                                                kehVar3.c.a = mweVar4;
                                            }
                                            kehVar3.b((mwt) obj3);
                                            kehVar3.c();
                                            return;
                                        }
                                        kcs kcsVar2 = new kcs();
                                        keh kehVar4 = this.a;
                                        kehVar4.j(kehVar4.d, kehVar4.k, kehVar4.h, kcu.l(kehVar4.f));
                                        kehVar4.b.dismissAllowingStateLoss();
                                        kgj.h(kcsVar2, kehVar4.d);
                                        return;
                                    }
                                    this.a.g((mwt) mwtVar5);
                                }
                            }, str);
                            ImageButton imageButton4 = (ImageButton) this.p.findViewById(R.id.survey_close_button);
                            imageButton4.setImageDrawable(kgj.p(this.d));
                            imageButton4.setOnClickListener(new keb(this, (Object) kdlVar, str, 3));
                        }
                    } else {
                        kbq kbqVar4 = new kbq();
                        this.g = kbqVar4;
                        kbqVar4.b();
                        final mwt mwtVar6 = (mwt) this.f.g.get(0);
                        kff kffVar = new kff(this.d);
                        kffVar.a = new kfe() { // from class: kdx
                            @Override // defpackage.kfe
                            public final void a(oa oaVar) {
                                keh kehVar = keh.this;
                                kehVar.n = oaVar;
                                kbm a3 = kehVar.a();
                                if (a3 != null) {
                                    pac.Q(hfc.e, a3);
                                }
                                if (oaVar.b == 4) {
                                    kehVar.f(true);
                                } else {
                                    kehVar.g(mwtVar6);
                                }
                            }
                        };
                        if (mwtVar6.c == 4) {
                            mxdVar = (mxd) mwtVar6.d;
                        } else {
                            mxdVar = mxd.a;
                        }
                        kffVar.a(mxdVar);
                        this.q.addView(kffVar);
                        n();
                        m(new View.OnClickListener(this) { // from class: kdy
                            public final /* synthetic */ keh a;

                            {
                                this.a = this;
                            }

                            /* JADX WARN: Type inference failed for: r13v7, types: [java.lang.CharSequence, java.lang.Object] */
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view22) {
                                mwl mwlVar2;
                                int i42;
                                int i5 = r3;
                                if (i5 != 0) {
                                    if (i5 != 1) {
                                        if (i5 != 2) {
                                            if (i5 != 3) {
                                                keh kehVar = this.a;
                                                kbm a3 = kehVar.a();
                                                int i6 = 0;
                                                if (a3 != null) {
                                                    ArrayList arrayList = new ArrayList();
                                                    int i7 = 0;
                                                    while (true) {
                                                        boolean[] zArr = (boolean[]) kehVar.o.b;
                                                        if (i7 >= zArr.length) {
                                                            break;
                                                        }
                                                        if (zArr[i7]) {
                                                            arrayList.add(Integer.valueOf(i7));
                                                        }
                                                        i7++;
                                                    }
                                                    pac pacVar = hfc.e;
                                                    lgq.j(arrayList);
                                                    pac.Q(pacVar, a3);
                                                }
                                                Object obj = mwtVar6;
                                                icq icqVar = kehVar.o;
                                                mns createBuilder = mwe.a.createBuilder();
                                                if (kehVar.g.c()) {
                                                    mns createBuilder2 = mvz.a.createBuilder();
                                                    mwt mwtVar22 = (mwt) obj;
                                                    if (mwtVar22.c == 5) {
                                                        mwlVar2 = (mwl) mwtVar22.d;
                                                    } else {
                                                        mwlVar2 = mwl.a;
                                                    }
                                                    mvl mvlVar = mwlVar2.c;
                                                    if (mvlVar == null) {
                                                        mvlVar = mvl.a;
                                                    }
                                                    moo mooVar = mvlVar.b;
                                                    while (true) {
                                                        boolean[] zArr2 = (boolean[]) icqVar.b;
                                                        if (i6 >= zArr2.length) {
                                                            break;
                                                        }
                                                        if (zArr2[i6]) {
                                                            Object obj2 = ((mvk) mooVar.get(i6)).e;
                                                            int C2 = dor.C(((mvk) mooVar.get(i6)).c);
                                                            if (C2 != 0 && C2 == 4 && !TextUtils.isEmpty(icqVar.a)) {
                                                                obj2 = icqVar.a;
                                                            }
                                                            mns createBuilder3 = mwc.a.createBuilder();
                                                            int i8 = ((mvk) mooVar.get(i6)).d;
                                                            if (!createBuilder3.b.isMutable()) {
                                                                createBuilder3.o();
                                                            }
                                                            mnz mnzVar = createBuilder3.b;
                                                            ((mwc) mnzVar).c = i8;
                                                            if (!mnzVar.isMutable()) {
                                                                createBuilder3.o();
                                                            }
                                                            obj2.getClass();
                                                            ((mwc) createBuilder3.b).d = (String) obj2;
                                                            int C3 = dor.C(((mvk) mooVar.get(i6)).c);
                                                            if (C3 == 0) {
                                                                C3 = 1;
                                                            }
                                                            int i9 = C3 - 2;
                                                            if (i9 != 1) {
                                                                if (i9 != 2) {
                                                                    if (i9 != 3) {
                                                                        i42 = 2;
                                                                    } else {
                                                                        i42 = 5;
                                                                    }
                                                                } else {
                                                                    i42 = 4;
                                                                }
                                                            } else {
                                                                i42 = 3;
                                                            }
                                                            if (!createBuilder3.b.isMutable()) {
                                                                createBuilder3.o();
                                                            }
                                                            ((mwc) createBuilder3.b).b = a.H(i42);
                                                            createBuilder2.ae((mwc) createBuilder3.m());
                                                            kehVar.g.a();
                                                        }
                                                        int i10 = mwtVar22.e;
                                                        if (!createBuilder.b.isMutable()) {
                                                            createBuilder.o();
                                                        }
                                                        ((mwe) createBuilder.b).d = i10;
                                                        mvz mvzVar = (mvz) createBuilder2.m();
                                                        if (!createBuilder.b.isMutable()) {
                                                            createBuilder.o();
                                                        }
                                                        mwe mweVar = (mwe) createBuilder.b;
                                                        mvzVar.getClass();
                                                        mweVar.c = mvzVar;
                                                        mweVar.b = 3;
                                                        i6++;
                                                    }
                                                }
                                                mwe mweVar2 = (mwe) createBuilder.m();
                                                if (mweVar2 != null) {
                                                    kehVar.c.a = mweVar2;
                                                }
                                                kehVar.b((mwt) obj);
                                                kehVar.c();
                                                return;
                                            }
                                            kcs kcsVar = new kcs();
                                            keh kehVar2 = this.a;
                                            kehVar2.j(kehVar2.d, kehVar2.k, kehVar2.h, kcu.l(kehVar2.f));
                                            kehVar2.b.dismissAllowingStateLoss();
                                            kgj.h(kcsVar, kehVar2.d);
                                            return;
                                        }
                                        keh kehVar3 = this.a;
                                        String str7 = kehVar3.l;
                                        mns createBuilder4 = mwe.a.createBuilder();
                                        boolean c = kehVar3.g.c();
                                        Object obj3 = mwtVar6;
                                        if (c) {
                                            String ax = hgz.ax(str7);
                                            mns createBuilder5 = mwa.a.createBuilder();
                                            if (!createBuilder5.b.isMutable()) {
                                                createBuilder5.o();
                                            }
                                            ((mwa) createBuilder5.b).b = ax;
                                            mwa mwaVar = (mwa) createBuilder5.m();
                                            int i11 = ((mwt) obj3).e;
                                            if (!createBuilder4.b.isMutable()) {
                                                createBuilder4.o();
                                            }
                                            mnz mnzVar2 = createBuilder4.b;
                                            ((mwe) mnzVar2).d = i11;
                                            if (!mnzVar2.isMutable()) {
                                                createBuilder4.o();
                                            }
                                            mwe mweVar3 = (mwe) createBuilder4.b;
                                            mwaVar.getClass();
                                            mweVar3.c = mwaVar;
                                            mweVar3.b = 5;
                                        }
                                        mwe mweVar4 = (mwe) createBuilder4.m();
                                        if (mweVar4 != null) {
                                            kehVar3.c.a = mweVar4;
                                        }
                                        kehVar3.b((mwt) obj3);
                                        kehVar3.c();
                                        return;
                                    }
                                    kcs kcsVar2 = new kcs();
                                    keh kehVar4 = this.a;
                                    kehVar4.j(kehVar4.d, kehVar4.k, kehVar4.h, kcu.l(kehVar4.f));
                                    kehVar4.b.dismissAllowingStateLoss();
                                    kgj.h(kcsVar2, kehVar4.d);
                                    return;
                                }
                                this.a.g((mwt) mwtVar6);
                            }
                        }, str);
                        ImageButton imageButton5 = (ImageButton) this.p.findViewById(R.id.survey_close_button);
                        imageButton5.setImageDrawable(kgj.p(this.d));
                        imageButton5.setOnClickListener(new keb(this, (LinearLayout) kffVar, str, 1));
                    }
                }
                kcp kcpVar = new kcp() { // from class: kdz
                    @Override // defpackage.kcp
                    public final void a() {
                        kcs kcsVar = new kcs();
                        keh kehVar = keh.this;
                        Activity activity = kehVar.e;
                        boolean z = activity instanceof ah;
                        String str7 = str;
                        if (z) {
                            bd bj = ((ah) activity).bj();
                            SystemInfoDialogFragment systemInfoDialogFragment = new SystemInfoDialogFragment();
                            Bundle bundle = new Bundle(2);
                            bundle.putString("EXTRA_ACCOUNT_NAME", str7);
                            bundle.putBundle("EXTRA_PSD_BUNDLE", kcu.b(kehVar.c.c));
                            systemInfoDialogFragment.aa(bundle);
                            systemInfoDialogFragment.o(bj, "com.google.android.libraries.surveys.internal.view.SystemInfoDialogFragment");
                            bj.aa();
                        } else {
                            FragmentTransaction beginTransaction = activity.getFragmentManager().beginTransaction();
                            PlatformSystemInfoDialogFragment platformSystemInfoDialogFragment = new PlatformSystemInfoDialogFragment();
                            Bundle bundle2 = new Bundle(2);
                            bundle2.putString("EXTRA_ACCOUNT_NAME", str7);
                            bundle2.putBundle("EXTRA_PSD_BUNDLE", kcu.b(kehVar.c.c));
                            platformSystemInfoDialogFragment.setArguments(bundle2);
                            beginTransaction.add(platformSystemInfoDialogFragment, "com.google.android.libraries.surveys.internal.view.PlatformSystemInfoDialogFragment");
                            beginTransaction.commitAllowingStateLoss();
                        }
                        kgj.g(kcsVar, kehVar.d);
                    }
                };
                mwk mwkVar5 = this.f.i;
                if (mwkVar5 == null) {
                    mwkVar5 = mwk.a;
                }
                if ((mwkVar5.b & 1) != 0) {
                    mwk mwkVar6 = this.f.i;
                    if (mwkVar6 == null) {
                        mwkVar6 = mwk.a;
                    }
                    if (mwkVar6.c.length() > 0) {
                        mwk mwkVar7 = this.f.i;
                        if (mwkVar7 == null) {
                            mwkVar7 = mwk.a;
                        }
                        str3 = mwkVar7.c;
                        mwkVar = this.f.i;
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
                                mwk mwkVar8 = this.f.i;
                                if (mwkVar8 == null) {
                                    mwkVar8 = mwk.a;
                                }
                                str4 = mwkVar8.d;
                                mwkVar3 = this.f.i;
                                if (mwkVar3 == null) {
                                    mwkVar4 = mwk.a;
                                } else {
                                    mwkVar4 = mwkVar3;
                                }
                                if ((4 & mwkVar4.b) != 0) {
                                    if (mwkVar3 == null) {
                                        mwkVar3 = mwk.a;
                                    }
                                    if (mwkVar3.e.length() > 0) {
                                        mwk mwkVar9 = this.f.i;
                                        if (mwkVar9 == null) {
                                            mwkVar9 = mwk.a;
                                        }
                                        str5 = mwkVar9.e;
                                    }
                                }
                                kgj.m(this.b.getActivity(), (TextView) this.p.findViewById(R.id.survey_legal_text), str, str3, str4, str5, kcpVar);
                                this.p.setOnKeyListener(new View.OnKeyListener() { // from class: ked
                                    @Override // android.view.View.OnKeyListener
                                    public final boolean onKey(View view3, int i5, KeyEvent keyEvent) {
                                        if (i5 == 4) {
                                            keh kehVar = keh.this;
                                            kehVar.j(kehVar.d, kehVar.k, kehVar.h, kcu.l(kehVar.f));
                                            kehVar.b.dismissAllowingStateLoss();
                                            if (kehVar.j) {
                                                return true;
                                            }
                                            return false;
                                        }
                                        return false;
                                    }
                                });
                                this.p.setOnTouchListener(new View.OnTouchListener() { // from class: kee
                                    @Override // android.view.View.OnTouchListener
                                    public final boolean onTouch(View view3, MotionEvent motionEvent) {
                                        if (motionEvent.getAction() == 1) {
                                            view3.performClick();
                                        }
                                        return true;
                                    }
                                });
                                return this.p;
                            }
                        }
                        str4 = null;
                        mwkVar3 = this.f.i;
                        if (mwkVar3 == null) {
                        }
                        if ((4 & mwkVar4.b) != 0) {
                        }
                        kgj.m(this.b.getActivity(), (TextView) this.p.findViewById(R.id.survey_legal_text), str, str3, str4, str5, kcpVar);
                        this.p.setOnKeyListener(new View.OnKeyListener() { // from class: ked
                            @Override // android.view.View.OnKeyListener
                            public final boolean onKey(View view3, int i5, KeyEvent keyEvent) {
                                if (i5 == 4) {
                                    keh kehVar = keh.this;
                                    kehVar.j(kehVar.d, kehVar.k, kehVar.h, kcu.l(kehVar.f));
                                    kehVar.b.dismissAllowingStateLoss();
                                    if (kehVar.j) {
                                        return true;
                                    }
                                    return false;
                                }
                                return false;
                            }
                        });
                        this.p.setOnTouchListener(new View.OnTouchListener() { // from class: kee
                            @Override // android.view.View.OnTouchListener
                            public final boolean onTouch(View view3, MotionEvent motionEvent) {
                                if (motionEvent.getAction() == 1) {
                                    view3.performClick();
                                }
                                return true;
                            }
                        });
                        return this.p;
                    }
                }
                str3 = null;
                mwkVar = this.f.i;
                if (mwkVar != null) {
                }
                if ((mwkVar2.b & 2) != 0) {
                }
                str4 = null;
                mwkVar3 = this.f.i;
                if (mwkVar3 == null) {
                }
                if ((4 & mwkVar4.b) != 0) {
                }
                kgj.m(this.b.getActivity(), (TextView) this.p.findViewById(R.id.survey_legal_text), str, str3, str4, str5, kcpVar);
                this.p.setOnKeyListener(new View.OnKeyListener() { // from class: ked
                    @Override // android.view.View.OnKeyListener
                    public final boolean onKey(View view3, int i5, KeyEvent keyEvent) {
                        if (i5 == 4) {
                            keh kehVar = keh.this;
                            kehVar.j(kehVar.d, kehVar.k, kehVar.h, kcu.l(kehVar.f));
                            kehVar.b.dismissAllowingStateLoss();
                            if (kehVar.j) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }
                });
                this.p.setOnTouchListener(new View.OnTouchListener() { // from class: kee
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view3, MotionEvent motionEvent) {
                        if (motionEvent.getAction() == 1) {
                            view3.performClick();
                        }
                        return true;
                    }
                });
                return this.p;
            }
            h();
            return this.p;
        }
        Log.e("SurveyPromptDialogDel", "Required EXTRAS not found in the intent, bailing out.");
        return null;
    }
}
