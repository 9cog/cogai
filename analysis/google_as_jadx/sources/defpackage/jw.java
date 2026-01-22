package defpackage;

import android.view.View;
import java.util.List;
/* compiled from: PG */
/* renamed from: jw  reason: default package */
/* loaded from: classes.dex */
public final class jw {
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int k;
    public boolean m;
    public boolean a = true;
    public int h = 0;
    public int i = 0;
    public boolean j = false;
    public List l = null;

    public final View a(la laVar) {
        List list = this.l;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                View view = ((lk) this.l.get(i)).a;
                kx kxVar = (kx) view.getLayoutParams();
                if (!kxVar.c() && this.d == kxVar.a()) {
                    c(view);
                    return view;
                }
            }
            return null;
        }
        View b = laVar.b(this.d);
        this.d += this.e;
        return b;
    }

    public final void b() {
        c(null);
    }

    public final void c(View view) {
        int a;
        int size = this.l.size();
        int i = 0;
        int i2 = Integer.MAX_VALUE;
        View view2 = null;
        while (true) {
            if (i >= size) {
                break;
            }
            View view3 = ((lk) this.l.get(i)).a;
            kx kxVar = (kx) view3.getLayoutParams();
            if (view3 != view && !kxVar.c() && (a = (kxVar.a() - this.d) * this.e) >= 0 && a < i2) {
                if (a == 0) {
                    view2 = view3;
                    break;
                } else {
                    view2 = view3;
                    i2 = a;
                }
            }
            i++;
        }
        if (view2 == null) {
            this.d = -1;
        } else {
            this.d = ((kx) view2.getLayoutParams()).a();
        }
    }

    public final boolean d(lh lhVar) {
        int i = this.d;
        if (i >= 0 && i < lhVar.a()) {
            return true;
        }
        return false;
    }
}
