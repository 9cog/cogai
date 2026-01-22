package io.flutter.plugin.editing;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import com.google.android.libraries.barhopper.RecognitionOptions;
import com.pichillilorenzo.flutter_inappwebview_android.R;
import e7.s;
import io.flutter.embedding.android.b0;
import io.flutter.plugin.editing.c;
import io.flutter.plugin.platform.y;
import java.util.ArrayList;
import java.util.HashMap;
/* loaded from: classes.dex */
public class k implements c.b {

    /* renamed from: a  reason: collision with root package name */
    private final View f10125a;

    /* renamed from: b  reason: collision with root package name */
    private final InputMethodManager f10126b;

    /* renamed from: c  reason: collision with root package name */
    private final AutofillManager f10127c;

    /* renamed from: d  reason: collision with root package name */
    private final s f10128d;

    /* renamed from: e  reason: collision with root package name */
    private c f10129e = new c(c.a.NO_TARGET, 0);

    /* renamed from: f  reason: collision with root package name */
    private s.b f10130f;

    /* renamed from: g  reason: collision with root package name */
    private SparseArray<s.b> f10131g;

    /* renamed from: h  reason: collision with root package name */
    private io.flutter.plugin.editing.c f10132h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f10133i;

    /* renamed from: j  reason: collision with root package name */
    private InputConnection f10134j;

    /* renamed from: k  reason: collision with root package name */
    private y f10135k;

    /* renamed from: l  reason: collision with root package name */
    private Rect f10136l;

    /* renamed from: m  reason: collision with root package name */
    private ImeSyncDeferringInsetsCallback f10137m;

    /* renamed from: n  reason: collision with root package name */
    private s.e f10138n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f10139o;

    /* loaded from: classes.dex */
    class a implements s.f {
        a() {
        }

        @Override // e7.s.f
        public void a() {
            k kVar = k.this;
            kVar.E(kVar.f10125a);
        }

        @Override // e7.s.f
        public void b(String str, Bundle bundle) {
            k.this.A(str, bundle);
        }

        @Override // e7.s.f
        public void c(int i10, boolean z9) {
            k.this.B(i10, z9);
        }

        @Override // e7.s.f
        public void d(double d10, double d11, double[] dArr) {
            k.this.z(d10, d11, dArr);
        }

        @Override // e7.s.f
        public void e() {
            k.this.w();
        }

        @Override // e7.s.f
        public void f(boolean z9) {
            if (Build.VERSION.SDK_INT < 26 || k.this.f10127c == null) {
                return;
            }
            if (z9) {
                k.this.f10127c.commit();
            } else {
                k.this.f10127c.cancel();
            }
        }

        @Override // e7.s.f
        public void g() {
            k.this.l();
        }

        @Override // e7.s.f
        public void h(int i10, s.b bVar) {
            k.this.C(i10, bVar);
        }

        @Override // e7.s.f
        public void i(s.e eVar) {
            k kVar = k.this;
            kVar.D(kVar.f10125a, eVar);
        }

