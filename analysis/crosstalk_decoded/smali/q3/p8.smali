.class public final Lq3/p8;
.super Lc3/a;
.source "SourceFile"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lq3/p8;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public e:Lq3/tc;

.field public f:Ljava/lang/String;

.field public g:Ljava/lang/String;

.field public h:[Lq3/ud;

.field public i:[Lq3/ra;

.field public j:[Ljava/lang/String;

.field public k:[Lq3/m5;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lq3/tj;

    invoke-direct {v0}, Lq3/tj;-><init>()V

    sput-object v0, Lq3/p8;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lc3/a;-><init>()V

    return-void
.end method

.method public constructor <init>(Lq3/tc;Ljava/lang/String;Ljava/lang/String;[Lq3/ud;[Lq3/ra;[Ljava/lang/String;[Lq3/m5;)V
    .locals 0

    invoke-direct {p0}, Lc3/a;-><init>()V

    iput-object p1, p0, Lq3/p8;->e:Lq3/tc;

    iput-object p2, p0, Lq3/p8;->f:Ljava/lang/String;

    iput-object p3, p0, Lq3/p8;->g:Ljava/lang/String;

    iput-object p4, p0, Lq3/p8;->h:[Lq3/ud;

    iput-object p5, p0, Lq3/p8;->i:[Lq3/ra;

    iput-object p6, p0, Lq3/p8;->j:[Ljava/lang/String;

    iput-object p7, p0, Lq3/p8;->k:[Lq3/m5;

    return-void
.end method


# virtual methods
.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 4

    invoke-static {p1}, Lc3/c;->a(Landroid/os/Parcel;)I

    move-result v0

    iget-object v1, p0, Lq3/p8;->e:Lq3/tc;

    const/4 v2, 0x2

    const/4 v3, 0x0

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    iget-object v1, p0, Lq3/p8;->f:Ljava/lang/String;

    const/4 v2, 0x3

    invoke-static {p1, v2, v1, v3}, Lc3/c;->n(Landroid/os/Parcel;ILjava/lang/String;Z)V

    iget-object v1, p0, Lq3/p8;->g:Ljava/lang/String;

    const/4 v2, 0x4

    invoke-static {p1, v2, v1, v3}, Lc3/c;->n(Landroid/os/Parcel;ILjava/lang/String;Z)V

    iget-object v1, p0, Lq3/p8;->h:[Lq3/ud;

    const/4 v2, 0x5

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->q(Landroid/os/Parcel;I[Landroid/os/Parcelable;IZ)V

    iget-object v1, p0, Lq3/p8;->i:[Lq3/ra;

    const/4 v2, 0x6

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->q(Landroid/os/Parcel;I[Landroid/os/Parcelable;IZ)V

    iget-object v1, p0, Lq3/p8;->j:[Ljava/lang/String;

    const/4 v2, 0x7

    invoke-static {p1, v2, v1, v3}, Lc3/c;->o(Landroid/os/Parcel;I[Ljava/lang/String;Z)V

    iget-object v1, p0, Lq3/p8;->k:[Lq3/m5;

    const/16 v2, 0x8

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->q(Landroid/os/Parcel;I[Landroid/os/Parcelable;IZ)V

    invoke-static {p1, v0}, Lc3/c;->b(Landroid/os/Parcel;I)V

    return-void
.end method
