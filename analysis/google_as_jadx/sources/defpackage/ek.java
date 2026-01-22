package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: ek  reason: default package */
/* loaded from: classes.dex */
public final class ek implements eh {
    public final ActionMode.Callback a;
    public final Context b;
    final ArrayList c = new ArrayList();
    final qa d = new qa();

    public ek(Context context, ActionMode.Callback callback) {
        this.b = context;
        this.a = callback;
    }

    @Override // defpackage.eh
    public final void a(ei eiVar) {
        throw null;
    }

    @Override // defpackage.eh
    public final boolean b(ei eiVar, MenuItem menuItem) {
        throw null;
    }

    @Override // defpackage.eh
    public final boolean c(ei eiVar, Menu menu) {
        throw null;
    }

    @Override // defpackage.eh
    public final void d(ei eiVar, Menu menu) {
        throw null;
    }

    public final ActionMode e(ei eiVar) {
        int size = this.c.size();
        for (int i = 0; i < size; i++) {
            el elVar = (el) this.c.get(i);
            if (elVar != null && elVar.b == eiVar) {
                return elVar;
            }
        }
        el elVar2 = new el(this.b, eiVar);
        this.c.add(elVar2);
        return elVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Menu f(Menu menu) {
        Menu menu2 = (Menu) this.d.get(menu);
        if (menu2 == null) {
            fv fvVar = new fv(this.b, menu);
            this.d.put(menu, fvVar);
            return fvVar;
        }
        return menu2;
    }
}
