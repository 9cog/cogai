package defpackage;
/* compiled from: PG */
/* renamed from: mp  reason: default package */
/* loaded from: classes.dex */
public final class mp {
    public static final vr b = new vr(20);
    public int a;
    public amq c;
    public amq d;

    private mp() {
    }

    public static mp a() {
        mp mpVar = (mp) b.a();
        if (mpVar == null) {
            return new mp();
        }
        return mpVar;
    }

    public static void b(mp mpVar) {
        mpVar.a = 0;
        mpVar.c = null;
        mpVar.d = null;
        b.b(mpVar);
    }
}
