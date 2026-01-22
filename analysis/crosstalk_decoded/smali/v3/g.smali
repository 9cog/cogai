.class public final Lv3/g;
.super Lm3/a;
.source "SourceFile"


# direct methods
.method constructor <init>(Landroid/os/IBinder;)V
    .locals 1

    const-string v0, "com.google.android.gms.signin.internal.ISignInService"

    invoke-direct {p0, p1, v0}, Lm3/a;-><init>(Landroid/os/IBinder;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final G1(Lv3/j;Lv3/f;)V
    .locals 1

    invoke-virtual {p0}, Lm3/a;->g()Landroid/os/Parcel;

    move-result-object v0

    invoke-static {v0, p1}, Lm3/c;->c(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    invoke-static {v0, p2}, Lm3/c;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    const/16 p1, 0xc

    invoke-virtual {p0, p1, v0}, Lm3/a;->j(ILandroid/os/Parcel;)V

    return-void
.end method
