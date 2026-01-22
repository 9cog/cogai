package defpackage;

import j$.time.Instant;
/* compiled from: PG */
/* renamed from: etz  reason: default package */
/* loaded from: classes.dex */
public final class etz {
    public final int a;
    public final long b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;

    public etz(int i, long j, String str, String str2, int i2, String str3) {
        ogo.e(str, "packageName");
        ogo.e(str2, "conversationTitle");
        ogo.e(str3, "pecanConversationThreadId");
        this.a = i;
        this.b = j;
        this.c = str;
        this.d = str2;
        this.e = i2;
        this.f = str3;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, hdy] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, hdy] */
    public final gah a(fau fauVar) {
        gaj gajVar;
        gaj gajVar2;
        ogo.e(fauVar, "interner");
        String f = fauVar.f(this.c);
        gaj[] values = gaj.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i < length) {
                int i2 = this.e;
                gajVar = values[i];
                if (gajVar.d == i2) {
                    break;
                }
                i++;
            } else {
                gajVar = null;
                break;
            }
        }
        if (gajVar == null) {
            gajVar2 = gaj.a;
        } else {
            gajVar2 = gajVar;
        }
        String str = this.d;
        ogo.e(str, "str");
        if (((exb) fauVar.a.f()).B) {
            Object k = ((bdy) fauVar.b).k(str);
            ogo.d(k, "intern(...)");
            str = (String) k;
        }
        String str2 = str;
        Instant ofEpochMilli = Instant.ofEpochMilli(this.b);
        ogo.d(ofEpochMilli, "ofEpochMilli(...)");
        String str3 = this.f;
        ogo.e(str3, "str");
        if (((exb) fauVar.a.f()).B) {
            Object k2 = ((bdy) fauVar.e).k(str3);
            ogo.d(k2, "intern(...)");
            str3 = (String) k2;
        }
        return new gah(f, str2, gajVar2, ofEpochMilli, str3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof etz)) {
            return false;
        }
        etz etzVar = (etz) obj;
        if (this.a == etzVar.a && this.b == etzVar.b && ogo.i(this.c, etzVar.c) && ogo.i(this.d, etzVar.d) && this.e == etzVar.e && ogo.i(this.f, etzVar.f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((((((this.a * 31) + a.l(this.b)) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e) * 31) + this.f.hashCode();
    }

    public final String toString() {
        return "InAppInteractionEntity(id=" + this.a + ", triggerTime=" + this.b + ", packageName=" + this.c + ", conversationTitle=" + this.d + ", chatEventType=" + this.e + ", pecanConversationThreadId=" + this.f + ")";
    }
}
