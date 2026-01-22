package defpackage;

import android.support.v7.view.menu.ActionMenuItemView;
/* compiled from: PG */
/* renamed from: et  reason: default package */
/* loaded from: classes.dex */
public final class et extends jl {
    final /* synthetic */ ActionMenuItemView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public et(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.a = actionMenuItemView;
    }

    @Override // defpackage.jl
    public final fw a() {
        gk gkVar;
        pac pacVar = this.a.c;
        if (pacVar != null && (gkVar = ((gq) pacVar.a).j) != null) {
            return gkVar.a();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.jl
    public final boolean b() {
        fw a;
        ActionMenuItemView actionMenuItemView = this.a;
        ff ffVar = actionMenuItemView.b;
        if (ffVar == null || !ffVar.b(actionMenuItemView.a) || (a = a()) == null || !a.u()) {
            return false;
        }
        return true;
    }
}
