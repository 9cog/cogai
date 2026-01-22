package defpackage;

import android.support.v7.widget.Toolbar;
import android.view.Menu;
import android.view.MenuItem;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: md  reason: default package */
/* loaded from: classes.dex */
public final class md implements Runnable {
    final /* synthetic */ Toolbar a;
    private final /* synthetic */ int b;

    public md(Toolbar toolbar, int i) {
        this.b = i;
        this.a = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b != 0) {
            Toolbar toolbar = this.a;
            ArrayList arrayList = toolbar.w;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                toolbar.f().removeItem(((MenuItem) arrayList.get(i)).getItemId());
            }
            Menu f = toolbar.f();
            ArrayList i2 = toolbar.i();
            toolbar.z.V(f, toolbar.g());
            ArrayList i3 = toolbar.i();
            i3.removeAll(i2);
            toolbar.w = i3;
            return;
        }
        this.a.x();
    }

    public /* synthetic */ md(Toolbar toolbar, int i, byte[] bArr) {
        this.b = i;
        this.a = toolbar;
    }
}
