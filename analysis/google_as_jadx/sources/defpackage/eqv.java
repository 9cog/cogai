package defpackage;

import java.util.Collection;
/* compiled from: PG */
/* renamed from: eqv  reason: default package */
/* loaded from: classes.dex */
public final class eqv implements brk {
    private static final lph b = fmi.a;
    public final dyt a;
    private final String c;
    private final fhq d;

    public eqv(String str, Collection collection) {
        this.c = str;
        this.a = new dyu(dyv.class, str.concat("_whitelist"));
        this.d = new fhq(collection);
    }

    @Override // defpackage.bre
    public final /* bridge */ /* synthetic */ void a(bqq bqqVar, bqj bqjVar, dyt dytVar) {
        dyv dyvVar;
        dyv dyvVar2 = (dyv) bqqVar.c(bqqVar.a(), this.a);
        if (dyvVar2 != null) {
            if (dyvVar2.c) {
                bqqVar.d(this.a, dyv.a);
                return;
            }
            return;
        }
        boolean b2 = this.d.b(bqqVar.a().d().b);
        dyt dytVar2 = this.a;
        if (b2) {
            dyvVar = dyv.a;
        } else {
            dyvVar = dyv.b;
        }
        bqqVar.e(dytVar2, dyvVar);
        if (b2) {
            ((lpe) b.l().j("com/google/android/apps/miphone/aiai/common/visualcortex/annotators/WhitelistFilter", "annotate", 56, "WhitelistFilter.java")).G("--Whitelist[%s] += %s", this.c, bqqVar.a().d());
            bqqVar.d(this.a, dyv.a);
        }
    }

    @Override // defpackage.bre
    public final void b() {
        String.format("WhitelistFilter[%s]", this.c);
    }
}
