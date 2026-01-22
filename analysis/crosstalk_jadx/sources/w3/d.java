package w3;
/* loaded from: classes.dex */
public final class d extends IllegalStateException {
    private d(String str, Throwable th) {
        super(str, th);
    }

    public static IllegalStateException a(l<?> lVar) {
        if (lVar.l()) {
            Exception i10 = lVar.i();
            return new d("Complete with: ".concat(i10 != null ? "failure" : lVar.m() ? "result ".concat(String.valueOf(lVar.j())) : lVar.k() ? "cancellation" : "unknown issue"), i10);
        }
        return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
    }
}
