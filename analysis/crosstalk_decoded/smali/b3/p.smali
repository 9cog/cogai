.class public Lb3/p;
.super Lc3/a;
.source "SourceFile"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lb3/p;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final e:I

.field private final f:I

.field private final g:I

.field private final h:J

.field private final i:J

.field private final j:Ljava/lang/String;

.field private final k:Ljava/lang/String;

.field private final l:I

.field private final m:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lb3/k0;

    invoke-direct {v0}, Lb3/k0;-><init>()V

    sput-object v0, Lb3/p;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(IIIJJLjava/lang/String;Ljava/lang/String;I)V
    .locals 12
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    const/4 v11, -0x1

    move-object v0, p0

    move v1, p1

    move v2, p2

    move v3, p3

    move-wide/from16 v4, p4

    move-wide/from16 v6, p6

    move-object/from16 v8, p8

    move-object/from16 v9, p9

    move/from16 v10, p10

    invoke-direct/range {v0 .. v11}, Lb3/p;-><init>(IIIJJLjava/lang/String;Ljava/lang/String;II)V

    return-void
.end method

.method public constructor <init>(IIIJJLjava/lang/String;Ljava/lang/String;II)V
    .locals 0

    invoke-direct {p0}, Lc3/a;-><init>()V

    iput p1, p0, Lb3/p;->e:I

    iput p2, p0, Lb3/p;->f:I

    iput p3, p0, Lb3/p;->g:I

    iput-wide p4, p0, Lb3/p;->h:J

    iput-wide p6, p0, Lb3/p;->i:J

    iput-object p8, p0, Lb3/p;->j:Ljava/lang/String;

    iput-object p9, p0, Lb3/p;->k:Ljava/lang/String;

    iput p10, p0, Lb3/p;->l:I

    iput p11, p0, Lb3/p;->m:I

    return-void
.end method


# virtual methods
.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 3

    iget p2, p0, Lb3/p;->e:I

    invoke-static {p1}, Lc3/c;->a(Landroid/os/Parcel;)I

    move-result v0

    const/4 v1, 0x1

    invoke-static {p1, v1, p2}, Lc3/c;->i(Landroid/os/Parcel;II)V

    iget p2, p0, Lb3/p;->f:I

    const/4 v1, 0x2

    invoke-static {p1, v1, p2}, Lc3/c;->i(Landroid/os/Parcel;II)V

    iget p2, p0, Lb3/p;->g:I

    const/4 v1, 0x3

    invoke-static {p1, v1, p2}, Lc3/c;->i(Landroid/os/Parcel;II)V

    iget-wide v1, p0, Lb3/p;->h:J

    const/4 p2, 0x4

    invoke-static {p1, p2, v1, v2}, Lc3/c;->k(Landroid/os/Parcel;IJ)V

    iget-wide v1, p0, Lb3/p;->i:J

    const/4 p2, 0x5

    invoke-static {p1, p2, v1, v2}, Lc3/c;->k(Landroid/os/Parcel;IJ)V

    iget-object p2, p0, Lb3/p;->j:Ljava/lang/String;

    const/4 v1, 0x6

    const/4 v2, 0x0

    invoke-static {p1, v1, p2, v2}, Lc3/c;->n(Landroid/os/Parcel;ILjava/lang/String;Z)V

    iget-object p2, p0, Lb3/p;->k:Ljava/lang/String;

    const/4 v1, 0x7

    invoke-static {p1, v1, p2, v2}, Lc3/c;->n(Landroid/os/Parcel;ILjava/lang/String;Z)V

    iget p2, p0, Lb3/p;->l:I

    const/16 v1, 0x8

    invoke-static {p1, v1, p2}, Lc3/c;->i(Landroid/os/Parcel;II)V

    iget p2, p0, Lb3/p;->m:I

    const/16 v1, 0x9

    invoke-static {p1, v1, p2}, Lc3/c;->i(Landroid/os/Parcel;II)V

    invoke-static {p1, v0}, Lc3/c;->b(Landroid/os/Parcel;I)V

    return-void
.end method
