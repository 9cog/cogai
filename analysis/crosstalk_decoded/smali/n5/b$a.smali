.class final Ln5/b$a;
.super Lk5/w;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ln5/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lk5/w<",
        "Ljava/util/Collection<",
        "TE;>;>;"
    }
.end annotation


# instance fields
.field private final a:Lk5/w;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lk5/w<",
            "TE;>;"
        }
    .end annotation
.end field

.field private final b:Lm5/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lm5/i<",
            "+",
            "Ljava/util/Collection<",
            "TE;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lk5/e;Ljava/lang/reflect/Type;Lk5/w;Lm5/i;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk5/e;",
            "Ljava/lang/reflect/Type;",
            "Lk5/w<",
            "TE;>;",
            "Lm5/i<",
            "+",
            "Ljava/util/Collection<",
            "TE;>;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Lk5/w;-><init>()V

    new-instance v0, Ln5/n;

    invoke-direct {v0, p1, p3, p2}, Ln5/n;-><init>(Lk5/e;Lk5/w;Ljava/lang/reflect/Type;)V

    iput-object v0, p0, Ln5/b$a;->a:Lk5/w;

    iput-object p4, p0, Ln5/b$a;->b:Lm5/i;

    return-void
.end method


# virtual methods
.method public bridge synthetic b(Ls5/a;)Ljava/lang/Object;
    .locals 0

    invoke-virtual {p0, p1}, Ln5/b$a;->e(Ls5/a;)Ljava/util/Collection;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic d(Ls5/c;Ljava/lang/Object;)V
    .locals 0

    check-cast p2, Ljava/util/Collection;

    invoke-virtual {p0, p1, p2}, Ln5/b$a;->f(Ls5/c;Ljava/util/Collection;)V

    return-void
.end method

.method public e(Ls5/a;)Ljava/util/Collection;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls5/a;",
            ")",
            "Ljava/util/Collection<",
            "TE;>;"
        }
    .end annotation

    invoke-virtual {p1}, Ls5/a;->Q()Ls5/b;

    move-result-object v0

    sget-object v1, Ls5/b;->NULL:Ls5/b;

    if-ne v0, v1, :cond_0

    invoke-virtual {p1}, Ls5/a;->K()V

    const/4 p1, 0x0

    return-object p1

    :cond_0
    iget-object v0, p0, Ln5/b$a;->b:Lm5/i;

    invoke-interface {v0}, Lm5/i;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Collection;

    invoke-virtual {p1}, Ls5/a;->a()V

    :goto_0
    invoke-virtual {p1}, Ls5/a;->u()Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, Ln5/b$a;->a:Lk5/w;

    invoke-virtual {v1, p1}, Lk5/w;->b(Ls5/a;)Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-virtual {p1}, Ls5/a;->i()V

    return-object v0
.end method

.method public f(Ls5/c;Ljava/util/Collection;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls5/c;",
            "Ljava/util/Collection<",
            "TE;>;)V"
        }
    .end annotation

    if-nez p2, :cond_0

    invoke-virtual {p1}, Ls5/c;->y()Ls5/c;

    return-void

    :cond_0
    invoke-virtual {p1}, Ls5/c;->c()Ls5/c;

    invoke-interface {p2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, Ln5/b$a;->a:Lk5/w;

    invoke-virtual {v1, p1, v0}, Lk5/w;->d(Ls5/c;Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    invoke-virtual {p1}, Ls5/c;->i()Ls5/c;

    return-void
.end method
