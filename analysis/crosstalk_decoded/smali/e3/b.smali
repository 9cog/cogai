.class public Le3/b;
.super Lc3/a;
.source "SourceFile"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Le3/b;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final e:Z

.field private final f:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Le3/i;

    invoke-direct {v0}, Le3/i;-><init>()V

    sput-object v0, Le3/b;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(ZI)V
    .locals 0

    invoke-direct {p0}, Lc3/a;-><init>()V

    iput-boolean p1, p0, Le3/b;->e:Z

    iput p2, p0, Le3/b;->f:I

    return-void
.end method


# virtual methods
.method public b()Z
    .locals 1

    iget-boolean v0, p0, Le3/b;->e:Z

    return v0
.end method

.method public c()I
    .locals 1

    iget v0, p0, Le3/b;->f:I

    return v0
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 2

    invoke-static {p1}, Lc3/c;->a(Landroid/os/Parcel;)I

    move-result p2

    invoke-virtual {p0}, Le3/b;->b()Z

    move-result v0

    const/4 v1, 0x1

    invoke-static {p1, v1, v0}, Lc3/c;->c(Landroid/os/Parcel;IZ)V

    invoke-virtual {p0}, Le3/b;->c()I

    move-result v0

    const/4 v1, 0x2

    invoke-static {p1, v1, v0}, Lc3/c;->i(Landroid/os/Parcel;II)V

    invoke-static {p1, p2}, Lc3/c;->b(Landroid/os/Parcel;I)V

    return-void
.end method
