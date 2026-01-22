package defpackage;

import android.content.Context;
import android.view.MenuItem;
/* compiled from: PG */
/* renamed from: ev  reason: default package */
/* loaded from: classes.dex */
class ev {
    final Context a;
    public qa b;

    public ev(Context context) {
        this.a = context;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final MenuItem a(MenuItem menuItem) {
        if (menuItem instanceof ur) {
            ur urVar = (ur) menuItem;
            if (this.b == null) {
                this.b = new qa();
            }
            MenuItem menuItem2 = (MenuItem) this.b.get(urVar);
            if (menuItem2 == null) {
                fn fnVar = new fn(this.a, urVar);
                this.b.put(urVar, fnVar);
                return fnVar;
            }
            return menuItem2;
        }
        return menuItem;
    }
}
