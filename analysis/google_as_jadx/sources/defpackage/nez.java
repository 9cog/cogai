package defpackage;

import java.util.logging.Level;
/* compiled from: PG */
/* renamed from: nez  reason: default package */
/* loaded from: classes.dex */
public final class nez {
    public boolean a;
    public boolean b;

    public nez() {
        this.a = false;
        this.b = false;
    }

    public final synchronized boolean a(iht ihtVar) {
        if (!this.b) {
            this.b = true;
            try {
                ihtVar.a("Trying to load PIR native library.");
                System.loadLibrary("client_android_jni");
                this.a = true;
                ihtVar.a("PIR native library load succeeded.");
            } catch (NullPointerException | SecurityException | UnsatisfiedLinkError e) {
                this.a = false;
                ihtVar.g(Level.SEVERE, ihtVar.a, e, "PIR native library load failed.", new Object[0]);
            }
        } else {
            ihtVar.b("PIR native library load skipped; already attempted, was successful=%b", Boolean.valueOf(this.a));
        }
        return this.a;
    }

    public nez(byte[] bArr) {
        this.b = false;
        this.a = false;
    }
}
