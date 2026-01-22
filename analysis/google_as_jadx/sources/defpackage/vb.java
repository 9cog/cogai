package defpackage;

import java.util.Comparator;
/* compiled from: PG */
/* renamed from: vb  reason: default package */
/* loaded from: classes.dex */
final class vb {
    public static final pz a = new pz(2);
    public static final Comparator b = new Comparator() { // from class: uz
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            byte[] bArr = (byte[]) obj;
            byte[] bArr2 = (byte[]) obj2;
            pz pzVar = vb.a;
            int length = bArr.length;
            int length2 = bArr2.length;
            if (length != length2) {
                return length - length2;
            }
            for (int i = 0; i < bArr.length; i++) {
                byte b2 = bArr[i];
                byte b3 = bArr2[i];
                if (b2 != b3) {
                    return b2 - b3;
                }
            }
            return 0;
        }
    };
}
