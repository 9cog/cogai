package defpackage;
/* compiled from: PG */
/* renamed from: efl  reason: default package */
/* loaded from: classes.dex */
public final class efl implements efm {
    private final Object a;
    private final Object b;
    private final boolean c;

    public efl(Object obj, Object obj2, boolean z) {
        this.a = obj;
        this.b = obj2;
        this.c = z;
    }

    @Override // defpackage.efm
    public final String a(boolean z) {
        Object obj;
        if (z && this.c) {
            obj = "[redacted]";
        } else {
            obj = this.b;
        }
        return a.ao(obj, this.a, "- ", ": ");
    }
}
