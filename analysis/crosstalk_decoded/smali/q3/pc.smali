.class public final Lq3/pc;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private a:Ljava/lang/Long;

.field private b:Lq3/dd;

.field private c:Ljava/lang/Boolean;

.field private d:Ljava/lang/Boolean;

.field private e:Ljava/lang/Boolean;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static bridge synthetic g(Lq3/pc;)Lq3/dd;
    .locals 0

    iget-object p0, p0, Lq3/pc;->b:Lq3/dd;

    return-object p0
.end method

.method static bridge synthetic h(Lq3/pc;)Ljava/lang/Boolean;
    .locals 0

    iget-object p0, p0, Lq3/pc;->d:Ljava/lang/Boolean;

    return-object p0
.end method

.method static bridge synthetic i(Lq3/pc;)Ljava/lang/Boolean;
    .locals 0

    iget-object p0, p0, Lq3/pc;->e:Ljava/lang/Boolean;

    return-object p0
.end method

.method static bridge synthetic j(Lq3/pc;)Ljava/lang/Boolean;
    .locals 0

    iget-object p0, p0, Lq3/pc;->c:Ljava/lang/Boolean;

    return-object p0
.end method

.method static bridge synthetic k(Lq3/pc;)Ljava/lang/Long;
    .locals 0

    iget-object p0, p0, Lq3/pc;->a:Ljava/lang/Long;

    return-object p0
.end method


# virtual methods
.method public final a(Ljava/lang/Boolean;)Lq3/pc;
    .locals 0

    iput-object p1, p0, Lq3/pc;->d:Ljava/lang/Boolean;

    return-object p0
.end method

.method public final b(Ljava/lang/Boolean;)Lq3/pc;
    .locals 0

    iput-object p1, p0, Lq3/pc;->e:Ljava/lang/Boolean;

    return-object p0
.end method

.method public final c(Ljava/lang/Long;)Lq3/pc;
    .locals 4

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    const-wide v2, 0x7fffffffffffffffL

    and-long/2addr v0, v2

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    iput-object p1, p0, Lq3/pc;->a:Ljava/lang/Long;

    return-object p0
.end method

.method public final d(Lq3/dd;)Lq3/pc;
    .locals 0

    iput-object p1, p0, Lq3/pc;->b:Lq3/dd;

    return-object p0
.end method

.method public final e(Ljava/lang/Boolean;)Lq3/pc;
    .locals 0

    iput-object p1, p0, Lq3/pc;->c:Ljava/lang/Boolean;

    return-object p0
.end method

.method public final f()Lq3/rc;
    .locals 2

    new-instance v0, Lq3/rc;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lq3/rc;-><init>(Lq3/pc;Lq3/qc;)V

    return-object v0
.end method
