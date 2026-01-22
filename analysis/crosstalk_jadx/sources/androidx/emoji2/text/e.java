package androidx.emoji2.text;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
/* loaded from: classes.dex */
public class e {

    /* renamed from: n  reason: collision with root package name */
    private static final Object f4042n = new Object();

    /* renamed from: o  reason: collision with root package name */
    private static final Object f4043o = new Object();

    /* renamed from: p  reason: collision with root package name */
    private static volatile e f4044p;

    /* renamed from: b  reason: collision with root package name */
    private final Set<AbstractC0049e> f4046b;

    /* renamed from: e  reason: collision with root package name */
    private final b f4049e;

    /* renamed from: f  reason: collision with root package name */
    final g f4050f;

    /* renamed from: g  reason: collision with root package name */
    final boolean f4051g;

    /* renamed from: h  reason: collision with root package name */
    final boolean f4052h;

    /* renamed from: i  reason: collision with root package name */
    final int[] f4053i;

    /* renamed from: j  reason: collision with root package name */
    private final boolean f4054j;

    /* renamed from: k  reason: collision with root package name */
    private final int f4055k;

    /* renamed from: l  reason: collision with root package name */
    private final int f4056l;

    /* renamed from: m  reason: collision with root package name */
    private final d f4057m;

    /* renamed from: a  reason: collision with root package name */
    private final ReadWriteLock f4045a = new ReentrantReadWriteLock();

    /* renamed from: c  reason: collision with root package name */
    private volatile int f4047c = 3;

    /* renamed from: d  reason: collision with root package name */
    private final Handler f4048d = new Handler(Looper.getMainLooper());

    /* loaded from: classes.dex */
    private static final class a extends b {

        /* renamed from: b  reason: collision with root package name */
        private volatile androidx.emoji2.text.h f4058b;

        /* renamed from: c  reason: collision with root package name */
        private volatile m f4059c;

        /* renamed from: androidx.emoji2.text.e$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0048a extends h {
            C0048a() {
            }

            @Override // androidx.emoji2.text.e.h
            public void a(Throwable th) {
                a.this.f4061a.m(th);
            }

            @Override // androidx.emoji2.text.e.h
            public void b(m mVar) {
                a.this.d(mVar);
            }
        }

        a(e eVar) {
            super(eVar);
        }

        @Override // androidx.emoji2.text.e.b
        void a() {
            try {
                this.f4061a.f4050f.a(new C0048a());
            } catch (Throwable th) {
                this.f4061a.m(th);
            }
        }

        @Override // androidx.emoji2.text.e.b
        CharSequence b(CharSequence charSequence, int i10, int i11, int i12, boolean z9) {
            return this.f4058b.h(charSequence, i10, i11, i12, z9);
        }

        @Override // androidx.emoji2.text.e.b
        void c(EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.f4059c.e());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.f4061a.f4051g);
        }

        void d(m mVar) {
            if (mVar == null) {
                this.f4061a.m(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.f4059c = mVar;
            m mVar2 = this.f4059c;
            i iVar = new i();
            d dVar = this.f4061a.f4057m;
            e eVar = this.f4061a;
            this.f4058b = new androidx.emoji2.text.h(mVar2, iVar, dVar, eVar.f4052h, eVar.f4053i);
            this.f4061a.n();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        final e f4061a;

        b(e eVar) {
            this.f4061a = eVar;
        }

        void a() {
            throw null;
        }

        CharSequence b(CharSequence charSequence, int i10, int i11, int i12, boolean z9) {
            throw null;
        }

        void c(EditorInfo editorInfo) {
            throw null;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class c {

        /* renamed from: a  reason: collision with root package name */
        final g f4062a;

        /* renamed from: b  reason: collision with root package name */
        boolean f4063b;

        /* renamed from: c  reason: collision with root package name */
        boolean f4064c;

        /* renamed from: d  reason: collision with root package name */
        int[] f4065d;

        /* renamed from: e  reason: collision with root package name */
        Set<AbstractC0049e> f4066e;

