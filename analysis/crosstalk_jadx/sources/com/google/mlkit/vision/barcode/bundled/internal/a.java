package com.google.mlkit.vision.barcode.bundled.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import android.media.Image;
import b3.r;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.a0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.c0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.e0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.e1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.f2;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.g1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.l1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.m0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.p;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.q;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.s;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.t;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.u;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.v;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.w;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.w0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.x;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.y;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.z;
import com.google.android.libraries.barhopper.BarhopperV3;
import com.google.android.libraries.barhopper.RecognitionOptions;
import g6.d0;
import g6.e;
import g6.f0;
import g6.h0;
import g6.j0;
import g6.o0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import k3.b;
import x4.c;
import x4.d;
import x4.f;
import x4.g;
import x4.i;
import x4.j;
import x4.l;
import x4.n;
import x4.o;
/* loaded from: classes.dex */
final class a extends m0 {

    /* renamed from: i  reason: collision with root package name */
    private static final int[] f8164i = {5, 7, 7, 7, 5, 5};

    /* renamed from: j  reason: collision with root package name */
    private static final double[][] f8165j = {new double[]{0.075d, 1.0d}, new double[]{0.1d, 1.0d}, new double[]{0.125d, 1.0d}, new double[]{0.2d, 2.0d}, new double[]{0.2d, 0.5d}, new double[]{0.15d, 1.0d}, new double[]{0.2d, 1.0d}, new double[]{0.25d, 1.0d}, new double[]{0.35d, 2.0d}, new double[]{0.35d, 0.5d}, new double[]{0.35d, 3.0d}, new double[]{0.35d, 0.3333d}, new double[]{0.3d, 1.0d}, new double[]{0.4d, 1.0d}, new double[]{0.5d, 1.0d}, new double[]{0.5d, 2.0d}, new double[]{0.5d, 0.5d}, new double[]{0.5d, 3.0d}, new double[]{0.5d, 0.3333d}, new double[]{0.6d, 1.0d}, new double[]{0.8d, 1.0d}, new double[]{1.0d, 1.0d}, new double[]{0.65d, 2.0d}, new double[]{0.65d, 0.5d}, new double[]{0.65d, 3.0d}, new double[]{0.65d, 0.3333d}, new double[]{1.0d, 1.0d}, new double[]{0.8d, 2.0d}, new double[]{0.8d, 0.5d}, new double[]{0.8d, 3.0d}, new double[]{0.8d, 0.3333d}, new double[]{1.0d, 1.0d}, new double[]{0.95d, 2.0d}, new double[]{0.95d, 0.5d}, new double[]{0.95d, 3.0d}, new double[]{0.95d, 0.3333d}};

    /* renamed from: f  reason: collision with root package name */
    private final Context f8166f;

    /* renamed from: g  reason: collision with root package name */
    private final RecognitionOptions f8167g;

