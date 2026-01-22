package defpackage;
/* compiled from: PG */
/* renamed from: fpn  reason: default package */
/* loaded from: classes.dex */
public final class fpn extends fpj {
    private volatile transient String c;

    public fpn(String str, lgq lgqVar) {
        super(str, lgqVar);
    }

    @Override // defpackage.fpj
    public final String toString() {
        if (this.c == null) {
            synchronized (this) {
                if (this.c == null) {
                    String str = this.a;
                    String obj = this.b.toString();
                    this.c = "ScreenText{text=" + str + ", blocks=" + obj + "}";
                    if (this.c == null) {
                        throw new NullPointerException("toString() cannot return null");
                    }
                }
            }
        }
        return this.c;
    }
}
