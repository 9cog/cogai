package defpackage;

import java.util.Set;
/* compiled from: PG */
/* renamed from: fvw  reason: default package */
/* loaded from: classes.dex */
public final class fvw implements dyk {
    public final boolean a;
    public final boolean b;
    public final long c;
    public final Set d;
    private final boolean f;
    private final boolean g;
    private final boolean h;
    private final boolean i;
    private final boolean k;
    private final boolean e = false;
    private final boolean j = false;

    public fvw(boolean z, boolean z2, long j, Set set, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.a = z;
        this.b = z2;
        this.c = j;
        this.d = set;
        this.f = z3;
        this.g = z4;
        this.h = z5;
        this.i = z6;
        this.k = z7;
    }

    @Override // defpackage.dyk
    public final /* bridge */ /* synthetic */ lhz a(Object obj) {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fvw)) {
            return false;
        }
        fvw fvwVar = (fvw) obj;
        if (this.a != fvwVar.a) {
            return false;
        }
        boolean z = fvwVar.e;
        if (this.b != fvwVar.b || this.c != fvwVar.c || !ogo.i(this.d, fvwVar.d) || this.f != fvwVar.f || this.g != fvwVar.g || this.h != fvwVar.h || this.i != fvwVar.i) {
            return false;
        }
        boolean z2 = fvwVar.j;
        if (this.k == fvwVar.k) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int g = a.g(this.a);
        Set set = this.d;
        long j = this.c;
        int g2 = (((((((g * 31) + a.g(false)) * 31) + a.g(this.b)) * 31) + a.l(j)) * 31) + set.hashCode();
        boolean z = this.k;
        boolean z2 = this.i;
        boolean z3 = this.h;
        return (((((((((((g2 * 31) + a.g(this.f)) * 31) + a.g(this.g)) * 31) + a.g(z3)) * 31) + a.g(z2)) * 31) + a.g(false)) * 31) + a.g(z);
    }

    public final String toString() {
        return "PecanConfig(enablePecan=" + this.a + ", enablePecanPlugins=false, enablePecanScroll=" + this.b + ", scrollDelayInMillis=" + this.c + ", allowedLabelers=" + this.d + ", enablePecanAsyncDataStorage=" + this.f + ", enablePecanContextRecorder=" + this.g + ", enablePecanContextTextClassifier=" + this.h + ", enablePecanSearchSuggestion=" + this.i + ", enablePecanSocialImageProcessing=false, disableLauncherStateListener=" + this.k + ")";
    }
}
