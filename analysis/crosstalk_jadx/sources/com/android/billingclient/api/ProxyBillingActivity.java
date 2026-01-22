package com.android.billingclient.api;

import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.activity.ComponentActivity;
import com.android.billingclient.api.h;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.pichillilorenzo.flutter_inappwebview_android.R;
import f.g;
@UsedByReflection("PlatformActivityProxy")
/* loaded from: classes.dex */
public class ProxyBillingActivity extends ComponentActivity {

    /* renamed from: e  reason: collision with root package name */
    private f.c<f.g> f5938e;

    /* renamed from: f  reason: collision with root package name */
    private f.c<f.g> f5939f;

    /* renamed from: g  reason: collision with root package name */
    private ResultReceiver f5940g;

    /* renamed from: h  reason: collision with root package name */
    private ResultReceiver f5941h;

    /* renamed from: i  reason: collision with root package name */
    private ResultReceiver f5942i;

    /* renamed from: j  reason: collision with root package name */
    private ResultReceiver f5943j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f5944k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f5945l;

    private void F() {
        this.f5942i = (ResultReceiver) getIntent().getParcelableExtra("alternative_billing_only_dialog_result_receiver");
        this.f5938e.a(new g.a((PendingIntent) getIntent().getParcelableExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT")).a());
    }

    private void G() {
        this.f5943j = (ResultReceiver) getIntent().getParcelableExtra("external_payment_dialog_result_receiver");
        this.f5939f.a(new g.a((PendingIntent) getIntent().getParcelableExtra("external_payment_dialog_pending_intent")).a());
    }

    private Intent H(String str) {
        Intent intent = new Intent("com.android.vending.billing.ALTERNATIVE_BILLING");
        intent.setPackage(getApplicationContext().getPackageName());
        intent.putExtra("ALTERNATIVE_BILLING_USER_CHOICE_DATA", str);
        intent.putExtra("BROADCAST_RECEIVER_LOGGING_PAYLOAD", g0.e(3, com.google.android.gms.internal.play_billing.j.B(g0.a(intent.getAction()))).h());
        return intent;
    }

    private Intent I() {
        Intent intent = new Intent("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        intent.setPackage(getApplicationContext().getPackageName());
        intent.putExtra("BROADCAST_RECEIVER_LOGGING_PAYLOAD", g0.e(3, com.google.android.gms.internal.play_billing.j.B(g0.a(intent.getAction()))).h());
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void J(f.a aVar) {
        Intent a10 = aVar.a();
        int c10 = com.google.android.gms.internal.play_billing.b0.c(a10, "ProxyBillingActivity");
        ResultReceiver resultReceiver = this.f5942i;
        if (resultReceiver != null) {
            resultReceiver.send(c10, a10 == null ? null : a10.getExtras());
        }
        if (aVar.b() != -1 || c10 != 0) {
            int b10 = aVar.b();
            com.google.android.gms.internal.play_billing.b0.k("ProxyBillingActivity", "Alternative billing only dialog finished with resultCode " + b10 + " and billing's responseCode: " + c10);
        }
        finish();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void K(f.a aVar) {
        Intent a10 = aVar.a();
        int c10 = com.google.android.gms.internal.play_billing.b0.c(a10, "ProxyBillingActivity");
        ResultReceiver resultReceiver = this.f5943j;
        if (resultReceiver != null) {
            resultReceiver.send(c10, a10 == null ? null : a10.getExtras());
        }
        if (aVar.b() != -1 || c10 != 0) {
            com.google.android.gms.internal.play_billing.b0.k("ProxyBillingActivity", String.format("External offer dialog finished with resultCode: %s and billing's responseCode: %s", Integer.valueOf(aVar.b()), Integer.valueOf(c10)));
        }
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityResult(int i10, int i11, Intent intent) {
        ResultReceiver resultReceiver;
        Intent I;
        super.onActivityResult(i10, i11, intent);
        if (i10 == 100 || i10 == 110) {
            int c10 = com.google.android.gms.internal.play_billing.b0.c(intent, "ProxyBillingActivity");
            if (i11 == -1) {
                if (c10 != 0) {
                    i11 = -1;
                } else {
                    c10 = 0;
                    resultReceiver = this.f5940g;
                    if (resultReceiver == null) {
                        resultReceiver.send(c10, intent != null ? intent.getExtras() : null);
                    } else {
                        if (intent != null) {
                            if (intent.getExtras() != null) {
                                String string = intent.getExtras().getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
                                if (string != null) {
                                    I = H(string);
                                } else {
                                    I = I();
                                    I.putExtras(intent.getExtras());
                                }
                            } else {
                                I = I();
                                com.google.android.gms.internal.play_billing.b0.k("ProxyBillingActivity", "Got null bundle!");
                                I.putExtra("RESPONSE_CODE", 6);
                                I.putExtra("DEBUG_MESSAGE", "An internal error occurred.");
                                h.a c11 = h.c();
                                c11.c(6);
                                c11.b("An internal error occurred.");
                                I.putExtra("FAILURE_LOGGING_PAYLOAD", g0.b(22, 2, c11.a()).h());
                            }
                            I.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                        } else {
                            I = I();
                        }
                        if (i10 == 110) {
                            I.putExtra("IS_FIRST_PARTY_PURCHASE", true);
                        }
                        sendBroadcast(I);
                    }
                }
            }
            com.google.android.gms.internal.play_billing.b0.k("ProxyBillingActivity", "Activity finished with resultCode " + i11 + " and billing's responseCode: " + c10);
            resultReceiver = this.f5940g;
            if (resultReceiver == null) {
            }
        } else if (i10 == 101) {
            int a10 = com.google.android.gms.internal.play_billing.b0.a(intent, "ProxyBillingActivity");
            ResultReceiver resultReceiver2 = this.f5941h;
            if (resultReceiver2 != null) {
                resultReceiver2.send(a10, intent != null ? intent.getExtras() : null);
            }
        } else {
            com.google.android.gms.internal.play_billing.b0.k("ProxyBillingActivity", "Got onActivityResult with wrong requestCode: " + i10 + "; skipping...");
        }
        this.f5944k = false;
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.activity.ComponentActivity, androidx.core.app.o, android.app.Activity
    public void onCreate(Bundle bundle) {
        PendingIntent pendingIntent;
        int i10;
        super.onCreate(bundle);
        this.f5938e = registerForActivityResult(new g.g(), new f.b() { // from class: com.android.billingclient.api.u0
            @Override // f.b
            public final void a(Object obj) {
                ProxyBillingActivity.this.J((f.a) obj);
            }
        });
        this.f5939f = registerForActivityResult(new g.g(), new f.b() { // from class: com.android.billingclient.api.v0
            @Override // f.b
            public final void a(Object obj) {
                ProxyBillingActivity.this.K((f.a) obj);
            }
        });
        if (bundle != null) {
            com.google.android.gms.internal.play_billing.b0.j("ProxyBillingActivity", "Launching Play Store billing flow from savedInstanceState");
            this.f5944k = bundle.getBoolean("send_cancelled_broadcast_if_finished", false);
            if (bundle.containsKey("result_receiver")) {
                this.f5940g = (ResultReceiver) bundle.getParcelable("result_receiver");
            } else if (bundle.containsKey("in_app_message_result_receiver")) {
                this.f5941h = (ResultReceiver) bundle.getParcelable("in_app_message_result_receiver");
            } else if (bundle.containsKey("alternative_billing_only_dialog_result_receiver")) {
                this.f5942i = (ResultReceiver) bundle.getParcelable("alternative_billing_only_dialog_result_receiver");
            } else if (bundle.containsKey("external_payment_dialog_result_receiver")) {
                this.f5943j = (ResultReceiver) bundle.getParcelable("external_payment_dialog_result_receiver");
            }
            this.f5945l = bundle.getBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false);
            return;
        }
        com.google.android.gms.internal.play_billing.b0.j("ProxyBillingActivity", "Launching Play Store billing flow");
        if (getIntent().hasExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT")) {
            F();
        } else if (getIntent().hasExtra("external_payment_dialog_pending_intent")) {
            G();
        } else {
            if (getIntent().hasExtra("BUY_INTENT")) {
                pendingIntent = (PendingIntent) getIntent().getParcelableExtra("BUY_INTENT");
                if (getIntent().hasExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT") && getIntent().getBooleanExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false)) {
                    this.f5945l = true;
                    i10 = R.styleable.AppCompatTheme_textColorAlertDialogListItem;
                }
                i10 = 100;
            } else {
                if (getIntent().hasExtra("SUBS_MANAGEMENT_INTENT")) {
                    pendingIntent = (PendingIntent) getIntent().getParcelableExtra("SUBS_MANAGEMENT_INTENT");
                    this.f5940g = (ResultReceiver) getIntent().getParcelableExtra("result_receiver");
                } else if (getIntent().hasExtra("IN_APP_MESSAGE_INTENT")) {
                    pendingIntent = (PendingIntent) getIntent().getParcelableExtra("IN_APP_MESSAGE_INTENT");
                    this.f5941h = (ResultReceiver) getIntent().getParcelableExtra("in_app_message_result_receiver");
                    i10 = 101;
                } else {
                    pendingIntent = null;
                }
                i10 = 100;
            }
            try {
                this.f5944k = true;
                startIntentSenderForResult(pendingIntent.getIntentSender(), i10, new Intent(), 0, 0, 0);
            } catch (IntentSender.SendIntentException e10) {
                com.google.android.gms.internal.play_billing.b0.l("ProxyBillingActivity", "Got exception while trying to start a purchase flow.", e10);
                ResultReceiver resultReceiver = this.f5940g;
                if (resultReceiver != null) {
                    resultReceiver.send(6, null);
                } else {
                    ResultReceiver resultReceiver2 = this.f5941h;
                    if (resultReceiver2 != null) {
                        resultReceiver2.send(0, null);
                    } else {
                        Intent I = I();
                        if (this.f5945l) {
                            I.putExtra("IS_FIRST_PARTY_PURCHASE", true);
                        }
                        I.putExtra("RESPONSE_CODE", 6);
                        I.putExtra("DEBUG_MESSAGE", "An internal error occurred.");
                        sendBroadcast(I);
                    }
                }
                this.f5944k = false;
                finish();
            }
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (isFinishing() && this.f5944k) {
            Intent I = I();
            I.putExtra("RESPONSE_CODE", 1);
            I.putExtra("DEBUG_MESSAGE", "Billing dialog closed.");
            sendBroadcast(I);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.activity.ComponentActivity, androidx.core.app.o, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.f5940g;
        if (resultReceiver != null) {
            bundle.putParcelable("result_receiver", resultReceiver);
        }
        ResultReceiver resultReceiver2 = this.f5941h;
        if (resultReceiver2 != null) {
            bundle.putParcelable("in_app_message_result_receiver", resultReceiver2);
        }
        ResultReceiver resultReceiver3 = this.f5942i;
        if (resultReceiver3 != null) {
            bundle.putParcelable("alternative_billing_only_dialog_result_receiver", resultReceiver3);
        }
        ResultReceiver resultReceiver4 = this.f5943j;
        if (resultReceiver4 != null) {
            bundle.putParcelable("external_payment_dialog_result_receiver", resultReceiver4);
        }
        bundle.putBoolean("send_cancelled_broadcast_if_finished", this.f5944k);
        bundle.putBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", this.f5945l);
    }
}
