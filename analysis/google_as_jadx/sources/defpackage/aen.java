package defpackage;

import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.preference.EditTextPreference;
import androidx.preference.ListPreference;
import androidx.preference.MultiSelectListPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: aen  reason: default package */
/* loaded from: classes.dex */
public abstract class aen extends ac implements aey, aew, aex, adi {
    public aez a;
    public RecyclerView b;
    private boolean kc;
    private boolean kd;
    private final aej kb = new aej(this);
    private int ke = R.layout.preference_list_fragment;
    private final Handler ag = new aeh(this, Looper.getMainLooper());
    private final Runnable ah = new aei(this);

    private final void aD() {
        if (this.a != null) {
            return;
        }
        throw new RuntimeException("This should be called after super.onCreate.");
    }

    @Override // defpackage.ac
    public View H(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        TypedArray obtainStyledAttributes = v().obtainStyledAttributes(null, afd.h, R.attr.preferenceFragmentCompatStyle, 0);
        this.ke = obtainStyledAttributes.getResourceId(0, this.ke);
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(2, -1);
        boolean z = obtainStyledAttributes.getBoolean(3, true);
        obtainStyledAttributes.recycle();
        LayoutInflater cloneInContext = layoutInflater.cloneInContext(v());
        View inflate = cloneInContext.inflate(this.ke, viewGroup, false);
        View findViewById = inflate.findViewById(16908351);
        if (findViewById instanceof ViewGroup) {
            ViewGroup viewGroup2 = (ViewGroup) findViewById;
            RecyclerView b = b(cloneInContext, viewGroup2, bundle);
            if (b != null) {
                this.b = b;
                b.as(this.kb);
                aej aejVar = this.kb;
                if (drawable != null) {
                    aejVar.b = drawable.getIntrinsicHeight();
                } else {
                    aejVar.b = 0;
                }
                aejVar.a = drawable;
                aejVar.d.b.I();
                if (dimensionPixelSize != -1) {
                    aej aejVar2 = this.kb;
                    aejVar2.b = dimensionPixelSize;
                    aejVar2.d.b.I();
                }
                this.kb.c = z;
                if (this.b.getParent() == null) {
                    viewGroup2.addView(this.b);
                }
                this.ag.post(this.ah);
                return inflate;
            }
            throw new RuntimeException("Could not create RecyclerView");
        }
        throw new IllegalStateException("Content has view with id attribute 'android.R.id.list_container' that is not a ViewGroup class");
    }

    @Override // defpackage.ac
    public void W(View view, Bundle bundle) {
        Bundle bundle2;
        PreferenceScreen e;
        if (bundle != null && (bundle2 = bundle.getBundle("android:preferences")) != null && (e = e()) != null) {
            e.w(bundle2);
        }
        if (this.kc) {
            p();
        }
        this.kd = true;
    }

    @Override // defpackage.adi
    public final Preference a(CharSequence charSequence) {
        aez aezVar = this.a;
        if (aezVar == null) {
            return null;
        }
        return aezVar.d(charSequence);
    }

    public final void aA(int i, String str) {
        aD();
        PreferenceScreen e = this.a.e(v(), i, null);
        PreferenceScreen preferenceScreen = e;
        if (str != null) {
            Preference l = e.l(str);
            boolean z = l instanceof PreferenceScreen;
            preferenceScreen = l;
            if (!z) {
                throw new IllegalArgumentException(a.am(str, "Preference object with key ", " is not a PreferenceScreen"));
            }
        }
        az((PreferenceScreen) preferenceScreen);
    }

    @Override // defpackage.aey
    public boolean aB(Preference preference) {
        boolean z = false;
        if (preference.s == null) {
            return false;
        }
        for (ac acVar = this; !z && acVar != null; acVar = acVar.D) {
            if (acVar instanceof ael) {
                z = ((ael) acVar).a();
            }
        }
        if (!z && (u() instanceof ael)) {
            z = ((ael) u()).a();
        }
        if (!z) {
            if (!(C() instanceof ael) || !((ael) C()).a()) {
                Log.w("PreferenceFragment", "onPreferenceStartFragment is not implemented in the parent activity - attempting to use a fallback implementation. You should implement this method so that you can configure the new fragment that will be displayed, and set a transition between the fragments.");
                bd F = F();
                Bundle r = preference.r();
                al g = F.g();
                D().getClassLoader();
                ac b = g.b(preference.s);
                b.aa(r);
                b.ap(this);
                d dVar = new d(F);
                dVar.u(((View) I().getParent()).getId(), b);
                dVar.q(null);
                dVar.i();
                return true;
            }
            return true;
        }
        return true;
    }

    @Override // defpackage.aex
    public final void aC() {
        boolean z = false;
        for (ac acVar = this; !z && acVar != null; acVar = acVar.D) {
            if (acVar instanceof aem) {
                z = ((aem) acVar).a();
            }
        }
        if (!z && (u() instanceof aem)) {
            z = ((aem) u()).a();
        }
        if (!z && (C() instanceof aem)) {
            ((aem) C()).a();
        }
    }

