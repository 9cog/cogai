package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;
import x0.n;
/* loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.o implements RecyclerView.z.b {
    private BitSet B;
    private boolean G;
    private boolean H;
    private e I;
    private int J;
    private int[] O;

    /* renamed from: t  reason: collision with root package name */
    f[] f4954t;

    /* renamed from: u  reason: collision with root package name */
    i f4955u;

    /* renamed from: v  reason: collision with root package name */
    i f4956v;

    /* renamed from: w  reason: collision with root package name */
    private int f4957w;

    /* renamed from: x  reason: collision with root package name */
    private int f4958x;

    /* renamed from: y  reason: collision with root package name */
    private final androidx.recyclerview.widget.f f4959y;

    /* renamed from: s  reason: collision with root package name */
    private int f4953s = -1;

    /* renamed from: z  reason: collision with root package name */
    boolean f4960z = false;
    boolean A = false;
    int C = -1;
    int D = Integer.MIN_VALUE;
    d E = new d();
    private int F = 2;
    private final Rect K = new Rect();
    private final b L = new b();
    private boolean M = false;
    private boolean N = true;
    private final Runnable P = new a();

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.Y1();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b {

        /* renamed from: a  reason: collision with root package name */
        int f4962a;

        /* renamed from: b  reason: collision with root package name */
        int f4963b;

        /* renamed from: c  reason: collision with root package name */
        boolean f4964c;

        /* renamed from: d  reason: collision with root package name */
        boolean f4965d;

        /* renamed from: e  reason: collision with root package name */
        boolean f4966e;

        /* renamed from: f  reason: collision with root package name */
        int[] f4967f;

        b() {
            c();
        }

        void a() {
            this.f4963b = this.f4964c ? StaggeredGridLayoutManager.this.f4955u.i() : StaggeredGridLayoutManager.this.f4955u.m();
        }

        void b(int i10) {
            this.f4963b = this.f4964c ? StaggeredGridLayoutManager.this.f4955u.i() - i10 : StaggeredGridLayoutManager.this.f4955u.m() + i10;
        }

        void c() {
            this.f4962a = -1;
            this.f4963b = Integer.MIN_VALUE;
            this.f4964c = false;
            this.f4965d = false;
            this.f4966e = false;
            int[] iArr = this.f4967f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        void d(f[] fVarArr) {
            int length = fVarArr.length;
            int[] iArr = this.f4967f;
            if (iArr == null || iArr.length < length) {
                this.f4967f = new int[StaggeredGridLayoutManager.this.f4954t.length];
            }
            for (int i10 = 0; i10 < length; i10++) {
                this.f4967f[i10] = fVarArr[i10].p(Integer.MIN_VALUE);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class c extends RecyclerView.p {

        /* renamed from: e  reason: collision with root package name */
        f f4969e;

        /* renamed from: f  reason: collision with root package name */
        boolean f4970f;

        public c(int i10, int i11) {
            super(i10, i11);
        }

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public final int e() {
            f fVar = this.f4969e;
            if (fVar == null) {
                return -1;
            }
            return fVar.f4991e;
        }

        public boolean f() {
            return this.f4970f;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        int[] f4971a;

        /* renamed from: b  reason: collision with root package name */
        List<a> f4972b;

        /* JADX INFO: Access modifiers changed from: package-private */
        @SuppressLint({"BanParcelableUsage"})
        /* loaded from: classes.dex */
        public static class a implements Parcelable {
            public static final Parcelable.Creator<a> CREATOR = new C0062a();

            /* renamed from: e  reason: collision with root package name */
            int f4973e;

            /* renamed from: f  reason: collision with root package name */
            int f4974f;

            /* renamed from: g  reason: collision with root package name */
            int[] f4975g;

            /* renamed from: h  reason: collision with root package name */
            boolean f4976h;

            /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            static class C0062a implements Parcelable.Creator<a> {
                C0062a() {
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: a */
                public a createFromParcel(Parcel parcel) {
                    return new a(parcel);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: b */
                public a[] newArray(int i10) {
                    return new a[i10];
                }
            }

            a() {
            }

            a(Parcel parcel) {
                this.f4973e = parcel.readInt();
                this.f4974f = parcel.readInt();
                this.f4976h = parcel.readInt() == 1;
                int readInt = parcel.readInt();
                if (readInt > 0) {
                    int[] iArr = new int[readInt];
                    this.f4975g = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            int a(int i10) {
                int[] iArr = this.f4975g;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i10];
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.f4973e + ", mGapDir=" + this.f4974f + ", mHasUnwantedGapAfter=" + this.f4976h + ", mGapPerSpan=" + Arrays.toString(this.f4975g) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i10) {
                parcel.writeInt(this.f4973e);
                parcel.writeInt(this.f4974f);
                parcel.writeInt(this.f4976h ? 1 : 0);
                int[] iArr = this.f4975g;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                    return;
                }
                parcel.writeInt(iArr.length);
                parcel.writeIntArray(this.f4975g);
            }
        }

        d() {
        }

        private int i(int i10) {
            if (this.f4972b == null) {
                return -1;
            }
            a f10 = f(i10);
            if (f10 != null) {
                this.f4972b.remove(f10);
            }
            int size = this.f4972b.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    i11 = -1;
                    break;
                } else if (this.f4972b.get(i11).f4973e >= i10) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 != -1) {
                this.f4972b.remove(i11);
                return this.f4972b.get(i11).f4973e;
            }
            return -1;
        }

        private void l(int i10, int i11) {
            List<a> list = this.f4972b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f4972b.get(size);
                int i12 = aVar.f4973e;
                if (i12 >= i10) {
                    aVar.f4973e = i12 + i11;
                }
            }
        }

        private void m(int i10, int i11) {
            List<a> list = this.f4972b;
            if (list == null) {
                return;
            }
            int i12 = i10 + i11;
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f4972b.get(size);
                int i13 = aVar.f4973e;
                if (i13 >= i10) {
                    if (i13 < i12) {
                        this.f4972b.remove(size);
                    } else {
                        aVar.f4973e = i13 - i11;
                    }
                }
            }
        }

        public void a(a aVar) {
            if (this.f4972b == null) {
                this.f4972b = new ArrayList();
            }
            int size = this.f4972b.size();
            for (int i10 = 0; i10 < size; i10++) {
                a aVar2 = this.f4972b.get(i10);
                if (aVar2.f4973e == aVar.f4973e) {
                    this.f4972b.remove(i10);
                }
                if (aVar2.f4973e >= aVar.f4973e) {
                    this.f4972b.add(i10, aVar);
                    return;
                }
            }
            this.f4972b.add(aVar);
        }

        void b() {
            int[] iArr = this.f4971a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f4972b = null;
        }

        void c(int i10) {
            int[] iArr = this.f4971a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i10, 10) + 1];
                this.f4971a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i10 >= iArr.length) {
                int[] iArr3 = new int[o(i10)];
                this.f4971a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f4971a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        int d(int i10) {
            List<a> list = this.f4972b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (this.f4972b.get(size).f4973e >= i10) {
                        this.f4972b.remove(size);
                    }
                }
            }
            return h(i10);
        }

        public a e(int i10, int i11, int i12, boolean z9) {
            List<a> list = this.f4972b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i13 = 0; i13 < size; i13++) {
                a aVar = this.f4972b.get(i13);
                int i14 = aVar.f4973e;
                if (i14 >= i11) {
                    return null;
                }
                if (i14 >= i10 && (i12 == 0 || aVar.f4974f == i12 || (z9 && aVar.f4976h))) {
                    return aVar;
                }
            }
            return null;
        }

        public a f(int i10) {
            List<a> list = this.f4972b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f4972b.get(size);
                if (aVar.f4973e == i10) {
                    return aVar;
                }
            }
            return null;
        }

        int g(int i10) {
            int[] iArr = this.f4971a;
            if (iArr == null || i10 >= iArr.length) {
                return -1;
            }
            return iArr[i10];
        }

        int h(int i10) {
            int[] iArr = this.f4971a;
            if (iArr != null && i10 < iArr.length) {
                int i11 = i(i10);
                if (i11 == -1) {
                    int[] iArr2 = this.f4971a;
                    Arrays.fill(iArr2, i10, iArr2.length, -1);
                    return this.f4971a.length;
                }
                int i12 = i11 + 1;
                Arrays.fill(this.f4971a, i10, i12, -1);
                return i12;
            }
            return -1;
        }

        void j(int i10, int i11) {
            int[] iArr = this.f4971a;
            if (iArr == null || i10 >= iArr.length) {
                return;
            }
            int i12 = i10 + i11;
            c(i12);
            int[] iArr2 = this.f4971a;
            System.arraycopy(iArr2, i10, iArr2, i12, (iArr2.length - i10) - i11);
            Arrays.fill(this.f4971a, i10, i12, -1);
            l(i10, i11);
        }

        void k(int i10, int i11) {
            int[] iArr = this.f4971a;
            if (iArr == null || i10 >= iArr.length) {
                return;
            }
            int i12 = i10 + i11;
            c(i12);
            int[] iArr2 = this.f4971a;
            System.arraycopy(iArr2, i12, iArr2, i10, (iArr2.length - i10) - i11);
            int[] iArr3 = this.f4971a;
            Arrays.fill(iArr3, iArr3.length - i11, iArr3.length, -1);
            m(i10, i11);
        }

        void n(int i10, f fVar) {
            c(i10);
            this.f4971a[i10] = fVar.f4991e;
        }

        int o(int i10) {
            int length = this.f4971a.length;
            while (length <= i10) {
                length *= 2;
            }
            return length;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    /* loaded from: classes.dex */
    public static class e implements Parcelable {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* renamed from: e  reason: collision with root package name */
        int f4977e;

        /* renamed from: f  reason: collision with root package name */
        int f4978f;

        /* renamed from: g  reason: collision with root package name */
        int f4979g;

        /* renamed from: h  reason: collision with root package name */
        int[] f4980h;

        /* renamed from: i  reason: collision with root package name */
        int f4981i;

        /* renamed from: j  reason: collision with root package name */
        int[] f4982j;

        /* renamed from: k  reason: collision with root package name */
        List<d.a> f4983k;

        /* renamed from: l  reason: collision with root package name */
        boolean f4984l;

        /* renamed from: m  reason: collision with root package name */
        boolean f4985m;

        /* renamed from: n  reason: collision with root package name */
        boolean f4986n;

        /* loaded from: classes.dex */
        static class a implements Parcelable.Creator<e> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public e[] newArray(int i10) {
                return new e[i10];
            }
        }

        public e() {
        }

        e(Parcel parcel) {
            this.f4977e = parcel.readInt();
            this.f4978f = parcel.readInt();
            int readInt = parcel.readInt();
            this.f4979g = readInt;
            if (readInt > 0) {
                int[] iArr = new int[readInt];
                this.f4980h = iArr;
                parcel.readIntArray(iArr);
            }
            int readInt2 = parcel.readInt();
            this.f4981i = readInt2;
            if (readInt2 > 0) {
                int[] iArr2 = new int[readInt2];
                this.f4982j = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.f4984l = parcel.readInt() == 1;
            this.f4985m = parcel.readInt() == 1;
            this.f4986n = parcel.readInt() == 1;
            this.f4983k = parcel.readArrayList(d.a.class.getClassLoader());
        }

        public e(e eVar) {
            this.f4979g = eVar.f4979g;
            this.f4977e = eVar.f4977e;
            this.f4978f = eVar.f4978f;
            this.f4980h = eVar.f4980h;
            this.f4981i = eVar.f4981i;
            this.f4982j = eVar.f4982j;
            this.f4984l = eVar.f4984l;
            this.f4985m = eVar.f4985m;
            this.f4986n = eVar.f4986n;
            this.f4983k = eVar.f4983k;
        }

        void a() {
            this.f4980h = null;
            this.f4979g = 0;
            this.f4977e = -1;
            this.f4978f = -1;
        }

        void b() {
            this.f4980h = null;
            this.f4979g = 0;
            this.f4981i = 0;
            this.f4982j = null;
            this.f4983k = null;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f4977e);
            parcel.writeInt(this.f4978f);
            parcel.writeInt(this.f4979g);
            if (this.f4979g > 0) {
                parcel.writeIntArray(this.f4980h);
            }
            parcel.writeInt(this.f4981i);
            if (this.f4981i > 0) {
                parcel.writeIntArray(this.f4982j);
            }
            parcel.writeInt(this.f4984l ? 1 : 0);
            parcel.writeInt(this.f4985m ? 1 : 0);
            parcel.writeInt(this.f4986n ? 1 : 0);
            parcel.writeList(this.f4983k);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class f {

        /* renamed from: a  reason: collision with root package name */
        ArrayList<View> f4987a = new ArrayList<>();

        /* renamed from: b  reason: collision with root package name */
        int f4988b = Integer.MIN_VALUE;

        /* renamed from: c  reason: collision with root package name */
        int f4989c = Integer.MIN_VALUE;

        /* renamed from: d  reason: collision with root package name */
        int f4990d = 0;

        /* renamed from: e  reason: collision with root package name */
        final int f4991e;

        f(int i10) {
            this.f4991e = i10;
        }

        void a(View view) {
            c n10 = n(view);
            n10.f4969e = this;
            this.f4987a.add(view);
            this.f4989c = Integer.MIN_VALUE;
            if (this.f4987a.size() == 1) {
                this.f4988b = Integer.MIN_VALUE;
            }
            if (n10.c() || n10.b()) {
                this.f4990d += StaggeredGridLayoutManager.this.f4955u.e(view);
            }
        }

        void b(boolean z9, int i10) {
            int l10 = z9 ? l(Integer.MIN_VALUE) : p(Integer.MIN_VALUE);
            e();
            if (l10 == Integer.MIN_VALUE) {
                return;
            }
            if (!z9 || l10 >= StaggeredGridLayoutManager.this.f4955u.i()) {
                if (z9 || l10 <= StaggeredGridLayoutManager.this.f4955u.m()) {
                    if (i10 != Integer.MIN_VALUE) {
                        l10 += i10;
                    }
                    this.f4989c = l10;
                    this.f4988b = l10;
                }
            }
        }

        void c() {
            d.a f10;
            ArrayList<View> arrayList = this.f4987a;
            View view = arrayList.get(arrayList.size() - 1);
            c n10 = n(view);
            this.f4989c = StaggeredGridLayoutManager.this.f4955u.d(view);
            if (n10.f4970f && (f10 = StaggeredGridLayoutManager.this.E.f(n10.a())) != null && f10.f4974f == 1) {
                this.f4989c += f10.a(this.f4991e);
            }
        }

        void d() {
            d.a f10;
            View view = this.f4987a.get(0);
            c n10 = n(view);
            this.f4988b = StaggeredGridLayoutManager.this.f4955u.g(view);
            if (n10.f4970f && (f10 = StaggeredGridLayoutManager.this.E.f(n10.a())) != null && f10.f4974f == -1) {
                this.f4988b -= f10.a(this.f4991e);
            }
        }

        void e() {
            this.f4987a.clear();
            q();
            this.f4990d = 0;
        }

        public int f() {
            int i10;
            int size;
            if (StaggeredGridLayoutManager.this.f4960z) {
                i10 = this.f4987a.size() - 1;
                size = -1;
            } else {
                i10 = 0;
                size = this.f4987a.size();
            }
            return i(i10, size, true);
        }

        public int g() {
            int size;
            int i10;
            if (StaggeredGridLayoutManager.this.f4960z) {
                size = 0;
                i10 = this.f4987a.size();
            } else {
                size = this.f4987a.size() - 1;
                i10 = -1;
            }
            return i(size, i10, true);
        }

        int h(int i10, int i11, boolean z9, boolean z10, boolean z11) {
            int m10 = StaggeredGridLayoutManager.this.f4955u.m();
            int i12 = StaggeredGridLayoutManager.this.f4955u.i();
            int i13 = i11 > i10 ? 1 : -1;
            while (i10 != i11) {
                View view = this.f4987a.get(i10);
                int g10 = StaggeredGridLayoutManager.this.f4955u.g(view);
                int d10 = StaggeredGridLayoutManager.this.f4955u.d(view);
                boolean z12 = false;
                boolean z13 = !z11 ? g10 >= i12 : g10 > i12;
                if (!z11 ? d10 > m10 : d10 >= m10) {
                    z12 = true;
                }
                if (z13 && z12) {
                    if (!z9 || !z10) {
                        if (!z10 && g10 >= m10 && d10 <= i12) {
                        }
                        return StaggeredGridLayoutManager.this.n0(view);
                    } else if (g10 >= m10 && d10 <= i12) {
                        return StaggeredGridLayoutManager.this.n0(view);
                    }
                }
                i10 += i13;
            }
            return -1;
        }

        int i(int i10, int i11, boolean z9) {
            return h(i10, i11, false, false, z9);
        }

        public int j() {
            return this.f4990d;
        }

        int k() {
            int i10 = this.f4989c;
            if (i10 != Integer.MIN_VALUE) {
                return i10;
            }
            c();
            return this.f4989c;
        }

        int l(int i10) {
            int i11 = this.f4989c;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f4987a.size() == 0) {
                return i10;
            }
            c();
            return this.f4989c;
        }

        public View m(int i10, int i11) {
            View view = null;
            if (i11 != -1) {
                int size = this.f4987a.size() - 1;
                while (size >= 0) {
                    View view2 = this.f4987a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.f4960z && staggeredGridLayoutManager.n0(view2) >= i10) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.f4960z && staggeredGridLayoutManager2.n0(view2) <= i10) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
            } else {
                int size2 = this.f4987a.size();
                int i12 = 0;
                while (i12 < size2) {
                    View view3 = this.f4987a.get(i12);
                    StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager3.f4960z && staggeredGridLayoutManager3.n0(view3) <= i10) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager4.f4960z && staggeredGridLayoutManager4.n0(view3) >= i10) || !view3.hasFocusable()) {
                        break;
                    }
                    i12++;
                    view = view3;
                }
            }
            return view;
        }

        c n(View view) {
            return (c) view.getLayoutParams();
        }

        int o() {
            int i10 = this.f4988b;
            if (i10 != Integer.MIN_VALUE) {
                return i10;
            }
            d();
            return this.f4988b;
        }

        int p(int i10) {
            int i11 = this.f4988b;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f4987a.size() == 0) {
                return i10;
            }
            d();
            return this.f4988b;
        }

        void q() {
            this.f4988b = Integer.MIN_VALUE;
            this.f4989c = Integer.MIN_VALUE;
        }

        void r(int i10) {
            int i11 = this.f4988b;
            if (i11 != Integer.MIN_VALUE) {
                this.f4988b = i11 + i10;
            }
            int i12 = this.f4989c;
            if (i12 != Integer.MIN_VALUE) {
                this.f4989c = i12 + i10;
            }
        }

        void s() {
            int size = this.f4987a.size();
            View remove = this.f4987a.remove(size - 1);
            c n10 = n(remove);
            n10.f4969e = null;
            if (n10.c() || n10.b()) {
                this.f4990d -= StaggeredGridLayoutManager.this.f4955u.e(remove);
            }
            if (size == 1) {
                this.f4988b = Integer.MIN_VALUE;
            }
            this.f4989c = Integer.MIN_VALUE;
        }

        void t() {
            View remove = this.f4987a.remove(0);
            c n10 = n(remove);
            n10.f4969e = null;
            if (this.f4987a.size() == 0) {
                this.f4989c = Integer.MIN_VALUE;
            }
            if (n10.c() || n10.b()) {
                this.f4990d -= StaggeredGridLayoutManager.this.f4955u.e(remove);
            }
            this.f4988b = Integer.MIN_VALUE;
        }

        void u(View view) {
            c n10 = n(view);
            n10.f4969e = this;
            this.f4987a.add(0, view);
            this.f4988b = Integer.MIN_VALUE;
            if (this.f4987a.size() == 1) {
                this.f4989c = Integer.MIN_VALUE;
            }
            if (n10.c() || n10.b()) {
                this.f4990d += StaggeredGridLayoutManager.this.f4955u.e(view);
            }
        }

        void v(int i10) {
            this.f4988b = i10;
            this.f4989c = i10;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        RecyclerView.o.d o02 = RecyclerView.o.o0(context, attributeSet, i10, i11);
        N2(o02.f4914a);
        P2(o02.f4915b);
        O2(o02.f4916c);
        this.f4959y = new androidx.recyclerview.widget.f();
        g2();
    }

    private void A2(View view, int i10, int i11, boolean z9) {
        o(view, this.K);
        c cVar = (c) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
        Rect rect = this.K;
        int X2 = X2(i10, i12 + rect.left, ((ViewGroup.MarginLayoutParams) cVar).rightMargin + rect.right);
        int i13 = ((ViewGroup.MarginLayoutParams) cVar).topMargin;
        Rect rect2 = this.K;
        int X22 = X2(i11, i13 + rect2.top, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin + rect2.bottom);
        if (z9 ? N1(view, X2, X22, cVar) : L1(view, X2, X22, cVar)) {
            view.measure(X2, X22);
        }
    }

    private void B2(View view, c cVar, boolean z9) {
        int P;
        int P2;
        if (cVar.f4970f) {
            if (this.f4957w != 1) {
                A2(view, RecyclerView.o.P(u0(), v0(), j0() + k0(), ((ViewGroup.MarginLayoutParams) cVar).width, true), this.J, z9);
                return;
            }
            P = this.J;
        } else if (this.f4957w != 1) {
            P = RecyclerView.o.P(u0(), v0(), j0() + k0(), ((ViewGroup.MarginLayoutParams) cVar).width, true);
            P2 = RecyclerView.o.P(this.f4958x, c0(), 0, ((ViewGroup.MarginLayoutParams) cVar).height, false);
            A2(view, P, P2, z9);
        } else {
            P = RecyclerView.o.P(this.f4958x, v0(), 0, ((ViewGroup.MarginLayoutParams) cVar).width, false);
        }
        P2 = RecyclerView.o.P(b0(), c0(), m0() + h0(), ((ViewGroup.MarginLayoutParams) cVar).height, true);
        A2(view, P, P2, z9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:87:0x014b, code lost:
        if (Y1() != false) goto L83;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void C2(RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z9) {
        e eVar;
        b bVar = this.L;
        if (!(this.I == null && this.C == -1) && a0Var.b() == 0) {
            q1(vVar);
            bVar.c();
            return;
        }
        boolean z10 = true;
        boolean z11 = (bVar.f4966e && this.C == -1 && this.I == null) ? false : true;
        if (z11) {
            bVar.c();
            if (this.I != null) {
                T1(bVar);
            } else {
                K2();
                bVar.f4964c = this.A;
            }
            T2(a0Var, bVar);
            bVar.f4966e = true;
        }
        if (this.I == null && this.C == -1 && (bVar.f4964c != this.G || z2() != this.H)) {
            this.E.b();
            bVar.f4965d = true;
        }
        if (O() > 0 && ((eVar = this.I) == null || eVar.f4979g < 1)) {
            if (bVar.f4965d) {
                for (int i10 = 0; i10 < this.f4953s; i10++) {
                    this.f4954t[i10].e();
                    int i11 = bVar.f4963b;
                    if (i11 != Integer.MIN_VALUE) {
                        this.f4954t[i10].v(i11);
                    }
                }
            } else if (z11 || this.L.f4967f == null) {
                for (int i12 = 0; i12 < this.f4953s; i12++) {
                    this.f4954t[i12].b(this.A, bVar.f4963b);
                }
                this.L.d(this.f4954t);
            } else {
                for (int i13 = 0; i13 < this.f4953s; i13++) {
                    f fVar = this.f4954t[i13];
                    fVar.e();
                    fVar.v(this.L.f4967f[i13]);
                }
            }
        }
        B(vVar);
        this.f4959y.f5107a = false;
        this.M = false;
        V2(this.f4956v.n());
        U2(bVar.f4962a, a0Var);
        if (bVar.f4964c) {
            M2(-1);
            h2(vVar, this.f4959y, a0Var);
            M2(1);
        } else {
            M2(1);
            h2(vVar, this.f4959y, a0Var);
            M2(-1);
        }
        androidx.recyclerview.widget.f fVar2 = this.f4959y;
        fVar2.f5109c = bVar.f4962a + fVar2.f5110d;
        h2(vVar, fVar2, a0Var);
        J2();
        if (O() > 0) {
            if (this.A) {
                n2(vVar, a0Var, true);
                o2(vVar, a0Var, false);
            } else {
                o2(vVar, a0Var, true);
                n2(vVar, a0Var, false);
            }
        }
        if (z9 && !a0Var.e()) {
            if (this.F != 0 && O() > 0 && (this.M || x2() != null)) {
                u1(this.P);
            }
        }
        z10 = false;
        if (a0Var.e()) {
            this.L.c();
        }
        this.G = bVar.f4964c;
        this.H = z2();
        if (z10) {
            this.L.c();
            C2(vVar, a0Var, false);
        }
    }

    private boolean D2(int i10) {
        if (this.f4957w == 0) {
            return (i10 == -1) != this.A;
        }
        return ((i10 == -1) == this.A) == z2();
    }

    private void F2(View view) {
        for (int i10 = this.f4953s - 1; i10 >= 0; i10--) {
            this.f4954t[i10].u(view);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0010, code lost:
        if (r4.f5111e == (-1)) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void G2(RecyclerView.v vVar, androidx.recyclerview.widget.f fVar) {
        int min;
        int min2;
        if (!fVar.f5107a || fVar.f5115i) {
            return;
        }
        if (fVar.f5108b != 0) {
            if (fVar.f5111e == -1) {
                int i10 = fVar.f5112f;
                int s22 = i10 - s2(i10);
                if (s22 >= 0) {
                    min2 = fVar.f5113g - Math.min(s22, fVar.f5108b);
                    H2(vVar, min2);
                    return;
                }
                min2 = fVar.f5113g;
                H2(vVar, min2);
                return;
            }
            int t22 = t2(fVar.f5113g) - fVar.f5113g;
            if (t22 >= 0) {
                min = Math.min(t22, fVar.f5108b) + fVar.f5112f;
                I2(vVar, min);
            }
            min = fVar.f5112f;
            I2(vVar, min);
        }
    }

    private void H2(RecyclerView.v vVar, int i10) {
        for (int O = O() - 1; O >= 0; O--) {
            View N = N(O);
            if (this.f4955u.g(N) < i10 || this.f4955u.q(N) < i10) {
                return;
            }
            c cVar = (c) N.getLayoutParams();
            if (cVar.f4970f) {
                for (int i11 = 0; i11 < this.f4953s; i11++) {
                    if (this.f4954t[i11].f4987a.size() == 1) {
                        return;
                    }
                }
                for (int i12 = 0; i12 < this.f4953s; i12++) {
                    this.f4954t[i12].s();
                }
            } else if (cVar.f4969e.f4987a.size() == 1) {
                return;
            } else {
                cVar.f4969e.s();
            }
            s1(N, vVar);
        }
    }

    private void I2(RecyclerView.v vVar, int i10) {
        while (O() > 0) {
            View N = N(0);
            if (this.f4955u.d(N) > i10 || this.f4955u.p(N) > i10) {
                return;
            }
            c cVar = (c) N.getLayoutParams();
            if (cVar.f4970f) {
                for (int i11 = 0; i11 < this.f4953s; i11++) {
                    if (this.f4954t[i11].f4987a.size() == 1) {
                        return;
                    }
                }
                for (int i12 = 0; i12 < this.f4953s; i12++) {
                    this.f4954t[i12].t();
                }
            } else if (cVar.f4969e.f4987a.size() == 1) {
                return;
            } else {
                cVar.f4969e.t();
            }
            s1(N, vVar);
        }
    }

    private void J2() {
        if (this.f4956v.k() == 1073741824) {
            return;
        }
        float f10 = 0.0f;
        int O = O();
        for (int i10 = 0; i10 < O; i10++) {
            View N = N(i10);
            float e10 = this.f4956v.e(N);
            if (e10 >= f10) {
                if (((c) N.getLayoutParams()).f()) {
                    e10 = (e10 * 1.0f) / this.f4953s;
                }
                f10 = Math.max(f10, e10);
            }
        }
        int i11 = this.f4958x;
        int round = Math.round(f10 * this.f4953s);
        if (this.f4956v.k() == Integer.MIN_VALUE) {
            round = Math.min(round, this.f4956v.n());
        }
        V2(round);
        if (this.f4958x == i11) {
            return;
        }
        for (int i12 = 0; i12 < O; i12++) {
            View N2 = N(i12);
            c cVar = (c) N2.getLayoutParams();
            if (!cVar.f4970f) {
                if (z2() && this.f4957w == 1) {
                    int i13 = this.f4953s;
                    int i14 = cVar.f4969e.f4991e;
                    N2.offsetLeftAndRight(((-((i13 - 1) - i14)) * this.f4958x) - ((-((i13 - 1) - i14)) * i11));
                } else {
                    int i15 = cVar.f4969e.f4991e;
                    int i16 = this.f4957w;
                    int i17 = (this.f4958x * i15) - (i15 * i11);
                    if (i16 == 1) {
                        N2.offsetLeftAndRight(i17);
                    } else {
                        N2.offsetTopAndBottom(i17);
                    }
                }
            }
        }
    }

    private void K2() {
        this.A = (this.f4957w == 1 || !z2()) ? this.f4960z : !this.f4960z;
    }

    private void M2(int i10) {
        androidx.recyclerview.widget.f fVar = this.f4959y;
        fVar.f5111e = i10;
        fVar.f5110d = this.A != (i10 == -1) ? -1 : 1;
    }

    private void Q2(int i10, int i11) {
        for (int i12 = 0; i12 < this.f4953s; i12++) {
            if (!this.f4954t[i12].f4987a.isEmpty()) {
                W2(this.f4954t[i12], i10, i11);
            }
        }
    }

    private boolean R2(RecyclerView.a0 a0Var, b bVar) {
        boolean z9 = this.G;
        int b10 = a0Var.b();
        bVar.f4962a = z9 ? m2(b10) : i2(b10);
        bVar.f4963b = Integer.MIN_VALUE;
        return true;
    }

    private void S1(View view) {
        for (int i10 = this.f4953s - 1; i10 >= 0; i10--) {
            this.f4954t[i10].a(view);
        }
    }

    private void T1(b bVar) {
        boolean z9;
        e eVar = this.I;
        int i10 = eVar.f4979g;
        if (i10 > 0) {
            if (i10 == this.f4953s) {
                for (int i11 = 0; i11 < this.f4953s; i11++) {
                    this.f4954t[i11].e();
                    e eVar2 = this.I;
                    int i12 = eVar2.f4980h[i11];
                    if (i12 != Integer.MIN_VALUE) {
                        i12 += eVar2.f4985m ? this.f4955u.i() : this.f4955u.m();
                    }
                    this.f4954t[i11].v(i12);
                }
            } else {
                eVar.b();
                e eVar3 = this.I;
                eVar3.f4977e = eVar3.f4978f;
            }
        }
        e eVar4 = this.I;
        this.H = eVar4.f4986n;
        O2(eVar4.f4984l);
        K2();
        e eVar5 = this.I;
        int i13 = eVar5.f4977e;
        if (i13 != -1) {
            this.C = i13;
            z9 = eVar5.f4985m;
        } else {
            z9 = this.A;
        }
        bVar.f4964c = z9;
        if (eVar5.f4981i > 1) {
            d dVar = this.E;
            dVar.f4971a = eVar5.f4982j;
            dVar.f4972b = eVar5.f4983k;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void U2(int i10, RecyclerView.a0 a0Var) {
        int i11;
        int i12;
        int c10;
        androidx.recyclerview.widget.f fVar = this.f4959y;
        boolean z9 = false;
        fVar.f5108b = 0;
        fVar.f5109c = i10;
        if (!D0() || (c10 = a0Var.c()) == -1) {
            i11 = 0;
        } else {
            if (this.A != (c10 < i10)) {
                i12 = this.f4955u.n();
                i11 = 0;
                if (R()) {
                    this.f4959y.f5113g = this.f4955u.h() + i11;
                    this.f4959y.f5112f = -i12;
                } else {
                    this.f4959y.f5112f = this.f4955u.m() - i12;
                    this.f4959y.f5113g = this.f4955u.i() + i11;
                }
                androidx.recyclerview.widget.f fVar2 = this.f4959y;
                fVar2.f5114h = false;
                fVar2.f5107a = true;
                if (this.f4955u.k() == 0 && this.f4955u.h() == 0) {
                    z9 = true;
                }
                fVar2.f5115i = z9;
            }
            i11 = this.f4955u.n();
        }
        i12 = 0;
        if (R()) {
        }
        androidx.recyclerview.widget.f fVar22 = this.f4959y;
        fVar22.f5114h = false;
        fVar22.f5107a = true;
        if (this.f4955u.k() == 0) {
            z9 = true;
        }
        fVar22.f5115i = z9;
    }

    private void W1(View view, c cVar, androidx.recyclerview.widget.f fVar) {
        if (fVar.f5111e == 1) {
            if (cVar.f4970f) {
                S1(view);
            } else {
                cVar.f4969e.a(view);
            }
        } else if (cVar.f4970f) {
            F2(view);
        } else {
            cVar.f4969e.u(view);
        }
    }

    private void W2(f fVar, int i10, int i11) {
        int j10 = fVar.j();
        if (i10 == -1) {
            if (fVar.o() + j10 > i11) {
                return;
            }
        } else if (fVar.k() - j10 < i11) {
            return;
        }
        this.B.set(fVar.f4991e, false);
    }

    private int X1(int i10) {
        if (O() == 0) {
            return this.A ? 1 : -1;
        }
        return (i10 < p2()) != this.A ? -1 : 1;
    }

    private int X2(int i10, int i11, int i12) {
        if (i11 == 0 && i12 == 0) {
            return i10;
        }
        int mode = View.MeasureSpec.getMode(i10);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i10) - i11) - i12), mode) : i10;
    }

    private boolean Z1(f fVar) {
        if (this.A) {
            if (fVar.k() < this.f4955u.i()) {
                ArrayList<View> arrayList = fVar.f4987a;
                return !fVar.n(arrayList.get(arrayList.size() - 1)).f4970f;
            }
        } else if (fVar.o() > this.f4955u.m()) {
            return !fVar.n(fVar.f4987a.get(0)).f4970f;
        }
        return false;
    }

    private int a2(RecyclerView.a0 a0Var) {
        if (O() == 0) {
            return 0;
        }
        return l.a(a0Var, this.f4955u, k2(!this.N), j2(!this.N), this, this.N);
    }

    private int b2(RecyclerView.a0 a0Var) {
        if (O() == 0) {
            return 0;
        }
        return l.b(a0Var, this.f4955u, k2(!this.N), j2(!this.N), this, this.N, this.A);
    }

    private int c2(RecyclerView.a0 a0Var) {
        if (O() == 0) {
            return 0;
        }
        return l.c(a0Var, this.f4955u, k2(!this.N), j2(!this.N), this, this.N);
    }

    private int d2(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 17 ? i10 != 33 ? i10 != 66 ? (i10 == 130 && this.f4957w == 1) ? 1 : Integer.MIN_VALUE : this.f4957w == 0 ? 1 : Integer.MIN_VALUE : this.f4957w == 1 ? -1 : Integer.MIN_VALUE : this.f4957w == 0 ? -1 : Integer.MIN_VALUE : (this.f4957w != 1 && z2()) ? -1 : 1 : (this.f4957w != 1 && z2()) ? 1 : -1;
    }

    private d.a e2(int i10) {
        d.a aVar = new d.a();
        aVar.f4975g = new int[this.f4953s];
        for (int i11 = 0; i11 < this.f4953s; i11++) {
            aVar.f4975g[i11] = i10 - this.f4954t[i11].l(i10);
        }
        return aVar;
    }

    private d.a f2(int i10) {
        d.a aVar = new d.a();
        aVar.f4975g = new int[this.f4953s];
        for (int i11 = 0; i11 < this.f4953s; i11++) {
            aVar.f4975g[i11] = this.f4954t[i11].p(i10) - i10;
        }
        return aVar;
    }

    private void g2() {
        this.f4955u = i.b(this, this.f4957w);
        this.f4956v = i.b(this, 1 - this.f4957w);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v7 */
    private int h2(RecyclerView.v vVar, androidx.recyclerview.widget.f fVar, RecyclerView.a0 a0Var) {
        int i10;
        f fVar2;
        int e10;
        int i11;
        int i12;
        int e11;
        RecyclerView.o oVar;
        View view;
        int i13;
        int i14;
        ?? r9 = 0;
        this.B.set(0, this.f4953s, true);
        if (this.f4959y.f5115i) {
            i10 = fVar.f5111e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        } else {
            i10 = fVar.f5111e == 1 ? fVar.f5113g + fVar.f5108b : fVar.f5112f - fVar.f5108b;
        }
        Q2(fVar.f5111e, i10);
        int i15 = this.A ? this.f4955u.i() : this.f4955u.m();
        boolean z9 = false;
        while (fVar.a(a0Var) && (this.f4959y.f5115i || !this.B.isEmpty())) {
            View b10 = fVar.b(vVar);
            c cVar = (c) b10.getLayoutParams();
            int a10 = cVar.a();
            int g10 = this.E.g(a10);
            boolean z10 = g10 == -1;
            if (z10) {
                fVar2 = cVar.f4970f ? this.f4954t[r9] : v2(fVar);
                this.E.n(a10, fVar2);
            } else {
                fVar2 = this.f4954t[g10];
            }
            f fVar3 = fVar2;
            cVar.f4969e = fVar3;
            if (fVar.f5111e == 1) {
                i(b10);
            } else {
                j(b10, r9);
            }
            B2(b10, cVar, r9);
            if (fVar.f5111e == 1) {
                int r22 = cVar.f4970f ? r2(i15) : fVar3.l(i15);
                int e12 = this.f4955u.e(b10) + r22;
                if (z10 && cVar.f4970f) {
                    d.a e22 = e2(r22);
                    e22.f4974f = -1;
                    e22.f4973e = a10;
                    this.E.a(e22);
                }
                i11 = e12;
                e10 = r22;
            } else {
                int u22 = cVar.f4970f ? u2(i15) : fVar3.p(i15);
                e10 = u22 - this.f4955u.e(b10);
                if (z10 && cVar.f4970f) {
                    d.a f22 = f2(u22);
                    f22.f4974f = 1;
                    f22.f4973e = a10;
                    this.E.a(f22);
                }
                i11 = u22;
            }
            if (cVar.f4970f && fVar.f5110d == -1) {
                if (!z10) {
                    if (!(fVar.f5111e == 1 ? U1() : V1())) {
                        d.a f10 = this.E.f(a10);
                        if (f10 != null) {
                            f10.f4976h = true;
                        }
                    }
                }
                this.M = true;
            }
            W1(b10, cVar, fVar);
            if (z2() && this.f4957w == 1) {
                int i16 = cVar.f4970f ? this.f4956v.i() : this.f4956v.i() - (((this.f4953s - 1) - fVar3.f4991e) * this.f4958x);
                e11 = i16;
                i12 = i16 - this.f4956v.e(b10);
            } else {
                int m10 = cVar.f4970f ? this.f4956v.m() : (fVar3.f4991e * this.f4958x) + this.f4956v.m();
                i12 = m10;
                e11 = this.f4956v.e(b10) + m10;
            }
            if (this.f4957w == 1) {
                oVar = this;
                view = b10;
                i13 = i12;
                i12 = e10;
                i14 = e11;
            } else {
                oVar = this;
                view = b10;
                i13 = e10;
                i14 = i11;
                i11 = e11;
            }
            oVar.F0(view, i13, i12, i14, i11);
            if (cVar.f4970f) {
                Q2(this.f4959y.f5111e, i10);
            } else {
                W2(fVar3, this.f4959y.f5111e, i10);
            }
            G2(vVar, this.f4959y);
            if (this.f4959y.f5114h && b10.hasFocusable()) {
                if (cVar.f4970f) {
                    this.B.clear();
                } else {
                    this.B.set(fVar3.f4991e, false);
                    z9 = true;
                    r9 = 0;
                }
            }
            z9 = true;
            r9 = 0;
        }
        if (!z9) {
            G2(vVar, this.f4959y);
        }
        int m11 = this.f4959y.f5111e == -1 ? this.f4955u.m() - u2(this.f4955u.m()) : r2(this.f4955u.i()) - this.f4955u.i();
        if (m11 > 0) {
            return Math.min(fVar.f5108b, m11);
        }
        return 0;
    }

    private int i2(int i10) {
        int O = O();
        for (int i11 = 0; i11 < O; i11++) {
            int n02 = n0(N(i11));
            if (n02 >= 0 && n02 < i10) {
                return n02;
            }
        }
        return 0;
    }

    private int m2(int i10) {
        for (int O = O() - 1; O >= 0; O--) {
            int n02 = n0(N(O));
            if (n02 >= 0 && n02 < i10) {
                return n02;
            }
        }
        return 0;
    }

    private void n2(RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z9) {
        int i10;
        int r22 = r2(Integer.MIN_VALUE);
        if (r22 != Integer.MIN_VALUE && (i10 = this.f4955u.i() - r22) > 0) {
            int i11 = i10 - (-L2(-i10, vVar, a0Var));
            if (!z9 || i11 <= 0) {
                return;
            }
            this.f4955u.r(i11);
        }
    }

    private void o2(RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z9) {
        int m10;
        int u22 = u2(Integer.MAX_VALUE);
        if (u22 != Integer.MAX_VALUE && (m10 = u22 - this.f4955u.m()) > 0) {
            int L2 = m10 - L2(m10, vVar, a0Var);
            if (!z9 || L2 <= 0) {
                return;
            }
            this.f4955u.r(-L2);
        }
    }

    private int r2(int i10) {
        int l10 = this.f4954t[0].l(i10);
        for (int i11 = 1; i11 < this.f4953s; i11++) {
            int l11 = this.f4954t[i11].l(i10);
            if (l11 > l10) {
                l10 = l11;
            }
        }
        return l10;
    }

    private int s2(int i10) {
        int p10 = this.f4954t[0].p(i10);
        for (int i11 = 1; i11 < this.f4953s; i11++) {
            int p11 = this.f4954t[i11].p(i10);
            if (p11 > p10) {
                p10 = p11;
            }
        }
        return p10;
    }

    private int t2(int i10) {
        int l10 = this.f4954t[0].l(i10);
        for (int i11 = 1; i11 < this.f4953s; i11++) {
            int l11 = this.f4954t[i11].l(i10);
            if (l11 < l10) {
                l10 = l11;
            }
        }
        return l10;
    }

    private int u2(int i10) {
        int p10 = this.f4954t[0].p(i10);
        for (int i11 = 1; i11 < this.f4953s; i11++) {
            int p11 = this.f4954t[i11].p(i10);
            if (p11 < p10) {
                p10 = p11;
            }
        }
        return p10;
    }

    private f v2(androidx.recyclerview.widget.f fVar) {
        int i10;
        int i11;
        int i12 = -1;
        if (D2(fVar.f5111e)) {
            i10 = this.f4953s - 1;
            i11 = -1;
        } else {
            i10 = 0;
            i12 = this.f4953s;
            i11 = 1;
        }
        f fVar2 = null;
        if (fVar.f5111e == 1) {
            int i13 = Integer.MAX_VALUE;
            int m10 = this.f4955u.m();
            while (i10 != i12) {
                f fVar3 = this.f4954t[i10];
                int l10 = fVar3.l(m10);
                if (l10 < i13) {
                    fVar2 = fVar3;
                    i13 = l10;
                }
                i10 += i11;
            }
            return fVar2;
        }
        int i14 = Integer.MIN_VALUE;
        int i15 = this.f4955u.i();
        while (i10 != i12) {
            f fVar4 = this.f4954t[i10];
            int p10 = fVar4.p(i15);
            if (p10 > i14) {
                fVar2 = fVar4;
                i14 = p10;
            }
            i10 += i11;
        }
        return fVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0043 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void w2(int i10, int i11, int i12) {
        int i13;
        int i14;
        int q22 = this.A ? q2() : p2();
        if (i12 != 8) {
            i13 = i10 + i11;
        } else if (i10 >= i11) {
            i13 = i10 + 1;
            i14 = i11;
            this.E.h(i14);
            if (i12 != 1) {
                this.E.j(i10, i11);
            } else if (i12 == 2) {
                this.E.k(i10, i11);
            } else if (i12 == 8) {
                this.E.k(i10, 1);
                this.E.j(i11, 1);
            }
            if (i13 > q22) {
                return;
            }
            if (i14 <= (this.A ? p2() : q2())) {
                z1();
                return;
            }
            return;
        } else {
            i13 = i11 + 1;
        }
        i14 = i10;
        this.E.h(i14);
        if (i12 != 1) {
        }
        if (i13 > q22) {
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int A(RecyclerView.a0 a0Var) {
        return c2(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int C1(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        return L2(i10, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void D1(int i10) {
        e eVar = this.I;
        if (eVar != null && eVar.f4977e != i10) {
            eVar.a();
        }
        this.C = i10;
        this.D = Integer.MIN_VALUE;
        z1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int E1(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        return L2(i10, vVar, a0Var);
    }

    void E2(int i10, RecyclerView.a0 a0Var) {
        int p22;
        int i11;
        if (i10 > 0) {
            p22 = q2();
            i11 = 1;
        } else {
            p22 = p2();
            i11 = -1;
        }
        this.f4959y.f5107a = true;
        U2(p22, a0Var);
        M2(i11);
        androidx.recyclerview.widget.f fVar = this.f4959y;
        fVar.f5109c = p22 + fVar.f5110d;
        fVar.f5108b = Math.abs(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p I() {
        return this.f4957w == 0 ? new c(-2, -1) : new c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void I0(int i10) {
        super.I0(i10);
        for (int i11 = 0; i11 < this.f4953s; i11++) {
            this.f4954t[i11].r(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void I1(Rect rect, int i10, int i11) {
        int s9;
        int s10;
        int j02 = j0() + k0();
        int m02 = m0() + h0();
        if (this.f4957w == 1) {
            s10 = RecyclerView.o.s(i11, rect.height() + m02, f0());
            s9 = RecyclerView.o.s(i10, (this.f4958x * this.f4953s) + j02, g0());
        } else {
            s9 = RecyclerView.o.s(i10, rect.width() + j02, g0());
            s10 = RecyclerView.o.s(i11, (this.f4958x * this.f4953s) + m02, f0());
        }
        H1(s9, s10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p J(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void J0(int i10) {
        super.J0(i10);
        for (int i11 = 0; i11 < this.f4953s; i11++) {
            this.f4954t[i11].r(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p K(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new c((ViewGroup.MarginLayoutParams) layoutParams) : new c(layoutParams);
    }

    int L2(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (O() == 0 || i10 == 0) {
            return 0;
        }
        E2(i10, a0Var);
        int h22 = h2(vVar, this.f4959y, a0Var);
        if (this.f4959y.f5108b >= h22) {
            i10 = i10 < 0 ? -h22 : h22;
        }
        this.f4955u.r(-i10);
        this.G = this.A;
        androidx.recyclerview.widget.f fVar = this.f4959y;
        fVar.f5108b = 0;
        G2(vVar, fVar);
        return i10;
    }

    public void N2(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        l(null);
        if (i10 == this.f4957w) {
            return;
        }
        this.f4957w = i10;
        i iVar = this.f4955u;
        this.f4955u = this.f4956v;
        this.f4956v = iVar;
        z1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void O0(RecyclerView recyclerView, RecyclerView.v vVar) {
        super.O0(recyclerView, vVar);
        u1(this.P);
        for (int i10 = 0; i10 < this.f4953s; i10++) {
            this.f4954t[i10].e();
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void O1(RecyclerView recyclerView, RecyclerView.a0 a0Var, int i10) {
        g gVar = new g(recyclerView.getContext());
        gVar.p(i10);
        P1(gVar);
    }

    public void O2(boolean z9) {
        l(null);
        e eVar = this.I;
        if (eVar != null && eVar.f4984l != z9) {
            eVar.f4984l = z9;
        }
        this.f4960z = z9;
        z1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public View P0(View view, int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        View G;
        View m10;
        if (O() == 0 || (G = G(view)) == null) {
            return null;
        }
        K2();
        int d22 = d2(i10);
        if (d22 == Integer.MIN_VALUE) {
            return null;
        }
        c cVar = (c) G.getLayoutParams();
        boolean z9 = cVar.f4970f;
        f fVar = cVar.f4969e;
        int q22 = d22 == 1 ? q2() : p2();
        U2(q22, a0Var);
        M2(d22);
        androidx.recyclerview.widget.f fVar2 = this.f4959y;
        fVar2.f5109c = fVar2.f5110d + q22;
        fVar2.f5108b = (int) (this.f4955u.n() * 0.33333334f);
        androidx.recyclerview.widget.f fVar3 = this.f4959y;
        fVar3.f5114h = true;
        fVar3.f5107a = false;
        h2(vVar, fVar3, a0Var);
        this.G = this.A;
        if (z9 || (m10 = fVar.m(q22, d22)) == null || m10 == G) {
            if (D2(d22)) {
                for (int i11 = this.f4953s - 1; i11 >= 0; i11--) {
                    View m11 = this.f4954t[i11].m(q22, d22);
                    if (m11 != null && m11 != G) {
                        return m11;
                    }
                }
            } else {
                for (int i12 = 0; i12 < this.f4953s; i12++) {
                    View m12 = this.f4954t[i12].m(q22, d22);
                    if (m12 != null && m12 != G) {
                        return m12;
                    }
                }
            }
            boolean z10 = (this.f4960z ^ true) == (d22 == -1);
            if (!z9) {
                View H = H(z10 ? fVar.f() : fVar.g());
                if (H != null && H != G) {
                    return H;
                }
            }
            if (D2(d22)) {
                for (int i13 = this.f4953s - 1; i13 >= 0; i13--) {
                    if (i13 != fVar.f4991e) {
                        f[] fVarArr = this.f4954t;
                        View H2 = H(z10 ? fVarArr[i13].f() : fVarArr[i13].g());
                        if (H2 != null && H2 != G) {
                            return H2;
                        }
                    }
                }
            } else {
                for (int i14 = 0; i14 < this.f4953s; i14++) {
                    f[] fVarArr2 = this.f4954t;
                    View H3 = H(z10 ? fVarArr2[i14].f() : fVarArr2[i14].g());
                    if (H3 != null && H3 != G) {
                        return H3;
                    }
                }
            }
            return null;
        }
        return m10;
    }

    public void P2(int i10) {
        l(null);
        if (i10 != this.f4953s) {
            y2();
            this.f4953s = i10;
            this.B = new BitSet(this.f4953s);
            this.f4954t = new f[this.f4953s];
            for (int i11 = 0; i11 < this.f4953s; i11++) {
                this.f4954t[i11] = new f(i11);
            }
            z1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void Q0(AccessibilityEvent accessibilityEvent) {
        super.Q0(accessibilityEvent);
        if (O() > 0) {
            View k22 = k2(false);
            View j22 = j2(false);
            if (k22 == null || j22 == null) {
                return;
            }
            int n02 = n0(k22);
            int n03 = n0(j22);
            if (n02 < n03) {
                accessibilityEvent.setFromIndex(n02);
                accessibilityEvent.setToIndex(n03);
                return;
            }
            accessibilityEvent.setFromIndex(n03);
            accessibilityEvent.setToIndex(n02);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean R1() {
        return this.I == null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int S(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        return this.f4957w == 1 ? this.f4953s : super.S(vVar, a0Var);
    }

    boolean S2(RecyclerView.a0 a0Var, b bVar) {
        int i10;
        int m10;
        int g10;
        if (!a0Var.e() && (i10 = this.C) != -1) {
            if (i10 >= 0 && i10 < a0Var.b()) {
                e eVar = this.I;
                if (eVar == null || eVar.f4977e == -1 || eVar.f4979g < 1) {
                    View H = H(this.C);
                    if (H != null) {
                        bVar.f4962a = this.A ? q2() : p2();
                        if (this.D != Integer.MIN_VALUE) {
                            if (bVar.f4964c) {
                                m10 = this.f4955u.i() - this.D;
                                g10 = this.f4955u.d(H);
                            } else {
                                m10 = this.f4955u.m() + this.D;
                                g10 = this.f4955u.g(H);
                            }
                            bVar.f4963b = m10 - g10;
                            return true;
                        } else if (this.f4955u.e(H) > this.f4955u.n()) {
                            bVar.f4963b = bVar.f4964c ? this.f4955u.i() : this.f4955u.m();
                            return true;
                        } else {
                            int g11 = this.f4955u.g(H) - this.f4955u.m();
                            if (g11 < 0) {
                                bVar.f4963b = -g11;
                                return true;
                            }
                            int i11 = this.f4955u.i() - this.f4955u.d(H);
                            if (i11 < 0) {
                                bVar.f4963b = i11;
                                return true;
                            }
                            bVar.f4963b = Integer.MIN_VALUE;
                        }
                    } else {
                        int i12 = this.C;
                        bVar.f4962a = i12;
                        int i13 = this.D;
                        if (i13 == Integer.MIN_VALUE) {
                            bVar.f4964c = X1(i12) == 1;
                            bVar.a();
                        } else {
                            bVar.b(i13);
                        }
                        bVar.f4965d = true;
                    }
                } else {
                    bVar.f4963b = Integer.MIN_VALUE;
                    bVar.f4962a = this.C;
                }
                return true;
            }
            this.C = -1;
            this.D = Integer.MIN_VALUE;
        }
        return false;
    }

    void T2(RecyclerView.a0 a0Var, b bVar) {
        if (S2(a0Var, bVar) || R2(a0Var, bVar)) {
            return;
        }
        bVar.a();
        bVar.f4962a = 0;
    }

    boolean U1() {
        int l10 = this.f4954t[0].l(Integer.MIN_VALUE);
        for (int i10 = 1; i10 < this.f4953s; i10++) {
            if (this.f4954t[i10].l(Integer.MIN_VALUE) != l10) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void V0(RecyclerView.v vVar, RecyclerView.a0 a0Var, View view, x0.n nVar) {
        int i10;
        int i11;
        int e10;
        int i12;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof c)) {
            super.U0(view, nVar);
            return;
        }
        c cVar = (c) layoutParams;
        if (this.f4957w == 0) {
            i10 = cVar.e();
            i11 = cVar.f4970f ? this.f4953s : 1;
            e10 = -1;
            i12 = -1;
        } else {
            i10 = -1;
            i11 = -1;
            e10 = cVar.e();
            i12 = cVar.f4970f ? this.f4953s : 1;
        }
        nVar.m0(n.f.a(i10, i11, e10, i12, false, false));
    }

    boolean V1() {
        int p10 = this.f4954t[0].p(Integer.MIN_VALUE);
        for (int i10 = 1; i10 < this.f4953s; i10++) {
            if (this.f4954t[i10].p(Integer.MIN_VALUE) != p10) {
                return false;
            }
        }
        return true;
    }

    void V2(int i10) {
        this.f4958x = i10 / this.f4953s;
        this.J = View.MeasureSpec.makeMeasureSpec(i10, this.f4956v.k());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void X0(RecyclerView recyclerView, int i10, int i11) {
        w2(i10, i11, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void Y0(RecyclerView recyclerView) {
        this.E.b();
        z1();
    }

    boolean Y1() {
        int p22;
        int q22;
        if (O() == 0 || this.F == 0 || !x0()) {
            return false;
        }
        if (this.A) {
            p22 = q2();
            q22 = p2();
        } else {
            p22 = p2();
            q22 = q2();
        }
        if (p22 == 0 && x2() != null) {
            this.E.b();
        } else if (!this.M) {
            return false;
        } else {
            int i10 = this.A ? -1 : 1;
            int i11 = q22 + 1;
            d.a e10 = this.E.e(p22, i11, i10, true);
            if (e10 == null) {
                this.M = false;
                this.E.d(i11);
                return false;
            }
            d.a e11 = this.E.e(p22, e10.f4973e, i10 * (-1), true);
            if (e11 == null) {
                this.E.d(e10.f4973e);
            } else {
                this.E.d(e11.f4973e + 1);
            }
        }
        A1();
        z1();
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void Z0(RecyclerView recyclerView, int i10, int i11, int i12) {
        w2(i10, i11, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a1(RecyclerView recyclerView, int i10, int i11) {
        w2(i10, i11, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z.b
    public PointF c(int i10) {
        int X1 = X1(i10);
        PointF pointF = new PointF();
        if (X1 == 0) {
            return null;
        }
        if (this.f4957w == 0) {
            pointF.x = X1;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = X1;
        }
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void c1(RecyclerView recyclerView, int i10, int i11, Object obj) {
        w2(i10, i11, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void d1(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        C2(vVar, a0Var, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void e1(RecyclerView.a0 a0Var) {
        super.e1(a0Var);
        this.C = -1;
        this.D = Integer.MIN_VALUE;
        this.I = null;
        this.L.c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void i1(Parcelable parcelable) {
        if (parcelable instanceof e) {
            this.I = (e) parcelable;
            z1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public Parcelable j1() {
        int p10;
        int m10;
        int[] iArr;
        if (this.I != null) {
            return new e(this.I);
        }
        e eVar = new e();
        eVar.f4984l = this.f4960z;
        eVar.f4985m = this.G;
        eVar.f4986n = this.H;
        d dVar = this.E;
        if (dVar == null || (iArr = dVar.f4971a) == null) {
            eVar.f4981i = 0;
        } else {
            eVar.f4982j = iArr;
            eVar.f4981i = iArr.length;
            eVar.f4983k = dVar.f4972b;
        }
        if (O() > 0) {
            eVar.f4977e = this.G ? q2() : p2();
            eVar.f4978f = l2();
            int i10 = this.f4953s;
            eVar.f4979g = i10;
            eVar.f4980h = new int[i10];
            for (int i11 = 0; i11 < this.f4953s; i11++) {
                if (this.G) {
                    p10 = this.f4954t[i11].l(Integer.MIN_VALUE);
                    if (p10 != Integer.MIN_VALUE) {
                        m10 = this.f4955u.i();
                        p10 -= m10;
                        eVar.f4980h[i11] = p10;
                    } else {
                        eVar.f4980h[i11] = p10;
                    }
                } else {
                    p10 = this.f4954t[i11].p(Integer.MIN_VALUE);
                    if (p10 != Integer.MIN_VALUE) {
                        m10 = this.f4955u.m();
                        p10 -= m10;
                        eVar.f4980h[i11] = p10;
                    } else {
                        eVar.f4980h[i11] = p10;
                    }
                }
            }
        } else {
            eVar.f4977e = -1;
            eVar.f4978f = -1;
            eVar.f4979g = 0;
        }
        return eVar;
    }

    View j2(boolean z9) {
        int m10 = this.f4955u.m();
        int i10 = this.f4955u.i();
        View view = null;
        for (int O = O() - 1; O >= 0; O--) {
            View N = N(O);
            int g10 = this.f4955u.g(N);
            int d10 = this.f4955u.d(N);
            if (d10 > m10 && g10 < i10) {
                if (d10 <= i10 || !z9) {
                    return N;
                }
                if (view == null) {
                    view = N;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void k1(int i10) {
        if (i10 == 0) {
            Y1();
        }
    }

    View k2(boolean z9) {
        int m10 = this.f4955u.m();
        int i10 = this.f4955u.i();
        int O = O();
        View view = null;
        for (int i11 = 0; i11 < O; i11++) {
            View N = N(i11);
            int g10 = this.f4955u.g(N);
            if (this.f4955u.d(N) > m10 && g10 < i10) {
                if (g10 >= m10 || !z9) {
                    return N;
                }
                if (view == null) {
                    view = N;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void l(String str) {
        if (this.I == null) {
            super.l(str);
        }
    }

    int l2() {
        View j22 = this.A ? j2(true) : k2(true);
        if (j22 == null) {
            return -1;
        }
        return n0(j22);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean p() {
        return this.f4957w == 0;
    }

    int p2() {
        if (O() == 0) {
            return 0;
        }
        return n0(N(0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean q() {
        return this.f4957w == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int q0(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        return this.f4957w == 0 ? this.f4953s : super.q0(vVar, a0Var);
    }

    int q2() {
        int O = O();
        if (O == 0) {
            return 0;
        }
        return n0(N(O - 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean r(RecyclerView.p pVar) {
        return pVar instanceof c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void t(int i10, int i11, RecyclerView.a0 a0Var, RecyclerView.o.c cVar) {
        int l10;
        int i12;
        if (this.f4957w != 0) {
            i10 = i11;
        }
        if (O() == 0 || i10 == 0) {
            return;
        }
        E2(i10, a0Var);
        int[] iArr = this.O;
        if (iArr == null || iArr.length < this.f4953s) {
            this.O = new int[this.f4953s];
        }
        int i13 = 0;
        for (int i14 = 0; i14 < this.f4953s; i14++) {
            androidx.recyclerview.widget.f fVar = this.f4959y;
            if (fVar.f5110d == -1) {
                l10 = fVar.f5112f;
                i12 = this.f4954t[i14].p(l10);
            } else {
                l10 = this.f4954t[i14].l(fVar.f5113g);
                i12 = this.f4959y.f5113g;
            }
            int i15 = l10 - i12;
            if (i15 >= 0) {
                this.O[i13] = i15;
                i13++;
            }
        }
        Arrays.sort(this.O, 0, i13);
        for (int i16 = 0; i16 < i13 && this.f4959y.a(a0Var); i16++) {
            cVar.a(this.f4959y.f5109c, this.O[i16]);
            androidx.recyclerview.widget.f fVar2 = this.f4959y;
            fVar2.f5109c += fVar2.f5110d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int v(RecyclerView.a0 a0Var) {
        return a2(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int w(RecyclerView.a0 a0Var) {
        return b2(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int x(RecyclerView.a0 a0Var) {
        return c2(a0Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0074, code lost:
        if (r10 == r11) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0086, code lost:
        if (r10 == r11) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0088, code lost:
        r10 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008a, code lost:
        r10 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    View x2() {
        int i10;
        int i11;
        boolean z9;
        int O = O() - 1;
        BitSet bitSet = new BitSet(this.f4953s);
        bitSet.set(0, this.f4953s, true);
        char c10 = (this.f4957w == 1 && z2()) ? (char) 1 : (char) 65535;
        if (this.A) {
            i10 = -1;
        } else {
            i10 = O + 1;
            O = 0;
        }
        int i12 = O < i10 ? 1 : -1;
        while (O != i10) {
            View N = N(O);
            c cVar = (c) N.getLayoutParams();
            if (bitSet.get(cVar.f4969e.f4991e)) {
                if (Z1(cVar.f4969e)) {
                    return N;
                }
                bitSet.clear(cVar.f4969e.f4991e);
            }
            if (!cVar.f4970f && (i11 = O + i12) != i10) {
                View N2 = N(i11);
                if (this.A) {
                    int d10 = this.f4955u.d(N);
                    int d11 = this.f4955u.d(N2);
                    if (d10 < d11) {
                        return N;
                    }
                } else {
                    int g10 = this.f4955u.g(N);
                    int g11 = this.f4955u.g(N2);
                    if (g10 > g11) {
                        return N;
                    }
                }
                if (z9) {
                    if ((cVar.f4969e.f4991e - ((c) N2.getLayoutParams()).f4969e.f4991e < 0) != (c10 < 0)) {
                        return N;
                    }
                } else {
                    continue;
                }
            }
            O += i12;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int y(RecyclerView.a0 a0Var) {
        return a2(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean y0() {
        return this.F != 0;
    }

    public void y2() {
        this.E.b();
        z1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int z(RecyclerView.a0 a0Var) {
        return b2(a0Var);
    }

    boolean z2() {
        return d0() == 1;
    }
}
