package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import p0.d;
import p0.e;
import q0.b;
/* loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    private int A;

    /* renamed from: e  reason: collision with root package name */
    SparseArray<View> f2659e;

    /* renamed from: f  reason: collision with root package name */
    private ArrayList<androidx.constraintlayout.widget.c> f2660f;

    /* renamed from: g  reason: collision with root package name */
    protected p0.f f2661g;

    /* renamed from: h  reason: collision with root package name */
    private int f2662h;

    /* renamed from: i  reason: collision with root package name */
    private int f2663i;

    /* renamed from: j  reason: collision with root package name */
    private int f2664j;

    /* renamed from: k  reason: collision with root package name */
    private int f2665k;

    /* renamed from: l  reason: collision with root package name */
    protected boolean f2666l;

    /* renamed from: m  reason: collision with root package name */
    private int f2667m;

    /* renamed from: n  reason: collision with root package name */
    private e f2668n;

    /* renamed from: o  reason: collision with root package name */
    protected d f2669o;

    /* renamed from: p  reason: collision with root package name */
    private int f2670p;

    /* renamed from: q  reason: collision with root package name */
    private HashMap<String, Integer> f2671q;

    /* renamed from: r  reason: collision with root package name */
    private int f2672r;

    /* renamed from: s  reason: collision with root package name */
    private int f2673s;

    /* renamed from: t  reason: collision with root package name */
    int f2674t;

    /* renamed from: u  reason: collision with root package name */
    int f2675u;

    /* renamed from: v  reason: collision with root package name */
    int f2676v;

    /* renamed from: w  reason: collision with root package name */
    int f2677w;

    /* renamed from: x  reason: collision with root package name */
    private SparseArray<p0.e> f2678x;

    /* renamed from: y  reason: collision with root package name */
    c f2679y;

    /* renamed from: z  reason: collision with root package name */
    private int f2680z;

    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f2681a;

        static {
            int[] iArr = new int[e.b.values().length];
            f2681a = iArr;
            try {
                iArr[e.b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2681a[e.b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2681a[e.b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2681a[e.b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* loaded from: classes.dex */
    public static class b extends ViewGroup.MarginLayoutParams {
        public float A;
        public String B;
        float C;
        int D;
        public float E;
        public float F;
        public int G;
        public int H;
        public int I;
        public int J;
        public int K;
        public int L;
        public int M;
        public int N;
        public float O;
        public float P;
        public int Q;
        public int R;
        public int S;
        public boolean T;
        public boolean U;
        public String V;
        boolean W;
        boolean X;
        boolean Y;
        boolean Z;

        /* renamed from: a  reason: collision with root package name */
        public int f2682a;

        /* renamed from: a0  reason: collision with root package name */
        boolean f2683a0;

        /* renamed from: b  reason: collision with root package name */
        public int f2684b;

        /* renamed from: b0  reason: collision with root package name */
        boolean f2685b0;

        /* renamed from: c  reason: collision with root package name */
        public float f2686c;

        /* renamed from: c0  reason: collision with root package name */
        boolean f2687c0;

        /* renamed from: d  reason: collision with root package name */
        public int f2688d;

        /* renamed from: d0  reason: collision with root package name */
        int f2689d0;

        /* renamed from: e  reason: collision with root package name */
        public int f2690e;

        /* renamed from: e0  reason: collision with root package name */
        int f2691e0;

        /* renamed from: f  reason: collision with root package name */
        public int f2692f;

        /* renamed from: f0  reason: collision with root package name */
        int f2693f0;

        /* renamed from: g  reason: collision with root package name */
        public int f2694g;

        /* renamed from: g0  reason: collision with root package name */
        int f2695g0;

        /* renamed from: h  reason: collision with root package name */
        public int f2696h;

        /* renamed from: h0  reason: collision with root package name */
        int f2697h0;

        /* renamed from: i  reason: collision with root package name */
        public int f2698i;

        /* renamed from: i0  reason: collision with root package name */
        int f2699i0;

        /* renamed from: j  reason: collision with root package name */
        public int f2700j;

        /* renamed from: j0  reason: collision with root package name */
        float f2701j0;

        /* renamed from: k  reason: collision with root package name */
        public int f2702k;

        /* renamed from: k0  reason: collision with root package name */
        int f2703k0;

        /* renamed from: l  reason: collision with root package name */
        public int f2704l;

        /* renamed from: l0  reason: collision with root package name */
        int f2705l0;

        /* renamed from: m  reason: collision with root package name */
        public int f2706m;

        /* renamed from: m0  reason: collision with root package name */
        float f2707m0;

        /* renamed from: n  reason: collision with root package name */
        public int f2708n;

        /* renamed from: n0  reason: collision with root package name */
        p0.e f2709n0;

        /* renamed from: o  reason: collision with root package name */
        public float f2710o;

        /* renamed from: o0  reason: collision with root package name */
        public boolean f2711o0;

        /* renamed from: p  reason: collision with root package name */
        public int f2712p;

        /* renamed from: q  reason: collision with root package name */
        public int f2713q;

        /* renamed from: r  reason: collision with root package name */
        public int f2714r;

        /* renamed from: s  reason: collision with root package name */
        public int f2715s;

        /* renamed from: t  reason: collision with root package name */
        public int f2716t;

        /* renamed from: u  reason: collision with root package name */
        public int f2717u;

        /* renamed from: v  reason: collision with root package name */
        public int f2718v;

        /* renamed from: w  reason: collision with root package name */
        public int f2719w;

        /* renamed from: x  reason: collision with root package name */
        public int f2720x;

        /* renamed from: y  reason: collision with root package name */
        public int f2721y;

        /* renamed from: z  reason: collision with root package name */
        public float f2722z;

        /* loaded from: classes.dex */
        private static class a {

            /* renamed from: a  reason: collision with root package name */
            public static final SparseIntArray f2723a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f2723a = sparseIntArray;
                sparseIntArray.append(k.f2936l2, 8);
                sparseIntArray.append(k.f2943m2, 9);
                sparseIntArray.append(k.f2957o2, 10);
                sparseIntArray.append(k.f2964p2, 11);
                sparseIntArray.append(k.f3006v2, 12);
                sparseIntArray.append(k.f2999u2, 13);
                sparseIntArray.append(k.T1, 14);
                sparseIntArray.append(k.S1, 15);
                sparseIntArray.append(k.Q1, 16);
                sparseIntArray.append(k.U1, 2);
                sparseIntArray.append(k.W1, 3);
                sparseIntArray.append(k.V1, 4);
                sparseIntArray.append(k.D2, 49);
                sparseIntArray.append(k.E2, 50);
                sparseIntArray.append(k.f2859a2, 5);
                sparseIntArray.append(k.f2866b2, 6);
                sparseIntArray.append(k.f2873c2, 7);
                sparseIntArray.append(k.f2865b1, 1);
                sparseIntArray.append(k.f2971q2, 17);
                sparseIntArray.append(k.f2978r2, 18);
                sparseIntArray.append(k.Z1, 19);
                sparseIntArray.append(k.Y1, 20);
                sparseIntArray.append(k.H2, 21);
                sparseIntArray.append(k.K2, 22);
                sparseIntArray.append(k.I2, 23);
                sparseIntArray.append(k.F2, 24);
                sparseIntArray.append(k.J2, 25);
                sparseIntArray.append(k.G2, 26);
                sparseIntArray.append(k.f2908h2, 29);
                sparseIntArray.append(k.f3013w2, 30);
                sparseIntArray.append(k.X1, 44);
                sparseIntArray.append(k.f2922j2, 45);
                sparseIntArray.append(k.f3027y2, 46);
                sparseIntArray.append(k.f2915i2, 47);
                sparseIntArray.append(k.f3020x2, 48);
                sparseIntArray.append(k.O1, 27);
                sparseIntArray.append(k.N1, 28);
                sparseIntArray.append(k.f3034z2, 31);
                sparseIntArray.append(k.f2880d2, 32);
                sparseIntArray.append(k.B2, 33);
                sparseIntArray.append(k.A2, 34);
                sparseIntArray.append(k.C2, 35);
                sparseIntArray.append(k.f2894f2, 36);
                sparseIntArray.append(k.f2887e2, 37);
                sparseIntArray.append(k.f2901g2, 38);
                sparseIntArray.append(k.f2929k2, 39);
                sparseIntArray.append(k.f2992t2, 40);
                sparseIntArray.append(k.f2950n2, 41);
                sparseIntArray.append(k.R1, 42);
                sparseIntArray.append(k.P1, 43);
                sparseIntArray.append(k.f2985s2, 51);
            }
        }

        public b(int i10, int i11) {
            super(i10, i11);
            this.f2682a = -1;
            this.f2684b = -1;
            this.f2686c = -1.0f;
            this.f2688d = -1;
            this.f2690e = -1;
            this.f2692f = -1;
            this.f2694g = -1;
            this.f2696h = -1;
            this.f2698i = -1;
            this.f2700j = -1;
            this.f2702k = -1;
            this.f2704l = -1;
            this.f2706m = -1;
            this.f2708n = 0;
            this.f2710o = 0.0f;
            this.f2712p = -1;
            this.f2713q = -1;
            this.f2714r = -1;
            this.f2715s = -1;
            this.f2716t = -1;
            this.f2717u = -1;
            this.f2718v = -1;
            this.f2719w = -1;
            this.f2720x = -1;
            this.f2721y = -1;
            this.f2722z = 0.5f;
            this.A = 0.5f;
            this.B = null;
            this.C = 0.0f;
            this.D = 1;
            this.E = -1.0f;
            this.F = -1.0f;
            this.G = 0;
            this.H = 0;
            this.I = 0;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 0;
            this.O = 1.0f;
            this.P = 1.0f;
            this.Q = -1;
            this.R = -1;
            this.S = -1;
            this.T = false;
            this.U = false;
            this.V = null;
            this.W = true;
            this.X = true;
            this.Y = false;
            this.Z = false;
            this.f2683a0 = false;
            this.f2685b0 = false;
            this.f2687c0 = false;
            this.f2689d0 = -1;
            this.f2691e0 = -1;
            this.f2693f0 = -1;
            this.f2695g0 = -1;
            this.f2697h0 = -1;
            this.f2699i0 = -1;
            this.f2701j0 = 0.5f;
            this.f2709n0 = new p0.e();
            this.f2711o0 = false;
        }

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            String str;
            int i10;
            float parseFloat;
            this.f2682a = -1;
            this.f2684b = -1;
            this.f2686c = -1.0f;
            this.f2688d = -1;
            this.f2690e = -1;
            this.f2692f = -1;
            this.f2694g = -1;
            this.f2696h = -1;
            this.f2698i = -1;
            this.f2700j = -1;
            this.f2702k = -1;
            this.f2704l = -1;
            this.f2706m = -1;
            this.f2708n = 0;
            this.f2710o = 0.0f;
            this.f2712p = -1;
            this.f2713q = -1;
            this.f2714r = -1;
            this.f2715s = -1;
            this.f2716t = -1;
            this.f2717u = -1;
            this.f2718v = -1;
            this.f2719w = -1;
            this.f2720x = -1;
            this.f2721y = -1;
            this.f2722z = 0.5f;
            this.A = 0.5f;
            this.B = null;
            this.C = 0.0f;
            this.D = 1;
            this.E = -1.0f;
            this.F = -1.0f;
            this.G = 0;
            this.H = 0;
            this.I = 0;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 0;
            this.O = 1.0f;
            this.P = 1.0f;
            this.Q = -1;
            this.R = -1;
            this.S = -1;
            this.T = false;
            this.U = false;
            this.V = null;
            this.W = true;
            this.X = true;
            this.Y = false;
            this.Z = false;
            this.f2683a0 = false;
            this.f2685b0 = false;
            this.f2687c0 = false;
            this.f2689d0 = -1;
            this.f2691e0 = -1;
            this.f2693f0 = -1;
            this.f2695g0 = -1;
            this.f2697h0 = -1;
            this.f2699i0 = -1;
            this.f2701j0 = 0.5f;
            this.f2709n0 = new p0.e();
            this.f2711o0 = false;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.f2858a1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = obtainStyledAttributes.getIndex(i11);
                int i12 = a.f2723a.get(index);
                switch (i12) {
                    case 1:
                        this.S = obtainStyledAttributes.getInt(index, this.S);
                        continue;
                    case 2:
                        int resourceId = obtainStyledAttributes.getResourceId(index, this.f2706m);
                        this.f2706m = resourceId;
                        if (resourceId == -1) {
                            this.f2706m = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 3:
                        this.f2708n = obtainStyledAttributes.getDimensionPixelSize(index, this.f2708n);
                        continue;
                    case 4:
                        float f10 = obtainStyledAttributes.getFloat(index, this.f2710o) % 360.0f;
                        this.f2710o = f10;
                        if (f10 < 0.0f) {
                            this.f2710o = (360.0f - f10) % 360.0f;
                        } else {
                            continue;
                        }
                    case 5:
                        this.f2682a = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2682a);
                        continue;
                    case 6:
                        this.f2684b = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2684b);
                        continue;
                    case 7:
                        this.f2686c = obtainStyledAttributes.getFloat(index, this.f2686c);
                        continue;
                    case 8:
                        int resourceId2 = obtainStyledAttributes.getResourceId(index, this.f2688d);
                        this.f2688d = resourceId2;
                        if (resourceId2 == -1) {
                            this.f2688d = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 9:
                        int resourceId3 = obtainStyledAttributes.getResourceId(index, this.f2690e);
                        this.f2690e = resourceId3;
                        if (resourceId3 == -1) {
                            this.f2690e = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 10:
                        int resourceId4 = obtainStyledAttributes.getResourceId(index, this.f2692f);
                        this.f2692f = resourceId4;
                        if (resourceId4 == -1) {
                            this.f2692f = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 11:
                        int resourceId5 = obtainStyledAttributes.getResourceId(index, this.f2694g);
                        this.f2694g = resourceId5;
                        if (resourceId5 == -1) {
                            this.f2694g = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 12:
                        int resourceId6 = obtainStyledAttributes.getResourceId(index, this.f2696h);
                        this.f2696h = resourceId6;
                        if (resourceId6 == -1) {
                            this.f2696h = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 13:
                        int resourceId7 = obtainStyledAttributes.getResourceId(index, this.f2698i);
                        this.f2698i = resourceId7;
                        if (resourceId7 == -1) {
                            this.f2698i = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 14:
                        int resourceId8 = obtainStyledAttributes.getResourceId(index, this.f2700j);
                        this.f2700j = resourceId8;
                        if (resourceId8 == -1) {
                            this.f2700j = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 15:
                        int resourceId9 = obtainStyledAttributes.getResourceId(index, this.f2702k);
                        this.f2702k = resourceId9;
                        if (resourceId9 == -1) {
                            this.f2702k = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 16:
                        int resourceId10 = obtainStyledAttributes.getResourceId(index, this.f2704l);
                        this.f2704l = resourceId10;
                        if (resourceId10 == -1) {
                            this.f2704l = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 17:
                        int resourceId11 = obtainStyledAttributes.getResourceId(index, this.f2712p);
                        this.f2712p = resourceId11;
                        if (resourceId11 == -1) {
                            this.f2712p = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 18:
                        int resourceId12 = obtainStyledAttributes.getResourceId(index, this.f2713q);
                        this.f2713q = resourceId12;
                        if (resourceId12 == -1) {
                            this.f2713q = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 19:
                        int resourceId13 = obtainStyledAttributes.getResourceId(index, this.f2714r);
                        this.f2714r = resourceId13;
                        if (resourceId13 == -1) {
                            this.f2714r = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 20:
                        int resourceId14 = obtainStyledAttributes.getResourceId(index, this.f2715s);
                        this.f2715s = resourceId14;
                        if (resourceId14 == -1) {
                            this.f2715s = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 21:
                        this.f2716t = obtainStyledAttributes.getDimensionPixelSize(index, this.f2716t);
                        continue;
                    case 22:
                        this.f2717u = obtainStyledAttributes.getDimensionPixelSize(index, this.f2717u);
                        continue;
                    case 23:
                        this.f2718v = obtainStyledAttributes.getDimensionPixelSize(index, this.f2718v);
                        continue;
                    case 24:
                        this.f2719w = obtainStyledAttributes.getDimensionPixelSize(index, this.f2719w);
                        continue;
                    case 25:
                        this.f2720x = obtainStyledAttributes.getDimensionPixelSize(index, this.f2720x);
                        continue;
                    case 26:
                        this.f2721y = obtainStyledAttributes.getDimensionPixelSize(index, this.f2721y);
                        continue;
                    case 27:
                        this.T = obtainStyledAttributes.getBoolean(index, this.T);
                        continue;
                    case 28:
                        this.U = obtainStyledAttributes.getBoolean(index, this.U);
                        continue;
                    case 29:
                        this.f2722z = obtainStyledAttributes.getFloat(index, this.f2722z);
                        continue;
                    case 30:
                        this.A = obtainStyledAttributes.getFloat(index, this.A);
                        continue;
                    case 31:
                        int i13 = obtainStyledAttributes.getInt(index, 0);
                        this.I = i13;
                        if (i13 == 1) {
                            str = "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.";
                            break;
                        } else {
                            continue;
                        }
                    case 32:
                        int i14 = obtainStyledAttributes.getInt(index, 0);
                        this.J = i14;
                        if (i14 == 1) {
                            str = "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.";
                            break;
                        } else {
                            continue;
                        }
                    case 33:
                        try {
                            this.K = obtainStyledAttributes.getDimensionPixelSize(index, this.K);
                            continue;
                        } catch (Exception unused) {
                            if (obtainStyledAttributes.getInt(index, this.K) == -2) {
                                this.K = -2;
                            }
                        }
                    case 34:
                        try {
                            this.M = obtainStyledAttributes.getDimensionPixelSize(index, this.M);
                            continue;
                        } catch (Exception unused2) {
                            if (obtainStyledAttributes.getInt(index, this.M) == -2) {
                                this.M = -2;
                            }
                        }
                    case 35:
                        this.O = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.O));
                        this.I = 2;
                        continue;
                    case 36:
                        try {
                            this.L = obtainStyledAttributes.getDimensionPixelSize(index, this.L);
                            continue;
                        } catch (Exception unused3) {
                            if (obtainStyledAttributes.getInt(index, this.L) == -2) {
                                this.L = -2;
                            }
                        }
                    case 37:
                        try {
                            this.N = obtainStyledAttributes.getDimensionPixelSize(index, this.N);
                            continue;
                        } catch (Exception unused4) {
                            if (obtainStyledAttributes.getInt(index, this.N) == -2) {
                                this.N = -2;
                            }
                        }
                    case 38:
                        this.P = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.P));
                        this.J = 2;
                        continue;
                    default:
                        switch (i12) {
                            case 44:
                                String string = obtainStyledAttributes.getString(index);
                                this.B = string;
                                this.C = Float.NaN;
                                this.D = -1;
                                if (string != null) {
                                    int length = string.length();
                                    int indexOf = this.B.indexOf(44);
                                    if (indexOf <= 0 || indexOf >= length - 1) {
                                        i10 = 0;
                                    } else {
                                        String substring = this.B.substring(0, indexOf);
                                        if (substring.equalsIgnoreCase("W")) {
                                            this.D = 0;
                                        } else if (substring.equalsIgnoreCase("H")) {
                                            this.D = 1;
                                        }
                                        i10 = indexOf + 1;
                                    }
                                    int indexOf2 = this.B.indexOf(58);
                                    if (indexOf2 >= 0 && indexOf2 < length - 1) {
                                        String substring2 = this.B.substring(i10, indexOf2);
                                        String substring3 = this.B.substring(indexOf2 + 1);
                                        if (substring2.length() > 0 && substring3.length() > 0) {
                                            try {
                                                float parseFloat2 = Float.parseFloat(substring2);
                                                float parseFloat3 = Float.parseFloat(substring3);
                                                parseFloat = (parseFloat2 > 0.0f && parseFloat3 > 0.0f) ? this.D == 1 ? Math.abs(parseFloat3 / parseFloat2) : Math.abs(parseFloat2 / parseFloat3) : parseFloat;
                                            } catch (NumberFormatException unused5) {
                                                break;
                                            }
                                        }
                                    } else {
                                        String substring4 = this.B.substring(i10);
                                        if (substring4.length() <= 0) {
                                            break;
                                        } else {
                                            parseFloat = Float.parseFloat(substring4);
                                        }
                                    }
                                    this.C = parseFloat;
                                    break;
                                } else {
                                    continue;
                                }
                            case 45:
                                this.E = obtainStyledAttributes.getFloat(index, this.E);
                                continue;
                            case 46:
                                this.F = obtainStyledAttributes.getFloat(index, this.F);
                                continue;
                            case 47:
                                this.G = obtainStyledAttributes.getInt(index, 0);
                                continue;
                            case 48:
                                this.H = obtainStyledAttributes.getInt(index, 0);
                                continue;
                            case 49:
                                this.Q = obtainStyledAttributes.getDimensionPixelOffset(index, this.Q);
                                continue;
                            case 50:
                                this.R = obtainStyledAttributes.getDimensionPixelOffset(index, this.R);
                                continue;
                            case 51:
                                this.V = obtainStyledAttributes.getString(index);
                                continue;
                                continue;
                        }
                        break;
                }
                Log.e("ConstraintLayout", str);
            }
            obtainStyledAttributes.recycle();
            a();
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2682a = -1;
            this.f2684b = -1;
            this.f2686c = -1.0f;
            this.f2688d = -1;
            this.f2690e = -1;
            this.f2692f = -1;
            this.f2694g = -1;
            this.f2696h = -1;
            this.f2698i = -1;
            this.f2700j = -1;
            this.f2702k = -1;
            this.f2704l = -1;
            this.f2706m = -1;
            this.f2708n = 0;
            this.f2710o = 0.0f;
            this.f2712p = -1;
            this.f2713q = -1;
            this.f2714r = -1;
            this.f2715s = -1;
            this.f2716t = -1;
            this.f2717u = -1;
            this.f2718v = -1;
            this.f2719w = -1;
            this.f2720x = -1;
            this.f2721y = -1;
            this.f2722z = 0.5f;
            this.A = 0.5f;
            this.B = null;
            this.C = 0.0f;
            this.D = 1;
            this.E = -1.0f;
            this.F = -1.0f;
            this.G = 0;
            this.H = 0;
            this.I = 0;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 0;
            this.O = 1.0f;
            this.P = 1.0f;
            this.Q = -1;
            this.R = -1;
            this.S = -1;
            this.T = false;
            this.U = false;
            this.V = null;
            this.W = true;
            this.X = true;
            this.Y = false;
            this.Z = false;
            this.f2683a0 = false;
            this.f2685b0 = false;
            this.f2687c0 = false;
            this.f2689d0 = -1;
            this.f2691e0 = -1;
            this.f2693f0 = -1;
            this.f2695g0 = -1;
            this.f2697h0 = -1;
            this.f2699i0 = -1;
            this.f2701j0 = 0.5f;
            this.f2709n0 = new p0.e();
            this.f2711o0 = false;
        }

        public void a() {
            this.Z = false;
            this.W = true;
            this.X = true;
            int i10 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i10 == -2 && this.T) {
                this.W = false;
                if (this.I == 0) {
                    this.I = 1;
                }
            }
            int i11 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i11 == -2 && this.U) {
                this.X = false;
                if (this.J == 0) {
                    this.J = 1;
                }
            }
            if (i10 == 0 || i10 == -1) {
                this.W = false;
                if (i10 == 0 && this.I == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.T = true;
                }
            }
            if (i11 == 0 || i11 == -1) {
                this.X = false;
                if (i11 == 0 && this.J == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.U = true;
                }
            }
            if (this.f2686c == -1.0f && this.f2682a == -1 && this.f2684b == -1) {
                return;
            }
            this.Z = true;
            this.W = true;
            this.X = true;
            if (!(this.f2709n0 instanceof p0.h)) {
                this.f2709n0 = new p0.h();
            }
            ((p0.h) this.f2709n0).R0(this.S);
        }

        /* JADX WARN: Code restructure failed: missing block: B:72:0x00ca, code lost:
            if (r1 > 0) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:73:0x00cc, code lost:
            ((android.view.ViewGroup.MarginLayoutParams) r9).rightMargin = r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x00d9, code lost:
            if (r1 > 0) goto L50;
         */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0056  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0062  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0074  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x007c  */
        /* JADX WARN: Removed duplicated region for block: B:82:0x00e0  */
        /* JADX WARN: Removed duplicated region for block: B:86:0x00eb  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        @TargetApi(17)
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void resolveLayoutDirection(int i10) {
            int i11;
            int i12;
            int i13;
            int i14;
            int i15;
            int i16 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int i17 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            super.resolveLayoutDirection(i10);
            boolean z9 = false;
            boolean z10 = 1 == getLayoutDirection();
            this.f2693f0 = -1;
            this.f2695g0 = -1;
            this.f2689d0 = -1;
            this.f2691e0 = -1;
            this.f2697h0 = this.f2716t;
            this.f2699i0 = this.f2718v;
            float f10 = this.f2722z;
            this.f2701j0 = f10;
            int i18 = this.f2682a;
            this.f2703k0 = i18;
            int i19 = this.f2684b;
            this.f2705l0 = i19;
            float f11 = this.f2686c;
            this.f2707m0 = f11;
            if (z10) {
                int i20 = this.f2712p;
                if (i20 != -1) {
                    this.f2693f0 = i20;
                } else {
                    int i21 = this.f2713q;
                    if (i21 != -1) {
                        this.f2695g0 = i21;
                    }
                    i12 = this.f2714r;
                    if (i12 != -1) {
                        this.f2691e0 = i12;
                        z9 = true;
                    }
                    i13 = this.f2715s;
                    if (i13 != -1) {
                        this.f2689d0 = i13;
                        z9 = true;
                    }
                    i14 = this.f2720x;
                    if (i14 != -1) {
                        this.f2699i0 = i14;
                    }
                    i15 = this.f2721y;
                    if (i15 != -1) {
                        this.f2697h0 = i15;
                    }
                    if (z9) {
                        this.f2701j0 = 1.0f - f10;
                    }
                    if (this.Z && this.S == 1) {
                        if (f11 == -1.0f) {
                            this.f2707m0 = 1.0f - f11;
                            this.f2703k0 = -1;
                            this.f2705l0 = -1;
                        } else {
                            if (i18 != -1) {
                                this.f2705l0 = i18;
                                this.f2703k0 = -1;
                            } else if (i19 != -1) {
                                this.f2703k0 = i19;
                                this.f2705l0 = -1;
                            }
                            this.f2707m0 = -1.0f;
                        }
                    }
                }
                z9 = true;
                i12 = this.f2714r;
                if (i12 != -1) {
                }
                i13 = this.f2715s;
                if (i13 != -1) {
                }
                i14 = this.f2720x;
                if (i14 != -1) {
                }
                i15 = this.f2721y;
                if (i15 != -1) {
                }
                if (z9) {
                }
                if (this.Z) {
                    if (f11 == -1.0f) {
                    }
                }
            } else {
                int i22 = this.f2712p;
                if (i22 != -1) {
                    this.f2691e0 = i22;
                }
                int i23 = this.f2713q;
                if (i23 != -1) {
                    this.f2689d0 = i23;
                }
                int i24 = this.f2714r;
                if (i24 != -1) {
                    this.f2693f0 = i24;
                }
                int i25 = this.f2715s;
                if (i25 != -1) {
                    this.f2695g0 = i25;
                }
                int i26 = this.f2720x;
                if (i26 != -1) {
                    this.f2697h0 = i26;
                }
                int i27 = this.f2721y;
                if (i27 != -1) {
                    this.f2699i0 = i27;
                }
            }
            if (this.f2714r == -1 && this.f2715s == -1 && this.f2713q == -1 && this.f2712p == -1) {
                int i28 = this.f2692f;
                if (i28 == -1) {
                    int i29 = this.f2694g;
                    if (i29 != -1) {
                        this.f2695g0 = i29;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0) {
                        }
                    }
                    i11 = this.f2688d;
                    if (i11 == -1) {
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i16;
                }
                this.f2693f0 = i28;
                if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0) {
                }
                i11 = this.f2688d;
                if (i11 == -1) {
                    this.f2689d0 = i11;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i16 <= 0) {
                        return;
                    }
                } else {
                    int i30 = this.f2690e;
                    if (i30 == -1) {
                        return;
                    }
                    this.f2691e0 = i30;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i16 <= 0) {
                        return;
                    }
                }
                ((ViewGroup.MarginLayoutParams) this).leftMargin = i16;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements b.InterfaceC0196b {

        /* renamed from: a  reason: collision with root package name */
        ConstraintLayout f2724a;

        /* renamed from: b  reason: collision with root package name */
        int f2725b;

        /* renamed from: c  reason: collision with root package name */
        int f2726c;

        /* renamed from: d  reason: collision with root package name */
        int f2727d;

        /* renamed from: e  reason: collision with root package name */
        int f2728e;

        /* renamed from: f  reason: collision with root package name */
        int f2729f;

        /* renamed from: g  reason: collision with root package name */
        int f2730g;

        public c(ConstraintLayout constraintLayout) {
            this.f2724a = constraintLayout;
        }

        @Override // q0.b.InterfaceC0196b
        public final void a() {
            int childCount = this.f2724a.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = this.f2724a.getChildAt(i10);
                if (childAt instanceof i) {
                    ((i) childAt).a(this.f2724a);
                }
            }
            int size = this.f2724a.f2660f.size();
            if (size > 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    ((androidx.constraintlayout.widget.c) this.f2724a.f2660f.get(i11)).j(this.f2724a);
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:104:0x016c A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:114:0x0185  */
        /* JADX WARN: Removed duplicated region for block: B:120:0x01a4  */
        /* JADX WARN: Removed duplicated region for block: B:121:0x01af  */
        /* JADX WARN: Removed duplicated region for block: B:123:0x01bb  */
        /* JADX WARN: Removed duplicated region for block: B:124:0x01c5  */
        /* JADX WARN: Removed duplicated region for block: B:127:0x01d2  */
        /* JADX WARN: Removed duplicated region for block: B:128:0x01d7  */
        /* JADX WARN: Removed duplicated region for block: B:131:0x01dc  */
        /* JADX WARN: Removed duplicated region for block: B:134:0x01e4  */
        /* JADX WARN: Removed duplicated region for block: B:135:0x01e9  */
        /* JADX WARN: Removed duplicated region for block: B:138:0x01ee  */
        /* JADX WARN: Removed duplicated region for block: B:141:0x01f6 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:144:0x0203 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:147:0x020e A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:153:0x021a  */
        /* JADX WARN: Removed duplicated region for block: B:155:0x0220  */
        /* JADX WARN: Removed duplicated region for block: B:158:0x0236  */
        /* JADX WARN: Removed duplicated region for block: B:159:0x0238  */
        /* JADX WARN: Removed duplicated region for block: B:162:0x023d  */
        /* JADX WARN: Removed duplicated region for block: B:169:0x024b  */
        /* JADX WARN: Removed duplicated region for block: B:170:0x024d  */
        /* JADX WARN: Removed duplicated region for block: B:172:0x0250  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00b9  */
        /* JADX WARN: Removed duplicated region for block: B:69:0x011e  */
        /* JADX WARN: Removed duplicated region for block: B:73:0x012d  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x012f  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x0132  */
        /* JADX WARN: Removed duplicated region for block: B:77:0x0134  */
        /* JADX WARN: Removed duplicated region for block: B:80:0x0139  */
        /* JADX WARN: Removed duplicated region for block: B:86:0x0143  */
        /* JADX WARN: Removed duplicated region for block: B:93:0x014e  */
        /* JADX WARN: Removed duplicated region for block: B:98:0x0159  */
        @Override // q0.b.InterfaceC0196b
        @SuppressLint({"WrongCall"})
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void b(p0.e eVar, b.a aVar) {
            int i10;
            boolean z9;
            int i11;
            int makeMeasureSpec;
            boolean z10;
            boolean z11;
            boolean z12;
            int measuredWidth;
            int measuredHeight;
            int i12;
            int max;
            int i13;
            int max2;
            int i14;
            int measuredWidth2;
            int measuredHeight2;
            int baseline;
            int i15;
            boolean z13;
            int childMeasureSpec;
            int childMeasureSpec2;
            if (eVar == null) {
                return;
            }
            if (eVar.O() == 8 && !eVar.W()) {
                aVar.f12714e = 0;
                aVar.f12715f = 0;
                aVar.f12716g = 0;
                return;
            }
            e.b bVar = aVar.f12710a;
            e.b bVar2 = aVar.f12711b;
            int i16 = aVar.f12712c;
            int i17 = aVar.f12713d;
            int i18 = this.f2725b + this.f2726c;
            int i19 = this.f2727d;
            View view = (View) eVar.q();
            int[] iArr = a.f2681a;
            int i20 = iArr[bVar.ordinal()];
            if (i20 != 1) {
                if (i20 == 2) {
                    i10 = ViewGroup.getChildMeasureSpec(this.f2729f, i19, -2);
                    eVar.f12437h[2] = -2;
                } else if (i20 == 3) {
                    i10 = ViewGroup.getChildMeasureSpec(this.f2729f, i19 + eVar.z(), -1);
                    eVar.f12437h[2] = -1;
                } else if (i20 != 4) {
                    i10 = 0;
                } else {
                    i10 = ViewGroup.getChildMeasureSpec(this.f2729f, i19, -2);
                    boolean z14 = eVar.f12445l == 1;
                    int[] iArr2 = eVar.f12437h;
                    iArr2[2] = 0;
                    if (aVar.f12719j) {
                        boolean z15 = !(!z14 || iArr2[3] == 0 || iArr2[0] == eVar.P()) || (view instanceof i);
                        if (!z14 || z15) {
                            i10 = View.MeasureSpec.makeMeasureSpec(eVar.P(), 1073741824);
                        }
                    }
                }
                z9 = true;
                i11 = iArr[bVar2.ordinal()];
                if (i11 == 1) {
                    if (i11 != 2) {
                        if (i11 == 3) {
                            childMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f2730g, i18 + eVar.N(), -1);
                            eVar.f12437h[3] = -1;
                        } else if (i11 != 4) {
                            z10 = false;
                            makeMeasureSpec = 0;
                            e.b bVar3 = e.b.MATCH_CONSTRAINT;
                            boolean z16 = bVar != bVar3;
                            boolean z17 = bVar2 != bVar3;
                            e.b bVar4 = e.b.MATCH_PARENT;
                            boolean z18 = bVar2 != bVar4 || bVar2 == e.b.FIXED;
                            boolean z19 = bVar != bVar4 || bVar == e.b.FIXED;
                            z11 = !z16 && eVar.Q > 0.0f;
                            z12 = !z17 && eVar.Q > 0.0f;
                            b bVar5 = (b) view.getLayoutParams();
                            if (aVar.f12719j && z16 && eVar.f12445l == 0 && z17 && eVar.f12447m == 0) {
                                measuredWidth2 = 0;
                                measuredHeight2 = 0;
                                baseline = 0;
                                i15 = -1;
                            } else {
                                if ((view instanceof l) || !(eVar instanceof p0.l)) {
                                    view.measure(i10, makeMeasureSpec);
                                } else {
                                    ((l) view).n((p0.l) eVar, i10, makeMeasureSpec);
                                }
                                measuredWidth = view.getMeasuredWidth();
                                measuredHeight = view.getMeasuredHeight();
                                int baseline2 = view.getBaseline();
                                if (z9) {
                                    i12 = 0;
                                    int[] iArr3 = eVar.f12437h;
                                    iArr3[0] = 0;
                                    iArr3[2] = 0;
                                } else {
                                    int[] iArr4 = eVar.f12437h;
                                    i12 = 0;
                                    iArr4[0] = measuredWidth;
                                    iArr4[2] = measuredHeight;
                                }
                                if (z10) {
                                    int[] iArr5 = eVar.f12437h;
                                    iArr5[1] = i12;
                                    iArr5[3] = i12;
                                } else {
                                    int[] iArr6 = eVar.f12437h;
                                    iArr6[1] = measuredHeight;
                                    iArr6[3] = measuredWidth;
                                }
                                int i21 = eVar.f12451o;
                                max = i21 <= 0 ? Math.max(i21, measuredWidth) : measuredWidth;
                                i13 = eVar.f12453p;
                                if (i13 > 0) {
                                    max = Math.min(i13, max);
                                }
                                int i22 = eVar.f12457r;
                                max2 = i22 <= 0 ? Math.max(i22, measuredHeight) : measuredHeight;
                                i14 = eVar.f12459s;
                                if (i14 > 0) {
                                    max2 = Math.min(i14, max2);
                                }
                                if (!z11 && z18) {
                                    max = (int) ((max2 * eVar.Q) + 0.5f);
                                } else if (z12 && z19) {
                                    max2 = (int) ((max / eVar.Q) + 0.5f);
                                }
                                if (measuredWidth == max || measuredHeight != max2) {
                                    if (measuredWidth != max) {
                                        i10 = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
                                    }
                                    if (measuredHeight != max2) {
                                        makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max2, 1073741824);
                                    }
                                    view.measure(i10, makeMeasureSpec);
                                    measuredWidth2 = view.getMeasuredWidth();
                                    measuredHeight2 = view.getMeasuredHeight();
                                    baseline = view.getBaseline();
                                } else {
                                    measuredWidth2 = max;
                                    measuredHeight2 = max2;
                                    baseline = baseline2;
                                }
                                i15 = -1;
                            }
                            boolean z20 = baseline == i15;
                            aVar.f12718i = measuredWidth2 == aVar.f12712c || measuredHeight2 != aVar.f12713d;
                            z13 = !bVar5.Y ? true : z20;
                            if (z13 && baseline != -1 && eVar.n() != baseline) {
                                aVar.f12718i = true;
                            }
                            aVar.f12714e = measuredWidth2;
                            aVar.f12715f = measuredHeight2;
                            aVar.f12717h = z13;
                            aVar.f12716g = baseline;
                        } else {
                            childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f2730g, i18, -2);
                            boolean z21 = eVar.f12447m == 1;
                            int[] iArr7 = eVar.f12437h;
                            iArr7[3] = 0;
                            if (aVar.f12719j) {
                                boolean z22 = !(!z21 || iArr7[2] == 0 || iArr7[1] == eVar.v()) || (view instanceof i);
                                if (!z21 || z22) {
                                    childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(eVar.v(), 1073741824);
                                }
                            }
                        }
                        makeMeasureSpec = childMeasureSpec2;
                    } else {
                        childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f2730g, i18, -2);
                        eVar.f12437h[3] = -2;
                    }
                    makeMeasureSpec = childMeasureSpec;
                    z10 = true;
                    e.b bVar32 = e.b.MATCH_CONSTRAINT;
                    if (bVar != bVar32) {
                    }
                    if (bVar2 != bVar32) {
                    }
                    e.b bVar42 = e.b.MATCH_PARENT;
                    if (bVar2 != bVar42) {
                    }
                    if (bVar != bVar42) {
                    }
                    if (z16) {
                    }
                    if (z17) {
                    }
                    b bVar52 = (b) view.getLayoutParams();
                    if (aVar.f12719j) {
                    }
                    if (view instanceof l) {
                    }
                    view.measure(i10, makeMeasureSpec);
                    measuredWidth = view.getMeasuredWidth();
                    measuredHeight = view.getMeasuredHeight();
                    int baseline22 = view.getBaseline();
                    if (z9) {
                    }
                    if (z10) {
                    }
                    int i212 = eVar.f12451o;
                    if (i212 <= 0) {
                    }
                    i13 = eVar.f12453p;
                    if (i13 > 0) {
                    }
                    int i222 = eVar.f12457r;
                    if (i222 <= 0) {
                    }
                    i14 = eVar.f12459s;
                    if (i14 > 0) {
                    }
                    if (!z11) {
                    }
                    if (z12) {
                        max2 = (int) ((max / eVar.Q) + 0.5f);
                    }
                    if (measuredWidth == max) {
                    }
                    if (measuredWidth != max) {
                    }
                    if (measuredHeight != max2) {
                    }
                    view.measure(i10, makeMeasureSpec);
                    measuredWidth2 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                    i15 = -1;
                    if (baseline == i15) {
                    }
                    aVar.f12718i = measuredWidth2 == aVar.f12712c || measuredHeight2 != aVar.f12713d;
                    if (!bVar52.Y) {
                    }
                    if (z13) {
                        aVar.f12718i = true;
                    }
                    aVar.f12714e = measuredWidth2;
                    aVar.f12715f = measuredHeight2;
                    aVar.f12717h = z13;
                    aVar.f12716g = baseline;
                }
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i17, 1073741824);
                eVar.f12437h[3] = i17;
                z10 = false;
                e.b bVar322 = e.b.MATCH_CONSTRAINT;
                if (bVar != bVar322) {
                }
                if (bVar2 != bVar322) {
                }
                e.b bVar422 = e.b.MATCH_PARENT;
                if (bVar2 != bVar422) {
                }
                if (bVar != bVar422) {
                }
                if (z16) {
                }
                if (z17) {
                }
                b bVar522 = (b) view.getLayoutParams();
                if (aVar.f12719j) {
                }
                if (view instanceof l) {
                }
                view.measure(i10, makeMeasureSpec);
                measuredWidth = view.getMeasuredWidth();
                measuredHeight = view.getMeasuredHeight();
                int baseline222 = view.getBaseline();
                if (z9) {
                }
                if (z10) {
                }
                int i2122 = eVar.f12451o;
                if (i2122 <= 0) {
                }
                i13 = eVar.f12453p;
                if (i13 > 0) {
                }
                int i2222 = eVar.f12457r;
                if (i2222 <= 0) {
                }
                i14 = eVar.f12459s;
                if (i14 > 0) {
                }
                if (!z11) {
                }
                if (z12) {
                }
                if (measuredWidth == max) {
                }
                if (measuredWidth != max) {
                }
                if (measuredHeight != max2) {
                }
                view.measure(i10, makeMeasureSpec);
                measuredWidth2 = view.getMeasuredWidth();
                measuredHeight2 = view.getMeasuredHeight();
                baseline = view.getBaseline();
                i15 = -1;
                if (baseline == i15) {
                }
                aVar.f12718i = measuredWidth2 == aVar.f12712c || measuredHeight2 != aVar.f12713d;
                if (!bVar522.Y) {
                }
                if (z13) {
                }
                aVar.f12714e = measuredWidth2;
                aVar.f12715f = measuredHeight2;
                aVar.f12717h = z13;
                aVar.f12716g = baseline;
            }
            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
            eVar.f12437h[2] = i16;
            i10 = makeMeasureSpec2;
            z9 = false;
            i11 = iArr[bVar2.ordinal()];
            if (i11 == 1) {
            }
            z10 = false;
            e.b bVar3222 = e.b.MATCH_CONSTRAINT;
            if (bVar != bVar3222) {
            }
            if (bVar2 != bVar3222) {
            }
            e.b bVar4222 = e.b.MATCH_PARENT;
            if (bVar2 != bVar4222) {
            }
            if (bVar != bVar4222) {
            }
            if (z16) {
            }
            if (z17) {
            }
            b bVar5222 = (b) view.getLayoutParams();
            if (aVar.f12719j) {
            }
            if (view instanceof l) {
            }
            view.measure(i10, makeMeasureSpec);
            measuredWidth = view.getMeasuredWidth();
            measuredHeight = view.getMeasuredHeight();
            int baseline2222 = view.getBaseline();
            if (z9) {
            }
            if (z10) {
            }
            int i21222 = eVar.f12451o;
            if (i21222 <= 0) {
            }
            i13 = eVar.f12453p;
            if (i13 > 0) {
            }
            int i22222 = eVar.f12457r;
            if (i22222 <= 0) {
            }
            i14 = eVar.f12459s;
            if (i14 > 0) {
            }
            if (!z11) {
            }
            if (z12) {
            }
            if (measuredWidth == max) {
            }
            if (measuredWidth != max) {
            }
            if (measuredHeight != max2) {
            }
            view.measure(i10, makeMeasureSpec);
            measuredWidth2 = view.getMeasuredWidth();
            measuredHeight2 = view.getMeasuredHeight();
            baseline = view.getBaseline();
            i15 = -1;
            if (baseline == i15) {
            }
            aVar.f12718i = measuredWidth2 == aVar.f12712c || measuredHeight2 != aVar.f12713d;
            if (!bVar5222.Y) {
            }
            if (z13) {
            }
            aVar.f12714e = measuredWidth2;
            aVar.f12715f = measuredHeight2;
            aVar.f12717h = z13;
            aVar.f12716g = baseline;
        }

        public void c(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f2725b = i12;
            this.f2726c = i13;
            this.f2727d = i14;
            this.f2728e = i15;
            this.f2729f = i10;
            this.f2730g = i11;
        }
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2659e = new SparseArray<>();
        this.f2660f = new ArrayList<>(4);
        this.f2661g = new p0.f();
        this.f2662h = 0;
        this.f2663i = 0;
        this.f2664j = Integer.MAX_VALUE;
        this.f2665k = Integer.MAX_VALUE;
        this.f2666l = true;
        this.f2667m = 263;
        this.f2668n = null;
        this.f2669o = null;
        this.f2670p = -1;
        this.f2671q = new HashMap<>();
        this.f2672r = -1;
        this.f2673s = -1;
        this.f2674t = -1;
        this.f2675u = -1;
        this.f2676v = 0;
        this.f2677w = 0;
        this.f2678x = new SparseArray<>();
        this.f2679y = new c(this);
        this.f2680z = 0;
        this.A = 0;
        j(attributeSet, 0, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f2659e = new SparseArray<>();
        this.f2660f = new ArrayList<>(4);
        this.f2661g = new p0.f();
        this.f2662h = 0;
        this.f2663i = 0;
        this.f2664j = Integer.MAX_VALUE;
        this.f2665k = Integer.MAX_VALUE;
        this.f2666l = true;
        this.f2667m = 263;
        this.f2668n = null;
        this.f2669o = null;
        this.f2670p = -1;
        this.f2671q = new HashMap<>();
        this.f2672r = -1;
        this.f2673s = -1;
        this.f2674t = -1;
        this.f2675u = -1;
        this.f2676v = 0;
        this.f2677w = 0;
        this.f2678x = new SparseArray<>();
        this.f2679y = new c(this);
        this.f2680z = 0;
        this.A = 0;
        j(attributeSet, i10, 0);
    }

    private final p0.e g(int i10) {
        if (i10 == 0) {
            return this.f2661g;
        }
        View view = this.f2659e.get(i10);
        if (view == null && (view = findViewById(i10)) != null && view != this && view.getParent() == this) {
            onViewAdded(view);
        }
        if (view == this) {
            return this.f2661g;
        }
        if (view == null) {
            return null;
        }
        return ((b) view.getLayoutParams()).f2709n0;
    }

    private int getPaddingWidth() {
        int max = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        int max2 = Math.max(0, getPaddingStart()) + Math.max(0, getPaddingEnd());
        return max2 > 0 ? max2 : max;
    }

    private void j(AttributeSet attributeSet, int i10, int i11) {
        this.f2661g.c0(this);
        this.f2661g.f1(this.f2679y);
        this.f2659e.put(getId(), this);
        this.f2668n = null;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, k.f2858a1, i10, i11);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i12 = 0; i12 < indexCount; i12++) {
                int index = obtainStyledAttributes.getIndex(i12);
                if (index == k.f2928k1) {
                    this.f2662h = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2662h);
                } else if (index == k.f2935l1) {
                    this.f2663i = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2663i);
                } else if (index == k.f2914i1) {
                    this.f2664j = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2664j);
                } else if (index == k.f2921j1) {
                    this.f2665k = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2665k);
                } else if (index == k.L2) {
                    this.f2667m = obtainStyledAttributes.getInt(index, this.f2667m);
                } else if (index == k.M1) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            m(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f2669o = null;
                        }
                    }
                } else if (index == k.f2984s1) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, 0);
                    try {
                        e eVar = new e();
                        this.f2668n = eVar;
                        eVar.l(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f2668n = null;
                    }
                    this.f2670p = resourceId2;
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f2661g.g1(this.f2667m);
    }

    private void l() {
        this.f2666l = true;
        this.f2672r = -1;
        this.f2673s = -1;
        this.f2674t = -1;
        this.f2675u = -1;
        this.f2676v = 0;
        this.f2677w = 0;
    }

    private void p() {
        boolean isInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            p0.e i11 = i(getChildAt(i10));
            if (i11 != null) {
                i11.Y();
            }
        }
        if (isInEditMode) {
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    q(0, resourceName, Integer.valueOf(childAt.getId()));
                    int indexOf = resourceName.indexOf(47);
                    if (indexOf != -1) {
                        resourceName = resourceName.substring(indexOf + 1);
                    }
                    g(childAt.getId()).d0(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.f2670p != -1) {
            for (int i13 = 0; i13 < childCount; i13++) {
                View childAt2 = getChildAt(i13);
                if (childAt2.getId() == this.f2670p && (childAt2 instanceof f)) {
                    this.f2668n = ((f) childAt2).getConstraintSet();
                }
            }
        }
        e eVar = this.f2668n;
        if (eVar != null) {
            eVar.d(this, true);
        }
        this.f2661g.M0();
        int size = this.f2660f.size();
        if (size > 0) {
            for (int i14 = 0; i14 < size; i14++) {
                this.f2660f.get(i14).l(this);
            }
        }
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt3 = getChildAt(i15);
            if (childAt3 instanceof i) {
                ((i) childAt3).b(this);
            }
        }
        this.f2678x.clear();
        this.f2678x.put(0, this.f2661g);
        this.f2678x.put(getId(), this.f2661g);
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt4 = getChildAt(i16);
            this.f2678x.put(childAt4.getId(), i(childAt4));
        }
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt5 = getChildAt(i17);
            p0.e i18 = i(childAt5);
            if (i18 != null) {
                b bVar = (b) childAt5.getLayoutParams();
                this.f2661g.a(i18);
                c(isInEditMode, childAt5, i18, bVar, this.f2678x);
            }
        }
    }

    private boolean s() {
        int childCount = getChildCount();
        boolean z9 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= childCount) {
                break;
            } else if (getChildAt(i10).isLayoutRequested()) {
                z9 = true;
                break;
            } else {
                i10++;
            }
        }
        if (z9) {
            p();
        }
        return z9;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void c(boolean z9, View view, p0.e eVar, b bVar, SparseArray<p0.e> sparseArray) {
        float f10;
        p0.e eVar2;
        d.b bVar2;
        d.b bVar3;
        int i10;
        p0.e eVar3;
        p0.e eVar4;
        d.b bVar4;
        int i11;
        p0.e eVar5;
        d.b bVar5;
        int i12;
        p0.e eVar6;
        d.b bVar6;
        d.b bVar7;
        int i13;
        int i14;
        p0.e eVar7;
        int i15;
        p0.e eVar8;
        d.b bVar8;
        int i16;
        int i17;
        p0.e eVar9;
        d.b bVar9;
        int i18;
        float f11;
        float f12;
        int i19;
        bVar.a();
        bVar.f2711o0 = false;
        eVar.D0(view.getVisibility());
        if (bVar.f2685b0) {
            eVar.p0(true);
            eVar.D0(8);
        }
        eVar.c0(view);
        if (view instanceof androidx.constraintlayout.widget.c) {
            ((androidx.constraintlayout.widget.c) view).h(eVar, this.f2661g.a1());
        }
        if (bVar.Z) {
            p0.h hVar = (p0.h) eVar;
            int i20 = bVar.f2703k0;
            int i21 = bVar.f2705l0;
            float f13 = bVar.f2707m0;
            if (f13 != -1.0f) {
                hVar.Q0(f13);
                return;
            } else if (i20 != -1) {
                hVar.O0(i20);
                return;
            } else if (i21 != -1) {
                hVar.P0(i21);
                return;
            } else {
                return;
            }
        }
        int i22 = bVar.f2689d0;
        int i23 = bVar.f2691e0;
        int i24 = bVar.f2693f0;
        int i25 = bVar.f2695g0;
        int i26 = bVar.f2697h0;
        int i27 = bVar.f2699i0;
        float f14 = bVar.f2701j0;
        int i28 = bVar.f2706m;
        if (i28 != -1) {
            p0.e eVar10 = sparseArray.get(i28);
            if (eVar10 != null) {
                eVar.k(eVar10, bVar.f2710o, bVar.f2708n);
            }
        } else if (i22 != -1) {
            eVar2 = sparseArray.get(i22);
            if (eVar2 != null) {
                bVar3 = d.b.LEFT;
                eVar3 = eVar;
                bVar2 = bVar3;
                f10 = f14;
                i10 = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
                eVar3.T(bVar2, eVar2, bVar3, i10, i26);
                if (i24 != -1) {
                    eVar4 = sparseArray.get(i24);
                    if (eVar4 != null) {
                        bVar5 = d.b.RIGHT;
                        bVar4 = d.b.LEFT;
                        i11 = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
                        eVar5 = eVar;
                        eVar5.T(bVar5, eVar4, bVar4, i11, i27);
                    }
                    i12 = bVar.f2696h;
                    if (i12 == -1) {
                        eVar6 = sparseArray.get(i12);
                        if (eVar6 != null) {
                            bVar7 = d.b.TOP;
                            i13 = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
                            i14 = bVar.f2717u;
                            eVar7 = eVar;
                            bVar6 = bVar7;
                            eVar7.T(bVar6, eVar6, bVar7, i13, i14);
                        }
                        i15 = bVar.f2700j;
                        if (i15 == -1) {
                            eVar8 = sparseArray.get(i15);
                            if (eVar8 != null) {
                                bVar9 = d.b.BOTTOM;
                                bVar8 = d.b.TOP;
                                i16 = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
                                i17 = bVar.f2719w;
                                eVar9 = eVar;
                                eVar9.T(bVar9, eVar8, bVar8, i16, i17);
                            }
                            i18 = bVar.f2704l;
                            if (i18 != -1) {
                                View view2 = this.f2659e.get(i18);
                                p0.e eVar11 = sparseArray.get(bVar.f2704l);
                                if (eVar11 != null && view2 != null && (view2.getLayoutParams() instanceof b)) {
                                    b bVar10 = (b) view2.getLayoutParams();
                                    bVar.Y = true;
                                    bVar10.Y = true;
                                    d.b bVar11 = d.b.BASELINE;
                                    eVar.m(bVar11).b(eVar11.m(bVar11), 0, -1, true);
                                    eVar.g0(true);
                                    bVar10.f2709n0.g0(true);
                                    eVar.m(d.b.TOP).l();
                                    eVar.m(d.b.BOTTOM).l();
                                }
                            }
                            f11 = f10;
                            if (f11 >= 0.0f) {
                                eVar.i0(f11);
                            }
                            f12 = bVar.A;
                            if (f12 >= 0.0f) {
                                eVar.x0(f12);
                            }
                        } else {
                            int i29 = bVar.f2702k;
                            if (i29 != -1 && (eVar8 = sparseArray.get(i29)) != null) {
                                bVar8 = d.b.BOTTOM;
                                i16 = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
                                i17 = bVar.f2719w;
                                eVar9 = eVar;
                                bVar9 = bVar8;
                                eVar9.T(bVar9, eVar8, bVar8, i16, i17);
                            }
                            i18 = bVar.f2704l;
                            if (i18 != -1) {
                            }
                            f11 = f10;
                            if (f11 >= 0.0f) {
                            }
                            f12 = bVar.A;
                            if (f12 >= 0.0f) {
                            }
                        }
                    } else {
                        int i30 = bVar.f2698i;
                        if (i30 != -1 && (eVar6 = sparseArray.get(i30)) != null) {
                            bVar6 = d.b.TOP;
                            bVar7 = d.b.BOTTOM;
                            i13 = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
                            i14 = bVar.f2717u;
                            eVar7 = eVar;
                            eVar7.T(bVar6, eVar6, bVar7, i13, i14);
                        }
                        i15 = bVar.f2700j;
                        if (i15 == -1) {
                        }
                    }
                } else {
                    if (i25 != -1 && (eVar4 = sparseArray.get(i25)) != null) {
                        bVar4 = d.b.RIGHT;
                        i11 = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
                        eVar5 = eVar;
                        bVar5 = bVar4;
                        eVar5.T(bVar5, eVar4, bVar4, i11, i27);
                    }
                    i12 = bVar.f2696h;
                    if (i12 == -1) {
                    }
                }
            } else {
                f10 = f14;
                if (i24 != -1) {
                }
            }
        } else {
            f10 = f14;
            if (i23 != -1 && (eVar2 = sparseArray.get(i23)) != null) {
                bVar2 = d.b.LEFT;
                bVar3 = d.b.RIGHT;
                i10 = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
                eVar3 = eVar;
                eVar3.T(bVar2, eVar2, bVar3, i10, i26);
            }
            if (i24 != -1) {
            }
        }
        if (z9 && ((i19 = bVar.Q) != -1 || bVar.R != -1)) {
            eVar.v0(i19, bVar.R);
        }
        if (bVar.W) {
            eVar.l0(e.b.FIXED);
            eVar.E0(((ViewGroup.MarginLayoutParams) bVar).width);
            if (((ViewGroup.MarginLayoutParams) bVar).width == -2) {
                eVar.l0(e.b.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) bVar).width == -1) {
            eVar.l0(bVar.T ? e.b.MATCH_CONSTRAINT : e.b.MATCH_PARENT);
            eVar.m(d.b.LEFT).f12418e = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
            eVar.m(d.b.RIGHT).f12418e = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
        } else {
            eVar.l0(e.b.MATCH_CONSTRAINT);
            eVar.E0(0);
        }
        if (bVar.X) {
            eVar.A0(e.b.FIXED);
            eVar.h0(((ViewGroup.MarginLayoutParams) bVar).height);
            if (((ViewGroup.MarginLayoutParams) bVar).height == -2) {
                eVar.A0(e.b.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) bVar).height == -1) {
            eVar.A0(bVar.U ? e.b.MATCH_CONSTRAINT : e.b.MATCH_PARENT);
            eVar.m(d.b.TOP).f12418e = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
            eVar.m(d.b.BOTTOM).f12418e = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
        } else {
            eVar.A0(e.b.MATCH_CONSTRAINT);
            eVar.h0(0);
        }
        eVar.e0(bVar.B);
        eVar.n0(bVar.E);
        eVar.C0(bVar.F);
        eVar.j0(bVar.G);
        eVar.y0(bVar.H);
        eVar.m0(bVar.I, bVar.K, bVar.M, bVar.O);
        eVar.B0(bVar.J, bVar.L, bVar.N, bVar.P);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: d */
    public b generateDefaultLayoutParams() {
        return new b(-2, -2);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<androidx.constraintlayout.widget.c> arrayList = this.f2660f;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i10 = 0; i10 < size; i10++) {
                this.f2660f.get(i10).k(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int childCount = getChildCount();
            float width = getWidth();
            float height = getHeight();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] split = ((String) tag).split(",");
                    if (split.length == 4) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        int parseInt3 = Integer.parseInt(split[2]);
                        int i12 = (int) ((parseInt / 1080.0f) * width);
                        int i13 = (int) ((parseInt2 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f10 = i12;
                        float f11 = i13;
                        float f12 = i12 + ((int) ((parseInt3 / 1080.0f) * width));
                        canvas.drawLine(f10, f11, f12, f11, paint);
                        float parseInt4 = i13 + ((int) ((Integer.parseInt(split[3]) / 1920.0f) * height));
                        canvas.drawLine(f12, f11, f12, parseInt4, paint);
                        canvas.drawLine(f12, parseInt4, f10, parseInt4, paint);
                        canvas.drawLine(f10, parseInt4, f10, f11, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f10, f11, f12, parseInt4, paint);
                        canvas.drawLine(f10, parseInt4, f12, f11, paint);
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    /* renamed from: e */
    public b generateLayoutParams(AttributeSet attributeSet) {
        return new b(getContext(), attributeSet);
    }

    public Object f(int i10, Object obj) {
        if (i10 == 0 && (obj instanceof String)) {
            String str = (String) obj;
            HashMap<String, Integer> hashMap = this.f2671q;
            if (hashMap == null || !hashMap.containsKey(str)) {
                return null;
            }
            return this.f2671q.get(str);
        }
        return null;
    }

    @Override // android.view.View
    public void forceLayout() {
        l();
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new b(layoutParams);
    }

    public int getMaxHeight() {
        return this.f2665k;
    }

    public int getMaxWidth() {
        return this.f2664j;
    }

    public int getMinHeight() {
        return this.f2663i;
    }

    public int getMinWidth() {
        return this.f2662h;
    }

    public int getOptimizationLevel() {
        return this.f2661g.V0();
    }

    public View h(int i10) {
        return this.f2659e.get(i10);
    }

    public final p0.e i(View view) {
        if (view == this) {
            return this.f2661g;
        }
        if (view == null) {
            return null;
        }
        return ((b) view.getLayoutParams()).f2709n0;
    }

    protected boolean k() {
        return ((getContext().getApplicationInfo().flags & 4194304) != 0) && 1 == getLayoutDirection();
    }

    protected void m(int i10) {
        this.f2669o = new d(getContext(), this, i10);
    }

    protected void n(int i10, int i11, int i12, int i13, boolean z9, boolean z10) {
        c cVar = this.f2679y;
        int i14 = cVar.f2728e;
        int resolveSizeAndState = View.resolveSizeAndState(i12 + cVar.f2727d, i10, 0);
        int min = Math.min(this.f2664j, resolveSizeAndState & 16777215);
        int min2 = Math.min(this.f2665k, View.resolveSizeAndState(i13 + i14, i11, 0) & 16777215);
        if (z9) {
            min |= 16777216;
        }
        if (z10) {
            min2 |= 16777216;
        }
        setMeasuredDimension(min, min2);
        this.f2672r = min;
        this.f2673s = min2;
    }

    protected void o(p0.f fVar, int i10, int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        int max = Math.max(0, getPaddingTop());
        int max2 = Math.max(0, getPaddingBottom());
        int i13 = max + max2;
        int paddingWidth = getPaddingWidth();
        this.f2679y.c(i11, i12, max, max2, paddingWidth, i13);
        int max3 = Math.max(0, getPaddingStart());
        int max4 = Math.max(0, getPaddingEnd());
        int max5 = (max3 > 0 || max4 > 0) ? k() ? max4 : max3 : Math.max(0, getPaddingLeft());
        int i14 = size - paddingWidth;
        int i15 = size2 - i13;
        r(fVar, mode, i14, mode2, i15);
        fVar.c1(i10, mode, i14, mode2, i15, this.f2672r, this.f2673s, max5, max);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z9, int i10, int i11, int i12, int i13) {
        View content;
        int childCount = getChildCount();
        boolean isInEditMode = isInEditMode();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            b bVar = (b) childAt.getLayoutParams();
            p0.e eVar = bVar.f2709n0;
            if ((childAt.getVisibility() != 8 || bVar.Z || bVar.f2683a0 || bVar.f2687c0 || isInEditMode) && !bVar.f2685b0) {
                int Q = eVar.Q();
                int R = eVar.R();
                int P = eVar.P() + Q;
                int v9 = eVar.v() + R;
                childAt.layout(Q, R, P, v9);
                if ((childAt instanceof i) && (content = ((i) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(Q, R, P, v9);
                }
            }
        }
        int size = this.f2660f.size();
        if (size > 0) {
            for (int i15 = 0; i15 < size; i15++) {
                this.f2660f.get(i15).i(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        this.f2680z = i10;
        this.A = i11;
        this.f2661g.h1(k());
        if (this.f2666l) {
            this.f2666l = false;
            if (s()) {
                this.f2661g.j1();
            }
        }
        o(this.f2661g, this.f2667m, i10, i11);
        n(i10, i11, this.f2661g.P(), this.f2661g.v(), this.f2661g.b1(), this.f2661g.Z0());
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        p0.e i10 = i(view);
        if ((view instanceof h) && !(i10 instanceof p0.h)) {
            b bVar = (b) view.getLayoutParams();
            p0.h hVar = new p0.h();
            bVar.f2709n0 = hVar;
            bVar.Z = true;
            hVar.R0(bVar.S);
        }
        if (view instanceof androidx.constraintlayout.widget.c) {
            androidx.constraintlayout.widget.c cVar = (androidx.constraintlayout.widget.c) view;
            cVar.m();
            ((b) view.getLayoutParams()).f2683a0 = true;
            if (!this.f2660f.contains(cVar)) {
                this.f2660f.add(cVar);
            }
        }
        this.f2659e.put(view.getId(), view);
        this.f2666l = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f2659e.remove(view.getId());
        this.f2661g.L0(i(view));
        this.f2660f.remove(view);
        this.f2666l = true;
    }

    public void q(int i10, Object obj, Object obj2) {
        if (i10 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.f2671q == null) {
                this.f2671q = new HashMap<>();
            }
            String str = (String) obj;
            int indexOf = str.indexOf("/");
            if (indexOf != -1) {
                str = str.substring(indexOf + 1);
            }
            this.f2671q.put(str, Integer.valueOf(((Integer) obj2).intValue()));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0025, code lost:
        if (r3 == 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
        if (r3 == 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
        r10 = java.lang.Math.max(0, r7.f2662h);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0044, code lost:
        if (r3 == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0049, code lost:
        if (r3 == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004b, code lost:
        r12 = java.lang.Math.max(0, r7.f2663i);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void r(p0.f fVar, int i10, int i11, int i12, int i13) {
        e.b bVar;
        c cVar = this.f2679y;
        int i14 = cVar.f2728e;
        int i15 = cVar.f2727d;
        e.b bVar2 = e.b.FIXED;
        int childCount = getChildCount();
        if (i10 != Integer.MIN_VALUE) {
            if (i10 == 0) {
                bVar = e.b.WRAP_CONTENT;
            } else if (i10 != 1073741824) {
                bVar = bVar2;
            } else {
                i11 = Math.min(this.f2664j - i15, i11);
                bVar = bVar2;
            }
            i11 = 0;
        } else {
            bVar = e.b.WRAP_CONTENT;
        }
        if (i12 != Integer.MIN_VALUE) {
            if (i12 == 0) {
                bVar2 = e.b.WRAP_CONTENT;
            } else if (i12 == 1073741824) {
                i13 = Math.min(this.f2665k - i14, i13);
            }
            i13 = 0;
        } else {
            bVar2 = e.b.WRAP_CONTENT;
        }
        if (i11 != fVar.P() || i13 != fVar.v()) {
            fVar.Y0();
        }
        fVar.F0(0);
        fVar.G0(0);
        fVar.s0(this.f2664j - i15);
        fVar.r0(this.f2665k - i14);
        fVar.u0(0);
        fVar.t0(0);
        fVar.l0(bVar);
        fVar.E0(i11);
        fVar.A0(bVar2);
        fVar.h0(i13);
        fVar.u0(this.f2662h - i15);
        fVar.t0(this.f2663i - i14);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        super.removeView(view);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        l();
        super.requestLayout();
    }

    public void setConstraintSet(e eVar) {
        this.f2668n = eVar;
    }

    @Override // android.view.View
    public void setId(int i10) {
        this.f2659e.remove(getId());
        super.setId(i10);
        this.f2659e.put(getId(), this);
    }

    public void setMaxHeight(int i10) {
        if (i10 == this.f2665k) {
            return;
        }
        this.f2665k = i10;
        requestLayout();
    }

    public void setMaxWidth(int i10) {
        if (i10 == this.f2664j) {
            return;
        }
        this.f2664j = i10;
        requestLayout();
    }

    public void setMinHeight(int i10) {
        if (i10 == this.f2663i) {
            return;
        }
        this.f2663i = i10;
        requestLayout();
    }

    public void setMinWidth(int i10) {
        if (i10 == this.f2662h) {
            return;
        }
        this.f2662h = i10;
        requestLayout();
    }

    public void setOnConstraintsChanged(g gVar) {
        d dVar = this.f2669o;
        if (dVar != null) {
            dVar.c(gVar);
        }
    }

    public void setOptimizationLevel(int i10) {
        this.f2667m = i10;
        this.f2661g.g1(i10);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
