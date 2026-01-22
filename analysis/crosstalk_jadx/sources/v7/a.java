package v7;

import c8.c;
/* loaded from: classes.dex */
public class a extends u7.a {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v7.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0223a {

        /* renamed from: a  reason: collision with root package name */
        public static final C0223a f15790a = new C0223a();

        /* renamed from: b  reason: collision with root package name */
        public static final Integer f15791b;

        /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
        static {
            Integer num;
            Object obj;
            Integer num2 = null;
            try {
                obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            } catch (Throwable unused) {
            }
            if (obj instanceof Integer) {
                num = (Integer) obj;
                if (num != null) {
                    if (num.intValue() > 0) {
                        num2 = num;
                    }
                }
                f15791b = num2;
            }
            num = null;
            if (num != null) {
            }
            f15791b = num2;
        }

        private C0223a() {
        }
    }

    private final boolean c(int i10) {
        Integer num = C0223a.f15791b;
        return num == null || num.intValue() >= i10;
    }

    @Override // t7.a
    public c b() {
        return c(34) ? new d8.a() : super.b();
    }
}
