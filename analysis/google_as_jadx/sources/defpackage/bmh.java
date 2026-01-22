package defpackage;
/* compiled from: PG */
/* renamed from: bmh  reason: default package */
/* loaded from: classes.dex */
public final class bmh {
    public final long a;
    public final String b;
    public final int c;
    private final String d;

    public bmh() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bmh) {
            bmh bmhVar = (bmh) obj;
            if (this.a == bmhVar.a && this.b.equals(bmhVar.b) && this.d.equals(bmhVar.d) && this.c == bmhVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.a;
        int hashCode = ((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.b.hashCode();
        return this.c ^ (((hashCode * 1000003) ^ this.d.hashCode()) * 1000003);
    }

    public final String toString() {
        return "UsageEvent{timeStampMillis=" + this.a + ", packageName=" + this.b + ", className=" + this.d + ", eventType=" + this.c + "}";
    }

    public bmh(long j, String str, String str2, int i) {
        this.a = j;
        this.b = str;
        this.d = str2;
        this.c = i;
    }
}
