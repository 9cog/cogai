package com.google.android.libraries.gaze.impl.gazex;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.hardware.camera2.CameraManager;
import java.util.Iterator;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class GazeEstimatorLite implements hte {
    private static final lph d = hua.a;
    private static final int g = 2;
    public hty b;
    public htd c = htd.a().a();
    private final float e = 2.0f;
    private final Context f;
    private final int h;

    public GazeEstimatorLite(Context context) {
        int e;
        this.f = context;
        this.b = hty.a(context);
        System.loadLibrary("aiai_native");
        CameraManager cameraManager = (CameraManager) context.getSystemService("camera");
        if (cameraManager == null) {
            e = g;
        } else {
            e = e(htf.a(cameraManager, htj.FRONT_IR_FALLBACK_RGB));
        }
        this.h = e;
        if (nativeInitGazeClient(context.getAssets(), "fssd_25_8bit_gray_4orient_v3.tflite", "fssd_anchors_v3.pb", "gazexnet_v1_1.tflite") == 0) {
            ((lpe) ((lpe) d.f()).j("com/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite", "initGazeClient", 218, "GazeEstimatorLite.java")).K("Gaze estimator loaded successfully:\nFace detector model from %s\nFace anchor layers from %s\nGaze model from: %s", "fssd_25_8bit_gray_4orient_v3.tflite", "fssd_anchors_v3.pb", "gazexnet_v1_1.tflite");
        } else {
            ((lpe) ((lpe) d.g()).j("com/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite", "initGazeClient", 225, "GazeEstimatorLite.java")).s("Gaze model init failed");
        }
        f(2.0f, e);
    }

    private static int e(int i) {
        if (i != 0) {
            if (i != 90) {
                if (i != 180) {
                    if (i != 270) {
                        return g;
                    }
                    return 2;
                }
                return 3;
            }
            return 4;
        }
        return 1;
    }

    private final void f(float f, int i) {
        mns createBuilder = mro.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        mro mroVar = (mro) mnzVar;
        mroVar.b |= 2;
        mroVar.d = f;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        mro mroVar2 = (mro) createBuilder.b;
        int i2 = i - 1;
        if (i != 0) {
            mroVar2.c = i2;
            mroVar2.b |= 1;
            nativeSetInputProcessingOptions(((mro) createBuilder.m()).toByteArray());
            return;
        }
        throw null;
    }

    private native void nativeClose();

    private native byte[] nativeEstimateGaze(Bitmap bitmap);

    private native int nativeInitGazeClient(AssetManager assetManager, String str, String str2, String str3);

    private native void nativeSetInputProcessingOptions(byte[] bArr);

    @Override // defpackage.hte
    public final mrk a(Bitmap bitmap) {
        if (bitmap.getWidth() > 0 && bitmap.getHeight() > 0) {
            lph lphVar = d;
            ((lpe) lphVar.l().j("com/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite", "estimateFaces", 159, "GazeEstimatorLite.java")).s("Prediction started.");
            byte[] nativeEstimateGaze = nativeEstimateGaze(bitmap);
            ((lpe) lphVar.l().j("com/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite", "estimateFaces", 161, "GazeEstimatorLite.java")).s("Prediction finished.");
            if (nativeEstimateGaze == null) {
                ((lpe) lphVar.l().j("com/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite", "estimateFaces", 163, "GazeEstimatorLite.java")).s("Prediction is empty.");
                return null;
            }
            try {
                return (mrk) mnz.parseFrom(mrk.a, nativeEstimateGaze, mnl.a());
            } catch (mor e) {
                ((lpe) ((lpe) d.l().i(e)).j("com/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite", "estimateFaces", 170, "GazeEstimatorLite.java")).s("Could not parse Faces message.");
                return null;
            }
        }
        ((lpe) d.l().j("com/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite", "estimateFaces", 155, "GazeEstimatorLite.java")).s("Frame is empty.");
        return null;
    }

    @Override // defpackage.hte
    public final void b(hti htiVar) {
        this.b = hty.a(this.f);
        f(this.e, e(htiVar.a));
    }

    @Override // defpackage.hte
    public final void c(htd htdVar) {
        this.c = htdVar;
    }

    @Override // defpackage.hte
    public final /* synthetic */ boolean d(mrk mrkVar) {
        Object ae;
        int i;
        int i2 = hsy.a;
        hta htaVar = null;
        if (mrkVar != null && mrkVar.b.size() != 0) {
            Iterator it = mrkVar.b.iterator();
            while (true) {
                if (it.hasNext()) {
                    mrj mrjVar = (mrj) it.next();
                    mnx mnxVar = mrm.b;
                    mrjVar.c(mnxVar);
                    Object k = mrjVar.i.k(mnxVar.d);
                    if (k == null) {
                        ae = mnxVar.b;
                    } else {
                        ae = mnxVar.ae(k);
                    }
                    mrl mrlVar = ((mrm) ae).c;
                    if (mrlVar == null) {
                        mrlVar = mrl.a;
                    }
                    mrp mrpVar = mrlVar.b;
                    if (mrpVar == null) {
                        mrpVar = mrp.a;
                    }
                    if ((mrpVar.b & 1) != 0) {
                        float f = mrjVar.e;
                        if (f <= 20.0f && f >= -20.0f) {
                            if (f <= this.c.c && f >= (-i)) {
                                mre mreVar = mrpVar.c;
                                if (mreVar == null) {
                                    mreVar = mre.a;
                                }
                                hsz hszVar = this.c.b;
                                mns createBuilder = mre.a.createBuilder();
                                float f2 = hszVar.a * (mreVar.c + 0.0f);
                                if (!createBuilder.b.isMutable()) {
                                    createBuilder.o();
                                }
                                mnz mnzVar = createBuilder.b;
                                mre mreVar2 = (mre) mnzVar;
                                mreVar2.b |= 1;
                                mreVar2.c = f2;
                                float f3 = hszVar.b * (mreVar.d + 0.0f);
                                if (!mnzVar.isMutable()) {
                                    createBuilder.o();
                                }
                                mre mreVar3 = (mre) createBuilder.b;
                                mreVar3.b |= 2;
                                mreVar3.d = f3;
                                mre mreVar4 = (mre) createBuilder.m();
                                float f4 = mreVar4.c;
                                float f5 = mreVar4.d;
                                hty htyVar = this.b;
                                float f6 = htyVar.c;
                                float f7 = htyVar.d;
                                int a = htz.a(f4, f6);
                                int a2 = htz.a(f5, f7);
                                int a3 = htz.a(htyVar.e.k, f6);
                                int a4 = htz.a(htyVar.e.l, f7);
                                int i3 = htyVar.a;
                                int i4 = htyVar.b;
                                hta htaVar2 = new hta(a + a3, a2 - a4);
                                ((lpe) d.l().j("com/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite", "estimateGaze", 141, "GazeEstimatorLite.java")).x("prediction (px): %d %d", htaVar2.a, htaVar2.b);
                                htaVar = htaVar2;
                            } else {
                                ((lpe) d.l().j("com/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite", "estimateGaze", 132, "GazeEstimatorLite.java")).w("Face yaw=%.1f is above client threshold=%s, returning null", f, this.c.c);
                            }
                        } else {
                            ((lpe) d.l().j("com/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite", "estimateGaze", 125, "GazeEstimatorLite.java")).w("Could not estimate gaze: face yaw=%.1f is above threshold=%s", f, 20);
                        }
                    }
                } else {
                    ((lpe) d.l().j("com/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite", "estimateGaze", 146, "GazeEstimatorLite.java")).s("Could not estimate gaze: ScreenGaze is empty");
                    break;
                }
            }
        } else {
            ((lpe) d.l().j("com/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite", "estimateGaze", 115, "GazeEstimatorLite.java")).s("Could not estimate gaze: Faces is null or empty");
        }
        htd htdVar = this.c;
        hty htyVar2 = this.b;
        if (htaVar != null) {
            htb htbVar = htdVar.a;
            int i5 = htbVar.a;
            int i6 = -i5;
            int i7 = htaVar.a;
            if (i7 >= i6) {
                int i8 = htaVar.b;
                int i9 = htbVar.b;
                if (i8 >= (-i9) && i7 <= htyVar2.a + i5 && i8 <= htyVar2.b + i9) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    protected final void finalize() {
        super.finalize();
        ((lpe) ((lpe) d.f()).j("com/google/android/libraries/gaze/impl/gazex/GazeEstimatorLite", "finalize", 206, "GazeEstimatorLite.java")).s("Cleanup gaze native resource");
        nativeClose();
    }
}
