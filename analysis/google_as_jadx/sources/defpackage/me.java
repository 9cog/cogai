package defpackage;

import android.support.v7.widget.Toolbar;
import android.view.MenuItem;
/* compiled from: PG */
/* renamed from: me  reason: default package */
/* loaded from: classes.dex */
public final class me implements fe {
    final /* synthetic */ Toolbar a;

    public me(Toolbar toolbar) {
        this.a = toolbar;
    }

    @Override // defpackage.fe
    public final void C(fg fgVar) {
        if (!this.a.a.l()) {
            this.a.z.W(fgVar);
        }
    }

    @Override // defpackage.fe
    public final boolean G(fg fgVar, MenuItem menuItem) {
        return false;
    }
}
