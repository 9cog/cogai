.class public abstract Lo3/d1;
.super Lo3/d;
.source "SourceFile"

# interfaces
.implements Lo3/e1;


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "com.google.android.gms.location.internal.IFusedLocationProviderCallback"

    invoke-direct {p0, v0}, Lo3/d;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method protected final g(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 0

    const/4 p3, 0x1

    if-eq p1, p3, :cond_1

    const/4 p2, 0x2

    if-eq p1, p2, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    invoke-interface {p0}, Lo3/e1;->b()V

    goto :goto_0

    :cond_1
    sget-object p1, Lo3/a1;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {p2, p1}, Lo3/n;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lo3/a1;

    invoke-static {p2}, Lo3/n;->d(Landroid/os/Parcel;)V

    invoke-interface {p0, p1}, Lo3/e1;->w(Lo3/a1;)V

    :goto_0
    return p3
.end method
