package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.os.PowerManager;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: dl  reason: default package */
/* loaded from: classes.dex */
public final class dl extends dn {
    public final PowerManager a;
    final /* synthetic */ ds b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dl(ds dsVar, Context context) {
        super(dsVar);
        this.b = dsVar;
        this.a = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    @Override // defpackage.dn
    public final IntentFilter a() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
        return intentFilter;
    }

    @Override // defpackage.dn
    public final void b() {
        this.b.J();
    }
}
