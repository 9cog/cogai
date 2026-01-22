package defpackage;

import java.util.List;
import java.util.Map;
/* compiled from: PG */
/* renamed from: erh  reason: default package */
/* loaded from: classes.dex */
public final class erh implements fal {
    final /* synthetic */ erm a;

    public erh(erm ermVar) {
        this.a = ermVar;
    }

    @Override // defpackage.fal
    public final void a(String str, int i) {
        erm ermVar = this.a;
        synchronized (ermVar) {
            if (((exb) ermVar.b.f()).P) {
                ogl.s(ermVar.a, null, null, new eri(ermVar, str, i, null, 0), 3);
            }
            lmp lmpVar = ermVar.d;
            Integer valueOf = Integer.valueOf(i);
            if (lmpVar.w(valueOf, str)) {
                ewi c = ermVar.h.c(str, i, 0.0f);
                if (c == null) {
                    return;
                }
                ermVar.c.k(valueOf, str, c);
                ermVar.b(str, i);
                ogl.s(ermVar.a, null, null, new erj(ermVar, null, 0), 3);
            }
        }
    }

    @Override // defpackage.fal
    public final void b(String str, int i) {
        if (((exb) this.a.b.f()).P) {
            erm ermVar = this.a;
            ogl.s(ermVar.a, null, null, new eri(ermVar, str, i, (oei) null, 1, (byte[]) null), 3);
        }
    }

    @Override // defpackage.fal
    public final void c(String str, int i) {
        Map map;
        ogo.e(str, "packageName");
        ogo.e(str, "packageName");
        erm ermVar = this.a;
        synchronized (ermVar) {
            if (((exb) ermVar.b.f()).P) {
                ogl.s(ermVar.a, null, null, new eri(ermVar, str, i, (oei) null, 2, (char[]) null), 3);
            }
            lmp lmpVar = ermVar.d;
            Integer valueOf = Integer.valueOf(i);
            if (!lmpVar.w(valueOf, str)) {
                return;
            }
            lfy lfyVar = ermVar.c;
            if (str != null && (map = (Map) hie.H(((lnj) lfyVar).b, valueOf)) != null) {
                map.remove(str);
                if (map.isEmpty()) {
                    ((lnj) lfyVar).b.remove(valueOf);
                }
            }
            ermVar.b(str, i);
            ogl.s(ermVar.a, null, null, new erj(ermVar, (oei) null, 2, (char[]) null), 3);
        }
    }

    @Override // defpackage.fal
    public final /* synthetic */ void d(String str, List list, int i) {
        fha.i(str, list);
    }

    @Override // defpackage.fal
    public final void e() {
    }

    @Override // defpackage.fal
    public final void f() {
    }

    @Override // defpackage.fal
    public final /* synthetic */ void g() {
    }

    @Override // defpackage.fal
    public final /* synthetic */ void h() {
    }
}
