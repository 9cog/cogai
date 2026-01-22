package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.activity.OnBackPressedDispatcher;
import androidx.core.app.m1;
import androidx.core.app.n1;
import androidx.core.app.p1;
import androidx.fragment.app.o0;
import androidx.lifecycle.g;
import androidx.savedstate.a;
import com.google.android.libraries.barhopper.RecognitionOptions;
import f.g;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import m1.d;
/* loaded from: classes.dex */
public abstract class f0 {
    private static boolean S = false;
    private f.c<Intent> D;
    private f.c<f.g> E;
    private f.c<String[]> F;
    private boolean H;
    private boolean I;
    private boolean J;
    private boolean K;
    private boolean L;
    private ArrayList<androidx.fragment.app.a> M;
    private ArrayList<Boolean> N;
    private ArrayList<Fragment> O;
    private i0 P;
    private d.c Q;

    /* renamed from: b  reason: collision with root package name */
    private boolean f4298b;

    /* renamed from: d  reason: collision with root package name */
    ArrayList<androidx.fragment.app.a> f4300d;

    /* renamed from: e  reason: collision with root package name */
    private ArrayList<Fragment> f4301e;

    /* renamed from: g  reason: collision with root package name */
    private OnBackPressedDispatcher f4303g;

    /* renamed from: m  reason: collision with root package name */
    private ArrayList<l> f4309m;

    /* renamed from: v  reason: collision with root package name */
    private x<?> f4318v;

    /* renamed from: w  reason: collision with root package name */
    private u f4319w;

    /* renamed from: x  reason: collision with root package name */
    private Fragment f4320x;

    /* renamed from: y  reason: collision with root package name */
    Fragment f4321y;

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<m> f4297a = new ArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    private final n0 f4299c = new n0();

    /* renamed from: f  reason: collision with root package name */
    private final y f4302f = new y(this);

    /* renamed from: h  reason: collision with root package name */
    private final androidx.activity.t f4304h = new b(false);

    /* renamed from: i  reason: collision with root package name */
    private final AtomicInteger f4305i = new AtomicInteger();

    /* renamed from: j  reason: collision with root package name */
    private final Map<String, androidx.fragment.app.c> f4306j = Collections.synchronizedMap(new HashMap());

    /* renamed from: k  reason: collision with root package name */
    private final Map<String, Bundle> f4307k = Collections.synchronizedMap(new HashMap());

    /* renamed from: l  reason: collision with root package name */
    private final Map<String, Object> f4308l = Collections.synchronizedMap(new HashMap());

    /* renamed from: n  reason: collision with root package name */
    private final z f4310n = new z(this);

    /* renamed from: o  reason: collision with root package name */
    private final CopyOnWriteArrayList<j0> f4311o = new CopyOnWriteArrayList<>();

    /* renamed from: p  reason: collision with root package name */
    private final w0.a<Configuration> f4312p = new w0.a() { // from class: androidx.fragment.app.a0
        @Override // w0.a
        public final void accept(Object obj) {
            f0.this.S0((Configuration) obj);
        }
    };

    /* renamed from: q  reason: collision with root package name */
    private final w0.a<Integer> f4313q = new w0.a() { // from class: androidx.fragment.app.b0
        @Override // w0.a
        public final void accept(Object obj) {
            f0.this.T0((Integer) obj);
        }
    };

    /* renamed from: r  reason: collision with root package name */
    private final w0.a<androidx.core.app.t> f4314r = new w0.a() { // from class: androidx.fragment.app.c0
        @Override // w0.a
        public final void accept(Object obj) {
            f0.this.U0((androidx.core.app.t) obj);
        }
    };

    /* renamed from: s  reason: collision with root package name */
    private final w0.a<p1> f4315s = new w0.a() { // from class: androidx.fragment.app.d0
        @Override // w0.a
        public final void accept(Object obj) {
            f0.this.V0((p1) obj);
        }
    };

    /* renamed from: t  reason: collision with root package name */
    private final androidx.core.view.e0 f4316t = new c();

    /* renamed from: u  reason: collision with root package name */
    int f4317u = -1;

