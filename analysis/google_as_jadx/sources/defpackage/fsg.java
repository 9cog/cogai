package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: fsg  reason: default package */
/* loaded from: classes.dex */
public final class fsg {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public long g;
    public int h;
    public int i;
    public float j;
    public float k;
    public float l;
    public int m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public boolean t;
    public fsv u;
    public float v;
    public float w;
    public long x;

    public fsg() {
    }

    public fsg(Bundle bundle) {
        if (bundle.containsKey("action")) {
            this.a = bundle.getInt("action");
        }
        if (bundle.containsKey("actionButton")) {
            this.b = bundle.getInt("actionButton");
        }
        if (bundle.containsKey("actionIndex")) {
            this.c = bundle.getInt("actionIndex");
        }
        if (bundle.containsKey("actionMasked")) {
            this.d = bundle.getInt("actionMasked");
        }
        if (bundle.containsKey("buttonState")) {
            this.e = bundle.getInt("buttonState");
        }
        if (bundle.containsKey("deviceId")) {
            this.f = bundle.getInt("deviceId");
        }
        if (bundle.containsKey("downTimeMs")) {
            this.g = bundle.getLong("downTimeMs");
        }
        if (bundle.containsKey("edgeFlags")) {
            this.h = bundle.getInt("edgeFlags");
        }
        if (bundle.containsKey("motionEventFlags")) {
            this.i = bundle.getInt("motionEventFlags");
        }
        if (bundle.containsKey("orientation")) {
            this.j = bundle.getFloat("orientation");
        }
        if (bundle.containsKey("rawX")) {
            this.k = bundle.getFloat("rawX");
        }
        if (bundle.containsKey("rawY")) {
            this.l = bundle.getFloat("rawY");
        }
        if (bundle.containsKey("source")) {
            this.m = bundle.getInt("source");
        }
        if (bundle.containsKey("toolMajor")) {
            this.n = bundle.getFloat("toolMajor");
        }
        if (bundle.containsKey("toolMinor")) {
            this.o = bundle.getFloat("toolMinor");
        }
        if (bundle.containsKey("x")) {
            this.p = bundle.getFloat("x");
        }
        if (bundle.containsKey("y")) {
            this.q = bundle.getFloat("y");
        }
        if (bundle.containsKey("xPrecision")) {
            this.r = bundle.getFloat("xPrecision");
        }
        if (bundle.containsKey("yPrecision")) {
            this.s = bundle.getFloat("yPrecision");
        }
        if (bundle.containsKey("bitmapCropRect")) {
            this.t = true;
            Bundle bundle2 = bundle.getBundle("bitmapCropRect");
            if (bundle2 == null) {
                this.u = null;
            } else {
                this.u = new fsv(bundle2);
            }
        } else {
            this.t = false;
        }
        if (bundle.containsKey("bitmapScaleX")) {
            this.v = bundle.getFloat("bitmapScaleX");
        }
        if (bundle.containsKey("bitmapScaleY")) {
            this.w = bundle.getFloat("bitmapScaleY");
        }
        if (bundle.containsKey("eventTimeMs")) {
            this.x = bundle.getLong("eventTimeMs");
        }
    }
}
