package me.carda.awesome_notifications.core.enumerators;
/* loaded from: classes.dex */
public enum n implements q {
    Secret("Secret"),
    Private("Private"),
    Public("Public");
    
    static n[] valueList = (n[]) n.class.getEnumConstants();
    private final String safeName;

    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f11821a;

        static {
            int[] iArr = new int[n.values().length];
            f11821a = iArr;
            try {
                iArr[n.Secret.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11821a[n.Public.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11821a[n.Private.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    n(String str) {
        this.safeName = str;
    }

    public static n i(String str) {
        int length;
        if (str == null || (length = str.length()) == 0) {
            return null;
        }
        if (p.a(str, length, 0, 's')) {
            return Secret;
        }
        if (p.a(str, length, 1, 'u')) {
            return Public;
        }
        if (p.a(str, length, 1, 'r')) {
            return Private;
        }
        return null;
    }

    public static int k(n nVar) {
        int[] iArr = a.f11821a;
        if (nVar == null) {
            nVar = Private;
        }
        int i10 = iArr[nVar.ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? 0 : 1;
        }
        return -1;
    }

    @Override // me.carda.awesome_notifications.core.enumerators.q
    public String g() {
        return this.safeName;
    }
}
