package defpackage;
/* compiled from: PG */
/* renamed from: hkc  reason: default package */
/* loaded from: classes.dex */
public final class hkc extends UnsupportedOperationException {
    private final hiv a;

    public hkc(hiv hivVar) {
        this.a = hivVar;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return "Missing ".concat(String.valueOf(String.valueOf(this.a)));
    }
}
