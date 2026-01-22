package defpackage;
/* compiled from: PG */
/* renamed from: qg  reason: default package */
/* loaded from: classes.dex */
class qg extends Throwable {
    public qg() {
        super("Failure occurred while trying to finish a future.");
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return this;
    }
}
