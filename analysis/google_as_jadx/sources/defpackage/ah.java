package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import java.io.FileDescriptor;
import java.io.PrintWriter;
/* compiled from: PG */
/* renamed from: ah  reason: default package */
/* loaded from: classes.dex */
public class ah extends ni {
    boolean a;
    boolean b;
    final bdx e = new bdx(new ag(this));
    final aaz d = new aaz(this);
    boolean c = true;

    public ah() {
        au().c("android:support:lifecycle", new aje() { // from class: ad
            @Override // defpackage.aje
            public final Bundle a() {
                ah ahVar = ah.this;
                ahVar.aT();
                ahVar.d.b(aax.ON_STOP);
                return new Bundle();
            }
        });
        m(new vp(this) { // from class: ae
            public final /* synthetic */ ah a;

            {
                this.a = this;
            }

            @Override // defpackage.vp
            public final void a(Object obj) {
                if (r2 != 0) {
                    Configuration configuration = (Configuration) obj;
                    this.a.e.G();
                    return;
                }
                Intent intent = (Intent) obj;
                this.a.e.G();
            }
        });
        this.k.add(new vp(this) { // from class: ae
            public final /* synthetic */ ah a;

            {
                this.a = this;
            }

            @Override // defpackage.vp
            public final void a(Object obj) {
                if (r2 != 0) {
                    Configuration configuration = (Configuration) obj;
                    this.a.e.G();
                    return;
                }
                Intent intent = (Intent) obj;
                this.a.e.G();
            }
        });
        n(new oc() { // from class: af
            @Override // defpackage.oc
            public final void a() {
                Object obj = ah.this.e.a;
                am amVar = (am) obj;
                amVar.e.m(amVar, (aj) obj, null);
            }
        });
    }

    private static boolean e(bd bdVar, aay aayVar) {
        boolean z = false;
        for (ac acVar : bdVar.j()) {
            if (acVar != null) {
                if (acVar.M() != null) {
                    z |= e(acVar.E(), aayVar);
                }
                bs bsVar = acVar.Y;
                if (bsVar != null && bsVar.J().a.a(aay.STARTED)) {
                    acVar.Y.a.e(aayVar);
                    z = true;
                }
                if (acVar.ac.a.a(aay.STARTED)) {
                    acVar.ac.e(aayVar);
                    z = true;
                }
            }
        }
        return z;
    }

    final View aS(View view, String str, Context context, AttributeSet attributeSet) {
        return ((am) this.e.a).e.c.onCreateView(view, str, context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void aT() {
        do {
        } while (e(bj(), aay.CREATED));
    }

    public final bd bj() {
        return this.e.F();
    }

    @Override // android.app.Activity
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (strArr != null && strArr.length != 0) {
            String str2 = strArr[0];
            switch (str2.hashCode()) {
                case -645125871:
                    if (str2.equals("--translation")) {
                        return;
                    }
                    break;
                case 100470631:
                    if (str2.equals("--dump-dumpable")) {
                        return;
                    }
                    break;
                case 472614934:
                    if (str2.equals("--list-dumpables")) {
                        return;
                    }
                    break;
                case 1159329357:
                    if (str2.equals("--contentcapture")) {
                        return;
                    }
                    break;
                case 1455016274:
                    if (str2.equals("--autofill")) {
                        return;
                    }
                    break;
            }
        }
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String concat = String.valueOf(str).concat("  ");
        printWriter.print(concat);
        printWriter.print("mCreated=");
        printWriter.print(this.a);
        printWriter.print(" mResumed=");
        printWriter.print(this.b);
        printWriter.print(" mStopped=");
        printWriter.print(this.c);
        if (getApplication() != null) {
            acs.a(this).c(concat, printWriter);
        }
        this.e.F().E(str, fileDescriptor, printWriter, strArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ni, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.e.G();
        super.onActivityResult(i, i2, intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ni, defpackage.ch, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.d.b(aax.ON_CREATE);
        ((am) this.e.a).e.r();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View aS = aS(view, str, context, attributeSet);
        return aS == null ? super.onCreateView(view, str, context, attributeSet) : aS;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((am) this.e.a).e.s();
        this.d.b(aax.ON_DESTROY);
    }

    @Override // defpackage.ni, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((am) this.e.a).e.R(menuItem);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.b = false;
        ((am) this.e.a).e.y();
        this.d.b(aax.ON_PAUSE);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        this.d.b(aax.ON_RESUME);
        ((am) this.e.a).e.A();
    }

    @Override // defpackage.ni, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.e.G();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onResume() {
        this.e.G();
        super.onResume();
        this.b = true;
        this.e.H();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onStart() {
        this.e.G();
        super.onStart();
        this.c = false;
        if (!this.a) {
            this.a = true;
            ((am) this.e.a).e.p();
        }
        this.e.H();
        this.d.b(aax.ON_START);
        ((am) this.e.a).e.B();
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.e.G();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.c = true;
        aT();
        ((am) this.e.a).e.D();
        this.d.b(aax.ON_STOP);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View aS = aS(null, str, context, attributeSet);
        return aS == null ? super.onCreateView(str, context, attributeSet) : aS;
    }
}
