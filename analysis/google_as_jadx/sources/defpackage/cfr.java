package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: cfr  reason: default package */
/* loaded from: classes.dex */
public final class cfr {
    public final int a;
    public final int b;
    public final int c;
    public final lhz d;
    public final chv e;

    public cfr() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static cfq a() {
        cfq cfqVar = new cfq();
        cfqVar.f(0);
        cfqVar.d(lmi.a);
        return cfqVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cfr) {
            cfr cfrVar = (cfr) obj;
            if (this.a == cfrVar.a && this.b == cfrVar.b && this.c == cfrVar.c && this.d.equals(cfrVar.d) && this.e.equals(cfrVar.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        lhz lhzVar = this.d;
        return this.e.hashCode() ^ ((((((((i ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c) * 1000003) ^ lhzVar.hashCode()) * 1000003);
    }

    public final String toString() {
        chv chvVar = this.e;
        String valueOf = String.valueOf(this.d);
        String valueOf2 = String.valueOf(chvVar);
        return "PlaybackStreamInfo{clientUid=" + this.a + ", state=" + this.b + ", volumeLevel=" + this.c + ", packageNames=" + valueOf + ", audioSource=" + valueOf2 + "}";
    }

    public cfr(int i, int i2, int i3, lhz lhzVar, chv chvVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = lhzVar;
        this.e = chvVar;
    }
}
