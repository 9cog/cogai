package androidx.biometric;

import java.util.Arrays;
/* loaded from: classes.dex */
class d {

    /* renamed from: a  reason: collision with root package name */
    private final int f1459a;

    /* renamed from: b  reason: collision with root package name */
    private final CharSequence f1460b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(int i10, CharSequence charSequence) {
        this.f1459a = i10;
        this.f1460b = charSequence;
    }

    private static String a(CharSequence charSequence) {
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    private boolean d(CharSequence charSequence) {
        String a10 = a(this.f1460b);
        String a11 = a(charSequence);
        return (a10 == null && a11 == null) || (a10 != null && a10.equals(a11));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.f1459a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence c() {
        return this.f1460b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            return this.f1459a == dVar.f1459a && d(dVar.f1460b);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f1459a), a(this.f1460b)});
    }
}
