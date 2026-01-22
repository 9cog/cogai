package defpackage;

import android.content.IntentFilter;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: do  reason: invalid class name and default package and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0000do extends dn {
    final /* synthetic */ ds a;
    public final nzn b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0000do(ds dsVar, nzn nznVar) {
        super(dsVar);
        this.a = dsVar;
        this.b = nznVar;
    }

    @Override // defpackage.dn
    public final IntentFilter a() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.TIME_SET");
        intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
        intentFilter.addAction("android.intent.action.TIME_TICK");
        return intentFilter;
    }

    @Override // defpackage.dn
    public final void b() {
        this.a.J();
    }
}
