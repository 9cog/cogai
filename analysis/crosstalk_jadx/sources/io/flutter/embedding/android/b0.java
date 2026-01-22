package io.flutter.embedding.android;

import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import e7.f;
import io.flutter.plugin.editing.b;
import java.util.HashSet;
import java.util.Map;
/* loaded from: classes.dex */
public class b0 implements b.a, f.b {

    /* renamed from: a  reason: collision with root package name */
    protected final d[] f9810a;

    /* renamed from: b  reason: collision with root package name */
    private final HashSet<KeyEvent> f9811b = new HashSet<>();

    /* renamed from: c  reason: collision with root package name */
    private final e f9812c;

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private int f9813a = 0;

        /* JADX INFO: Access modifiers changed from: package-private */
        public Character a(int i10) {
            char c10 = (char) i10;
            if ((Integer.MIN_VALUE & i10) != 0) {
                int i11 = i10 & Integer.MAX_VALUE;
                int i12 = this.f9813a;
                if (i12 != 0) {
                    i11 = KeyCharacterMap.getDeadChar(i12, i11);
                }
                this.f9813a = i11;
            } else {
                int i13 = this.f9813a;
                if (i13 != 0) {
                    int deadChar = KeyCharacterMap.getDeadChar(i13, i10);
                    if (deadChar > 0) {
                        c10 = (char) deadChar;
                    }
                    this.f9813a = 0;
                }
            }
            return Character.valueOf(c10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class c {

        /* renamed from: a  reason: collision with root package name */
        final KeyEvent f9814a;

        /* renamed from: b  reason: collision with root package name */
        int f9815b;

        /* renamed from: c  reason: collision with root package name */
        boolean f9816c = false;

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes.dex */
        public class a implements d.a {

            /* renamed from: a  reason: collision with root package name */
            boolean f9818a;

            private a() {
                this.f9818a = false;
            }

            @Override // io.flutter.embedding.android.b0.d.a
            public void a(boolean z9) {
                if (this.f9818a) {
                    throw new IllegalStateException("The onKeyEventHandledCallback should be called exactly once.");
                }
                this.f9818a = true;
                c cVar = c.this;
                int i10 = cVar.f9815b - 1;
                cVar.f9815b = i10;
                boolean z10 = z9 | cVar.f9816c;
                cVar.f9816c = z10;
                if (i10 != 0 || z10) {
                    return;
                }
                b0.this.e(cVar.f9814a);
            }
        }

        c(KeyEvent keyEvent) {
            this.f9815b = b0.this.f9810a.length;
            this.f9814a = keyEvent;
        }

        public d.a a() {
            return new a();
        }
    }

    /* loaded from: classes.dex */
    public interface d {

        /* loaded from: classes.dex */
        public interface a {
            void a(boolean z9);
        }

        void a(KeyEvent keyEvent, a aVar);
    }

    /* loaded from: classes.dex */
    public interface e {
        void f(KeyEvent keyEvent);

        f7.c getBinaryMessenger();

        boolean l(KeyEvent keyEvent);
    }

    public b0(e eVar) {
        this.f9812c = eVar;
        this.f9810a = new d[]{new a0(eVar.getBinaryMessenger()), new v(new e7.e(eVar.getBinaryMessenger()))};
        new e7.f(eVar.getBinaryMessenger()).b(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(KeyEvent keyEvent) {
        e eVar = this.f9812c;
        if (eVar == null || eVar.l(keyEvent)) {
            return;
        }
        this.f9811b.add(keyEvent);
        this.f9812c.f(keyEvent);
        if (this.f9811b.remove(keyEvent)) {
            r6.b.g("KeyboardManager", "A redispatched key event was consumed before reaching KeyboardManager");
        }
    }

    @Override // io.flutter.plugin.editing.b.a
    public boolean a(KeyEvent keyEvent) {
        if (this.f9811b.remove(keyEvent)) {
            return false;
        }
        if (this.f9810a.length <= 0) {
            e(keyEvent);
            return true;
        }
        c cVar = new c(keyEvent);
        for (d dVar : this.f9810a) {
            dVar.a(keyEvent, cVar.a());
        }
        return true;
    }

    @Override // e7.f.b
    public Map<Long, Long> b() {
        return ((a0) this.f9810a[0]).h();
    }

    public void d() {
        int size = this.f9811b.size();
        if (size > 0) {
            r6.b.g("KeyboardManager", "A KeyboardManager was destroyed with " + String.valueOf(size) + " unhandled redispatch event(s).");
        }
    }
}
