package defpackage;
/* compiled from: PG */
/* renamed from: huu  reason: default package */
/* loaded from: classes.dex */
public final class huu extends Exception {
    public final hut a;
    public final int b;

    public huu(kob kobVar) {
        super((String) kobVar.c, (Throwable) kobVar.b);
        this.a = (hut) kobVar.d;
        this.b = kobVar.a;
    }

    public static kob a() {
        kob kobVar = new kob();
        kobVar.a = 2;
        return kobVar;
    }
}
