.class public final Lhls;
.super Lhmw;
.source "PG"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;


# instance fields
.field a:Landroid/os/Bundle;

.field b:[Lhiv;

.field c:I

.field d:Lhlu;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lhlt;

    .line 2
    .line 3
    invoke-direct {v0}, Lhlt;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lhls;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    .line 8
    return-void
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lhmw;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/os/Bundle;[Lhiv;ILhlu;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lhmw;-><init>()V

    iput-object p1, p0, Lhls;->a:Landroid/os/Bundle;

    iput-object p2, p0, Lhls;->b:[Lhiv;

    iput p3, p0, Lhls;->c:I

    iput-object p4, p0, Lhls;->d:Lhlu;

    return-void
.end method


# virtual methods
.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 3

    .line 1
    invoke-static {p1}, Lhnd;->c(Landroid/os/Parcel;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    iget-object v2, p0, Lhls;->a:Landroid/os/Bundle;

    .line 7
    .line 8
    invoke-static {p1, v1, v2}, Lhnd;->j(Landroid/os/Parcel;ILandroid/os/Bundle;)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    iget-object v2, p0, Lhls;->b:[Lhiv;

    .line 13
    .line 14
    invoke-static {p1, v1, v2, p2}, Lhnd;->q(Landroid/os/Parcel;I[Landroid/os/Parcelable;I)V

    .line 15
    .line 16
    .line 17
    const/4 v1, 0x3

    .line 18
    iget v2, p0, Lhls;->c:I

    .line 19
    .line 20
    invoke-static {p1, v1, v2}, Lhnd;->h(Landroid/os/Parcel;II)V

    .line 21
    .line 22
    .line 23
    const/4 v1, 0x4

    .line 24
    iget-object p0, p0, Lhls;->d:Lhlu;

    .line 25
    .line 26
    invoke-static {p1, v1, p0, p2}, Lhnd;->o(Landroid/os/Parcel;ILandroid/os/Parcelable;I)V

    .line 27
    .line 28
    .line 29
    invoke-static {p1, v0}, Lhnd;->e(Landroid/os/Parcel;I)V

    .line 30
    .line 31
    .line 32
    return-void
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method
