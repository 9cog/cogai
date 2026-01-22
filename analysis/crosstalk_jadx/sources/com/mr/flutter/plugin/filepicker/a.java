package com.mr.flutter.plugin.filepicker;

import android.net.Uri;
import java.util.HashMap;
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    final String f8255a;

    /* renamed from: b  reason: collision with root package name */
    final String f8256b;

    /* renamed from: c  reason: collision with root package name */
    final Uri f8257c;

    /* renamed from: d  reason: collision with root package name */
    final long f8258d;

    /* renamed from: e  reason: collision with root package name */
    final byte[] f8259e;

    /* renamed from: com.mr.flutter.plugin.filepicker.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0100a {

        /* renamed from: a  reason: collision with root package name */
        private String f8260a;

        /* renamed from: b  reason: collision with root package name */
        private String f8261b;

        /* renamed from: c  reason: collision with root package name */
        private Uri f8262c;

        /* renamed from: d  reason: collision with root package name */
        private long f8263d;

        /* renamed from: e  reason: collision with root package name */
        private byte[] f8264e;

        public a a() {
            return new a(this.f8260a, this.f8261b, this.f8262c, this.f8263d, this.f8264e);
        }

        public C0100a b(byte[] bArr) {
            this.f8264e = bArr;
            return this;
        }

        public C0100a c(String str) {
            this.f8261b = str;
            return this;
        }

        public C0100a d(String str) {
            this.f8260a = str;
            return this;
        }

        public C0100a e(long j10) {
            this.f8263d = j10;
            return this;
        }

        public C0100a f(Uri uri) {
            this.f8262c = uri;
            return this;
        }
    }

    public a(String str, String str2, Uri uri, long j10, byte[] bArr) {
        this.f8255a = str;
        this.f8256b = str2;
        this.f8258d = j10;
        this.f8259e = bArr;
        this.f8257c = uri;
    }

    public HashMap<String, Object> a() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("path", this.f8255a);
        hashMap.put("name", this.f8256b);
        hashMap.put("size", Long.valueOf(this.f8258d));
        hashMap.put("bytes", this.f8259e);
        hashMap.put("identifier", this.f8257c.toString());
        return hashMap;
    }
}