        /* renamed from: f  reason: collision with root package name */
        boolean f4067f;

        /* renamed from: g  reason: collision with root package name */
        int f4068g = -16711936;

        /* renamed from: h  reason: collision with root package name */
        int f4069h = 0;

        /* renamed from: i  reason: collision with root package name */
        d f4070i = new androidx.emoji2.text.d();

        /* JADX INFO: Access modifiers changed from: protected */
        public c(g gVar) {
            w0.h.l(gVar, "metadataLoader cannot be null.");
            this.f4062a = gVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public final g a() {
            return this.f4062a;
        }

        public c b(int i10) {
            this.f4069h = i10;
            return this;
        }
    }

    /* loaded from: classes.dex */
    public interface d {
        boolean a(CharSequence charSequence, int i10, int i11, int i12);
    }

    /* renamed from: androidx.emoji2.text.e$e  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0049e {
        public void a(Throwable th) {
        }

        public void b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class f implements Runnable {

        /* renamed from: e  reason: collision with root package name */
        private final List<AbstractC0049e> f4071e;

        /* renamed from: f  reason: collision with root package name */
        private final Throwable f4072f;

        /* renamed from: g  reason: collision with root package name */
        private final int f4073g;

        f(AbstractC0049e abstractC0049e, int i10) {
            this(Arrays.asList((AbstractC0049e) w0.h.l(abstractC0049e, "initCallback cannot be null")), i10, null);
        }

        f(Collection<AbstractC0049e> collection, int i10) {
            this(collection, i10, null);
        }

        f(Collection<AbstractC0049e> collection, int i10, Throwable th) {
            w0.h.l(collection, "initCallbacks cannot be null");
            this.f4071e = new ArrayList(collection);
            this.f4073g = i10;
            this.f4072f = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f4071e.size();
            int i10 = 0;
            if (this.f4073g != 1) {
                while (i10 < size) {
                    this.f4071e.get(i10).a(this.f4072f);
                    i10++;
                }
                return;
            }
            while (i10 < size) {
                this.f4071e.get(i10).b();
                i10++;
            }
        }
    }

    /* loaded from: classes.dex */
    public interface g {
        void a(h hVar);
    }

    /* loaded from: classes.dex */
    public static abstract class h {
        public abstract void a(Throwable th);

