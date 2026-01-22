package f;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.k;
@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class g implements Parcelable {

    /* renamed from: e  reason: collision with root package name */
    private final IntentSender f8588e;

    /* renamed from: f  reason: collision with root package name */
    private final Intent f8589f;

    /* renamed from: g  reason: collision with root package name */
    private final int f8590g;

    /* renamed from: h  reason: collision with root package name */
    private final int f8591h;

    /* renamed from: i  reason: collision with root package name */
    public static final c f8587i = new c(null);
    public static final Parcelable.Creator<g> CREATOR = new b();

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final IntentSender f8592a;

        /* renamed from: b  reason: collision with root package name */
        private Intent f8593b;

        /* renamed from: c  reason: collision with root package name */
        private int f8594c;

        /* renamed from: d  reason: collision with root package name */
        private int f8595d;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public a(PendingIntent pendingIntent) {
            this(r2);
            k.e(pendingIntent, "pendingIntent");
            IntentSender intentSender = pendingIntent.getIntentSender();
            k.d(intentSender, "pendingIntent.intentSender");
        }

        public a(IntentSender intentSender) {
            k.e(intentSender, "intentSender");
            this.f8592a = intentSender;
        }

        public final g a() {
            return new g(this.f8592a, this.f8593b, this.f8594c, this.f8595d);
        }

        public final a b(Intent intent) {
            this.f8593b = intent;
            return this;
        }

        public final a c(int i10, int i11) {
            this.f8595d = i10;
            this.f8594c = i11;
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static final class b implements Parcelable.Creator<g> {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public g createFromParcel(Parcel inParcel) {
            k.e(inParcel, "inParcel");
            return new g(inParcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public g[] newArray(int i10) {
            return new g[i10];
        }
    }

    /* loaded from: classes.dex */
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public g(IntentSender intentSender, Intent intent, int i10, int i11) {
        k.e(intentSender, "intentSender");
        this.f8588e = intentSender;
        this.f8589f = intent;
        this.f8590g = i10;
        this.f8591h = i11;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public g(Parcel parcel) {
        this((IntentSender) r0, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
        k.e(parcel, "parcel");
        Parcelable readParcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
        k.b(readParcelable);
    }

    public final Intent a() {
        return this.f8589f;
    }

    public final int b() {
        return this.f8590g;
    }

    public final int c() {
        return this.f8591h;
    }

    public final IntentSender d() {
        return this.f8588e;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        k.e(dest, "dest");
        dest.writeParcelable(this.f8588e, i10);
        dest.writeParcelable(this.f8589f, i10);
        dest.writeInt(this.f8590g);
        dest.writeInt(this.f8591h);
    }
}
