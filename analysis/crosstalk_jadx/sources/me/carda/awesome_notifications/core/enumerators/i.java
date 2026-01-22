package me.carda.awesome_notifications.core.enumerators;
/* loaded from: classes.dex */
public enum i implements q {
    None("None"),
    Min("Min"),
    Low("Low"),
    Default("Default"),
    High("High"),
    Max("Max");
    
    static i[] valueList = (i[]) i.class.getEnumConstants();
    private final String safeName;

    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f11820a;

        static {
            int[] iArr = new int[i.values().length];
            f11820a = iArr;
            try {
                iArr[i.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11820a[i.Min.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11820a[i.Low.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11820a[i.High.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11820a[i.Max.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11820a[i.Default.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    i(String str) {
        this.safeName = str;
    }

    public static i i(int i10) {
        if (i10 < 0) {
            i10 = 0;
        }
        if (i10 > 5) {
            i10 = 5;
        }
        return values()[i10];
    }

    public static i k(String str) {
        int length;
        if (str == null || (length = str.length()) == 0) {
            return null;
        }
        if (p.a(str, length, 0, 'h')) {
            return High;
        }
        if (p.a(str, length, 0, 'd')) {
            return Default;
        }
        if (p.a(str, length, 0, 'l')) {
            return Low;
        }
        if (p.a(str, length, 0, 'm')) {
            return p.a(str, length, 1, 'a') ? Max : Min;
        } else if (p.a(str, length, 0, 'n')) {
            return None;
        } else {
            return null;
        }
    }

    public static int m(i iVar) {
        int[] iArr = a.f11820a;
        if (iVar == null) {
            iVar = Default;
        }
        int i10 = iArr[iVar.ordinal()];
        if (i10 == 1 || i10 == 2) {
            return -2;
        }
        if (i10 != 3) {
            if (i10 != 4) {
                return i10 != 5 ? 0 : 2;
            }
            return 1;
        }
        return -1;
    }

    @Override // me.carda.awesome_notifications.core.enumerators.q
    public String g() {
        return this.safeName;
    }
}
