package defpackage;
/* compiled from: PG */
/* renamed from: geg  reason: default package */
/* loaded from: classes.dex */
public final class geg {
    public final mhg a;
    public final mhh b;

    public geg() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof geg) {
            geg gegVar = (geg) obj;
            if (this.a.equals(gegVar.a) && this.b.equals(gegVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        mhh mhhVar = this.b;
        String obj = this.a.toString();
        String obj2 = mhhVar.toString();
        return "TextInputPreprocessingResult{screenTexts=" + obj + ", textClassifierResult=" + obj2 + "}";
    }

    public geg(mhg mhgVar, mhh mhhVar) {
        if (mhgVar == null) {
            throw new NullPointerException("Null screenTexts");
        }
        this.a = mhgVar;
        if (mhhVar != null) {
            this.b = mhhVar;
            return;
        }
        throw new NullPointerException("Null textClassifierResult");
    }
}
