package defpackage;
/* compiled from: PG */
/* renamed from: iyo  reason: default package */
/* loaded from: classes.dex */
public final class iyo extends ogp implements oft {
    private final /* synthetic */ int c;
    public static final iyo b = new iyo(1);
    public static final iyo a = new iyo(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iyo(int i) {
        super(1);
        this.c = i;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        jaz jazVar;
        boolean z = true;
        if (this.c != 0) {
            jaz jazVar2 = (jaz) obj;
            ogo.e(jazVar2, "it");
            if (hjl.w(jazVar2.b) || jazVar2.b.contains(jbd.d)) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
        ogo.e((jaz) obj, "it");
        return Boolean.valueOf(!hjl.w(jazVar.b));
    }
}
