package defpackage;
/* compiled from: PG */
/* renamed from: ove  reason: default package */
/* loaded from: classes.dex */
public final class ove {
    public final otn a;
    public final int b;
    public final String c;

    public ove(otn otnVar, int i, String str) {
        ogo.e(otnVar, "protocol");
        ogo.e(str, "message");
        this.a = otnVar;
        this.b = i;
        this.c = str;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.a == otn.a) {
            sb.append("HTTP/1.0");
        } else {
            sb.append("HTTP/1.1");
        }
        sb.append(' ');
        sb.append(this.b);
        sb.append(' ');
        sb.append(this.c);
        return sb.toString();
    }
}
