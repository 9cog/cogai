package defpackage;

import android.content.Intent;
import androidx.preference.Preference;
import com.google.android.apps.miphone.aiai.translate.settings.settingsui.captions.LiveCaptionLanguagePortalActivity;
import com.google.android.as.R;
import j$.util.Optional;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: dau  reason: default package */
/* loaded from: classes.dex */
public final class dau implements clw {
    public Preference a;
    private final clx b;
    private final cji c;

    public dau(clx clxVar, cji cjiVar) {
        this.b = clxVar;
        this.c = cjiVar;
    }

    @Override // defpackage.clo
    public final void aY(final lgy lgyVar) {
        dor.a(new Runnable() { // from class: dat
            @Override // java.lang.Runnable
            public final void run() {
                Preference preference = dau.this.a;
                if (preference == null) {
                    return;
                }
                int size = clu.a(lgyVar).size();
                preference.n(preference.i.getResources().getQuantityString(R.plurals.translate_language_chooser_summary, size, Integer.valueOf(size)));
            }
        });
    }

    public final void e(final Preference preference) {
        this.a = preference;
        this.c.am();
        preference.L(preference.i.getString(R.string.multilang_language_chooser_title));
        preference.n("");
        this.b.t(this);
        preference.n = new aed() { // from class: das
            @Override // defpackage.aed
            public final void a(Preference preference2) {
                Intent intent = new Intent();
                Preference preference3 = Preference.this;
                intent.setClass(preference3.i, LiveCaptionLanguagePortalActivity.class);
                preference3.i.startActivity(intent);
            }
        };
    }

    public final void h() {
        Preference preference = this.a;
        if (preference == null) {
            return;
        }
        preference.n = null;
        this.a = null;
        this.b.m(this);
    }

    @Override // defpackage.clw
    public final /* synthetic */ void a() {
    }

    @Override // defpackage.clw
    public final /* synthetic */ void f() {
    }

    @Override // defpackage.clw
    public final /* synthetic */ void g() {
    }

    @Override // defpackage.clw
    public final /* synthetic */ void i() {
    }

    @Override // defpackage.clo
    public final /* synthetic */ void c(boolean z) {
    }

    @Override // defpackage.clw
    public final /* synthetic */ void d(Locale locale) {
    }

    @Override // defpackage.clw
    public final /* synthetic */ void j(Locale locale) {
    }

    @Override // defpackage.clw
    public final /* synthetic */ void k(Optional optional, dzi dziVar) {
    }
}
