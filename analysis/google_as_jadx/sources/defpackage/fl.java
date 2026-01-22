package defpackage;

import android.view.MenuItem;
/* compiled from: PG */
/* renamed from: fl  reason: default package */
/* loaded from: classes.dex */
final class fl implements MenuItem.OnActionExpandListener {
    final /* synthetic */ fn a;
    private final MenuItem.OnActionExpandListener b;

    public fl(fn fnVar, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.a = fnVar;
        this.b = onActionExpandListener;
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionCollapse(MenuItem menuItem) {
        return this.b.onMenuItemActionCollapse(this.a.a(menuItem));
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionExpand(MenuItem menuItem) {
        return this.b.onMenuItemActionExpand(this.a.a(menuItem));
    }
}
