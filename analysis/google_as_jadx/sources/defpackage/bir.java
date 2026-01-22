package defpackage;

import android.content.Intent;
import android.text.style.ClickableSpan;
import android.view.View;
import com.android.settingslib.widget.FooterPreference;
/* compiled from: PG */
/* renamed from: bir  reason: default package */
/* loaded from: classes.dex */
public final class bir extends ClickableSpan {
    final /* synthetic */ Intent a;
    final /* synthetic */ FooterPreference b;

    public bir(FooterPreference footerPreference, Intent intent) {
        this.a = intent;
        this.b = footerPreference;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        this.b.i.startActivity(this.a);
    }
}
