package k1;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final b f11059a;

    /* renamed from: b  reason: collision with root package name */
    private int f11060b = Integer.MAX_VALUE;

    /* renamed from: c  reason: collision with root package name */
    private int f11061c = 0;

    /* renamed from: k1.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0155a extends b {

        /* renamed from: a  reason: collision with root package name */
        private final EditText f11062a;

        /* renamed from: b  reason: collision with root package name */
        private final g f11063b;

        C0155a(EditText editText, boolean z9) {
            this.f11062a = editText;
            g gVar = new g(editText, z9);
            this.f11063b = gVar;
            editText.addTextChangedListener(gVar);
            editText.setEditableFactory(k1.b.getInstance());
        }

        @Override // k1.a.b
        KeyListener a(KeyListener keyListener) {
            if (keyListener instanceof e) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            return keyListener instanceof NumberKeyListener ? keyListener : new e(keyListener);
        }

        @Override // k1.a.b
        InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
            return inputConnection instanceof c ? inputConnection : new c(this.f11062a, inputConnection, editorInfo);
        }

        @Override // k1.a.b
        void c(boolean z9) {
            this.f11063b.c(z9);
        }
    }

    /* loaded from: classes.dex */
    static class b {
        b() {
        }

        KeyListener a(KeyListener keyListener) {
            throw null;
        }

        InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
            throw null;
        }

        void c(boolean z9) {
            throw null;
        }
    }

    public a(EditText editText, boolean z9) {
        w0.h.l(editText, "editText cannot be null");
        this.f11059a = new C0155a(editText, z9);
    }

    public KeyListener a(KeyListener keyListener) {
        return this.f11059a.a(keyListener);
    }

    public InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.f11059a.b(inputConnection, editorInfo);
    }

    public void c(boolean z9) {
        this.f11059a.c(z9);
    }
}
