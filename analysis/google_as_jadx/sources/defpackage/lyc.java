package defpackage;
/* compiled from: PG */
/* renamed from: lyc  reason: default package */
/* loaded from: classes.dex */
class lyc extends Throwable {
    public lyc() {
        super("Failure occurred while trying to finish a future.");
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return this;
    }
}
