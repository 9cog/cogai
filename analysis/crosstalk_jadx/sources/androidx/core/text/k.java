package androidx.core.text;

import java.util.Locale;
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    public static final j f3526a = new e(null, false);

    /* renamed from: b  reason: collision with root package name */
    public static final j f3527b = new e(null, true);

    /* renamed from: c  reason: collision with root package name */
    public static final j f3528c;

    /* renamed from: d  reason: collision with root package name */
    public static final j f3529d;

    /* renamed from: e  reason: collision with root package name */
    public static final j f3530e;

    /* renamed from: f  reason: collision with root package name */
    public static final j f3531f;

    /* loaded from: classes.dex */
    private static class a implements c {

        /* renamed from: b  reason: collision with root package name */
        static final a f3532b = new a(true);

        /* renamed from: a  reason: collision with root package name */
        private final boolean f3533a;

        private a(boolean z9) {
            this.f3533a = z9;
        }

        @Override // androidx.core.text.k.c
        public int a(CharSequence charSequence, int i10, int i11) {
            int i12 = i11 + i10;
            boolean z9 = false;
            while (i10 < i12) {
                int a10 = k.a(Character.getDirectionality(charSequence.charAt(i10)));
                if (a10 != 0) {
                    if (a10 != 1) {
                        continue;
                        i10++;
                    } else if (!this.f3533a) {
                        return 1;
                    }
                } else if (this.f3533a) {
                    return 0;
                }
                z9 = true;
                i10++;
            }
            if (z9) {
                return this.f3533a ? 1 : 0;
            }
            return 2;
        }
    }

    /* loaded from: classes.dex */
    private static class b implements c {

        /* renamed from: a  reason: collision with root package name */
        static final b f3534a = new b();

        private b() {
        }

        @Override // androidx.core.text.k.c
        public int a(CharSequence charSequence, int i10, int i11) {
            int i12 = i11 + i10;
            int i13 = 2;
            while (i10 < i12 && i13 == 2) {
                i13 = k.b(Character.getDirectionality(charSequence.charAt(i10)));
                i10++;
            }
            return i13;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface c {
        int a(CharSequence charSequence, int i10, int i11);
    }

    /* loaded from: classes.dex */
    private static abstract class d implements j {

        /* renamed from: a  reason: collision with root package name */
        private final c f3535a;

        d(c cVar) {
            this.f3535a = cVar;
        }

        private boolean b(CharSequence charSequence, int i10, int i11) {
            int a10 = this.f3535a.a(charSequence, i10, i11);
            if (a10 != 0) {
                if (a10 != 1) {
                    return a();
                }
                return false;
            }
            return true;
        }

        protected abstract boolean a();

        @Override // androidx.core.text.j
        public boolean isRtl(CharSequence charSequence, int i10, int i11) {
            if (charSequence == null || i10 < 0 || i11 < 0 || charSequence.length() - i11 < i10) {
                throw new IllegalArgumentException();
            }
            return this.f3535a == null ? a() : b(charSequence, i10, i11);
        }
    }

    /* loaded from: classes.dex */
    private static class e extends d {

        /* renamed from: b  reason: collision with root package name */
        private final boolean f3536b;

        e(c cVar, boolean z9) {
            super(cVar);
            this.f3536b = z9;
        }

        @Override // androidx.core.text.k.d
        protected boolean a() {
            return this.f3536b;
        }
    }

    /* loaded from: classes.dex */
    private static class f extends d {

        /* renamed from: b  reason: collision with root package name */
        static final f f3537b = new f();

        f() {
            super(null);
        }

        @Override // androidx.core.text.k.d
        protected boolean a() {
            return l.a(Locale.getDefault()) == 1;
        }
    }

    static {
        b bVar = b.f3534a;
        f3528c = new e(bVar, false);
        f3529d = new e(bVar, true);
        f3530e = new e(a.f3532b, false);
        f3531f = f.f3537b;
    }

    static int a(int i10) {
        if (i10 != 0) {
            return (i10 == 1 || i10 == 2) ? 0 : 2;
        }
        return 1;
    }

    static int b(int i10) {
        if (i10 != 0) {
            if (i10 == 1 || i10 == 2) {
                return 0;
            }
            switch (i10) {
                case 14:
                case 15:
                    break;
                case 16:
                case 17:
                    return 0;
                default:
                    return 2;
            }
        }
        return 1;
    }
}
