package v0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import v0.i;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    static final l0.e<String, Typeface> f15701a = new l0.e<>(16);

    /* renamed from: b  reason: collision with root package name */
    private static final ExecutorService f15702b = j.a("fonts-androidx", 10, ModuleDescriptor.MODULE_VERSION);

    /* renamed from: c  reason: collision with root package name */
    static final Object f15703c = new Object();

    /* renamed from: d  reason: collision with root package name */
    static final l0.g<String, ArrayList<w0.a<e>>> f15704d = new l0.g<>();

    /* loaded from: classes.dex */
    class a implements Callable<e> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f15705a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f15706b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ g f15707c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f15708d;

        a(String str, Context context, g gVar, int i10) {
            this.f15705a = str;
            this.f15706b = context;
            this.f15707c = gVar;
            this.f15708d = i10;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public e call() {
            return h.c(this.f15705a, this.f15706b, this.f15707c, this.f15708d);
        }
    }

    /* loaded from: classes.dex */
    class b implements w0.a<e> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ v0.a f15709a;

        b(v0.a aVar) {
            this.f15709a = aVar;
        }

        @Override // w0.a
        /* renamed from: a */
        public void accept(e eVar) {
            if (eVar == null) {
                eVar = new e(-3);
            }
            this.f15709a.b(eVar);
        }
    }

    /* loaded from: classes.dex */
    class c implements Callable<e> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f15710a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f15711b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ g f15712c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f15713d;

        c(String str, Context context, g gVar, int i10) {
            this.f15710a = str;
            this.f15711b = context;
            this.f15712c = gVar;
            this.f15713d = i10;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public e call() {
            try {
                return h.c(this.f15710a, this.f15711b, this.f15712c, this.f15713d);
            } catch (Throwable unused) {
                return new e(-3);
            }
        }
    }

    /* loaded from: classes.dex */
    class d implements w0.a<e> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f15714a;

        d(String str) {
            this.f15714a = str;
        }

        @Override // w0.a
        /* renamed from: a */
        public void accept(e eVar) {
            synchronized (h.f15703c) {
                l0.g<String, ArrayList<w0.a<e>>> gVar = h.f15704d;
                ArrayList<w0.a<e>> arrayList = gVar.get(this.f15714a);
                if (arrayList == null) {
                    return;
                }
                gVar.remove(this.f15714a);
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    arrayList.get(i10).accept(eVar);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        final Typeface f15715a;

        /* renamed from: b  reason: collision with root package name */
        final int f15716b;

        e(int i10) {
            this.f15715a = null;
            this.f15716b = i10;
        }

        @SuppressLint({"WrongConstant"})
        e(Typeface typeface) {
            this.f15715a = typeface;
            this.f15716b = 0;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @SuppressLint({"WrongConstant"})
        public boolean a() {
            return this.f15716b == 0;
        }
    }

    private static String a(g gVar, int i10) {
        return gVar.d() + "-" + i10;
    }

    @SuppressLint({"WrongConstant"})
    private static int b(i.a aVar) {
        int i10 = 1;
        if (aVar.c() != 0) {
            return aVar.c() != 1 ? -3 : -2;
        }
        i.b[] b10 = aVar.b();
        if (b10 != null && b10.length != 0) {
            i10 = 0;
            for (i.b bVar : b10) {
                int b11 = bVar.b();
                if (b11 != 0) {
                    if (b11 < 0) {
                        return -3;
                    }
                    return b11;
                }
            }
        }
        return i10;
    }

    static e c(String str, Context context, g gVar, int i10) {
        l0.e<String, Typeface> eVar = f15701a;
        Typeface c10 = eVar.c(str);
        if (c10 != null) {
            return new e(c10);
        }
        try {
            i.a e10 = v0.e.e(context, gVar, null);
            int b10 = b(e10);
            if (b10 != 0) {
                return new e(b10);
            }
            Typeface b11 = androidx.core.graphics.f.b(context, null, e10.b(), i10);
            if (b11 != null) {
                eVar.d(str, b11);
                return new e(b11);
            }
            return new e(-3);
        } catch (PackageManager.NameNotFoundException unused) {
            return new e(-1);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Typeface d(Context context, g gVar, int i10, Executor executor, v0.a aVar) {
        String a10 = a(gVar, i10);
        Typeface c10 = f15701a.c(a10);
        if (c10 != null) {
            aVar.b(new e(c10));
            return c10;
        }
        b bVar = new b(aVar);
        synchronized (f15703c) {
            l0.g<String, ArrayList<w0.a<e>>> gVar2 = f15704d;
            ArrayList<w0.a<e>> arrayList = gVar2.get(a10);
            if (arrayList != null) {
                arrayList.add(bVar);
                return null;
            }
            ArrayList<w0.a<e>> arrayList2 = new ArrayList<>();
            arrayList2.add(bVar);
            gVar2.put(a10, arrayList2);
            c cVar = new c(a10, context, gVar, i10);
            if (executor == null) {
                executor = f15702b;
            }
            j.b(executor, cVar, new d(a10));
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Typeface e(Context context, g gVar, v0.a aVar, int i10, int i11) {
        String a10 = a(gVar, i10);
        Typeface c10 = f15701a.c(a10);
        if (c10 != null) {
            aVar.b(new e(c10));
            return c10;
        } else if (i11 == -1) {
            e c11 = c(a10, context, gVar, i10);
            aVar.b(c11);
            return c11.f15715a;
        } else {
            try {
                e eVar = (e) j.c(f15702b, new a(a10, context, gVar, i10), i11);
                aVar.b(eVar);
                return eVar.f15715a;
            } catch (InterruptedException unused) {
                aVar.b(new e(-3));
                return null;
            }
        }
    }
}
