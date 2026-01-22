package defpackage;

import j$.util.Comparator;
import j$.util.Optional;
import java.util.Comparator;
import java.util.function.ToIntFunction;
/* compiled from: PG */
/* renamed from: boh  reason: default package */
/* loaded from: classes.dex */
public final class boh {
    public static final Comparator a = Comparator.CC.comparingInt(new ToIntFunction() { // from class: bof
        @Override // java.util.function.ToIntFunction
        public final int applyAsInt(Object obj) {
            return ((Integer) ((boh) obj).d.orElse(Integer.MAX_VALUE)).intValue();
        }
    });
    public static final boh b;
    public final boolean c;
    public final Optional d;
    public final lhz e;
    public final lhz f;
    public final Optional g;

    static {
        jjy jjyVar = new jjy(null, null);
        jjyVar.f(false);
        jjyVar.e(Optional.empty());
        jjyVar.h(lmi.a);
        jjyVar.g(lmi.a);
        b = jjyVar.c();
    }

    public boh() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof boh) {
            boh bohVar = (boh) obj;
            if (this.c == bohVar.c && this.d.equals(bohVar.d) && this.e.equals(bohVar.e) && this.f.equals(bohVar.f) && this.g.equals(bohVar.g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        if (true != this.c) {
            i = 1237;
        } else {
            i = 1231;
        }
        int hashCode = ((((i ^ 1000003) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode();
        return this.g.hashCode() ^ (((hashCode * 1000003) ^ this.f.hashCode()) * 1000003);
    }

    public final String toString() {
        Optional optional = this.g;
        lhz lhzVar = this.f;
        lhz lhzVar2 = this.e;
        String valueOf = String.valueOf(this.d);
        String valueOf2 = String.valueOf(lhzVar2);
        String valueOf3 = String.valueOf(lhzVar);
        String valueOf4 = String.valueOf(optional);
        return "CandidateEvaluation{recommended=" + this.c + ", rank=" + valueOf + ", suppressionReasons=" + valueOf2 + ", scenarios=" + valueOf3 + ", processingDurationMillis=" + valueOf4 + "}";
    }

    public boh(boolean z, Optional optional, lhz lhzVar, lhz lhzVar2, Optional optional2) {
        this.c = z;
        this.d = optional;
        this.e = lhzVar;
        this.f = lhzVar2;
        this.g = optional2;
    }
}
