package defpackage;
/* compiled from: PG */
/* renamed from: fpp  reason: default package */
/* loaded from: classes.dex */
public final class fpp extends fpx {
    private volatile transient String m;

    public fpp(String str, fpy fpyVar, String str2, int i, lgq lgqVar, int i2, mfa mfaVar, boolean z, int i3, int i4, String str3, String str4) {
        super(str, fpyVar, str2, i, lgqVar, i2, mfaVar, z, i3, i4, str3, str4);
    }

    @Override // defpackage.fpx
    public final String toString() {
        if (this.m == null) {
            synchronized (this) {
                if (this.m == null) {
                    String str = this.a;
                    String obj = this.b.toString();
                    String str2 = this.c;
                    int i = this.d;
                    String obj2 = this.e.toString();
                    String e = mgb.e(this.l);
                    String c = mgb.c();
                    String obj3 = this.f.toString();
                    boolean z = this.g;
                    int i2 = this.h;
                    int i3 = this.i;
                    String str3 = this.j;
                    String str4 = this.k;
                    this.m = "TextEntity{id=" + str + ", textSpan=" + obj + ", entityText=" + str2 + ", selectionIndex=" + i + ", suggestionGroups=" + obj2 + ", annotationSource=" + e + ", annotationType=" + c + ", verticalType=" + obj3 + ", isGeneric=" + z + ", suggestionLevel=" + i2 + ", numWords=" + i3 + ", targetAppPackage=" + str3 + ", tcSuggestedEntityName=" + str4 + "}";
                    if (this.m == null) {
                        throw new NullPointerException("toString() cannot return null");
                    }
                }
            }
        }
        return this.m;
    }
}
