.class public final Lo3/f1;
.super Lo3/a;
.source "SourceFile"

# interfaces
.implements Lo3/g1;


# direct methods
.method constructor <init>(Landroid/os/IBinder;)V
    .locals 1

    const-string v0, "com.google.android.gms.location.internal.IGoogleLocationManagerService"

    invoke-direct {p0, p1, v0}, Lo3/a;-><init>(Landroid/os/IBinder;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final C(Lt3/d;Lo3/i1;)V
    .locals 1

    invoke-virtual {p0}, Lo3/a;->g()Landroid/os/Parcel;

    move-result-object v0

    invoke-static {v0, p1}, Lo3/n;->b(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    invoke-static {v0, p2}, Lo3/n;->c(Landroid/os/Parcel;Landroid/os/IInterface;)V

    const/16 p1, 0x52

    invoke-virtual {p0, p1, v0}, Lo3/a;->l(ILandroid/os/Parcel;)V

    return-void
.end method

.method public final M0(Lt3/d;Lo3/g0;)V
    .locals 1

    invoke-virtual {p0}, Lo3/a;->g()Landroid/os/Parcel;

    move-result-object v0

    invoke-static {v0, p1}, Lo3/n;->b(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    invoke-static {v0, p2}, Lo3/n;->b(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    const/16 p1, 0x5a

    invoke-virtual {p0, p1, v0}, Lo3/a;->l(ILandroid/os/Parcel;)V

    return-void
.end method

.method public final V(Lo3/k0;)V
    .locals 1

    invoke-virtual {p0}, Lo3/a;->g()Landroid/os/Parcel;

    move-result-object v0

    invoke-static {v0, p1}, Lo3/n;->b(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    const/16 p1, 0x3b

    invoke-virtual {p0, p1, v0}, Lo3/a;->l(ILandroid/os/Parcel;)V

    return-void
.end method

.method public final W0(Lo3/g0;Lcom/google/android/gms/location/LocationRequest;La3/d;)V
    .locals 1

    invoke-virtual {p0}, Lo3/a;->g()Landroid/os/Parcel;

    move-result-object v0

    invoke-static {v0, p1}, Lo3/n;->b(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    invoke-static {v0, p2}, Lo3/n;->b(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    invoke-static {v0, p3}, Lo3/n;->c(Landroid/os/Parcel;Landroid/os/IInterface;)V

    const/16 p1, 0x58

    invoke-virtual {p0, p1, v0}, Lo3/a;->l(ILandroid/os/Parcel;)V

    return-void
.end method

.method public final h1(Lt3/g;Lo3/c;Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p0}, Lo3/a;->g()Landroid/os/Parcel;

    move-result-object p3

    invoke-static {p3, p1}, Lo3/n;->b(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    invoke-static {p3, p2}, Lo3/n;->c(Landroid/os/Parcel;Landroid/os/IInterface;)V

    const/4 p1, 0x0

    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    const/16 p1, 0x3f

    invoke-virtual {p0, p1, p3}, Lo3/a;->l(ILandroid/os/Parcel;)V

    return-void
.end method

.method public final o0(Lo3/g0;La3/d;)V
    .locals 1

    invoke-virtual {p0}, Lo3/a;->g()Landroid/os/Parcel;

    move-result-object v0

    invoke-static {v0, p1}, Lo3/n;->b(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    invoke-static {v0, p2}, Lo3/n;->c(Landroid/os/Parcel;Landroid/os/IInterface;)V

    const/16 p1, 0x59

    invoke-virtual {p0, p1, v0}, Lo3/a;->l(ILandroid/os/Parcel;)V

    return-void
.end method

.method public final p1()Landroid/location/Location;
    .locals 2

    invoke-virtual {p0}, Lo3/a;->g()Landroid/os/Parcel;

    move-result-object v0

    const/4 v1, 0x7

    invoke-virtual {p0, v1, v0}, Lo3/a;->j(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object v0

    sget-object v1, Landroid/location/Location;->CREATOR:Landroid/os/Parcelable$Creator;

    invoke-static {v0, v1}, Lo3/n;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    move-result-object v1

    check-cast v1, Landroid/location/Location;

    invoke-virtual {v0}, Landroid/os/Parcel;->recycle()V

    return-object v1
.end method
