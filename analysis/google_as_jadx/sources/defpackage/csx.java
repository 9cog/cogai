package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.animation.Animation;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import android.widget.TextView;
import com.google.android.libraries.barhopper.Barcode;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
/* compiled from: PG */
/* renamed from: csx  reason: default package */
/* loaded from: classes.dex */
public final class csx {
    public final Object a;
    public final Object b;

    public csx(int i, int i2) {
        this.a = new int[]{i, i2};
        this.b = new float[]{0.0f, 1.0f};
    }

    private final String E(String str) {
        return str.toLowerCase((Locale) this.b).replaceAll("\\p{IsPunctuation}", "");
    }

    private final List F(String str) {
        ArrayList arrayList = new ArrayList();
        ((BreakIterator) this.a).setText(str);
        ((BreakIterator) this.a).last();
        int previous = ((BreakIterator) this.a).previous();
        for (int i = 0; i < 2 && previous != -1 && previous > 0; i++) {
            arrayList.add(Integer.valueOf(previous));
            previous = ((BreakIterator) this.a).previous();
        }
        return arrayList;
    }

    public static final boolean k(KeyListener keyListener) {
        if (!(keyListener instanceof NumberKeyListener)) {
            return true;
        }
        return false;
    }

    public static final KeyListener l(KeyListener keyListener) {
        if (k(keyListener) && !(keyListener instanceof zr)) {
            if (keyListener == null) {
                return null;
            }
            if (!(keyListener instanceof NumberKeyListener)) {
                return new zr(keyListener);
            }
            return keyListener;
        }
        return keyListener;
    }

