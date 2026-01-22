package defpackage;

import java.text.BreakIterator;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: fpx  reason: default package */
/* loaded from: classes.dex */
public class fpx {
    public final String a;
    public final fpy b;
    public final String c;
    public final int d;
    public final lgq e;
    public final mfa f;
    public final boolean g;
    public final int h;
    public final int i;
    public final String j;
    public final String k;
    public final int l;

    public fpx() {
        throw null;
    }

    public static fpx a(String str, fpy fpyVar, String str2, int i, lgq lgqVar, int i2, mfa mfaVar, int i3, String str3, String str4) {
        boolean z;
        BreakIterator wordInstance = BreakIterator.getWordInstance();
        wordInstance.setText(str2);
        int i4 = 0;
        while (wordInstance.next() != -1) {
            i4++;
        }
        if (i2 == 5) {
            z = true;
        } else {
            z = false;
        }
        return new fpp(str, fpyVar, str2, i, lgqVar, i2, mfaVar, z, i3, i4, str3, str4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fpx)) {
            return false;
        }
        return this.c.equals(((fpx) obj).c);
    }

    public final int hashCode() {
        return this.c.toLowerCase(Locale.getDefault()).hashCode();
    }

    public String toString() {
        mfa mfaVar = this.f;
        int i = this.l;
        lgq lgqVar = this.e;
        String obj = this.b.toString();
        String obj2 = lgqVar.toString();
        String e = mgb.e(i);
        String c = mgb.c();
        String obj3 = mfaVar.toString();
        return "TextEntity{id=" + this.a + ", textSpan=" + obj + ", entityText=" + this.c + ", selectionIndex=" + this.d + ", suggestionGroups=" + obj2 + ", annotationSource=" + e + ", annotationType=" + c + ", verticalType=" + obj3 + ", isGeneric=" + this.g + ", suggestionLevel=" + this.h + ", numWords=" + this.i + ", targetAppPackage=" + this.j + ", tcSuggestedEntityName=" + this.k + "}";
    }

    public fpx(String str, fpy fpyVar, String str2, int i, lgq lgqVar, int i2, mfa mfaVar, boolean z, int i3, int i4, String str3, String str4) {
        if (str == null) {
            throw new NullPointerException("Null id");
        }
        this.a = str;
        this.b = fpyVar;
        if (str2 != null) {
            this.c = str2;
            this.d = i;
            if (lgqVar != null) {
                this.e = lgqVar;
                this.l = i2;
                if (mfaVar != null) {
                    this.f = mfaVar;
                    this.g = z;
                    this.h = i3;
                    this.i = i4;
                    this.j = str3;
                    this.k = str4;
                    return;
                }
                throw new NullPointerException("Null verticalType");
            }
            throw new NullPointerException("Null suggestionGroups");
        }
        throw new NullPointerException("Null entityText");
    }
}
