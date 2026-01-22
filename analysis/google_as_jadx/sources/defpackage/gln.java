package defpackage;

import android.content.Context;
import android.content.Intent;
import com.google.android.apps.miphone.aiai.speech.languagepacks.settings.ui.SettingsActivity;
import com.google.android.as.R;
import j$.util.Optional;
/* compiled from: PG */
/* renamed from: gln  reason: default package */
/* loaded from: classes.dex */
public final class gln implements gfb {
    private final Context a;
    private final hdy b;

    public gln(Context context, hdy hdyVar) {
        this.a = context;
        this.b = hdyVar;
    }

    @Override // defpackage.gfb
    public final int a() {
        return R.xml.language_pack_settings_entry;
    }

    @Override // defpackage.gfb
    public final Optional b() {
        return Optional.of(new Intent(this.a, SettingsActivity.class));
    }

    @Override // defpackage.gfb
    public final String c() {
        return this.a.getString(R.string.language_pack_settings_pref_key);
    }

    @Override // defpackage.gfb
    public final boolean d() {
        return ((gjm) this.b.f()).k;
    }

    @Override // defpackage.gfb
    public final void e() {
    }
}
