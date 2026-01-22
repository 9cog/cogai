package com.google.android.apps.miphone.aiai.captions.settingsui.settingsactivity;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.provider.Settings;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.BulletSpan;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.android.settingslib.widget.BannerMessagePreference;
import com.google.android.apps.miphone.aiai.captions.downloadservice.CaptionsDownloadService;
import com.google.android.apps.miphone.aiai.captions.settingsui.settingsactivity.CaptionsSettingsActivity;
import com.google.android.apps.miphone.aiai.captions.settingsui.settingsfragments.CaptionsAdditionalSettingsPreferenceFragment;
import com.google.android.apps.miphone.aiai.captions.settingsui.settingsfragments.CaptionsServiceEnabledPreferenceFragment;
import com.google.android.apps.miphone.aiai.common.settings.ui.SettingsFragment;
import com.google.android.as.R;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
/* compiled from: PG */
/* loaded from: classes.dex */
public class CaptionsSettingsActivity extends czi implements daf {
    public static final lph p = flc.a;
    public Optional A;
    public Optional B;
    public cly C;
    public eqg D;
    public CaptionsAdditionalSettingsPreferenceFragment F;
    public CaptionsServiceEnabledPreferenceFragment G;
    public cyy H;
    public cyq I;
    public bdy K;
    public cic q;
    public cot r;
    public crk s;
    public cji t;
    public cnt u;
    public cpc v;
    public czn w;
    public Optional x;
    public Optional y;
    public mar z;
    public final AtomicBoolean E = new AtomicBoolean(false);
    private boolean M = false;
    public final cos J = new cos() { // from class: czd
        @Override // defpackage.cos
        public final void a(boolean z) {
            CaptionsSettingsActivity captionsSettingsActivity = CaptionsSettingsActivity.this;
            captionsSettingsActivity.runOnUiThread(new cyz(captionsSettingsActivity, 1));
        }
    };

    private final void A() {
        cys cysVar = (cys) new acj(this).a(cys.class);
        cysVar.b.d(this, new czf(this, 2));
        man f = this.q.f(1);
        cyr cyrVar = new cyr(cysVar);
        lph lphVar = dwy.a;
        mgb.Q(f, cyrVar, dvg.a);
    }

    public static SpannableString f(String str) {
        SpannableString spannableString = new SpannableString(str);
        int i = 0;
        for (String str2 : mjx.e('\n').a(str)) {
            spannableString.setSpan(new BulletSpan(16), i, str2.length() + i, 33);
            i += str2.length() + 1;
        }
        return spannableString;
    }

