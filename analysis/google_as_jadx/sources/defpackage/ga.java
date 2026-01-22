package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
/* compiled from: PG */
/* renamed from: ga  reason: default package */
/* loaded from: classes.dex */
public final class ga extends fg implements SubMenu {
    public final fg k;
    public final fi l;

    public ga(Context context, fg fgVar, fi fiVar) {
        super(context);
        this.k = fgVar;
        this.l = fiVar;
    }

    @Override // defpackage.fg
    public final fg a() {
        return this.k.a();
    }

    @Override // defpackage.fg
    public final String d() {
        int i = this.l.a;
        if (i == 0) {
            return null;
        }
        return a.ak(i, "android:menu:actionviewstates:");
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.l;
    }

    @Override // defpackage.fg
    public final void p(fe feVar) {
        this.k.p(feVar);
    }

    @Override // defpackage.fg, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
        this.k.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i) {
        super.q(0, null, i, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i) {
        super.q(i, null, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        super.q(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i) {
        this.l.setIcon(i);
        return this;
    }

    @Override // defpackage.fg, android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.k.setQwertyMode(z);
    }

    @Override // defpackage.fg
    public final boolean t(fi fiVar) {
        return this.k.t(fiVar);
    }

    @Override // defpackage.fg
    public final boolean u(fg fgVar, MenuItem menuItem) {
        if (!super.u(fgVar, menuItem) && !this.k.u(fgVar, menuItem)) {
            return false;
        }
        return true;
    }

    @Override // defpackage.fg
    public final boolean v(fi fiVar) {
        return this.k.v(fiVar);
    }

    @Override // defpackage.fg
    public final boolean w() {
        return this.k.w();
    }

    @Override // defpackage.fg
    public final boolean x() {
        return this.k.x();
    }

    @Override // defpackage.fg
    public final boolean y() {
        return this.k.y();
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        super.q(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        super.q(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.l.setIcon(drawable);
        return this;
    }
}
