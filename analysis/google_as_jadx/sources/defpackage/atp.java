package defpackage;

import android.content.Intent;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: atp  reason: default package */
/* loaded from: classes.dex */
public final class atp implements Runnable {
    private final ats a;
    private final Intent b;
    private final int c;

    public atp(ats atsVar, Intent intent, int i) {
        this.a = atsVar;
        this.b = intent;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.d(this.b, this.c);
    }
}
