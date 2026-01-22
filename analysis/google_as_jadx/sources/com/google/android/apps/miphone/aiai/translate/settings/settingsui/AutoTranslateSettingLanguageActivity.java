package com.google.android.apps.miphone.aiai.translate.settings.settingsui;

import android.app.ActionBar;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import com.google.android.apps.miphone.aiai.translate.settings.settingsui.AutoTranslateSettingLanguageActivity;
import com.google.android.as.R;
import com.google.android.libraries.barhopper.Barcode;
import j$.util.Optional;
/* compiled from: PG */
/* loaded from: classes.dex */
public class AutoTranslateSettingLanguageActivity extends guc implements gtt {
    public static final lph p = fmg.a;
    public String A;
    public String B;
    public acg q;
    public Optional r;
    public grr s;
    public Optional t;
    public eqg u;
    public int v = 0;
    public gut w = null;
    public String x;
    public String y;
    public String z;

    private final boolean A() {
        if (!z() && !B()) {
            return false;
        }
        return true;
    }

    private final boolean B() {
        int i = this.v;
        if (i != 4 && i != 5) {
            return false;
        }
        return true;
    }

    private final boolean C() {
        int i = this.v;
        if (i != 7 && i != 6) {
            return false;
        }
        return true;
    }

    private static final boolean D(gsf gsfVar) {
        int i = gsfVar.b;
        if (!gvo.d(i) && i != 2) {
            return false;
        }
        return true;
    }

    private final void w() {
        if (A()) {
            finishAndRemoveTask();
        } else {
            finishAfterTransition();
        }
    }

    private final void x() {
        setResult(0);
        if (A()) {
            this.w.b();
        }
    }

    private final boolean y() {
        if (!TextUtils.isEmpty(this.B)) {
            return true;
        }
        return false;
    }

