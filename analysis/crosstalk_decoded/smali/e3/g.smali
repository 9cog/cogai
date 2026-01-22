.class public Le3/g;
.super Lc3/a;
.source "SourceFile"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Le3/g;",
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

    new-instance v0, Le3/l;

    invoke-direct {v0}, Le3/l;-><init>()V

    sput-object v0, Le3/g;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Le3/g;-><init>(IZ)V

    return-void
.end method

.method public constructor <init>(IZ)V
    .locals 0

    invoke-direct {p0}, Lc3/a;-><init>()V

    iput p1, p0, Le3/g;->e:I

    iput-boolean p2, p0, Le3/g;->f:Z

    return-void
.end method


# virtual methods
.method public b()I
    .locals 1

    iget v0, p0, Le3/g;->e:I

    return v0
.end method

.method public final c()Z
    .locals 1

    iget-boolean v0, p0, Le3/g;->f:Z

    return v0
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 2

    invoke-static {p1}, Lc3/c;->a(Landroid/os/Parcel;)I

    move-result p2

    invoke-virtual {p0}, Le3/g;->b()I

    move-result v0

    const/4 v1, 0x1

    invoke-static {p1, v1, v0}, Lc3/c;->i(Landroid/os/Parcel;II)V

    iget-boolean v0, p0, Le3/g;->f:Z

    const/4 v1, 0x2

    invoke-static {p1, v1, v0}, Lc3/c;->c(Landroid/os/Parcel;IZ)V

    invoke-static {p1, p2}, Lc3/c;->b(Landroid/os/Parcel;I)V

    return-void
.end method
