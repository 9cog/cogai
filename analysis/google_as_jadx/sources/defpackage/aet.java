package defpackage;

import android.text.TextUtils;
import androidx.preference.Preference;
/* compiled from: PG */
/* renamed from: aet  reason: default package */
/* loaded from: classes.dex */
final class aet {
    final int a;
    final int b;
    final String c;

    public aet(Preference preference) {
        this.c = preference.getClass().getName();
        this.a = preference.x;
        this.b = preference.y;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof aet)) {
            return false;
        }
        aet aetVar = (aet) obj;
        if (this.a != aetVar.a || this.b != aetVar.b || !TextUtils.equals(this.c, aetVar.c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((((this.a + 527) * 31) + this.b) * 31) + this.c.hashCode();
    }
}
