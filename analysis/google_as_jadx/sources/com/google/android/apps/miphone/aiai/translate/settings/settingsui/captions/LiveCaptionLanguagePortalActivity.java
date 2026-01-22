package com.google.android.apps.miphone.aiai.translate.settings.settingsui.captions;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.apps.miphone.aiai.common.settings.ui.SettingsFragment;
import com.google.android.apps.miphone.aiai.translate.settings.settingsui.AutoTranslateSettingLanguageActivity;
import com.google.android.apps.miphone.aiai.translate.settings.settingsui.captions.LiveCaptionLanguagePortalActivity;
import com.google.android.as.R;
import j$.util.Collection;
import j$.util.Optional;
import java.util.List;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class LiveCaptionLanguagePortalActivity extends gue implements gtt, gsm {
    public static final lph q = fmg.a;
    public acg r;
    public Optional s;
    public Optional t;
    public gut u = null;
    public in v;
    public ggp w;
    private LinearLayout x;
    private og y;

    @Override // defpackage.gsm
    public final void a(gsf gsfVar, int i) {
        ((lpe) q.l().j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity", "onSetLanguageTranslationPreference", 388, "LiveCaptionLanguagePortalActivity.java")).E("onSetLanguageTranslationPreference %s, Preference: [%d]", gsfVar.a, i);
        hgz.at(this.u);
        String str = gsfVar.a;
    }

    @Override // defpackage.gtt
    public final void b() {
        g(7);
    }

    @Override // defpackage.gtt
    public final void c(gsf gsfVar) {
        throw null;
    }

    public final void g(int i) {
        Intent intent = new Intent(this, AutoTranslateSettingLanguageActivity.class);
        intent.putExtra("picker_launch_action", i);
        this.y.b(intent);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [cji, java.lang.Object] */
    public final boolean h() {
        this.t.isPresent();
        if (this.t.get().U()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r10v26, types: [cji, java.lang.Object] */
    @Override // defpackage.gue, defpackage.bin, defpackage.ah, defpackage.ni, defpackage.ch, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_live_caption_setting_portal);
        if (this.u == null) {
            this.u = (gut) new acj(this, this.r).a(gut.class);
        }
        ((lpe) ((lpe) q.c()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity", "observeDataFromViewModel", 184, "LiveCaptionLanguagePortalActivity.java")).v("viewModel: %s", this.u);
        this.u.c.d(this, new abm(this) { // from class: guj
            public final /* synthetic */ LiveCaptionLanguagePortalActivity a;

            {
                this.a = this;
            }

            @Override // defpackage.abm
            public final void a(Object obj) {
                int i = r2;
                if (i != 0) {
                    int i2 = 0;
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                gsf gsfVar = (gsf) obj;
                                ((lpe) LiveCaptionLanguagePortalActivity.q.l().j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity", "observeLanguageChange", 293, "LiveCaptionLanguagePortalActivity.java")).v("language update %s", gsfVar.a);
                                Collection.EL.stream(this.a.v.f()).forEach(new guh(gsfVar, 0));
                                return;
                            }
                            gsf gsfVar2 = (gsf) obj;
                            ((lpe) ((lpe) LiveCaptionLanguagePortalActivity.q.f()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity", "downloadLanguageByEntity", 339, "LiveCaptionLanguagePortalActivity.java")).v("downloadLanguageByEntity() %s", gsfVar2.a);
                            String str = gsfVar2.a;
                            long j = gsfVar2.c;
                            this.a.r(str);
                            return;
                        }
                        Boolean bool = (Boolean) obj;
                        bool.booleanValue();
                        ((lpe) ((lpe) LiveCaptionLanguagePortalActivity.q.c()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity", "downloadCompletedFillLanguages", 288, "LiveCaptionLanguagePortalActivity.java")).v("downloadCompletedFillLanguages %b", bool);
                        this.a.u.e();
                        return;
                    }
                    LiveCaptionLanguagePortalActivity liveCaptionLanguagePortalActivity = this.a;
                    gsf gsfVar3 = (gsf) obj;
                    TextView textView = (TextView) liveCaptionLanguagePortalActivity.requireViewById(R.id.primary_language_name);
                    View requireViewById = liveCaptionLanguagePortalActivity.requireViewById(R.id.primary_language_spinner);
                    TextView textView2 = (TextView) liveCaptionLanguagePortalActivity.requireViewById(R.id.primary_language_title);
                    if (gsfVar3 != null) {
                        ((lpe) ((lpe) LiveCaptionLanguagePortalActivity.q.c()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity", "updatePrimaryLanguage", 265, "LiveCaptionLanguagePortalActivity.java")).v("LiveCaption portal: Default Language %s", gsfVar3.a);
                        if ((gsfVar3.g & 2) == 2) {
                            textView.setText(gvo.c(gsfVar3.a));
                            textView.setVisibility(0);
                            if (true != gvo.d(gsfVar3.b)) {
                                i2 = 4;
                            }
                            requireViewById.setVisibility(i2);
                            textView2.setText(R.string.live_caption_translate_to_title);
                        } else {
                            textView2.setText(R.string.select_a_language_label);
                            textView.setVisibility(4);
                            requireViewById.setVisibility(4);
                        }
                    } else {
                        textView2.setText(R.string.select_a_language_label);
                        textView.setVisibility(4);
                        requireViewById.setVisibility(4);
                    }
                    liveCaptionLanguagePortalActivity.u.g();
                    return;
                }
                List list = (List) obj;
                ((lpe) ((lpe) LiveCaptionLanguagePortalActivity.q.c()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity", "inUseLanguageList", 305, "LiveCaptionLanguagePortalActivity.java")).t("LiveCaptionLanguagePortalActivity: Languages enabled for Live Caption: Language count %d", list.size());
                LiveCaptionLanguagePortalActivity liveCaptionLanguagePortalActivity2 = this.a;
                Collection.EL.stream(liveCaptionLanguagePortalActivity2.v.f()).forEach(new guh(list, 3));
                liveCaptionLanguagePortalActivity2.v.o();
            }
        });
        this.u.j.d(this, new abm(this) { // from class: guj
            public final /* synthetic */ LiveCaptionLanguagePortalActivity a;

            {
                this.a = this;
            }

            @Override // defpackage.abm
            public final void a(Object obj) {
                int i = r2;
                if (i != 0) {
                    int i2 = 0;
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                gsf gsfVar = (gsf) obj;
                                ((lpe) LiveCaptionLanguagePortalActivity.q.l().j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity", "observeLanguageChange", 293, "LiveCaptionLanguagePortalActivity.java")).v("language update %s", gsfVar.a);
                                Collection.EL.stream(this.a.v.f()).forEach(new guh(gsfVar, 0));
                                return;
                            }
                            gsf gsfVar2 = (gsf) obj;
                            ((lpe) ((lpe) LiveCaptionLanguagePortalActivity.q.f()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity", "downloadLanguageByEntity", 339, "LiveCaptionLanguagePortalActivity.java")).v("downloadLanguageByEntity() %s", gsfVar2.a);
                            String str = gsfVar2.a;
                            long j = gsfVar2.c;
                            this.a.r(str);
                            return;
                        }
                        Boolean bool = (Boolean) obj;
                        bool.booleanValue();
                        ((lpe) ((lpe) LiveCaptionLanguagePortalActivity.q.c()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity", "downloadCompletedFillLanguages", 288, "LiveCaptionLanguagePortalActivity.java")).v("downloadCompletedFillLanguages %b", bool);
                        this.a.u.e();
                        return;
                    }
                    LiveCaptionLanguagePortalActivity liveCaptionLanguagePortalActivity = this.a;
                    gsf gsfVar3 = (gsf) obj;
                    TextView textView = (TextView) liveCaptionLanguagePortalActivity.requireViewById(R.id.primary_language_name);
                    View requireViewById = liveCaptionLanguagePortalActivity.requireViewById(R.id.primary_language_spinner);
                    TextView textView2 = (TextView) liveCaptionLanguagePortalActivity.requireViewById(R.id.primary_language_title);
                    if (gsfVar3 != null) {
                        ((lpe) ((lpe) LiveCaptionLanguagePortalActivity.q.c()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity", "updatePrimaryLanguage", 265, "LiveCaptionLanguagePortalActivity.java")).v("LiveCaption portal: Default Language %s", gsfVar3.a);
                        if ((gsfVar3.g & 2) == 2) {
                            textView.setText(gvo.c(gsfVar3.a));
                            textView.setVisibility(0);
                            if (true != gvo.d(gsfVar3.b)) {
                                i2 = 4;
                            }
                            requireViewById.setVisibility(i2);
                            textView2.setText(R.string.live_caption_translate_to_title);
                        } else {
                            textView2.setText(R.string.select_a_language_label);
                            textView.setVisibility(4);
                            requireViewById.setVisibility(4);
                        }
                    } else {
                        textView2.setText(R.string.select_a_language_label);
                        textView.setVisibility(4);
                        requireViewById.setVisibility(4);
                    }
                    liveCaptionLanguagePortalActivity.u.g();
                    return;
                }
                List list = (List) obj;
                ((lpe) ((lpe) LiveCaptionLanguagePortalActivity.q.c()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity", "inUseLanguageList", 305, "LiveCaptionLanguagePortalActivity.java")).t("LiveCaptionLanguagePortalActivity: Languages enabled for Live Caption: Language count %d", list.size());
                LiveCaptionLanguagePortalActivity liveCaptionLanguagePortalActivity2 = this.a;
                Collection.EL.stream(liveCaptionLanguagePortalActivity2.v.f()).forEach(new guh(list, 3));
                liveCaptionLanguagePortalActivity2.v.o();
            }
        });
        this.u.g.d(this, new abm(this) { // from class: guj
            public final /* synthetic */ LiveCaptionLanguagePortalActivity a;

            {
                this.a = this;
            }

            @Override // defpackage.abm
            public final void a(Object obj) {
                int i = r2;
                if (i != 0) {
                    int i2 = 0;
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                gsf gsfVar = (gsf) obj;
                                ((lpe) LiveCaptionLanguagePortalActivity.q.l().j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity", "observeLanguageChange", 293, "LiveCaptionLanguagePortalActivity.java")).v("language update %s", gsfVar.a);
                                Collection.EL.stream(this.a.v.f()).forEach(new guh(gsfVar, 0));
                                return;
                            }
                            gsf gsfVar2 = (gsf) obj;
                            ((lpe) ((lpe) LiveCaptionLanguagePortalActivity.q.f()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity", "downloadLanguageByEntity", 339, "LiveCaptionLanguagePortalActivity.java")).v("downloadLanguageByEntity() %s", gsfVar2.a);
                            String str = gsfVar2.a;
                            long j = gsfVar2.c;
                            this.a.r(str);
                            return;
                        }
                        Boolean bool = (Boolean) obj;
                        bool.booleanValue();
                        ((lpe) ((lpe) LiveCaptionLanguagePortalActivity.q.c()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity", "downloadCompletedFillLanguages", 288, "LiveCaptionLanguagePortalActivity.java")).v("downloadCompletedFillLanguages %b", bool);
                        this.a.u.e();
                        return;
                    }
                    LiveCaptionLanguagePortalActivity liveCaptionLanguagePortalActivity = this.a;
                    gsf gsfVar3 = (gsf) obj;
                    TextView textView = (TextView) liveCaptionLanguagePortalActivity.requireViewById(R.id.primary_language_name);
                    View requireViewById = liveCaptionLanguagePortalActivity.requireViewById(R.id.primary_language_spinner);
                    TextView textView2 = (TextView) liveCaptionLanguagePortalActivity.requireViewById(R.id.primary_language_title);
                    if (gsfVar3 != null) {
                        ((lpe) ((lpe) LiveCaptionLanguagePortalActivity.q.c()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity", "updatePrimaryLanguage", 265, "LiveCaptionLanguagePortalActivity.java")).v("LiveCaption portal: Default Language %s", gsfVar3.a);
                        if ((gsfVar3.g & 2) == 2) {
                            textView.setText(gvo.c(gsfVar3.a));
                            textView.setVisibility(0);
                            if (true != gvo.d(gsfVar3.b)) {
                                i2 = 4;
                            }
                            requireViewById.setVisibility(i2);
                            textView2.setText(R.string.live_caption_translate_to_title);
                        } else {
                            textView2.setText(R.string.select_a_language_label);
                            textView.setVisibility(4);
                            requireViewById.setVisibility(4);
                        }
                    } else {
                        textView2.setText(R.string.select_a_language_label);
                        textView.setVisibility(4);
                        requireViewById.setVisibility(4);
                    }
                    liveCaptionLanguagePortalActivity.u.g();
                    return;
                }
                List list = (List) obj;
                ((lpe) ((lpe) LiveCaptionLanguagePortalActivity.q.c()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity", "inUseLanguageList", 305, "LiveCaptionLanguagePortalActivity.java")).t("LiveCaptionLanguagePortalActivity: Languages enabled for Live Caption: Language count %d", list.size());
                LiveCaptionLanguagePortalActivity liveCaptionLanguagePortalActivity2 = this.a;
                Collection.EL.stream(liveCaptionLanguagePortalActivity2.v.f()).forEach(new guh(list, 3));
                liveCaptionLanguagePortalActivity2.v.o();
            }
        });
        this.u.l.d(this, new abm(this) { // from class: guj
            public final /* synthetic */ LiveCaptionLanguagePortalActivity a;

            {
                this.a = this;
            }

            @Override // defpackage.abm
            public final void a(Object obj) {
                int i = r2;
                if (i != 0) {
                    int i2 = 0;
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                gsf gsfVar = (gsf) obj;
                                ((lpe) LiveCaptionLanguagePortalActivity.q.l().j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity", "observeLanguageChange", 293, "LiveCaptionLanguagePortalActivity.java")).v("language update %s", gsfVar.a);
                                Collection.EL.stream(this.a.v.f()).forEach(new guh(gsfVar, 0));
                                return;
                            }
                            gsf gsfVar2 = (gsf) obj;
                            ((lpe) ((lpe) LiveCaptionLanguagePortalActivity.q.f()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity", "downloadLanguageByEntity", 339, "LiveCaptionLanguagePortalActivity.java")).v("downloadLanguageByEntity() %s", gsfVar2.a);
                            String str = gsfVar2.a;
                            long j = gsfVar2.c;
                            this.a.r(str);
                            return;
                        }
                        Boolean bool = (Boolean) obj;
                        bool.booleanValue();
                        ((lpe) ((lpe) LiveCaptionLanguagePortalActivity.q.c()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity", "downloadCompletedFillLanguages", 288, "LiveCaptionLanguagePortalActivity.java")).v("downloadCompletedFillLanguages %b", bool);
                        this.a.u.e();
                        return;
                    }
                    LiveCaptionLanguagePortalActivity liveCaptionLanguagePortalActivity = this.a;
                    gsf gsfVar3 = (gsf) obj;
                    TextView textView = (TextView) liveCaptionLanguagePortalActivity.requireViewById(R.id.primary_language_name);
                    View requireViewById = liveCaptionLanguagePortalActivity.requireViewById(R.id.primary_language_spinner);
                    TextView textView2 = (TextView) liveCaptionLanguagePortalActivity.requireViewById(R.id.primary_language_title);
                    if (gsfVar3 != null) {
                        ((lpe) ((lpe) LiveCaptionLanguagePortalActivity.q.c()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity", "updatePrimaryLanguage", 265, "LiveCaptionLanguagePortalActivity.java")).v("LiveCaption portal: Default Language %s", gsfVar3.a);
                        if ((gsfVar3.g & 2) == 2) {
                            textView.setText(gvo.c(gsfVar3.a));
                            textView.setVisibility(0);
                            if (true != gvo.d(gsfVar3.b)) {
                                i2 = 4;
                            }
                            requireViewById.setVisibility(i2);
                            textView2.setText(R.string.live_caption_translate_to_title);
                        } else {
                            textView2.setText(R.string.select_a_language_label);
                            textView.setVisibility(4);
                            requireViewById.setVisibility(4);
                        }
                    } else {
                        textView2.setText(R.string.select_a_language_label);
                        textView.setVisibility(4);
                        requireViewById.setVisibility(4);
                    }
                    liveCaptionLanguagePortalActivity.u.g();
                    return;
                }
                List list = (List) obj;
                ((lpe) ((lpe) LiveCaptionLanguagePortalActivity.q.c()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity", "inUseLanguageList", 305, "LiveCaptionLanguagePortalActivity.java")).t("LiveCaptionLanguagePortalActivity: Languages enabled for Live Caption: Language count %d", list.size());
                LiveCaptionLanguagePortalActivity liveCaptionLanguagePortalActivity2 = this.a;
                Collection.EL.stream(liveCaptionLanguagePortalActivity2.v.f()).forEach(new guh(list, 3));
                liveCaptionLanguagePortalActivity2.v.o();
            }
        });
        this.u.d.d(this, new abm(this) { // from class: guj
            public final /* synthetic */ LiveCaptionLanguagePortalActivity a;

            {
                this.a = this;
            }

            @Override // defpackage.abm
            public final void a(Object obj) {
                int i = r2;
                if (i != 0) {
                    int i2 = 0;
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                gsf gsfVar = (gsf) obj;
                                ((lpe) LiveCaptionLanguagePortalActivity.q.l().j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity", "observeLanguageChange", 293, "LiveCaptionLanguagePortalActivity.java")).v("language update %s", gsfVar.a);
                                Collection.EL.stream(this.a.v.f()).forEach(new guh(gsfVar, 0));
                                return;
                            }
                            gsf gsfVar2 = (gsf) obj;
                            ((lpe) ((lpe) LiveCaptionLanguagePortalActivity.q.f()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity", "downloadLanguageByEntity", 339, "LiveCaptionLanguagePortalActivity.java")).v("downloadLanguageByEntity() %s", gsfVar2.a);
                            String str = gsfVar2.a;
                            long j = gsfVar2.c;
                            this.a.r(str);
                            return;
                        }
                        Boolean bool = (Boolean) obj;
                        bool.booleanValue();
                        ((lpe) ((lpe) LiveCaptionLanguagePortalActivity.q.c()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity", "downloadCompletedFillLanguages", 288, "LiveCaptionLanguagePortalActivity.java")).v("downloadCompletedFillLanguages %b", bool);
                        this.a.u.e();
                        return;
                    }
                    LiveCaptionLanguagePortalActivity liveCaptionLanguagePortalActivity = this.a;
                    gsf gsfVar3 = (gsf) obj;
                    TextView textView = (TextView) liveCaptionLanguagePortalActivity.requireViewById(R.id.primary_language_name);
                    View requireViewById = liveCaptionLanguagePortalActivity.requireViewById(R.id.primary_language_spinner);
                    TextView textView2 = (TextView) liveCaptionLanguagePortalActivity.requireViewById(R.id.primary_language_title);
                    if (gsfVar3 != null) {
                        ((lpe) ((lpe) LiveCaptionLanguagePortalActivity.q.c()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity", "updatePrimaryLanguage", 265, "LiveCaptionLanguagePortalActivity.java")).v("LiveCaption portal: Default Language %s", gsfVar3.a);
                        if ((gsfVar3.g & 2) == 2) {
                            textView.setText(gvo.c(gsfVar3.a));
                            textView.setVisibility(0);
                            if (true != gvo.d(gsfVar3.b)) {
                                i2 = 4;
                            }
                            requireViewById.setVisibility(i2);
                            textView2.setText(R.string.live_caption_translate_to_title);
                        } else {
                            textView2.setText(R.string.select_a_language_label);
                            textView.setVisibility(4);
                            requireViewById.setVisibility(4);
                        }
                    } else {
                        textView2.setText(R.string.select_a_language_label);
                        textView.setVisibility(4);
                        requireViewById.setVisibility(4);
                    }
                    liveCaptionLanguagePortalActivity.u.g();
                    return;
                }
                List list = (List) obj;
                ((lpe) ((lpe) LiveCaptionLanguagePortalActivity.q.c()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity", "inUseLanguageList", 305, "LiveCaptionLanguagePortalActivity.java")).t("LiveCaptionLanguagePortalActivity: Languages enabled for Live Caption: Language count %d", list.size());
                LiveCaptionLanguagePortalActivity liveCaptionLanguagePortalActivity2 = this.a;
                Collection.EL.stream(liveCaptionLanguagePortalActivity2.v.f()).forEach(new guh(list, 3));
                liveCaptionLanguagePortalActivity2.v.o();
            }
        });
        RecyclerView recyclerView = (RecyclerView) findViewById(16908298);
        il ilVar = new il();
        ilVar.b();
        ilVar.a = 1;
        this.v = new in(ilVar.a(), new gtf(this, this, 7, 0), new gup(this, h()), new gtf(this, this, 1, 2));
        recyclerView.V(new LinearLayoutManager());
        recyclerView.U(this.v);
        if (h()) {
            setTitle(getResources().getText(R.string.live_caption_without_translation_title));
            View findViewById = findViewById(R.id.preferred_language_holder);
            if (findViewById != null) {
                findViewById.setVisibility(8);
            }
        } else {
            LinearLayout linearLayout = (LinearLayout) requireViewById(R.id.primary_language);
            this.x = linearLayout;
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: guk
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LiveCaptionLanguagePortalActivity.this.g(6);
                }
            });
        }
        if (this.t.get().ah()) {
            ggp ggpVar = this.w;
            SettingsFragment settingsFragment = (SettingsFragment) bj().e("suggest_detected_preference_settings_fragment");
            if (settingsFragment != null) {
                SettingsFragment.aG(settingsFragment, 6, new gur(ggpVar, 1), 4);
            } else {
                int i = SettingsFragment.ah;
                settingsFragment = doz.k(R.xml.pref_suggest_detected_preference_fragment, 6, new gur(ggpVar, 0), null);
            }
            d dVar = new d(bj());
            dVar.s(R.id.suggest_detected_preference_container, settingsFragment, "suggest_detected_preference_settings_fragment");
            dVar.i();
        }
        this.y = j(new or(), new of() { // from class: gui
            @Override // defpackage.of
            public final void a(Object obj) {
                Intent intent;
                oe oeVar = (oe) obj;
                if (oeVar.a == -1 && (intent = oeVar.b) != null && intent.getExtras() != null) {
                    int i2 = intent.getExtras().getInt("picker_result_action", 0);
                    String string = intent.getExtras().getString("selected_language_name", "");
                    intent.getLongExtra("selected_language_pack_size", 0L);
                    hgz.T(!TextUtils.isEmpty(string));
                    if (i2 != 1) {
                        if (i2 == 2) {
                            LiveCaptionLanguagePortalActivity.this.r(string);
                            return;
                        }
                        return;
                    }
                    ((lpe) ((lpe) LiveCaptionLanguagePortalActivity.q.c()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity", "setAsDefaultTargetLanguage", 321, "LiveCaptionLanguagePortalActivity.java")).v("setAsDefaultTargetLanguage() %s", string);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ah, android.app.Activity
    public final void onStart() {
        ws.w(this, "com.google.android.apps.miphone.aiai.captions.SETTINGS_ACTIVITY_STARTED");
        super.onStart();
        this.u.k();
        this.u.e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ah, android.app.Activity
    public final void onStop() {
        ws.w(this, "com.google.android.apps.miphone.aiai.captions.SETTINGS_ACTIVITY_STOPPED");
        super.onStop();
        this.u.m();
    }

    public final void r(String str) {
        ((lpe) ((lpe) q.c()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity", "downloadLanguage", 326, "LiveCaptionLanguagePortalActivity.java")).v("downloadLanguage() %s", str);
        Context applicationContext = getApplicationContext();
        this.s.isPresent();
        gvm.b(applicationContext);
        this.u.d(str);
    }

    @Override // defpackage.gtt
    public final void d() {
    }
}
