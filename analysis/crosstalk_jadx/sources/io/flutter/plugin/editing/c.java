package io.flutter.plugin.editing;

import android.text.Editable;
import android.text.Selection;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import e7.s;
import java.util.ArrayList;
import java.util.Iterator;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class c extends SpannableStringBuilder {

    /* renamed from: e  reason: collision with root package name */
    private int f10099e = 0;

    /* renamed from: f  reason: collision with root package name */
    private int f10100f = 0;

    /* renamed from: g  reason: collision with root package name */
    private ArrayList<b> f10101g = new ArrayList<>();

    /* renamed from: h  reason: collision with root package name */
    private ArrayList<b> f10102h = new ArrayList<>();

    /* renamed from: i  reason: collision with root package name */
    private ArrayList<e> f10103i = new ArrayList<>();

    /* renamed from: j  reason: collision with root package name */
    private String f10104j;

    /* renamed from: k  reason: collision with root package name */
    private String f10105k;

    /* renamed from: l  reason: collision with root package name */
    private int f10106l;

    /* renamed from: m  reason: collision with root package name */
    private int f10107m;

    /* renamed from: n  reason: collision with root package name */
    private int f10108n;

    /* renamed from: o  reason: collision with root package name */
    private int f10109o;

    /* renamed from: p  reason: collision with root package name */
    private BaseInputConnection f10110p;

    /* loaded from: classes.dex */
    class a extends BaseInputConnection {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Editable f10111a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(View view, boolean z9, Editable editable) {
            super(view, z9);
            this.f10111a = editable;
        }

        @Override // android.view.inputmethod.BaseInputConnection
        public Editable getEditable() {
            return this.f10111a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface b {
        void a(boolean z9, boolean z10, boolean z11);
    }

    public c(s.e eVar, View view) {
        this.f10110p = new a(view, true, this);
        if (eVar != null) {
            n(eVar);
        }
    }

    private void j(b bVar, boolean z9, boolean z10, boolean z11) {
        this.f10100f++;
        bVar.a(z9, z10, z11);
        this.f10100f--;
    }

    private void k(boolean z9, boolean z10, boolean z11) {
        if (z9 || z10 || z11) {
            Iterator<b> it = this.f10101g.iterator();
            while (it.hasNext()) {
                j(it.next(), z9, z10, z11);
            }
        }
    }

    public void a(b bVar) {
        ArrayList<b> arrayList;
        if (this.f10100f > 0) {
            r6.b.b("ListenableEditingState", "adding a listener " + bVar.toString() + " in a listener callback");
        }
        if (this.f10099e > 0) {
            r6.b.g("ListenableEditingState", "a listener was added to EditingState while a batch edit was in progress");
            arrayList = this.f10102h;
        } else {
            arrayList = this.f10101g;
        }
        arrayList.add(bVar);
    }

    public void b() {
        this.f10099e++;
        if (this.f10100f > 0) {
            r6.b.b("ListenableEditingState", "editing state should not be changed in a listener callback");
        }
        if (this.f10099e != 1 || this.f10101g.isEmpty()) {
            return;
        }
        this.f10105k = toString();
        this.f10106l = i();
        this.f10107m = h();
        this.f10108n = g();
        this.f10109o = f();
    }

    public void c() {
        this.f10103i.clear();
    }

    public void d() {
        int i10 = this.f10099e;
        if (i10 == 0) {
            r6.b.b("ListenableEditingState", "endBatchEdit called without a matching beginBatchEdit");
            return;
        }
        if (i10 == 1) {
            Iterator<b> it = this.f10102h.iterator();
            while (it.hasNext()) {
                j(it.next(), true, true, true);
            }
            if (!this.f10101g.isEmpty()) {
                r6.b.f("ListenableEditingState", "didFinishBatchEdit with " + String.valueOf(this.f10101g.size()) + " listener(s)");
                boolean z9 = false;
                k(!toString().equals(this.f10105k), (this.f10106l == i() && this.f10107m == h()) ? false : true, (this.f10108n == g() && this.f10109o == f()) ? true : true);
            }
        }
        this.f10101g.addAll(this.f10102h);
        this.f10102h.clear();
        this.f10099e--;
    }

    public ArrayList<e> e() {
        ArrayList<e> arrayList = new ArrayList<>(this.f10103i);
        this.f10103i.clear();
        return arrayList;
    }

    public final int f() {
        return BaseInputConnection.getComposingSpanEnd(this);
    }

    public final int g() {
        return BaseInputConnection.getComposingSpanStart(this);
    }

    public final int h() {
        return Selection.getSelectionEnd(this);
    }

    public final int i() {
        return Selection.getSelectionStart(this);
    }

    public void l(b bVar) {
        if (this.f10100f > 0) {
            r6.b.b("ListenableEditingState", "removing a listener " + bVar.toString() + " in a listener callback");
        }
        this.f10101g.remove(bVar);
        if (this.f10099e > 0) {
            this.f10102h.remove(bVar);
        }
    }

    public void m(int i10, int i11) {
        if (i10 < 0 || i10 >= i11) {
            BaseInputConnection.removeComposingSpans(this);
        } else {
            this.f10110p.setComposingRegion(i10, i11);
        }
    }

    public void n(s.e eVar) {
        b();
        replace(0, length(), (CharSequence) eVar.f8545a);
        if (eVar.c()) {
            Selection.setSelection(this, eVar.f8546b, eVar.f8547c);
        } else {
            Selection.removeSelection(this);
        }
        m(eVar.f8548d, eVar.f8549e);
        c();
        d();
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public SpannableStringBuilder replace(int i10, int i11, CharSequence charSequence, int i12, int i13) {
        boolean z9;
        boolean z10;
        if (this.f10100f > 0) {
            r6.b.b("ListenableEditingState", "editing state should not be changed in a listener callback");
        }
        String cVar = toString();
        int i14 = i11 - i10;
        boolean z11 = i14 != i13 - i12;
        for (int i15 = 0; i15 < i14 && !z11; i15++) {
            z11 |= charAt(i10 + i15) != charSequence.charAt(i12 + i15);
        }
        if (z11) {
            this.f10104j = null;
        }
        int i16 = i();
        int h10 = h();
        int g10 = g();
        int f10 = f();
        SpannableStringBuilder replace = super.replace(i10, i11, charSequence, i12, i13);
        boolean z12 = z11;
        this.f10103i.add(new e(cVar, i10, i11, charSequence, i(), h(), g(), f()));
        if (this.f10099e > 0) {
            return replace;
        }
        boolean z13 = (i() == i16 && h() == h10) ? false : true;
        if (g() == g10 && f() == f10) {
            z9 = z12;
            z10 = false;
        } else {
            z9 = z12;
            z10 = true;
        }
        k(z9, z13, z10);
        return replace;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public void setSpan(Object obj, int i10, int i11, int i12) {
        super.setSpan(obj, i10, i11, i12);
        this.f10103i.add(new e(toString(), i(), h(), g(), f()));
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public String toString() {
        String str = this.f10104j;
        if (str != null) {
            return str;
        }
        String spannableStringBuilder = super.toString();
        this.f10104j = spannableStringBuilder;
        return spannableStringBuilder;
    }
}
