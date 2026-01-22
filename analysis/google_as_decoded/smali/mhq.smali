.class public Lmhq;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:I

.field public final b:I

.field public c:[Ljava/lang/String;

.field public d:Lmho;

.field public e:Ljava/lang/String;

.field public f:I

.field public g:[F

.field public h:Ljava/lang/String;

.field public i:[I

.field public j:Landroid/os/Bundle;


# direct methods
.method public constructor <init>(I)V
    .locals 1

    const/4 v0, 0x3

    .line 2
    invoke-direct {p0, v0, p1}, Lmhq;-><init>(II)V

    return-void
.end method

.method public constructor <init>(II)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    new-array v1, v0, [Ljava/lang/String;

    iput-object v1, p0, Lmhq;->c:[Ljava/lang/String;

    new-array v1, v0, [F

    iput-object v1, p0, Lmhq;->g:[F

    new-array v0, v0, [I

    iput-object v0, p0, Lmhq;->i:[I

    iput p1, p0, Lmhq;->a:I

    iput p2, p0, Lmhq;->b:I

    return-void
.end method

.method public constructor <init>(I[B)V
    .locals 0

    const/4 p2, 0x4

    .line 3
    invoke-direct {p0, p2, p1}, Lmhq;-><init>(II)V

    return-void
.end method

.method public constructor <init>(I[C)V
    .locals 0

    const/4 p2, 0x2

    .line 4
    invoke-direct {p0, p2, p1}, Lmhq;-><init>(II)V

    return-void
.end method
