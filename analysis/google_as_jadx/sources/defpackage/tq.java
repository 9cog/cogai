package defpackage;

import android.app.Notification;
/* compiled from: PG */
/* renamed from: tq  reason: default package */
/* loaded from: classes.dex */
final class tq {
    final String a;
    final int b;
    final Notification c;

    public tq(String str, int i, Notification notification) {
        this.a = str;
        this.b = i;
        this.c = notification;
    }

    public final String toString() {
        return "NotifyTask[packageName:" + this.a + ", id:" + this.b + ", tag:null]";
    }
}
