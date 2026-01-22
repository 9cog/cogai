.class public final Lr3/w7;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private a:Ljava/lang/Long;

.field private b:Lr3/x7;

.field private c:Lr3/r7;

.field private d:Ljava/lang/Integer;

.field private e:Ljava/lang/Integer;

.field private f:Ljava/lang/Integer;

.field private g:Ljava/lang/Integer;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static bridge synthetic a(Lr3/w7;)Lr3/r7;
    .locals 0

    iget-object p0, p0, Lr3/w7;->c:Lr3/r7;

    return-object p0
.end method

.method static bridge synthetic i(Lr3/w7;)Lr3/x7;
    .locals 0

    iget-object p0, p0, Lr3/w7;->b:Lr3/x7;

    return-object p0
.end method

.method static bridge synthetic k(Lr3/w7;)Ljava/lang/Integer;
    .locals 0

    iget-object p0, p0, Lr3/w7;->d:Ljava/lang/Integer;

    return-object p0
.end method

.method static bridge synthetic l(Lr3/w7;)Ljava/lang/Integer;
    .locals 0

    iget-object p0, p0, Lr3/w7;->f:Ljava/lang/Integer;

    return-object p0
.end method

.method static bridge synthetic m(Lr3/w7;)Ljava/lang/Integer;
    .locals 0

    iget-object p0, p0, Lr3/w7;->e:Ljava/lang/Integer;

    return-object p0
.end method

.method static bridge synthetic n(Lr3/w7;)Ljava/lang/Integer;
    .locals 0

    iget-object p0, p0, Lr3/w7;->g:Ljava/lang/Integer;

    return-object p0
.end method

.method static bridge synthetic o(Lr3/w7;)Ljava/lang/Long;
    .locals 0

    iget-object p0, p0, Lr3/w7;->a:Ljava/lang/Long;

    return-object p0
.end method


# virtual methods
.method public final b(Ljava/lang/Long;)Lr3/w7;
    .locals 4

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    const-wide v2, 0x7fffffffffffffffL

    and-long/2addr v0, v2

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    iput-object p1, p0, Lr3/w7;->a:Ljava/lang/Long;

    return-object p0
.end method

.method public final c(Ljava/lang/Integer;)Lr3/w7;
    .locals 1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    const v0, 0x7fffffff

    and-int/2addr p1, v0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iput-object p1, p0, Lr3/w7;->d:Ljava/lang/Integer;

    return-object p0
.end method

.method public final d(Lr3/r7;)Lr3/w7;
    .locals 0

    iput-object p1, p0, Lr3/w7;->c:Lr3/r7;

    return-object p0
.end method

.method public final e(Ljava/lang/Integer;)Lr3/w7;
    .locals 1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    const v0, 0x7fffffff

    and-int/2addr p1, v0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iput-object p1, p0, Lr3/w7;->f:Ljava/lang/Integer;

    return-object p0
.end method

.method public final f(Lr3/x7;)Lr3/w7;
    .locals 0

    iput-object p1, p0, Lr3/w7;->b:Lr3/x7;

    return-object p0
.end method

.method public final g(Ljava/lang/Integer;)Lr3/w7;
    .locals 1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    const v0, 0x7fffffff

    and-int/2addr p1, v0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iput-object p1, p0, Lr3/w7;->e:Ljava/lang/Integer;

    return-object p0
.end method

.method public final h(Ljava/lang/Integer;)Lr3/w7;
    .locals 1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    const v0, 0x7fffffff

    and-int/2addr p1, v0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iput-object p1, p0, Lr3/w7;->g:Ljava/lang/Integer;

    return-object p0
.end method

.method public final j()Lr3/z7;
    .locals 2

    new-instance v0, Lr3/z7;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lr3/z7;-><init>(Lr3/w7;Lr3/y7;)V

    return-object v0
.end method
