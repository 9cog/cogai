package defpackage;
/* compiled from: PG */
/* renamed from: lrp  reason: default package */
/* loaded from: classes.dex */
public abstract class lrp {
    public final int a;
    public final lpl b;

    /* JADX INFO: Access modifiers changed from: protected */
    public lrp(lpl lplVar, int i) {
        if (lplVar != null) {
            if (i >= 0) {
                this.a = i;
                this.b = lplVar;
                return;
            }
            throw new IllegalArgumentException(a.ak(i, "invalid index: "));
        }
        throw new IllegalArgumentException("format options cannot be null");
    }

    public abstract void a(lrt lrtVar, Object obj);
}
