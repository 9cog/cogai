.class public final Lo3/k0;
.super Lc3/a;
.source "SourceFile"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lo3/k0;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final e:I

.field private final f:Lo3/i0;

.field private final g:Lt3/c0;

.field private final h:Lt3/z;

.field private final i:Landroid/app/PendingIntent;

.field private final j:Lo3/e1;

.field private final k:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lo3/l0;

    invoke-direct {v0}, Lo3/l0;-><init>()V

    sput-object v0, Lo3/k0;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method constructor <init>(ILo3/i0;Landroid/os/IBinder;Landroid/os/IBinder;Landroid/app/PendingIntent;Landroid/os/IBinder;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Lc3/a;-><init>()V

    iput p1, p0, Lo3/k0;->e:I

    iput-object p2, p0, Lo3/k0;->f:Lo3/i0;

    const/4 p1, 0x0

    if-eqz p3, :cond_0

    invoke-static {p3}, Lt3/b0;->j(Landroid/os/IBinder;)Lt3/c0;

    move-result-object p2

    goto :goto_0

    :cond_0
    move-object p2, p1

    :goto_0
    iput-object p2, p0, Lo3/k0;->g:Lt3/c0;

    iput-object p5, p0, Lo3/k0;->i:Landroid/app/PendingIntent;

    if-eqz p4, :cond_1

    invoke-static {p4}, Lt3/y;->j(Landroid/os/IBinder;)Lt3/z;

    move-result-object p2

    goto :goto_1

    :cond_1
    move-object p2, p1

    :goto_1
    iput-object p2, p0, Lo3/k0;->h:Lt3/z;

    if-eqz p6, :cond_3

    const-string p1, "com.google.android.gms.location.internal.IFusedLocationProviderCallback"

    invoke-interface {p6, p1}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object p1

    instance-of p2, p1, Lo3/e1;

    if-eqz p2, :cond_2

    check-cast p1, Lo3/e1;

    goto :goto_2

    :cond_2
    new-instance p1, Lo3/c1;

    invoke-direct {p1, p6}, Lo3/c1;-><init>(Landroid/os/IBinder;)V

    :cond_3
    :goto_2
    iput-object p1, p0, Lo3/k0;->j:Lo3/e1;

    iput-object p7, p0, Lo3/k0;->k:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 5

    iget v0, p0, Lo3/k0;->e:I

    invoke-static {p1}, Lc3/c;->a(Landroid/os/Parcel;)I

    move-result v1

    const/4 v2, 0x1

    invoke-static {p1, v2, v0}, Lc3/c;->i(Landroid/os/Parcel;II)V

    iget-object v0, p0, Lo3/k0;->f:Lo3/i0;

    const/4 v2, 0x2

    const/4 v3, 0x0

    invoke-static {p1, v2, v0, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    iget-object v0, p0, Lo3/k0;->g:Lt3/c0;

    const/4 v2, 0x0

    if-nez v0, :cond_0

    move-object v0, v2

    goto :goto_0

    :cond_0
    invoke-interface {v0}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    move-result-object v0

    :goto_0
    const/4 v4, 0x3

    invoke-static {p1, v4, v0, v3}, Lc3/c;->h(Landroid/os/Parcel;ILandroid/os/IBinder;Z)V

    const/4 v0, 0x4

    iget-object v4, p0, Lo3/k0;->i:Landroid/app/PendingIntent;

    invoke-static {p1, v0, v4, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    iget-object p2, p0, Lo3/k0;->h:Lt3/z;

    if-nez p2, :cond_1

    move-object p2, v2

    goto :goto_1

    :cond_1
    invoke-interface {p2}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    move-result-object p2

    :goto_1
    const/4 v0, 0x5

    invoke-static {p1, v0, p2, v3}, Lc3/c;->h(Landroid/os/Parcel;ILandroid/os/IBinder;Z)V

    iget-object p2, p0, Lo3/k0;->j:Lo3/e1;

    if-nez p2, :cond_2

    goto :goto_2

    :cond_2
    invoke-interface {p2}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    move-result-object v2

    :goto_2
    const/4 p2, 0x6

    invoke-static {p1, p2, v2, v3}, Lc3/c;->h(Landroid/os/Parcel;ILandroid/os/IBinder;Z)V

    const/16 p2, 0x8

    iget-object v0, p0, Lo3/k0;->k:Ljava/lang/String;

    invoke-static {p1, p2, v0, v3}, Lc3/c;->n(Landroid/os/Parcel;ILjava/lang/String;Z)V

    invoke-static {p1, v1}, Lc3/c;->b(Landroid/os/Parcel;I)V

    return-void
.end method
