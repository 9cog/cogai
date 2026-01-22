package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: hlg  reason: default package */
/* loaded from: classes.dex */
public abstract class hlg extends hli {
    public final int a;
    public final Bundle b;
    final /* synthetic */ hlo c;

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hlg(hlo hloVar, int i, Bundle bundle) {
        super(hloVar, true);
        this.c = hloVar;
        this.a = i;
        this.b = bundle;
    }

    protected abstract void a(his hisVar);

    protected abstract boolean c();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.hli
    public final /* bridge */ /* synthetic */ void d() {
        PendingIntent pendingIntent = null;
        if (this.a != 0) {
            this.c.C(1, null);
            Bundle bundle = this.b;
            if (bundle != null) {
                pendingIntent = (PendingIntent) bundle.getParcelable("pendingIntent");
            }
            a(new his(this.a, pendingIntent));
        } else if (!c()) {
            this.c.C(1, null);
            a(new his(8, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.hli
    public final void b() {
    }
}