    private final boolean z() {
        int i = this.v;
        if (i != 2 && i != 3) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [cji, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v19, types: [cji, java.lang.Object] */
    @Override // defpackage.gtt
    public final void c(gsf gsfVar) {
        boolean z;
        int i;
        boolean z2 = true;
        if (gsfVar != null) {
            z = true;
        } else {
            z = false;
        }
        hgz.T(z);
        int i2 = this.v;
        if (i2 != 1 && i2 != 0 && i2 != 6 && i2 != 7) {
            if (A()) {
                if (i2 != 2 && i2 != 4) {
                    if (!D(gsfVar)) {
                        gsn ax = gsn.ax(gsfVar);
                        ax.az(R.string.label_cancel, new gtu(this, 4));
                        ax.aA(R.string.label_select_language, new gtu(this, 0));
                        ax.aB(this);
                    } else {
                        t(gsfVar);
                    }
                } else if (!D(gsfVar)) {
                    this.t.isPresent();
                    gsn aw = gsn.aw(gsfVar, this.t.get().U());
                    aw.az(R.string.label_cancel, new gtu(this, 6));
                    aw.aA(R.string.label_select_language, new gtu(this, 0));
                    aw.aB(this);
                } else {
                    t(gsfVar);
                }
            }
        } else if (i2 != 1 && i2 != 7) {
            if (!gsfVar.e) {
                int i3 = gsfVar.b;
                if (gvo.d(i3)) {
                    gsn ax2 = gsn.ax(gsfVar);
                    ax2.az(R.string.label_cancel_download, new gtu(this, 11));
                    ax2.aA(R.string.label_select_language, new gtu(this, 10));
                    ax2.aB(this);
                } else if (gvo.e(i3)) {
                    gsn ax3 = gsn.ax(gsfVar);
                    ax3.az(R.string.label_remove_language, new gtu(this, 2));
                    ax3.aA(R.string.label_select_language, new gtu(this, 10));
                    ax3.aB(this);
                } else {
                    gsn ax4 = gsn.ax(gsfVar);
                    ax4.az(R.string.label_cancel, new gtu(this, 9));
                    ax4.aA(R.string.label_select_language, new gtu(this, 10));
                    ax4.aB(this);
                }
            } else {
                int i4 = gsfVar.b;
                if (i4 != 2) {
                    if (gvo.f(i4)) {
                        i = R.string.label_download;
                    } else if (gvo.e(gsfVar.b)) {
                        i = R.string.label_try_again;
                    } else {
                        z2 = false;
                        i = R.string.label_okay;
                    }
                    gsn ax5 = gsn.ax(gsfVar);
                    ax5.aA(i, new gtu(this, 7));
                    if (z2) {
                        ax5.az(R.string.label_cancel, new gtu(this, 8));
                    }
                    ax5.aB(this);
                }
            }
        } else {
            this.t.isPresent();
            gsn aw2 = gsn.aw(gsfVar, this.t.get().U());
            aw2.az(R.string.label_cancel, new gtu(this, 3));
            aw2.aA(R.string.label_add_language, new gtu(this, 7));
            aw2.aB(this);
        }
        this.s.b(gsfVar.a, grp.SETTING_ADD_LANGUAGE, gro.SHOWN);
    }

    public final void f() {
        if (y()) {
            u();
        }
    }

    public final /* synthetic */ void g() {
        if (C()) {
            ws.w(this, "com.google.android.apps.miphone.aiai.captions.SETTINGS_ACTIVITY_STARTED");
        }
        super.onStart();
        this.w.k();
    }

    public final /* synthetic */ void h() {
        if (C()) {
            ws.w(this, "com.google.android.apps.miphone.aiai.captions.SETTINGS_ACTIVITY_STOPPED");
        } else if (B()) {
            x();
            w();
        }
        super.onStop();
        this.w.m();
    }

    @Override // defpackage.bin, defpackage.ni, android.app.Activity
    public final void onBackPressed() {
        if (!B()) {
            x();
        }
        super.onBackPressed();
    }

    @Override // defpackage.guc, defpackage.bin, defpackage.ah, defpackage.ni, defpackage.ch, android.app.Activity
    public final void onCreate(final Bundle bundle) {
        super.onCreate(bundle);
        eqg eqgVar = this.u;
        eqgVar.a("AutoTranslateSettingLanguageActivity", "onCreate");
        eqgVar.h(new Runnable() { // from class: gtw
            @Override // java.lang.Runnable
            public final void run() {
                ac gtnVar;
                AutoTranslateSettingLanguageActivity autoTranslateSettingLanguageActivity = AutoTranslateSettingLanguageActivity.this;
                autoTranslateSettingLanguageActivity.setContentView(R.layout.activity_auto_translate_language);
                autoTranslateSettingLanguageActivity.v = autoTranslateSettingLanguageActivity.getIntent().getIntExtra("picker_launch_action", 0);
                autoTranslateSettingLanguageActivity.x = autoTranslateSettingLanguageActivity.getIntent().getExtras().getString("selected_language_name", "");
                autoTranslateSettingLanguageActivity.y = autoTranslateSettingLanguageActivity.getIntent().getExtras().getString("picker_custom_title", "");
                autoTranslateSettingLanguageActivity.z = autoTranslateSettingLanguageActivity.getIntent().getExtras().getString("source_language_name", "");
                autoTranslateSettingLanguageActivity.A = autoTranslateSettingLanguageActivity.getIntent().getExtras().getString("target_language_name", "");
                autoTranslateSettingLanguageActivity.B = autoTranslateSettingLanguageActivity.getIntent().getExtras().getString("preselected_for_download_language_name", "");
                ActionBar actionBar = autoTranslateSettingLanguageActivity.getActionBar();
                if (actionBar != null) {
                    actionBar.setDisplayHomeAsUpEnabled(true);
                    if (!TextUtils.isEmpty(autoTranslateSettingLanguageActivity.y)) {
                        actionBar.setTitle(autoTranslateSettingLanguageActivity.y);
                        autoTranslateSettingLanguageActivity.setTitle(autoTranslateSettingLanguageActivity.y);
                    } else {
                        int i = autoTranslateSettingLanguageActivity.v;
                        int i2 = R.string.default_translation_language_title;
                        switch (i) {
                            case 1:
                                i2 = R.string.add_language_label;
                                break;
                            case 2:
                                i2 = R.string.chat_language_picker_translate_from;
                                break;
                            case 3:
                                i2 = R.string.chat_language_picker_translate_to;
                                break;
                            case 4:
                                i2 = R.string.live_caption_language_picker_translate_from;
                                break;
                            case Barcode.PRODUCT /* 5 */:
                                i2 = R.string.live_caption_language_picker_translate_to;
                                break;
                            case Barcode.SMS /* 6 */:
                                i2 = R.string.live_caption_select_target_title;
                                break;
                            case Barcode.TEXT /* 7 */:
                                i2 = R.string.live_caption_add_language_title;
                                break;
                        }
                        actionBar.setTitle(i2);
                        autoTranslateSettingLanguageActivity.setTitle(i2);
                    }
                }
                if (autoTranslateSettingLanguageActivity.w == null) {
                    autoTranslateSettingLanguageActivity.w = (gut) new acj(autoTranslateSettingLanguageActivity, autoTranslateSettingLanguageActivity.q).a(gut.class);
                }
                Bundle bundle2 = bundle;
                ((lpe) ((lpe) AutoTranslateSettingLanguageActivity.p.f()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity", "buildUiElements", 155, "AutoTranslateSettingLanguageActivity.java")).v("viewModel: %s", autoTranslateSettingLanguageActivity.w);
                if (bundle2 == null) {
                    ((lpe) ((lpe) AutoTranslateSettingLanguageActivity.p.f()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity", "initLanguageFragment", 163, "AutoTranslateSettingLanguageActivity.java")).t("initLanguageFragment, %d", autoTranslateSettingLanguageActivity.v);
                    int i3 = autoTranslateSettingLanguageActivity.v;
                    if (i3 != 0 && i3 != 1) {
                        if (i3 != 3 && i3 != 2) {
                            if (i3 != 4 && i3 != 5) {
                                gtnVar = new gsr();
                            } else {
                                gtnVar = new gsx();
                            }
                        } else {
                            gtnVar = new gtc();
                        }
                    } else {
                        gtnVar = new gtn();
                    }
                    Bundle bundle3 = new Bundle();
                    bundle3.putInt("picker_launch_action", autoTranslateSettingLanguageActivity.v);
                    bundle3.putString("selected_language_name", autoTranslateSettingLanguageActivity.x);
                    bundle3.putString("source_language_name", autoTranslateSettingLanguageActivity.z);
                    bundle3.putString("target_language_name", autoTranslateSettingLanguageActivity.A);
                    bundle3.putString("preselected_for_download_language_name", autoTranslateSettingLanguageActivity.B);
                    gtnVar.aa(bundle3);
                    String str = autoTranslateSettingLanguageActivity.y;
                    ActionBar actionBar2 = autoTranslateSettingLanguageActivity.getActionBar();
                    if (actionBar2 != null) {
                        str = actionBar2.getTitle().toString();
                    }
                    d dVar = new d(autoTranslateSettingLanguageActivity.bj());
                    dVar.s(R.id.fragment_container, gtnVar, str);
                    dVar.i();
                }
            }
        });
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (!B() && menuItem.getItemId() == 16908332) {
            ((lpe) ((lpe) p.c()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateSettingLanguageActivity", "onOptionsItemSelected", 252, "AutoTranslateSettingLanguageActivity.java")).s("Home button click");
            x();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ah, android.app.Activity
    public final void onStart() {
        eqg eqgVar = this.u;
        eqgVar.a("AutoTranslateSettingLanguageActivity", "onStart");
        eqgVar.h(new gtv(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ah, android.app.Activity
    public final void onStop() {
        eqg eqgVar = this.u;
        eqgVar.a("AutoTranslateSettingLanguageActivity", "onStop");
        eqgVar.h(new gtv(this, 0));
    }

    public final void r(String str, int i, long j, int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt("picker_result_action", i);
        bundle.putString("selected_language_name", str);
        bundle.putLong("selected_language_pack_size", j);
        bundle.putInt("selected_language_use_area", i2);
        setResult(-1, new Intent().putExtras(bundle));
        w();
    }

    public final void s(gsf gsfVar) {
        int i = this.v;
        if (i != 5 && i != 3) {
            this.w.n(gsfVar.a);
        } else {
            this.s.a(grq.IS_ENABLED, gsfVar.a);
        }
        r(gsfVar.a, 4, gsfVar.c, gsfVar.g);
    }

    public final void t(gsf gsfVar) {
        if (!z() && !y() && !D(gsfVar)) {
            if (!gvm.a(getApplicationContext())) {
                gsf a = gsf.a().a();
                gsn gsnVar = new gsn();
                gsnVar.aa(gsn.aD(R.layout.download_language_mobile_dialog, a, false, false, false));
                gsnVar.aA(R.string.label_okay, new gtu(this, 5));
                gsnVar.aB(this);
                return;
            }
            Context applicationContext = getApplicationContext();
            this.r.isPresent();
            gvm.b(applicationContext);
            s(gsfVar);
            return;
        }
        s(gsfVar);
    }

    public final void u() {
        if (!B()) {
            x();
        }
        finish();
    }

    @Override // defpackage.gtt
    public final void b() {
    }

    @Override // defpackage.gtt
    public final void d() {
    }
}
