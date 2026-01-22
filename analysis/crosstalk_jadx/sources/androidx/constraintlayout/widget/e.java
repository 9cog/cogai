package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.f;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
/* loaded from: classes.dex */
public class e {

    /* renamed from: d  reason: collision with root package name */
    private static final int[] f2766d = {0, 4, 8};

    /* renamed from: e  reason: collision with root package name */
    private static SparseIntArray f2767e;

    /* renamed from: a  reason: collision with root package name */
    private HashMap<String, androidx.constraintlayout.widget.b> f2768a = new HashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private boolean f2769b = true;

    /* renamed from: c  reason: collision with root package name */
    private HashMap<Integer, a> f2770c = new HashMap<>();

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        int f2771a;

        /* renamed from: b  reason: collision with root package name */
        public final d f2772b = new d();

        /* renamed from: c  reason: collision with root package name */
        public final c f2773c = new c();

        /* renamed from: d  reason: collision with root package name */
        public final b f2774d = new b();

        /* renamed from: e  reason: collision with root package name */
        public final C0026e f2775e = new C0026e();

        /* renamed from: f  reason: collision with root package name */
        public HashMap<String, androidx.constraintlayout.widget.b> f2776f = new HashMap<>();

        /* JADX INFO: Access modifiers changed from: private */
        public void f(int i10, ConstraintLayout.b bVar) {
            this.f2771a = i10;
            b bVar2 = this.f2774d;
            bVar2.f2792h = bVar.f2688d;
            bVar2.f2794i = bVar.f2690e;
            bVar2.f2796j = bVar.f2692f;
            bVar2.f2798k = bVar.f2694g;
            bVar2.f2799l = bVar.f2696h;
            bVar2.f2800m = bVar.f2698i;
            bVar2.f2801n = bVar.f2700j;
            bVar2.f2802o = bVar.f2702k;
            bVar2.f2803p = bVar.f2704l;
            bVar2.f2804q = bVar.f2712p;
            bVar2.f2805r = bVar.f2713q;
            bVar2.f2806s = bVar.f2714r;
            bVar2.f2807t = bVar.f2715s;
            bVar2.f2808u = bVar.f2722z;
            bVar2.f2809v = bVar.A;
            bVar2.f2810w = bVar.B;
            bVar2.f2811x = bVar.f2706m;
            bVar2.f2812y = bVar.f2708n;
            bVar2.f2813z = bVar.f2710o;
            bVar2.A = bVar.Q;
            bVar2.B = bVar.R;
            bVar2.C = bVar.S;
            bVar2.f2790g = bVar.f2686c;
            bVar2.f2786e = bVar.f2682a;
            bVar2.f2788f = bVar.f2684b;
            bVar2.f2782c = ((ViewGroup.MarginLayoutParams) bVar).width;
            bVar2.f2784d = ((ViewGroup.MarginLayoutParams) bVar).height;
            bVar2.D = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
            bVar2.E = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
            bVar2.F = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
            bVar2.G = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
            bVar2.P = bVar.F;
            bVar2.Q = bVar.E;
            bVar2.S = bVar.H;
            bVar2.R = bVar.G;
            bVar2.f2793h0 = bVar.T;
            bVar2.f2795i0 = bVar.U;
            bVar2.T = bVar.I;
            bVar2.U = bVar.J;
            bVar2.V = bVar.M;
            bVar2.W = bVar.N;
            bVar2.X = bVar.K;
            bVar2.Y = bVar.L;
            bVar2.Z = bVar.O;
            bVar2.f2779a0 = bVar.P;
            bVar2.f2791g0 = bVar.V;
            bVar2.K = bVar.f2717u;
            bVar2.M = bVar.f2719w;
            bVar2.J = bVar.f2716t;
            bVar2.L = bVar.f2718v;
            bVar2.O = bVar.f2720x;
            bVar2.N = bVar.f2721y;
            bVar2.H = bVar.getMarginEnd();
            this.f2774d.I = bVar.getMarginStart();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g(int i10, f.a aVar) {
            f(i10, aVar);
            this.f2772b.f2825d = aVar.f2842p0;
            C0026e c0026e = this.f2775e;
            c0026e.f2829b = aVar.f2845s0;
            c0026e.f2830c = aVar.f2846t0;
            c0026e.f2831d = aVar.f2847u0;
            c0026e.f2832e = aVar.f2848v0;
            c0026e.f2833f = aVar.f2849w0;
            c0026e.f2834g = aVar.f2850x0;
            c0026e.f2835h = aVar.f2851y0;
            c0026e.f2836i = aVar.f2852z0;
            c0026e.f2837j = aVar.A0;
            c0026e.f2838k = aVar.B0;
            c0026e.f2840m = aVar.f2844r0;
            c0026e.f2839l = aVar.f2843q0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h(androidx.constraintlayout.widget.c cVar, int i10, f.a aVar) {
            g(i10, aVar);
            if (cVar instanceof androidx.constraintlayout.widget.a) {
                b bVar = this.f2774d;
                bVar.f2785d0 = 1;
                androidx.constraintlayout.widget.a aVar2 = (androidx.constraintlayout.widget.a) cVar;
                bVar.f2781b0 = aVar2.getType();
                this.f2774d.f2787e0 = aVar2.getReferencedIds();
                this.f2774d.f2783c0 = aVar2.getMargin();
            }
        }

        public void d(ConstraintLayout.b bVar) {
            b bVar2 = this.f2774d;
            bVar.f2688d = bVar2.f2792h;
            bVar.f2690e = bVar2.f2794i;
            bVar.f2692f = bVar2.f2796j;
            bVar.f2694g = bVar2.f2798k;
            bVar.f2696h = bVar2.f2799l;
            bVar.f2698i = bVar2.f2800m;
            bVar.f2700j = bVar2.f2801n;
            bVar.f2702k = bVar2.f2802o;
            bVar.f2704l = bVar2.f2803p;
            bVar.f2712p = bVar2.f2804q;
            bVar.f2713q = bVar2.f2805r;
            bVar.f2714r = bVar2.f2806s;
            bVar.f2715s = bVar2.f2807t;
            ((ViewGroup.MarginLayoutParams) bVar).leftMargin = bVar2.D;
            ((ViewGroup.MarginLayoutParams) bVar).rightMargin = bVar2.E;
            ((ViewGroup.MarginLayoutParams) bVar).topMargin = bVar2.F;
            ((ViewGroup.MarginLayoutParams) bVar).bottomMargin = bVar2.G;
            bVar.f2720x = bVar2.O;
            bVar.f2721y = bVar2.N;
            bVar.f2717u = bVar2.K;
            bVar.f2719w = bVar2.M;
            bVar.f2722z = bVar2.f2808u;
            bVar.A = bVar2.f2809v;
            bVar.f2706m = bVar2.f2811x;
            bVar.f2708n = bVar2.f2812y;
            bVar.f2710o = bVar2.f2813z;
            bVar.B = bVar2.f2810w;
            bVar.Q = bVar2.A;
            bVar.R = bVar2.B;
            bVar.F = bVar2.P;
            bVar.E = bVar2.Q;
            bVar.H = bVar2.S;
            bVar.G = bVar2.R;
            bVar.T = bVar2.f2793h0;
            bVar.U = bVar2.f2795i0;
            bVar.I = bVar2.T;
            bVar.J = bVar2.U;
            bVar.M = bVar2.V;
            bVar.N = bVar2.W;
            bVar.K = bVar2.X;
            bVar.L = bVar2.Y;
            bVar.O = bVar2.Z;
            bVar.P = bVar2.f2779a0;
            bVar.S = bVar2.C;
            bVar.f2686c = bVar2.f2790g;
            bVar.f2682a = bVar2.f2786e;
            bVar.f2684b = bVar2.f2788f;
            ((ViewGroup.MarginLayoutParams) bVar).width = bVar2.f2782c;
            ((ViewGroup.MarginLayoutParams) bVar).height = bVar2.f2784d;
            String str = bVar2.f2791g0;
            if (str != null) {
                bVar.V = str;
            }
            bVar.setMarginStart(bVar2.I);
            bVar.setMarginEnd(this.f2774d.H);
            bVar.a();
        }

        /* renamed from: e */
        public a clone() {
            a aVar = new a();
            aVar.f2774d.a(this.f2774d);
            aVar.f2773c.a(this.f2773c);
            aVar.f2772b.a(this.f2772b);
            aVar.f2775e.a(this.f2775e);
            aVar.f2771a = this.f2771a;
            return aVar;
        }
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: k0  reason: collision with root package name */
        private static SparseIntArray f2777k0;

        /* renamed from: c  reason: collision with root package name */
        public int f2782c;

        /* renamed from: d  reason: collision with root package name */
        public int f2784d;

        /* renamed from: e0  reason: collision with root package name */
        public int[] f2787e0;

        /* renamed from: f0  reason: collision with root package name */
        public String f2789f0;

        /* renamed from: g0  reason: collision with root package name */
        public String f2791g0;

        /* renamed from: a  reason: collision with root package name */
        public boolean f2778a = false;

        /* renamed from: b  reason: collision with root package name */
        public boolean f2780b = false;

        /* renamed from: e  reason: collision with root package name */
        public int f2786e = -1;

        /* renamed from: f  reason: collision with root package name */
        public int f2788f = -1;

        /* renamed from: g  reason: collision with root package name */
        public float f2790g = -1.0f;

        /* renamed from: h  reason: collision with root package name */
        public int f2792h = -1;

        /* renamed from: i  reason: collision with root package name */
        public int f2794i = -1;

        /* renamed from: j  reason: collision with root package name */
        public int f2796j = -1;

        /* renamed from: k  reason: collision with root package name */
        public int f2798k = -1;

        /* renamed from: l  reason: collision with root package name */
        public int f2799l = -1;

        /* renamed from: m  reason: collision with root package name */
        public int f2800m = -1;

        /* renamed from: n  reason: collision with root package name */
        public int f2801n = -1;

        /* renamed from: o  reason: collision with root package name */
        public int f2802o = -1;

        /* renamed from: p  reason: collision with root package name */
        public int f2803p = -1;

        /* renamed from: q  reason: collision with root package name */
        public int f2804q = -1;

        /* renamed from: r  reason: collision with root package name */
        public int f2805r = -1;

        /* renamed from: s  reason: collision with root package name */
        public int f2806s = -1;

        /* renamed from: t  reason: collision with root package name */
        public int f2807t = -1;

        /* renamed from: u  reason: collision with root package name */
        public float f2808u = 0.5f;

        /* renamed from: v  reason: collision with root package name */
        public float f2809v = 0.5f;

        /* renamed from: w  reason: collision with root package name */
        public String f2810w = null;

        /* renamed from: x  reason: collision with root package name */
        public int f2811x = -1;

        /* renamed from: y  reason: collision with root package name */
        public int f2812y = 0;

        /* renamed from: z  reason: collision with root package name */
        public float f2813z = 0.0f;
        public int A = -1;
        public int B = -1;
        public int C = -1;
        public int D = -1;
        public int E = -1;
        public int F = -1;
        public int G = -1;
        public int H = -1;
        public int I = -1;
        public int J = -1;
        public int K = -1;
        public int L = -1;
        public int M = -1;
        public int N = -1;
        public int O = -1;
        public float P = -1.0f;
        public float Q = -1.0f;
        public int R = 0;
        public int S = 0;
        public int T = 0;
        public int U = 0;
        public int V = -1;
        public int W = -1;
        public int X = -1;
        public int Y = -1;
        public float Z = 1.0f;

        /* renamed from: a0  reason: collision with root package name */
        public float f2779a0 = 1.0f;

        /* renamed from: b0  reason: collision with root package name */
        public int f2781b0 = -1;

        /* renamed from: c0  reason: collision with root package name */
        public int f2783c0 = 0;

        /* renamed from: d0  reason: collision with root package name */
        public int f2785d0 = -1;

        /* renamed from: h0  reason: collision with root package name */
        public boolean f2793h0 = false;

        /* renamed from: i0  reason: collision with root package name */
        public boolean f2795i0 = false;

        /* renamed from: j0  reason: collision with root package name */
        public boolean f2797j0 = true;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f2777k0 = sparseIntArray;
            sparseIntArray.append(k.f2882d4, 24);
            f2777k0.append(k.f2889e4, 25);
            f2777k0.append(k.f2903g4, 28);
            f2777k0.append(k.f2910h4, 29);
            f2777k0.append(k.f2945m4, 35);
            f2777k0.append(k.f2938l4, 34);
            f2777k0.append(k.O3, 4);
            f2777k0.append(k.N3, 3);
            f2777k0.append(k.L3, 1);
            f2777k0.append(k.f2980r4, 6);
            f2777k0.append(k.f2987s4, 7);
            f2777k0.append(k.V3, 17);
            f2777k0.append(k.W3, 18);
            f2777k0.append(k.X3, 19);
            f2777k0.append(k.f3014w3, 26);
            f2777k0.append(k.f2917i4, 31);
            f2777k0.append(k.f2924j4, 32);
            f2777k0.append(k.U3, 10);
            f2777k0.append(k.T3, 9);
            f2777k0.append(k.f3008v4, 13);
            f2777k0.append(k.f3029y4, 16);
            f2777k0.append(k.f3015w4, 14);
            f2777k0.append(k.f2994t4, 11);
            f2777k0.append(k.f3022x4, 15);
            f2777k0.append(k.f3001u4, 12);
            f2777k0.append(k.f2966p4, 38);
            f2777k0.append(k.f2868b4, 37);
            f2777k0.append(k.f2861a4, 39);
            f2777k0.append(k.f2959o4, 40);
            f2777k0.append(k.Z3, 20);
            f2777k0.append(k.f2952n4, 36);
            f2777k0.append(k.S3, 5);
            f2777k0.append(k.f2875c4, 76);
            f2777k0.append(k.f2931k4, 76);
            f2777k0.append(k.f2896f4, 76);
            f2777k0.append(k.M3, 76);
            f2777k0.append(k.K3, 76);
            f2777k0.append(k.f3035z3, 23);
            f2777k0.append(k.B3, 27);
            f2777k0.append(k.D3, 30);
            f2777k0.append(k.E3, 8);
            f2777k0.append(k.A3, 33);
            f2777k0.append(k.C3, 2);
            f2777k0.append(k.f3021x3, 22);
            f2777k0.append(k.f3028y3, 21);
            f2777k0.append(k.P3, 61);
            f2777k0.append(k.R3, 62);
            f2777k0.append(k.Q3, 63);
            f2777k0.append(k.f2973q4, 69);
            f2777k0.append(k.Y3, 70);
            f2777k0.append(k.I3, 71);
            f2777k0.append(k.G3, 72);
            f2777k0.append(k.H3, 73);
            f2777k0.append(k.J3, 74);
            f2777k0.append(k.F3, 75);
        }

        public void a(b bVar) {
            this.f2778a = bVar.f2778a;
            this.f2782c = bVar.f2782c;
            this.f2780b = bVar.f2780b;
            this.f2784d = bVar.f2784d;
            this.f2786e = bVar.f2786e;
            this.f2788f = bVar.f2788f;
            this.f2790g = bVar.f2790g;
            this.f2792h = bVar.f2792h;
            this.f2794i = bVar.f2794i;
            this.f2796j = bVar.f2796j;
            this.f2798k = bVar.f2798k;
            this.f2799l = bVar.f2799l;
            this.f2800m = bVar.f2800m;
            this.f2801n = bVar.f2801n;
            this.f2802o = bVar.f2802o;
            this.f2803p = bVar.f2803p;
            this.f2804q = bVar.f2804q;
            this.f2805r = bVar.f2805r;
            this.f2806s = bVar.f2806s;
            this.f2807t = bVar.f2807t;
            this.f2808u = bVar.f2808u;
            this.f2809v = bVar.f2809v;
            this.f2810w = bVar.f2810w;
            this.f2811x = bVar.f2811x;
            this.f2812y = bVar.f2812y;
            this.f2813z = bVar.f2813z;
            this.A = bVar.A;
            this.B = bVar.B;
            this.C = bVar.C;
            this.D = bVar.D;
            this.E = bVar.E;
            this.F = bVar.F;
            this.G = bVar.G;
            this.H = bVar.H;
            this.I = bVar.I;
            this.J = bVar.J;
            this.K = bVar.K;
            this.L = bVar.L;
            this.M = bVar.M;
            this.N = bVar.N;
            this.O = bVar.O;
            this.P = bVar.P;
            this.Q = bVar.Q;
            this.R = bVar.R;
            this.S = bVar.S;
            this.T = bVar.T;
            this.U = bVar.U;
            this.V = bVar.V;
            this.W = bVar.W;
            this.X = bVar.X;
            this.Y = bVar.Y;
            this.Z = bVar.Z;
            this.f2779a0 = bVar.f2779a0;
            this.f2781b0 = bVar.f2781b0;
            this.f2783c0 = bVar.f2783c0;
            this.f2785d0 = bVar.f2785d0;
            this.f2791g0 = bVar.f2791g0;
            int[] iArr = bVar.f2787e0;
            if (iArr != null) {
                this.f2787e0 = Arrays.copyOf(iArr, iArr.length);
            } else {
                this.f2787e0 = null;
            }
            this.f2789f0 = bVar.f2789f0;
            this.f2793h0 = bVar.f2793h0;
            this.f2795i0 = bVar.f2795i0;
            this.f2797j0 = bVar.f2797j0;
        }

        void b(Context context, AttributeSet attributeSet) {
            StringBuilder sb;
            String str;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.f3007v3);
            this.f2780b = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                int i11 = f2777k0.get(index);
                if (i11 == 80) {
                    this.f2793h0 = obtainStyledAttributes.getBoolean(index, this.f2793h0);
                } else if (i11 != 81) {
                    switch (i11) {
                        case 1:
                            this.f2803p = e.n(obtainStyledAttributes, index, this.f2803p);
                            continue;
                        case 2:
                            this.G = obtainStyledAttributes.getDimensionPixelSize(index, this.G);
                            continue;
                        case 3:
                            this.f2802o = e.n(obtainStyledAttributes, index, this.f2802o);
                            continue;
                        case 4:
                            this.f2801n = e.n(obtainStyledAttributes, index, this.f2801n);
                            continue;
                        case 5:
                            this.f2810w = obtainStyledAttributes.getString(index);
                            continue;
                        case 6:
                            this.A = obtainStyledAttributes.getDimensionPixelOffset(index, this.A);
                            continue;
                        case 7:
                            this.B = obtainStyledAttributes.getDimensionPixelOffset(index, this.B);
                            continue;
                        case 8:
                            this.H = obtainStyledAttributes.getDimensionPixelSize(index, this.H);
                            continue;
                        case 9:
                            this.f2807t = e.n(obtainStyledAttributes, index, this.f2807t);
                            continue;
                        case 10:
                            this.f2806s = e.n(obtainStyledAttributes, index, this.f2806s);
                            continue;
                        case 11:
                            this.M = obtainStyledAttributes.getDimensionPixelSize(index, this.M);
                            continue;
                        case 12:
                            this.N = obtainStyledAttributes.getDimensionPixelSize(index, this.N);
                            continue;
                        case 13:
                            this.J = obtainStyledAttributes.getDimensionPixelSize(index, this.J);
                            continue;
                        case 14:
                            this.L = obtainStyledAttributes.getDimensionPixelSize(index, this.L);
                            continue;
                        case 15:
                            this.O = obtainStyledAttributes.getDimensionPixelSize(index, this.O);
                            continue;
                        case 16:
                            this.K = obtainStyledAttributes.getDimensionPixelSize(index, this.K);
                            continue;
                        case 17:
                            this.f2786e = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2786e);
                            continue;
                        case 18:
                            this.f2788f = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2788f);
                            continue;
                        case 19:
                            this.f2790g = obtainStyledAttributes.getFloat(index, this.f2790g);
                            continue;
                        case 20:
                            this.f2808u = obtainStyledAttributes.getFloat(index, this.f2808u);
                            continue;
                        case 21:
                            this.f2784d = obtainStyledAttributes.getLayoutDimension(index, this.f2784d);
                            continue;
                        case 22:
                            this.f2782c = obtainStyledAttributes.getLayoutDimension(index, this.f2782c);
                            continue;
                        case 23:
                            this.D = obtainStyledAttributes.getDimensionPixelSize(index, this.D);
                            continue;
                        case 24:
                            this.f2792h = e.n(obtainStyledAttributes, index, this.f2792h);
                            continue;
                        case 25:
                            this.f2794i = e.n(obtainStyledAttributes, index, this.f2794i);
                            continue;
                        case 26:
                            this.C = obtainStyledAttributes.getInt(index, this.C);
                            continue;
                        case 27:
                            this.E = obtainStyledAttributes.getDimensionPixelSize(index, this.E);
                            continue;
                        case 28:
                            this.f2796j = e.n(obtainStyledAttributes, index, this.f2796j);
                            continue;
                        case 29:
                            this.f2798k = e.n(obtainStyledAttributes, index, this.f2798k);
                            continue;
                        case 30:
                            this.I = obtainStyledAttributes.getDimensionPixelSize(index, this.I);
                            continue;
                        case 31:
                            this.f2804q = e.n(obtainStyledAttributes, index, this.f2804q);
                            continue;
                        case 32:
                            this.f2805r = e.n(obtainStyledAttributes, index, this.f2805r);
                            continue;
                        case 33:
                            this.F = obtainStyledAttributes.getDimensionPixelSize(index, this.F);
                            continue;
                        case 34:
                            this.f2800m = e.n(obtainStyledAttributes, index, this.f2800m);
                            continue;
                        case 35:
                            this.f2799l = e.n(obtainStyledAttributes, index, this.f2799l);
                            continue;
                        case 36:
                            this.f2809v = obtainStyledAttributes.getFloat(index, this.f2809v);
                            continue;
                        case 37:
                            this.Q = obtainStyledAttributes.getFloat(index, this.Q);
                            continue;
                        case 38:
                            this.P = obtainStyledAttributes.getFloat(index, this.P);
                            continue;
                        case 39:
                            this.R = obtainStyledAttributes.getInt(index, this.R);
                            continue;
                        case 40:
                            this.S = obtainStyledAttributes.getInt(index, this.S);
                            continue;
                        default:
                            switch (i11) {
                                case 54:
                                    this.T = obtainStyledAttributes.getInt(index, this.T);
                                    continue;
                                case 55:
                                    this.U = obtainStyledAttributes.getInt(index, this.U);
                                    continue;
                                case 56:
                                    this.V = obtainStyledAttributes.getDimensionPixelSize(index, this.V);
                                    continue;
                                case 57:
                                    this.W = obtainStyledAttributes.getDimensionPixelSize(index, this.W);
                                    continue;
                                case 58:
                                    this.X = obtainStyledAttributes.getDimensionPixelSize(index, this.X);
                                    continue;
                                case 59:
                                    this.Y = obtainStyledAttributes.getDimensionPixelSize(index, this.Y);
                                    continue;
                                default:
                                    switch (i11) {
                                        case 61:
                                            this.f2811x = e.n(obtainStyledAttributes, index, this.f2811x);
                                            continue;
                                        case 62:
                                            this.f2812y = obtainStyledAttributes.getDimensionPixelSize(index, this.f2812y);
                                            continue;
                                        case 63:
                                            this.f2813z = obtainStyledAttributes.getFloat(index, this.f2813z);
                                            continue;
                                        default:
                                            switch (i11) {
                                                case 69:
                                                    this.Z = obtainStyledAttributes.getFloat(index, 1.0f);
                                                    break;
                                                case 70:
                                                    this.f2779a0 = obtainStyledAttributes.getFloat(index, 1.0f);
                                                    break;
                                                case 71:
                                                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                                    break;
                                                case 72:
                                                    this.f2781b0 = obtainStyledAttributes.getInt(index, this.f2781b0);
                                                    break;
                                                case 73:
                                                    this.f2783c0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f2783c0);
                                                    break;
                                                case 74:
                                                    this.f2789f0 = obtainStyledAttributes.getString(index);
                                                    break;
                                                case 75:
                                                    this.f2797j0 = obtainStyledAttributes.getBoolean(index, this.f2797j0);
                                                    break;
                                                case 76:
                                                    sb = new StringBuilder();
                                                    str = "unused attribute 0x";
                                                    sb.append(str);
                                                    sb.append(Integer.toHexString(index));
                                                    sb.append("   ");
                                                    sb.append(f2777k0.get(index));
                                                    Log.w("ConstraintSet", sb.toString());
                                                    continue;
                                                    continue;
                                                    continue;
                                                case 77:
                                                    this.f2791g0 = obtainStyledAttributes.getString(index);
                                                    break;
                                                default:
                                                    sb = new StringBuilder();
                                                    str = "Unknown attribute 0x";
                                                    sb.append(str);
                                                    sb.append(Integer.toHexString(index));
                                                    sb.append("   ");
                                                    sb.append(f2777k0.get(index));
                                                    Log.w("ConstraintSet", sb.toString());
                                                    continue;
                                                    continue;
                                                    continue;
                                            }
                                    }
                            }
                    }
                } else {
                    this.f2795i0 = obtainStyledAttributes.getBoolean(index, this.f2795i0);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: h  reason: collision with root package name */
        private static SparseIntArray f2814h;

        /* renamed from: a  reason: collision with root package name */
        public boolean f2815a = false;

        /* renamed from: b  reason: collision with root package name */
        public int f2816b = -1;

        /* renamed from: c  reason: collision with root package name */
        public String f2817c = null;

        /* renamed from: d  reason: collision with root package name */
        public int f2818d = -1;

        /* renamed from: e  reason: collision with root package name */
        public int f2819e = 0;

        /* renamed from: f  reason: collision with root package name */
        public float f2820f = Float.NaN;

        /* renamed from: g  reason: collision with root package name */
        public float f2821g = Float.NaN;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f2814h = sparseIntArray;
            sparseIntArray.append(k.J4, 1);
            f2814h.append(k.L4, 2);
            f2814h.append(k.M4, 3);
            f2814h.append(k.I4, 4);
            f2814h.append(k.H4, 5);
            f2814h.append(k.K4, 6);
        }

        public void a(c cVar) {
            this.f2815a = cVar.f2815a;
            this.f2816b = cVar.f2816b;
            this.f2817c = cVar.f2817c;
            this.f2818d = cVar.f2818d;
            this.f2819e = cVar.f2819e;
            this.f2821g = cVar.f2821g;
            this.f2820f = cVar.f2820f;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.G4);
            this.f2815a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                switch (f2814h.get(index)) {
                    case 1:
                        this.f2821g = obtainStyledAttributes.getFloat(index, this.f2821g);
                        break;
                    case 2:
                        this.f2818d = obtainStyledAttributes.getInt(index, this.f2818d);
                        break;
                    case 3:
                        this.f2817c = obtainStyledAttributes.peekValue(index).type == 3 ? obtainStyledAttributes.getString(index) : m0.a.f11653c[obtainStyledAttributes.getInteger(index, 0)];
                        break;
                    case 4:
                        this.f2819e = obtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f2816b = e.n(obtainStyledAttributes, index, this.f2816b);
                        break;
                    case 6:
                        this.f2820f = obtainStyledAttributes.getFloat(index, this.f2820f);
                        break;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public boolean f2822a = false;

        /* renamed from: b  reason: collision with root package name */
        public int f2823b = 0;

        /* renamed from: c  reason: collision with root package name */
        public int f2824c = 0;

        /* renamed from: d  reason: collision with root package name */
        public float f2825d = 1.0f;

        /* renamed from: e  reason: collision with root package name */
        public float f2826e = Float.NaN;

        public void a(d dVar) {
            this.f2822a = dVar.f2822a;
            this.f2823b = dVar.f2823b;
            this.f2825d = dVar.f2825d;
            this.f2826e = dVar.f2826e;
            this.f2824c = dVar.f2824c;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.V4);
            this.f2822a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == k.X4) {
                    this.f2825d = obtainStyledAttributes.getFloat(index, this.f2825d);
                } else if (index == k.W4) {
                    this.f2823b = obtainStyledAttributes.getInt(index, this.f2823b);
                    this.f2823b = e.f2766d[this.f2823b];
                } else if (index == k.Z4) {
                    this.f2824c = obtainStyledAttributes.getInt(index, this.f2824c);
                } else if (index == k.Y4) {
                    this.f2826e = obtainStyledAttributes.getFloat(index, this.f2826e);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: androidx.constraintlayout.widget.e$e  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0026e {

        /* renamed from: n  reason: collision with root package name */
        private static SparseIntArray f2827n;

        /* renamed from: a  reason: collision with root package name */
        public boolean f2828a = false;

        /* renamed from: b  reason: collision with root package name */
        public float f2829b = 0.0f;

        /* renamed from: c  reason: collision with root package name */
        public float f2830c = 0.0f;

        /* renamed from: d  reason: collision with root package name */
        public float f2831d = 0.0f;

        /* renamed from: e  reason: collision with root package name */
        public float f2832e = 1.0f;

        /* renamed from: f  reason: collision with root package name */
        public float f2833f = 1.0f;

        /* renamed from: g  reason: collision with root package name */
        public float f2834g = Float.NaN;

        /* renamed from: h  reason: collision with root package name */
        public float f2835h = Float.NaN;

        /* renamed from: i  reason: collision with root package name */
        public float f2836i = 0.0f;

        /* renamed from: j  reason: collision with root package name */
        public float f2837j = 0.0f;

        /* renamed from: k  reason: collision with root package name */
        public float f2838k = 0.0f;

        /* renamed from: l  reason: collision with root package name */
        public boolean f2839l = false;

        /* renamed from: m  reason: collision with root package name */
        public float f2840m = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f2827n = sparseIntArray;
            sparseIntArray.append(k.f2995t5, 1);
            f2827n.append(k.f3002u5, 2);
            f2827n.append(k.f3009v5, 3);
            f2827n.append(k.f2981r5, 4);
            f2827n.append(k.f2988s5, 5);
            f2827n.append(k.f2953n5, 6);
            f2827n.append(k.f2960o5, 7);
            f2827n.append(k.f2967p5, 8);
            f2827n.append(k.f2974q5, 9);
            f2827n.append(k.f3016w5, 10);
            f2827n.append(k.f3023x5, 11);
        }

        public void a(C0026e c0026e) {
            this.f2828a = c0026e.f2828a;
            this.f2829b = c0026e.f2829b;
            this.f2830c = c0026e.f2830c;
            this.f2831d = c0026e.f2831d;
            this.f2832e = c0026e.f2832e;
            this.f2833f = c0026e.f2833f;
            this.f2834g = c0026e.f2834g;
            this.f2835h = c0026e.f2835h;
            this.f2836i = c0026e.f2836i;
            this.f2837j = c0026e.f2837j;
            this.f2838k = c0026e.f2838k;
            this.f2839l = c0026e.f2839l;
            this.f2840m = c0026e.f2840m;
        }

        void b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.f2946m5);
            this.f2828a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                switch (f2827n.get(index)) {
                    case 1:
                        this.f2829b = obtainStyledAttributes.getFloat(index, this.f2829b);
                        break;
                    case 2:
                        this.f2830c = obtainStyledAttributes.getFloat(index, this.f2830c);
                        break;
                    case 3:
                        this.f2831d = obtainStyledAttributes.getFloat(index, this.f2831d);
                        break;
                    case 4:
                        this.f2832e = obtainStyledAttributes.getFloat(index, this.f2832e);
                        break;
                    case 5:
                        this.f2833f = obtainStyledAttributes.getFloat(index, this.f2833f);
                        break;
                    case 6:
                        this.f2834g = obtainStyledAttributes.getDimension(index, this.f2834g);
                        break;
                    case 7:
                        this.f2835h = obtainStyledAttributes.getDimension(index, this.f2835h);
                        break;
                    case 8:
                        this.f2836i = obtainStyledAttributes.getDimension(index, this.f2836i);
                        break;
                    case 9:
                        this.f2837j = obtainStyledAttributes.getDimension(index, this.f2837j);
                        break;
                    case 10:
                        this.f2838k = obtainStyledAttributes.getDimension(index, this.f2838k);
                        break;
                    case 11:
                        this.f2839l = true;
                        this.f2840m = obtainStyledAttributes.getDimension(index, this.f2840m);
                        break;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f2767e = sparseIntArray;
        sparseIntArray.append(k.f2997u0, 25);
        f2767e.append(k.f3004v0, 26);
        f2767e.append(k.f3018x0, 29);
        f2767e.append(k.f3025y0, 30);
        f2767e.append(k.E0, 36);
        f2767e.append(k.D0, 35);
        f2767e.append(k.f2871c0, 4);
        f2767e.append(k.f2864b0, 3);
        f2767e.append(k.Z, 1);
        f2767e.append(k.M0, 6);
        f2767e.append(k.N0, 7);
        f2767e.append(k.f2920j0, 17);
        f2767e.append(k.f2927k0, 18);
        f2767e.append(k.f2934l0, 19);
        f2767e.append(k.f2982s, 27);
        f2767e.append(k.f3032z0, 32);
        f2767e.append(k.A0, 33);
        f2767e.append(k.f2913i0, 10);
        f2767e.append(k.f2906h0, 9);
        f2767e.append(k.Q0, 13);
        f2767e.append(k.T0, 16);
        f2767e.append(k.R0, 14);
        f2767e.append(k.O0, 11);
        f2767e.append(k.S0, 15);
        f2767e.append(k.P0, 12);
        f2767e.append(k.H0, 40);
        f2767e.append(k.f2983s0, 39);
        f2767e.append(k.f2976r0, 41);
        f2767e.append(k.G0, 42);
        f2767e.append(k.f2969q0, 20);
        f2767e.append(k.F0, 37);
        f2767e.append(k.f2899g0, 5);
        f2767e.append(k.f2990t0, 82);
        f2767e.append(k.C0, 82);
        f2767e.append(k.f3011w0, 82);
        f2767e.append(k.f2857a0, 82);
        f2767e.append(k.Y, 82);
        f2767e.append(k.f3017x, 24);
        f2767e.append(k.f3031z, 28);
        f2767e.append(k.L, 31);
        f2767e.append(k.M, 8);
        f2767e.append(k.f3024y, 34);
        f2767e.append(k.A, 2);
        f2767e.append(k.f3003v, 23);
        f2767e.append(k.f3010w, 21);
        f2767e.append(k.f2996u, 22);
        f2767e.append(k.B, 43);
        f2767e.append(k.O, 44);
        f2767e.append(k.J, 45);
        f2767e.append(k.K, 46);
        f2767e.append(k.I, 60);
        f2767e.append(k.G, 47);
        f2767e.append(k.H, 48);
        f2767e.append(k.C, 49);
        f2767e.append(k.D, 50);
        f2767e.append(k.E, 51);
        f2767e.append(k.F, 52);
        f2767e.append(k.N, 53);
        f2767e.append(k.I0, 54);
        f2767e.append(k.f2941m0, 55);
        f2767e.append(k.J0, 56);
        f2767e.append(k.f2948n0, 57);
        f2767e.append(k.K0, 58);
        f2767e.append(k.f2955o0, 59);
        f2767e.append(k.f2878d0, 61);
        f2767e.append(k.f2892f0, 62);
        f2767e.append(k.f2885e0, 63);
        f2767e.append(k.P, 64);
        f2767e.append(k.X0, 65);
        f2767e.append(k.V, 66);
        f2767e.append(k.Y0, 67);
        f2767e.append(k.V0, 79);
        f2767e.append(k.f2989t, 38);
        f2767e.append(k.U0, 68);
        f2767e.append(k.L0, 69);
        f2767e.append(k.f2962p0, 70);
        f2767e.append(k.T, 71);
        f2767e.append(k.R, 72);
        f2767e.append(k.S, 73);
        f2767e.append(k.U, 74);
        f2767e.append(k.Q, 75);
        f2767e.append(k.W0, 76);
        f2767e.append(k.B0, 77);
        f2767e.append(k.Z0, 78);
        f2767e.append(k.X, 80);
        f2767e.append(k.W, 81);
    }

    private int[] i(View view, String str) {
        int i10;
        Object f10;
        String[] split = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[split.length];
        int i11 = 0;
        int i12 = 0;
        while (i11 < split.length) {
            String trim = split[i11].trim();
            try {
                i10 = j.class.getField(trim).getInt(null);
            } catch (Exception unused) {
                i10 = 0;
            }
            if (i10 == 0) {
                i10 = context.getResources().getIdentifier(trim, "id", context.getPackageName());
            }
            if (i10 == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (f10 = ((ConstraintLayout) view.getParent()).f(0, trim)) != null && (f10 instanceof Integer)) {
                i10 = ((Integer) f10).intValue();
            }
            iArr[i12] = i10;
            i11++;
            i12++;
        }
        return i12 != split.length ? Arrays.copyOf(iArr, i12) : iArr;
    }

    private a j(Context context, AttributeSet attributeSet) {
        a aVar = new a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.f2975r);
        o(context, aVar, obtainStyledAttributes);
        obtainStyledAttributes.recycle();
        return aVar;
    }

    private a k(int i10) {
        if (!this.f2770c.containsKey(Integer.valueOf(i10))) {
            this.f2770c.put(Integer.valueOf(i10), new a());
        }
        return this.f2770c.get(Integer.valueOf(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int n(TypedArray typedArray, int i10, int i11) {
        int resourceId = typedArray.getResourceId(i10, i11);
        return resourceId == -1 ? typedArray.getInt(i10, -1) : resourceId;
    }

    private void o(Context context, a aVar, TypedArray typedArray) {
        c cVar;
        String str;
        StringBuilder sb;
        String str2;
        int indexCount = typedArray.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArray.getIndex(i10);
            if (index != k.f2989t && k.L != index && k.M != index) {
                aVar.f2773c.f2815a = true;
                aVar.f2774d.f2780b = true;
                aVar.f2772b.f2822a = true;
                aVar.f2775e.f2828a = true;
            }
            switch (f2767e.get(index)) {
                case 1:
                    b bVar = aVar.f2774d;
                    bVar.f2803p = n(typedArray, index, bVar.f2803p);
                    continue;
                case 2:
                    b bVar2 = aVar.f2774d;
                    bVar2.G = typedArray.getDimensionPixelSize(index, bVar2.G);
                    continue;
                case 3:
                    b bVar3 = aVar.f2774d;
                    bVar3.f2802o = n(typedArray, index, bVar3.f2802o);
                    continue;
                case 4:
                    b bVar4 = aVar.f2774d;
                    bVar4.f2801n = n(typedArray, index, bVar4.f2801n);
                    continue;
                case 5:
                    aVar.f2774d.f2810w = typedArray.getString(index);
                    continue;
                case 6:
                    b bVar5 = aVar.f2774d;
                    bVar5.A = typedArray.getDimensionPixelOffset(index, bVar5.A);
                    continue;
                case 7:
                    b bVar6 = aVar.f2774d;
                    bVar6.B = typedArray.getDimensionPixelOffset(index, bVar6.B);
                    continue;
                case 8:
                    b bVar7 = aVar.f2774d;
                    bVar7.H = typedArray.getDimensionPixelSize(index, bVar7.H);
                    continue;
                case 9:
                    b bVar8 = aVar.f2774d;
                    bVar8.f2807t = n(typedArray, index, bVar8.f2807t);
                    continue;
                case 10:
                    b bVar9 = aVar.f2774d;
                    bVar9.f2806s = n(typedArray, index, bVar9.f2806s);
                    continue;
                case 11:
                    b bVar10 = aVar.f2774d;
                    bVar10.M = typedArray.getDimensionPixelSize(index, bVar10.M);
                    continue;
                case 12:
                    b bVar11 = aVar.f2774d;
                    bVar11.N = typedArray.getDimensionPixelSize(index, bVar11.N);
                    continue;
                case 13:
                    b bVar12 = aVar.f2774d;
                    bVar12.J = typedArray.getDimensionPixelSize(index, bVar12.J);
                    continue;
                case 14:
                    b bVar13 = aVar.f2774d;
                    bVar13.L = typedArray.getDimensionPixelSize(index, bVar13.L);
                    continue;
                case 15:
                    b bVar14 = aVar.f2774d;
                    bVar14.O = typedArray.getDimensionPixelSize(index, bVar14.O);
                    continue;
                case 16:
                    b bVar15 = aVar.f2774d;
                    bVar15.K = typedArray.getDimensionPixelSize(index, bVar15.K);
                    continue;
                case 17:
                    b bVar16 = aVar.f2774d;
                    bVar16.f2786e = typedArray.getDimensionPixelOffset(index, bVar16.f2786e);
                    continue;
                case 18:
                    b bVar17 = aVar.f2774d;
                    bVar17.f2788f = typedArray.getDimensionPixelOffset(index, bVar17.f2788f);
                    continue;
                case 19:
                    b bVar18 = aVar.f2774d;
                    bVar18.f2790g = typedArray.getFloat(index, bVar18.f2790g);
                    continue;
                case 20:
                    b bVar19 = aVar.f2774d;
                    bVar19.f2808u = typedArray.getFloat(index, bVar19.f2808u);
                    continue;
                case 21:
                    b bVar20 = aVar.f2774d;
                    bVar20.f2784d = typedArray.getLayoutDimension(index, bVar20.f2784d);
                    continue;
                case 22:
                    d dVar = aVar.f2772b;
                    dVar.f2823b = typedArray.getInt(index, dVar.f2823b);
                    d dVar2 = aVar.f2772b;
                    dVar2.f2823b = f2766d[dVar2.f2823b];
                    continue;
                case 23:
                    b bVar21 = aVar.f2774d;
                    bVar21.f2782c = typedArray.getLayoutDimension(index, bVar21.f2782c);
                    continue;
                case 24:
                    b bVar22 = aVar.f2774d;
                    bVar22.D = typedArray.getDimensionPixelSize(index, bVar22.D);
                    continue;
                case 25:
                    b bVar23 = aVar.f2774d;
                    bVar23.f2792h = n(typedArray, index, bVar23.f2792h);
                    continue;
                case 26:
                    b bVar24 = aVar.f2774d;
                    bVar24.f2794i = n(typedArray, index, bVar24.f2794i);
                    continue;
                case 27:
                    b bVar25 = aVar.f2774d;
                    bVar25.C = typedArray.getInt(index, bVar25.C);
                    continue;
                case 28:
                    b bVar26 = aVar.f2774d;
                    bVar26.E = typedArray.getDimensionPixelSize(index, bVar26.E);
                    continue;
                case 29:
                    b bVar27 = aVar.f2774d;
                    bVar27.f2796j = n(typedArray, index, bVar27.f2796j);
                    continue;
                case 30:
                    b bVar28 = aVar.f2774d;
                    bVar28.f2798k = n(typedArray, index, bVar28.f2798k);
                    continue;
                case 31:
                    b bVar29 = aVar.f2774d;
                    bVar29.I = typedArray.getDimensionPixelSize(index, bVar29.I);
                    continue;
                case 32:
                    b bVar30 = aVar.f2774d;
                    bVar30.f2804q = n(typedArray, index, bVar30.f2804q);
                    continue;
                case 33:
                    b bVar31 = aVar.f2774d;
                    bVar31.f2805r = n(typedArray, index, bVar31.f2805r);
                    continue;
                case 34:
                    b bVar32 = aVar.f2774d;
                    bVar32.F = typedArray.getDimensionPixelSize(index, bVar32.F);
                    continue;
                case 35:
                    b bVar33 = aVar.f2774d;
                    bVar33.f2800m = n(typedArray, index, bVar33.f2800m);
                    continue;
                case 36:
                    b bVar34 = aVar.f2774d;
                    bVar34.f2799l = n(typedArray, index, bVar34.f2799l);
                    continue;
                case 37:
                    b bVar35 = aVar.f2774d;
                    bVar35.f2809v = typedArray.getFloat(index, bVar35.f2809v);
                    continue;
                case 38:
                    aVar.f2771a = typedArray.getResourceId(index, aVar.f2771a);
                    continue;
                case 39:
                    b bVar36 = aVar.f2774d;
                    bVar36.Q = typedArray.getFloat(index, bVar36.Q);
                    continue;
                case 40:
                    b bVar37 = aVar.f2774d;
                    bVar37.P = typedArray.getFloat(index, bVar37.P);
                    continue;
                case 41:
                    b bVar38 = aVar.f2774d;
                    bVar38.R = typedArray.getInt(index, bVar38.R);
                    continue;
                case 42:
                    b bVar39 = aVar.f2774d;
                    bVar39.S = typedArray.getInt(index, bVar39.S);
                    continue;
                case 43:
                    d dVar3 = aVar.f2772b;
                    dVar3.f2825d = typedArray.getFloat(index, dVar3.f2825d);
                    continue;
                case 44:
                    C0026e c0026e = aVar.f2775e;
                    c0026e.f2839l = true;
                    c0026e.f2840m = typedArray.getDimension(index, c0026e.f2840m);
                    continue;
                case 45:
                    C0026e c0026e2 = aVar.f2775e;
                    c0026e2.f2830c = typedArray.getFloat(index, c0026e2.f2830c);
                    continue;
                case 46:
                    C0026e c0026e3 = aVar.f2775e;
                    c0026e3.f2831d = typedArray.getFloat(index, c0026e3.f2831d);
                    continue;
                case 47:
                    C0026e c0026e4 = aVar.f2775e;
                    c0026e4.f2832e = typedArray.getFloat(index, c0026e4.f2832e);
                    continue;
                case 48:
                    C0026e c0026e5 = aVar.f2775e;
                    c0026e5.f2833f = typedArray.getFloat(index, c0026e5.f2833f);
                    continue;
                case 49:
                    C0026e c0026e6 = aVar.f2775e;
                    c0026e6.f2834g = typedArray.getDimension(index, c0026e6.f2834g);
                    continue;
                case 50:
                    C0026e c0026e7 = aVar.f2775e;
                    c0026e7.f2835h = typedArray.getDimension(index, c0026e7.f2835h);
                    continue;
                case 51:
                    C0026e c0026e8 = aVar.f2775e;
                    c0026e8.f2836i = typedArray.getDimension(index, c0026e8.f2836i);
                    continue;
                case 52:
                    C0026e c0026e9 = aVar.f2775e;
                    c0026e9.f2837j = typedArray.getDimension(index, c0026e9.f2837j);
                    continue;
                case 53:
                    C0026e c0026e10 = aVar.f2775e;
                    c0026e10.f2838k = typedArray.getDimension(index, c0026e10.f2838k);
                    continue;
                case 54:
                    b bVar40 = aVar.f2774d;
                    bVar40.T = typedArray.getInt(index, bVar40.T);
                    continue;
                case 55:
                    b bVar41 = aVar.f2774d;
                    bVar41.U = typedArray.getInt(index, bVar41.U);
                    continue;
                case 56:
                    b bVar42 = aVar.f2774d;
                    bVar42.V = typedArray.getDimensionPixelSize(index, bVar42.V);
                    continue;
                case 57:
                    b bVar43 = aVar.f2774d;
                    bVar43.W = typedArray.getDimensionPixelSize(index, bVar43.W);
                    continue;
                case 58:
                    b bVar44 = aVar.f2774d;
                    bVar44.X = typedArray.getDimensionPixelSize(index, bVar44.X);
                    continue;
                case 59:
                    b bVar45 = aVar.f2774d;
                    bVar45.Y = typedArray.getDimensionPixelSize(index, bVar45.Y);
                    continue;
                case 60:
                    C0026e c0026e11 = aVar.f2775e;
                    c0026e11.f2829b = typedArray.getFloat(index, c0026e11.f2829b);
                    continue;
                case 61:
                    b bVar46 = aVar.f2774d;
                    bVar46.f2811x = n(typedArray, index, bVar46.f2811x);
                    continue;
                case 62:
                    b bVar47 = aVar.f2774d;
                    bVar47.f2812y = typedArray.getDimensionPixelSize(index, bVar47.f2812y);
                    continue;
                case 63:
                    b bVar48 = aVar.f2774d;
                    bVar48.f2813z = typedArray.getFloat(index, bVar48.f2813z);
                    continue;
                case 64:
                    c cVar2 = aVar.f2773c;
                    cVar2.f2816b = n(typedArray, index, cVar2.f2816b);
                    continue;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        cVar = aVar.f2773c;
                        str = typedArray.getString(index);
                    } else {
                        cVar = aVar.f2773c;
                        str = m0.a.f11653c[typedArray.getInteger(index, 0)];
                    }
                    cVar.f2817c = str;
                    continue;
                case 66:
                    aVar.f2773c.f2819e = typedArray.getInt(index, 0);
                    continue;
                case 67:
                    c cVar3 = aVar.f2773c;
                    cVar3.f2821g = typedArray.getFloat(index, cVar3.f2821g);
                    continue;
                case 68:
                    d dVar4 = aVar.f2772b;
                    dVar4.f2826e = typedArray.getFloat(index, dVar4.f2826e);
                    continue;
                case 69:
                    aVar.f2774d.Z = typedArray.getFloat(index, 1.0f);
                    continue;
                case 70:
                    aVar.f2774d.f2779a0 = typedArray.getFloat(index, 1.0f);
                    continue;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    continue;
                case 72:
                    b bVar49 = aVar.f2774d;
                    bVar49.f2781b0 = typedArray.getInt(index, bVar49.f2781b0);
                    continue;
                case 73:
                    b bVar50 = aVar.f2774d;
                    bVar50.f2783c0 = typedArray.getDimensionPixelSize(index, bVar50.f2783c0);
                    continue;
                case 74:
                    aVar.f2774d.f2789f0 = typedArray.getString(index);
                    continue;
                case 75:
                    b bVar51 = aVar.f2774d;
                    bVar51.f2797j0 = typedArray.getBoolean(index, bVar51.f2797j0);
                    continue;
                case 76:
                    c cVar4 = aVar.f2773c;
                    cVar4.f2818d = typedArray.getInt(index, cVar4.f2818d);
                    continue;
                case 77:
                    aVar.f2774d.f2791g0 = typedArray.getString(index);
                    continue;
                case 78:
                    d dVar5 = aVar.f2772b;
                    dVar5.f2824c = typedArray.getInt(index, dVar5.f2824c);
                    continue;
                case 79:
                    c cVar5 = aVar.f2773c;
                    cVar5.f2820f = typedArray.getFloat(index, cVar5.f2820f);
                    continue;
                case 80:
                    b bVar52 = aVar.f2774d;
                    bVar52.f2793h0 = typedArray.getBoolean(index, bVar52.f2793h0);
                    continue;
                case 81:
                    b bVar53 = aVar.f2774d;
                    bVar53.f2795i0 = typedArray.getBoolean(index, bVar53.f2795i0);
                    continue;
                case 82:
                    sb = new StringBuilder();
                    str2 = "unused attribute 0x";
                    break;
                default:
                    sb = new StringBuilder();
                    str2 = "Unknown attribute 0x";
                    break;
            }
            sb.append(str2);
            sb.append(Integer.toHexString(index));
            sb.append("   ");
            sb.append(f2767e.get(index));
            Log.w("ConstraintSet", sb.toString());
        }
    }

    public void c(ConstraintLayout constraintLayout) {
        d(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(ConstraintLayout constraintLayout, boolean z9) {
        int childCount = constraintLayout.getChildCount();
        HashSet hashSet = new HashSet(this.f2770c.keySet());
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            int id = childAt.getId();
            if (!this.f2770c.containsKey(Integer.valueOf(id))) {
                Log.w("ConstraintSet", "id unknown " + n0.a.a(childAt));
            } else if (this.f2769b && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            } else {
                if (id != -1) {
                    if (this.f2770c.containsKey(Integer.valueOf(id))) {
                        hashSet.remove(Integer.valueOf(id));
                        a aVar = this.f2770c.get(Integer.valueOf(id));
                        if (childAt instanceof androidx.constraintlayout.widget.a) {
                            aVar.f2774d.f2785d0 = 1;
                        }
                        int i11 = aVar.f2774d.f2785d0;
                        if (i11 != -1 && i11 == 1) {
                            androidx.constraintlayout.widget.a aVar2 = (androidx.constraintlayout.widget.a) childAt;
                            aVar2.setId(id);
                            aVar2.setType(aVar.f2774d.f2781b0);
                            aVar2.setMargin(aVar.f2774d.f2783c0);
                            aVar2.setAllowsGoneWidget(aVar.f2774d.f2797j0);
                            b bVar = aVar.f2774d;
                            int[] iArr = bVar.f2787e0;
                            if (iArr != null) {
                                aVar2.setReferencedIds(iArr);
                            } else {
                                String str = bVar.f2789f0;
                                if (str != null) {
                                    bVar.f2787e0 = i(aVar2, str);
                                    aVar2.setReferencedIds(aVar.f2774d.f2787e0);
                                }
                            }
                        }
                        ConstraintLayout.b bVar2 = (ConstraintLayout.b) childAt.getLayoutParams();
                        bVar2.a();
                        aVar.d(bVar2);
                        if (z9) {
                            androidx.constraintlayout.widget.b.c(childAt, aVar.f2776f);
                        }
                        childAt.setLayoutParams(bVar2);
                        d dVar = aVar.f2772b;
                        if (dVar.f2824c == 0) {
                            childAt.setVisibility(dVar.f2823b);
                        }
                        childAt.setAlpha(aVar.f2772b.f2825d);
                        childAt.setRotation(aVar.f2775e.f2829b);
                        childAt.setRotationX(aVar.f2775e.f2830c);
                        childAt.setRotationY(aVar.f2775e.f2831d);
                        childAt.setScaleX(aVar.f2775e.f2832e);
                        childAt.setScaleY(aVar.f2775e.f2833f);
                        if (!Float.isNaN(aVar.f2775e.f2834g)) {
                            childAt.setPivotX(aVar.f2775e.f2834g);
                        }
                        if (!Float.isNaN(aVar.f2775e.f2835h)) {
                            childAt.setPivotY(aVar.f2775e.f2835h);
                        }
                        childAt.setTranslationX(aVar.f2775e.f2836i);
                        childAt.setTranslationY(aVar.f2775e.f2837j);
                        childAt.setTranslationZ(aVar.f2775e.f2838k);
                        C0026e c0026e = aVar.f2775e;
                        if (c0026e.f2839l) {
                            childAt.setElevation(c0026e.f2840m);
                        }
                    } else {
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                }
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            a aVar3 = this.f2770c.get(num);
            int i12 = aVar3.f2774d.f2785d0;
            if (i12 != -1 && i12 == 1) {
                androidx.constraintlayout.widget.a aVar4 = new androidx.constraintlayout.widget.a(constraintLayout.getContext());
                aVar4.setId(num.intValue());
                b bVar3 = aVar3.f2774d;
                int[] iArr2 = bVar3.f2787e0;
                if (iArr2 != null) {
                    aVar4.setReferencedIds(iArr2);
                } else {
                    String str2 = bVar3.f2789f0;
                    if (str2 != null) {
                        bVar3.f2787e0 = i(aVar4, str2);
                        aVar4.setReferencedIds(aVar3.f2774d.f2787e0);
                    }
                }
                aVar4.setType(aVar3.f2774d.f2781b0);
                aVar4.setMargin(aVar3.f2774d.f2783c0);
                ConstraintLayout.b generateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                aVar4.m();
                aVar3.d(generateDefaultLayoutParams);
                constraintLayout.addView(aVar4, generateDefaultLayoutParams);
            }
            if (aVar3.f2774d.f2778a) {
                View hVar = new h(constraintLayout.getContext());
                hVar.setId(num.intValue());
                ConstraintLayout.b generateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                aVar3.d(generateDefaultLayoutParams2);
                constraintLayout.addView(hVar, generateDefaultLayoutParams2);
            }
        }
    }

    public void e(Context context, int i10) {
        f((ConstraintLayout) LayoutInflater.from(context).inflate(i10, (ViewGroup) null));
    }

    public void f(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f2770c.clear();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f2769b && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f2770c.containsKey(Integer.valueOf(id))) {
                this.f2770c.put(Integer.valueOf(id), new a());
            }
            a aVar = this.f2770c.get(Integer.valueOf(id));
            aVar.f2776f = androidx.constraintlayout.widget.b.a(this.f2768a, childAt);
            aVar.f(id, bVar);
            aVar.f2772b.f2823b = childAt.getVisibility();
            aVar.f2772b.f2825d = childAt.getAlpha();
            aVar.f2775e.f2829b = childAt.getRotation();
            aVar.f2775e.f2830c = childAt.getRotationX();
            aVar.f2775e.f2831d = childAt.getRotationY();
            aVar.f2775e.f2832e = childAt.getScaleX();
            aVar.f2775e.f2833f = childAt.getScaleY();
            float pivotX = childAt.getPivotX();
            float pivotY = childAt.getPivotY();
            if (pivotX != 0.0d || pivotY != 0.0d) {
                C0026e c0026e = aVar.f2775e;
                c0026e.f2834g = pivotX;
                c0026e.f2835h = pivotY;
            }
            aVar.f2775e.f2836i = childAt.getTranslationX();
            aVar.f2775e.f2837j = childAt.getTranslationY();
            aVar.f2775e.f2838k = childAt.getTranslationZ();
            C0026e c0026e2 = aVar.f2775e;
            if (c0026e2.f2839l) {
                c0026e2.f2840m = childAt.getElevation();
            }
            if (childAt instanceof androidx.constraintlayout.widget.a) {
                androidx.constraintlayout.widget.a aVar2 = (androidx.constraintlayout.widget.a) childAt;
                aVar.f2774d.f2797j0 = aVar2.n();
                aVar.f2774d.f2787e0 = aVar2.getReferencedIds();
                aVar.f2774d.f2781b0 = aVar2.getType();
                aVar.f2774d.f2783c0 = aVar2.getMargin();
            }
        }
    }

    public void g(f fVar) {
        int childCount = fVar.getChildCount();
        this.f2770c.clear();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = fVar.getChildAt(i10);
            f.a aVar = (f.a) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f2769b && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f2770c.containsKey(Integer.valueOf(id))) {
                this.f2770c.put(Integer.valueOf(id), new a());
            }
            a aVar2 = this.f2770c.get(Integer.valueOf(id));
            if (childAt instanceof androidx.constraintlayout.widget.c) {
                aVar2.h((androidx.constraintlayout.widget.c) childAt, id, aVar);
            }
            aVar2.g(id, aVar);
        }
    }

    public void h(int i10, int i11, int i12, float f10) {
        b bVar = k(i10).f2774d;
        bVar.f2811x = i11;
        bVar.f2812y = i12;
        bVar.f2813z = f10;
    }

    public void l(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                    continue;
                } else if (eventType != 2) {
                    continue;
                } else {
                    String name = xml.getName();
                    a j10 = j(context, Xml.asAttributeSet(xml));
                    if (name.equalsIgnoreCase("Guideline")) {
                        j10.f2774d.f2778a = true;
                    }
                    this.f2770c.put(Integer.valueOf(j10.f2771a), j10);
                    continue;
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x0179, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m(Context context, XmlPullParser xmlPullParser) {
        a j10;
        try {
            int eventType = xmlPullParser.getEventType();
            a aVar = null;
            while (eventType != 1) {
                if (eventType != 0) {
                    char c10 = 3;
                    if (eventType == 2) {
                        String name = xmlPullParser.getName();
                        switch (name.hashCode()) {
                            case -2025855158:
                                if (name.equals("Layout")) {
                                    c10 = 5;
                                    break;
                                }
                                c10 = 65535;
                                break;
                            case -1984451626:
                                if (name.equals("Motion")) {
                                    c10 = 6;
                                    break;
                                }
                                c10 = 65535;
                                break;
                            case -1269513683:
                                if (name.equals("PropertySet")) {
                                    break;
                                }
                                c10 = 65535;
                                break;
                            case -1238332596:
                                if (name.equals("Transform")) {
                                    c10 = 4;
                                    break;
                                }
                                c10 = 65535;
                                break;
                            case -71750448:
                                if (name.equals("Guideline")) {
                                    c10 = 1;
                                    break;
                                }
                                c10 = 65535;
                                break;
                            case 1331510167:
                                if (name.equals("Barrier")) {
                                    c10 = 2;
                                    break;
                                }
                                c10 = 65535;
                                break;
                            case 1791837707:
                                if (name.equals("CustomAttribute")) {
                                    c10 = 7;
                                    break;
                                }
                                c10 = 65535;
                                break;
                            case 1803088381:
                                if (name.equals("Constraint")) {
                                    c10 = 0;
                                    break;
                                }
                                c10 = 65535;
                                break;
                            default:
                                c10 = 65535;
                                break;
                        }
                        switch (c10) {
                            case 0:
                                j10 = j(context, Xml.asAttributeSet(xmlPullParser));
                                aVar = j10;
                                break;
                            case 1:
                                j10 = j(context, Xml.asAttributeSet(xmlPullParser));
                                b bVar = j10.f2774d;
                                bVar.f2778a = true;
                                bVar.f2780b = true;
                                aVar = j10;
                                break;
                            case 2:
                                j10 = j(context, Xml.asAttributeSet(xmlPullParser));
                                j10.f2774d.f2785d0 = 1;
                                aVar = j10;
                                break;
                            case 3:
                                if (aVar == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVar.f2772b.b(context, Xml.asAttributeSet(xmlPullParser));
                                break;
                            case 4:
                                if (aVar == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVar.f2775e.b(context, Xml.asAttributeSet(xmlPullParser));
                                break;
                            case 5:
                                if (aVar == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVar.f2774d.b(context, Xml.asAttributeSet(xmlPullParser));
                                break;
                            case 6:
                                if (aVar == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                aVar.f2773c.b(context, Xml.asAttributeSet(xmlPullParser));
                                break;
                            case 7:
                                if (aVar == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                }
                                androidx.constraintlayout.widget.b.b(context, xmlPullParser, aVar.f2776f);
                                break;
                        }
                    } else if (eventType != 3) {
                        continue;
                    } else {
                        String name2 = xmlPullParser.getName();
                        if ("ConstraintSet".equals(name2)) {
                            return;
                        }
                        if (name2.equalsIgnoreCase("Constraint")) {
                            this.f2770c.put(Integer.valueOf(aVar.f2771a), aVar);
                            aVar = null;
                        }
                    }
                } else {
                    xmlPullParser.getName();
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }
}
