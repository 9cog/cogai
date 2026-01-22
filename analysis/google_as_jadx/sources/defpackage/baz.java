package defpackage;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: baz  reason: default package */
/* loaded from: classes.dex */
public final class baz implements bau, bbc {
    private final boolean b;
    private final azw c;
    private final bbt d;
    private boolean e;
    private final Path a = new Path();
    private final bdx f = new bdx();

    public baz(azw azwVar, bdl bdlVar, bdh bdhVar) {
        this.b = bdhVar.b;
        this.c = azwVar;
        bbt a = bdhVar.a.a();
        this.d = a;
        bdlVar.i(a);
        a.h(this);
    }

    @Override // defpackage.bbc
    public final void d() {
        this.e = false;
        this.c.invalidateSelf();
    }

    @Override // defpackage.bak
    public final void f(List list, List list2) {
        ArrayList arrayList = null;
        for (int i = 0; i < list.size(); i++) {
            bak bakVar = (bak) list.get(i);
            if (bakVar instanceof bbb) {
                bbb bbbVar = (bbb) bakVar;
                if (bbbVar.e == 1) {
                    this.f.d(bbbVar);
                    bbbVar.a(this);
                }
            }
            if (bakVar instanceof bay) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add((bay) bakVar);
            }
        }
        this.d.e = arrayList;
    }

    @Override // defpackage.bak
    public final String g() {
        throw null;
    }

    @Override // defpackage.bau
    public final Path i() {
        if (!this.e) {
            this.a.reset();
            if (this.b) {
                this.e = true;
                return this.a;
            }
            Path path = (Path) this.d.e();
            if (path != null) {
                this.a.set(path);
                this.a.setFillType(Path.FillType.EVEN_ODD);
                this.f.e(this.a);
                this.e = true;
                return this.a;
            }
        }
        return this.a;
    }
}
