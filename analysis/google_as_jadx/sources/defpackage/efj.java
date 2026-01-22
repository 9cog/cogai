package defpackage;
/* compiled from: PG */
/* renamed from: efj  reason: default package */
/* loaded from: classes.dex */
public final class efj implements efm {
    private final int a;
    private final Object b;

    public efj(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.efm
    public final String a(boolean z) {
        int i = this.a;
        String str = "#";
        int i2 = 1;
        if (i != 1) {
            int length = "#".length();
            if (length != 0) {
                if (length != 1) {
                    StringBuilder sb = new StringBuilder("#".length() * i);
                    while (true) {
                        sb.append((CharSequence) "#");
                        if (i2 == i) {
                            break;
                        }
                        i2++;
                    }
                    str = sb.toString();
                } else {
                    char charAt = "#".charAt(0);
                    char[] cArr = new char[i];
                    for (int i3 = 0; i3 < i; i3++) {
                        cArr[i3] = charAt;
                    }
                    str = new String(cArr);
                }
            } else {
                str = "";
            }
        }
        return str + " " + this.b;
    }
}
