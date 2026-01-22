.class public final Ln5/m;
.super Ln5/l;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ln5/m$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ln5/l<",
        "TT;>;"
    }
.end annotation


# instance fields
.field private final a:Lk5/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lk5/q<",
            "TT;>;"
        }
    .end annotation
.end field

.field private final b:Lk5/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lk5/i<",
            "TT;>;"
        }
    .end annotation
.end field

.field final c:Lk5/e;

.field private final d:Lr5/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lr5/a<",
            "TT;>;"
        }
    .end annotation
.end field

.field private final e:Lk5/x;

.field private final f:Ln5/m$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ln5/m<",
            "TT;>.b;"
        }
    .end annotation
.end field

.field private final g:Z

.field private volatile h:Lk5/w;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lk5/w<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lk5/q;Lk5/i;Lk5/e;Lr5/a;Lk5/x;Z)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk5/q<",
            "TT;>;",
            "Lk5/i<",
            "TT;>;",
            "Lk5/e;",
            "Lr5/a<",
            "TT;>;",
            "Lk5/x;",
            "Z)V"
        }
    .end annotation

    invoke-direct {p0}, Ln5/l;-><init>()V

    new-instance v0, Ln5/m$b;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Ln5/m$b;-><init>(Ln5/m;Ln5/m$a;)V

    iput-object v0, p0, Ln5/m;->f:Ln5/m$b;

    iput-object p1, p0, Ln5/m;->a:Lk5/q;

    iput-object p2, p0, Ln5/m;->b:Lk5/i;

    iput-object p3, p0, Ln5/m;->c:Lk5/e;

    iput-object p4, p0, Ln5/m;->d:Lr5/a;

    iput-object p5, p0, Ln5/m;->e:Lk5/x;

    iput-boolean p6, p0, Ln5/m;->g:Z

    return-void
.end method

.method private f()Lk5/w;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lk5/w<",
            "TT;>;"
        }
    .end annotation

    iget-object v0, p0, Ln5/m;->h:Lk5/w;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Ln5/m;->c:Lk5/e;

    iget-object v1, p0, Ln5/m;->e:Lk5/x;

    iget-object v2, p0, Ln5/m;->d:Lr5/a;

    invoke-virtual {v0, v1, v2}, Lk5/e;->m(Lk5/x;Lr5/a;)Lk5/w;

    move-result-object v0

    iput-object v0, p0, Ln5/m;->h:Lk5/w;

    :goto_0
    return-object v0
.end method


# virtual methods
.method public b(Ls5/a;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls5/a;",
            ")TT;"
        }
    .end annotation

    iget-object v0, p0, Ln5/m;->b:Lk5/i;

    if-nez v0, :cond_0

    invoke-direct {p0}, Ln5/m;->f()Lk5/w;

    move-result-object v0

    invoke-virtual {v0, p1}, Lk5/w;->b(Ls5/a;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_0
    invoke-static {p1}, Lm5/m;->a(Ls5/a;)Lk5/j;

    move-result-object p1

    iget-boolean v0, p0, Ln5/m;->g:Z

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Lk5/j;->u()Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 p1, 0x0

    return-object p1

    :cond_1
    iget-object v0, p0, Ln5/m;->b:Lk5/i;

    iget-object v1, p0, Ln5/m;->d:Lr5/a;

    invoke-virtual {v1}, Lr5/a;->d()Ljava/lang/reflect/Type;

    move-result-object v1

    iget-object v2, p0, Ln5/m;->f:Ln5/m$b;

    invoke-interface {v0, p1, v1, v2}, Lk5/i;->a(Lk5/j;Ljava/lang/reflect/Type;Lk5/h;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public d(Ls5/c;Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls5/c;",
            "TT;)V"
        }
    .end annotation

    iget-object v0, p0, Ln5/m;->a:Lk5/q;

    if-nez v0, :cond_0

    invoke-direct {p0}, Ln5/m;->f()Lk5/w;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lk5/w;->d(Ls5/c;Ljava/lang/Object;)V

    return-void

    :cond_0
    iget-boolean v1, p0, Ln5/m;->g:Z

    if-eqz v1, :cond_1

    if-nez p2, :cond_1

    invoke-virtual {p1}, Ls5/c;->y()Ls5/c;

    return-void

    :cond_1
    iget-object v1, p0, Ln5/m;->d:Lr5/a;

    invoke-virtual {v1}, Lr5/a;->d()Ljava/lang/reflect/Type;

    move-result-object v1

    iget-object v2, p0, Ln5/m;->f:Ln5/m$b;

    invoke-interface {v0, p2, v1, v2}, Lk5/q;->a(Ljava/lang/Object;Ljava/lang/reflect/Type;Lk5/p;)Lk5/j;

    move-result-object p2

    invoke-static {p2, p1}, Lm5/m;->b(Lk5/j;Ls5/c;)V

    return-void
.end method

.method public e()Lk5/w;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lk5/w<",
            "TT;>;"
        }
    .end annotation

    iget-object v0, p0, Ln5/m;->a:Lk5/q;

    if-eqz v0, :cond_0

    move-object v0, p0

    goto :goto_0

    :cond_0
    invoke-direct {p0}, Ln5/m;->f()Lk5/w;

    move-result-object v0

    :goto_0
    return-object v0
.end method
