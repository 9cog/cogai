package defpackage;

import android.app.PendingIntent;
import android.graphics.drawable.Drawable;
/* compiled from: PG */
/* renamed from: gex  reason: default package */
/* loaded from: classes.dex */
public final class gex {
    public final String a;
    public final PendingIntent b;
    public final Drawable c;

    public gex() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gex) {
            gex gexVar = (gex) obj;
            if (this.a.equals(gexVar.a) && this.b.equals(gexVar.b) && this.c.equals(gexVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public final String toString() {
        Drawable drawable = this.c;
        String valueOf = String.valueOf(this.b);
        String valueOf2 = String.valueOf(drawable);
        return "IntentWrapper{title=" + this.a + ", pendingIntent=" + valueOf + ", icon=" + valueOf2 + "}";
    }

    public gex(String str, PendingIntent pendingIntent, Drawable drawable) {
        this.a = str;
        this.b = pendingIntent;
        this.c = drawable;
    }
}
