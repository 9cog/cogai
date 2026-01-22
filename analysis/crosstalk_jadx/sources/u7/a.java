package u7;

import kotlin.jvm.internal.k;
/* loaded from: classes.dex */
public class a extends t7.a {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u7.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0220a {

        /* renamed from: a  reason: collision with root package name */
        public static final C0220a f15672a = new C0220a();

        /* renamed from: b  reason: collision with root package name */
        public static final Integer f15673b;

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
                f15673b = num2;
            }
            num = null;
            if (num != null) {
            }
            f15673b = num2;
        }

        private C0220a() {
        }
    }

    private final boolean c(int i10) {
        Integer num = C0220a.f15673b;
        return num == null || num.intValue() >= i10;
    }

    @Override // t7.a
    public void a(Throwable cause, Throwable exception) {
        k.e(cause, "cause");
        k.e(exception, "exception");
        if (c(19)) {
            cause.addSuppressed(exception);
        } else {
            super.a(cause, exception);
        }
    }
}
