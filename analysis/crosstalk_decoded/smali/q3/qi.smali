.class public final Lq3/qi;
.super Lc3/a;
.source "SourceFile"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lq3/qi;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final e:D

.field private final f:D


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lq3/fj;

    invoke-direct {v0}, Lq3/fj;-><init>()V

    sput-object v0, Lq3/qi;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(DD)V
    .locals 0

    invoke-direct {p0}, Lc3/a;-><init>()V

    iput-wide p1, p0, Lq3/qi;->e:D

    iput-wide p3, p0, Lq3/qi;->f:D

    return-void
.end method


# virtual methods
.method public final b()D
    .locals 2

    iget-wide v0, p0, Lq3/qi;->e:D

    return-wide v0
.end method

.method public final c()D
    .locals 2

    iget-wide v0, p0, Lq3/qi;->f:D

    return-wide v0
.end method

.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 3

    invoke-static {p1}, Lc3/c;->a(Landroid/os/Parcel;)I

    move-result p2

    iget-wide v0, p0, Lq3/qi;->e:D

    const/4 v2, 0x1

    invoke-static {p1, v2, v0, v1}, Lc3/c;->f(Landroid/os/Parcel;ID)V

    iget-wide v0, p0, Lq3/qi;->f:D

    const/4 v2, 0x2

    invoke-static {p1, v2, v0, v1}, Lc3/c;->f(Landroid/os/Parcel;ID)V

    invoke-static {p1, p2}, Lc3/c;->b(Landroid/os/Parcel;I)V

    return-void
.end method
