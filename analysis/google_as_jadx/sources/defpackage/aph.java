package defpackage;

import android.app.Notification;
/* compiled from: PG */
/* renamed from: aph  reason: default package */
/* loaded from: classes.dex */
public final class aph {
    public final int a;
    public final int b;
    public final Notification c;

    public aph(int i, Notification notification, int i2) {
        this.a = i;
        this.c = notification;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        aph aphVar = (aph) obj;
        if (this.a != aphVar.a || this.b != aphVar.b) {
            return false;
        }
        return this.c.equals(aphVar.c);
    }

    public final int hashCode() {
        return (((this.a * 31) + this.b) * 31) + this.c.hashCode();
    }

    public final String toString() {
        return "ForegroundInfo{mNotificationId=" + this.a + ", mForegroundServiceType=" + this.b + ", mNotification=" + this.c + '}';
    }
}
