package defpackage;

import android.content.Context;
import android.content.Intent;
import com.google.android.as.R;
import j$.util.Optional;
/* compiled from: PG */
/* renamed from: cac  reason: default package */
/* loaded from: classes.dex */
public final class cac implements gfb {
    private final Context a;
    private final Class b;

    public cac(Context context, Class cls) {
        this.a = context;
        this.b = cls;
    }

    @Override // defpackage.gfb
    public final int a() {
        return R.xml.keyboard_suggestions_privacy_hub_settings_entry;
    }

    @Override // defpackage.gfb
    public final Optional b() {
        return Optional.of(new Intent(this.a, this.b));
    }

    @Override // defpackage.gfb
    public final String c() {
        return this.a.getString(R.string.pref_keyboard_suggestions_privacy_hub_settings_entry_key);
    }

    @Override // defpackage.gfb
    public final /* synthetic */ boolean d() {
        return true;
    }

    @Override // defpackage.gfb
    public final void e() {
    }
}
