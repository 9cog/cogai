package androidx.preference;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.as.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
/* compiled from: PG */
/* loaded from: classes.dex */
public class Preference implements Comparable {
    public aef A;
    public aeu B;
    private Object C;
    private boolean D;
    private boolean E;
    private boolean F;
    private boolean G;
    private boolean H;
    private boolean I;
    private boolean J;
    private List K;
    private boolean L;
    private aee M;
    private final View.OnClickListener N;
    private CharSequence a;
    private int b;
    private Drawable c;
    private Bundle d;
    private boolean e;
    private boolean f;
    private boolean g;
    private String h;
    public final Context i;
    public aez j;
    public long k;
    public boolean l;
    public aec m;
    public aed n;
    public int o;
    public CharSequence p;
    public String q;
    public Intent r;
    public String s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public int x;
    public int y;
    public PreferenceGroup z;

    public Preference(Context context) {
        this(context, null);
    }

    private final void j(View view, boolean z) {
        view.setEnabled(z);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            while (true) {
                childCount--;
                if (childCount >= 0) {
                    j(viewGroup.getChildAt(childCount), z);
                } else {
                    return;
                }
            }
        }
    }

    public void A() {
        E();
    }

    public final void B(aez aezVar) {
        SharedPreferences sharedPreferences;
        this.j = aezVar;
        if (!this.l) {
            this.k = aezVar.a();
        }
        if (ab() != null) {
            i(this.C);
            return;
        }
        if (T()) {
            aez aezVar2 = this.j;
            if (aezVar2 != null && ab() == null) {
                sharedPreferences = aezVar2.c();
            } else {
                sharedPreferences = null;
            }
            if (sharedPreferences.contains(this.q)) {
                i(null);
                return;
            }
        }
        Object obj = this.C;
        if (obj != null) {
            i(obj);
        }
    }

    public void C() {
        O();
    }

    public final void D() {
        Intent intent;
        aey aeyVar;
        if (S() && this.f) {
            d();
            aed aedVar = this.n;
            if (aedVar == null) {
                aez aezVar = this.j;
                if ((aezVar == null || (aeyVar = aezVar.c) == null || !aeyVar.aB(this)) && (intent = this.r) != null) {
                    this.i.startActivity(intent);
                    return;
                }
                return;
            }
            aedVar.a(this);
        }
    }

    public final void E() {
        if (TextUtils.isEmpty(this.h)) {
            return;
        }
        Preference s = s(this.h);
        if (s != null) {
            if (s.K == null) {
                s.K = new ArrayList();
            }
            s.K.add(this);
            U(s.k());
            return;
        }
        throw new IllegalStateException("Dependency \"" + this.h + "\" not found for preference \"" + this.q + "\" (title: \"" + ((Object) this.p) + "\"");
    }

    public final void F(boolean z) {
        if (this.e != z) {
            this.e = z;
            y(k());
            e();
        }
    }

    public final void G(int i) {
        H(a.T(this.i, i));
        this.b = i;
    }

    public final void H(Drawable drawable) {
        if (this.c != drawable) {
            this.c = drawable;
            this.b = 0;
            e();
        }
    }

    public final void I(String str) {
        this.q = str;
        if (this.g && !R()) {
            if (!TextUtils.isEmpty(this.q)) {
                this.g = true;
                return;
            }
            throw new IllegalStateException("Preference does not have a key assigned.");
        }
    }

    public final void J(int i) {
        if (i != this.o) {
            this.o = i;
            z();
        }
    }

    public final void K(aef aefVar) {
        this.A = aefVar;
        e();
    }

    public void L(CharSequence charSequence) {
        if (!TextUtils.equals(charSequence, this.p)) {
            this.p = charSequence;
            e();
        }
    }

    public final void M(boolean z) {
        if (this.u != z) {
            this.u = z;
            aeu aeuVar = this.B;
            if (aeuVar != null) {
                aeuVar.w();
            }
        }
    }

    public final void N(SharedPreferences.Editor editor) {
        if (!this.j.a) {
            editor.apply();
        }
    }

    public final void O() {
        Preference s;
        List list;
        String str = this.h;
        if (str != null && (s = s(str)) != null && (list = s.K) != null) {
            list.remove(this);
        }
    }

    public final boolean P(Object obj) {
        aec aecVar = this.m;
        if (aecVar != null && !aecVar.a(this, obj)) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean Q(boolean z) {
        Object v;
        if (!T()) {
            return z;
        }
        wr ab = ab();
        if (ab != null) {
            String str = this.q;
            ogo.e(str, "key");
            v = ogo.v(oep.a, new enh(str, (enk) ab, z, (oei) null, 1));
            return ((Boolean) v).booleanValue();
        }
        return this.j.c().getBoolean(this.q, z);
    }

    public final boolean R() {
        if (!TextUtils.isEmpty(this.q)) {
            return true;
        }
        return false;
    }

    public boolean S() {
        if (this.e && this.D && this.E) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean T() {
        if (this.j != null && this.t && R()) {
            return true;
        }
        return false;
    }

    public final void U(boolean z) {
        if (this.D == z) {
            this.D = !z;
            y(k());
            e();
        }
    }

    public final void V(boolean z) {
        if (this.E == z) {
            this.E = !z;
            y(k());
            e();
        }
    }

    public final void W(boolean z) {
        if (T() && z != Q(!z)) {
            wr ab = ab();
            if (ab != null) {
                String str = this.q;
                ogo.e(str, "key");
                ogo.v(oep.a, new enh(str, z, (enk) ab, (oei) null, 0));
                return;
            }
            SharedPreferences.Editor b = this.j.b();
            b.putBoolean(this.q, z);
            N(b);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void X(String str) {
        if (T() && !TextUtils.equals(str, t(null))) {
            wr ab = ab();
            if (ab != null) {
                String str2 = this.q;
                ogo.e(str2, "key");
                ogo.v(oep.a, new enf(str2, str, (enk) ab, (oei) null, 2));
                return;
            }
            SharedPreferences.Editor b = this.j.b();
            b.putString(this.q, str);
            N(b);
        }
    }

    public final void Y() {
        this.t = false;
    }

    public final void Z() {
        if (this.f) {
            this.f = false;
            e();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(afc afcVar) {
        Integer num;
        TextView textView;
        ImageView imageView;
        View C;
        boolean z;
        aee aeeVar;
        int i;
        View view = afcVar.a;
        view.setOnClickListener(this.N);
        view.setId(0);
        TextView textView2 = (TextView) afcVar.C(16908304);
        int i2 = 8;
        if (textView2 != null) {
            CharSequence m = m();
            if (!TextUtils.isEmpty(m)) {
                textView2.setText(m);
                textView2.setVisibility(0);
                num = Integer.valueOf(textView2.getCurrentTextColor());
                textView = (TextView) afcVar.C(16908310);
                if (textView != null) {
                    CharSequence charSequence = this.p;
                    if (!TextUtils.isEmpty(charSequence)) {
                        textView.setText(charSequence);
                        textView.setVisibility(0);
                        if (this.H) {
                            textView.setSingleLine(this.I);
                        }
                        if (!this.f && S() && num != null) {
                            textView.setTextColor(num.intValue());
                        }
                    } else {
                        textView.setVisibility(8);
                    }
                }
                imageView = (ImageView) afcVar.C(16908294);
                if (imageView != null) {
                    int i3 = this.b;
                    if (i3 == 0) {
                        if (this.c != null) {
                            i3 = 0;
                        }
                        if (this.c == null) {
                            imageView.setVisibility(0);
                        } else {
                            if (true != this.v) {
                                i = 8;
                            } else {
                                i = 4;
                            }
                            imageView.setVisibility(i);
                        }
                    }
                    if (this.c == null) {
                        this.c = a.T(this.i, i3);
                    }
                    Drawable drawable = this.c;
                    if (drawable != null) {
                        imageView.setImageDrawable(drawable);
                    }
                    if (this.c == null) {
                    }
                }
                C = afcVar.C(R.id.icon_frame);
                if (C == null) {
                    C = afcVar.C(16908350);
                }
                if (C != null) {
                    if (this.c != null) {
                        C.setVisibility(0);
                    } else {
                        if (true == this.v) {
                            i2 = 4;
                        }
                        C.setVisibility(i2);
                    }
                }
                if (!this.J) {
                    j(view, S());
                } else {
                    j(view, true);
                }
                boolean z2 = this.f;
                view.setFocusable(z2);
                view.setClickable(z2);
                afcVar.u = this.F;
                afcVar.v = this.G;
                z = this.w;
                if (z && this.M == null) {
                    this.M = new aee(this);
                }
                if (!z) {
                    aeeVar = this.M;
                } else {
                    aeeVar = null;
                }
                view.setOnCreateContextMenuListener(aeeVar);
                view.setLongClickable(z);
                if (!z && !z2) {
                    view.setBackground(null);
                    return;
                }
            }
            textView2.setVisibility(8);
        }
        num = null;
        textView = (TextView) afcVar.C(16908310);
        if (textView != null) {
        }
        imageView = (ImageView) afcVar.C(16908294);
        if (imageView != null) {
        }
        C = afcVar.C(R.id.icon_frame);
        if (C == null) {
        }
        if (C != null) {
        }
        if (!this.J) {
        }
        boolean z22 = this.f;
        view.setFocusable(z22);
        view.setClickable(z22);
        afcVar.u = this.F;
        afcVar.v = this.G;
        z = this.w;
        if (z) {
            this.M = new aee(this);
        }
        if (!z) {
        }
        view.setOnCreateContextMenuListener(aeeVar);
        view.setLongClickable(z);
        if (!z) {
        }
    }

    public long aO() {
        return this.k;
    }

    public final void aa() {
        n(this.i.getString(R.string.suggest_detected_languages_summary_without_translate));
    }

    public final wr ab() {
        aez aezVar = this.j;
        if (aezVar != null) {
            return aezVar.f;
        }
        return null;
    }

    public void b(View view) {
        D();
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        Preference preference = (Preference) obj;
        int i = this.o;
        int i2 = preference.o;
        if (i != i2) {
            return i - i2;
        }
        CharSequence charSequence = this.p;
        CharSequence charSequence2 = preference.p;
        if (charSequence == charSequence2) {
            return 0;
        }
        if (charSequence == null) {
            return 1;
        }
        if (charSequence2 == null) {
            return -1;
        }
        return charSequence.toString().compareToIgnoreCase(preference.p.toString());
    }

    public void e() {
        int indexOf;
        aeu aeuVar = this.B;
        if (aeuVar != null && (indexOf = aeuVar.d.indexOf(this)) != -1) {
            aeuVar.a.g(indexOf, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Parcelable f() {
        this.L = true;
        return aeb.EMPTY_STATE;
    }

    protected Object g(TypedArray typedArray, int i) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void h(Parcelable parcelable) {
        this.L = true;
        if (parcelable != aeb.EMPTY_STATE && parcelable != null) {
            throw new IllegalArgumentException("Wrong state class -- expecting Preference State");
        }
    }

    public boolean k() {
        if (!S()) {
            return true;
        }
        return false;
    }

    public CharSequence m() {
        aef aefVar = this.A;
        if (aefVar != null) {
            return aefVar.a(this);
        }
        return this.a;
    }

    public void n(CharSequence charSequence) {
        if (this.A == null) {
            if (!TextUtils.equals(this.a, charSequence)) {
                this.a = charSequence;
                e();
                return;
            }
            return;
        }
        throw new IllegalStateException("Preference already has a SummaryProvider set.");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final int p(int i) {
        Object v;
        if (!T()) {
            return i;
        }
        wr ab = ab();
        if (ab != null) {
            String str = this.q;
            ogo.e(str, "key");
            v = ogo.v(oep.a, new enj(str, (enk) ab, i, (oei) null, 1));
            return ((Number) v).intValue();
        }
        return this.j.c().getInt(this.q, i);
    }

    public final Drawable q() {
        int i;
        if (this.c == null && (i = this.b) != 0) {
            this.c = a.T(this.i, i);
        }
        return this.c;
    }

    public final Bundle r() {
        if (this.d == null) {
            this.d = new Bundle();
        }
        return this.d;
    }

    protected final Preference s(String str) {
        aez aezVar = this.j;
        if (aezVar == null) {
            return null;
        }
        return aezVar.d(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final String t(String str) {
        Object v;
        if (!T()) {
            return str;
        }
        wr ab = ab();
        if (ab != null) {
            String str2 = this.q;
            ogo.e(str2, "key");
            v = ogo.v(oep.a, new enf(str2, (enk) ab, str, (oei) null, 1));
            return (String) v;
        }
        return this.j.c().getString(this.q, str);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        CharSequence charSequence = this.p;
        if (!TextUtils.isEmpty(charSequence)) {
            sb.append(charSequence);
            sb.append(' ');
        }
        CharSequence m = m();
        if (!TextUtils.isEmpty(m)) {
            sb.append(m);
            sb.append(' ');
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    public final Set u(Set set) {
        if (!T()) {
            return set;
        }
        wr ab = ab();
        if (ab != null) {
            return ab.e(this.q, set);
        }
        return this.j.c().getStringSet(this.q, set);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void v(PreferenceGroup preferenceGroup) {
        if (preferenceGroup != null && this.z != null) {
            throw new IllegalStateException("This preference already has a parent. You must remove the existing parent before assigning a new one.");
        }
        this.z = preferenceGroup;
    }

    public void w(Bundle bundle) {
        Parcelable parcelable;
        if (R() && (parcelable = bundle.getParcelable(this.q)) != null) {
            this.L = false;
            h(parcelable);
            if (!this.L) {
                throw new IllegalStateException("Derived class did not call super.onRestoreInstanceState()");
            }
        }
    }

    public void x(Bundle bundle) {
        if (R()) {
            this.L = false;
            Parcelable f = f();
            if (this.L) {
                if (f != null) {
                    bundle.putParcelable(this.q, f);
                    return;
                }
                return;
            }
            throw new IllegalStateException("Derived class did not call super.onSaveInstanceState()");
        }
    }

    public void y(boolean z) {
        List list = this.K;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ((Preference) list.get(i)).U(z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void z() {
        aeu aeuVar = this.B;
        if (aeuVar != null) {
            aeuVar.w();
        }
    }

    public Preference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, ta.R(context, R.attr.preferenceStyle, 16842894));
    }

    public Preference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public Preference(Context context, AttributeSet attributeSet, int i, int i2) {
        this.o = Integer.MAX_VALUE;
        this.e = true;
        this.f = true;
        this.t = true;
        this.D = true;
        this.E = true;
        this.u = true;
        this.F = true;
        this.G = true;
        this.I = true;
        this.J = true;
        this.x = R.layout.preference;
        this.N = new adz(this);
        this.i = context;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, afd.g, i, i2);
        this.b = ta.T(obtainStyledAttributes, 23, 0, 0);
        this.q = ta.W(obtainStyledAttributes, 26, 6);
        this.p = ta.V(obtainStyledAttributes, 34, 4);
        this.a = ta.V(obtainStyledAttributes, 33, 7);
        this.o = ta.aa(obtainStyledAttributes, 28, 8);
        this.s = ta.W(obtainStyledAttributes, 22, 13);
        this.x = ta.T(obtainStyledAttributes, 27, 3, R.layout.preference);
        this.y = ta.T(obtainStyledAttributes, 35, 9, 0);
        this.e = ta.X(obtainStyledAttributes, 21, 2, true);
        this.f = ta.X(obtainStyledAttributes, 30, 5, true);
        this.t = ta.X(obtainStyledAttributes, 29, 1, true);
        this.h = ta.W(obtainStyledAttributes, 19, 10);
        this.F = ta.X(obtainStyledAttributes, 16, 16, this.f);
        this.G = ta.X(obtainStyledAttributes, 17, 17, this.f);
        if (obtainStyledAttributes.hasValue(18)) {
            this.C = g(obtainStyledAttributes, 18);
        } else if (obtainStyledAttributes.hasValue(11)) {
            this.C = g(obtainStyledAttributes, 11);
        }
        this.J = ta.X(obtainStyledAttributes, 31, 12, true);
        boolean hasValue = obtainStyledAttributes.hasValue(32);
        this.H = hasValue;
        if (hasValue) {
            this.I = ta.X(obtainStyledAttributes, 32, 14, true);
        }
        this.v = ta.X(obtainStyledAttributes, 24, 15, false);
        this.u = ta.X(obtainStyledAttributes, 25, 25, true);
        this.w = ta.X(obtainStyledAttributes, 20, 20, false);
        obtainStyledAttributes.recycle();
    }

    protected void d() {
    }

    protected void i(Object obj) {
    }
}
