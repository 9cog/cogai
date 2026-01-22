package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lyb  reason: default package */
/* loaded from: classes.dex */
public final class lyb {
    static final lyb a;
    static final lyb b;
    final boolean c;
    final Throwable d;

    static {
        if (lyo.h) {
            b = null;
            a = null;
            return;
        }
        b = new lyb(false, null);
        a = new lyb(true, null);
    }

    public lyb(boolean z, Throwable th) {
        this.c = z;
        this.d = th;
    }
}
