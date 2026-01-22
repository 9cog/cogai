package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import androidx.preference.SwitchPreference;
import androidx.preference.TwoStatePreference;
import com.android.settingslib.widget.BannerMessagePreference;
import com.android.settingslib.widget.FooterPreference;
import com.android.settingslib.widget.IllustrationPreference;
import com.android.settingslib.widget.MainSwitchPreference;
import com.android.settingslib.widget.TwoTargetSwitchPreference;
import com.google.android.apps.miphone.aiai.common.settings.ui.SettingsFragment;
import com.google.android.as.R;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: czy  reason: default package */
/* loaded from: classes.dex */
public final class czy implements czn, cos {
    public static final lph a = flc.a;
    public final cji b;
    public final cnt c;
    public final cic d;
    public final cot e;
    public final Optional f;
    public final Optional g;
    public Preference h;
    public SwitchPreference i;
    public SwitchPreference j;
    public TwoTargetSwitchPreference k;
    public daf l;
    public View.OnClickListener m;
    public View.OnClickListener n;
    public cyy o;
    public final List p;
    private final crk q;
    private final cly r;
    private MainSwitchPreference s;
    private BannerMessagePreference t;
    private BannerMessagePreference u;

    public czy(cji cjiVar, crk crkVar, cnt cntVar, cic cicVar, cot cotVar, cly clyVar, Optional optional, Optional optional2) {
        ogo.e(cjiVar, "captionsConfig");
        ogo.e(crkVar, "captionsResourceManager");
        ogo.e(cntVar, "captionsEventLogger");
        ogo.e(cicVar, "captionsComponentsManager");
        ogo.e(cotVar, "captionsManager");
        ogo.e(clyVar, "requiredLanguagesProvider");
        ogo.e(optional, "multilangActivityAttacherOptional");
        ogo.e(optional2, "expressiveCaptionSettingsAttacher");
        this.b = cjiVar;
        this.q = crkVar;
        this.c = cntVar;
        this.d = cicVar;
        this.e = cotVar;
        this.r = clyVar;
        this.f = optional;
        this.g = optional2;
        this.p = new ArrayList();
    }

    private final void d() {
        boolean e = this.e.e();
        MainSwitchPreference mainSwitchPreference = this.s;
        if (mainSwitchPreference != null) {
            mainSwitchPreference.j(e);
        }
        daf dafVar = this.l;
        if (dafVar != null) {
            dafVar.r(e);
        }
    }

    @Override // defpackage.cos
    public final void a(boolean z) {
        d();
    }

