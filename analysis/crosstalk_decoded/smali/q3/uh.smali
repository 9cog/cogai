.class public final Lq3/uh;
.super Lc3/a;
.source "SourceFile"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lq3/uh;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public e:I

.field public f:Ljava/lang/String;

.field public g:Ljava/lang/String;

.field public h:I

.field public i:[Landroid/graphics/Point;

.field public j:Lq3/ra;

.field public k:Lq3/ud;

.field public l:Lq3/ve;

.field public m:Lq3/tg;

.field public n:Lq3/wf;

.field public o:Lq3/sb;

.field public p:Lq3/o7;

.field public q:Lq3/p8;

.field public r:Lq3/q9;

.field public s:[B

.field public t:Z

.field public u:D


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lq3/mi;

    invoke-direct {v0}, Lq3/mi;-><init>()V

    sput-object v0, Lq3/uh;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lc3/a;-><init>()V

    return-void
.end method

.method public constructor <init>(ILjava/lang/String;Ljava/lang/String;I[Landroid/graphics/Point;Lq3/ra;Lq3/ud;Lq3/ve;Lq3/tg;Lq3/wf;Lq3/sb;Lq3/o7;Lq3/p8;Lq3/q9;[BZD)V
    .locals 3

    move-object v0, p0

    invoke-direct {p0}, Lc3/a;-><init>()V

    move v1, p1

    iput v1, v0, Lq3/uh;->e:I

    move-object v1, p2

    iput-object v1, v0, Lq3/uh;->f:Ljava/lang/String;

    move-object/from16 v1, p15

    iput-object v1, v0, Lq3/uh;->s:[B

    move-object v1, p3

    iput-object v1, v0, Lq3/uh;->g:Ljava/lang/String;

    move v1, p4

    iput v1, v0, Lq3/uh;->h:I

    move-object v1, p5

    iput-object v1, v0, Lq3/uh;->i:[Landroid/graphics/Point;

    move/from16 v1, p16

    iput-boolean v1, v0, Lq3/uh;->t:Z

    move-wide/from16 v1, p17

    iput-wide v1, v0, Lq3/uh;->u:D

    move-object v1, p6

    iput-object v1, v0, Lq3/uh;->j:Lq3/ra;

    move-object v1, p7

    iput-object v1, v0, Lq3/uh;->k:Lq3/ud;

    move-object v1, p8

    iput-object v1, v0, Lq3/uh;->l:Lq3/ve;

    move-object v1, p9

    iput-object v1, v0, Lq3/uh;->m:Lq3/tg;

    move-object v1, p10

    iput-object v1, v0, Lq3/uh;->n:Lq3/wf;

    move-object v1, p11

    iput-object v1, v0, Lq3/uh;->o:Lq3/sb;

    move-object v1, p12

    iput-object v1, v0, Lq3/uh;->p:Lq3/o7;

    move-object/from16 v1, p13

    iput-object v1, v0, Lq3/uh;->q:Lq3/p8;

    move-object/from16 v1, p14

    iput-object v1, v0, Lq3/uh;->r:Lq3/q9;

    return-void
.end method


# virtual methods
.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 4

    invoke-static {p1}, Lc3/c;->a(Landroid/os/Parcel;)I

    move-result v0

    iget v1, p0, Lq3/uh;->e:I

    const/4 v2, 0x2

    invoke-static {p1, v2, v1}, Lc3/c;->i(Landroid/os/Parcel;II)V

    iget-object v1, p0, Lq3/uh;->f:Ljava/lang/String;

    const/4 v2, 0x3

    const/4 v3, 0x0

    invoke-static {p1, v2, v1, v3}, Lc3/c;->n(Landroid/os/Parcel;ILjava/lang/String;Z)V

    iget-object v1, p0, Lq3/uh;->g:Ljava/lang/String;

    const/4 v2, 0x4

    invoke-static {p1, v2, v1, v3}, Lc3/c;->n(Landroid/os/Parcel;ILjava/lang/String;Z)V

    iget v1, p0, Lq3/uh;->h:I

    const/4 v2, 0x5

    invoke-static {p1, v2, v1}, Lc3/c;->i(Landroid/os/Parcel;II)V

    iget-object v1, p0, Lq3/uh;->i:[Landroid/graphics/Point;

    const/4 v2, 0x6

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->q(Landroid/os/Parcel;I[Landroid/os/Parcelable;IZ)V

    iget-object v1, p0, Lq3/uh;->j:Lq3/ra;

    const/4 v2, 0x7

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    iget-object v1, p0, Lq3/uh;->k:Lq3/ud;

    const/16 v2, 0x8

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    iget-object v1, p0, Lq3/uh;->l:Lq3/ve;

    const/16 v2, 0x9

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    iget-object v1, p0, Lq3/uh;->m:Lq3/tg;

    const/16 v2, 0xa

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    iget-object v1, p0, Lq3/uh;->n:Lq3/wf;

    const/16 v2, 0xb

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    iget-object v1, p0, Lq3/uh;->o:Lq3/sb;

    const/16 v2, 0xc

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    iget-object v1, p0, Lq3/uh;->p:Lq3/o7;

    const/16 v2, 0xd

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    iget-object v1, p0, Lq3/uh;->q:Lq3/p8;

    const/16 v2, 0xe

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    iget-object v1, p0, Lq3/uh;->r:Lq3/q9;

    const/16 v2, 0xf

    invoke-static {p1, v2, v1, p2, v3}, Lc3/c;->m(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    iget-object p2, p0, Lq3/uh;->s:[B

    const/16 v1, 0x10

    invoke-static {p1, v1, p2, v3}, Lc3/c;->e(Landroid/os/Parcel;I[BZ)V

    iget-boolean p2, p0, Lq3/uh;->t:Z

    const/16 v1, 0x11

    invoke-static {p1, v1, p2}, Lc3/c;->c(Landroid/os/Parcel;IZ)V

    iget-wide v1, p0, Lq3/uh;->u:D

    const/16 p2, 0x12

    invoke-static {p1, p2, v1, v2}, Lc3/c;->f(Landroid/os/Parcel;ID)V

    invoke-static {p1, v0}, Lc3/c;->b(Landroid/os/Parcel;I)V

    return-void
.end method
