package defpackage;
/* compiled from: PG */
/* renamed from: oua  reason: default package */
/* loaded from: classes.dex */
public abstract class oua {
    public final String a;
    public ouc b;
    public long c;

    public oua(String str) {
        ogo.e(str, "name");
        this.a = str;
        this.c = -1L;
    }

    public abstract long a();

    public final String toString() {
        return this.a;
    }
}
