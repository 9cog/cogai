package me.carda.awesome_notifications.core.enumerators;
/* loaded from: classes.dex */
public enum d implements q {
    stick("stick"),
    stickCompatibility("stickCompatibility"),
    notStick("notStick"),
    deliverIntent("deliverIntent");
    
    static d[] valueList = (d[]) d.class.getEnumConstants();
    private final String safeName;

    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f11819a;

        static {
            int[] iArr = new int[d.values().length];
            f11819a = iArr;
            try {
                iArr[d.notStick.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11819a[d.stickCompatibility.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11819a[d.deliverIntent.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11819a[d.stick.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    d(String str) {
        this.safeName = str;
    }

    public static d i(String str) {
        int length;
        if (str == null || (length = str.length()) == 0) {
            return null;
        }
        if (p.a(str, length, 0, 's')) {
            return p.a(str, length, 5, 'c') ? stickCompatibility : stick;
        } else if (p.a(str, length, 0, 'n')) {
            return notStick;
        } else {
            if (p.a(str, length, 0, 'd')) {
                return deliverIntent;
            }
            return null;
        }
    }

    @Override // me.carda.awesome_notifications.core.enumerators.q
    public String g() {
        return this.safeName;
    }

    public int k() {
        int i10 = a.f11819a[ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                return i10 != 3 ? 1 : 3;
            }
            return 0;
        }
        return 2;
    }
}
