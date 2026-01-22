.class public final Lq3/cc;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private a:Ljava/lang/Long;

.field private b:Ljava/lang/Long;

.field private c:Ljava/lang/Long;

.field private d:Ljava/lang/Long;

.field private e:Ljava/lang/Long;

.field private f:Ljava/lang/Long;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static bridge synthetic h(Lq3/cc;)Ljava/lang/Long;
    .locals 0

    iget-object p0, p0, Lq3/cc;->c:Ljava/lang/Long;

    return-object p0
.end method

.method static bridge synthetic i(Lq3/cc;)Ljava/lang/Long;
    .locals 0

    iget-object p0, p0, Lq3/cc;->d:Ljava/lang/Long;

    return-object p0
.end method

.method static bridge synthetic j(Lq3/cc;)Ljava/lang/Long;
    .locals 0

    iget-object p0, p0, Lq3/cc;->a:Ljava/lang/Long;

    return-object p0
.end method

.method static bridge synthetic k(Lq3/cc;)Ljava/lang/Long;
    .locals 0

    iget-object p0, p0, Lq3/cc;->e:Ljava/lang/Long;

    return-object p0
.end method

.method static bridge synthetic l(Lq3/cc;)Ljava/lang/Long;
    .locals 0

    iget-object p0, p0, Lq3/cc;->b:Ljava/lang/Long;

    return-object p0
.end method

.method static bridge synthetic m(Lq3/cc;)Ljava/lang/Long;
    .locals 0

    iget-object p0, p0, Lq3/cc;->f:Ljava/lang/Long;

    return-object p0
.end method


# virtual methods
.method public final a(Ljava/lang/Long;)Lq3/cc;
    .locals 4

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    const-wide v2, 0x7fffffffffffffffL

    and-long/2addr v0, v2

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    iput-object p1, p0, Lq3/cc;->c:Ljava/lang/Long;

    return-object p0
.end method

.method public final b(Ljava/lang/Long;)Lq3/cc;
    .locals 4

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    const-wide v2, 0x7fffffffffffffffL

    and-long/2addr v0, v2

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    iput-object p1, p0, Lq3/cc;->d:Ljava/lang/Long;

    return-object p0
.end method

.method public final c(Ljava/lang/Long;)Lq3/cc;
    .locals 4

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    const-wide v2, 0x7fffffffffffffffL

    and-long/2addr v0, v2

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    iput-object p1, p0, Lq3/cc;->a:Ljava/lang/Long;

    return-object p0
.end method

.method public final d(Ljava/lang/Long;)Lq3/cc;
    .locals 4

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    const-wide v2, 0x7fffffffffffffffL

    and-long/2addr v0, v2

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    iput-object p1, p0, Lq3/cc;->e:Ljava/lang/Long;

    return-object p0
.end method

.method public final e(Ljava/lang/Long;)Lq3/cc;
    .locals 4

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    const-wide v2, 0x7fffffffffffffffL

    and-long/2addr v0, v2

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    iput-object p1, p0, Lq3/cc;->b:Ljava/lang/Long;

    return-object p0
.end method

.method public final f(Ljava/lang/Long;)Lq3/cc;
    .locals 4

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    const-wide v2, 0x7fffffffffffffffL

    and-long/2addr v0, v2

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    iput-object p1, p0, Lq3/cc;->f:Ljava/lang/Long;

    return-object p0
.end method

.method public final g()Lq3/ec;
    .locals 2

    new-instance v0, Lq3/ec;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lq3/ec;-><init>(Lq3/cc;Lq3/dc;)V

    return-object v0
.end method
