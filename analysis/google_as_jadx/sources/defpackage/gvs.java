package defpackage;

import j$.util.Objects;
import j$.util.Optional;
/* compiled from: PG */
/* renamed from: gvs  reason: default package */
/* loaded from: classes.dex */
public final class gvs {
    private static final lph j = flh.a;
    public final gvq a;
    public final gvq b;
    public final gvq c;
    public final gvq d;
    public final boolean e;
    public final boolean f;
    public final int g;
    public final int h;
    public final int i;
    private final gvq k;

    public gvs() {
        throw null;
    }

    public static boolean h(gvs gvsVar) {
        Optional optional;
        gvq gvqVar = gvsVar.d;
        if (gvqVar != null && (optional = gvqVar.b) != null && optional.isPresent()) {
            return true;
        }
        return false;
    }

    public static gvs i(gvq gvqVar, gvq gvqVar2, gvq gvqVar3, gvq gvqVar4, gvq gvqVar5, boolean z, int i, boolean z2, int i2, int i3) {
        if (gvqVar != null) {
            if (gvqVar2 != null) {
                if (gvqVar3 != null) {
                    if (gvqVar4 != null) {
                        if (gvqVar5 != null) {
                            if (i != 0) {
                                return new gvs(gvqVar, gvqVar2, gvqVar5, gvqVar4, gvqVar3, z, z2, i, i2, i3);
                            }
                            throw new NullPointerException("Null strategyType");
                        }
                        throw new NullPointerException("Null timestamp");
                    }
                    throw new NullPointerException("Null contactName");
                }
                throw new NullPointerException("Null text");
            }
            throw new NullPointerException("Null subTitle");
        }
        throw new NullPointerException("Null conversationTitle");
    }

    private final Optional k() {
        return this.d.b.map(new gvr(1));
    }

    public final gvs a(boolean z) {
        gvq gvqVar;
        if (z) {
            gvqVar = gvq.a("User");
        } else {
            gvqVar = this.c;
        }
        return i(this.a, this.k, this.d, gvqVar, this.b, z, this.i, this.f, this.g, this.h);
    }

    public final gvs b(gvq gvqVar) {
        return i(gvqVar, this.k, this.d, this.c, this.b, this.e, this.i, this.f, this.g, this.h);
    }

    public final Optional c() {
        return this.d.d.map(new gvr(0));
    }

    public final Optional d() {
        return this.d.d.map(new gvr(2));
    }

    public final boolean e(gvs gvsVar) {
        if (h(this) && h(gvsVar)) {
            return ((hdg) this.d.b.get()).a.equals(((hdg) gvsVar.d.b.get()).a);
        }
        ((lpe) j.l().j("com/google/android/apps/miphone/aiai/viewsemantics/api/MessageTurn", "equalsByAutofillId", 138, "MessageTurn.java")).s("[MessageTurn] Sanity check failed while comparing Autofill ID");
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gvs)) {
            return false;
        }
        gvs gvsVar = (gvs) obj;
        gvq gvqVar = this.d;
        if (gvqVar.c.equals(gvsVar.d.c)) {
            gvq gvqVar2 = this.c;
            if (gvqVar2.c.equals(gvsVar.c.c) && this.e == gvsVar.e && this.d.b.isPresent()) {
                int i = this.i;
                int i2 = gvsVar.i;
                if (i != 0) {
                    if (i == i2 && k().equals(gvsVar.k())) {
                        return true;
                    }
                } else {
                    throw null;
                }
            }
        }
        return false;
    }

    public final boolean f(gvs gvsVar, boolean z) {
        if (z) {
            gvq gvqVar = this.d;
            if (gvqVar.c.equals(gvsVar.d.c) && this.e == gvsVar.e) {
                return true;
            }
            return false;
        }
        gvq gvqVar2 = this.d;
        if (gvqVar2.c.equals(gvsVar.d.c)) {
            gvq gvqVar3 = this.c;
            if (gvqVar3.c.equals(gvsVar.c.c) && this.e == gvsVar.e) {
                gvq gvqVar4 = this.b;
                if (gvqVar4.c.equals(gvsVar.b.c)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean g(gvs gvsVar, boolean z) {
        if (f(gvsVar, z) && e(gvsVar)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.d.c, this.c.c, this.b.c, Boolean.valueOf(this.e), k());
    }

    public final String j() {
        String str;
        String str2;
        String format = String.format("\tTitle=%s", this.a.c);
        String format2 = String.format("\tSubTitle=%s", this.k.c);
        if (this.d.c.length() > 20) {
            str = String.valueOf(this.d.c.substring(0, 20)).concat("...");
        } else {
            str = this.d.c;
        }
        String format3 = String.format("\tText=%s", str);
        String format4 = String.format("\tContact Name=%s", this.c.c);
        String format5 = String.format("\tTimestamp=%s", this.b.c);
        if (true != this.e) {
            str2 = "No";
        } else {
            str2 = "Yes";
        }
        String format6 = String.format("\tIsSent=%s", str2);
        String format7 = String.format("\tStrategy=%s", grx.h(this.i));
        String format8 = String.format("\tMessageDeletionRequested=%s", Boolean.valueOf(this.f));
        String format9 = String.format("\tLeftAlign=%s", Integer.valueOf(this.g));
        String format10 = String.format("\tRightAlign=%s", Integer.valueOf(this.h));
        String format11 = String.format("\tNormalizedBottomCoordinate=%s, NormalizedTopCoordinate=%s", c(), d());
        return "\n\tMessage Turn {\n\t" + format + "\n\t" + format2 + "\n\t" + format3 + "\n\t" + format4 + "\n\t" + format5 + "\n\t" + format6 + "\n\t" + format7 + "\n\t" + format8 + "\n\t" + format9 + "\n\t" + format10 + "\n\t" + format11 + "\n\t}";
    }

    public final String toString() {
        gvq gvqVar = this.d;
        gvq gvqVar2 = this.c;
        gvq gvqVar3 = this.b;
        gvq gvqVar4 = this.k;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(gvqVar4);
        String valueOf3 = String.valueOf(gvqVar3);
        String valueOf4 = String.valueOf(gvqVar2);
        String valueOf5 = String.valueOf(gvqVar);
        return "MessageTurn{conversationTitle=" + valueOf + ", subTitle=" + valueOf2 + ", timestamp=" + valueOf3 + ", contactName=" + valueOf4 + ", text=" + valueOf5 + ", isSent=" + this.e + ", messageDeletionRequested=" + this.f + ", strategyType=" + grx.h(this.i) + ", leftAlignment=" + this.g + ", rightAlignment=" + this.h + "}";
    }

    public gvs(gvq gvqVar, gvq gvqVar2, gvq gvqVar3, gvq gvqVar4, gvq gvqVar5, boolean z, boolean z2, int i, int i2, int i3) {
        this.a = gvqVar;
        this.k = gvqVar2;
        this.b = gvqVar3;
        this.c = gvqVar4;
        this.d = gvqVar5;
        this.e = z;
        this.f = z2;
        this.i = i;
        this.g = i2;
        this.h = i3;
    }
}
