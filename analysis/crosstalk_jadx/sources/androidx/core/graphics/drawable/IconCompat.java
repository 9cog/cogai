package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
/* loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: k  reason: collision with root package name */
    static final PorterDuff.Mode f3365k = PorterDuff.Mode.SRC_IN;

    /* renamed from: a  reason: collision with root package name */
    public int f3366a;

    /* renamed from: b  reason: collision with root package name */
    Object f3367b;

    /* renamed from: c  reason: collision with root package name */
    public byte[] f3368c;

    /* renamed from: d  reason: collision with root package name */
    public Parcelable f3369d;

    /* renamed from: e  reason: collision with root package name */
    public int f3370e;

    /* renamed from: f  reason: collision with root package name */
    public int f3371f;

    /* renamed from: g  reason: collision with root package name */
    public ColorStateList f3372g;

    /* renamed from: h  reason: collision with root package name */
    PorterDuff.Mode f3373h;

    /* renamed from: i  reason: collision with root package name */
    public String f3374i;

    /* renamed from: j  reason: collision with root package name */
    public String f3375j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {
        static IconCompat a(Object obj) {
            w0.h.k(obj);
            int d10 = d(obj);
            if (d10 != 2) {
                if (d10 != 4) {
                    if (d10 != 6) {
                        IconCompat iconCompat = new IconCompat(-1);
                        iconCompat.f3367b = obj;
                        return iconCompat;
                    }
                    return IconCompat.c(e(obj));
                }
                return IconCompat.f(e(obj));
            }
            return IconCompat.i(null, c(obj), b(obj));
        }

        static int b(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.a(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getResId", new Class[0]).invoke(obj, new Object[0])).intValue();
            } catch (IllegalAccessException e10) {
                Log.e("IconCompat", "Unable to get icon resource", e10);
                return 0;
            } catch (NoSuchMethodException e11) {
                Log.e("IconCompat", "Unable to get icon resource", e11);
                return 0;
            } catch (InvocationTargetException e12) {
                Log.e("IconCompat", "Unable to get icon resource", e12);
                return 0;
            }
        }

        static String c(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.b(obj);
            }
            try {
                return (String) obj.getClass().getMethod("getResPackage", new Class[0]).invoke(obj, new Object[0]);
            } catch (IllegalAccessException e10) {
                Log.e("IconCompat", "Unable to get icon package", e10);
                return null;
            } catch (NoSuchMethodException e11) {
                Log.e("IconCompat", "Unable to get icon package", e11);
                return null;
            } catch (InvocationTargetException e12) {
                Log.e("IconCompat", "Unable to get icon package", e12);
                return null;
            }
        }

        static int d(Object obj) {
            StringBuilder sb;
            if (Build.VERSION.SDK_INT >= 28) {
                return c.c(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getType", new Class[0]).invoke(obj, new Object[0])).intValue();
            } catch (IllegalAccessException e10) {
                e = e10;
                sb = new StringBuilder();
                sb.append("Unable to get icon type ");
                sb.append(obj);
                Log.e("IconCompat", sb.toString(), e);
                return -1;
            } catch (NoSuchMethodException e11) {
                e = e11;
                sb = new StringBuilder();
                sb.append("Unable to get icon type ");
                sb.append(obj);
                Log.e("IconCompat", sb.toString(), e);
                return -1;
            } catch (InvocationTargetException e12) {
                e = e12;
                sb = new StringBuilder();
                sb.append("Unable to get icon type ");
                sb.append(obj);
                Log.e("IconCompat", sb.toString(), e);
                return -1;
            }
        }

        static Uri e(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.d(obj);
            }
            try {
                return (Uri) obj.getClass().getMethod("getUri", new Class[0]).invoke(obj, new Object[0]);
            } catch (IllegalAccessException e10) {
                Log.e("IconCompat", "Unable to get icon uri", e10);
                return null;
            } catch (NoSuchMethodException e11) {
                Log.e("IconCompat", "Unable to get icon uri", e11);
                return null;
            } catch (InvocationTargetException e12) {
                Log.e("IconCompat", "Unable to get icon uri", e12);
                return null;
            }
        }

        static Drawable f(Icon icon, Context context) {
            return icon.loadDrawable(context);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
            if (r0 >= 26) goto L23;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        static Icon g(IconCompat iconCompat, Context context) {
            Bitmap bitmap;
            Icon createWithResource;
            Bitmap bitmap2;
            switch (iconCompat.f3366a) {
                case androidx.swiperefreshlayout.widget.c.DEFAULT_SLINGSHOT_DISTANCE /* -1 */:
                    return (Icon) iconCompat.f3367b;
                case 0:
                default:
                    throw new IllegalArgumentException("Unknown type");
                case 1:
                    bitmap = (Bitmap) iconCompat.f3367b;
                    createWithResource = Icon.createWithBitmap(bitmap);
                    break;
                case 2:
                    createWithResource = Icon.createWithResource(iconCompat.l(), iconCompat.f3370e);
                    break;
                case 3:
                    createWithResource = Icon.createWithData((byte[]) iconCompat.f3367b, iconCompat.f3370e, iconCompat.f3371f);
                    break;
                case 4:
                    createWithResource = Icon.createWithContentUri((String) iconCompat.f3367b);
                    break;
                case 5:
                    if (Build.VERSION.SDK_INT < 26) {
                        bitmap2 = (Bitmap) iconCompat.f3367b;
                        bitmap = IconCompat.b(bitmap2, false);
                        createWithResource = Icon.createWithBitmap(bitmap);
                        break;
                    } else {
                        bitmap2 = (Bitmap) iconCompat.f3367b;
                        createWithResource = b.b(bitmap2);
                        break;
                    }
                case 6:
                    int i10 = Build.VERSION.SDK_INT;
                    if (i10 >= 30) {
                        createWithResource = d.a(iconCompat.n());
                        break;
                    } else if (context == null) {
                        throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat.n());
                    } else {
                        InputStream o10 = iconCompat.o(context);
                        if (o10 == null) {
                            throw new IllegalStateException("Cannot load adaptive icon from uri: " + iconCompat.n());
                        }
                        bitmap2 = BitmapFactory.decodeStream(o10);
                        break;
                    }
            }
            ColorStateList colorStateList = iconCompat.f3372g;
            if (colorStateList != null) {
                createWithResource.setTintList(colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.f3373h;
            if (mode != IconCompat.f3365k) {
                createWithResource.setTintMode(mode);
            }
            return createWithResource;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b {
        static Drawable a(Drawable drawable, Drawable drawable2) {
            return new AdaptiveIconDrawable(drawable, drawable2);
        }

        static Icon b(Bitmap bitmap) {
            Icon createWithAdaptiveBitmap;
            createWithAdaptiveBitmap = Icon.createWithAdaptiveBitmap(bitmap);
            return createWithAdaptiveBitmap;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c {
        static int a(Object obj) {
            int resId;
            resId = ((Icon) obj).getResId();
            return resId;
        }

        static String b(Object obj) {
            String resPackage;
            resPackage = ((Icon) obj).getResPackage();
            return resPackage;
        }

        static int c(Object obj) {
            int type;
            type = ((Icon) obj).getType();
            return type;
        }

        static Uri d(Object obj) {
            Uri uri;
            uri = ((Icon) obj).getUri();
            return uri;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class d {
        static Icon a(Uri uri) {
            Icon createWithAdaptiveBitmapContentUri;
            createWithAdaptiveBitmapContentUri = Icon.createWithAdaptiveBitmapContentUri(uri);
            return createWithAdaptiveBitmapContentUri;
        }
    }

    public IconCompat() {
        this.f3366a = -1;
        this.f3368c = null;
        this.f3369d = null;
        this.f3370e = 0;
        this.f3371f = 0;
        this.f3372g = null;
        this.f3373h = f3365k;
        this.f3374i = null;
    }

    IconCompat(int i10) {
        this.f3368c = null;
        this.f3369d = null;
        this.f3370e = 0;
        this.f3371f = 0;
        this.f3372g = null;
        this.f3373h = f3365k;
        this.f3374i = null;
        this.f3366a = i10;
    }

    public static IconCompat a(Icon icon) {
        return a.a(icon);
    }

    static Bitmap b(Bitmap bitmap, boolean z9) {
        int min = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap createBitmap = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(3);
        float f10 = min;
        float f11 = 0.5f * f10;
        float f12 = 0.9166667f * f11;
        if (z9) {
            float f13 = 0.010416667f * f10;
            paint.setColor(0);
            paint.setShadowLayer(f13, 0.0f, f10 * 0.020833334f, 1023410176);
            canvas.drawCircle(f11, f11, f12, paint);
            paint.setShadowLayer(f13, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f11, f11, f12, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - min)) / 2.0f, (-(bitmap.getHeight() - min)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f11, f11, f12, paint);
        canvas.setBitmap(null);
        return createBitmap;
    }

    public static IconCompat c(Uri uri) {
        w0.c.c(uri);
        return d(uri.toString());
    }

    public static IconCompat d(String str) {
        w0.c.c(str);
        IconCompat iconCompat = new IconCompat(6);
        iconCompat.f3367b = str;
        return iconCompat;
    }

    public static IconCompat e(Bitmap bitmap) {
        w0.c.c(bitmap);
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.f3367b = bitmap;
        return iconCompat;
    }

    public static IconCompat f(Uri uri) {
        w0.c.c(uri);
        return g(uri.toString());
    }

    public static IconCompat g(String str) {
        w0.c.c(str);
        IconCompat iconCompat = new IconCompat(4);
        iconCompat.f3367b = str;
        return iconCompat;
    }

    public static IconCompat h(Context context, int i10) {
        w0.c.c(context);
        return i(context.getResources(), context.getPackageName(), i10);
    }

    public static IconCompat i(Resources resources, String str, int i10) {
        w0.c.c(str);
        if (i10 != 0) {
            IconCompat iconCompat = new IconCompat(2);
            iconCompat.f3370e = i10;
            if (resources != null) {
                try {
                    iconCompat.f3367b = resources.getResourceName(i10);
                } catch (Resources.NotFoundException unused) {
                    throw new IllegalArgumentException("Icon resource cannot be found");
                }
            } else {
                iconCompat.f3367b = str;
            }
            iconCompat.f3375j = str;
            return iconCompat;
        }
        throw new IllegalArgumentException("Drawable resource ID must not be 0");
    }

    private static String u(int i10) {
        switch (i10) {
            case 1:
                return "BITMAP";
            case 2:
                return "RESOURCE";
            case 3:
                return "DATA";
            case 4:
                return "URI";
            case 5:
                return "BITMAP_MASKABLE";
            case 6:
                return "URI_MASKABLE";
            default:
                return "UNKNOWN";
        }
    }

    public Bitmap j() {
        int i10 = this.f3366a;
        if (i10 == -1 && Build.VERSION.SDK_INT >= 23) {
            Object obj = this.f3367b;
            if (obj instanceof Bitmap) {
                return (Bitmap) obj;
            }
            return null;
        } else if (i10 == 1) {
            return (Bitmap) this.f3367b;
        } else {
            if (i10 == 5) {
                return b((Bitmap) this.f3367b, true);
            }
            throw new IllegalStateException("called getBitmap() on " + this);
        }
    }

    public int k() {
        int i10 = this.f3366a;
        if (i10 != -1 || Build.VERSION.SDK_INT < 23) {
            if (i10 == 2) {
                return this.f3370e;
            }
            throw new IllegalStateException("called getResId() on " + this);
        }
        return a.b(this.f3367b);
    }

    public String l() {
        int i10 = this.f3366a;
        if (i10 != -1 || Build.VERSION.SDK_INT < 23) {
            if (i10 == 2) {
                String str = this.f3375j;
                return (str == null || TextUtils.isEmpty(str)) ? ((String) this.f3367b).split(":", -1)[0] : this.f3375j;
            }
            throw new IllegalStateException("called getResPackage() on " + this);
        }
        return a.c(this.f3367b);
    }

    public int m() {
        int i10 = this.f3366a;
        return (i10 != -1 || Build.VERSION.SDK_INT < 23) ? i10 : a.d(this.f3367b);
    }

    public Uri n() {
        int i10 = this.f3366a;
        if (i10 != -1 || Build.VERSION.SDK_INT < 23) {
            if (i10 == 4 || i10 == 6) {
                return Uri.parse((String) this.f3367b);
            }
            throw new IllegalStateException("called getUri() on " + this);
        }
        return a.e(this.f3367b);
    }

    public InputStream o(Context context) {
        StringBuilder sb;
        String str;
        Uri n10 = n();
        String scheme = n10.getScheme();
        if ("content".equals(scheme) || "file".equals(scheme)) {
            try {
                return context.getContentResolver().openInputStream(n10);
            } catch (Exception e10) {
                e = e10;
                sb = new StringBuilder();
                str = "Unable to load image from URI: ";
            }
        } else {
            try {
                return new FileInputStream(new File((String) this.f3367b));
            } catch (FileNotFoundException e11) {
                e = e11;
                sb = new StringBuilder();
                str = "Unable to load image from path: ";
            }
        }
        sb.append(str);
        sb.append(n10);
        Log.w("IconCompat", sb.toString(), e);
        return null;
    }

    public void p() {
        Parcelable parcelable;
        this.f3373h = PorterDuff.Mode.valueOf(this.f3374i);
        switch (this.f3366a) {
            case androidx.swiperefreshlayout.widget.c.DEFAULT_SLINGSHOT_DISTANCE /* -1 */:
                parcelable = this.f3369d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                break;
            case 0:
            default:
                return;
            case 1:
            case 5:
                parcelable = this.f3369d;
                if (parcelable == null) {
                    byte[] bArr = this.f3368c;
                    this.f3367b = bArr;
                    this.f3366a = 3;
                    this.f3370e = 0;
                    this.f3371f = bArr.length;
                    return;
                }
                break;
            case 2:
            case 4:
            case 6:
                String str = new String(this.f3368c, Charset.forName("UTF-16"));
                this.f3367b = str;
                if (this.f3366a == 2 && this.f3375j == null) {
                    this.f3375j = str.split(":", -1)[0];
                    return;
                }
                return;
            case 3:
                this.f3367b = this.f3368c;
                return;
        }
        this.f3367b = parcelable;
    }

    public void q(boolean z9) {
        this.f3374i = this.f3373h.name();
        switch (this.f3366a) {
            case androidx.swiperefreshlayout.widget.c.DEFAULT_SLINGSHOT_DISTANCE /* -1 */:
                if (z9) {
                    throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
                }
                break;
            case 0:
            default:
                return;
            case 1:
            case 5:
                if (z9) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    ((Bitmap) this.f3367b).compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                    this.f3368c = byteArrayOutputStream.toByteArray();
                    return;
                }
                break;
            case 2:
                this.f3368c = ((String) this.f3367b).getBytes(Charset.forName("UTF-16"));
                return;
            case 3:
                this.f3368c = (byte[]) this.f3367b;
                return;
            case 4:
            case 6:
                this.f3368c = this.f3367b.toString().getBytes(Charset.forName("UTF-16"));
                return;
        }
        this.f3369d = (Parcelable) this.f3367b;
    }

    public Bundle r() {
        Parcelable parcelable;
        Bundle bundle = new Bundle();
        switch (this.f3366a) {
            case androidx.swiperefreshlayout.widget.c.DEFAULT_SLINGSHOT_DISTANCE /* -1 */:
                parcelable = (Parcelable) this.f3367b;
                bundle.putParcelable("obj", parcelable);
                break;
            case 0:
            default:
                throw new IllegalArgumentException("Invalid icon");
            case 1:
            case 5:
                parcelable = (Bitmap) this.f3367b;
                bundle.putParcelable("obj", parcelable);
                break;
            case 2:
            case 4:
            case 6:
                bundle.putString("obj", (String) this.f3367b);
                break;
            case 3:
                bundle.putByteArray("obj", (byte[]) this.f3367b);
                break;
        }
        bundle.putInt("type", this.f3366a);
        bundle.putInt("int1", this.f3370e);
        bundle.putInt("int2", this.f3371f);
        bundle.putString("string1", this.f3375j);
        ColorStateList colorStateList = this.f3372g;
        if (colorStateList != null) {
            bundle.putParcelable("tint_list", colorStateList);
        }
        PorterDuff.Mode mode = this.f3373h;
        if (mode != f3365k) {
            bundle.putString("tint_mode", mode.name());
        }
        return bundle;
    }

    @Deprecated
    public Icon s() {
        return t(null);
    }

    public Icon t(Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            return a.g(this, context);
        }
        throw new UnsupportedOperationException("This method is only supported on API level 23+");
    }

    public String toString() {
        int height;
        if (this.f3366a == -1) {
            return String.valueOf(this.f3367b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        sb.append(u(this.f3366a));
        switch (this.f3366a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f3367b).getWidth());
                sb.append("x");
                height = ((Bitmap) this.f3367b).getHeight();
                sb.append(height);
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f3375j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(k())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f3370e);
                if (this.f3371f != 0) {
                    sb.append(" off=");
                    height = this.f3371f;
                    sb.append(height);
                    break;
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f3367b);
                break;
        }
        if (this.f3372g != null) {
            sb.append(" tint=");
            sb.append(this.f3372g);
        }
        if (this.f3373h != f3365k) {
            sb.append(" mode=");
            sb.append(this.f3373h);
        }
        sb.append(")");
        return sb.toString();
    }
}
