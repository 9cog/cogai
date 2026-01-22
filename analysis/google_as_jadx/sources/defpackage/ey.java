package defpackage;

import android.view.MenuItem;
/* compiled from: PG */
/* renamed from: ey  reason: default package */
/* loaded from: classes.dex */
public final class ey implements Runnable {
    final /* synthetic */ MenuItem a;
    final /* synthetic */ fg b;
    final /* synthetic */ ez c;
    final /* synthetic */ hla d;

    public ey(ez ezVar, hla hlaVar, MenuItem menuItem, fg fgVar) {
        this.c = ezVar;
        this.d = hlaVar;
        this.a = menuItem;
        this.b = fgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hla hlaVar = this.d;
        if (hlaVar != null) {
            this.c.a.f = true;
            ((fg) hlaVar.b).i(false);
            this.c.a.f = false;
        }
        MenuItem menuItem = this.a;
        if (menuItem.isEnabled() && menuItem.hasSubMenu()) {
            this.b.z(menuItem, 4);
        }
    }
}
