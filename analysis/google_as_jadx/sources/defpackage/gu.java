package defpackage;

import android.support.v7.widget.ActionMenuView;
import android.support.v7.widget.Toolbar;
import android.view.MenuItem;
/* compiled from: PG */
/* renamed from: gu  reason: default package */
/* loaded from: classes.dex */
public final class gu implements fe {
    final /* synthetic */ ActionMenuView a;

    public gu(ActionMenuView actionMenuView) {
        this.a = actionMenuView;
    }

    @Override // defpackage.fe
    public final void C(fg fgVar) {
        fe feVar = this.a.d;
        if (feVar != null) {
            feVar.C(fgVar);
        }
    }

    @Override // defpackage.fe
    public final boolean G(fg fgVar, MenuItem menuItem) {
        pac pacVar = this.a.e;
        if (pacVar != null && ((Toolbar) pacVar.a).z.X(menuItem)) {
            return true;
        }
        return false;
    }
}
