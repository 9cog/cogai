package defpackage;
/* compiled from: PG */
/* renamed from: imf  reason: default package */
/* loaded from: classes.dex */
public abstract class imf {
    public static ime e() {
        ime imeVar = new ime();
        imeVar.d(false);
        imeVar.b(false);
        return imeVar;
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract boolean c();

    public abstract boolean d();

    public String toString() {
        return ina.c(d(), b(), c(), a());
    }
}