    public abstract void ax(Bundle bundle, String str);

    @Override // defpackage.aew
    public void ay(Preference preference) {
        w adyVar;
        boolean z = false;
        for (ac acVar = this; !z && acVar != null; acVar = acVar.D) {
            if (acVar instanceof aek) {
                z = ((aek) acVar).a();
            }
        }
        if (!z && (u() instanceof aek)) {
            z = ((aek) u()).a();
        }
        if (!z) {
            if ((!(C() instanceof aek) || !((aek) C()).a()) && F().e("androidx.preference.PreferenceFragment.DIALOG") == null) {
                if (preference instanceof EditTextPreference) {
                    String str = preference.q;
                    adyVar = new ado();
                    Bundle bundle = new Bundle(1);
                    bundle.putString("key", str);
                    adyVar.aa(bundle);
                } else if (preference instanceof ListPreference) {
                    String str2 = preference.q;
                    adyVar = new adu();
                    Bundle bundle2 = new Bundle(1);
                    bundle2.putString("key", str2);
                    adyVar.aa(bundle2);
                } else if (preference instanceof MultiSelectListPreference) {
                    String str3 = preference.q;
                    adyVar = new ady();
                    Bundle bundle3 = new Bundle(1);
                    bundle3.putString("key", str3);
                    adyVar.aa(bundle3);
                } else {
                    throw new IllegalArgumentException("Cannot display dialog for an unknown Preference type: " + preference.getClass().getSimpleName() + ". Make sure to implement onPreferenceDisplayDialog() to handle displaying a custom dialog for this Preference.");
                }
                adyVar.ap(this);
                adyVar.o(F(), "androidx.preference.PreferenceFragment.DIALOG");
            }
        }
    }

    public final void az(PreferenceScreen preferenceScreen) {
        aez aezVar;
        PreferenceScreen preferenceScreen2;
        if (preferenceScreen != null && preferenceScreen != (preferenceScreen2 = (aezVar = this.a).b)) {
            if (preferenceScreen2 != null) {
                preferenceScreen2.C();
            }
            aezVar.b = preferenceScreen;
            this.kc = true;
            if (this.kd && !this.ag.hasMessages(1)) {
                this.ag.obtainMessage(1).sendToTarget();
            }
        }
    }

    public RecyclerView b(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        RecyclerView recyclerView;
        if (v().getPackageManager().hasSystemFeature("android.hardware.type.automotive") && (recyclerView = (RecyclerView) viewGroup.findViewById(R.id.recycler_view)) != null) {
            return recyclerView;
        }
        RecyclerView recyclerView2 = (RecyclerView) layoutInflater.inflate(R.layout.preference_recyclerview, viewGroup, false);
        v();
        recyclerView2.V(new LinearLayoutManager());
        recyclerView2.T(new afb(recyclerView2));
        return recyclerView2;
    }

    public final PreferenceScreen e() {
        aez aezVar = this.a;
        if (aezVar == null) {
            return null;
        }
        return aezVar.b;
    }

    @Override // defpackage.ac
    public void g(Bundle bundle) {
        String str;
        super.g(bundle);
        TypedValue typedValue = new TypedValue();
        v().getTheme().resolveAttribute(R.attr.preferenceTheme, typedValue, true);
        int i = typedValue.resourceId;
        if (i == 0) {
            i = R.style.PreferenceThemeOverlay;
        }
        v().getTheme().applyStyle(i, false);
        aez aezVar = new aez(v());
        this.a = aezVar;
        aezVar.e = this;
        Bundle bundle2 = this.l;
        if (bundle2 != null) {
            str = bundle2.getString("androidx.preference.PreferenceFragmentCompat.PREFERENCE_ROOT");
        } else {
            str = null;
        }
        ax(bundle, str);
    }

    @Override // defpackage.ac
    public void h() {
        this.ag.removeCallbacks(this.ah);
        this.ag.removeMessages(1);
        if (this.kc) {
            this.b.U(null);
            PreferenceScreen e = e();
            if (e != null) {
                e.C();
            }
        }
        this.b = null;
        super.h();
    }

    @Override // defpackage.ac
    public void j(Bundle bundle) {
        PreferenceScreen e = e();
        if (e != null) {
            Bundle bundle2 = new Bundle();
            e.x(bundle2);
            bundle.putBundle("android:preferences", bundle2);
        }
    }

    @Override // defpackage.ac
    public void k() {
        super.k();
        aez aezVar = this.a;
        aezVar.c = this;
        aezVar.d = this;
    }

    @Override // defpackage.ac
    public void l() {
        super.l();
        aez aezVar = this.a;
        aezVar.c = null;
        aezVar.d = null;
    }

    public final void o(int i) {
        aD();
        az(this.a.e(v(), i, e()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void p() {
        PreferenceScreen e = e();
        if (e != null) {
            this.b.U(new aeu(e));
            e.A();
        }
        aw();
    }

    protected void aw() {
    }
}
