.class public final Lq3/o;
.super Lc3/a;
.source "SourceFile"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lq3/o;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public e:I

.field public f:I

.field public g:I

.field public h:J

.field public i:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lq3/p;

    invoke-direct {v0}, Lq3/p;-><init>()V

    sput-object v0, Lq3/o;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(IIIJI)V
    .locals 0

    invoke-direct {p0}, Lc3/a;-><init>()V

    iput p1, p0, Lq3/o;->e:I

    iput p2, p0, Lq3/o;->f:I

    iput p3, p0, Lq3/o;->g:I

    iput-wide p4, p0, Lq3/o;->h:J

    iput p6, p0, Lq3/o;->i:I

    return-void
.end method


# virtual methods
.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 3

    invoke-static {p1}, Lc3/c;->a(Landroid/os/Parcel;)I

    move-result p2

    iget v0, p0, Lq3/o;->e:I

    const/4 v1, 0x2

    invoke-static {p1, v1, v0}, Lc3/c;->i(Landroid/os/Parcel;II)V

    iget v0, p0, Lq3/o;->f:I

    const/4 v1, 0x3

    invoke-static {p1, v1, v0}, Lc3/c;->i(Landroid/os/Parcel;II)V

    iget v0, p0, Lq3/o;->g:I

    const/4 v1, 0x4

    invoke-static {p1, v1, v0}, Lc3/c;->i(Landroid/os/Parcel;II)V

    iget-wide v0, p0, Lq3/o;->h:J

    const/4 v2, 0x5

    invoke-static {p1, v2, v0, v1}, Lc3/c;->k(Landroid/os/Parcel;IJ)V

    iget v0, p0, Lq3/o;->i:I

    const/4 v1, 0x6

    invoke-static {p1, v1, v0}, Lc3/c;->i(Landroid/os/Parcel;II)V

    invoke-static {p1, p2}, Lc3/c;->b(Landroid/os/Parcel;I)V

    return-void
.end method