    private final BannerMessagePreference y(int i) {
        BannerMessagePreference g = g(i);
        if (g != null) {
            g.M(true);
        } else {
            ((lpe) ((lpe) p.h()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity", "showBanner", 471, "CaptionsSettingsActivity.java")).t("Tried to show banner %s but it was unexpectedly not found", i);
        }
        return g;
    }

    private final void z(int i) {
        BannerMessagePreference g = g(i);
        if (g != null) {
            g.M(false);
        } else {
            ((lpe) ((lpe) p.h()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity", "hideBanner", 483, "CaptionsSettingsActivity.java")).t("Tried to hide banner %s but it was unexpectedly not found", i);
        }
    }

    final BannerMessagePreference g(int i) {
        CaptionsServiceEnabledPreferenceFragment captionsServiceEnabledPreferenceFragment = this.G;
        if (captionsServiceEnabledPreferenceFragment == null) {
            return null;
        }
        return (BannerMessagePreference) captionsServiceEnabledPreferenceFragment.e().l(getString(i));
    }

    public final void h(boolean z) {
        if (!z) {
            ((lpe) ((lpe) p.f()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity", "handleModelAvailable", 356, "CaptionsSettingsActivity.java")).s("handleModelAvailableResult(): Model is is not available, showing download view");
            if (this.t.R()) {
                BannerMessagePreference y = y(R.string.captions_settings_download_banner_key);
                if (y != null) {
                    y.l(R.string.captions_settings_download_button);
                    y.j(new czb(this, 0));
                }
                cyq cyqVar = (cyq) new acj(this).a(cyq.class);
                this.I = cyqVar;
                cyqVar.b.d(this, new czf(this, 1));
                cyq cyqVar2 = this.I;
                mgb.Q(lys.g(ckz.a(this), new kza() { // from class: cyj
                    @Override // defpackage.kza
                    public final Object a(Object obj) {
                        boolean z2;
                        cky ckyVar = (cky) obj;
                        lph lphVar = cyq.a;
                        try {
                            z2 = ckyVar.b.n();
                        } catch (RemoteException e) {
                            ((lpe) ((lpe) ((lpe) cyq.a.g()).i(e)).j("com/google/android/apps/miphone/aiai/captions/settingsui/data/ForegroundDownloadViewModel", "isDownloadingInForeground", (char) 128, "ForegroundDownloadViewModel.java")).s("isDownloadingInForeground(): Remote error checking if download is in progress");
                            z2 = false;
                        }
                        ckz.c(this, ckyVar);
                        return Boolean.valueOf(z2);
                    }
                }, cyqVar2.c), new cym(cyqVar2), cyqVar2.c);
                return;
            }
            y(R.string.captions_settings_model_not_available_banner_key);
            return;
        }
        if (dor.v(this)) {
            lph lphVar = p;
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity", "handleModelAvailable", 372, "CaptionsSettingsActivity.java")).s("handleModelAvailableResult(): Model and permissions available, enabling toggle");
            CaptionsServiceEnabledPreferenceFragment captionsServiceEnabledPreferenceFragment = this.G;
            if (captionsServiceEnabledPreferenceFragment != null) {
                captionsServiceEnabledPreferenceFragment.d.F(true);
            } else {
                ((lpe) ((lpe) lphVar.g()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity", "handleModelAvailable", 377, "CaptionsSettingsActivity.java")).s("handleModelAvailableResult(): captionsServiceEnabledPreferenceFragment is null");
            }
            if (this.t.J()) {
                this.x.ifPresent(new Consumer(this) { // from class: cza
                    public final /* synthetic */ CaptionsSettingsActivity a;

                    {
                        this.a = this;
                    }

                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        if (r2 != 0) {
                            final bdy bdyVar = (bdy) obj;
                            final CaptionsSettingsActivity captionsSettingsActivity = this.a;
                            if (!captionsSettingsActivity.t.ah()) {
                                SettingsFragment settingsFragment = (SettingsFragment) captionsSettingsActivity.bj().e("captions_for_calls");
                                if (settingsFragment != null) {
                                    SettingsFragment.aG(settingsFragment, 6, new oft() { // from class: dak
                                        @Override // defpackage.oft
                                        public final Object a(Object obj2) {
                                            if (r3 != 0) {
                                                ah ahVar = captionsSettingsActivity;
                                                return bdyVar.j((SettingsFragment) obj2, ahVar);
                                            }
                                            ah ahVar2 = captionsSettingsActivity;
                                            return bdyVar.j((SettingsFragment) obj2, ahVar2);
                                        }
                                    }, 4);
                                } else {
                                    oft oftVar = new oft() { // from class: dak
                                        @Override // defpackage.oft
                                        public final Object a(Object obj2) {
                                            if (r3 != 0) {
                                                ah ahVar = captionsSettingsActivity;
                                                return bdyVar.j((SettingsFragment) obj2, ahVar);
                                            }
                                            ah ahVar2 = captionsSettingsActivity;
                                            return bdyVar.j((SettingsFragment) obj2, ahVar2);
                                        }
                                    };
                                    int i = SettingsFragment.ah;
                                    settingsFragment = doz.k(R.xml.pref_captions_for_calls, 6, oftVar, null);
                                }
                                d dVar = new d(captionsSettingsActivity.bj());
                                dVar.s(R.id.fragment_captions_augmented_modality_preferences_container, settingsFragment, "captions_for_calls");
                                dVar.i();
                            }
                            SpannableString f = CaptionsSettingsActivity.f(captionsSettingsActivity.getString(R.string.captions_conference_disclaimer));
                            ViewStub viewStub = (ViewStub) captionsSettingsActivity.findViewById(R.id.captions_for_calls_disclaimer_stub);
                            if (viewStub != null) {
                                viewStub.inflate();
                                TextView textView = (TextView) captionsSettingsActivity.findViewById(R.id.caption_for_calls_settings_text);
                                if (textView != null) {
                                    textView.setText(f);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        final ftc ftcVar = (ftc) obj;
                        final CaptionsSettingsActivity captionsSettingsActivity2 = this.a;
                        SettingsFragment settingsFragment2 = (SettingsFragment) captionsSettingsActivity2.bj().e("typing");
                        if (settingsFragment2 != null) {
                            settingsFragment2.aF(6, new oft() { // from class: dbz
                                @Override // defpackage.oft
                                public final Object a(Object obj2) {
                                    if (r3 != 0) {
                                        ah ahVar = captionsSettingsActivity2;
                                        return ftcVar.L((SettingsFragment) obj2, ahVar);
                                    }
                                    ah ahVar2 = captionsSettingsActivity2;
                                    return ftcVar.L((SettingsFragment) obj2, ahVar2);
                                }
                            });
                        } else {
                            oft oftVar2 = new oft() { // from class: dbz
                                @Override // defpackage.oft
                                public final Object a(Object obj2) {
                                    if (r3 != 0) {
                                        ah ahVar = captionsSettingsActivity2;
                                        return ftcVar.L((SettingsFragment) obj2, ahVar);
                                    }
                                    ah ahVar2 = captionsSettingsActivity2;
                                    return ftcVar.L((SettingsFragment) obj2, ahVar2);
                                }
                            };
                            int i2 = SettingsFragment.ah;
                            settingsFragment2 = doz.k(R.xml.pref_typing_fragment, 6, oftVar2, null);
                        }
                        d dVar2 = new d(captionsSettingsActivity2.bj());
                        dVar2.s(R.id.fragment_captions_augmented_modality_input_preferences_container, settingsFragment2, "typing");
                        dVar2.i();
                    }

                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        if (r2 != 0) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
                if (this.t.ac() && !this.t.ah()) {
                    this.y.ifPresent(new Consumer(this) { // from class: cza
                        public final /* synthetic */ CaptionsSettingsActivity a;

                        {
                            this.a = this;
                        }

                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            if (r2 != 0) {
                                final bdy bdyVar = (bdy) obj;
                                final ah captionsSettingsActivity = this.a;
                                if (!captionsSettingsActivity.t.ah()) {
                                    SettingsFragment settingsFragment = (SettingsFragment) captionsSettingsActivity.bj().e("captions_for_calls");
                                    if (settingsFragment != null) {
                                        SettingsFragment.aG(settingsFragment, 6, new oft() { // from class: dak
                                            @Override // defpackage.oft
                                            public final Object a(Object obj2) {
                                                if (r3 != 0) {
                                                    ah ahVar = captionsSettingsActivity;
                                                    return bdyVar.j((SettingsFragment) obj2, ahVar);
                                                }
                                                ah ahVar2 = captionsSettingsActivity;
                                                return bdyVar.j((SettingsFragment) obj2, ahVar2);
                                            }
                                        }, 4);
                                    } else {
                                        oft oftVar = new oft() { // from class: dak
                                            @Override // defpackage.oft
                                            public final Object a(Object obj2) {
                                                if (r3 != 0) {
                                                    ah ahVar = captionsSettingsActivity;
                                                    return bdyVar.j((SettingsFragment) obj2, ahVar);
                                                }
                                                ah ahVar2 = captionsSettingsActivity;
                                                return bdyVar.j((SettingsFragment) obj2, ahVar2);
                                            }
                                        };
                                        int i = SettingsFragment.ah;
                                        settingsFragment = doz.k(R.xml.pref_captions_for_calls, 6, oftVar, null);
                                    }
                                    d dVar = new d(captionsSettingsActivity.bj());
                                    dVar.s(R.id.fragment_captions_augmented_modality_preferences_container, settingsFragment, "captions_for_calls");
                                    dVar.i();
                                }
                                SpannableString f = CaptionsSettingsActivity.f(captionsSettingsActivity.getString(R.string.captions_conference_disclaimer));
                                ViewStub viewStub = (ViewStub) captionsSettingsActivity.findViewById(R.id.captions_for_calls_disclaimer_stub);
                                if (viewStub != null) {
                                    viewStub.inflate();
                                    TextView textView = (TextView) captionsSettingsActivity.findViewById(R.id.caption_for_calls_settings_text);
                                    if (textView != null) {
                                        textView.setText(f);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            final ftc ftcVar = (ftc) obj;
                            final ah captionsSettingsActivity2 = this.a;
                            SettingsFragment settingsFragment2 = (SettingsFragment) captionsSettingsActivity2.bj().e("typing");
                            if (settingsFragment2 != null) {
                                settingsFragment2.aF(6, new oft() { // from class: dbz
                                    @Override // defpackage.oft
                                    public final Object a(Object obj2) {
                                        if (r3 != 0) {
                                            ah ahVar = captionsSettingsActivity2;
                                            return ftcVar.L((SettingsFragment) obj2, ahVar);
                                        }
                                        ah ahVar2 = captionsSettingsActivity2;
                                        return ftcVar.L((SettingsFragment) obj2, ahVar2);
                                    }
                                });
                            } else {
                                oft oftVar2 = new oft() { // from class: dbz
                                    @Override // defpackage.oft
                                    public final Object a(Object obj2) {
                                        if (r3 != 0) {
                                            ah ahVar = captionsSettingsActivity2;
                                            return ftcVar.L((SettingsFragment) obj2, ahVar);
                                        }
                                        ah ahVar2 = captionsSettingsActivity2;
                                        return ftcVar.L((SettingsFragment) obj2, ahVar2);
                                    }
                                };
                                int i2 = SettingsFragment.ah;
                                settingsFragment2 = doz.k(R.xml.pref_typing_fragment, 6, oftVar2, null);
                            }
                            d dVar2 = new d(captionsSettingsActivity2.bj());
                            dVar2.s(R.id.fragment_captions_augmented_modality_input_preferences_container, settingsFragment2, "typing");
                            dVar2.i();
                        }

                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            if (r2 != 0) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                }
            }
        }
        if (this.t.R()) {
            z(R.string.captions_settings_download_banner_key);
        } else {
            z(R.string.captions_settings_model_not_available_banner_key);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ah, defpackage.ni, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1985 && Settings.canDrawOverlays(this)) {
            A();
        }
    }

    @Override // defpackage.czi, defpackage.bin, defpackage.ah, defpackage.ni, defpackage.ch, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        eqg eqgVar = this.D;
        eqgVar.a("CaptionsSettingsActivity", "onCreate");
        eqgVar.h(new Runnable() { // from class: czg
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Code restructure failed: missing block: B:67:0x02c6, code lost:
                if (r2.equals("android.intent.action.VIEW") != false) goto L54;
             */
            /* JADX WARN: Type inference failed for: r0v36, types: [java.lang.Object, hdy] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                String string;
                String string2;
                String action;
                ol olVar;
                CaptionsSettingsActivity captionsSettingsActivity = CaptionsSettingsActivity.this;
                captionsSettingsActivity.setContentView(R.layout.activity_captions_settings);
                aez.g(captionsSettingsActivity, R.xml.pref_additional);
                aez.g(captionsSettingsActivity, R.xml.pref_service_enabled);
                TextView textView = (TextView) captionsSettingsActivity.findViewById(R.id.live_caption_settings_text_body);
                textView.setMovementMethod(LinkMovementMethod.getInstance());
                cji cjiVar = captionsSettingsActivity.t;
                ((lpe) ((lpe) CaptionsSettingsActivity.p.e()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity", "createSettingsBodyText", 718, "CaptionsSettingsActivity.java")).v("createSettingsBodyText(): Multilang: %s", Boolean.valueOf(cjiVar.T()));
                if (captionsSettingsActivity.t.ac()) {
                    captionsSettingsActivity.y.isPresent();
                    captionsSettingsActivity.y.get();
                    string = captionsSettingsActivity.getString(R.string.captions_settings_lr_info_text_body);
                } else {
                    string = captionsSettingsActivity.getString(R.string.captions_settings_info_text_body);
                }
                if (cjiVar.T()) {
                    string2 = "";
                } else {
                    string2 = captionsSettingsActivity.getString(R.string.captions_settings_info_text_body_english_only);
                }
                char c = 0;
                textView.setText(CaptionsSettingsActivity.f(TextUtils.concat(captionsSettingsActivity.getText(R.string.captions_settings_info_text_body_header), string, captionsSettingsActivity.getString(R.string.captions_songs_support, string2)).toString()));
                ((TextView) captionsSettingsActivity.findViewById(R.id.live_caption_settings_text_bullets)).setText(CaptionsSettingsActivity.f(captionsSettingsActivity.getString(R.string.captions_settings_info_text_bullets)));
                LinearLayout linearLayout = (LinearLayout) captionsSettingsActivity.findViewById(R.id.live_caption_settings_footer_container);
                int i = us.a;
                linearLayout.setOrientation(1);
                ((TextView) captionsSettingsActivity.findViewById(R.id.captions_footer_learn_more)).setOnClickListener(new czb(captionsSettingsActivity, 1));
                captionsSettingsActivity.G = (CaptionsServiceEnabledPreferenceFragment) captionsSettingsActivity.bj().d(R.id.fragment_captions_service_enabled_preference);
                CaptionsServiceEnabledPreferenceFragment captionsServiceEnabledPreferenceFragment = captionsSettingsActivity.G;
                if (captionsServiceEnabledPreferenceFragment != null) {
                    captionsServiceEnabledPreferenceFragment.c = captionsSettingsActivity;
                    captionsSettingsActivity.r.a(captionsSettingsActivity.J);
                }
                captionsSettingsActivity.F = (CaptionsAdditionalSettingsPreferenceFragment) captionsSettingsActivity.bj().d(R.id.fragment_captions_volume_control_preference);
                CaptionsAdditionalSettingsPreferenceFragment captionsAdditionalSettingsPreferenceFragment = captionsSettingsActivity.F;
                if (captionsAdditionalSettingsPreferenceFragment != null) {
                    captionsAdditionalSettingsPreferenceFragment.c = captionsSettingsActivity;
                }
                captionsSettingsActivity.H = (cyy) new acj(captionsSettingsActivity).a(cyy.class);
                if (captionsSettingsActivity.t.ah()) {
                    d dVar = new d(captionsSettingsActivity.bj());
                    dVar.l(captionsSettingsActivity.G);
                    dVar.i();
                    d dVar2 = new d(captionsSettingsActivity.bj());
                    dVar2.l(captionsSettingsActivity.F);
                    dVar2.i();
                    linearLayout.setVisibility(8);
                    czn cznVar = captionsSettingsActivity.w;
                    cyy cyyVar = captionsSettingsActivity.H;
                    czb czbVar = new czb(captionsSettingsActivity, 2);
                    czb czbVar2 = new czb(captionsSettingsActivity, 3);
                    ogo.e(cyyVar, "settingsModelAvailableViewModel");
                    SettingsFragment settingsFragment = (SettingsFragment) captionsSettingsActivity.bj().e("basic_settings_fragment");
                    if (settingsFragment != null) {
                        SettingsFragment.aG(settingsFragment, 6, new czu((czy) cznVar, 1), 4);
                    } else {
                        int i2 = SettingsFragment.ah;
                        settingsFragment = doz.k(R.xml.pref_basic_settings_fragment, 6, new czu((czy) cznVar, 0), null);
                    }
                    d dVar3 = new d(captionsSettingsActivity.bj());
                    dVar3.s(R.id.basic_settings_fragment_container, settingsFragment, "basic_settings_fragment");
                    dVar3.i();
                    czy czyVar = (czy) cznVar;
                    czyVar.o = cyyVar;
                    czyVar.l = captionsSettingsActivity;
                    czyVar.m = czbVar;
                    czyVar.n = czbVar2;
                } else {
                    captionsSettingsActivity.s();
                }
                abl ablVar = captionsSettingsActivity.H.b;
                if (ablVar.a() != null) {
                    captionsSettingsActivity.h(((Boolean) ablVar.a()).booleanValue());
                }
                ablVar.d(captionsSettingsActivity, new czf(captionsSettingsActivity, 0));
                captionsSettingsActivity.H.b(captionsSettingsActivity.s, captionsSettingsActivity.C);
                if (captionsSettingsActivity.t.ab() && !captionsSettingsActivity.B.isEmpty() && ((hik) ((ftc) captionsSettingsActivity.B.get()).a.f()).a && captionsSettingsActivity.v.G(cpb.a)) {
                    String s = captionsSettingsActivity.t.s();
                    String r = captionsSettingsActivity.t.r();
                    captionsSettingsActivity.B.isPresent();
                    try {
                        captionsSettingsActivity.B.get();
                        olVar = captionsSettingsActivity.h;
                    } catch (IllegalArgumentException e) {
                        ((lpe) ((lpe) ((lpe) CaptionsSettingsActivity.p.h()).i(e)).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity", "launchSurvey", (char) 773, "CaptionsSettingsActivity.java")).s("launchSurvey(): launchSurvey with exception");
                    }
                    if (!TextUtils.isEmpty(s)) {
                        if (!TextUtils.isEmpty(r)) {
                            Intent intent = new Intent();
                            intent.setClassName(captionsSettingsActivity, "com.google.android.apps.miphone.aiai.common.survey.impl.SurveyActivity");
                            intent.putExtra("trigger_id", s);
                            intent.putExtra("api_key", r);
                            intent.setFlags(65536);
                            olVar.a("AIAI_SURVEY_ACTIVITY", new or(), new epr()).b(intent);
                            captionsSettingsActivity.v.N(cpb.a);
                        } else {
                            throw new IllegalArgumentException("apiKey cannot be empty");
                        }
                    } else {
                        throw new IllegalArgumentException("triggerId cannot be empty");
                    }
                }
                dwy.e(new cyz(captionsSettingsActivity, 3));
                Intent intent2 = captionsSettingsActivity.getIntent();
                if (intent2 != null && (action = intent2.getAction()) != null) {
                    switch (action.hashCode()) {
                        case -1888233212:
                            if (action.equals("com.android.settings.action.live_caption_from_qs")) {
                                c = 2;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1173171990:
                            break;
                        case 639607117:
                            if (action.equals("com.android.settings.action.live_caption_from_notification")) {
                                c = 4;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1321575987:
                            if (action.equals("com.android.settings.action.live_caption_from_pixel_tips")) {
                                c = 3;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1857887084:
                            if (action.equals("com.android.settings.action.live_caption")) {
                                c = 1;
                                break;
                            }
                            c = 65535;
                            break;
                        default:
                            c = 65535;
                            break;
                    }
                    if (c != 0) {
                        if (c != 1) {
                            if (c != 2) {
                                if (c != 3) {
                                    if (c != 4) {
                                        ((lpe) CaptionsSettingsActivity.p.l().j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity", "logEntryAccessedInBackground", 554, "CaptionsSettingsActivity.java")).v("Unknown action: %s", action);
                                    } else {
                                        captionsSettingsActivity.z.execute(new cyz(captionsSettingsActivity, 9));
                                    }
                                } else {
                                    captionsSettingsActivity.z.execute(new cyz(captionsSettingsActivity, 8));
                                }
                            } else {
                                captionsSettingsActivity.z.execute(new cyz(captionsSettingsActivity, 7));
                            }
                        } else {
                            captionsSettingsActivity.z.execute(new cyz(captionsSettingsActivity, 6));
                        }
                    } else if (intent2.getData() != null) {
                        captionsSettingsActivity.z.execute(new cyz(captionsSettingsActivity, 5));
                    }
                }
                captionsSettingsActivity.A.ifPresent(new czc(2));
            }
        });
    }

    @Override // defpackage.czi, defpackage.ah, android.app.Activity
    public final void onDestroy() {
        eqg eqgVar = this.D;
        eqgVar.a("CaptionsSettingsActivity", "onDestroy");
        eqgVar.h(new cyz(this, 0));
        super.onDestroy();
    }

    @Override // defpackage.ah, defpackage.ni, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        ((lpe) ((lpe) p.f()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity", "onRequestPermissionsResult", 605, "CaptionsSettingsActivity.java")).K("onRequestPermissionsResult(): permission returned: %d, %s, %s", Integer.valueOf(i), Arrays.asList(strArr), Arrays.toString(iArr));
        if (i == 1984 && strArr[0].equals("android.permission.RECORD_AUDIO") && iArr[0] == 0) {
            A();
        }
    }

    @Override // defpackage.ah, android.app.Activity
    public final void onResume() {
        super.onResume();
        Intent intent = getIntent();
        if (!this.M && intent != null && intent.getBooleanExtra("extra_activity_focus_bottom", false)) {
            ((lpe) ((lpe) p.e()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity", "maybeFocusBottom", 688, "CaptionsSettingsActivity.java")).s("maybeFocusBottom(): Moving scrollview focus to bottom!");
            NestedScrollView nestedScrollView = (NestedScrollView) findViewById(R.id.captions_settings_scroll_view);
            nestedScrollView.postDelayed(new cyz(nestedScrollView, 4), 300L);
            this.M = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ah, android.app.Activity
    public final void onStart() {
        eqg eqgVar = this.D;
        eqgVar.a("CaptionsSettingsActivity", "onStart");
        eqgVar.h(new cyz(this, 10));
        super.onStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ah, android.app.Activity
    public final void onStop() {
        eqg eqgVar = this.D;
        eqgVar.a("CaptionsSettingsActivity", "onStop");
        eqgVar.h(new cyz(this, 2));
        super.onStop();
    }

    @Override // defpackage.daf
    public final void r(boolean z) {
        Optional optional = this.A;
        if (z) {
            optional.ifPresent(new czc(1));
        } else {
            optional.ifPresent(new czc(0));
        }
    }

    public final void s() {
        BannerMessagePreference g = g(R.string.captions_settings_missing_permissions_banner_key);
        if (g == null) {
            ((lpe) ((lpe) p.h()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity", "maybeShowPermissionsView", 420, "CaptionsSettingsActivity.java")).s("maybeShowPermissionsView(): Permissions banner message not found, skipping permissions check");
        } else if (!dor.v(this)) {
            g.M(true);
            g.l(R.string.captions_settings_missing_permissions_button);
            g.j(new czb(this, 4));
        } else {
            g.M(false);
        }
    }

    public final void t() {
        if (!Settings.canDrawOverlays(this)) {
            startActivityForResult(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:".concat(String.valueOf(getPackageName())))), 1985);
        }
        if (checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            u();
        }
    }

    final void u() {
        tk.a(this, new String[]{"android.permission.RECORD_AUDIO"}, 1984);
    }

    public final void v() {
        if (this.E.get()) {
            return;
        }
        new AlertDialog.Builder(this).setTitle(getString(R.string.captions_settings_download_dialog_title, new Object[]{Long.valueOf(this.K.d() >> 20)})).setMessage(R.string.captions_settings_download_dialog_message).setPositiveButton(R.string.captions_settings_download_dialog_download_now, new DialogInterface.OnClickListener() { // from class: cze
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ((lpe) ((lpe) CaptionsSettingsActivity.p.e()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity", "downloadClicked", 710, "CaptionsSettingsActivity.java")).s("downloadClicked(): triggering foreground download");
                final CaptionsSettingsActivity captionsSettingsActivity = CaptionsSettingsActivity.this;
                captionsSettingsActivity.E.set(true);
                final cyq cyqVar = captionsSettingsActivity.I;
                pac pacVar = new pac(captionsSettingsActivity);
                cyqVar.b.i(cyp.DOWNLOAD_IN_PROGRESS);
                lph lphVar = ckz.a;
                captionsSettingsActivity.startService(new Intent(captionsSettingsActivity, CaptionsDownloadService.class));
                mgb.Q(lxz.h(lys.g(maf.q(ckz.a(captionsSettingsActivity)), new kza() { // from class: cyk
                    @Override // defpackage.kza
                    public final Object a(Object obj) {
                        cky ckyVar = (cky) obj;
                        try {
                            ckyVar.b.g(new cyo(cyq.this, ckyVar, captionsSettingsActivity));
                            return ckyVar;
                        } catch (RemoteException e) {
                            throw new IllegalStateException(e);
                        }
                    }
                }, cyqVar.c), Throwable.class, new lzc() { // from class: cyl
                    @Override // defpackage.lzc
                    public final man a(Object obj) {
                        Throwable th = (Throwable) obj;
                        ((lpe) ((lpe) ((lpe) cyq.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/captions/settingsui/data/ForegroundDownloadViewModel", "setupForegroundDownload", (char) 201, "ForegroundDownloadViewModel.java")).s("startForegroundDownload(): Remote error setting up the foreground download");
                        return mgb.H(th);
                    }
                }, cyqVar.c), new cyn(cyqVar, pacVar), cyqVar.c);
            }
        }).setNegativeButton(17039360, (DialogInterface.OnClickListener) null).create().show();
    }

    @Override // defpackage.daf
    public final void w(boolean z) {
        int i;
        if (z) {
            if (tx.b(this, "android.permission.RECORD_AUDIO") == 0) {
                i = 1;
            } else {
                ((lpe) ((lpe) p.f()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity", "handleVolumeControlSwitchChange", 574, "CaptionsSettingsActivity.java")).s("handleVolumeControlSwitchChange(): permission denied");
                u();
                return;
            }
        } else {
            i = 2;
        }
        this.q.g(i);
    }
}
