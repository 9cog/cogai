package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.util.TypedValue;
import com.google.android.as.R;
/* compiled from: PG */
/* loaded from: classes.dex */
public class GoogleApiActivity extends Activity implements DialogInterface.OnCancelListener {
    protected int a = 0;

    private final void a() {
        AlertDialog.Builder builder;
        String string;
        AlertDialog create;
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            Log.e("GoogleApiActivity", "Activity started without extras");
            finish();
            return;
        }
        PendingIntent pendingIntent = (PendingIntent) extras.get("pending_intent");
        Integer num = (Integer) extras.get("error_code");
        if (pendingIntent == null && num == null) {
            Log.e("GoogleApiActivity", "Activity started without resolution");
            finish();
        } else if (pendingIntent != null) {
            try {
                startIntentSenderForResult(pendingIntent.getIntentSender(), 1, null, 0, 0, 0);
                this.a = 1;
            } catch (ActivityNotFoundException e) {
                if (extras.getBoolean("notify_manager", true)) {
                    hkw.b(this).c(new his(22, null), getIntent().getIntExtra("failing_client_id", -1));
                } else {
                    String c = bfn.c(pendingIntent, "Activity not found while launching ", ".");
                    if (Build.FINGERPRINT.contains("generic")) {
                        c = c.concat(" This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store.");
                    }
                    Log.e("GoogleApiActivity", c, e);
                }
                this.a = 1;
                finish();
            } catch (IntentSender.SendIntentException e2) {
                Log.e("GoogleApiActivity", "Failed to launch pendingIntent", e2);
                finish();
            }
        } else {
            grx.n(num);
            int intValue = num.intValue();
            hlw hlwVar = new hlw(hiy.a.d(this, intValue, "d"), this);
            if (intValue == 0) {
                create = null;
            } else {
                TypedValue typedValue = new TypedValue();
                getTheme().resolveAttribute(16843529, typedValue, true);
                if ("Theme.Dialog.Alert".equals(getResources().getResourceEntryName(typedValue.resourceId))) {
                    builder = new AlertDialog.Builder(this, 5);
                } else {
                    builder = null;
                }
                if (builder == null) {
                    builder = new AlertDialog.Builder(this);
                }
                builder.setMessage(hlr.b(this, intValue));
                builder.setOnCancelListener(this);
                Resources resources = getResources();
                if (intValue != 1) {
                    if (intValue != 2) {
                        if (intValue != 3) {
                            string = resources.getString(17039370);
                        } else {
                            string = resources.getString(R.string.common_google_play_services_enable_button);
                        }
                    } else {
                        string = resources.getString(R.string.common_google_play_services_update_button);
                    }
                } else {
                    string = resources.getString(R.string.common_google_play_services_install_button);
                }
                if (string != null) {
                    builder.setPositiveButton(string, hlwVar);
                }
                String c2 = hlr.c(this, intValue);
                if (c2 != null) {
                    builder.setTitle(c2);
                }
                Log.w("GoogleApiAvailability", String.format("Creating dialog for Google Play services availability issue. ConnectionResult=%s", num), new IllegalArgumentException());
                create = builder.create();
            }
            if (create != null) {
                FragmentManager fragmentManager = getFragmentManager();
                hiu hiuVar = new hiu();
                create.setOnCancelListener(null);
                create.setOnDismissListener(null);
                hiuVar.a = create;
                hiuVar.b = this;
                hiuVar.show(fragmentManager, "GooglePlayServicesErrorDialog");
            }
            this.a = 1;
        }
    }

    @Override // android.app.Activity
    protected final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            boolean booleanExtra = getIntent().getBooleanExtra("notify_manager", true);
            this.a = 0;
            setResult(i2, intent);
            if (booleanExtra) {
                hkw b = hkw.b(this);
                if (i2 != -1) {
                    if (i2 == 0) {
                        b.c(new his(13, null), getIntent().getIntExtra("failing_client_id", -1));
                    }
                } else {
                    Handler handler = b.k;
                    handler.sendMessage(handler.obtainMessage(3));
                }
            }
        } else if (i == 2) {
            this.a = 0;
            setResult(i2, intent);
        }
        finish();
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.a = 0;
        setResult(0);
        finish();
    }

    @Override // android.app.Activity
    protected final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.a = bundle.getInt("resolution");
        }
        if (this.a != 1) {
            a();
        }
    }

    @Override // android.app.Activity
    protected final void onSaveInstanceState(Bundle bundle) {
        bundle.putInt("resolution", this.a);
        super.onSaveInstanceState(bundle);
    }
}
