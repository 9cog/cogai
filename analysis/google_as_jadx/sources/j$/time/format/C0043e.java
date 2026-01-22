package j$.time.format;

import java.util.ArrayList;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: j$.time.format.e  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0043e implements InterfaceC0044f {
    private final InterfaceC0044f[] a;
    private final boolean b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0043e(ArrayList arrayList, boolean z) {
        this((InterfaceC0044f[]) arrayList.toArray(new InterfaceC0044f[arrayList.size()]), z);
    }

    public final C0043e a() {
        if (!this.b) {
            return this;
        }
        return new C0043e(this.a, false);
    }

    @Override // j$.time.format.InterfaceC0044f
    public final boolean o(z zVar, StringBuilder sb) {
        int length = sb.length();
        boolean z = this.b;
        if (z) {
            zVar.g();
        }
        try {
            for (InterfaceC0044f interfaceC0044f : this.a) {
                if (!interfaceC0044f.o(zVar, sb)) {
                    sb.setLength(length);
                    return true;
                }
            }
            if (z) {
                zVar.a();
            }
            return true;
        } finally {
            if (z) {
                zVar.a();
            }
        }
    }

    @Override // j$.time.format.InterfaceC0044f
    public final int r(w wVar, CharSequence charSequence, int i) {
        boolean z = this.b;
        InterfaceC0044f[] interfaceC0044fArr = this.a;
        if (z) {
            wVar.r();
            int i2 = i;
            for (InterfaceC0044f interfaceC0044f : interfaceC0044fArr) {
                i2 = interfaceC0044f.r(wVar, charSequence, i2);
                if (i2 < 0) {
                    wVar.f(false);
                    return i;
                }
            }
            wVar.f(true);
            return i2;
        }
        for (InterfaceC0044f interfaceC0044f2 : interfaceC0044fArr) {
            i = interfaceC0044f2.r(wVar, charSequence, i);
            if (i < 0) {
                break;
            }
        }
        return i;
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder();
        InterfaceC0044f[] interfaceC0044fArr = this.a;
        if (interfaceC0044fArr != null) {
            boolean z = this.b;
            if (z) {
                str = "[";
            } else {
                str = "(";
            }
            sb.append(str);
            for (InterfaceC0044f interfaceC0044f : interfaceC0044fArr) {
                sb.append(interfaceC0044f);
            }
            if (z) {
                str2 = "]";
            } else {
                str2 = ")";
            }
            sb.append(str2);
        }
        return sb.toString();
    }

    C0043e(InterfaceC0044f[] interfaceC0044fArr, boolean z) {
        this.a = interfaceC0044fArr;
        this.b = z;
    }
}
