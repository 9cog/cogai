package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
/* compiled from: PG */
/* renamed from: tm  reason: default package */
/* loaded from: classes.dex */
public final class tm {
    final Bundle a;
    public final boolean b;
    boolean c;
    @Deprecated
    public int d;
    public final CharSequence e;
    public final PendingIntent f;
    public final ta[] g;
    private IconCompat h;

    public tm(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, ta[] taVarArr) {
        this.c = true;
        this.h = iconCompat;
        int i = iconCompat.b;
        if ((i == -1 ? ta.F(iconCompat.c) : i) == 2) {
            this.d = iconCompat.a();
        }
        this.e = to.c(charSequence);
        this.f = pendingIntent;
        this.a = bundle;
        this.g = taVarArr;
        this.b = true;
        this.c = true;
    }

    public final IconCompat a() {
        int i;
        if (this.h == null && (i = this.d) != 0) {
            this.h = IconCompat.f(null, "", i);
        }
        return this.h;
    }
}
