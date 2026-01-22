package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
/* loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(androidx.versionedparcelable.a aVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f3366a = aVar.p(iconCompat.f3366a, 1);
        iconCompat.f3368c = aVar.j(iconCompat.f3368c, 2);
        iconCompat.f3369d = aVar.r(iconCompat.f3369d, 3);
        iconCompat.f3370e = aVar.p(iconCompat.f3370e, 4);
        iconCompat.f3371f = aVar.p(iconCompat.f3371f, 5);
        iconCompat.f3372g = (ColorStateList) aVar.r(iconCompat.f3372g, 6);
        iconCompat.f3374i = aVar.t(iconCompat.f3374i, 7);
        iconCompat.f3375j = aVar.t(iconCompat.f3375j, 8);
        iconCompat.p();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, androidx.versionedparcelable.a aVar) {
        aVar.x(true, true);
        iconCompat.q(aVar.f());
        int i10 = iconCompat.f3366a;
        if (-1 != i10) {
            aVar.F(i10, 1);
        }
        byte[] bArr = iconCompat.f3368c;
        if (bArr != null) {
            aVar.B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f3369d;
        if (parcelable != null) {
            aVar.H(parcelable, 3);
        }
        int i11 = iconCompat.f3370e;
        if (i11 != 0) {
            aVar.F(i11, 4);
        }
        int i12 = iconCompat.f3371f;
        if (i12 != 0) {
            aVar.F(i12, 5);
        }
        ColorStateList colorStateList = iconCompat.f3372g;
        if (colorStateList != null) {
            aVar.H(colorStateList, 6);
        }
        String str = iconCompat.f3374i;
        if (str != null) {
            aVar.J(str, 7);
        }
        String str2 = iconCompat.f3375j;
        if (str2 != null) {
            aVar.J(str2, 8);
        }
    }
}
