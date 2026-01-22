package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {
    static final PorterDuff.Mode a = PorterDuff.Mode.SRC_IN;
    public int b;
    public Object c;
    public byte[] d;
    public Parcelable e;
    public int f;
    public int g;
    public ColorStateList h;
    PorterDuff.Mode i;
    public String j;
    public String k;

    public IconCompat() {
        this.b = -1;
        this.d = null;
        this.e = null;
        this.f = 0;
        this.g = 0;
        this.h = null;
        this.i = a;
        this.j = null;
    }

    public static IconCompat c(Uri uri) {
        wl.t(uri);
        String uri2 = uri.toString();
        wl.t(uri2);
        IconCompat iconCompat = new IconCompat(6);
        iconCompat.c = uri2;
        return iconCompat;
    }

    public static IconCompat d(Uri uri) {
        wl.t(uri);
        String uri2 = uri.toString();
        wl.t(uri2);
        IconCompat iconCompat = new IconCompat(4);
        iconCompat.c = uri2;
        return iconCompat;
    }

    public static IconCompat e(Context context, int i) {
        wl.t(context);
        return f(context.getResources(), context.getPackageName(), i);
    }

    public static IconCompat f(Resources resources, String str, int i) {
        wl.t(str);
        if (i != 0) {
            IconCompat iconCompat = new IconCompat(2);
            iconCompat.f = i;
            if (resources != null) {
                try {
                    iconCompat.c = resources.getResourceName(i);
                } catch (Resources.NotFoundException unused) {
                    throw new IllegalArgumentException("Icon resource cannot be found");
                }
            } else {
                iconCompat.c = str;
            }
            iconCompat.k = str;
            return iconCompat;
        }
        throw new IllegalArgumentException("Drawable resource ID must not be 0");
    }

    public static IconCompat g(byte[] bArr) {
        IconCompat iconCompat = new IconCompat(3);
        iconCompat.c = bArr;
        iconCompat.f = 0;
        iconCompat.g = 0;
        return iconCompat;
    }

    public final int a() {
        int i = this.b;
        if (i != -1) {
            if (i == 2) {
                return this.f;
            }
            toString();
            throw new IllegalStateException("called getResId() on ".concat(toString()));
        }
        return ta.E(this.c);
    }

    @Deprecated
    public final Icon b() {
        Icon createWithBitmap;
        String str;
        Uri parse;
        int i = this.b;
        switch (i) {
            case -1:
                return (Icon) this.c;
            case 0:
            default:
                throw new IllegalArgumentException("Unknown type");
            case 1:
                createWithBitmap = Icon.createWithBitmap((Bitmap) this.c);
                break;
            case 2:
                if (i == -1) {
                    str = ta.H(this.c);
                } else if (i == 2) {
                    String str2 = this.k;
                    if (str2 != null && !TextUtils.isEmpty(str2)) {
                        str = this.k;
                    } else {
                        str = ((String) this.c).split(":", -1)[0];
                    }
                } else {
                    toString();
                    throw new IllegalStateException("called getResPackage() on ".concat(toString()));
                }
                createWithBitmap = Icon.createWithResource(str, this.f);
                break;
            case 3:
                createWithBitmap = Icon.createWithData((byte[]) this.c, this.f, this.g);
                break;
            case 4:
                createWithBitmap = Icon.createWithContentUri((String) this.c);
                break;
            case Barcode.PRODUCT /* 5 */:
                createWithBitmap = Icon.createWithAdaptiveBitmap((Bitmap) this.c);
                break;
            case Barcode.SMS /* 6 */:
                if (i == -1) {
                    parse = ta.G(this.c);
                } else if (i != 4 && i != 6) {
                    toString();
                    throw new IllegalStateException("called getUri() on ".concat(toString()));
                } else {
                    parse = Uri.parse((String) this.c);
                }
                createWithBitmap = Icon.createWithAdaptiveBitmapContentUri(parse);
                break;
        }
        ColorStateList colorStateList = this.h;
        if (colorStateList != null) {
            createWithBitmap.setTintList(colorStateList);
        }
        PorterDuff.Mode mode = this.i;
        if (mode != a) {
            createWithBitmap.setTintMode(mode);
            return createWithBitmap;
        }
        return createWithBitmap;
    }

    public final String toString() {
        String str;
        if (this.b == -1) {
            return String.valueOf(this.c);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.b) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case Barcode.PRODUCT /* 5 */:
                str = "BITMAP_MASKABLE";
                break;
            case Barcode.SMS /* 6 */:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.b) {
            case 1:
            case Barcode.PRODUCT /* 5 */:
                sb.append(" size=");
                sb.append(((Bitmap) this.c).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.c).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.k);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(a())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f);
                if (this.g != 0) {
                    sb.append(" off=");
                    sb.append(this.g);
                    break;
                }
                break;
            case 4:
            case Barcode.SMS /* 6 */:
                sb.append(" uri=");
                sb.append(this.c);
                break;
        }
        if (this.h != null) {
            sb.append(" tint=");
            sb.append(this.h);
        }
        if (this.i != a) {
            sb.append(" mode=");
            sb.append(this.i);
        }
        sb.append(")");
        return sb.toString();
    }

    public IconCompat(int i) {
        this.d = null;
        this.e = null;
        this.f = 0;
        this.g = 0;
        this.h = null;
        this.i = a;
        this.j = null;
        this.b = i;
    }
}
