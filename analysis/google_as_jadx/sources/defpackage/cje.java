package defpackage;

import android.content.Context;
import android.provider.Settings;
/* compiled from: PG */
/* renamed from: cje  reason: default package */
/* loaded from: classes.dex */
public enum cje {
    USER_LEVEL_PERMISSIONS(new cjd("android.permission.RECORD_AUDIO") { // from class: cjc
        private final String a;

        {
            this.a = r1;
        }

        @Override // defpackage.cjd
        public final String a() {
            return this.a;
        }

        @Override // defpackage.cjd
        public final boolean b(Context context) {
            if (context.checkSelfPermission(this.a) == 0) {
                return true;
            }
            return false;
        }
    }, new cjd() { // from class: cjf
        @Override // defpackage.cjd
        public final String a() {
            int i = us.a;
            return "android.permission.SYSTEM_APPLICATION_OVERLAY";
        }

        @Override // defpackage.cjd
        public final boolean b(Context context) {
            return Settings.canDrawOverlays(context);
        }
    }),
    PRIVILEGED_PERMISSIONS(new cjd("android.permission.CAPTURE_MEDIA_OUTPUT") { // from class: cjc
        private final String a;

        {
            this.a = r1;
        }

        @Override // defpackage.cjd
        public final String a() {
            return this.a;
        }

        @Override // defpackage.cjd
        public final boolean b(Context context) {
            if (context.checkSelfPermission(this.a) == 0) {
                return true;
            }
            return false;
        }
    }, new cjd("android.permission.MODIFY_AUDIO_ROUTING") { // from class: cjc
        private final String a;

        {
            this.a = r1;
        }

        @Override // defpackage.cjd
        public final String a() {
            return this.a;
        }

        @Override // defpackage.cjd
        public final boolean b(Context context) {
            if (context.checkSelfPermission(this.a) == 0) {
                return true;
            }
            return false;
        }
    }),
    PRIVILEGED_PERMISSIONS_CALLS(new cjd("android.permission.CAPTURE_AUDIO_OUTPUT") { // from class: cjc
        private final String a;

        {
            this.a = r1;
        }

        @Override // defpackage.cjd
        public final String a() {
            return this.a;
        }

        @Override // defpackage.cjd
        public final boolean b(Context context) {
            if (context.checkSelfPermission(this.a) == 0) {
                return true;
            }
            return false;
        }
    }, new cjd("android.permission.MODIFY_PHONE_STATE") { // from class: cjc
        private final String a;

        {
            this.a = r1;
        }

        @Override // defpackage.cjd
        public final String a() {
            return this.a;
        }

        @Override // defpackage.cjd
        public final boolean b(Context context) {
            if (context.checkSelfPermission(this.a) == 0) {
                return true;
            }
            return false;
        }
    }, new cjd("android.permission.CONTROL_INCALL_EXPERIENCE") { // from class: cjc
        private final String a;

        {
            this.a = r1;
        }

        @Override // defpackage.cjd
        public final String a() {
            return this.a;
        }

        @Override // defpackage.cjd
        public final boolean b(Context context) {
            if (context.checkSelfPermission(this.a) == 0) {
                return true;
            }
            return false;
        }
    }, new cjd("android.permission.MODIFY_AUDIO_ROUTING") { // from class: cjc
        private final String a;

        {
            this.a = r1;
        }

        @Override // defpackage.cjd
        public final String a() {
            return this.a;
        }

        @Override // defpackage.cjd
        public final boolean b(Context context) {
            if (context.checkSelfPermission(this.a) == 0) {
                return true;
            }
            return false;
        }
    }),
    PRIVILEGED_PERMISSIONS_VOIP_CAPTURE(new cjd("android.permission.CAPTURE_VOICE_COMMUNICATION_OUTPUT") { // from class: cjc
        private final String a;

        {
            this.a = r1;
        }

        @Override // defpackage.cjd
        public final String a() {
            return this.a;
        }

        @Override // defpackage.cjd
        public final boolean b(Context context) {
            if (context.checkSelfPermission(this.a) == 0) {
                return true;
            }
            return false;
        }
    });
    
    public final lgq e;

    cje(cjd... cjdVarArr) {
        this.e = lgq.l(cjdVarArr);
    }
}
