package defpackage;
/* compiled from: PG */
/* renamed from: dyq  reason: default package */
/* loaded from: classes.dex */
public final class dyq extends RuntimeException {
    private static final long serialVersionUID = 1;
    private final String a;

    public dyq(String str) {
        this.a = str;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return "MissingSubstitutionException, key = ".concat(String.valueOf(this.a));
    }
}
