package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.List;
/* compiled from: PG */
/* renamed from: nkd  reason: default package */
/* loaded from: classes.dex */
final class nkd implements nix {
    @Override // defpackage.nix
    public final /* synthetic */ Object a(byte[] bArr) {
        int i;
        int i2;
        byte b;
        List list = nkf.a;
        int length = bArr.length;
        char c = 0;
        if (length == 1) {
            if (bArr[0] == 48) {
                return nkf.b;
            }
            length = 1;
        }
        if (length != 1) {
            if (length == 2 && (b = bArr[0]) >= 48 && b <= 57) {
                i = (b - 48) * 10;
                c = 1;
            }
            return nkf.d.f("Unknown code ".concat(new String(bArr, StandardCharsets.US_ASCII)));
        }
        i = 0;
        byte b2 = bArr[c];
        if (b2 >= 48 && b2 <= 57 && (i2 = i + (b2 - 48)) < nkf.a.size()) {
            return (nkf) nkf.a.get(i2);
        }
        return nkf.d.f("Unknown code ".concat(new String(bArr, StandardCharsets.US_ASCII)));
    }

    @Override // defpackage.nix
    public final /* bridge */ /* synthetic */ byte[] b(Object obj) {
        return ((nkf) obj).n.s;
    }
}