    public final void b(final SettingsFragment settingsFragment) {
        ogo.e(settingsFragment, "fragment");
        Preference a2 = settingsFragment.a(settingsFragment.N(R.string.captions_settings_illustration_key));
        if (a2 != null) {
            IllustrationPreference illustrationPreference = (IllustrationPreference) a2;
            illustrationPreference.j(R.string.captions_illustration_content_description);
            illustrationPreference.Z();
            Preference a3 = settingsFragment.a(settingsFragment.N(R.string.captions_settings_service_enabled_switch_key));
            if (a3 != null) {
                MainSwitchPreference mainSwitchPreference = (MainSwitchPreference) a3;
                mainSwitchPreference.ae(new bjc() { // from class: czq
                    @Override // defpackage.bjc
                    public final void aR(boolean z) {
                        boolean z2;
                        String str;
                        czy czyVar = czy.this;
                        cot cotVar = czyVar.e;
                        Boolean bool = null;
                        if (cotVar.e() == z) {
                            cotVar = null;
                        }
                        if (cotVar != null) {
                            if (z) {
                                czyVar.c.b(1);
                            } else {
                                czyVar.c.h(1);
                            }
                            cotVar.g(z, "Toggle preference changed");
                            bool = true;
                        }
                        if (bool != null) {
                            bool.booleanValue();
                            daf dafVar = czyVar.l;
                            if (dafVar != null) {
                                dafVar.r(z);
                            }
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        loq l = czy.a.l();
                        if (true != z2) {
                            str = "Fail to toggle the switch.";
                        } else {
                            str = "Successfully toggle the switch.";
                        }
                        l.s(str);
                    }
                });
                d();
                this.p.add(mainSwitchPreference);
                this.s = mainSwitchPreference;
                Preference a4 = settingsFragment.a(settingsFragment.N(R.string.captions_settings_download_banner_key));
                if (a4 != null) {
                    BannerMessagePreference bannerMessagePreference = (BannerMessagePreference) a4;
                    bannerMessagePreference.l(R.string.captions_settings_download_button);
                    bannerMessagePreference.j(this.m);
                    this.t = bannerMessagePreference;
                    Preference a5 = settingsFragment.a(settingsFragment.N(R.string.captions_settings_model_not_available_banner_key));
                    if (a5 != null) {
                        this.u = (BannerMessagePreference) a5;
                        Preference a6 = settingsFragment.a(settingsFragment.N(R.string.captions_settings_missing_permissions_banner_key));
                        if (a6 != null) {
                            BannerMessagePreference bannerMessagePreference2 = (BannerMessagePreference) a6;
                            if (dor.v(settingsFragment.u())) {
                                bannerMessagePreference2.M(false);
                            } else {
                                bannerMessagePreference2.M(true);
                                bannerMessagePreference2.l(R.string.captions_settings_missing_permissions_button);
                                bannerMessagePreference2.j(this.n);
                            }
                            Preference a7 = settingsFragment.a(settingsFragment.N(R.string.captions_settings_language_chooser_key));
                            if (a7 != null) {
                                this.p.add(a7);
                                this.h = a7;
                                final Preference a8 = settingsFragment.a(settingsFragment.N(R.string.captions_settings_caption_preferences_key));
                                if (a8 != null) {
                                    a8.n = new aed() { // from class: czr
                                        @Override // defpackage.aed
                                        public final void a(Preference preference) {
                                            SettingsFragment.this.ah(new Intent("android.settings.CAPTIONING_SETTINGS"));
                                            cnt cntVar = this.c;
                                            Preference preference2 = a8;
                                            cntVar.w(preference2.q, dor.u(preference2));
                                        }
                                    };
                                    this.p.add(a8);
                                    Preference a9 = settingsFragment.a(settingsFragment.N(R.string.captions_settings_profanity_switch_key));
                                    if (a9 != null) {
                                        final SwitchPreference switchPreference = (SwitchPreference) a9;
                                        switchPreference.m = new aec() { // from class: czs
                                            @Override // defpackage.aec
                                            public final boolean a(Preference preference, Object obj) {
                                                Boolean bool;
                                                int i = r3;
                                                if (i != 0) {
                                                    if (i != 1) {
                                                        if (i != 2) {
                                                            ogo.c(obj, "null cannot be cast to non-null type kotlin.String");
                                                            ((ListPreference) switchPreference).o((String) obj);
                                                            this.c.w(preference.q, dor.u(preference));
                                                            return true;
                                                        }
                                                        ogo.c(obj, "null cannot be cast to non-null type kotlin.Boolean");
                                                        Boolean bool2 = (Boolean) obj;
                                                        boolean booleanValue = bool2.booleanValue();
                                                        Preference preference2 = switchPreference;
                                                        ((TwoStatePreference) preference2).j(booleanValue);
                                                        czy czyVar = this;
                                                        daf dafVar = czyVar.l;
                                                        if (dafVar != null) {
                                                            dafVar.w(bool2.booleanValue());
                                                            bool = true;
                                                        } else {
                                                            bool = null;
                                                        }
                                                        czyVar.c.w(preference2.q, dor.u(preference2));
                                                        return ogo.i(bool, true);
                                                    }
                                                    ogo.c(obj, "null cannot be cast to non-null type kotlin.Boolean");
                                                    ((TwoStatePreference) switchPreference).j(((Boolean) obj).booleanValue());
                                                    this.c.w(preference.q, dor.u(preference));
                                                    return true;
                                                }
                                                ogo.c(obj, "null cannot be cast to non-null type kotlin.Boolean");
                                                boolean booleanValue2 = ((Boolean) obj).booleanValue();
                                                Preference preference3 = switchPreference;
                                                ((TwoStatePreference) preference3).j(booleanValue2);
                                                this.c.w(preference3.q, dor.u(preference3));
                                                return true;
                                            }
                                        };
                                        this.p.add(switchPreference);
                                        Preference a10 = settingsFragment.a(settingsFragment.N(R.string.captions_settings_sound_labels_switch_key));
                                        if (a10 != null) {
                                            SwitchPreference switchPreference2 = (SwitchPreference) a10;
                                            this.p.add(switchPreference2);
                                            this.i = switchPreference2;
                                            Preference a11 = settingsFragment.a(settingsFragment.N(R.string.captions_settings_icon_in_volume_switch_key));
                                            if (a11 != null) {
                                                final SwitchPreference switchPreference3 = (SwitchPreference) a11;
                                                this.b.ak();
                                                switchPreference3.m = new aec() { // from class: czs
                                                    @Override // defpackage.aec
                                                    public final boolean a(Preference preference, Object obj) {
                                                        Boolean bool;
                                                        int i = r3;
                                                        if (i != 0) {
                                                            if (i != 1) {
                                                                if (i != 2) {
                                                                    ogo.c(obj, "null cannot be cast to non-null type kotlin.String");
                                                                    ((ListPreference) switchPreference3).o((String) obj);
                                                                    this.c.w(preference.q, dor.u(preference));
                                                                    return true;
                                                                }
                                                                ogo.c(obj, "null cannot be cast to non-null type kotlin.Boolean");
                                                                Boolean bool2 = (Boolean) obj;
                                                                boolean booleanValue = bool2.booleanValue();
                                                                Preference preference2 = switchPreference3;
                                                                ((TwoStatePreference) preference2).j(booleanValue);
                                                                czy czyVar = this;
                                                                daf dafVar = czyVar.l;
                                                                if (dafVar != null) {
                                                                    dafVar.w(bool2.booleanValue());
                                                                    bool = true;
                                                                } else {
                                                                    bool = null;
                                                                }
                                                                czyVar.c.w(preference2.q, dor.u(preference2));
                                                                return ogo.i(bool, true);
                                                            }
                                                            ogo.c(obj, "null cannot be cast to non-null type kotlin.Boolean");
                                                            ((TwoStatePreference) switchPreference3).j(((Boolean) obj).booleanValue());
                                                            this.c.w(preference.q, dor.u(preference));
                                                            return true;
                                                        }
                                                        ogo.c(obj, "null cannot be cast to non-null type kotlin.Boolean");
                                                        boolean booleanValue2 = ((Boolean) obj).booleanValue();
                                                        Preference preference3 = switchPreference3;
                                                        ((TwoStatePreference) preference3).j(booleanValue2);
                                                        this.c.w(preference3.q, dor.u(preference3));
                                                        return true;
                                                    }
                                                };
                                                this.p.add(switchPreference3);
                                                this.j = switchPreference3;
                                                Preference a12 = settingsFragment.a(settingsFragment.N(R.string.captions_settings_ec_effects_switch_key));
                                                if (a12 != null) {
                                                    TwoTargetSwitchPreference twoTargetSwitchPreference = (TwoTargetSwitchPreference) a12;
                                                    this.c.w(twoTargetSwitchPreference.q, dor.u(twoTargetSwitchPreference));
                                                    this.p.add(twoTargetSwitchPreference);
                                                    this.k = twoTargetSwitchPreference;
                                                    Preference a13 = settingsFragment.a(settingsFragment.N(R.string.captions_settings_enable_for_calls_key));
                                                    if (a13 != null) {
                                                        final ListPreference listPreference = (ListPreference) a13;
                                                        if (!this.b.J()) {
                                                            listPreference.M(false);
                                                        }
                                                        listPreference.m = new aec() { // from class: czs
                                                            @Override // defpackage.aec
                                                            public final boolean a(Preference preference, Object obj) {
                                                                Boolean bool;
                                                                int i = r3;
                                                                if (i != 0) {
                                                                    if (i != 1) {
                                                                        if (i != 2) {
                                                                            ogo.c(obj, "null cannot be cast to non-null type kotlin.String");
                                                                            ((ListPreference) listPreference).o((String) obj);
                                                                            this.c.w(preference.q, dor.u(preference));
                                                                            return true;
                                                                        }
                                                                        ogo.c(obj, "null cannot be cast to non-null type kotlin.Boolean");
                                                                        Boolean bool2 = (Boolean) obj;
                                                                        boolean booleanValue = bool2.booleanValue();
                                                                        Preference preference2 = listPreference;
                                                                        ((TwoStatePreference) preference2).j(booleanValue);
                                                                        czy czyVar = this;
                                                                        daf dafVar = czyVar.l;
                                                                        if (dafVar != null) {
                                                                            dafVar.w(bool2.booleanValue());
                                                                            bool = true;
                                                                        } else {
                                                                            bool = null;
                                                                        }
                                                                        czyVar.c.w(preference2.q, dor.u(preference2));
                                                                        return ogo.i(bool, true);
                                                                    }
                                                                    ogo.c(obj, "null cannot be cast to non-null type kotlin.Boolean");
                                                                    ((TwoStatePreference) listPreference).j(((Boolean) obj).booleanValue());
                                                                    this.c.w(preference.q, dor.u(preference));
                                                                    return true;
                                                                }
                                                                ogo.c(obj, "null cannot be cast to non-null type kotlin.Boolean");
                                                                boolean booleanValue2 = ((Boolean) obj).booleanValue();
                                                                Preference preference3 = listPreference;
                                                                ((TwoStatePreference) preference3).j(booleanValue2);
                                                                this.c.w(preference3.q, dor.u(preference3));
                                                                return true;
                                                            }
                                                        };
                                                        this.p.add(listPreference);
                                                        Preference a14 = settingsFragment.a(settingsFragment.N(R.string.captions_settings_preferred_tts_voice_key));
                                                        if (a14 != null) {
                                                            a14.M(false);
                                                            this.p.add(a14);
                                                            final Preference a15 = settingsFragment.a(settingsFragment.N(R.string.captions_settings_typing_voice_chooser_key));
                                                            if (a15 != null) {
                                                                if (!this.b.ac()) {
                                                                    a15.M(false);
                                                                }
                                                                a15.n = new aed() { // from class: czt
                                                                    @Override // defpackage.aed
                                                                    public final void a(Preference preference) {
                                                                        lph lphVar = czy.a;
                                                                        Intent className = new Intent().setFlags(268435456).setClassName(Preference.this.i, "com.google.android.apps.miphone.aiai.captions.settingsui.settingsfragments.typingimpl.TtsVoicesSelectionActivity");
                                                                        ogo.d(className, "setClassName(...)");
                                                                        settingsFragment.ah(className);
                                                                    }
                                                                };
                                                                this.p.add(a15);
                                                                Preference a16 = settingsFragment.a(settingsFragment.N(R.string.captions_settings_enable_typed_input_for_calls_key));
                                                                if (a16 != null) {
                                                                    final SwitchPreference switchPreference4 = (SwitchPreference) a16;
                                                                    if (!this.b.ac()) {
                                                                        switchPreference4.M(false);
                                                                    }
                                                                    switchPreference4.m = new aec() { // from class: czs
                                                                        @Override // defpackage.aec
                                                                        public final boolean a(Preference preference, Object obj) {
                                                                            Boolean bool;
                                                                            int i = r3;
                                                                            if (i != 0) {
                                                                                if (i != 1) {
                                                                                    if (i != 2) {
                                                                                        ogo.c(obj, "null cannot be cast to non-null type kotlin.String");
                                                                                        ((ListPreference) switchPreference4).o((String) obj);
                                                                                        this.c.w(preference.q, dor.u(preference));
                                                                                        return true;
                                                                                    }
                                                                                    ogo.c(obj, "null cannot be cast to non-null type kotlin.Boolean");
                                                                                    Boolean bool2 = (Boolean) obj;
                                                                                    boolean booleanValue = bool2.booleanValue();
                                                                                    Preference preference2 = switchPreference4;
                                                                                    ((TwoStatePreference) preference2).j(booleanValue);
                                                                                    czy czyVar = this;
                                                                                    daf dafVar = czyVar.l;
                                                                                    if (dafVar != null) {
                                                                                        dafVar.w(bool2.booleanValue());
                                                                                        bool = true;
                                                                                    } else {
                                                                                        bool = null;
                                                                                    }
                                                                                    czyVar.c.w(preference2.q, dor.u(preference2));
                                                                                    return ogo.i(bool, true);
                                                                                }
                                                                                ogo.c(obj, "null cannot be cast to non-null type kotlin.Boolean");
                                                                                ((TwoStatePreference) switchPreference4).j(((Boolean) obj).booleanValue());
                                                                                this.c.w(preference.q, dor.u(preference));
                                                                                return true;
                                                                            }
                                                                            ogo.c(obj, "null cannot be cast to non-null type kotlin.Boolean");
                                                                            boolean booleanValue2 = ((Boolean) obj).booleanValue();
                                                                            Preference preference3 = switchPreference4;
                                                                            ((TwoStatePreference) preference3).j(booleanValue2);
                                                                            this.c.w(preference3.q, dor.u(preference3));
                                                                            return true;
                                                                        }
                                                                    };
                                                                    this.p.add(switchPreference4);
                                                                    Preference a17 = settingsFragment.a(settingsFragment.N(R.string.captions_settings_footer_key));
                                                                    if (a17 != null) {
                                                                        FooterPreference footerPreference = (FooterPreference) a17;
                                                                        footerPreference.L(settingsFragment.w().getText(R.string.footer_description));
                                                                        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: czo
                                                                            @Override // android.view.View.OnClickListener
                                                                            public final void onClick(View view) {
                                                                                lph lphVar = czy.a;
                                                                                Intent intent = new Intent("android.intent.action.VIEW");
                                                                                SettingsFragment settingsFragment2 = SettingsFragment.this;
                                                                                Intent data = intent.setData(Uri.parse(settingsFragment2.N(R.string.live_caption_help_center_uri)));
                                                                                ogo.d(data, "setData(...)");
                                                                                settingsFragment2.ah(data);
                                                                            }
                                                                        };
                                                                        if (footerPreference.a != onClickListener) {
                                                                            footerPreference.a = onClickListener;
                                                                            footerPreference.e();
                                                                        }
                                                                        if (!this.b.T()) {
                                                                            this.b.am();
                                                                        } else {
                                                                            this.f.ifPresent(new czp(new czu(this, 3), 0));
                                                                        }
                                                                        if (this.b.Q()) {
                                                                            this.g.ifPresent(new czp(new czu(this, 2), 2));
                                                                        }
                                                                        cyy cyyVar = this.o;
                                                                        if (cyyVar != null) {
                                                                            final czx czxVar = new czx(settingsFragment, this, 0);
                                                                            cyyVar.b.d(settingsFragment, new abm() { // from class: czw
                                                                                @Override // defpackage.abm
                                                                                public final /* synthetic */ void a(Object obj) {
                                                                                    oft.this.a(obj);
                                                                                }

                                                                                public final boolean equals(Object obj) {
                                                                                    if ((obj instanceof abm) && (obj instanceof czw)) {
                                                                                        return ogo.i(oft.this, oft.this);
                                                                                    }
                                                                                    return false;
                                                                                }

                                                                                public final int hashCode() {
                                                                                    return oft.this.hashCode();
                                                                                }
                                                                            });
                                                                            cyyVar.b(this.q, this.r);
                                                                        }
                                                                        cyy cyyVar2 = this.o;
                                                                        if (cyyVar2 != null) {
                                                                            abl ablVar = cyyVar2.b;
                                                                            Boolean bool = (Boolean) ablVar.a();
                                                                            if (bool != null) {
                                                                                c(bool.booleanValue(), settingsFragment);
                                                                            }
                                                                            final czx czxVar2 = new czx(this, settingsFragment, 1);
                                                                            ablVar.d(settingsFragment, new abm() { // from class: czw
                                                                                @Override // defpackage.abm
                                                                                public final /* synthetic */ void a(Object obj) {
                                                                                    oft.this.a(obj);
                                                                                }

                                                                                public final boolean equals(Object obj) {
                                                                                    if ((obj instanceof abm) && (obj instanceof czw)) {
                                                                                        return ogo.i(oft.this, oft.this);
                                                                                    }
                                                                                    return false;
                                                                                }

                                                                                public final int hashCode() {
                                                                                    return oft.this.hashCode();
                                                                                }
                                                                            });
                                                                        }
                                                                        this.e.a(this);
                                                                        return;
                                                                    }
                                                                    throw new IllegalArgumentException("Required value was null.");
                                                                }
                                                                throw new IllegalArgumentException("Required value was null.");
                                                            }
                                                            throw new IllegalArgumentException("Required value was null.");
                                                        }
                                                        throw new IllegalArgumentException("Required value was null.");
                                                    }
                                                    throw new IllegalArgumentException("Required value was null.");
                                                }
                                                throw new IllegalArgumentException("Required value was null.");
                                            }
                                            throw new IllegalArgumentException("Required value was null.");
                                        }
                                        throw new IllegalArgumentException("Required value was null.");
                                    }
                                    throw new IllegalArgumentException("Required value was null.");
                                }
                                throw new IllegalArgumentException("Required value was null.");
                            }
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    throw new IllegalArgumentException("Required value was null.");
                }
                throw new IllegalArgumentException("Required value was null.");
            }
            throw new IllegalArgumentException("Required value was null.");
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    public final void c(boolean z, SettingsFragment settingsFragment) {
        MainSwitchPreference mainSwitchPreference;
        if (z && dor.v(settingsFragment.u()) && (mainSwitchPreference = this.s) != null) {
            mainSwitchPreference.F(true);
        }
        if (this.b.R()) {
            BannerMessagePreference bannerMessagePreference = this.t;
            if (bannerMessagePreference != null) {
                bannerMessagePreference.M(!z);
                return;
            }
            return;
        }
        BannerMessagePreference bannerMessagePreference2 = this.u;
        if (bannerMessagePreference2 != null) {
            bannerMessagePreference2.M(!z);
        }
    }
}
