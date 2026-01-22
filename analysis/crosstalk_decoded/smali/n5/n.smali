.class final Ln5/n;
.super Lk5/w;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lk5/w<",
        "TT;>;"
    }
.end annotation


# instance fields
.field private final a:Lk5/e;

.field private final b:Lk5/w;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lk5/w<",
            "TT;>;"
        }
    .end annotation
.end field

.field private final c:Ljava/lang/reflect/Type;


# direct methods
.method constructor <init>(Lk5/e;Lk5/w;Ljava/lang/reflect/Type;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk5/e;",
            "Lk5/w<",
            "TT;>;",
            "Ljava/lang/reflect/Type;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Lk5/w;-><init>()V

    iput-object p1, p0, Ln5/n;->a:Lk5/e;

    iput-object p2, p0, Ln5/n;->b:Lk5/w;

    iput-object p3, p0, Ln5/n;->c:Ljava/lang/reflect/Type;

    return-void
.end method

.method private static e(Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/reflect/Type;
    .locals 1

    if-eqz p1, :cond_1

    instance-of v0, p0, Ljava/lang/Class;

    if-nez v0, :cond_0

    instance-of v0, p0, Ljava/lang/reflect/TypeVariable;

    if-eqz v0, :cond_1

    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p0

    :cond_1
    return-object p0
.end method

.method private static f(Lk5/w;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk5/w<",
            "*>;)Z"
        }
    .end annotation

    :goto_0
    instance-of v0, p0, Ln5/l;

    if-eqz v0, :cond_1

    move-object v0, p0

    check-cast v0, Ln5/l;

    invoke-virtual {v0}, Ln5/l;->e()Lk5/w;

    move-result-object v0

    if-ne v0, p0, :cond_0

    goto :goto_1

    :cond_0
    move-object p0, v0

    goto :goto_0

    :cond_1
    :goto_1
    instance-of p0, p0, Ln5/k$b;

    return p0
.end method


# virtual methods
.method public b(Ls5/a;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls5/a;",
            ")TT;"
        }
    .end annotation

    iget-object v0, p0, Ln5/n;->b:Lk5/w;

    invoke-virtual {v0, p1}, Lk5/w;->b(Ls5/a;)Ljava/lang/Object;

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

    iget-object v0, p0, Ln5/n;->b:Lk5/w;

    iget-object v1, p0, Ln5/n;->c:Ljava/lang/reflect/Type;

    invoke-static {v1, p2}, Ln5/n;->e(Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/reflect/Type;

    move-result-object v1

    iget-object v2, p0, Ln5/n;->c:Ljava/lang/reflect/Type;

    if-eq v1, v2, :cond_1

    iget-object v0, p0, Ln5/n;->a:Lk5/e;

    invoke-static {v1}, Lr5/a;->b(Ljava/lang/reflect/Type;)Lr5/a;

    move-result-object v1

    invoke-virtual {v0, v1}, Lk5/e;->l(Lr5/a;)Lk5/w;

    move-result-object v0

    instance-of v1, v0, Ln5/k$b;

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, p0, Ln5/n;->b:Lk5/w;

    invoke-static {v1}, Ln5/n;->f(Lk5/w;)Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v0, p0, Ln5/n;->b:Lk5/w;

    :cond_1
    :goto_0
    invoke-virtual {v0, p1, p2}, Lk5/w;->d(Ls5/c;Ljava/lang/Object;)V

    return-void
.end method
