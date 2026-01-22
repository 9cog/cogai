package com.google.android.apps.miphone.aiai.common.settings.ui;

import android.content.Context;
import android.os.Bundle;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import com.google.android.apps.miphone.aiai.common.settings.service.SettingsService;
import com.google.android.apps.miphone.aiai.echo.settings.ui.legacy.BlockedAppMultiSelectListPreference;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class SettingsFragment extends aen implements abb {
    public static final /* synthetic */ int ah = 0;
    private static final lph ai;
    static final /* synthetic */ ohs[] c;
    public oft ae;
    public oft af;
    public oft ag;
    private String aj;
    private boolean ak;
    private final okh al;
    private final efs am;
    public int d;

    static {
        ogs ogsVar = new ogs(SettingsFragment.class, "settingsService", "getSettingsService()Lkotlinx/coroutines/Deferred;");
        int i = ogx.a;
        c = new ohs[]{ogsVar};
        ai = fly.a;
    }

    public SettingsFragment() {
        oms omsVar = efh.a;
        this.al = ogy.U(efh.a);
        end endVar = end.a;
        aaz aazVar = this.ac;
        ogo.d(aazVar, "<get-lifecycle>(...)");
        ogo.e(aazVar, "lifecycle");
        this.am = new efs(new efn(this, 1), aazVar, endVar, new efo(SettingsService.class, 1));
    }

    public static /* synthetic */ void aG(SettingsFragment settingsFragment, int i, oft oftVar, int i2) {
        if ((i2 & 2) != 0) {
            oftVar = null;
        }
        settingsFragment.aF(i, oftVar);
    }

    @Override // defpackage.ac
    public final void T() {
        ((lpe) ai.e()).s("SettingsFragment::onDestroy");
        ogy.V(this.al, okl.g("onDestroy()", null));
        super.T();
    }

    @Override // defpackage.ac
    public final void V() {
        super.V();
        if (aD().bS()) {
            e().ac();
            aE();
        }
    }

    public final okn aD() {
        return this.am.g(c[0]);
    }

    public final void aE() {
        wl.q(aD().bS(), null);
        aA(this.d, null);
        oft oftVar = this.af;
        if (oftVar != null) {
            oftVar.a(this);
        }
        String str = this.aj;
        if (str != null) {
            az((PreferenceScreen) a(str));
        }
        oft oftVar2 = this.ag;
        if (oftVar2 != null) {
            oftVar2.a(this);
        }
    }

    public final void aF(int i, oft oftVar) {
        this.ae = new enc(i, 0);
        this.af = oftVar;
        this.ag = null;
    }

    @Override // defpackage.aen
    protected final void aw() {
        String string;
        boolean z;
        Object obj;
        Bundle bundle = this.l;
        if (bundle != null && (string = bundle.getString(":settings:fragment_args_key")) != null && !this.ak) {
            Bundle bundle2 = this.l;
            int i = 0;
            if (bundle2 != null) {
                z = bundle2.getBoolean(":settings:should_toggle_switch_preference");
            } else {
                z = false;
            }
            RecyclerView recyclerView = ((aen) this).b;
            aeu aeuVar = null;
            if (recyclerView != null) {
                obj = recyclerView.m;
            } else {
                obj = null;
            }
            if (obj instanceof aeu) {
                aeuVar = (aeu) obj;
            }
            if (aeuVar != null) {
                int size = aeuVar.d.size();
                while (true) {
                    if (i < size) {
                        if (TextUtils.equals(string, ((Preference) aeuVar.d.get(i)).q)) {
                            break;
                        }
                        i++;
                    } else {
                        i = -1;
                        break;
                    }
                }
                if (i >= 0) {
                    long j = emy.a;
                    RecyclerView recyclerView2 = ((aen) this).b;
                    ena enaVar = new ena(z, this, string);
                    if (recyclerView2 != null) {
                        we.b(recyclerView2, new emw(recyclerView2, i, enaVar));
                    }
                }
            }
            this.ak = true;
        }
    }

    @Override // defpackage.aen
    public final void ax(Bundle bundle, String str) {
        this.aj = str;
        if (bundle != null) {
            this.d = bundle.getInt("preferencesXmlRes");
        }
    }

    @Override // defpackage.aen, defpackage.aew
    public final void ay(Preference preference) {
        if ((preference instanceof BlockedAppMultiSelectListPreference) && aj()) {
            String str = ((BlockedAppMultiSelectListPreference) preference).q;
            ogo.d(str, "getKey(...)");
            ogo.e(str, "key");
            fiy fiyVar = new fiy();
            Bundle bundle = new Bundle(1);
            bundle.putString("key", str);
            fiyVar.aa(bundle);
            fiyVar.ap(this);
            fiyVar.p(F(), "android.support.v7.preference.PreferenceFragment.DIALOG");
            return;
        }
        super.ay(preference);
    }

    @Override // defpackage.ac
    public final void f(Context context) {
        aaz aazVar;
        super.f(context);
        ((lpe) ai.e()).s("SettingsFragment::onAttach");
        ah C = C();
        if (C != null && (aazVar = C.f) != null) {
            aazVar.a(this);
        }
    }

    @Override // defpackage.aen, defpackage.ac
    public final void j(Bundle bundle) {
        super.j(bundle);
        bundle.putInt("preferencesXmlRes", this.d);
    }

    @OnLifecycleEvent(a = aax.ON_CREATE)
    public final void onCreated() {
        aaz aazVar;
        ah C = C();
        if (C != null && (aazVar = C.f) != null) {
            aazVar.d(this);
        }
        ((lpe) ai.e()).s("SettingsFragment::onCreated");
        oft oftVar = this.ae;
        if (oftVar != null) {
            lph lphVar = enk.a;
            ogl.s(this.al, null, null, new enb(this, new enk(aD(), oftVar), null, 0), 3);
            return;
        }
        throw new IllegalStateException("No key-to-repository mapping found, you may need to call rehydrate.");
    }
}
