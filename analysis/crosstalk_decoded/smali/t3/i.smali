.class public final Lt3/i;
.super Lc3/a;
.source "SourceFile"

# interfaces
.implements Lz2/l;


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lt3/i;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final e:Lcom/google/android/gms/common/api/Status;

.field private final f:Lt3/j;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lt3/o;

    invoke-direct {v0}, Lt3/o;-><init>()V

    sput-object v0, Lt3/i;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(Lcom/google/android/gms/common/api/Status;Lt3/j;)V
    .locals 0

    invoke-direct {p0}, Lc3/a;-><init>()V

    iput-object p1, p0, Lt3/i;->e:Lcom/google/android/gms/common/api/Status;

    iput-object p2, p0, Lt3/i;->f:Lt3/j;

    return-void
.end method


# virtual methods
.method public a()Lcom/google/android/gms/common/api/Status;
    .locals 1

    iget-object v0, p0, Lt3/i;->e:Lcom/google/android/gms/common/api/Status;

    return-object v0
.end method

.method public b()Lt3/j;
    .locals 1

    iget-object v0, p0, Lt3/i;->f:Lt3/j;

    return-object v0
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 4

    invoke-static {p1}, Lc3/c;->a(Landroid/os/Parcel;)I

    move-result v0

    invoke-virtual {p0}, Lt3/i;->a()Lcom/google/android/gms/common/api/Status;

    move-result-object v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    invoke-virtual {p0}, Lt3/i;->b()Lt3/j;

    move-result-object v1

    const/4 v2, 0x2

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    invoke-static {p1, v0}, Lc3/c;->b(Landroid/os/Parcel;I)V

    return-void
.end method
