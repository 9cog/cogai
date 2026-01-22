package com.google.android.libraries.phenotype.client.stable;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.Callable;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class AccountRemovedBroadcastReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(final Context context, Intent intent) {
        String stringExtra;
        final String str;
        man manVar;
        man manVar2;
        if ("android.accounts.action.ACCOUNT_REMOVED".equals(intent.getAction()) && (stringExtra = intent.getStringExtra("accountType")) != null) {
            if ("com.google".equals(stringExtra) || "com.google.work".equals(stringExtra) || "cn.google".equals(stringExtra) || "__logged_out_type".equals(stringExtra)) {
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    str = extras.getString("authAccount");
                } else {
                    str = null;
                }
                if (str != null && (str.contains("../") || str.contains("/.."))) {
                    Log.w("AccountRemovedRecv", a.am(str, "Got an invalid account name for P/H that includes '..':", ". Exiting."));
                    return;
                }
                jgz.c();
                final jgz a = jgz.a(context);
                if (a == null) {
                    Log.w("AccountRemovedRecv", "Did not set PhenotypeContext before Account Removed Broadcast. Exiting.");
                    return;
                }
                final BroadcastReceiver.PendingResult goAsync = goAsync();
                man[] manVarArr = new man[2];
                if (str != null) {
                    manVar = lys.h(maf.q(jhv.b(a).b(new jhu(str, 1), a.b())), new lzc() { // from class: jht
                        @Override // defpackage.lzc
                        public final man a(Object obj) {
                            Void r8 = (Void) obj;
                            int i = jhv.a;
                            int i2 = lgq.d;
                            lgl lglVar = new lgl();
                            jgz jgzVar = jgz.this;
                            lglVar.h(jgzVar.b);
                            int i3 = hsw.a;
                            Context context2 = jgzVar.b;
                            if (!context2.isDeviceProtectedStorage()) {
                                context2 = context2.createDeviceProtectedStorageContext();
                            }
                            lglVar.h(context2);
                            lgq f = lglVar.f();
                            int i4 = ((lmc) f).c;
                            boolean z = true;
                            for (int i5 = 0; i5 < i4; i5++) {
                                String str2 = str;
                                String valueOf = String.valueOf(((Context) f.get(i5)).getFilesDir());
                                File file = new File(valueOf + "/phenotype/shared/" + str2);
                                Log.i("PhenotypeAccountStore", "Removing snapshots for removed user");
                                if (file.exists()) {
                                    z = jhv.a(file);
                                }
                            }
                            if (z) {
                                return mai.a;
                            }
                            return mgb.H(new IOException("Unable to remove snapshots for removed user"));
                        }
                    }, a.b());
                } else {
                    manVar = mai.a;
                }
                manVarArr[0] = lxz.g(manVar, IOException.class, new kza() { // from class: jhm
                    @Override // defpackage.kza
                    public final Object a(Object obj) {
                        return Integer.valueOf(Log.w("AccountRemovedRecv", "Failed to remove account snapshot: ", (IOException) obj));
                    }
                }, lzj.a);
                if (str != null) {
                    manVar2 = a.b().a(new Runnable() { // from class: jhn
                        @Override // java.lang.Runnable
                        public final void run() {
                            SharedPreferences a2 = jhw.a(context);
                            SharedPreferences.Editor editor = null;
                            for (Map.Entry<String, ?> entry : a2.getAll().entrySet()) {
                                if (entry.getValue() instanceof String) {
                                    if (entry.getValue().equals(str)) {
                                        if (editor == null) {
                                            editor = a2.edit();
                                        }
                                        editor.remove(entry.getKey());
                                    }
                                }
                            }
                            if (editor != null) {
                                editor.commit();
                            }
                        }
                    });
                } else {
                    manVar2 = mai.a;
                }
                manVarArr[1] = manVar2;
                mgb.T(manVarArr).a(new Callable() { // from class: jho
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        goAsync.finish();
                        return null;
                    }
                }, lzj.a);
            }
        }
    }
}
