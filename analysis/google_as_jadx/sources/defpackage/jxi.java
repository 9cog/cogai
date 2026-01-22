package defpackage;

import android.accounts.Account;
/* compiled from: PG */
/* renamed from: jxi  reason: default package */
/* loaded from: classes.dex */
public final class jxi {
    public static final Account a = new Account("shared", "mobstore");

    public static Account a(String str) {
        boolean z;
        if (d(str)) {
            return a;
        }
        int indexOf = str.indexOf(58);
        if (indexOf >= 0) {
            z = true;
        } else {
            z = false;
        }
        hfc.B(z, "Malformed account", new Object[0]);
        return new Account(str.substring(indexOf + 1), str.substring(0, indexOf));
    }

    public static String b(Account account) {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (account.type.indexOf(58) == -1) {
            z = true;
        } else {
            z = false;
        }
        hfc.B(z, "Account type contains ':'.", new Object[0]);
        if (account.type.indexOf(47) == -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        hfc.B(z2, "Account type contains '/'.", new Object[0]);
        if (account.name.indexOf(47) != -1) {
            z3 = false;
        }
        hfc.B(z3, "Account name contains '/'.", new Object[0]);
        if (c(account)) {
            return "shared";
        }
        return account.type + ":" + account.name;
    }

    public static boolean c(Account account) {
        return a.equals(account);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean d(String str) {
        return "shared".equals(str);
    }
}
