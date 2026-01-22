package defpackage;

import android.view.ActionProvider;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
/* compiled from: PG */
/* renamed from: fj  reason: default package */
/* loaded from: classes.dex */
final class fj extends wl implements ActionProvider.VisibilityListener {
    public static final /* synthetic */ int b = 0;
    public final ActionProvider a;
    private pac c;

    public fj(ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override // defpackage.wl
    public final View a(MenuItem menuItem) {
        return this.a.onCreateActionView(menuItem);
    }

    @Override // defpackage.wl
    public final void b(SubMenu subMenu) {
        this.a.onPrepareSubMenu(subMenu);
    }

    @Override // defpackage.wl
    public final boolean c() {
        return this.a.hasSubMenu();
    }

    @Override // defpackage.wl
    public final boolean d() {
        return this.a.isVisible();
    }

    @Override // defpackage.wl
    public final boolean e() {
        return this.a.onPerformDefaultAction();
    }

    @Override // defpackage.wl
    public final boolean f() {
        return this.a.overridesItemVisibility();
    }

    @Override // defpackage.wl
    public final void g(pac pacVar) {
        this.c = pacVar;
        this.a.setVisibilityListener(this);
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        pac pacVar = this.c;
        if (pacVar != null) {
            ((fi) pacVar.a).j.C();
        }
    }
}
