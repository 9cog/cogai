package defpackage;
/* compiled from: PG */
/* renamed from: aiu  reason: default package */
/* loaded from: classes.dex */
public final class aiu implements Comparable {
    public final int a;
    public final String b;
    public final String c;
    private final int d;

    public aiu(int i, int i2, String str, String str2) {
        ogo.e(str, "from");
        ogo.e(str2, "to");
        this.a = i;
        this.d = i2;
        this.b = str;
        this.c = str2;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        aiu aiuVar = (aiu) obj;
        ogo.e(aiuVar, "other");
        int i = this.a - aiuVar.a;
        if (i == 0) {
            return this.d - aiuVar.d;
        }
        return i;
    }
}
