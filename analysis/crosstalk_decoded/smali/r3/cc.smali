.class public final Lr3/cc;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr3/pb;


# instance fields
.field private a:Lj5/b;

.field private final b:Lj5/b;

.field private final c:Lr3/rb;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lr3/rb;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lr3/cc;->c:Lr3/rb;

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

    new-instance v0, Lr3/zb;

    invoke-direct {v0, p1}, Lr3/zb;-><init>(Li2/g;)V

    invoke-direct {p2, v0}, Lc5/u;-><init>(Lj5/b;)V

    iput-object p2, p0, Lr3/cc;->a:Lj5/b;

    :cond_0
    new-instance p2, Lc5/u;

    new-instance v0, Lr3/ac;

    invoke-direct {v0, p1}, Lr3/ac;-><init>(Li2/g;)V

    invoke-direct {p2, v0}, Lc5/u;-><init>(Lj5/b;)V

    iput-object p2, p0, Lr3/cc;->b:Lj5/b;

    return-void
.end method

.method static b(Lr3/rb;Lr3/ob;)Li2/c;
    .locals 1

    invoke-virtual {p0}, Lr3/rb;->a()I

    move-result p0

    const/4 v0, 0x0

    invoke-interface {p1, p0, v0}, Lr3/ob;->d(IZ)[B

    move-result-object p0

    invoke-static {p0}, Li2/c;->e(Ljava/lang/Object;)Li2/c;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final a(Lr3/ob;)V
    .locals 2

    iget-object v0, p0, Lr3/cc;->c:Lr3/rb;

    invoke-virtual {v0}, Lr3/rb;->a()I

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lr3/cc;->a:Lj5/b;

    if-eqz v0, :cond_0

    :goto_0
    invoke-interface {v0}, Lj5/b;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Li2/f;

    iget-object v1, p0, Lr3/cc;->c:Lr3/rb;

    invoke-static {v1, p1}, Lr3/cc;->b(Lr3/rb;Lr3/ob;)Li2/c;

    move-result-object p1

    invoke-interface {v0, p1}, Li2/f;->a(Li2/c;)V

    :cond_0
    return-void

    :cond_1
    iget-object v0, p0, Lr3/cc;->b:Lj5/b;

    goto :goto_0
.end method
