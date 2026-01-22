package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: gmf  reason: default package */
/* loaded from: classes.dex */
public final class gmf extends gmu {
    public final int a;
    public final String b;
    public final jux c;
    public final int d;
    public final String e;
    public final long f;
    public final long g;
    public final boolean h;
    public final int i;
    public final lgy j;
    public final bhr k;
    public final bhr l;
    public final bhr m;
    public final bhr n;
    public final lgy o;
    public final lgy p;
    public final boolean q;

    public gmf(int i, String str, jux juxVar, int i2, String str2, long j, long j2, boolean z, int i3, lgy lgyVar, bhr bhrVar, bhr bhrVar2, bhr bhrVar3, bhr bhrVar4, lgy lgyVar2, lgy lgyVar3, boolean z2) {
        this.a = i;
        this.b = str;
        this.c = juxVar;
        this.d = i2;
        this.e = str2;
        this.f = j;
        this.g = j2;
        this.h = z;
        this.i = i3;
        this.j = lgyVar;
        this.k = bhrVar;
        this.l = bhrVar2;
        this.m = bhrVar3;
        this.n = bhrVar4;
        this.o = lgyVar2;
        this.p = lgyVar3;
        this.q = z2;
    }

    @Override // defpackage.gmu
    public final int a() {
        return this.d;
    }

    @Override // defpackage.gmu
    public final int b() {
        return this.i;
    }

    @Override // defpackage.gmu
    public final int c() {
        return this.a;
    }

    @Override // defpackage.gmu
    public final long d() {
        return this.g;
    }

    @Override // defpackage.gmu
    public final long e() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gmu) {
            gmu gmuVar = (gmu) obj;
            if (this.a == gmuVar.c() && this.b.equals(gmuVar.p()) && this.c.equals(gmuVar.k()) && this.d == gmuVar.a() && this.e.equals(gmuVar.o()) && this.f == gmuVar.e() && this.g == gmuVar.d()) {
                gmuVar.y();
                gmuVar.v();
                if (this.h == gmuVar.q() && this.i == gmuVar.b()) {
                    gmuVar.z();
                    gmuVar.u();
                    gmuVar.t();
                    gmuVar.s();
                    gmuVar.w();
                    gmuVar.x();
                    if (hie.L(this.j, gmuVar.n()) && this.k.equals(gmuVar.i()) && this.l.equals(gmuVar.h()) && this.m.equals(gmuVar.g()) && this.n.equals(gmuVar.f()) && hie.L(this.o, gmuVar.m()) && hie.L(this.p, gmuVar.l()) && this.q == gmuVar.r()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.gmu
    public final bhr f() {
        return this.n;
    }

    @Override // defpackage.gmu
    public final bhr g() {
        return this.m;
    }

    @Override // defpackage.gmu
    public final bhr h() {
        return this.l;
    }

    public final int hashCode() {
        int i;
        int hashCode = ((((((((this.a ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d) * 1000003) ^ this.e.hashCode();
        int i2 = 1237;
        if (true != this.h) {
            i = 1237;
        } else {
            i = 1231;
        }
        long j = this.f;
        long j2 = this.g;
        int hashCode2 = ((((((((((((((((((((((hashCode * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 583896283) ^ i) * 1000003) ^ this.i) * 1071616587) ^ this.j.hashCode()) * 1000003) ^ this.k.hashCode()) * 1000003) ^ this.l.hashCode()) * 1000003) ^ this.m.hashCode()) * 1000003) ^ this.n.hashCode()) * 1000003) ^ this.o.hashCode()) * 1000003) ^ this.p.hashCode()) * 1000003;
        if (true == this.q) {
            i2 = 1231;
        }
        return hashCode2 ^ i2;
    }

    @Override // defpackage.gmu
    public final bhr i() {
        return this.k;
    }

    @Override // defpackage.gmu
    public final gmt j() {
        return new gme(this);
    }

    @Override // defpackage.gmu
    public final jux k() {
        return this.c;
    }

    @Override // defpackage.gmu
    public final lgy l() {
        return this.p;
    }

    @Override // defpackage.gmu
    public final lgy m() {
        return this.o;
    }

    @Override // defpackage.gmu
    public final lgy n() {
        return this.j;
    }

    @Override // defpackage.gmu
    public final String o() {
        return this.e;
    }

    @Override // defpackage.gmu
    public final String p() {
        return this.b;
    }

    @Override // defpackage.gmu
    public final boolean q() {
        return this.h;
    }

    @Override // defpackage.gmu
    public final boolean r() {
        return this.q;
    }

    public final String toString() {
        String obj = this.c.toString();
        String obj2 = this.j.toString();
        String obj3 = this.k.toString();
        String obj4 = this.l.toString();
        String obj5 = this.m.toString();
        String obj6 = this.n.toString();
        String J = hie.J(this.o);
        String J2 = hie.J(this.p);
        return "RecognitionSession{modelVersion=" + this.a + ", locale=" + this.b + ", personalizationInfo=" + obj + ", callerUid=" + this.d + ", callingPackageName=" + this.e + ", startTimeMs=" + this.f + ", endTimeMs=" + this.g + ", sodaFirstWordTranscriptionMs=0, firstTranscriptionSnapshotLatencyMs=0, isRestart=" + this.h + ", error=" + this.i + ", sodaUnstableWordsCount=0, clientUnstableWordsCount=0, asrSessionCount=0, asrSegmentsCount=0, moreThan2SecondsOfDecoderSilence=0, moreThan5SecondsOfDecoderSilence=0, sameWordAtLeastThreeTimesInARow=" + obj2 + ", wordTranscriptionStats=" + obj3 + ", punctuationTranscriptionStats=" + obj4 + ", predictedPunctuationTranscriptionStats=" + obj5 + ", emojiTranscriptionStats=" + obj6 + ", biasedPhrasesTranscriptionStats=" + J + ", biasedPhrasesEditStats=" + J2 + ", isSmartDictation=" + this.q + "}";
    }

    @Override // defpackage.gmu
    public final void s() {
    }

    @Override // defpackage.gmu
    public final void t() {
    }

    @Override // defpackage.gmu
    public final void u() {
    }

    @Override // defpackage.gmu
    public final void v() {
    }

    @Override // defpackage.gmu
    public final void w() {
    }

    @Override // defpackage.gmu
    public final void x() {
    }

    @Override // defpackage.gmu
    public final void y() {
    }

    @Override // defpackage.gmu
    public final void z() {
    }
}
