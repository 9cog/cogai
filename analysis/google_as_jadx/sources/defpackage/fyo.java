package defpackage;
/* compiled from: PG */
/* renamed from: fyo  reason: default package */
/* loaded from: classes.dex */
final class fyo extends ogp implements oft {
    private final /* synthetic */ int d;
    public static final fyo c = new fyo(2);
    public static final fyo b = new fyo(1);
    public static final fyo a = new fyo(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fyo(int i) {
        super(1);
        this.d = i;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        int i = this.d;
        if (i != 0) {
            if (i != 1) {
                fvr fvrVar = (fvr) obj;
                ogo.e(fvrVar, "it");
                Class<?> cls = fvrVar.getClass();
                long a2 = fvrVar.a();
                return "[" + cls + ":" + a2 + "]";
            }
            Class cls2 = (Class) obj;
            ogo.e(cls2, "it");
            String name = cls2.getName();
            ogo.d(name, "getName(...)");
            return name;
        }
        fvr fvrVar2 = (fvr) obj;
        ogo.e(fvrVar2, "it");
        String name2 = fvrVar2.getClass().getName();
        ogo.d(name2, "getName(...)");
        return name2;
    }
}
