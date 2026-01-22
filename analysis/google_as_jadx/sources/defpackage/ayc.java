package defpackage;

import java.util.Set;
/* compiled from: PG */
/* renamed from: ayc  reason: default package */
/* loaded from: classes.dex */
public final class ayc implements Runnable {
    private final arh a;
    private final boolean b;
    private final int c;
    private final bdx d;

    public ayc(arh arhVar, bdx bdxVar, boolean z, int i) {
        ogo.e(arhVar, "processor");
        ogo.e(bdxVar, "token");
        this.a = arhVar;
        this.d = bdxVar;
        this.b = z;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        icw d;
        if (this.b) {
            arh arhVar = this.a;
            bdx bdxVar = this.d;
            int i = this.c;
            String str = ((awe) bdxVar.a).a;
            synchronized (arhVar.f) {
                d = arhVar.d(str);
            }
            arh.f(d, i);
        } else {
            arh arhVar2 = this.a;
            bdx bdxVar2 = this.d;
            int i2 = this.c;
            String str2 = ((awe) bdxVar2.a).a;
            synchronized (arhVar2.f) {
                if (arhVar2.b.get(str2) != null) {
                    apt.b();
                } else {
                    Set set = (Set) arhVar2.c.get(str2);
                    if (set != null && set.contains(bdxVar2)) {
                        arh.f(arhVar2.d(str2), i2);
                    }
                }
            }
        }
        apt.b();
        apt.a("StopWorkRunnable");
        String str3 = ((awe) this.d.a).a;
    }
}
