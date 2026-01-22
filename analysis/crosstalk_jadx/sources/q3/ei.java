package q3;
/* loaded from: classes.dex */
public final class ei {

    /* renamed from: a  reason: collision with root package name */
    private static ei f13018a;

    private ei() {
    }

    public static synchronized ei a() {
        ei eiVar;
        synchronized (ei.class) {
            if (f13018a == null) {
                f13018a = new ei();
            }
            eiVar = f13018a;
        }
        return eiVar;
    }
}
