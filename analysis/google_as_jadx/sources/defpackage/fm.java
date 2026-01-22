package defpackage;

import android.view.MenuItem;
/* compiled from: PG */
/* renamed from: fm  reason: default package */
/* loaded from: classes.dex */
final class fm implements MenuItem.OnMenuItemClickListener {
    final /* synthetic */ fn a;
    private final MenuItem.OnMenuItemClickListener b;

    public fm(fn fnVar, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.a = fnVar;
        this.b = onMenuItemClickListener;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        return this.b.onMenuItemClick(this.a.a(menuItem));
    }
}
