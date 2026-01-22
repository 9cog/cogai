package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: bpg  reason: default package */
/* loaded from: classes.dex */
public final class bpg {
    public final String a;
    public final float b;
    public final lhz c;
    public final lhz d;
    public final Optional e;
    private final int f;

    public bpg() {
        throw null;
    }

    public static bpf a() {
        bpf bpfVar = new bpf(null);
        bpfVar.a = -1;
        bpfVar.e = (byte) (bpfVar.e | 2);
        return bpfVar;
    }

    public static bpg b(String str, float f) {
        bpf a = a();
        a.b(str);
        a.c(f);
        return a.a();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bpg) {
            bpg bpgVar = (bpg) obj;
            if (this.a.equals(bpgVar.a)) {
                if (Float.floatToIntBits(this.b) == Float.floatToIntBits(bpgVar.b) && this.f == bpgVar.f && this.c.equals(bpgVar.c) && this.d.equals(bpgVar.d) && this.e.equals(bpgVar.e)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.b)) * 1000003) ^ this.f) * 1000003) ^ this.c.hashCode();
        return this.e.hashCode() ^ (((hashCode * 1000003) ^ this.d.hashCode()) * 1000003);
    }

    public final String toString() {
        Optional optional = this.e;
        lhz lhzVar = this.d;
        String valueOf = String.valueOf(this.c);
        String valueOf2 = String.valueOf(lhzVar);
        String valueOf3 = String.valueOf(optional);
        return "AiaiEntityConfidence{entity=" + this.a + ", score=" + this.b + ", probeSliceId=" + this.f + ", kgCollections=" + valueOf + ", verticals=" + valueOf2 + ", mid=" + valueOf3 + "}";
    }

    public bpg(String str, float f, int i, lhz lhzVar, lhz lhzVar2, Optional optional) {
        this.a = str;
        this.b = f;
        this.f = i;
        this.c = lhzVar;
        this.d = lhzVar2;
        this.e = optional;
    }
}
