package defpackage;
/* compiled from: PG */
/* renamed from: fzw  reason: default package */
/* loaded from: classes.dex */
public final class fzw {
    public static final fzw a = new fzw();
    private final boolean b = true;
    private final boolean c = false;
    private final boolean d = true;
    private final boolean e = true;
    private final boolean f = false;
    private final boolean g = true;
    private final boolean h = true;
    private final boolean i = false;
    private final boolean j = false;
    private final boolean k = false;
    private final boolean l = false;
    private final boolean m = false;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fzw)) {
            return false;
        }
        fzw fzwVar = (fzw) obj;
        boolean z = fzwVar.b;
        boolean z2 = fzwVar.c;
        boolean z3 = fzwVar.d;
        boolean z4 = fzwVar.e;
        boolean z5 = fzwVar.f;
        boolean z6 = fzwVar.g;
        boolean z7 = fzwVar.h;
        boolean z8 = fzwVar.i;
        boolean z9 = fzwVar.j;
        boolean z10 = fzwVar.k;
        boolean z11 = fzwVar.l;
        boolean z12 = fzwVar.m;
        return true;
    }

    public final int hashCode() {
        return (((((((((((((((((((((a.g(true) * 31) + a.g(false)) * 31) + a.g(true)) * 31) + a.g(true)) * 31) + a.g(false)) * 31) + a.g(true)) * 31) + a.g(true)) * 31) + a.g(false)) * 31) + a.g(false)) * 31) + a.g(false)) * 31) + a.g(false)) * 31) + a.g(false);
    }

    public final String toString() {
        return "PecanSettings(enablePecan=true, enablePecanPlugins=false, enablePecanScroll=true, enableLabelerFilter=true, enableLabelerValidation=false, forceEnableFeatureSafeComm=true, forceEnableFeatureBcTranslate=true, enablePecanAsyncDataStorage=false, enablePecanContextRecorder=false, enablePecanContextTextClassifier=false, enablePecanSearchSuggestion=false, disableLauncherStateListener=false)";
    }
}
