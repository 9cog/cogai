package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: ced  reason: default package */
/* loaded from: classes.dex */
public final class ced implements cdl {
    public final chz a;
    public final float b;
    public final Optional c;
    public final Optional d;
    public final Optional e;
    public final Optional f;
    public final Optional g;
    public final Optional h;
    public final Optional i;
    public final Optional j;
    public final Optional k;

    public ced() {
        throw null;
    }

    @Override // defpackage.cdl
    public final float a() {
        return this.b;
    }

    @Override // defpackage.cdl
    public final Optional b() {
        return this.e;
    }

    public final String c() {
        return this.a.name();
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        cdl cdlVar = (cdl) obj;
        if (this.e.isPresent() && cdlVar.b().isPresent()) {
            return Float.compare(((Float) this.e.get()).floatValue(), ((Float) cdlVar.b().get()).floatValue());
        }
        return Float.compare(this.b, cdlVar.a());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ced) {
            ced cedVar = (ced) obj;
            if (this.a.equals(cedVar.a)) {
                if (Float.floatToIntBits(this.b) == Float.floatToIntBits(cedVar.b) && this.c.equals(cedVar.c) && this.d.equals(cedVar.d) && this.e.equals(cedVar.e) && this.f.equals(cedVar.f) && this.g.equals(cedVar.g) && this.h.equals(cedVar.h) && this.i.equals(cedVar.i) && this.j.equals(cedVar.j) && this.k.equals(cedVar.k)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((((((((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.b)) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode()) * 1000003) ^ this.g.hashCode()) * 1000003) ^ this.h.hashCode()) * 1000003) ^ this.i.hashCode();
        return this.k.hashCode() ^ (((hashCode * 1000003) ^ this.j.hashCode()) * 1000003);
    }

    public final String toString() {
        Optional optional = this.k;
        Optional optional2 = this.j;
        Optional optional3 = this.i;
        Optional optional4 = this.h;
        Optional optional5 = this.g;
        Optional optional6 = this.f;
        Optional optional7 = this.e;
        Optional optional8 = this.d;
        Optional optional9 = this.c;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(optional9);
        String valueOf3 = String.valueOf(optional8);
        String valueOf4 = String.valueOf(optional7);
        String valueOf5 = String.valueOf(optional6);
        String valueOf6 = String.valueOf(optional5);
        String valueOf7 = String.valueOf(optional4);
        String valueOf8 = String.valueOf(optional3);
        String valueOf9 = String.valueOf(optional2);
        String valueOf10 = String.valueOf(optional);
        return "SoundRecognitionSuggestion{label=" + valueOf + ", score=" + this.b + ", startTime=" + valueOf2 + ", endTime=" + valueOf3 + ", priorityScore=" + valueOf4 + ", smoothingFactor=" + valueOf5 + ", interpolationFactor=" + valueOf6 + ", isMusical=" + valueOf7 + ", usesStrictSmoothing=" + valueOf8 + ", isBackgroundSound=" + valueOf9 + ", eventLength=" + valueOf10 + "}";
    }

    public ced(chz chzVar, float f, Optional optional, Optional optional2, Optional optional3, Optional optional4, Optional optional5, Optional optional6, Optional optional7, Optional optional8, Optional optional9) {
        this.a = chzVar;
        this.b = f;
        this.c = optional;
        this.d = optional2;
        this.e = optional3;
        this.f = optional4;
        this.g = optional5;
        this.h = optional6;
        this.i = optional7;
        this.j = optional8;
        this.k = optional9;
    }
}
