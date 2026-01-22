package i8;
/* loaded from: classes.dex */
public final class y1 {

    /* renamed from: a  reason: collision with root package name */
    private static final n8.h0 f9788a = new n8.h0("COMPLETING_ALREADY");

    /* renamed from: b  reason: collision with root package name */
    public static final n8.h0 f9789b = new n8.h0("COMPLETING_WAITING_CHILDREN");

    /* renamed from: c  reason: collision with root package name */
    private static final n8.h0 f9790c = new n8.h0("COMPLETING_RETRY");

    /* renamed from: d  reason: collision with root package name */
    private static final n8.h0 f9791d = new n8.h0("TOO_LATE_TO_CANCEL");

    /* renamed from: e  reason: collision with root package name */
    private static final n8.h0 f9792e = new n8.h0("SEALED");

    /* renamed from: f  reason: collision with root package name */
    private static final z0 f9793f = new z0(false);

    /* renamed from: g  reason: collision with root package name */
    private static final z0 f9794g = new z0(true);

    public static final Object g(Object obj) {
        return obj instanceof l1 ? new m1((l1) obj) : obj;
    }

    public static final Object h(Object obj) {
        l1 l1Var;
        m1 m1Var = obj instanceof m1 ? (m1) obj : null;
        return (m1Var == null || (l1Var = m1Var.f9740a) == null) ? obj : l1Var;
    }
}