        public abstract void b(m mVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class i {
        i() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public androidx.emoji2.text.i a(androidx.emoji2.text.g gVar) {
            return new o(gVar);
        }
    }

    private e(c cVar) {
        this.f4051g = cVar.f4063b;
        this.f4052h = cVar.f4064c;
        this.f4053i = cVar.f4065d;
        this.f4054j = cVar.f4067f;
        this.f4055k = cVar.f4068g;
        this.f4050f = cVar.f4062a;
        this.f4056l = cVar.f4069h;
        this.f4057m = cVar.f4070i;
        l0.b bVar = new l0.b();
        this.f4046b = bVar;
        Set<AbstractC0049e> set = cVar.f4066e;
        if (set != null && !set.isEmpty()) {
            bVar.addAll(cVar.f4066e);
        }
        this.f4049e = new a(this);
        l();
    }

    public static e b() {
        e eVar;
        synchronized (f4042n) {
            eVar = f4044p;
            w0.h.n(eVar != null, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return eVar;
    }

    public static boolean e(InputConnection inputConnection, Editable editable, int i10, int i11, boolean z9) {
        return androidx.emoji2.text.h.c(inputConnection, editable, i10, i11, z9);
    }

    public static boolean f(Editable editable, int i10, KeyEvent keyEvent) {
        return androidx.emoji2.text.h.d(editable, i10, keyEvent);
    }

    public static e g(c cVar) {
        e eVar = f4044p;
        if (eVar == null) {
            synchronized (f4042n) {
                eVar = f4044p;
                if (eVar == null) {
                    eVar = new e(cVar);
                    f4044p = eVar;
                }
            }
        }
        return eVar;
    }

    public static boolean h() {
        return f4044p != null;
    }

    private boolean j() {
        return d() == 1;
    }

    private void l() {
        this.f4045a.writeLock().lock();
        try {
            if (this.f4056l == 0) {
                this.f4047c = 0;
            }
            this.f4045a.writeLock().unlock();
            if (d() == 0) {
                this.f4049e.a();
            }
        } catch (Throwable th) {
            this.f4045a.writeLock().unlock();
            throw th;
        }
    }

    public int c() {
        return this.f4055k;
    }

    public int d() {
        this.f4045a.readLock().lock();
        try {
            return this.f4047c;
        } finally {
            this.f4045a.readLock().unlock();
        }
    }

    public boolean i() {
        return this.f4054j;
    }

    public void k() {
        w0.h.n(this.f4056l == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (j()) {
            return;
        }
        this.f4045a.writeLock().lock();
        try {
            if (this.f4047c == 0) {
                return;
            }
            this.f4047c = 0;
            this.f4045a.writeLock().unlock();
            this.f4049e.a();
        } finally {
            this.f4045a.writeLock().unlock();
        }
    }

    void m(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f4045a.writeLock().lock();
        try {
            this.f4047c = 2;
            arrayList.addAll(this.f4046b);
            this.f4046b.clear();
            this.f4045a.writeLock().unlock();
            this.f4048d.post(new f(arrayList, this.f4047c, th));
        } catch (Throwable th2) {
            this.f4045a.writeLock().unlock();
            throw th2;
        }
    }

    void n() {
        ArrayList arrayList = new ArrayList();
        this.f4045a.writeLock().lock();
        try {
            this.f4047c = 1;
            arrayList.addAll(this.f4046b);
            this.f4046b.clear();
            this.f4045a.writeLock().unlock();
            this.f4048d.post(new f(arrayList, this.f4047c));
        } catch (Throwable th) {
            this.f4045a.writeLock().unlock();
            throw th;
        }
    }

    public CharSequence o(CharSequence charSequence) {
        return p(charSequence, 0, charSequence == null ? 0 : charSequence.length());
    }

    public CharSequence p(CharSequence charSequence, int i10, int i11) {
        return q(charSequence, i10, i11, Integer.MAX_VALUE);
    }

    public CharSequence q(CharSequence charSequence, int i10, int i11, int i12) {
        return r(charSequence, i10, i11, i12, 0);
    }

    public CharSequence r(CharSequence charSequence, int i10, int i11, int i12, int i13) {
        w0.h.n(j(), "Not initialized yet");
        w0.h.i(i10, "start cannot be negative");
        w0.h.i(i11, "end cannot be negative");
        w0.h.i(i12, "maxEmojiCount cannot be negative");
        w0.h.b(i10 <= i11, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        w0.h.b(i10 <= charSequence.length(), "start should be < than charSequence length");
        w0.h.b(i11 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i10 == i11) {
            return charSequence;
        }
        return this.f4049e.b(charSequence, i10, i11, i12, i13 != 1 ? i13 != 2 ? this.f4051g : false : true);
    }

    public void s(AbstractC0049e abstractC0049e) {
        w0.h.l(abstractC0049e, "initCallback cannot be null");
        this.f4045a.writeLock().lock();
        try {
            if (this.f4047c != 1 && this.f4047c != 2) {
                this.f4046b.add(abstractC0049e);
            }
            this.f4048d.post(new f(abstractC0049e, this.f4047c));
        } finally {
            this.f4045a.writeLock().unlock();
        }
    }

    public void t(AbstractC0049e abstractC0049e) {
        w0.h.l(abstractC0049e, "initCallback cannot be null");
        this.f4045a.writeLock().lock();
        try {
            this.f4046b.remove(abstractC0049e);
        } finally {
            this.f4045a.writeLock().unlock();
        }
    }

    public void u(EditorInfo editorInfo) {
        if (!j() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        this.f4049e.c(editorInfo);
    }
}
