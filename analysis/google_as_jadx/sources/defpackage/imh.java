package defpackage;
/* compiled from: PG */
/* renamed from: imh  reason: default package */
/* loaded from: classes.dex */
public abstract class imh {
    public static img c() {
        img imgVar = new img();
        imgVar.b(false);
        return imgVar;
    }

    public abstract imf a();

    public abstract boolean b();

    public String toString() {
        String str;
        String obj = a().toString();
        if (true != b()) {
            str = "bg";
        } else {
            str = "fg";
        }
        return "{" + obj + ", " + str + "}";
    }
}