    public final void A(ac acVar, boolean z) {
        ogo.e(acVar, "f");
        ac acVar2 = ((bd) this.a).n;
        if (acVar2 != null) {
            acVar2.F().w.A(acVar, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            bdx bdxVar = (bdx) it.next();
            if (!z) {
                Object obj = bdxVar.a;
                kbj kbjVar = (kbj) obj;
                if (acVar.equals(kbjVar.c)) {
                    csx csxVar = ((bd) kbjVar.a).w;
                    synchronized (csxVar.b) {
                        int size = ((CopyOnWriteArrayList) csxVar.b).size();
                        int i = 0;
                        while (true) {
                            if (i >= size) {
                                break;
                            } else if (((bdx) ((CopyOnWriteArrayList) csxVar.b).get(i)).a == obj) {
                                ((CopyOnWriteArrayList) csxVar.b).remove(i);
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                    eqe.a((Activity) kbjVar.b, 1);
                } else {
                    continue;
                }
            }
        }
    }

    public final /* synthetic */ void B(bdx bdxVar) {
        D(bdxVar, null);
    }

    public final void C(bdx bdxVar, int i) {
        ogo.e(bdxVar, "workSpecId");
        ((anm) this.b).n(new ayc((arh) this.a, bdxVar, false, i));
    }

    public final void D(final bdx bdxVar, final abo aboVar) {
        ((anm) this.b).n(new Runnable() { // from class: asi
            @Override // java.lang.Runnable
            public final void run() {
                ((arh) csx.this.a).g(bdxVar);
            }
        });
    }

    public final String a(String str, String str2) {
        if (!str.startsWith(str2)) {
            HashMap hashMap = new HashMap();
            for (Integer num : F(str2)) {
                String substring = str2.substring(0, num.intValue());
                if (!substring.isEmpty()) {
                    hashMap.put(E(substring), substring);
                }
            }
            for (Integer num2 : F(str)) {
                String E = E(str.substring(0, num2.intValue()));
                if (hashMap.containsKey(E)) {
                    return String.valueOf((String) hashMap.get(E)).concat(String.valueOf(str.substring(num2.intValue())));
                }
            }
        }
        return str;
    }

    public final void b() {
        ((ajj) this.b).a();
    }

    public final void c(Bundle bundle) {
        ajj ajjVar = (ajj) this.b;
        if (!ajjVar.c) {
            ajjVar.a();
        }
        if (!ajjVar.a.J().a.a(aay.STARTED)) {
            if (!ajjVar.e) {
                Bundle bundle2 = null;
                if (bundle != null && bundle.containsKey("androidx.lifecycle.BundlableSavedStateRegistry.key")) {
                    if (bundle.containsKey("androidx.lifecycle.BundlableSavedStateRegistry.key")) {
                        bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
                        if (bundle2 == null) {
                            throw new IllegalStateException("The saved state value associated with the key 'androidx.lifecycle.BundlableSavedStateRegistry.key' is either null or not of the expected type. This might happen if the value was saved with a different type or if the saved state has been modified unexpectedly.");
                        }
                    } else {
                        throw new IllegalArgumentException("No saved state was found associated with the key 'androidx.lifecycle.BundlableSavedStateRegistry.key'.");
                    }
                }
                ajjVar.d = bundle2;
                ajjVar.e = true;
                return;
            }
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        aay aayVar = ajjVar.a.J().a;
        Objects.toString(aayVar);
        throw new IllegalStateException("performRestore cannot be called when owner is ".concat(String.valueOf(aayVar)));
    }

    public final void d(Bundle bundle) {
        ogo.e(bundle, "outBundle");
        ogo.e(bundle, "outBundle");
        Bundle z = wl.z((ocb[]) Arrays.copyOf(new ocb[0], 0));
        ajh.a(z);
        Object obj = this.b;
        ajj ajjVar = (ajj) obj;
        Bundle bundle2 = ajjVar.d;
        if (bundle2 != null) {
            z.putAll(bundle2);
        }
        synchronized (ajjVar.g) {
            for (Map.Entry entry : ((ajj) obj).b.entrySet()) {
                z.putBundle((String) entry.getKey(), ((aje) entry.getValue()).a());
            }
        }
        if (!z.isEmpty()) {
            ajh.a(bundle);
            bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", z);
        }
    }

    public final void e() {
        synchronized (this) {
            ((oja) this.a).a();
            if (((oja) this.a).b < 0) {
                throw new IllegalStateException("Unbalanced call to unblock() detected.");
            }
        }
    }

    public final boolean f() {
        synchronized (this) {
            if (((oiz) this.b).b()) {
                return false;
            }
            ((oja) this.a).b();
            return true;
        }
    }

    public final void g(Context context, Uri uri) {
        ((Intent) this.a).setData(uri);
        context.startActivity((Intent) this.a, (Bundle) this.b);
    }

    public final void h() {
        ((SparseIntArray) this.a).clear();
    }

    public final void i() {
        ((SparseIntArray) this.b).clear();
    }

    public final void j(AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = ((EditText) this.a).getContext().obtainStyledAttributes(attributeSet, ed.i, i, 0);
        try {
            boolean z = true;
            if (obtainStyledAttributes.hasValue(14)) {
                z = obtainStyledAttributes.getBoolean(14, true);
            }
            obtainStyledAttributes.recycle();
            zu zuVar = (zu) ((abs) this.b).a;
            if (zuVar.a != z) {
                zuVar.a = z;
                if (z) {
                    zl.a();
                    throw null;
                }
            }
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final InputConnection m(InputConnection inputConnection) {
        if (inputConnection == null) {
            return null;
        }
        if (!(inputConnection instanceof zq)) {
            return new zq((TextView) ((abs) this.b).b, inputConnection);
        }
        return inputConnection;
    }

    public final void n(ac acVar, Bundle bundle, boolean z) {
        ogo.e(acVar, "f");
        ac acVar2 = ((bd) this.a).n;
        if (acVar2 != null) {
            acVar2.F().w.n(acVar, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            bdx bdxVar = (bdx) it.next();
            if (!z) {
                Object obj = bdxVar.a;
            }
        }
    }

    public final void o(ac acVar, boolean z) {
        ogo.e(acVar, "f");
        bd bdVar = (bd) this.a;
        Context context = bdVar.l.c;
        ac acVar2 = bdVar.n;
        if (acVar2 != null) {
            acVar2.F().w.o(acVar, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            bdx bdxVar = (bdx) it.next();
            if (!z) {
                Object obj = bdxVar.a;
            }
        }
    }

    public final void p(ac acVar, Bundle bundle, boolean z) {
        ogo.e(acVar, "f");
        ac acVar2 = ((bd) this.a).n;
        if (acVar2 != null) {
            acVar2.F().w.p(acVar, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            bdx bdxVar = (bdx) it.next();
            if (!z) {
                Object obj = bdxVar.a;
            }
        }
    }

    public final void q(ac acVar, boolean z) {
        ogo.e(acVar, "f");
        ac acVar2 = ((bd) this.a).n;
        if (acVar2 != null) {
            acVar2.F().w.q(acVar, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            bdx bdxVar = (bdx) it.next();
            if (!z) {
                Object obj = bdxVar.a;
            }
        }
    }

    public final void r(ac acVar, boolean z) {
        ogo.e(acVar, "f");
        ac acVar2 = ((bd) this.a).n;
        if (acVar2 != null) {
            acVar2.F().w.r(acVar, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            bdx bdxVar = (bdx) it.next();
            if (!z) {
                Object obj = bdxVar.a;
            }
        }
    }

    public final void s(ac acVar, boolean z) {
        ogo.e(acVar, "f");
        ac acVar2 = ((bd) this.a).n;
        if (acVar2 != null) {
            acVar2.F().w.s(acVar, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            bdx bdxVar = (bdx) it.next();
            if (!z) {
                Object obj = bdxVar.a;
            }
        }
    }

    public final void t(ac acVar, boolean z) {
        ogo.e(acVar, "f");
        bd bdVar = (bd) this.a;
        Context context = bdVar.l.c;
        ac acVar2 = bdVar.n;
        if (acVar2 != null) {
            acVar2.F().w.t(acVar, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            bdx bdxVar = (bdx) it.next();
            if (!z) {
                Object obj = bdxVar.a;
            }
        }
    }

    public final void u(ac acVar, Bundle bundle, boolean z) {
        ogo.e(acVar, "f");
        ac acVar2 = ((bd) this.a).n;
        if (acVar2 != null) {
            acVar2.F().w.u(acVar, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            bdx bdxVar = (bdx) it.next();
            if (!z) {
                Object obj = bdxVar.a;
            }
        }
    }

    public final void v(ac acVar, boolean z) {
        ogo.e(acVar, "f");
        ac acVar2 = ((bd) this.a).n;
        if (acVar2 != null) {
            acVar2.F().w.v(acVar, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            bdx bdxVar = (bdx) it.next();
            if (!z) {
                Object obj = bdxVar.a;
            }
        }
    }

    public final void w(ac acVar, Bundle bundle, boolean z) {
        ogo.e(acVar, "f");
        ac acVar2 = ((bd) this.a).n;
        if (acVar2 != null) {
            acVar2.F().w.w(acVar, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            bdx bdxVar = (bdx) it.next();
            if (!z) {
                Object obj = bdxVar.a;
            }
        }
    }

    public final void x(ac acVar, boolean z) {
        ogo.e(acVar, "f");
        ac acVar2 = ((bd) this.a).n;
        if (acVar2 != null) {
            acVar2.F().w.x(acVar, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            bdx bdxVar = (bdx) it.next();
            if (!z) {
                Object obj = bdxVar.a;
            }
        }
    }

    public final void y(ac acVar, boolean z) {
        ogo.e(acVar, "f");
        ac acVar2 = ((bd) this.a).n;
        if (acVar2 != null) {
            acVar2.F().w.y(acVar, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            bdx bdxVar = (bdx) it.next();
            if (!z) {
                Object obj = bdxVar.a;
            }
        }
    }

    public final void z(ac acVar, View view, Bundle bundle, boolean z) {
        ogo.e(acVar, "f");
        ogo.e(view, "v");
        ac acVar2 = ((bd) this.a).n;
        if (acVar2 != null) {
            acVar2.F().w.z(acVar, view, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            bdx bdxVar = (bdx) it.next();
            if (!z) {
                Object obj = bdxVar.a;
            }
        }
    }

    public csx(int i, int i2, int i3) {
        this.a = new int[]{i, i2, i3};
        this.b = new float[]{0.0f, 0.5f, 1.0f};
    }

    public csx(ajj ajjVar) {
        this.b = ajjVar;
        this.a = new chy(ajjVar);
    }

    public csx(Context context, TextView textView) {
        this.b = textView;
        this.a = context;
    }

    public csx(Context context, ExecutorService executorService) {
        ogo.e(context, "context");
        ogo.e(executorService, "executorService");
        this.a = context;
        this.b = executorService;
    }

    public csx(Intent intent, Bundle bundle) {
        this.a = intent;
        this.b = bundle;
    }

    public csx(ServiceConnection serviceConnection, iwa iwaVar) {
        this.a = serviceConnection;
        this.b = iwaVar;
    }

    public csx(Animation animation) {
        this.b = animation;
        this.a = null;
    }

    public csx(arh arhVar, anm anmVar) {
        ogo.e(arhVar, "processor");
        ogo.e(anmVar, "workTaskExecutor");
        this.a = arhVar;
        this.b = anmVar;
    }

    public csx(eco ecoVar) {
        this.b = ecoVar;
        this.a = "model";
    }

    public csx(Object obj, Object obj2) {
        this.b = obj;
        this.a = obj2;
    }

    public csx(String str, String str2) {
        ogo.e(str, "tag");
        ogo.e(str2, "workSpecId");
        this.b = str;
        this.a = str2;
    }

    public csx(String str, String str2, byte[] bArr) {
        ogo.e(str, "name");
        ogo.e(str2, "workSpecId");
        this.a = str;
        this.b = str2;
    }

    public csx(String str, String str2, byte[] bArr, byte[] bArr2) {
        ogo.e(str, "workSpecId");
        ogo.e(str2, "prerequisiteId");
        this.b = str;
        this.a = str2;
    }

    public csx(Animator animator) {
        this.b = null;
        AnimatorSet animatorSet = new AnimatorSet();
        this.a = animatorSet;
        animatorSet.play(animator);
    }

    public csx(bbb bbbVar) {
        this.a = new ArrayList();
        this.b = bbbVar;
    }

    public csx(bd bdVar) {
        this.a = bdVar;
        this.b = new CopyOnWriteArrayList();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0032, code lost:
        if (r2 == null) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public csx(ebm ebmVar) {
        jga jgaVar;
        ogo.e(ebmVar, "buildInfo");
        ebu ebuVar = ebmVar.a;
        ebk ebkVar = ebuVar != null ? ebuVar.b : null;
        this.a = ebkVar;
        if (ebkVar != null) {
            switch (ebkVar.ordinal()) {
                case 0:
                case 1:
                    jgaVar = jga.a;
                    break;
                case 2:
                case 3:
                    jgaVar = jga.b;
                    break;
                case 4:
                    jgaVar = jga.c;
                    break;
                case Barcode.PRODUCT /* 5 */:
                    jgaVar = jga.d;
                    break;
                case Barcode.SMS /* 6 */:
                case Barcode.TEXT /* 7 */:
                case 8:
                    jgaVar = jga.e;
                    break;
                default:
                    throw new obz();
            }
        }
        jgaVar = jga.a;
        this.b = jgaVar;
    }

    public csx(List list, List list2) {
        int size = list.size();
        this.a = new int[size];
        this.b = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.a)[i] = ((Integer) list.get(i)).intValue();
            ((float[]) this.b)[i] = ((Float) list2.get(i)).floatValue();
        }
    }

    public csx(obt obtVar, obt obtVar2) {
        obtVar.getClass();
        this.a = obtVar;
        obtVar2.getClass();
        this.b = obtVar2;
    }

    public csx(EditText editText) {
        this.a = editText;
        this.b = new abs(editText);
    }

    public csx(Locale locale) {
        this.b = locale;
        this.a = BreakIterator.getSentenceInstance(locale);
    }

    public csx(obt obtVar, obt obtVar2, byte[] bArr) {
        obtVar.getClass();
        this.b = obtVar;
        obtVar2.getClass();
        this.a = obtVar2;
    }

    public csx(byte[] bArr) {
        this.b = new SparseIntArray();
        this.a = new SparseIntArray();
    }

    public csx(aaz aazVar) {
        ogo.e(aazVar, "lifecycle");
        this.a = aazVar;
        this.b = new ArrayList();
    }

    public csx() {
        this.a = new oja(0, ojd.a);
        this.b = new oiz(false, ojd.a);
    }
}
