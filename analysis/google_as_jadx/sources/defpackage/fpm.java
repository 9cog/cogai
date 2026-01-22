package defpackage;
/* compiled from: PG */
/* renamed from: fpm  reason: default package */
/* loaded from: classes.dex */
public final class fpm extends fpt {
    private volatile transient String d;

    public fpm(String str, lgq lgqVar, boolean z) {
        super(str, lgqVar, z);
    }

    @Override // defpackage.fpt
    public final String toString() {
        if (this.d == null) {
            synchronized (this) {
                if (this.d == null) {
                    String str = this.a;
                    String obj = this.b.toString();
                    boolean z = this.c;
                    this.d = "EntitySuggestionGroup{name=" + str + ", suggestions=" + obj + ", hiddenSuggestion=" + z + "}";
                    if (this.d == null) {
                        throw new NullPointerException("toString() cannot return null");
                    }
                }
            }
        }
        return this.d;
    }
}
