.class public final Lb3/c1;
.super Lc3/a;
.source "SourceFile"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lb3/c1;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field e:Landroid/os/Bundle;

.field f:[Ly2/c;

.field g:I

.field h:Lb3/f;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lb3/d1;

    invoke-direct {v0}, Lb3/d1;-><init>()V

    sput-object v0, Lb3/c1;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lc3/a;-><init>()V

    return-void
.end method

.method constructor <init>(Landroid/os/Bundle;[Ly2/c;ILb3/f;)V
    .locals 0

    invoke-direct {p0}, Lc3/a;-><init>()V

    iput-object p1, p0, Lb3/c1;->e:Landroid/os/Bundle;

    iput-object p2, p0, Lb3/c1;->f:[Ly2/c;

    iput p3, p0, Lb3/c1;->g:I

    iput-object p4, p0, Lb3/c1;->h:Lb3/f;

    return-void
.end method


# virtual methods
.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 4

    invoke-static {p1}, Lc3/c;->a(Landroid/os/Parcel;)I

    move-result v0

    iget-object v1, p0, Lb3/c1;->e:Landroid/os/Bundle;

    const/4 v2, 0x1

    const/4 v3, 0x0

    invoke-static {p1, v2, v1, v3}, Lc3/c;->d(Landroid/os/Parcel;ILandroid/os/Bundle;Z)V

    iget-object v1, p0, Lb3/c1;->f:[Ly2/c;

    const/4 v2, 0x2

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->q(Landroid/os/Parcel;I[Landroid/os/Parcelable;IZ)V

    iget v1, p0, Lb3/c1;->g:I

    const/4 v2, 0x3

    invoke-static {p1, v2, v1}, Lc3/c;->i(Landroid/os/Parcel;II)V

    iget-object v1, p0, Lb3/c1;->h:Lb3/f;

    const/4 v2, 0x4

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    invoke-static {p1, v0}, Lc3/c;->b(Landroid/os/Parcel;I)V

    return-void
.end method
