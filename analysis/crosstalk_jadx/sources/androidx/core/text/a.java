package androidx.core.text;

import android.text.SpannableStringBuilder;
import java.util.Locale;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: d  reason: collision with root package name */
    static final j f3495d;

    /* renamed from: e  reason: collision with root package name */
    private static final String f3496e;

    /* renamed from: f  reason: collision with root package name */
    private static final String f3497f;

    /* renamed from: g  reason: collision with root package name */
    static final a f3498g;

    /* renamed from: h  reason: collision with root package name */
    static final a f3499h;

    /* renamed from: a  reason: collision with root package name */
    private final boolean f3500a;

    /* renamed from: b  reason: collision with root package name */
    private final int f3501b;

    /* renamed from: c  reason: collision with root package name */
    private final j f3502c;

    /* renamed from: androidx.core.text.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0035a {

        /* renamed from: a  reason: collision with root package name */
        private boolean f3503a;

        /* renamed from: b  reason: collision with root package name */
        private int f3504b;

        /* renamed from: c  reason: collision with root package name */
        private j f3505c;

        public C0035a() {
            c(a.e(Locale.getDefault()));
        }

        private static a b(boolean z9) {
            return z9 ? a.f3499h : a.f3498g;
        }

        private void c(boolean z9) {
            this.f3503a = z9;
            this.f3505c = a.f3495d;
            this.f3504b = 2;
        }

        public a a() {
            return (this.f3504b == 2 && this.f3505c == a.f3495d) ? b(this.f3503a) : new a(this.f3503a, this.f3504b, this.f3505c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: f  reason: collision with root package name */
        private static final byte[] f3506f = new byte[1792];

        /* renamed from: a  reason: collision with root package name */
        private final CharSequence f3507a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f3508b;

        /* renamed from: c  reason: collision with root package name */
        private final int f3509c;

        /* renamed from: d  reason: collision with root package name */
        private int f3510d;

        /* renamed from: e  reason: collision with root package name */
        private char f3511e;

        static {
            for (int i10 = 0; i10 < 1792; i10++) {
                f3506f[i10] = Character.getDirectionality(i10);
            }
        }

        b(CharSequence charSequence, boolean z9) {
            this.f3507a = charSequence;
            this.f3508b = z9;
            this.f3509c = charSequence.length();
        }

        private static byte c(char c10) {
            return c10 < 1792 ? f3506f[c10] : Character.getDirectionality(c10);
        }

        private byte f() {
            char charAt;
            int i10 = this.f3510d;
            do {
                int i11 = this.f3510d;
                if (i11 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f3507a;
                int i12 = i11 - 1;
                this.f3510d = i12;
                charAt = charSequence.charAt(i12);
                this.f3511e = charAt;
                if (charAt == '&') {
                    return (byte) 12;
                }
            } while (charAt != ';');
            this.f3510d = i10;
            this.f3511e = ';';
            return (byte) 13;
        }

        private byte g() {
            char charAt;
            do {
                int i10 = this.f3510d;
                if (i10 >= this.f3509c) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.f3507a;
                this.f3510d = i10 + 1;
                charAt = charSequence.charAt(i10);
                this.f3511e = charAt;
            } while (charAt != ';');
            return (byte) 12;
        }

        private byte h() {
            char charAt;
            int i10 = this.f3510d;
            while (true) {
                int i11 = this.f3510d;
                if (i11 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f3507a;
                int i12 = i11 - 1;
                this.f3510d = i12;
                char charAt2 = charSequence.charAt(i12);
                this.f3511e = charAt2;
                if (charAt2 == '<') {
                    return (byte) 12;
                }
                if (charAt2 == '>') {
                    break;
                } else if (charAt2 == '\"' || charAt2 == '\'') {
                    do {
                        int i13 = this.f3510d;
                        if (i13 > 0) {
                            CharSequence charSequence2 = this.f3507a;
                            int i14 = i13 - 1;
                            this.f3510d = i14;
                            charAt = charSequence2.charAt(i14);
                            this.f3511e = charAt;
                        }
                    } while (charAt != charAt2);
                }
            }
            this.f3510d = i10;
            this.f3511e = '>';
            return (byte) 13;
        }

        private byte i() {
            char charAt;
            int i10 = this.f3510d;
            while (true) {
                int i11 = this.f3510d;
                if (i11 >= this.f3509c) {
                    this.f3510d = i10;
                    this.f3511e = '<';
                    return (byte) 13;
                }
                CharSequence charSequence = this.f3507a;
                this.f3510d = i11 + 1;
                char charAt2 = charSequence.charAt(i11);
                this.f3511e = charAt2;
                if (charAt2 == '>') {
                    return (byte) 12;
                }
                if (charAt2 == '\"' || charAt2 == '\'') {
                    do {
                        int i12 = this.f3510d;
                        if (i12 < this.f3509c) {
                            CharSequence charSequence2 = this.f3507a;
                            this.f3510d = i12 + 1;
                            charAt = charSequence2.charAt(i12);
                            this.f3511e = charAt;
                        }
                    } while (charAt != charAt2);
                }
            }
        }

        byte a() {
            char charAt = this.f3507a.charAt(this.f3510d - 1);
            this.f3511e = charAt;
            if (Character.isLowSurrogate(charAt)) {
                int codePointBefore = Character.codePointBefore(this.f3507a, this.f3510d);
                this.f3510d -= Character.charCount(codePointBefore);
                return Character.getDirectionality(codePointBefore);
            }
            this.f3510d--;
            byte c10 = c(this.f3511e);
            if (this.f3508b) {
                char c11 = this.f3511e;
                return c11 == '>' ? h() : c11 == ';' ? f() : c10;
            }
            return c10;
        }

        byte b() {
            char charAt = this.f3507a.charAt(this.f3510d);
            this.f3511e = charAt;
            if (Character.isHighSurrogate(charAt)) {
                int codePointAt = Character.codePointAt(this.f3507a, this.f3510d);
                this.f3510d += Character.charCount(codePointAt);
                return Character.getDirectionality(codePointAt);
            }
            this.f3510d++;
            byte c10 = c(this.f3511e);
            if (this.f3508b) {
                char c11 = this.f3511e;
                return c11 == '<' ? i() : c11 == '&' ? g() : c10;
            }
            return c10;
        }

        int d() {
            this.f3510d = 0;
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            while (this.f3510d < this.f3509c && i10 == 0) {
                byte b10 = b();
                if (b10 != 0) {
                    if (b10 == 1 || b10 == 2) {
                        if (i12 == 0) {
                            return 1;
                        }
                    } else if (b10 != 9) {
                        switch (b10) {
                            case 14:
                            case 15:
                                i12++;
                                i11 = -1;
                                break;
                            case 16:
                            case 17:
                                i12++;
                                i11 = 1;
                                break;
                            case 18:
                                i12--;
                                i11 = 0;
                                break;
                        }
                    }
                } else if (i12 == 0) {
                    return -1;
                }
                i10 = i12;
            }
            if (i10 == 0) {
                return 0;
            }
            if (i11 != 0) {
                return i11;
            }
            while (this.f3510d > 0) {
                switch (a()) {
                    case 14:
                    case 15:
                        if (i10 == i12) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i10 == i12) {
                            return 1;
                        }
                        break;
                    case 18:
                        i12++;
                        continue;
                }
                i12--;
            }
            return 0;
        }

        int e() {
            this.f3510d = this.f3509c;
            int i10 = 0;
            int i11 = 0;
            while (this.f3510d > 0) {
                byte a10 = a();
                if (a10 != 0) {
                    if (a10 == 1 || a10 == 2) {
                        if (i10 == 0) {
                            return 1;
                        }
                        if (i11 == 0) {
                            i11 = i10;
                        }
                    } else if (a10 != 9) {
                        switch (a10) {
                            case 14:
                            case 15:
                                if (i11 == i10) {
                                    return -1;
                                }
                                i10--;
                                break;
                            case 16:
                            case 17:
                                if (i11 == i10) {
                                    return 1;
                                }
                                i10--;
                                break;
                            case 18:
                                i10++;
                                break;
                            default:
                                if (i11 != 0) {
                                    break;
                                } else {
                                    i11 = i10;
                                    break;
                                }
                        }
                    } else {
                        continue;
                    }
                } else if (i10 == 0) {
                    return -1;
                } else {
                    if (i11 == 0) {
                        i11 = i10;
                    }
                }
            }
            return 0;
        }
    }

    static {
        j jVar = k.f3528c;
        f3495d = jVar;
        f3496e = Character.toString((char) 8206);
        f3497f = Character.toString((char) 8207);
        f3498g = new a(false, 2, jVar);
        f3499h = new a(true, 2, jVar);
    }

    a(boolean z9, int i10, j jVar) {
        this.f3500a = z9;
        this.f3501b = i10;
        this.f3502c = jVar;
    }

    private static int a(CharSequence charSequence) {
        return new b(charSequence, false).d();
    }

    private static int b(CharSequence charSequence) {
        return new b(charSequence, false).e();
    }

    public static a c() {
        return new C0035a().a();
    }

    static boolean e(Locale locale) {
        return l.a(locale) == 1;
    }

    private String f(CharSequence charSequence, j jVar) {
        boolean isRtl = jVar.isRtl(charSequence, 0, charSequence.length());
        return (this.f3500a || !(isRtl || b(charSequence) == 1)) ? this.f3500a ? (!isRtl || b(charSequence) == -1) ? f3497f : "" : "" : f3496e;
    }

    private String g(CharSequence charSequence, j jVar) {
        boolean isRtl = jVar.isRtl(charSequence, 0, charSequence.length());
        return (this.f3500a || !(isRtl || a(charSequence) == 1)) ? this.f3500a ? (!isRtl || a(charSequence) == -1) ? f3497f : "" : "" : f3496e;
    }

    public boolean d() {
        return (this.f3501b & 2) != 0;
    }

    public CharSequence h(CharSequence charSequence) {
        return i(charSequence, this.f3502c, true);
    }

    public CharSequence i(CharSequence charSequence, j jVar, boolean z9) {
        if (charSequence == null) {
            return null;
        }
        boolean isRtl = jVar.isRtl(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (d() && z9) {
            spannableStringBuilder.append((CharSequence) g(charSequence, isRtl ? k.f3527b : k.f3526a));
        }
        if (isRtl != this.f3500a) {
            spannableStringBuilder.append(isRtl ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z9) {
            spannableStringBuilder.append((CharSequence) f(charSequence, isRtl ? k.f3527b : k.f3526a));
        }
        return spannableStringBuilder;
    }

    public String j(String str) {
        return k(str, this.f3502c, true);
    }

    public String k(String str, j jVar, boolean z9) {
        if (str == null) {
            return null;
        }
        return i(str, jVar, z9).toString();
    }
}
