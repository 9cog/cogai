package defpackage;
/* compiled from: PG */
/* renamed from: loj  reason: default package */
/* loaded from: classes.dex */
final class loj extends lok {
    private final String b;
    private final String c;
    private final int d;
    private final String e;
    private int f = 0;

    public loj(String str, String str2, int i, String str3) {
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
    }

    @Override // defpackage.lok
    public final int a() {
        return (char) this.d;
    }

    @Override // defpackage.lok
    public final String b() {
        return this.b.replace('/', '.');
    }

    @Override // defpackage.lok
    public final String c() {
        return this.e;
    }

    @Override // defpackage.lok
    public final String d() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof loj) {
            loj lojVar = (loj) obj;
            if (this.c.equals(lojVar.c) && this.d == lojVar.d && b().equals(lojVar.b())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f;
        if (i == 0) {
            int hashCode = ((this.c.hashCode() + 4867) * 31) + this.d;
            this.f = hashCode;
            return hashCode;
        }
        return i;
    }
}
