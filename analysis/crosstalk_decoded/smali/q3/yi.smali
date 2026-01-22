.class public final Lq3/yi;
.super Lc3/a;
.source "SourceFile"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lq3/yi;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final e:I

.field private final f:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lq3/zi;

    invoke-direct {v0}, Lq3/zi;-><init>()V

    sput-object v0, Lq3/yi;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(IZ)V
    .locals 0

    invoke-direct {p0}, Lc3/a;-><init>()V

    iput p1, p0, Lq3/yi;->e:I

    iput-boolean p2, p0, Lq3/yi;->f:Z

    return-void
.end method


# virtual methods
.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 2

    invoke-static {p1}, Lc3/c;->a(Landroid/os/Parcel;)I

    move-result p2

    iget v0, p0, Lq3/yi;->e:I

    const/4 v1, 0x1

    invoke-static {p1, v1, v0}, Lc3/c;->i(Landroid/os/Parcel;II)V

    iget-boolean v0, p0, Lq3/yi;->f:Z

    const/4 v1, 0x2

    invoke-static {p1, v1, v0}, Lc3/c;->c(Landroid/os/Parcel;IZ)V

    invoke-static {p1, p2}, Lc3/c;->b(Landroid/os/Parcel;I)V

    return-void
.end method
