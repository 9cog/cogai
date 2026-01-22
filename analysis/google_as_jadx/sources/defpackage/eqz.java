package defpackage;
/* compiled from: PG */
/* renamed from: eqz  reason: default package */
/* loaded from: classes.dex */
final class eqz {
    public final bqu a;
    public bqw b = bqw.ACTIVITY_DESTROYED;
    public long c = Long.MAX_VALUE;
    public long d = -1;
    public long e = -1;

    public eqz(bqu bquVar) {
        this.a = bquVar;
    }

    private static boolean c(bqw bqwVar) {
        if (bqwVar != bqw.ACTIVITY_PAUSED && bqwVar != bqw.ACTIVITY_RESUMED) {
            return false;
        }
        return true;
    }

    public final synchronized void a(bqw bqwVar, long j) {
        bqw bqwVar2 = this.b;
        bqw bqwVar3 = bqw.ACTIVITY_RESUMED;
        boolean c = c(bqwVar2);
        this.b = bqwVar;
        if (bqwVar2 == bqwVar3 || bqwVar == bqwVar3) {
            this.d = j;
        }
        if (c || c(bqwVar)) {
            if (j < this.c) {
                this.c = j;
            }
            if (j > this.e) {
                this.e = j;
            }
        }
    }

    public final boolean b() {
        return c(this.b);
    }
}