        @Override // e7.s.f
        public void j() {
            if (k.this.f10129e.f10145a == c.a.PHYSICAL_DISPLAY_PLATFORM_VIEW) {
                k.this.x();
                return;
            }
            k kVar = k.this;
            kVar.r(kVar.f10125a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f10141a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ double[] f10142b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ double[] f10143c;

        b(boolean z9, double[] dArr, double[] dArr2) {
            this.f10141a = z9;
            this.f10142b = dArr;
            this.f10143c = dArr2;
        }

        @Override // io.flutter.plugin.editing.k.d
        public void a(double d10, double d11) {
            double d12 = 1.0d;
            if (!this.f10141a) {
                double[] dArr = this.f10142b;
                d12 = 1.0d / (((dArr[3] * d10) + (dArr[7] * d11)) + dArr[15]);
            }
            double[] dArr2 = this.f10142b;
            double d13 = ((dArr2[0] * d10) + (dArr2[4] * d11) + dArr2[12]) * d12;
            double d14 = ((dArr2[1] * d10) + (dArr2[5] * d11) + dArr2[13]) * d12;
            double[] dArr3 = this.f10143c;
            if (d13 < dArr3[0]) {
                dArr3[0] = d13;
            } else if (d13 > dArr3[1]) {
                dArr3[1] = d13;
            }
            if (d14 < dArr3[2]) {
                dArr3[2] = d14;
            } else if (d14 > dArr3[3]) {
                dArr3[3] = d14;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        a f10145a;

        /* renamed from: b  reason: collision with root package name */
        int f10146b;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public enum a {
            NO_TARGET,
            FRAMEWORK_CLIENT,
            VIRTUAL_DISPLAY_PLATFORM_VIEW,
            PHYSICAL_DISPLAY_PLATFORM_VIEW
        }

        public c(a aVar, int i10) {
            this.f10145a = aVar;
            this.f10146b = i10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface d {
        void a(double d10, double d11);
    }

    @SuppressLint({"NewApi"})
    public k(View view, s sVar, y yVar) {
        Object systemService;
        this.f10125a = view;
        AutofillManager autofillManager = null;
        this.f10132h = new io.flutter.plugin.editing.c(null, view);
        this.f10126b = (InputMethodManager) view.getContext().getSystemService("input_method");
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 26) {
            systemService = view.getContext().getSystemService(AutofillManager.class);
            autofillManager = (AutofillManager) systemService;
        }
        this.f10127c = autofillManager;
        if (i10 >= 30) {
            ImeSyncDeferringInsetsCallback imeSyncDeferringInsetsCallback = new ImeSyncDeferringInsetsCallback(view);
            this.f10137m = imeSyncDeferringInsetsCallback;
            imeSyncDeferringInsetsCallback.install();
        }
        this.f10128d = sVar;
        sVar.n(new a());
        sVar.k();
        this.f10135k = yVar;
        yVar.D(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(int i10, boolean z9) {
        if (!z9) {
            this.f10129e = new c(c.a.PHYSICAL_DISPLAY_PLATFORM_VIEW, i10);
            this.f10134j = null;
            return;
        }
        this.f10125a.requestFocus();
        this.f10129e = new c(c.a.VIRTUAL_DISPLAY_PLATFORM_VIEW, i10);
        this.f10126b.restartInput(this.f10125a);
        this.f10133i = false;
    }

    private void G(s.b bVar) {
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        if (bVar == null || bVar.f8535j == null) {
            this.f10131g = null;
            return;
        }
        s.b[] bVarArr = bVar.f8537l;
        SparseArray<s.b> sparseArray = new SparseArray<>();
        this.f10131g = sparseArray;
        if (bVarArr == null) {
            sparseArray.put(bVar.f8535j.f8538a.hashCode(), bVar);
            return;
        }
        for (s.b bVar2 : bVarArr) {
            s.b.a aVar = bVar2.f8535j;
            if (aVar != null) {
                this.f10131g.put(aVar.f8538a.hashCode(), bVar2);
                this.f10127c.notifyValueChanged(this.f10125a, aVar.f8538a.hashCode(), AutofillValue.forText(aVar.f8540c.f8545a));
            }
        }
    }

    private static boolean m(s.e eVar, s.e eVar2) {
        int i10 = eVar.f8549e - eVar.f8548d;
        if (i10 != eVar2.f8549e - eVar2.f8548d) {
            return true;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (eVar.f8545a.charAt(eVar.f8548d + i11) != eVar2.f8545a.charAt(eVar2.f8548d + i11)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(View view) {
        x();
        this.f10126b.hideSoftInputFromWindow(view.getApplicationWindowToken(), 0);
    }

    private static int s(s.c cVar, boolean z9, boolean z10, boolean z11, boolean z12, s.d dVar) {
        s.g gVar = cVar.f8542a;
        if (gVar == s.g.DATETIME) {
            return 4;
        }
        if (gVar == s.g.NUMBER) {
            int i10 = cVar.f8543b ? 4098 : 2;
            return cVar.f8544c ? i10 | 8192 : i10;
        } else if (gVar == s.g.PHONE) {
            return 3;
        } else {
            if (gVar == s.g.NONE) {
                return 0;
            }
            int i11 = 1;
            if (gVar == s.g.MULTILINE) {
                i11 = 131073;
            } else if (gVar == s.g.EMAIL_ADDRESS) {
                i11 = 33;
            } else if (gVar == s.g.URL) {
                i11 = 17;
            } else if (gVar == s.g.VISIBLE_PASSWORD) {
                i11 = 145;
            } else if (gVar == s.g.NAME) {
                i11 = 97;
            } else if (gVar == s.g.POSTAL_ADDRESS) {
                i11 = R.styleable.AppCompatTheme_toolbarStyle;
            }
            if (z9) {
                i11 = i11 | 524288 | RecognitionOptions.ITF;
            } else {
                if (z10) {
                    i11 |= RecognitionOptions.TEZ_CODE;
                }
                if (!z11) {
                    i11 = i11 | 524288 | 144;
                }
            }
            return dVar == s.d.CHARACTERS ? i11 | RecognitionOptions.AZTEC : dVar == s.d.WORDS ? i11 | 8192 : dVar == s.d.SENTENCES ? i11 | 16384 : i11;
        }
    }

    private boolean u() {
        return this.f10131g != null;
    }

    private void v(String str) {
        if (Build.VERSION.SDK_INT < 26 || this.f10127c == null || !u()) {
            return;
        }
        this.f10127c.notifyValueChanged(this.f10125a, this.f10130f.f8535j.f8538a.hashCode(), AutofillValue.forText(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w() {
        if (Build.VERSION.SDK_INT < 26 || this.f10127c == null || !u()) {
            return;
        }
        String str = this.f10130f.f8535j.f8538a;
        int[] iArr = new int[2];
        this.f10125a.getLocationOnScreen(iArr);
        Rect rect = new Rect(this.f10136l);
        rect.offset(iArr[0], iArr[1]);
        this.f10127c.notifyViewEntered(this.f10125a, str.hashCode(), rect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        s.b bVar;
        if (Build.VERSION.SDK_INT < 26 || this.f10127c == null || (bVar = this.f10130f) == null || bVar.f8535j == null || !u()) {
            return;
        }
        this.f10127c.notifyViewExited(this.f10125a, this.f10130f.f8535j.f8538a.hashCode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(double d10, double d11, double[] dArr) {
        double[] dArr2 = new double[4];
        boolean z9 = dArr[3] == 0.0d && dArr[7] == 0.0d && dArr[15] == 1.0d;
        double d12 = dArr[12];
        double d13 = dArr[15];
        double d14 = d12 / d13;
        dArr2[1] = d14;
        dArr2[0] = d14;
        double d15 = dArr[13] / d13;
        dArr2[3] = d15;
        dArr2[2] = d15;
        b bVar = new b(z9, dArr, dArr2);
        bVar.a(d10, 0.0d);
        bVar.a(d10, d11);
        bVar.a(0.0d, d11);
        Float valueOf = Float.valueOf(this.f10125a.getContext().getResources().getDisplayMetrics().density);
        this.f10136l = new Rect((int) (dArr2[0] * valueOf.floatValue()), (int) (dArr2[2] * valueOf.floatValue()), (int) Math.ceil(dArr2[1] * valueOf.floatValue()), (int) Math.ceil(dArr2[3] * valueOf.floatValue()));
    }

    public void A(String str, Bundle bundle) {
        this.f10126b.sendAppPrivateCommand(this.f10125a, str, bundle);
    }

    void C(int i10, s.b bVar) {
        x();
        this.f10130f = bVar;
        this.f10129e = new c(c.a.FRAMEWORK_CLIENT, i10);
        this.f10132h.l(this);
        s.b.a aVar = bVar.f8535j;
        this.f10132h = new io.flutter.plugin.editing.c(aVar != null ? aVar.f8540c : null, this.f10125a);
        G(bVar);
        this.f10133i = true;
        F();
        this.f10136l = null;
        this.f10132h.a(this);
    }

    void D(View view, s.e eVar) {
        s.e eVar2;
        if (!this.f10133i && (eVar2 = this.f10138n) != null && eVar2.b()) {
            boolean m10 = m(this.f10138n, eVar);
            this.f10133i = m10;
            if (m10) {
                r6.b.e("TextInputPlugin", "Composing region changed by the framework. Restarting the input method.");
            }
        }
        this.f10138n = eVar;
        this.f10132h.n(eVar);
        if (this.f10133i) {
            this.f10126b.restartInput(view);
            this.f10133i = false;
        }
    }

    void E(View view) {
        s.c cVar;
        s.b bVar = this.f10130f;
        if (bVar != null && (cVar = bVar.f8532g) != null && cVar.f8542a == s.g.NONE) {
            r(view);
            return;
        }
        view.requestFocus();
        this.f10126b.showSoftInput(view, 0);
    }

    public void F() {
        if (this.f10129e.f10145a == c.a.VIRTUAL_DISPLAY_PLATFORM_VIEW) {
            this.f10139o = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004d, code lost:
        if (r7 == r1.f8549e) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ac  */
    @Override // io.flutter.plugin.editing.c.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(boolean z9, boolean z10, boolean z11) {
        boolean z12;
        if (z9) {
            v(this.f10132h.toString());
        }
        int i10 = this.f10132h.i();
        int h10 = this.f10132h.h();
        int g10 = this.f10132h.g();
        int f10 = this.f10132h.f();
        ArrayList<e> e10 = this.f10132h.e();
        if (this.f10138n != null) {
            if (this.f10132h.toString().equals(this.f10138n.f8545a)) {
                s.e eVar = this.f10138n;
                if (i10 == eVar.f8546b) {
                    if (h10 == eVar.f8547c) {
                        if (g10 == eVar.f8548d) {
                        }
                    }
                }
            }
            z12 = false;
            if (!z12) {
                this.f10132h.c();
                return;
            }
            r6.b.f("TextInputPlugin", "send EditingState to flutter: " + this.f10132h.toString());
            if (this.f10130f.f8530e) {
                this.f10128d.q(this.f10129e.f10146b, e10);
                this.f10132h.c();
            } else {
                this.f10128d.p(this.f10129e.f10146b, this.f10132h.toString(), i10, h10, g10, f10);
            }
            this.f10138n = new s.e(this.f10132h.toString(), i10, h10, g10, f10);
            return;
        }
        z12 = true;
        if (!z12) {
        }
    }

    public void j(SparseArray<AutofillValue> sparseArray) {
        s.b bVar;
        s.b.a aVar;
        s.b.a aVar2;
        if (Build.VERSION.SDK_INT < 26 || (bVar = this.f10130f) == null || this.f10131g == null || (aVar = bVar.f8535j) == null) {
            return;
        }
        HashMap<String, s.e> hashMap = new HashMap<>();
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            s.b bVar2 = this.f10131g.get(sparseArray.keyAt(i10));
            if (bVar2 != null && (aVar2 = bVar2.f8535j) != null) {
                String charSequence = sparseArray.valueAt(i10).getTextValue().toString();
                s.e eVar = new s.e(charSequence, charSequence.length(), charSequence.length(), -1, -1);
                if (aVar2.f8538a.equals(aVar.f8538a)) {
                    this.f10132h.n(eVar);
                } else {
                    hashMap.put(aVar2.f8538a, eVar);
                }
            }
        }
        this.f10128d.r(this.f10129e.f10146b, hashMap);
    }

    public void k(int i10) {
        c cVar = this.f10129e;
        c.a aVar = cVar.f10145a;
        if ((aVar == c.a.VIRTUAL_DISPLAY_PLATFORM_VIEW || aVar == c.a.PHYSICAL_DISPLAY_PLATFORM_VIEW) && cVar.f10146b == i10) {
            this.f10129e = new c(c.a.NO_TARGET, 0);
            x();
            this.f10126b.hideSoftInputFromWindow(this.f10125a.getApplicationWindowToken(), 0);
            this.f10126b.restartInput(this.f10125a);
            this.f10133i = false;
        }
    }

    void l() {
        if (this.f10129e.f10145a == c.a.VIRTUAL_DISPLAY_PLATFORM_VIEW) {
            return;
        }
        this.f10132h.l(this);
        x();
        this.f10130f = null;
        G(null);
        this.f10129e = new c(c.a.NO_TARGET, 0);
        F();
        this.f10136l = null;
        this.f10126b.restartInput(this.f10125a);
    }

    public InputConnection n(View view, b0 b0Var, EditorInfo editorInfo) {
        c cVar = this.f10129e;
        c.a aVar = cVar.f10145a;
        if (aVar == c.a.NO_TARGET) {
            this.f10134j = null;
            return null;
        } else if (aVar == c.a.PHYSICAL_DISPLAY_PLATFORM_VIEW) {
            return null;
        } else {
            if (aVar == c.a.VIRTUAL_DISPLAY_PLATFORM_VIEW) {
                if (this.f10139o) {
                    return this.f10134j;
                }
                InputConnection onCreateInputConnection = this.f10135k.b(cVar.f10146b).onCreateInputConnection(editorInfo);
                this.f10134j = onCreateInputConnection;
                return onCreateInputConnection;
            }
            s.b bVar = this.f10130f;
            int s9 = s(bVar.f8532g, bVar.f8526a, bVar.f8527b, bVar.f8528c, bVar.f8529d, bVar.f8531f);
            editorInfo.inputType = s9;
            editorInfo.imeOptions = 33554432;
            if (Build.VERSION.SDK_INT >= 26 && !this.f10130f.f8529d) {
                editorInfo.imeOptions = 33554432 | 16777216;
            }
            Integer num = this.f10130f.f8533h;
            int intValue = num == null ? (s9 & 131072) != 0 ? 1 : 6 : num.intValue();
            s.b bVar2 = this.f10130f;
            String str = bVar2.f8534i;
            if (str != null) {
                editorInfo.actionLabel = str;
                editorInfo.actionId = intValue;
            }
            editorInfo.imeOptions = intValue | editorInfo.imeOptions;
            String[] strArr = bVar2.f8536k;
            if (strArr != null) {
                a1.b.d(editorInfo, strArr);
            }
            io.flutter.plugin.editing.b bVar3 = new io.flutter.plugin.editing.b(view, this.f10129e.f10146b, this.f10128d, b0Var, this.f10132h, editorInfo);
            editorInfo.initialSelStart = this.f10132h.i();
            editorInfo.initialSelEnd = this.f10132h.h();
            this.f10134j = bVar3;
            return bVar3;
        }
    }

    @SuppressLint({"NewApi"})
    public void o() {
        this.f10135k.Q();
        this.f10128d.n(null);
        x();
        this.f10132h.l(this);
        ImeSyncDeferringInsetsCallback imeSyncDeferringInsetsCallback = this.f10137m;
        if (imeSyncDeferringInsetsCallback != null) {
            imeSyncDeferringInsetsCallback.remove();
        }
    }

    public InputMethodManager p() {
        return this.f10126b;
    }

    public boolean q(KeyEvent keyEvent) {
        InputConnection inputConnection;
        if (!p().isAcceptingText() || (inputConnection = this.f10134j) == null) {
            return false;
        }
        return inputConnection instanceof io.flutter.plugin.editing.b ? ((io.flutter.plugin.editing.b) inputConnection).f(keyEvent) : inputConnection.sendKeyEvent(keyEvent);
    }

    public void t() {
        if (this.f10129e.f10145a == c.a.VIRTUAL_DISPLAY_PLATFORM_VIEW) {
            this.f10139o = true;
        }
    }

    public void y(ViewStructure viewStructure, int i10) {
        AutofillId autofillId;
        Rect rect;
        if (Build.VERSION.SDK_INT < 26 || !u()) {
            return;
        }
        String str = this.f10130f.f8535j.f8538a;
        autofillId = viewStructure.getAutofillId();
        for (int i11 = 0; i11 < this.f10131g.size(); i11++) {
            int keyAt = this.f10131g.keyAt(i11);
            s.b.a aVar = this.f10131g.valueAt(i11).f8535j;
            if (aVar != null) {
                viewStructure.addChildCount(1);
                ViewStructure newChild = viewStructure.newChild(i11);
                newChild.setAutofillId(autofillId, keyAt);
                String[] strArr = aVar.f8539b;
                if (strArr.length > 0) {
                    newChild.setAutofillHints(strArr);
                }
                newChild.setAutofillType(1);
                newChild.setVisibility(0);
                String str2 = aVar.f8541d;
                if (str2 != null) {
                    newChild.setHint(str2);
                }
                if (str.hashCode() != keyAt || (rect = this.f10136l) == null) {
                    newChild.setDimens(0, 0, 0, 0, 1, 1);
                    newChild.setAutofillValue(AutofillValue.forText(aVar.f8540c.f8545a));
                } else {
                    newChild.setDimens(rect.left, rect.top, 0, 0, rect.width(), this.f10136l.height());
                    newChild.setAutofillValue(AutofillValue.forText(this.f10132h));
                }
            }
        }
    }
}
