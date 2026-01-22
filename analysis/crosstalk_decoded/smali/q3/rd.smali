.class public final Lq3/rd;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private a:Lq3/rc;

.field private b:Lq3/bh;

.field private c:Lq3/k1;

.field private d:Lq3/k1;

.field private e:Lq3/lc;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static bridge synthetic a(Lq3/rd;)Lq3/k1;
    .locals 0

    iget-object p0, p0, Lq3/rd;->c:Lq3/k1;

    return-object p0
.end method

.method static bridge synthetic b(Lq3/rd;)Lq3/k1;
    .locals 0

    iget-object p0, p0, Lq3/rd;->d:Lq3/k1;

    return-object p0
.end method

.method static bridge synthetic c(Lq3/rd;)Lq3/lc;
    .locals 0

    iget-object p0, p0, Lq3/rd;->e:Lq3/lc;

    return-object p0
.end method

.method static bridge synthetic d(Lq3/rd;)Lq3/rc;
    .locals 0

    iget-object p0, p0, Lq3/rd;->a:Lq3/rc;

    return-object p0
.end method

.method static bridge synthetic k(Lq3/rd;)Lq3/bh;
    .locals 0

    iget-object p0, p0, Lq3/rd;->b:Lq3/bh;

    return-object p0
.end method


# virtual methods
.method public final e(Lq3/k1;)Lq3/rd;
    .locals 0

    iput-object p1, p0, Lq3/rd;->c:Lq3/k1;

    return-object p0
.end method

.method public final f(Lq3/k1;)Lq3/rd;
    .locals 0

    iput-object p1, p0, Lq3/rd;->d:Lq3/k1;

    return-object p0
.end method

.method public final g(Lq3/lc;)Lq3/rd;
    .locals 0

    iput-object p1, p0, Lq3/rd;->e:Lq3/lc;

    return-object p0
.end method

.method public final h(Lq3/rc;)Lq3/rd;
    .locals 0

    iput-object p1, p0, Lq3/rd;->a:Lq3/rc;

    return-object p0
.end method

.method public final i(Lq3/bh;)Lq3/rd;
    .locals 0

    iput-object p1, p0, Lq3/rd;->b:Lq3/bh;

    return-object p0
.end method

.method public final j()Lq3/td;
    .locals 2

    new-instance v0, Lq3/td;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lq3/td;-><init>(Lq3/rd;Lq3/sd;)V

    return-object v0
.end method