    /* renamed from: h  reason: collision with root package name */
    private BarhopperV3 f8168h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Context context, e0 e0Var) {
        RecognitionOptions recognitionOptions = new RecognitionOptions();
        this.f8167g = recognitionOptions;
        this.f8166f = context;
        recognitionOptions.setBarcodeFormats(e0Var.b());
        recognitionOptions.setOutputUnrecognizedBarcodes(e0Var.c());
    }

    private static q j(d0 d0Var, String str, String str2) {
        if (d0Var == null || str == null) {
            return null;
        }
        Matcher matcher = Pattern.compile(str2).matcher(str);
        return new q(d0Var.N(), d0Var.L(), d0Var.I(), d0Var.J(), d0Var.K(), d0Var.M(), d0Var.Q(), matcher.find() ? matcher.group(1) : null);
    }

    private final g6.a l(ByteBuffer byteBuffer, w0 w0Var) {
        BarhopperV3 barhopperV3 = (BarhopperV3) r.k(this.f8168h);
        if (((ByteBuffer) r.k(byteBuffer)).isDirect()) {
            return barhopperV3.recognize(w0Var.e(), w0Var.b(), byteBuffer, this.f8167g);
        }
        if (byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            return barhopperV3.recognize(w0Var.e(), w0Var.b(), byteBuffer.array(), this.f8167g);
        }
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return barhopperV3.recognize(w0Var.e(), w0Var.b(), bArr, this.f8167g);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.n0
    public final void a() {
        if (this.f8168h != null) {
            return;
        }
        this.f8168h = new BarhopperV3();
        i I = j.I();
        f I2 = g.I();
        int i10 = 16;
        int i11 = 0;
        for (int i12 = 0; i12 < 6; i12++) {
            c I3 = d.I();
            I3.w(i10);
            I3.x(i10);
            for (int i13 = 0; i13 < f8164i[i12]; i13++) {
                double[] dArr = f8165j[i11];
                float sqrt = (float) Math.sqrt(dArr[1]);
                float f10 = (float) (dArr[0] * 320.0d);
                I3.u(f10 / sqrt);
                I3.v(f10 * sqrt);
                i11++;
            }
            i10 += i10;
            I2.u(I3);
        }
        I.u(I2);
        try {
            InputStream open = this.f8166f.getAssets().open("mlkit_barcode_models/barcode_ssd_mobilenet_v1_dmp25_quant.tflite");
            InputStream open2 = this.f8166f.getAssets().open("mlkit_barcode_models/oned_auto_regressor_mobile.tflite");
            try {
                InputStream open3 = this.f8166f.getAssets().open("mlkit_barcode_models/oned_feature_extractor_mobile.tflite");
                l I4 = x4.a.I();
                I.v(f2.H(open));
                I4.u(I);
                n I5 = o.I();
                I5.u(f2.H(open2));
                I5.v(f2.H(open3));
                I4.v(I5);
                ((BarhopperV3) r.k(this.f8168h)).create(I4.o());
                if (open3 != null) {
                    open3.close();
                }
                if (open2 != null) {
                    open2.close();
                }
                if (open != null) {
                    open.close();
                }
            } catch (Throwable th) {
                if (open2 != null) {
                    try {
                        open2.close();
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    }
                }
                throw th;
            }
        } catch (IOException e10) {
            throw new IllegalStateException("Failed to open Barcode models", e10);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.n0
    public final void c() {
        BarhopperV3 barhopperV3 = this.f8168h;
        if (barhopperV3 != null) {
            barhopperV3.close();
            this.f8168h = null;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.n0
    public final List j0(k3.a aVar, w0 w0Var) {
        g6.a recognize;
        u uVar;
        x xVar;
        y yVar;
        a0 a0Var;
        z zVar;
        v vVar;
        com.google.android.gms.internal.mlkit_vision_barcode_bundled.r rVar;
        s sVar;
        t tVar;
        int i10;
        Point[] pointArr;
        int i11;
        x[] xVarArr;
        u[] uVarArr;
        p[] pVarArr;
        ByteBuffer byteBuffer;
        int c10 = w0Var.c();
        int i12 = -1;
        if (c10 != -1) {
            if (c10 != 17) {
                if (c10 == 35) {
                    byteBuffer = ((Image) r.k((Image) b.l(aVar))).getPlanes()[0].getBuffer();
                    recognize = l(byteBuffer, w0Var);
                } else if (c10 != 842094169) {
                    int c11 = w0Var.c();
                    throw new IllegalArgumentException("Unsupported image format: " + c11);
                }
            }
            byteBuffer = (ByteBuffer) b.l(aVar);
            recognize = l(byteBuffer, w0Var);
        } else {
            recognize = ((BarhopperV3) r.k(this.f8168h)).recognize((Bitmap) b.l(aVar), this.f8167g);
        }
        ArrayList arrayList = new ArrayList();
        Matrix d10 = f6.d.b().d(w0Var.e(), w0Var.b(), w0Var.d());
        for (g6.s sVar2 : recognize.K()) {
            if (sVar2.J() > 0 && d10 != null) {
                float[] fArr = new float[8];
                List W = sVar2.W();
                int J = sVar2.J();
                for (int i13 = 0; i13 < J; i13++) {
                    int i14 = i13 + i13;
                    fArr[i14] = ((g6.g) W.get(i13)).I();
                    fArr[i14 + 1] = ((g6.g) W.get(i13)).J();
                }
                d10.mapPoints(fArr);
                int d11 = w0Var.d();
                for (int i15 = 0; i15 < J; i15++) {
                    g6.r rVar2 = (g6.r) sVar2.l();
                    int i16 = i15 + i15;
                    g6.f K = g6.g.K();
                    K.u((int) fArr[i16]);
                    K.v((int) fArr[i16 + 1]);
                    rVar2.u((i15 + d11) % J, (g6.g) K.o());
                    sVar2 = (g6.s) rVar2.o();
                }
            }
            if (sVar2.b0()) {
                o0 P = sVar2.P();
                uVar = new u(P.N() + i12, P.K(), P.M(), P.L());
            } else {
                uVar = null;
            }
            if (sVar2.d0()) {
                l1 K2 = sVar2.K();
                xVar = new x(K2.L() + i12, K2.K());
            } else {
                xVar = null;
            }
            if (sVar2.e0()) {
                g6.i R = sVar2.R();
                yVar = new y(R.K(), R.L());
            } else {
                yVar = null;
            }
            if (sVar2.g0()) {
                g6.q T = sVar2.T();
                a0Var = new a0(T.L(), T.K(), T.M() + i12);
            } else {
                a0Var = null;
            }
            if (sVar2.f0()) {
                g6.l S = sVar2.S();
                zVar = new z(S.K(), S.L());
            } else {
                zVar = null;
            }
            if (sVar2.c0()) {
                e Q = sVar2.Q();
                vVar = new v(Q.I(), Q.J());
            } else {
                vVar = null;
            }
            if (sVar2.Y()) {
                f0 M = sVar2.M();
                rVar = new com.google.android.gms.internal.mlkit_vision_barcode_bundled.r(M.Q(), M.M(), M.N(), M.O(), M.P(), j(M.J(), sVar2.U().C() ? sVar2.U().J() : null, "DTSTART:([0-9TZ]*)"), j(M.I(), sVar2.U().C() ? sVar2.U().J() : null, "DTEND:([0-9TZ]*)"));
            } else {
                rVar = null;
            }
            if (sVar2.Z()) {
                h0 N = sVar2.N();
                g1 I = N.I();
                w wVar = I != null ? new w(I.L(), I.P(), I.O(), I.K(), I.N(), I.M(), I.Q()) : null;
                String L = N.L();
                String M2 = N.M();
                List P2 = N.P();
                if (P2.isEmpty()) {
                    xVarArr = null;
                } else {
                    x[] xVarArr2 = new x[P2.size()];
                    for (int i17 = 0; i17 < P2.size(); i17++) {
                        xVarArr2[i17] = new x(((l1) P2.get(i17)).L() + i12, ((l1) P2.get(i17)).K());
                    }
                    xVarArr = xVarArr2;
                }
                List O = N.O();
                if (O.isEmpty()) {
                    uVarArr = null;
                } else {
                    u[] uVarArr2 = new u[O.size()];
                    int i18 = 0;
                    while (i18 < O.size()) {
                        uVarArr2[i18] = new u(((o0) O.get(i18)).N() + i12, ((o0) O.get(i18)).K(), ((o0) O.get(i18)).M(), ((o0) O.get(i18)).L());
                        i18++;
                        i12 = -1;
                    }
                    uVarArr = uVarArr2;
                }
                String[] strArr = (String[]) N.Q().toArray(new String[0]);
                List N2 = N.N();
                if (N2.isEmpty()) {
                    pVarArr = null;
                } else {
                    p[] pVarArr2 = new p[N2.size()];
                    for (int i19 = 0; i19 < N2.size(); i19++) {
                        pVarArr2[i19] = new p(((e1) N2.get(i19)).K() - 1, (String[]) ((e1) N2.get(i19)).J().toArray(new String[0]));
                    }
                    pVarArr = pVarArr2;
                }
                sVar = new s(wVar, L, M2, xVarArr, uVarArr, strArr, pVarArr);
            } else {
                sVar = null;
            }
            if (sVar2.a0()) {
                j0 O2 = sVar2.O();
                tVar = new t(O2.P(), O2.R(), O2.X(), O2.V(), O2.S(), O2.M(), O2.K(), O2.L(), O2.N(), O2.W(), O2.T(), O2.Q(), O2.O(), O2.U());
            } else {
                tVar = null;
            }
            switch (sVar2.h0() - 1) {
                case 0:
                    i10 = 0;
                    break;
                case 1:
                    i10 = 1;
                    break;
                case 2:
                    i10 = 2;
                    break;
                case 3:
                    i10 = 4;
                    break;
                case 4:
                    i10 = 8;
                    break;
                case 5:
                    i10 = 16;
                    break;
                case 6:
                    i10 = 32;
                    break;
                case 7:
                    i10 = 64;
                    break;
                case 8:
                    i10 = RecognitionOptions.ITF;
                    break;
                case 9:
                    i10 = RecognitionOptions.QR_CODE;
                    break;
                case 10:
                    i10 = RecognitionOptions.UPC_A;
                    break;
                case 11:
                    i10 = RecognitionOptions.UPC_E;
                    break;
                case 12:
                    i10 = RecognitionOptions.PDF417;
                    break;
                case 13:
                    i10 = RecognitionOptions.AZTEC;
                    break;
                default:
                    i10 = -1;
                    break;
            }
            String V = sVar2.V();
            String J2 = sVar2.U().C() ? sVar2.U().J() : null;
            byte[] M3 = sVar2.U().M();
            List W2 = sVar2.W();
            if (W2.isEmpty()) {
                pointArr = null;
            } else {
                Point[] pointArr2 = new Point[W2.size()];
                for (int i20 = 0; i20 < W2.size(); i20++) {
                    pointArr2[i20] = new Point(((g6.g) W2.get(i20)).I(), ((g6.g) W2.get(i20)).J());
                }
                pointArr = pointArr2;
            }
            switch (sVar2.I() - 1) {
                case 1:
                    i11 = 1;
                    break;
                case 2:
                    i11 = 2;
                    break;
                case 3:
                    i11 = 3;
                    break;
                case 4:
                    i11 = 4;
                    break;
                case 5:
                    i11 = 5;
                    break;
                case 6:
                    i11 = 6;
                    break;
                case 7:
                    i11 = 7;
                    break;
                case 8:
                    i11 = 8;
                    break;
                case 9:
                    i11 = 9;
                    break;
                case 10:
                    i11 = 10;
                    break;
                case 11:
                    i11 = 11;
                    break;
                case 12:
                    i11 = 12;
                    break;
                default:
                    i11 = 0;
                    break;
            }
            arrayList.add(new c0(i10, V, J2, M3, pointArr, i11, uVar, xVar, yVar, a0Var, zVar, vVar, rVar, sVar, tVar));
            i12 = -1;
        }
        return arrayList;
    }
}
