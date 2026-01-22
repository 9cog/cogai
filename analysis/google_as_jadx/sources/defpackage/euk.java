package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ShortcutInfo;
import android.text.TextUtils;
import j$.time.Instant;
/* compiled from: PG */
/* renamed from: euk  reason: default package */
/* loaded from: classes.dex */
public final class euk {
    public final Integer a;
    public final ete b;
    public final long c;
    public final int d;
    public final int e;
    public final int f;
    public final String g;

    public euk() {
        this((ete) null, 0L, 0, 0, 0, (String) null, 127);
    }

    public final ewo a(Context context) {
        ShortcutInfo shortcutInfo;
        ewf ewfVar;
        ComponentName unflattenFromString;
        ogo.e(context, "context");
        ogo.e(context, "context");
        evx evxVar = evx.a;
        ete eteVar = this.b;
        evx s = fha.s(eteVar.f);
        ogo.e(context, "context");
        evf evfVar = eteVar.e;
        String str = evfVar.b;
        if (str != null) {
            ShortcutInfo.Builder builder = new ShortcutInfo.Builder(context, str);
            String str2 = evfVar.c;
            if (str2 != null && (unflattenFromString = ComponentName.unflattenFromString(str2)) != null) {
                builder.setActivity(unflattenFromString);
            }
            String str3 = evfVar.d;
            if (str3 != null && !TextUtils.isEmpty(str3)) {
                builder.setShortLabel(evfVar.d);
            }
            shortcutInfo = builder.build();
        } else {
            shortcutInfo = null;
        }
        ewi ewiVar = new ewi(s, eteVar.b, eteVar.c, eteVar.d, shortcutInfo, 0.0f, 32);
        int i = this.d;
        int i2 = this.e;
        int i3 = this.f;
        String str4 = this.g;
        ewv n = fha.n(i);
        if (str4 != null) {
            ewfVar = new ewf(str4);
        } else {
            ewfVar = null;
        }
        Instant ofEpochMilli = Instant.ofEpochMilli(this.c);
        ogo.d(ofEpochMilli, "ofEpochMilli(...)");
        return new ewo(ewiVar, n, i2, i3, ewfVar, ofEpochMilli);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof euk)) {
            return false;
        }
        euk eukVar = (euk) obj;
        if (ogo.i(this.a, eukVar.a) && ogo.i(this.b, eukVar.b) && this.c == eukVar.c && this.d == eukVar.d && this.e == eukVar.e && this.f == eukVar.f && ogo.i(this.g, eukVar.g)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        Integer num = this.a;
        int i = 0;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int hashCode2 = (hashCode * 31) + this.b.hashCode();
        long j = this.c;
        int i2 = this.d;
        int i3 = this.e;
        int i4 = this.f;
        String str = this.g;
        if (str != null) {
            i = str.hashCode();
        }
        return (((((((((hashCode2 * 31) + a.l(j)) * 31) + i2) * 31) + i3) * 31) + i4) * 31) + i;
    }

    public final String toString() {
        return "NotificationEntity(id=" + this.a + ", appTarget=" + this.b + ", triggerTime=" + this.c + ", metricsEventType=" + this.d + ", importance=" + this.e + ", reason=" + this.f + ", conversationShortcutId=" + this.g + ")";
    }

    public euk(Integer num, ete eteVar, long j, int i, int i2, int i3, String str) {
        ogo.e(eteVar, "appTarget");
        this.a = num;
        this.b = eteVar;
        this.c = j;
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.g = str;
    }

    public /* synthetic */ euk(ete eteVar, long j, int i, int i2, int i3, String str, int i4) {
        this((Integer) null, (i4 & 2) != 0 ? new ete((String) null, (String) null, 0, (evf) null, 0, 63) : eteVar, (i4 & 4) != 0 ? 0L : j, (i4 & 8) != 0 ? 0 : i, (i4 & 16) != 0 ? -1 : i2, (i4 & 32) == 0 ? i3 : -1, (i4 & 64) != 0 ? null : str);
    }
}
