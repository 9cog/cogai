.class public final Lq3/ai;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lq3/hh;


# instance fields
.field private a:Lj5/b;

.field private final b:Lj5/b;

.field private final c:Lq3/jh;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lq3/jh;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lq3/ai;->c:Lq3/jh;

    sget-object p2, Lcom/google/android/datatransport/cct/a;->g:Lcom/google/android/datatransport/cct/a;

    invoke-static {p1}, Lk2/t;->f(Landroid/content/Context;)V

    invoke-static {}, Lk2/t;->c()Lk2/t;

    move-result-object p1

    invoke-virtual {p1, p2}, Lk2/t;->g(Lk2/f;)Li2/g;

    move-result-object p1

    invoke-virtual {p2}, Lcom/google/android/datatransport/cct/a;->a()Ljava/util/Set;

    move-result-object p2

    const-string v0, "json"

    invoke-static {v0}, Li2/b;->b(Ljava/lang/String;)Li2/b;

    move-result-object v0

    invoke-interface {p2, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_0

    new-instance p2, Lc5/u;

    new-instance v0, Lq3/xh;

    invoke-direct {v0, p1}, Lq3/xh;-><init>(Li2/g;)V

    invoke-direct {p2, v0}, Lc5/u;-><init>(Lj5/b;)V

    iput-object p2, p0, Lq3/ai;->a:Lj5/b;

    :cond_0
    new-instance p2, Lc5/u;

    new-instance v0, Lq3/yh;

    invoke-direct {v0, p1}, Lq3/yh;-><init>(Li2/g;)V

    invoke-direct {p2, v0}, Lc5/u;-><init>(Lj5/b;)V

    iput-object p2, p0, Lq3/ai;->b:Lj5/b;

    return-void
.end method

.method static b(Lq3/jh;Lq3/gh;)Li2/c;
    .locals 2

    invoke-virtual {p0}, Lq3/jh;->a()I

    move-result p0

    invoke-interface {p1}, Lq3/gh;->zza()I

    move-result v0

    const/4 v1, 0x0

    invoke-interface {p1, p0, v1}, Lq3/gh;->d(IZ)[B

    move-result-object p0

    if-eqz v0, :cond_0

    invoke-static {p0}, Li2/c;->d(Ljava/lang/Object;)Li2/c;

    move-result-object p0

    return-object p0

    :cond_0
    invoke-static {p0}, Li2/c;->e(Ljava/lang/Object;)Li2/c;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final a(Lq3/gh;)V
    .locals 2

    iget-object v0, p0, Lq3/ai;->c:Lq3/jh;

    invoke-virtual {v0}, Lq3/jh;->a()I

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lq3/ai;->a:Lj5/b;

    if-eqz v0, :cond_0

    :goto_0
    invoke-interface {v0}, Lj5/b;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Li2/f;

    iget-object v1, p0, Lq3/ai;->c:Lq3/jh;

    invoke-static {v1, p1}, Lq3/ai;->b(Lq3/jh;Lq3/gh;)Li2/c;

    move-result-object p1

    invoke-interface {v0, p1}, Li2/f;->a(Li2/c;)V

    :cond_0
    return-void

    :cond_1
    iget-object v0, p0, Lq3/ai;->b:Lj5/b;

    goto :goto_0
.end method
