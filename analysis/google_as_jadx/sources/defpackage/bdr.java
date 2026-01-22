package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
/* compiled from: PG */
/* renamed from: bdr  reason: default package */
/* loaded from: classes.dex */
public final class bdr extends bdl {
    private final RectF j;
    private final Paint k;
    private final float[] l;
    private final Path m;
    private final bdo n;
    private bbh o;

    public bdr(azw azwVar, bdo bdoVar) {
        super(azwVar, bdoVar);
        this.j = new RectF();
        bai baiVar = new bai();
        this.k = baiVar;
        this.l = new float[8];
        this.m = new Path();
        this.n = bdoVar;
        baiVar.setAlpha(0);
        baiVar.setStyle(Paint.Style.FILL);
        baiVar.setColor(bdoVar.k);
    }

    @Override // defpackage.bdl, defpackage.bcf
    public final void a(Object obj, bga bgaVar) {
        super.a(obj, bgaVar);
        if (obj == baa.K) {
            this.o = new bby(bgaVar);
        }
    }

    @Override // defpackage.bdl, defpackage.bam
    public final void c(RectF rectF, Matrix matrix, boolean z) {
        super.c(rectF, matrix, z);
        bdo bdoVar = this.n;
        this.j.set(0.0f, 0.0f, bdoVar.i, bdoVar.j);
        this.a.mapRect(this.j);
        rectF.set(this.j);
    }

    @Override // defpackage.bdl
    public final void j(Canvas canvas, Matrix matrix, int i) {
        int intValue;
        int alpha = Color.alpha(this.n.k);
        if (alpha != 0) {
            bbh bbhVar = this.g.e;
            if (bbhVar == null) {
                intValue = 100;
            } else {
                intValue = ((Integer) bbhVar.e()).intValue();
            }
            int i2 = (int) ((i / 255.0f) * (((alpha / 255.0f) * intValue) / 100.0f) * 255.0f);
            this.k.setAlpha(i2);
            bbh bbhVar2 = this.o;
            if (bbhVar2 != null) {
                this.k.setColorFilter((ColorFilter) bbhVar2.e());
            }
            if (i2 > 0) {
                float[] fArr = this.l;
                fArr[0] = 0.0f;
                fArr[1] = 0.0f;
                bdo bdoVar = this.n;
                float f = bdoVar.i;
                fArr[2] = f;
                fArr[3] = 0.0f;
                fArr[4] = f;
                float f2 = bdoVar.j;
                fArr[5] = f2;
                fArr[6] = 0.0f;
                fArr[7] = f2;
                matrix.mapPoints(fArr);
                this.m.reset();
                Path path = this.m;
                float[] fArr2 = this.l;
                path.moveTo(fArr2[0], fArr2[1]);
                Path path2 = this.m;
                float[] fArr3 = this.l;
                path2.lineTo(fArr3[2], fArr3[3]);
                Path path3 = this.m;
                float[] fArr4 = this.l;
                path3.lineTo(fArr4[4], fArr4[5]);
                Path path4 = this.m;
                float[] fArr5 = this.l;
                path4.lineTo(fArr5[6], fArr5[7]);
                Path path5 = this.m;
                float[] fArr6 = this.l;
                path5.lineTo(fArr6[0], fArr6[1]);
                this.m.close();
                canvas.drawPath(this.m, this.k);
            }
        }
    }
}
