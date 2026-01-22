package k9;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;
import java.util.regex.Pattern;
/* loaded from: classes.dex */
public class b extends m {

    /* renamed from: b  reason: collision with root package name */
    protected static b f11427b;

    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f11428a;

        static {
            int[] iArr = new int[me.carda.awesome_notifications.core.enumerators.g.values().length];
            f11428a = iArr;
            try {
                iArr[me.carda.awesome_notifications.core.enumerators.g.Resource.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11428a[me.carda.awesome_notifications.core.enumerators.g.File.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11428a[me.carda.awesome_notifications.core.enumerators.g.Asset.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11428a[me.carda.awesome_notifications.core.enumerators.g.Network.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11428a[me.carda.awesome_notifications.core.enumerators.g.Unknown.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public b() {
        this.f11436a = o.c();
    }

    private Bitmap f(String str) {
        String a10 = a(str);
        try {
            return BitmapFactory.decodeFile(new File(a10).getAbsolutePath());
        } catch (Exception e10) {
            b9.b e11 = b9.b.e();
            e11.b("BitmapUtils", "INVALID_ARGUMENTS", "The image file '" + a10 + "' is invalid", e10);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.lang.Throwable, java.io.IOException] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Throwable, java.io.IOException] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Throwable, java.io.IOException] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    private Bitmap i(String str) {
        BufferedInputStream bufferedInputStream;
        BufferedInputStream bufferedInputStream2;
        String e10 = a(str);
        Bitmap bitmap = null;
        try {
            try {
                try {
                    URLConnection openConnection = new URL(e10).openConnection();
                    openConnection.setConnectTimeout(5000);
                    openConnection.setReadTimeout(5000);
                    openConnection.connect();
                    e10 = openConnection.getInputStream();
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e11) {
                e = e11;
                e10 = 0;
                bufferedInputStream2 = null;
            } catch (Throwable th2) {
                bufferedInputStream = null;
                th = th2;
                e10 = 0;
            }
            try {
                bufferedInputStream2 = new BufferedInputStream(e10, 8192);
                try {
                    bitmap = BitmapFactory.decodeStream(bufferedInputStream2);
                    try {
                        bufferedInputStream2.close();
                        bufferedInputStream = bufferedInputStream2;
                    } catch (IOException e12) {
                        e12.printStackTrace();
                        bufferedInputStream = e12;
                    }
                } catch (Exception e13) {
                    e = e13;
                    e.printStackTrace();
                    bufferedInputStream = bufferedInputStream2;
                    if (bufferedInputStream2 != null) {
                        try {
                            bufferedInputStream2.close();
                            bufferedInputStream = bufferedInputStream2;
                        } catch (IOException e14) {
                            e14.printStackTrace();
                            bufferedInputStream = e14;
                        }
                    }
                    if (e10 != 0) {
                        e10.close();
                        bufferedInputStream = bufferedInputStream;
                        e10 = e10;
                    }
                    return bitmap;
                }
            } catch (Exception e15) {
                e = e15;
                bufferedInputStream2 = null;
            } catch (Throwable th3) {
                bufferedInputStream = null;
                th = th3;
                if (bufferedInputStream != null) {
                    try {
                        bufferedInputStream.close();
                    } catch (IOException e16) {
                        e16.printStackTrace();
                    }
                }
                if (e10 != 0) {
                    try {
                        e10.close();
                    } catch (IOException e17) {
                        e17.printStackTrace();
                    }
                }
                throw th;
            }
            if (e10 != 0) {
                e10.close();
                bufferedInputStream = bufferedInputStream;
                e10 = e10;
            }
        } catch (IOException e18) {
            e10 = e18;
            e10.printStackTrace();
        }
        return bitmap;
    }

    public static b k() {
        if (f11427b == null) {
            f11427b = new b();
        }
        return f11427b;
    }

    private Boolean m(Context context, String str) {
        return Boolean.valueOf(j(context, str) > 0);
    }

    @Override // k9.m
    public String a(String str) {
        if (str != null) {
            Pattern compile = Pattern.compile("^https?:\\/\\/", 2);
            Pattern compile2 = Pattern.compile("^(asset:\\/\\/)(.*)", 2);
            Pattern compile3 = Pattern.compile("^(file:\\/\\/)(.*)", 2);
            Pattern compile4 = Pattern.compile("^(resource:\\/\\/)(.*)", 2);
            if (compile.matcher(str).find()) {
                return str;
            }
            if (compile2.matcher(str).find()) {
                return compile2.matcher(str).replaceAll("$2");
            }
            if (compile3.matcher(str).find()) {
                return compile3.matcher(str).replaceAll("/$2");
            }
            if (compile4.matcher(str).find()) {
                return compile4.matcher(str).replaceAll("$2");
            }
            return null;
        }
        return null;
    }

    public Bitmap e(Context context, String str) {
        return null;
    }

    public Bitmap g(Context context, String str) {
        int j10 = j(context, str);
        if (j10 <= 0) {
            return null;
        }
        return BitmapFactory.decodeResource(context.getResources(), j10);
    }

    public Bitmap h(Context context, String str, boolean z9) {
        int i10 = a.f11428a[b(str).ordinal()];
        Bitmap i11 = i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? null : i(a(str)) : e(context, str) : f(str) : g(context, str);
        return (i11 == null || !z9) ? i11 : n(i11);
    }

    public int j(Context context, String str) {
        String[] split = a(str).split("\\/");
        try {
            String str2 = split[0];
            String str3 = split[1];
            int identifier = context.getResources().getIdentifier(String.format("res_%1s", str3), str2, t8.a.K(context));
            return identifier == 0 ? context.getResources().getIdentifier(str3, str2, t8.a.K(context)) : identifier;
        } catch (Exception unused) {
            return 0;
        }
    }

    public Boolean l(Context context, String str) {
        if (this.f11436a.e(str).booleanValue()) {
            return Boolean.FALSE;
        }
        if (!d("^((http|https):\\/\\/)(www\\.)?[a-zA-Z0-9@:%.\\-_\\\\+~#?&\\/\\/=]{2,2048}\\.[a-z]{2,6}\\b([-a-zA-Z0-9@:%.\\-_\\\\+~#?&\\/=]*)$", str, Boolean.FALSE).booleanValue() && !c("^file?:\\/\\/", str).booleanValue()) {
            return c("^resource?:\\/\\/", str).booleanValue() ? m(context, str) : c("^asset?:\\/\\/", str);
        }
        return Boolean.TRUE;
    }

    public Bitmap n(Bitmap bitmap) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return bitmap;
        }
        float f10 = width / 2.0f;
        canvas.drawCircle(f10, height / 2.0f, f10, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return createBitmap;
    }
}
