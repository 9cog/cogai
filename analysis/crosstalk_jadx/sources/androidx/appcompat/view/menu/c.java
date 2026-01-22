package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a  reason: collision with root package name */
    final Context f706a;

    /* renamed from: b  reason: collision with root package name */
    private l0.g<t0.b, MenuItem> f707b;

    /* renamed from: c  reason: collision with root package name */
    private l0.g<t0.c, SubMenu> f708c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(Context context) {
        this.f706a = context;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final MenuItem c(MenuItem menuItem) {
        if (menuItem instanceof t0.b) {
            t0.b bVar = (t0.b) menuItem;
            if (this.f707b == null) {
                this.f707b = new l0.g<>();
            }
            MenuItem menuItem2 = this.f707b.get(bVar);
            if (menuItem2 == null) {
                j jVar = new j(this.f706a, bVar);
                this.f707b.put(bVar, jVar);
                return jVar;
            }
            return menuItem2;
        }
        return menuItem;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final SubMenu d(SubMenu subMenu) {
        if (subMenu instanceof t0.c) {
            t0.c cVar = (t0.c) subMenu;
            if (this.f708c == null) {
                this.f708c = new l0.g<>();
            }
            SubMenu subMenu2 = this.f708c.get(cVar);
            if (subMenu2 == null) {
                s sVar = new s(this.f706a, cVar);
                this.f708c.put(cVar, sVar);
                return sVar;
            }
            return subMenu2;
        }
        return subMenu;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void e() {
        l0.g<t0.b, MenuItem> gVar = this.f707b;
        if (gVar != null) {
            gVar.clear();
        }
        l0.g<t0.c, SubMenu> gVar2 = this.f708c;
        if (gVar2 != null) {
            gVar2.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void f(int i10) {
        if (this.f707b == null) {
            return;
        }
        int i11 = 0;
        while (i11 < this.f707b.size()) {
            if (this.f707b.i(i11).getGroupId() == i10) {
                this.f707b.k(i11);
                i11--;
            }
            i11++;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void g(int i10) {
        if (this.f707b == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f707b.size(); i11++) {
            if (this.f707b.i(i11).getItemId() == i10) {
                this.f707b.k(i11);
                return;
            }
        }
    }
}
