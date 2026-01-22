.class public final Lq3/cg;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private a:Ljava/lang/String;

.field private b:Ljava/lang/String;

.field private c:Ljava/lang/String;

.field private d:Ljava/lang/String;

.field private e:Lq3/k1;

.field private f:Ljava/lang/String;

.field private g:Ljava/lang/Boolean;

.field private h:Ljava/lang/Boolean;

.field private i:Ljava/lang/Boolean;

.field private j:Ljava/lang/Integer;

.field private k:Ljava/lang/Integer;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static bridge synthetic a(Lq3/cg;)Lq3/k1;
    .locals 0

    iget-object p0, p0, Lq3/cg;->e:Lq3/k1;

    return-object p0
.end method

.method static bridge synthetic n(Lq3/cg;)Ljava/lang/Boolean;
    .locals 0

    iget-object p0, p0, Lq3/cg;->g:Ljava/lang/Boolean;

    return-object p0
.end method

.method static bridge synthetic o(Lq3/cg;)Ljava/lang/Boolean;
    .locals 0

    iget-object p0, p0, Lq3/cg;->i:Ljava/lang/Boolean;

    return-object p0
.end method

.method static bridge synthetic p(Lq3/cg;)Ljava/lang/Boolean;
    .locals 0

    iget-object p0, p0, Lq3/cg;->h:Ljava/lang/Boolean;

    return-object p0
.end method

.method static bridge synthetic q(Lq3/cg;)Ljava/lang/Integer;
    .locals 0

    iget-object p0, p0, Lq3/cg;->j:Ljava/lang/Integer;

    return-object p0
.end method

.method static bridge synthetic r(Lq3/cg;)Ljava/lang/Integer;
    .locals 0

    iget-object p0, p0, Lq3/cg;->k:Ljava/lang/Integer;

    return-object p0
.end method

.method static bridge synthetic s(Lq3/cg;)Ljava/lang/String;
    .locals 0

    iget-object p0, p0, Lq3/cg;->a:Ljava/lang/String;

    return-object p0
.end method

.method static bridge synthetic t(Lq3/cg;)Ljava/lang/String;
    .locals 0

    iget-object p0, p0, Lq3/cg;->b:Ljava/lang/String;

    return-object p0
.end method

.method static bridge synthetic u(Lq3/cg;)Ljava/lang/String;
    .locals 0

    iget-object p0, p0, Lq3/cg;->f:Ljava/lang/String;

    return-object p0
.end method

.method static bridge synthetic v(Lq3/cg;)Ljava/lang/String;
    .locals 0

    iget-object p0, p0, Lq3/cg;->c:Ljava/lang/String;

    return-object p0
.end method

.method static bridge synthetic w(Lq3/cg;)Ljava/lang/String;
    .locals 0

    iget-object p0, p0, Lq3/cg;->d:Ljava/lang/String;

    return-object p0
.end method


# virtual methods
.method public final b(Ljava/lang/String;)Lq3/cg;
    .locals 0

    iput-object p1, p0, Lq3/cg;->a:Ljava/lang/String;

    return-object p0
.end method

.method public final c(Ljava/lang/String;)Lq3/cg;
    .locals 0

    iput-object p1, p0, Lq3/cg;->b:Ljava/lang/String;

    return-object p0
.end method

.method public final d(Ljava/lang/Integer;)Lq3/cg;
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    const/16 p1, 0xa

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iput-object p1, p0, Lq3/cg;->j:Ljava/lang/Integer;

    return-object p0
.end method

.method public final e(Ljava/lang/Boolean;)Lq3/cg;
    .locals 0

    iput-object p1, p0, Lq3/cg;->g:Ljava/lang/Boolean;

    return-object p0
.end method

.method public final f(Ljava/lang/Boolean;)Lq3/cg;
    .locals 0

    iput-object p1, p0, Lq3/cg;->i:Ljava/lang/Boolean;

    return-object p0
.end method

.method public final g(Ljava/lang/Boolean;)Lq3/cg;
    .locals 0

    iput-object p1, p0, Lq3/cg;->h:Ljava/lang/Boolean;

    return-object p0
.end method

.method public final h(Lq3/k1;)Lq3/cg;
    .locals 0

    iput-object p1, p0, Lq3/cg;->e:Lq3/k1;

    return-object p0
.end method

.method public final i(Ljava/lang/String;)Lq3/cg;
    .locals 0

    iput-object p1, p0, Lq3/cg;->f:Ljava/lang/String;

    return-object p0
.end method

.method public final j(Ljava/lang/String;)Lq3/cg;
    .locals 0

    iput-object p1, p0, Lq3/cg;->c:Ljava/lang/String;

    return-object p0
.end method

.method public final k(Ljava/lang/Integer;)Lq3/cg;
    .locals 0

    iput-object p1, p0, Lq3/cg;->k:Ljava/lang/Integer;

    return-object p0
.end method

.method public final l(Ljava/lang/String;)Lq3/cg;
    .locals 0

    iput-object p1, p0, Lq3/cg;->d:Ljava/lang/String;

    return-object p0
.end method

.method public final m()Lq3/eg;
    .locals 2

    new-instance v0, Lq3/eg;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lq3/eg;-><init>(Lq3/cg;Lq3/dg;)V

    return-object v0
.end method