    /* renamed from: z  reason: collision with root package name */
    private w f4322z = null;
    private w A = new d();
    private y0 B = null;
    private y0 C = new e();
    ArrayDeque<k> G = new ArrayDeque<>();
    private Runnable R = new f();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements f.b<Map<String, Boolean>> {
        a() {
        }

        @Override // f.b
        @SuppressLint({"SyntheticAccessor"})
        /* renamed from: b */
        public void a(Map<String, Boolean> map) {
            StringBuilder sb;
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map.values());
            int[] iArr = new int[arrayList.size()];
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                iArr[i10] = ((Boolean) arrayList.get(i10)).booleanValue() ? 0 : -1;
            }
            k pollFirst = f0.this.G.pollFirst();
            if (pollFirst == null) {
                sb = new StringBuilder();
                sb.append("No permissions were requested for ");
                sb.append(this);
            } else {
                String str = pollFirst.f4333e;
                int i11 = pollFirst.f4334f;
                Fragment i12 = f0.this.f4299c.i(str);
                if (i12 != null) {
                    i12.f1(i11, strArr, iArr);
                    return;
                }
                sb = new StringBuilder();
                sb.append("Permission request result delivered for unknown Fragment ");
                sb.append(str);
            }
            Log.w("FragmentManager", sb.toString());
        }
    }

    /* loaded from: classes.dex */
    class b extends androidx.activity.t {
        b(boolean z9) {
            super(z9);
        }

        @Override // androidx.activity.t
        public void d() {
            f0.this.F0();
        }
    }

    /* loaded from: classes.dex */
    class c implements androidx.core.view.e0 {
        c() {
        }

        @Override // androidx.core.view.e0
        public boolean a(MenuItem menuItem) {
            return f0.this.K(menuItem);
        }

        @Override // androidx.core.view.e0
        public void b(Menu menu) {
            f0.this.L(menu);
        }

        @Override // androidx.core.view.e0
        public void c(Menu menu, MenuInflater menuInflater) {
            f0.this.D(menu, menuInflater);
        }

        @Override // androidx.core.view.e0
        public void d(Menu menu) {
            f0.this.P(menu);
        }
    }

    /* loaded from: classes.dex */
    class d extends w {
        d() {
        }

        @Override // androidx.fragment.app.w
        public Fragment a(ClassLoader classLoader, String str) {
            return f0.this.w0().b(f0.this.w0().f(), str, null);
        }
    }

    /* loaded from: classes.dex */
    class e implements y0 {
        e() {
        }

        @Override // androidx.fragment.app.y0
        public w0 a(ViewGroup viewGroup) {
            return new androidx.fragment.app.k(viewGroup);
        }
    }

    /* loaded from: classes.dex */
    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f0.this.b0(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class g implements j0 {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Fragment f4329e;

        g(Fragment fragment) {
            this.f4329e = fragment;
        }

        @Override // androidx.fragment.app.j0
        public void a(f0 f0Var, Fragment fragment) {
            this.f4329e.J0(fragment);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class h implements f.b<f.a> {
        h() {
        }

        @Override // f.b
        /* renamed from: b */
        public void a(f.a aVar) {
            k pollLast = f0.this.G.pollLast();
            if (pollLast == null) {
                Log.w("FragmentManager", "No Activities were started for result for " + this);
                return;
            }
            String str = pollLast.f4333e;
            int i10 = pollLast.f4334f;
            Fragment i11 = f0.this.f4299c.i(str);
            if (i11 != null) {
                i11.G0(i10, aVar.b(), aVar.a());
                return;
            }
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class i implements f.b<f.a> {
        i() {
        }

        @Override // f.b
        /* renamed from: b */
        public void a(f.a aVar) {
            k pollFirst = f0.this.G.pollFirst();
            if (pollFirst == null) {
                Log.w("FragmentManager", "No IntentSenders were started for " + this);
                return;
            }
            String str = pollFirst.f4333e;
            int i10 = pollFirst.f4334f;
            Fragment i11 = f0.this.f4299c.i(str);
            if (i11 != null) {
                i11.G0(i10, aVar.b(), aVar.a());
                return;
            }
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class j extends g.a<f.g, f.a> {
        j() {
        }

        @Override // g.a
        /* renamed from: d */
        public Intent a(Context context, f.g gVar) {
            Bundle bundleExtra;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent a10 = gVar.a();
            if (a10 != null && (bundleExtra = a10.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                a10.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (a10.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    gVar = new g.a(gVar.d()).b(null).c(gVar.c(), gVar.b()).a();
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", gVar);
            if (f0.J0(2)) {
                Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
            }
            return intent;
        }

        @Override // g.a
        /* renamed from: e */
        public f.a c(int i10, Intent intent) {
            return new f.a(i10, intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SuppressLint({"BanParcelableUsage"})
    /* loaded from: classes.dex */
    public static class k implements Parcelable {
        public static final Parcelable.Creator<k> CREATOR = new a();

        /* renamed from: e  reason: collision with root package name */
        String f4333e;

        /* renamed from: f  reason: collision with root package name */
        int f4334f;

        /* loaded from: classes.dex */
        class a implements Parcelable.Creator<k> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public k createFromParcel(Parcel parcel) {
                return new k(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public k[] newArray(int i10) {
                return new k[i10];
            }
        }

        k(Parcel parcel) {
            this.f4333e = parcel.readString();
            this.f4334f = parcel.readInt();
        }

        k(String str, int i10) {
            this.f4333e = str;
            this.f4334f = i10;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f4333e);
            parcel.writeInt(this.f4334f);
        }
    }

    /* loaded from: classes.dex */
    public interface l {
        void a(Fragment fragment, boolean z9);

        void b(Fragment fragment, boolean z9);

        void onBackStackChanged();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface m {
        boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2);
    }

    /* loaded from: classes.dex */
    private class n implements m {

        /* renamed from: a  reason: collision with root package name */
        final String f4335a;

        /* renamed from: b  reason: collision with root package name */
        final int f4336b;

        /* renamed from: c  reason: collision with root package name */
        final int f4337c;

        n(String str, int i10, int i11) {
            this.f4335a = str;
            this.f4336b = i10;
            this.f4337c = i11;
        }

        @Override // androidx.fragment.app.f0.m
        public boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
            Fragment fragment = f0.this.f4321y;
            if (fragment == null || this.f4336b >= 0 || this.f4335a != null || !fragment.Q().d1()) {
                return f0.this.g1(arrayList, arrayList2, this.f4335a, this.f4336b, this.f4337c);
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Fragment D0(View view) {
        Object tag = view.getTag(l1.b.f11541a);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    public static boolean J0(int i10) {
        return S || Log.isLoggable("FragmentManager", i10);
    }

    private boolean K0(Fragment fragment) {
        return (fragment.I && fragment.J) || fragment.f4223z.p();
    }

    private boolean L0() {
        Fragment fragment = this.f4320x;
        if (fragment == null) {
            return true;
        }
        return fragment.w0() && this.f4320x.d0().L0();
    }

    private void M(Fragment fragment) {
        if (fragment == null || !fragment.equals(g0(fragment.f4207j))) {
            return;
        }
        fragment.E1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S0(Configuration configuration) {
        if (L0()) {
            A(configuration, false);
        }
    }

    private void T(int i10) {
        try {
            this.f4298b = true;
            this.f4299c.d(i10);
            Y0(i10, false);
            for (w0 w0Var : u()) {
                w0Var.n();
            }
            this.f4298b = false;
            b0(true);
        } catch (Throwable th) {
            this.f4298b = false;
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T0(Integer num) {
        if (L0() && num.intValue() == 80) {
            G(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U0(androidx.core.app.t tVar) {
        if (L0()) {
            H(tVar.a(), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V0(p1 p1Var) {
        if (L0()) {
            O(p1Var.a(), false);
        }
    }

    private void W() {
        if (this.L) {
            this.L = false;
            t1();
        }
    }

    private void Y() {
        for (w0 w0Var : u()) {
            w0Var.n();
        }
    }

    private void a0(boolean z9) {
        if (this.f4298b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f4318v == null) {
            if (!this.K) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        } else if (Looper.myLooper() != this.f4318v.g().getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        } else {
            if (!z9) {
                q();
            }
            if (this.M == null) {
                this.M = new ArrayList<>();
                this.N = new ArrayList<>();
            }
        }
    }

    private static void d0(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i10, int i11) {
        while (i10 < i11) {
            androidx.fragment.app.a aVar = arrayList.get(i10);
            if (arrayList2.get(i10).booleanValue()) {
                aVar.p(-1);
                aVar.u();
            } else {
                aVar.p(1);
                aVar.t();
            }
            i10++;
        }
    }

    private void e0(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i10, int i11) {
        ArrayList<l> arrayList3;
        boolean z9 = arrayList.get(i10).f4452r;
        ArrayList<Fragment> arrayList4 = this.O;
        if (arrayList4 == null) {
            this.O = new ArrayList<>();
        } else {
            arrayList4.clear();
        }
        this.O.addAll(this.f4299c.o());
        Fragment A0 = A0();
        boolean z10 = false;
        for (int i12 = i10; i12 < i11; i12++) {
            androidx.fragment.app.a aVar = arrayList.get(i12);
            A0 = !arrayList2.get(i12).booleanValue() ? aVar.v(this.O, A0) : aVar.y(this.O, A0);
            z10 = z10 || aVar.f4443i;
        }
        this.O.clear();
        if (!z9 && this.f4317u >= 1) {
            for (int i13 = i10; i13 < i11; i13++) {
                Iterator<o0.a> it = arrayList.get(i13).f4437c.iterator();
                while (it.hasNext()) {
                    Fragment fragment = it.next().f4455b;
                    if (fragment != null && fragment.f4221x != null) {
                        this.f4299c.r(w(fragment));
                    }
                }
            }
        }
        d0(arrayList, arrayList2, i10, i11);
        boolean booleanValue = arrayList2.get(i11 - 1).booleanValue();
        if (z10 && (arrayList3 = this.f4309m) != null && !arrayList3.isEmpty()) {
            LinkedHashSet<Fragment> linkedHashSet = new LinkedHashSet();
            Iterator<androidx.fragment.app.a> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                linkedHashSet.addAll(o0(it2.next()));
            }
            Iterator<l> it3 = this.f4309m.iterator();
            while (it3.hasNext()) {
                l next = it3.next();
                for (Fragment fragment2 : linkedHashSet) {
                    next.b(fragment2, booleanValue);
                }
            }
            Iterator<l> it4 = this.f4309m.iterator();
            while (it4.hasNext()) {
                l next2 = it4.next();
                for (Fragment fragment3 : linkedHashSet) {
                    next2.a(fragment3, booleanValue);
                }
            }
        }
        for (int i14 = i10; i14 < i11; i14++) {
            androidx.fragment.app.a aVar2 = arrayList.get(i14);
            if (booleanValue) {
                for (int size = aVar2.f4437c.size() - 1; size >= 0; size--) {
                    Fragment fragment4 = aVar2.f4437c.get(size).f4455b;
                    if (fragment4 != null) {
                        w(fragment4).m();
                    }
                }
            } else {
                Iterator<o0.a> it5 = aVar2.f4437c.iterator();
                while (it5.hasNext()) {
                    Fragment fragment5 = it5.next().f4455b;
                    if (fragment5 != null) {
                        w(fragment5).m();
                    }
                }
            }
        }
        Y0(this.f4317u, true);
        for (w0 w0Var : v(arrayList, i10, i11)) {
            w0Var.v(booleanValue);
            w0Var.t();
            w0Var.k();
        }
        while (i10 < i11) {
            androidx.fragment.app.a aVar3 = arrayList.get(i10);
            if (arrayList2.get(i10).booleanValue() && aVar3.f4264v >= 0) {
                aVar3.f4264v = -1;
            }
            aVar3.x();
            i10++;
        }
        if (z10) {
            j1();
        }
    }

    private boolean f1(String str, int i10, int i11) {
        b0(false);
        a0(true);
        Fragment fragment = this.f4321y;
        if (fragment == null || i10 >= 0 || str != null || !fragment.Q().d1()) {
            boolean g12 = g1(this.M, this.N, str, i10, i11);
            if (g12) {
                this.f4298b = true;
                try {
                    i1(this.M, this.N);
                } finally {
                    r();
                }
            }
            v1();
            W();
            this.f4299c.b();
            return g12;
        }
        return true;
    }

    private int h0(String str, int i10, boolean z9) {
        ArrayList<androidx.fragment.app.a> arrayList = this.f4300d;
        if (arrayList == null || arrayList.isEmpty()) {
            return -1;
        }
        if (str == null && i10 < 0) {
            if (z9) {
                return 0;
            }
            return this.f4300d.size() - 1;
        }
        int size = this.f4300d.size() - 1;
        while (size >= 0) {
            androidx.fragment.app.a aVar = this.f4300d.get(size);
            if ((str != null && str.equals(aVar.w())) || (i10 >= 0 && i10 == aVar.f4264v)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z9) {
            if (size == this.f4300d.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            androidx.fragment.app.a aVar2 = this.f4300d.get(size - 1);
            if ((str == null || !str.equals(aVar2.w())) && (i10 < 0 || i10 != aVar2.f4264v)) {
                return size;
            }
            size--;
        }
        return size;
    }

    private void i1(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            if (!arrayList.get(i10).f4452r) {
                if (i11 != i10) {
                    e0(arrayList, arrayList2, i11, i10);
                }
                i11 = i10 + 1;
                if (arrayList2.get(i10).booleanValue()) {
                    while (i11 < size && arrayList2.get(i11).booleanValue() && !arrayList.get(i11).f4452r) {
                        i11++;
                    }
                }
                e0(arrayList, arrayList2, i10, i11);
                i10 = i11 - 1;
            }
            i10++;
        }
        if (i11 != size) {
            e0(arrayList, arrayList2, i11, size);
        }
    }

    private void j1() {
        if (this.f4309m != null) {
            for (int i10 = 0; i10 < this.f4309m.size(); i10++) {
                this.f4309m.get(i10).onBackStackChanged();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static f0 l0(View view) {
        Fragment m02 = m0(view);
        if (m02 != null) {
            if (m02.w0()) {
                return m02.Q();
            }
            throw new IllegalStateException("The Fragment " + m02 + " that owns View " + view + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
        }
        Context context = view.getContext();
        s sVar = null;
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                break;
            } else if (context instanceof s) {
                sVar = (s) context;
                break;
            } else {
                context = ((ContextWrapper) context).getBaseContext();
            }
        }
        if (sVar != null) {
            return sVar.getSupportFragmentManager();
        }
        throw new IllegalStateException("View " + view + " is not within a subclass of FragmentActivity.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int l1(int i10) {
        if (i10 != 4097) {
            if (i10 != 8194) {
                if (i10 != 8197) {
                    if (i10 != 4099) {
                        return i10 != 4100 ? 0 : 8197;
                    }
                    return 4099;
                }
                return 4100;
            }
            return 4097;
        }
        return 8194;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Fragment m0(View view) {
        while (view != null) {
            Fragment D0 = D0(view);
            if (D0 != null) {
                return D0;
            }
            ViewParent parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    private void n0() {
        for (w0 w0Var : u()) {
            w0Var.o();
        }
    }

    private Set<Fragment> o0(androidx.fragment.app.a aVar) {
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < aVar.f4437c.size(); i10++) {
            Fragment fragment = aVar.f4437c.get(i10).f4455b;
            if (fragment != null && aVar.f4443i) {
                hashSet.add(fragment);
            }
        }
        return hashSet;
    }

    private boolean p0(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
        synchronized (this.f4297a) {
            if (this.f4297a.isEmpty()) {
                return false;
            }
            int size = this.f4297a.size();
            boolean z9 = false;
            for (int i10 = 0; i10 < size; i10++) {
                z9 |= this.f4297a.get(i10).a(arrayList, arrayList2);
            }
            this.f4297a.clear();
            this.f4318v.g().removeCallbacks(this.R);
            return z9;
        }
    }

    private void q() {
        if (Q0()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    private void r() {
        this.f4298b = false;
        this.N.clear();
        this.M.clear();
    }

    private i0 r0(Fragment fragment) {
        return this.P.k(fragment);
    }

    private void r1(Fragment fragment) {
        ViewGroup t02 = t0(fragment);
        if (t02 == null || fragment.R() + fragment.U() + fragment.f0() + fragment.g0() <= 0) {
            return;
        }
        int i10 = l1.b.f11543c;
        if (t02.getTag(i10) == null) {
            t02.setTag(i10, fragment);
        }
        ((Fragment) t02.getTag(i10)).V1(fragment.e0());
    }

    private void s() {
        x<?> xVar = this.f4318v;
        boolean z9 = true;
        if (xVar instanceof androidx.lifecycle.k0) {
            z9 = this.f4299c.p().o();
        } else if (xVar.f() instanceof Activity) {
            z9 = true ^ ((Activity) this.f4318v.f()).isChangingConfigurations();
        }
        if (z9) {
            for (androidx.fragment.app.c cVar : this.f4306j.values()) {
                for (String str : cVar.f4282e) {
                    this.f4299c.p().h(str, false);
                }
            }
        }
    }

    private ViewGroup t0(Fragment fragment) {
        ViewGroup viewGroup = fragment.L;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.C > 0 && this.f4319w.d()) {
            View c10 = this.f4319w.c(fragment.C);
            if (c10 instanceof ViewGroup) {
                return (ViewGroup) c10;
            }
        }
        return null;
    }

    private void t1() {
        for (m0 m0Var : this.f4299c.k()) {
            b1(m0Var);
        }
    }

    private Set<w0> u() {
        HashSet hashSet = new HashSet();
        for (m0 m0Var : this.f4299c.k()) {
            ViewGroup viewGroup = m0Var.k().L;
            if (viewGroup != null) {
                hashSet.add(w0.s(viewGroup, B0()));
            }
        }
        return hashSet;
    }

    private void u1(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new t0("FragmentManager"));
        x<?> xVar = this.f4318v;
        try {
            if (xVar != null) {
                xVar.h("  ", null, printWriter, new String[0]);
            } else {
                X("  ", null, printWriter, new String[0]);
            }
        } catch (Exception e10) {
            Log.e("FragmentManager", "Failed dumping state", e10);
        }
        throw runtimeException;
    }

    private Set<w0> v(ArrayList<androidx.fragment.app.a> arrayList, int i10, int i11) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i10 < i11) {
            Iterator<o0.a> it = arrayList.get(i10).f4437c.iterator();
            while (it.hasNext()) {
                Fragment fragment = it.next().f4455b;
                if (fragment != null && (viewGroup = fragment.L) != null) {
                    hashSet.add(w0.r(viewGroup, this));
                }
            }
            i10++;
        }
        return hashSet;
    }

    private void v1() {
        synchronized (this.f4297a) {
            boolean z9 = true;
            if (this.f4297a.isEmpty()) {
                this.f4304h.j((q0() <= 0 || !O0(this.f4320x)) ? false : false);
            } else {
                this.f4304h.j(true);
            }
        }
    }

    void A(Configuration configuration, boolean z9) {
        if (z9 && (this.f4318v instanceof androidx.core.content.h)) {
            u1(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        }
        for (Fragment fragment : this.f4299c.o()) {
            if (fragment != null) {
                fragment.o1(configuration);
                if (z9) {
                    fragment.f4223z.A(configuration, true);
                }
            }
        }
    }

    public Fragment A0() {
        return this.f4321y;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean B(MenuItem menuItem) {
        if (this.f4317u < 1) {
            return false;
        }
        for (Fragment fragment : this.f4299c.o()) {
            if (fragment != null && fragment.p1(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public y0 B0() {
        y0 y0Var = this.B;
        if (y0Var != null) {
            return y0Var;
        }
        Fragment fragment = this.f4320x;
        return fragment != null ? fragment.f4221x.B0() : this.C;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void C() {
        this.I = false;
        this.J = false;
        this.P.q(false);
        T(1);
    }

    public d.c C0() {
        return this.Q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean D(Menu menu, MenuInflater menuInflater) {
        if (this.f4317u < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z9 = false;
        for (Fragment fragment : this.f4299c.o()) {
            if (fragment != null && N0(fragment) && fragment.r1(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(fragment);
                z9 = true;
            }
        }
        if (this.f4301e != null) {
            for (int i10 = 0; i10 < this.f4301e.size(); i10++) {
                Fragment fragment2 = this.f4301e.get(i10);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.R0();
                }
            }
        }
        this.f4301e = arrayList;
        return z9;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void E() {
        this.K = true;
        b0(true);
        Y();
        s();
        T(-1);
        x<?> xVar = this.f4318v;
        if (xVar instanceof androidx.core.content.i) {
            ((androidx.core.content.i) xVar).removeOnTrimMemoryListener(this.f4313q);
        }
        x<?> xVar2 = this.f4318v;
        if (xVar2 instanceof androidx.core.content.h) {
            ((androidx.core.content.h) xVar2).removeOnConfigurationChangedListener(this.f4312p);
        }
        x<?> xVar3 = this.f4318v;
        if (xVar3 instanceof m1) {
            ((m1) xVar3).removeOnMultiWindowModeChangedListener(this.f4314r);
        }
        x<?> xVar4 = this.f4318v;
        if (xVar4 instanceof n1) {
            ((n1) xVar4).removeOnPictureInPictureModeChangedListener(this.f4315s);
        }
        x<?> xVar5 = this.f4318v;
        if ((xVar5 instanceof androidx.core.view.m) && this.f4320x == null) {
            ((androidx.core.view.m) xVar5).removeMenuProvider(this.f4316t);
        }
        this.f4318v = null;
        this.f4319w = null;
        this.f4320x = null;
        if (this.f4303g != null) {
            this.f4304h.h();
            this.f4303g = null;
        }
        f.c<Intent> cVar = this.D;
        if (cVar != null) {
            cVar.c();
            this.E.c();
            this.F.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public androidx.lifecycle.j0 E0(Fragment fragment) {
        return this.P.n(fragment);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void F() {
        T(1);
    }

    void F0() {
        b0(true);
        if (this.f4304h.g()) {
            d1();
        } else {
            this.f4303g.k();
        }
    }

    void G(boolean z9) {
        if (z9 && (this.f4318v instanceof androidx.core.content.i)) {
            u1(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        }
        for (Fragment fragment : this.f4299c.o()) {
            if (fragment != null) {
                fragment.x1();
                if (z9) {
                    fragment.f4223z.G(true);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void G0(Fragment fragment) {
        if (J0(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (fragment.E) {
            return;
        }
        fragment.E = true;
        fragment.S = true ^ fragment.S;
        r1(fragment);
    }

    void H(boolean z9, boolean z10) {
        if (z10 && (this.f4318v instanceof m1)) {
            u1(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        }
        for (Fragment fragment : this.f4299c.o()) {
            if (fragment != null) {
                fragment.y1(z9);
                if (z10) {
                    fragment.f4223z.H(z9, true);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void H0(Fragment fragment) {
        if (fragment.f4213p && K0(fragment)) {
            this.H = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void I(Fragment fragment) {
        Iterator<j0> it = this.f4311o.iterator();
        while (it.hasNext()) {
            it.next().a(this, fragment);
        }
    }

    public boolean I0() {
        return this.K;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void J() {
        for (Fragment fragment : this.f4299c.l()) {
            if (fragment != null) {
                fragment.V0(fragment.x0());
                fragment.f4223z.J();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean K(MenuItem menuItem) {
        if (this.f4317u < 1) {
            return false;
        }
        for (Fragment fragment : this.f4299c.o()) {
            if (fragment != null && fragment.z1(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void L(Menu menu) {
        if (this.f4317u < 1) {
            return;
        }
        for (Fragment fragment : this.f4299c.o()) {
            if (fragment != null) {
                fragment.A1(menu);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean M0(Fragment fragment) {
        if (fragment == null) {
            return false;
        }
        return fragment.x0();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void N() {
        T(5);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean N0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.z0();
    }

    void O(boolean z9, boolean z10) {
        if (z10 && (this.f4318v instanceof n1)) {
            u1(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        }
        for (Fragment fragment : this.f4299c.o()) {
            if (fragment != null) {
                fragment.C1(z9);
                if (z10) {
                    fragment.f4223z.O(z9, true);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean O0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        f0 f0Var = fragment.f4221x;
        return fragment.equals(f0Var.A0()) && O0(f0Var.f4320x);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean P(Menu menu) {
        boolean z9 = false;
        if (this.f4317u < 1) {
            return false;
        }
        for (Fragment fragment : this.f4299c.o()) {
            if (fragment != null && N0(fragment) && fragment.D1(menu)) {
                z9 = true;
            }
        }
        return z9;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean P0(int i10) {
        return this.f4317u >= i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Q() {
        v1();
        M(this.f4321y);
    }

    public boolean Q0() {
        return this.I || this.J;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void R() {
        this.I = false;
        this.J = false;
        this.P.q(false);
        T(7);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void S() {
        this.I = false;
        this.J = false;
        this.P.q(false);
        T(5);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void U() {
        this.J = true;
        this.P.q(true);
        T(4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void V() {
        T(2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void W0(Fragment fragment, Intent intent, int i10, Bundle bundle) {
        if (this.D == null) {
            this.f4318v.k(fragment, intent, i10, bundle);
            return;
        }
        this.G.addLast(new k(fragment.f4207j, i10));
        if (bundle != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        this.D.a(intent);
    }

    public void X(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2 = str + "    ";
        this.f4299c.e(str, fileDescriptor, printWriter, strArr);
        ArrayList<Fragment> arrayList = this.f4301e;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i10 = 0; i10 < size2; i10++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(this.f4301e.get(i10).toString());
            }
        }
        ArrayList<androidx.fragment.app.a> arrayList2 = this.f4300d;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i11 = 0; i11 < size; i11++) {
                androidx.fragment.app.a aVar = this.f4300d.get(i11);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i11);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.r(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f4305i.get());
        synchronized (this.f4297a) {
            int size3 = this.f4297a.size();
            if (size3 > 0) {
                printWriter.print(str);
                printWriter.println("Pending Actions:");
                for (int i12 = 0; i12 < size3; i12++) {
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i12);
                    printWriter.print(": ");
                    printWriter.println(this.f4297a.get(i12));
                }
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f4318v);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f4319w);
        if (this.f4320x != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f4320x);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f4317u);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.I);
        printWriter.print(" mStopped=");
        printWriter.print(this.J);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.K);
        if (this.H) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.H);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void X0(Fragment fragment, IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) {
        Intent intent2;
        if (this.E == null) {
            this.f4318v.l(fragment, intentSender, i10, intent, i11, i12, i13, bundle);
            return;
        }
        if (bundle != null) {
            if (intent == null) {
                intent2 = new Intent();
                intent2.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
            } else {
                intent2 = intent;
            }
            if (J0(2)) {
                Log.v("FragmentManager", "ActivityOptions " + bundle + " were added to fillInIntent " + intent2 + " for fragment " + fragment);
            }
            intent2.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        } else {
            intent2 = intent;
        }
        f.g a10 = new g.a(intentSender).b(intent2).c(i12, i11).a();
        this.G.addLast(new k(fragment.f4207j, i10));
        if (J0(2)) {
            Log.v("FragmentManager", "Fragment " + fragment + "is launching an IntentSender for result ");
        }
        this.E.a(a10);
    }

    void Y0(int i10, boolean z9) {
        x<?> xVar;
        if (this.f4318v == null && i10 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z9 || i10 != this.f4317u) {
            this.f4317u = i10;
            this.f4299c.t();
            t1();
            if (this.H && (xVar = this.f4318v) != null && this.f4317u == 7) {
                xVar.m();
                this.H = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Z(m mVar, boolean z9) {
        if (!z9) {
            if (this.f4318v == null) {
                if (!this.K) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            q();
        }
        synchronized (this.f4297a) {
            if (this.f4318v == null) {
                if (!z9) {
                    throw new IllegalStateException("Activity has been destroyed");
                }
                return;
            }
            this.f4297a.add(mVar);
            n1();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Z0() {
        if (this.f4318v == null) {
            return;
        }
        this.I = false;
        this.J = false;
        this.P.q(false);
        for (Fragment fragment : this.f4299c.o()) {
            if (fragment != null) {
                fragment.E0();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a1(FragmentContainerView fragmentContainerView) {
        View view;
        for (m0 m0Var : this.f4299c.k()) {
            Fragment k10 = m0Var.k();
            if (k10.C == fragmentContainerView.getId() && (view = k10.M) != null && view.getParent() == null) {
                k10.L = fragmentContainerView;
                m0Var.b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b0(boolean z9) {
        a0(z9);
        boolean z10 = false;
        while (p0(this.M, this.N)) {
            this.f4298b = true;
            try {
                i1(this.M, this.N);
                r();
                z10 = true;
            } catch (Throwable th) {
                r();
                throw th;
            }
        }
        v1();
        W();
        this.f4299c.b();
        return z10;
    }

    void b1(m0 m0Var) {
        Fragment k10 = m0Var.k();
        if (k10.N) {
            if (this.f4298b) {
                this.L = true;
                return;
            }
            k10.N = false;
            m0Var.m();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c0(m mVar, boolean z9) {
        if (z9 && (this.f4318v == null || this.K)) {
            return;
        }
        a0(z9);
        if (mVar.a(this.M, this.N)) {
            this.f4298b = true;
            try {
                i1(this.M, this.N);
            } finally {
                r();
            }
        }
        v1();
        W();
        this.f4299c.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c1(int i10, int i11, boolean z9) {
        if (i10 >= 0) {
            Z(new n(null, i10, i11), z9);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i10);
    }

    public boolean d1() {
        return f1(null, -1, 0);
    }

    public boolean e1(int i10, int i11) {
        if (i10 >= 0) {
            return f1(null, i10, i11);
        }
        throw new IllegalArgumentException("Bad id: " + i10);
    }

    public boolean f0() {
        boolean b02 = b0(true);
        n0();
        return b02;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment g0(String str) {
        return this.f4299c.f(str);
    }

    boolean g1(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, String str, int i10, int i11) {
        int h02 = h0(str, i10, (i11 & 1) != 0);
        if (h02 < 0) {
            return false;
        }
        for (int size = this.f4300d.size() - 1; size >= h02; size--) {
            arrayList.add(this.f4300d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h1(Fragment fragment) {
        if (J0(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.f4220w);
        }
        boolean z9 = !fragment.y0();
        if (!fragment.F || z9) {
            this.f4299c.u(fragment);
            if (K0(fragment)) {
                this.H = true;
            }
            fragment.f4214q = true;
            r1(fragment);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(androidx.fragment.app.a aVar) {
        if (this.f4300d == null) {
            this.f4300d = new ArrayList<>();
        }
        this.f4300d.add(aVar);
    }

    public Fragment i0(int i10) {
        return this.f4299c.g(i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public m0 j(Fragment fragment) {
        String str = fragment.V;
        if (str != null) {
            m1.d.h(fragment, str);
        }
        if (J0(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        m0 w9 = w(fragment);
        fragment.f4221x = this;
        this.f4299c.r(w9);
        if (!fragment.F) {
            this.f4299c.a(fragment);
            fragment.f4214q = false;
            if (fragment.M == null) {
                fragment.S = false;
            }
            if (K0(fragment)) {
                this.H = true;
            }
        }
        return w9;
    }

    public Fragment j0(String str) {
        return this.f4299c.h(str);
    }

    public void k(j0 j0Var) {
        this.f4311o.add(j0Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment k0(String str) {
        return this.f4299c.i(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k1(Parcelable parcelable) {
        m0 m0Var;
        Bundle bundle;
        Bundle bundle2;
        if (parcelable == null) {
            return;
        }
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.f4318v.f().getClassLoader());
                this.f4307k.put(str.substring(7), bundle2);
            }
        }
        HashMap<String, Bundle> hashMap = new HashMap<>();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.f4318v.f().getClassLoader());
                hashMap.put(str2.substring(9), bundle);
            }
        }
        this.f4299c.x(hashMap);
        h0 h0Var = (h0) bundle3.getParcelable("state");
        if (h0Var == null) {
            return;
        }
        this.f4299c.v();
        Iterator<String> it = h0Var.f4342e.iterator();
        while (it.hasNext()) {
            Bundle B = this.f4299c.B(it.next(), null);
            if (B != null) {
                Fragment j10 = this.P.j(((l0) B.getParcelable("state")).f4386f);
                if (j10 != null) {
                    if (J0(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + j10);
                    }
                    m0Var = new m0(this.f4310n, this.f4299c, j10, B);
                } else {
                    m0Var = new m0(this.f4310n, this.f4299c, this.f4318v.f().getClassLoader(), u0(), B);
                }
                Fragment k10 = m0Var.k();
                k10.f4202f = B;
                k10.f4221x = this;
                if (J0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + k10.f4207j + "): " + k10);
                }
                m0Var.o(this.f4318v.f().getClassLoader());
                this.f4299c.r(m0Var);
                m0Var.s(this.f4317u);
            }
        }
        for (Fragment fragment : this.P.m()) {
            if (!this.f4299c.c(fragment.f4207j)) {
                if (J0(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment + " that was not found in the set of active Fragments " + h0Var.f4342e);
                }
                this.P.p(fragment);
                fragment.f4221x = this;
                m0 m0Var2 = new m0(this.f4310n, this.f4299c, fragment);
                m0Var2.s(1);
                m0Var2.m();
                fragment.f4214q = true;
                m0Var2.m();
            }
        }
        this.f4299c.w(h0Var.f4343f);
        if (h0Var.f4344g != null) {
            this.f4300d = new ArrayList<>(h0Var.f4344g.length);
            int i10 = 0;
            while (true) {
                androidx.fragment.app.b[] bVarArr = h0Var.f4344g;
                if (i10 >= bVarArr.length) {
                    break;
                }
                androidx.fragment.app.a b10 = bVarArr[i10].b(this);
                if (J0(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i10 + " (index " + b10.f4264v + "): " + b10);
                    PrintWriter printWriter = new PrintWriter(new t0("FragmentManager"));
                    b10.s("  ", printWriter, false);
                    printWriter.close();
                }
                this.f4300d.add(b10);
                i10++;
            }
        } else {
            this.f4300d = null;
        }
        this.f4305i.set(h0Var.f4345h);
        String str3 = h0Var.f4346i;
        if (str3 != null) {
            Fragment g02 = g0(str3);
            this.f4321y = g02;
            M(g02);
        }
        ArrayList<String> arrayList = h0Var.f4347j;
        if (arrayList != null) {
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                this.f4306j.put(arrayList.get(i11), h0Var.f4348k.get(i11));
            }
        }
        this.G = new ArrayDeque<>(h0Var.f4349l);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int l() {
        return this.f4305i.getAndIncrement();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0150  */
    @SuppressLint({"SyntheticAccessor"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m(x<?> xVar, u uVar, Fragment fragment) {
        j0 j0Var;
        x<?> xVar2;
        x<?> xVar3;
        x<?> xVar4;
        x<?> xVar5;
        x<?> xVar6;
        x<?> xVar7;
        x<?> xVar8;
        String str;
        Bundle b10;
        if (this.f4318v != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f4318v = xVar;
        this.f4319w = uVar;
        this.f4320x = fragment;
        if (fragment == null) {
            if (xVar instanceof j0) {
                j0Var = (j0) xVar;
            }
            if (this.f4320x != null) {
                v1();
            }
            if (xVar instanceof androidx.activity.v) {
                androidx.activity.v vVar = (androidx.activity.v) xVar;
                OnBackPressedDispatcher onBackPressedDispatcher = vVar.getOnBackPressedDispatcher();
                this.f4303g = onBackPressedDispatcher;
                androidx.lifecycle.l lVar = vVar;
                if (fragment != null) {
                    lVar = fragment;
                }
                onBackPressedDispatcher.h(lVar, this.f4304h);
            }
            this.P = fragment == null ? fragment.f4221x.r0(fragment) : xVar instanceof androidx.lifecycle.k0 ? i0.l(((androidx.lifecycle.k0) xVar).getViewModelStore()) : new i0(false);
            this.P.q(Q0());
            this.f4299c.A(this.P);
            xVar2 = this.f4318v;
            if ((xVar2 instanceof v1.d) && fragment == null) {
                androidx.savedstate.a savedStateRegistry = ((v1.d) xVar2).getSavedStateRegistry();
                savedStateRegistry.h("android:support:fragments", new a.c() { // from class: androidx.fragment.app.e0
                    @Override // androidx.savedstate.a.c
                    public final Bundle a() {
                        Bundle R0;
                        R0 = f0.this.R0();
                        return R0;
                    }
                });
                b10 = savedStateRegistry.b("android:support:fragments");
                if (b10 != null) {
                    k1(b10);
                }
            }
            xVar3 = this.f4318v;
            if (xVar3 instanceof f.f) {
                f.e activityResultRegistry = ((f.f) xVar3).getActivityResultRegistry();
                if (fragment != null) {
                    str = fragment.f4207j + ":";
                } else {
                    str = "";
                }
                String str2 = "FragmentManager:" + str;
                this.D = activityResultRegistry.m(str2 + "StartActivityForResult", new g.f(), new h());
                this.E = activityResultRegistry.m(str2 + "StartIntentSenderForResult", new j(), new i());
                this.F = activityResultRegistry.m(str2 + "RequestPermissions", new g.e(), new a());
            }
            xVar4 = this.f4318v;
            if (xVar4 instanceof androidx.core.content.h) {
                ((androidx.core.content.h) xVar4).addOnConfigurationChangedListener(this.f4312p);
            }
            xVar5 = this.f4318v;
            if (xVar5 instanceof androidx.core.content.i) {
                ((androidx.core.content.i) xVar5).addOnTrimMemoryListener(this.f4313q);
            }
            xVar6 = this.f4318v;
            if (xVar6 instanceof m1) {
                ((m1) xVar6).addOnMultiWindowModeChangedListener(this.f4314r);
            }
            xVar7 = this.f4318v;
            if (xVar7 instanceof n1) {
                ((n1) xVar7).addOnPictureInPictureModeChangedListener(this.f4315s);
            }
            xVar8 = this.f4318v;
            if ((xVar8 instanceof androidx.core.view.m) || fragment != null) {
            }
            ((androidx.core.view.m) xVar8).addMenuProvider(this.f4316t);
            return;
        }
        j0Var = new g(fragment);
        k(j0Var);
        if (this.f4320x != null) {
        }
        if (xVar instanceof androidx.activity.v) {
        }
        this.P = fragment == null ? fragment.f4221x.r0(fragment) : xVar instanceof androidx.lifecycle.k0 ? i0.l(((androidx.lifecycle.k0) xVar).getViewModelStore()) : new i0(false);
        this.P.q(Q0());
        this.f4299c.A(this.P);
        xVar2 = this.f4318v;
        if (xVar2 instanceof v1.d) {
            androidx.savedstate.a savedStateRegistry2 = ((v1.d) xVar2).getSavedStateRegistry();
            savedStateRegistry2.h("android:support:fragments", new a.c() { // from class: androidx.fragment.app.e0
                @Override // androidx.savedstate.a.c
                public final Bundle a() {
                    Bundle R0;
                    R0 = f0.this.R0();
                    return R0;
                }
            });
            b10 = savedStateRegistry2.b("android:support:fragments");
            if (b10 != null) {
            }
        }
        xVar3 = this.f4318v;
        if (xVar3 instanceof f.f) {
        }
        xVar4 = this.f4318v;
        if (xVar4 instanceof androidx.core.content.h) {
        }
        xVar5 = this.f4318v;
        if (xVar5 instanceof androidx.core.content.i) {
        }
        xVar6 = this.f4318v;
        if (xVar6 instanceof m1) {
        }
        xVar7 = this.f4318v;
        if (xVar7 instanceof n1) {
        }
        xVar8 = this.f4318v;
        if (xVar8 instanceof androidx.core.view.m) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m1 */
    public Bundle R0() {
        int size;
        Bundle bundle = new Bundle();
        n0();
        Y();
        b0(true);
        this.I = true;
        this.P.q(true);
        ArrayList<String> y9 = this.f4299c.y();
        HashMap<String, Bundle> m10 = this.f4299c.m();
        if (!m10.isEmpty()) {
            ArrayList<String> z9 = this.f4299c.z();
            androidx.fragment.app.b[] bVarArr = null;
            ArrayList<androidx.fragment.app.a> arrayList = this.f4300d;
            if (arrayList != null && (size = arrayList.size()) > 0) {
                bVarArr = new androidx.fragment.app.b[size];
                for (int i10 = 0; i10 < size; i10++) {
                    bVarArr[i10] = new androidx.fragment.app.b(this.f4300d.get(i10));
                    if (J0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding back stack #" + i10 + ": " + this.f4300d.get(i10));
                    }
                }
            }
            h0 h0Var = new h0();
            h0Var.f4342e = y9;
            h0Var.f4343f = z9;
            h0Var.f4344g = bVarArr;
            h0Var.f4345h = this.f4305i.get();
            Fragment fragment = this.f4321y;
            if (fragment != null) {
                h0Var.f4346i = fragment.f4207j;
            }
            h0Var.f4347j.addAll(this.f4306j.keySet());
            h0Var.f4348k.addAll(this.f4306j.values());
            h0Var.f4349l = new ArrayList<>(this.G);
            bundle.putParcelable("state", h0Var);
            for (String str : this.f4307k.keySet()) {
                bundle.putBundle("result_" + str, this.f4307k.get(str));
            }
            for (String str2 : m10.keySet()) {
                bundle.putBundle("fragment_" + str2, m10.get(str2));
            }
        } else if (J0(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
        }
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void n(Fragment fragment) {
        if (J0(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.F) {
            fragment.F = false;
            if (fragment.f4213p) {
                return;
            }
            this.f4299c.a(fragment);
            if (J0(2)) {
                Log.v("FragmentManager", "add from attach: " + fragment);
            }
            if (K0(fragment)) {
                this.H = true;
            }
        }
    }

    void n1() {
        synchronized (this.f4297a) {
            boolean z9 = true;
            if (this.f4297a.size() != 1) {
                z9 = false;
            }
            if (z9) {
                this.f4318v.g().removeCallbacks(this.R);
                this.f4318v.g().post(this.R);
                v1();
            }
        }
    }

    public o0 o() {
        return new androidx.fragment.app.a(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o1(Fragment fragment, boolean z9) {
        ViewGroup t02 = t0(fragment);
        if (t02 == null || !(t02 instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) t02).setDrawDisappearingViewsLast(!z9);
    }

    boolean p() {
        boolean z9 = false;
        for (Fragment fragment : this.f4299c.l()) {
            if (fragment != null) {
                z9 = K0(fragment);
                continue;
            }
            if (z9) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p1(Fragment fragment, g.b bVar) {
        if (fragment.equals(g0(fragment.f4207j)) && (fragment.f4222y == null || fragment.f4221x == this)) {
            fragment.W = bVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    public int q0() {
        ArrayList<androidx.fragment.app.a> arrayList = this.f4300d;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q1(Fragment fragment) {
        if (fragment == null || (fragment.equals(g0(fragment.f4207j)) && (fragment.f4222y == null || fragment.f4221x == this))) {
            Fragment fragment2 = this.f4321y;
            this.f4321y = fragment;
            M(fragment2);
            M(this.f4321y);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public u s0() {
        return this.f4319w;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s1(Fragment fragment) {
        if (J0(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.E) {
            fragment.E = false;
            fragment.S = !fragment.S;
        }
    }

    public final void t(String str) {
        this.f4307k.remove(str);
        if (J0(2)) {
            Log.v("FragmentManager", "Clearing fragment result with key " + str);
        }
    }

    public String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder((int) RecognitionOptions.ITF);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.f4320x;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            obj = this.f4320x;
        } else {
            x<?> xVar = this.f4318v;
            if (xVar == null) {
                sb.append("null");
                sb.append("}}");
                return sb.toString();
            }
            sb.append(xVar.getClass().getSimpleName());
            sb.append("{");
            obj = this.f4318v;
        }
        sb.append(Integer.toHexString(System.identityHashCode(obj)));
        sb.append("}");
        sb.append("}}");
        return sb.toString();
    }

    public w u0() {
        w wVar = this.f4322z;
        if (wVar != null) {
            return wVar;
        }
        Fragment fragment = this.f4320x;
        return fragment != null ? fragment.f4221x.u0() : this.A;
    }

    public List<Fragment> v0() {
        return this.f4299c.o();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public m0 w(Fragment fragment) {
        m0 n10 = this.f4299c.n(fragment.f4207j);
        if (n10 != null) {
            return n10;
        }
        m0 m0Var = new m0(this.f4310n, this.f4299c, fragment);
        m0Var.o(this.f4318v.f().getClassLoader());
        m0Var.s(this.f4317u);
        return m0Var;
    }

    public x<?> w0() {
        return this.f4318v;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void x(Fragment fragment) {
        if (J0(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (fragment.F) {
            return;
        }
        fragment.F = true;
        if (fragment.f4213p) {
            if (J0(2)) {
                Log.v("FragmentManager", "remove from detach: " + fragment);
            }
            this.f4299c.u(fragment);
            if (K0(fragment)) {
                this.H = true;
            }
            r1(fragment);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LayoutInflater.Factory2 x0() {
        return this.f4302f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void y() {
        this.I = false;
        this.J = false;
        this.P.q(false);
        T(4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public z y0() {
        return this.f4310n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void z() {
        this.I = false;
        this.J = false;
        this.P.q(false);
        T(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment z0() {
        return this.f4320x;
    }
}
