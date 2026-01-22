package defpackage;
/* compiled from: PG */
/* renamed from: oew  reason: default package */
/* loaded from: classes.dex */
public final class oew implements oei {
    public static final oew a = new oew();

    private oew() {
    }

    @Override // defpackage.oei
    public final void bN(Object obj) {
        throw new IllegalStateException("This continuation is already complete");
    }

    @Override // defpackage.oei
    public final oeo e() {
        throw new IllegalStateException("This continuation is already complete");
    }

    public final String toString() {
        return "This continuation is already complete";
    }
}
