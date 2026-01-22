.class public final Lq3/wi;
.super Lc3/a;
.source "SourceFile"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lq3/wi;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final e:I

.field private final f:Ljava/lang/String;

.field private final g:Ljava/lang/String;

.field private final h:[B

.field private final i:[Landroid/graphics/Point;

.field private final j:I

.field private final k:Lq3/pi;

.field private final l:Lq3/si;

.field private final m:Lq3/ti;

.field private final n:Lq3/vi;

.field private final o:Lq3/ui;

.field private final p:Lq3/qi;

.field private final q:Lq3/li;

.field private final r:Lq3/ni;

.field private final s:Lq3/oi;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lq3/xi;

    invoke-direct {v0}, Lq3/xi;-><init>()V

    sput-object v0, Lq3/wi;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(ILjava/lang/String;Ljava/lang/String;[B[Landroid/graphics/Point;ILq3/pi;Lq3/si;Lq3/ti;Lq3/vi;Lq3/ui;Lq3/qi;Lq3/li;Lq3/ni;Lq3/oi;)V
    .locals 0

    invoke-direct {p0}, Lc3/a;-><init>()V

    iput p1, p0, Lq3/wi;->e:I

    iput-object p2, p0, Lq3/wi;->f:Ljava/lang/String;

    iput-object p3, p0, Lq3/wi;->g:Ljava/lang/String;

    iput-object p4, p0, Lq3/wi;->h:[B

    iput-object p5, p0, Lq3/wi;->i:[Landroid/graphics/Point;

    iput p6, p0, Lq3/wi;->j:I

    iput-object p7, p0, Lq3/wi;->k:Lq3/pi;

    iput-object p8, p0, Lq3/wi;->l:Lq3/si;

    iput-object p9, p0, Lq3/wi;->m:Lq3/ti;

    iput-object p10, p0, Lq3/wi;->n:Lq3/vi;

    iput-object p11, p0, Lq3/wi;->o:Lq3/ui;

    iput-object p12, p0, Lq3/wi;->p:Lq3/qi;

    iput-object p13, p0, Lq3/wi;->q:Lq3/li;

    iput-object p14, p0, Lq3/wi;->r:Lq3/ni;

    iput-object p15, p0, Lq3/wi;->s:Lq3/oi;

    return-void
.end method


# virtual methods
.method public final b()I
    .locals 1

    iget v0, p0, Lq3/wi;->e:I

    return v0
.end method

.method public final c()I
    .locals 1

    iget v0, p0, Lq3/wi;->j:I

    return v0
.end method

.method public final d()Lq3/li;
    .locals 1

    iget-object v0, p0, Lq3/wi;->q:Lq3/li;

    return-object v0
.end method

.method public final e()Lq3/ni;
    .locals 1

    iget-object v0, p0, Lq3/wi;->r:Lq3/ni;

    return-object v0
.end method

.method public final f()Lq3/oi;
    .locals 1

    iget-object v0, p0, Lq3/wi;->s:Lq3/oi;

    return-object v0
.end method

.method public final h()Lq3/pi;
    .locals 1

    iget-object v0, p0, Lq3/wi;->k:Lq3/pi;

    return-object v0
.end method

.method public final j()Lq3/qi;
    .locals 1

    iget-object v0, p0, Lq3/wi;->p:Lq3/qi;

    return-object v0
.end method

.method public final l()Lq3/si;
    .locals 1

    iget-object v0, p0, Lq3/wi;->l:Lq3/si;

    return-object v0
.end method

.method public final s()Lq3/ti;
    .locals 1

    iget-object v0, p0, Lq3/wi;->m:Lq3/ti;

    return-object v0
.end method

.method public final t()Lq3/ui;
    .locals 1

    iget-object v0, p0, Lq3/wi;->o:Lq3/ui;

    return-object v0
.end method

.method public final v()Lq3/vi;
    .locals 1

    iget-object v0, p0, Lq3/wi;->n:Lq3/vi;

    return-object v0
.end method

.method public final w()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lq3/wi;->f:Ljava/lang/String;

    return-object v0
.end method

.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 4

    invoke-static {p1}, Lc3/c;->a(Landroid/os/Parcel;)I

    move-result v0

    iget v1, p0, Lq3/wi;->e:I

    const/4 v2, 0x1

    invoke-static {p1, v2, v1}, Lc3/c;->i(Landroid/os/Parcel;II)V

    iget-object v1, p0, Lq3/wi;->f:Ljava/lang/String;

    const/4 v2, 0x2

    const/4 v3, 0x0

    invoke-static {p1, v2, v1, v3}, Lc3/c;->n(Landroid/os/Parcel;ILjava/lang/String;Z)V

    iget-object v1, p0, Lq3/wi;->g:Ljava/lang/String;

    const/4 v2, 0x3

    invoke-static {p1, v2, v1, v3}, Lc3/c;->n(Landroid/os/Parcel;ILjava/lang/String;Z)V

    iget-object v1, p0, Lq3/wi;->h:[B

    const/4 v2, 0x4

    invoke-static {p1, v2, v1, v3}, Lc3/c;->e(Landroid/os/Parcel;I[BZ)V

    iget-object v1, p0, Lq3/wi;->i:[Landroid/graphics/Point;

    const/4 v2, 0x5

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->q(Landroid/os/Parcel;I[Landroid/os/Parcelable;IZ)V

    iget v1, p0, Lq3/wi;->j:I

    const/4 v2, 0x6

    invoke-static {p1, v2, v1}, Lc3/c;->i(Landroid/os/Parcel;II)V

    iget-object v1, p0, Lq3/wi;->k:Lq3/pi;

    const/4 v2, 0x7

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    iget-object v1, p0, Lq3/wi;->l:Lq3/si;

    const/16 v2, 0x8

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    iget-object v1, p0, Lq3/wi;->m:Lq3/ti;

    const/16 v2, 0x9

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    iget-object v1, p0, Lq3/wi;->n:Lq3/vi;

    const/16 v2, 0xa

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    iget-object v1, p0, Lq3/wi;->o:Lq3/ui;

    const/16 v2, 0xb

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    iget-object v1, p0, Lq3/wi;->p:Lq3/qi;

    const/16 v2, 0xc

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    iget-object v1, p0, Lq3/wi;->q:Lq3/li;

    const/16 v2, 0xd

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    iget-object v1, p0, Lq3/wi;->r:Lq3/ni;

    const/16 v2, 0xe

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    iget-object v1, p0, Lq3/wi;->s:Lq3/oi;

    const/16 v2, 0xf

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    invoke-static {p1, v0}, Lc3/c;->b(Landroid/os/Parcel;I)V

    return-void
.end method

.method public final x()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lq3/wi;->g:Ljava/lang/String;

    return-object v0
.end method

.method public final y()[B
    .locals 1

    iget-object v0, p0, Lq3/wi;->h:[B

    return-object v0
.end method

.method public final z()[Landroid/graphics/Point;
    .locals 1

    iget-object v0, p0, Lq3/wi;->i:[Landroid/graphics/Point;

    return-object v0
.end method
