.class public final Lq3/ni;
.super Lc3/a;
.source "SourceFile"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lq3/ni;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final e:Lq3/ri;

.field private final f:Ljava/lang/String;

.field private final g:Ljava/lang/String;

.field private final h:[Lq3/si;

.field private final i:[Lq3/pi;

.field private final j:[Ljava/lang/String;

.field private final k:[Lq3/ji;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lq3/cj;

    invoke-direct {v0}, Lq3/cj;-><init>()V

    sput-object v0, Lq3/ni;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(Lq3/ri;Ljava/lang/String;Ljava/lang/String;[Lq3/si;[Lq3/pi;[Ljava/lang/String;[Lq3/ji;)V
    .locals 0

    invoke-direct {p0}, Lc3/a;-><init>()V

    iput-object p1, p0, Lq3/ni;->e:Lq3/ri;

    iput-object p2, p0, Lq3/ni;->f:Ljava/lang/String;

    iput-object p3, p0, Lq3/ni;->g:Ljava/lang/String;

    iput-object p4, p0, Lq3/ni;->h:[Lq3/si;

    iput-object p5, p0, Lq3/ni;->i:[Lq3/pi;

    iput-object p6, p0, Lq3/ni;->j:[Ljava/lang/String;

    iput-object p7, p0, Lq3/ni;->k:[Lq3/ji;

    return-void
.end method


# virtual methods
.method public final b()Lq3/ri;
    .locals 1

    iget-object v0, p0, Lq3/ni;->e:Lq3/ri;

    return-object v0
.end method

.method public final c()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lq3/ni;->f:Ljava/lang/String;

    return-object v0
.end method

.method public final d()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lq3/ni;->g:Ljava/lang/String;

    return-object v0
.end method

.method public final e()[Lq3/ji;
    .locals 1

    iget-object v0, p0, Lq3/ni;->k:[Lq3/ji;

    return-object v0
.end method

.method public final f()[Lq3/pi;
    .locals 1

    iget-object v0, p0, Lq3/ni;->i:[Lq3/pi;

    return-object v0
.end method

.method public final h()[Lq3/si;
    .locals 1

    iget-object v0, p0, Lq3/ni;->h:[Lq3/si;

    return-object v0
.end method

.method public final j()[Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lq3/ni;->j:[Ljava/lang/String;

    return-object v0
.end method

.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 4

    invoke-static {p1}, Lc3/c;->a(Landroid/os/Parcel;)I

    move-result v0

    iget-object v1, p0, Lq3/ni;->e:Lq3/ri;

    const/4 v2, 0x1

    const/4 v3, 0x0

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    iget-object v1, p0, Lq3/ni;->f:Ljava/lang/String;

    const/4 v2, 0x2

    invoke-static {p1, v2, v1, v3}, Lc3/c;->n(Landroid/os/Parcel;ILjava/lang/String;Z)V

    iget-object v1, p0, Lq3/ni;->g:Ljava/lang/String;

    const/4 v2, 0x3

    invoke-static {p1, v2, v1, v3}, Lc3/c;->n(Landroid/os/Parcel;ILjava/lang/String;Z)V

    iget-object v1, p0, Lq3/ni;->h:[Lq3/si;

    const/4 v2, 0x4

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->q(Landroid/os/Parcel;I[Landroid/os/Parcelable;IZ)V

    iget-object v1, p0, Lq3/ni;->i:[Lq3/pi;

    const/4 v2, 0x5

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->q(Landroid/os/Parcel;I[Landroid/os/Parcelable;IZ)V

    iget-object v1, p0, Lq3/ni;->j:[Ljava/lang/String;

    const/4 v2, 0x6

    invoke-static {p1, v2, v1, v3}, Lc3/c;->o(Landroid/os/Parcel;I[Ljava/lang/String;Z)V

    iget-object v1, p0, Lq3/ni;->k:[Lq3/ji;

    const/4 v2, 0x7

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->q(Landroid/os/Parcel;I[Landroid/os/Parcelable;IZ)V

    invoke-static {p1, v0}, Lc3/c;->b(Landroid/os/Parcel;I)V

    return-void
.end method
