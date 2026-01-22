package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.google.android.as.R;
import com.google.android.libraries.social.licenses.LicenseActivity;
import com.google.android.libraries.social.licenses.LicenseMenuActivity;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: jko  reason: default package */
/* loaded from: classes.dex */
public final class jko extends ac {
    public ArrayAdapter a;
    public LicenseMenuActivity b;

    @Override // defpackage.ac
    public final View H(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.libraries_social_licenses_license_menu_fragment, viewGroup, false);
    }

    @Override // defpackage.ac
    public final void T() {
        super.T();
        acs a = acs.a(C());
        if (!a.b.c) {
            if (Looper.getMainLooper() == Looper.myLooper()) {
                if (acs.b(2)) {
                    Objects.toString(a);
                }
                act b = a.b.b();
                if (b != null) {
                    b.k();
                    qb qbVar = a.b.b;
                    int a2 = qd.a(qbVar.b, qbVar.d, 54321);
                    if (a2 >= 0) {
                        Object[] objArr = qbVar.c;
                        Object obj = objArr[a2];
                        Object obj2 = qc.a;
                        if (obj != obj2) {
                            objArr[a2] = obj2;
                            qbVar.a = true;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            throw new IllegalStateException("destroyLoader must be called on the main thread");
        }
        throw new IllegalStateException("Called while creating a loader");
    }

    @Override // defpackage.ac
    public final void W(View view, Bundle bundle) {
        ah C = C();
        this.a = new ArrayAdapter(C, (int) R.layout.libraries_social_licenses_license, (int) R.id.license, new ArrayList());
        acs a = acs.a(C);
        if (!a.b.c) {
            if (Looper.getMainLooper() == Looper.myLooper()) {
                act b = a.b.b();
                if (acs.b(2)) {
                    Objects.toString(a);
                }
                if (b == null) {
                    try {
                        a.b.c = true;
                        acy acyVar = new acy(C());
                        if (acyVar.getClass().isMemberClass() && !Modifier.isStatic(acyVar.getClass().getModifiers())) {
                            throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + acyVar);
                        }
                        act actVar = new act(acyVar);
                        if (acs.b(3)) {
                            actVar.toString();
                        }
                        a.b.b.d(54321, actVar);
                        a.b.a();
                        actVar.l(a.a, this);
                    } catch (Throwable th) {
                        a.b.a();
                        throw th;
                    }
                } else {
                    if (acs.b(3)) {
                        Objects.toString(b);
                    }
                    b.l(a.a, this);
                }
                ListView listView = (ListView) view.findViewById(R.id.license_list);
                listView.setAdapter((ListAdapter) this.a);
                listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: jkn
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public final void onItemClick(AdapterView adapterView, View view2, int i, long j) {
                        jkl jklVar = (jkl) adapterView.getItemAtPosition(i);
                        LicenseMenuActivity licenseMenuActivity = jko.this.b;
                        if (licenseMenuActivity != null) {
                            Intent intent = new Intent(licenseMenuActivity, LicenseActivity.class);
                            intent.putExtra("license", jklVar);
                            licenseMenuActivity.startActivity(intent);
                        }
                    }
                });
                return;
            }
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        throw new IllegalStateException("Called while creating a loader");
    }

    @Override // defpackage.ac
    public final void f(Context context) {
        super.f(context);
        ah C = C();
        if (C instanceof LicenseMenuActivity) {
            this.b = (LicenseMenuActivity) C;
        }
    }

    @Override // defpackage.ac
    public final void i() {
        super.i();
        this.b = null;
    }
}
