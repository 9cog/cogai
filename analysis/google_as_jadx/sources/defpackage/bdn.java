package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import java.io.IOException;
/* compiled from: PG */
/* renamed from: bdn  reason: default package */
/* loaded from: classes.dex */
public final class bdn extends bdl {
    private final Paint j;
    private final Rect k;
    private final Rect l;
    private bbh m;
    private bbh n;
    private final erc o;

    public bdn(azw azwVar, bdo bdoVar) {
        super(azwVar, bdoVar);
        erc ercVar;
        this.j = new bai(3);
        this.k = new Rect();
        this.l = new Rect();
        String str = bdoVar.f;
        azj azjVar = azwVar.a;
        if (azjVar == null) {
            ercVar = null;
        } else {
            ercVar = (erc) azjVar.b.get(str);
        }
        this.o = ercVar;
    }

    @Override // defpackage.bdl, defpackage.bcf
    public final void a(Object obj, bga bgaVar) {
        super.a(obj, bgaVar);
        if (obj == baa.K) {
            this.m = new bby(bgaVar);
        } else if (obj == baa.N) {
            this.n = new bby(bgaVar);
        }
    }

    @Override // defpackage.bdl, defpackage.bam
    public final void c(RectF rectF, Matrix matrix, boolean z) {
        super.c(rectF, matrix, z);
        erc ercVar = this.o;
        if (ercVar != null) {
            float a = bfx.a();
            rectF.set(0.0f, 0.0f, ercVar.b * a, ercVar.c * a);
            this.a.mapRect(rectF);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0107  */
    @Override // defpackage.bdl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(Canvas canvas, Matrix matrix, int i) {
        Object obj;
        Bitmap c;
        Context context;
        bbh bbhVar = this.n;
        if (bbhVar == null || (obj = (Bitmap) bbhVar.e()) == null) {
            bdo bdoVar = this.c;
            azw azwVar = this.b;
            bbz bbzVar = azwVar.f;
            if (bbzVar != null) {
                Drawable.Callback callback = azwVar.getCallback();
                if (callback == null || !(callback instanceof View)) {
                    context = null;
                } else {
                    context = ((View) callback).getContext();
                }
                if ((context != null || bbzVar.a != null) && !bbzVar.a.equals(context)) {
                    azwVar.f = null;
                }
            }
            if (azwVar.f == null) {
                azwVar.f = new bbz(azwVar.getCallback(), azwVar.g, azwVar.a.b);
            }
            bbz bbzVar2 = azwVar.f;
            if (bbzVar2 != null) {
                String str = bdoVar.f;
                erc ercVar = (erc) bbzVar2.c.get(str);
                if (ercVar != null) {
                    Object obj2 = ercVar.e;
                    if (obj2 != null) {
                        obj = obj2;
                    } else {
                        Context context2 = bbzVar2.a;
                        if (context2 != null) {
                            String str2 = ercVar.a;
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inScaled = true;
                            options.inDensity = 160;
                            if (str2.startsWith("data:") && str2.indexOf("base64,") > 0) {
                                try {
                                    byte[] decode = Base64.decode(str2.substring(str2.indexOf(44) + 1), 0);
                                    c = BitmapFactory.decodeByteArray(decode, 0, decode.length, options);
                                    bbzVar2.a(str, c);
                                } catch (IllegalArgumentException e) {
                                    bfq.b("data URL did not have correct base64 format.", e);
                                }
                            } else {
                                try {
                                    if (!TextUtils.isEmpty(bbzVar2.b)) {
                                        try {
                                            Bitmap decodeStream = BitmapFactory.decodeStream(context2.getAssets().open(bbzVar2.b + str2), null, options);
                                            if (decodeStream == null) {
                                                bfq.a(a.am(str, "Decoded image `", "` is null."));
                                            } else {
                                                c = bfx.c(decodeStream, ercVar.b, ercVar.c);
                                                bbzVar2.a(str, c);
                                            }
                                        } catch (IllegalArgumentException e2) {
                                            bfq.b(a.am(str, "Unable to decode image `", "`."), e2);
                                        }
                                    } else {
                                        throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
                                    }
                                } catch (IOException e3) {
                                    bfq.b("Unable to open asset.", e3);
                                }
                            }
                            obj = c;
                        }
                    }
                    if (obj == null) {
                        erc ercVar2 = this.o;
                        if (ercVar2 != null) {
                            obj = ercVar2.e;
                        } else {
                            obj = null;
                        }
                    }
                }
            }
            obj = null;
            if (obj == null) {
            }
        }
        if (obj != null) {
            Bitmap bitmap = (Bitmap) obj;
            if (!bitmap.isRecycled() && this.o != null) {
                Paint paint = this.j;
                float a = bfx.a();
                paint.setAlpha(i);
                bbh bbhVar2 = this.m;
                if (bbhVar2 != null) {
                    this.j.setColorFilter((ColorFilter) bbhVar2.e());
                }
                canvas.save();
                canvas.concat(matrix);
                this.k.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                this.l.set(0, 0, (int) (bitmap.getWidth() * a), (int) (bitmap.getHeight() * a));
                canvas.drawBitmap(bitmap, this.k, this.l, this.j);
                canvas.restore();
            }
        }
    }
}
