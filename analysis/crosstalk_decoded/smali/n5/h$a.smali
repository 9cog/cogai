.class final Ln5/h$a;
.super Lk5/w;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ln5/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Lk5/w<",
        "Ljava/util/Map<",
        "TK;TV;>;>;"
    }
.end annotation


# instance fields
.field private final a:Lk5/w;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lk5/w<",
            "TK;>;"
        }
    .end annotation
.end field

.field private final b:Lk5/w;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lk5/w<",
            "TV;>;"
        }
    .end annotation
.end field

.field private final c:Lm5/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lm5/i<",
            "+",
            "Ljava/util/Map<",
            "TK;TV;>;>;"
        }
    .end annotation
.end field

.field final synthetic d:Ln5/h;


# direct methods
.method public constructor <init>(Ln5/h;Lk5/e;Ljava/lang/reflect/Type;Lk5/w;Ljava/lang/reflect/Type;Lk5/w;Lm5/i;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk5/e;",
            "Ljava/lang/reflect/Type;",
            "Lk5/w<",
            "TK;>;",
            "Ljava/lang/reflect/Type;",
            "Lk5/w<",
            "TV;>;",
            "Lm5/i<",
            "+",
            "Ljava/util/Map<",
            "TK;TV;>;>;)V"
        }
    .end annotation

    iput-object p1, p0, Ln5/h$a;->d:Ln5/h;

    invoke-direct {p0}, Lk5/w;-><init>()V

    new-instance p1, Ln5/n;

    invoke-direct {p1, p2, p4, p3}, Ln5/n;-><init>(Lk5/e;Lk5/w;Ljava/lang/reflect/Type;)V

    iput-object p1, p0, Ln5/h$a;->a:Lk5/w;

    new-instance p1, Ln5/n;

    invoke-direct {p1, p2, p6, p5}, Ln5/n;-><init>(Lk5/e;Lk5/w;Ljava/lang/reflect/Type;)V

    iput-object p1, p0, Ln5/h$a;->b:Lk5/w;

    iput-object p7, p0, Ln5/h$a;->c:Lm5/i;

    return-void
.end method

.method private e(Lk5/j;)Ljava/lang/String;
    .locals 1

    invoke-virtual {p1}, Lk5/j;->w()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {p1}, Lk5/j;->o()Lk5/o;

    move-result-object p1

    invoke-virtual {p1}, Lk5/o;->F()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Lk5/o;->B()Ljava/lang/Number;

    move-result-object p1

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_0
    invoke-virtual {p1}, Lk5/o;->D()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Lk5/o;->x()Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->toString(Z)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_1
    invoke-virtual {p1}, Lk5/o;->G()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p1}, Lk5/o;->C()Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_2
    new-instance p1, Ljava/lang/AssertionError;

    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    throw p1

    :cond_3
    invoke-virtual {p1}, Lk5/j;->u()Z

    move-result p1

    if-eqz p1, :cond_4

    const-string p1, "null"

    return-object p1

    :cond_4
    new-instance p1, Ljava/lang/AssertionError;

    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    throw p1
.end method


# virtual methods
.method public bridge synthetic b(Ls5/a;)Ljava/lang/Object;
    .locals 0

    invoke-virtual {p0, p1}, Ln5/h$a;->f(Ls5/a;)Ljava/util/Map;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic d(Ls5/c;Ljava/lang/Object;)V
    .locals 0

    check-cast p2, Ljava/util/Map;

    invoke-virtual {p0, p1, p2}, Ln5/h$a;->g(Ls5/c;Ljava/util/Map;)V

    return-void
.end method

.method public f(Ls5/a;)Ljava/util/Map;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls5/a;",
            ")",
            "Ljava/util/Map<",
            "TK;TV;>;"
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
    iget-object v1, p0, Ln5/h$a;->c:Lm5/i;

    invoke-interface {v1}, Lm5/i;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map;

    sget-object v2, Ls5/b;->BEGIN_ARRAY:Ls5/b;

    const-string v3, "duplicate key: "

    if-ne v0, v2, :cond_3

    invoke-virtual {p1}, Ls5/a;->a()V

    :goto_0
    invoke-virtual {p1}, Ls5/a;->u()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p1}, Ls5/a;->a()V

    iget-object v0, p0, Ln5/h$a;->a:Lk5/w;

    invoke-virtual {v0, p1}, Lk5/w;->b(Ls5/a;)Ljava/lang/Object;

    move-result-object v0

    iget-object v2, p0, Ln5/h$a;->b:Lk5/w;

    invoke-virtual {v2, p1}, Lk5/w;->b(Ls5/a;)Ljava/lang/Object;

    move-result-object v2

    invoke-interface {v1, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_1

    invoke-virtual {p1}, Ls5/a;->i()V

    goto :goto_0

    :cond_1
    new-instance p1, Lk5/r;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Lk5/r;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-virtual {p1}, Ls5/a;->i()V

    goto :goto_2

    :cond_3
    invoke-virtual {p1}, Ls5/a;->b()V

    :goto_1
    invoke-virtual {p1}, Ls5/a;->u()Z

    move-result v0

    if-eqz v0, :cond_5

    sget-object v0, Lm5/f;->a:Lm5/f;

    invoke-virtual {v0, p1}, Lm5/f;->a(Ls5/a;)V

    iget-object v0, p0, Ln5/h$a;->a:Lk5/w;

    invoke-virtual {v0, p1}, Lk5/w;->b(Ls5/a;)Ljava/lang/Object;

    move-result-object v0

    iget-object v2, p0, Ln5/h$a;->b:Lk5/w;

    invoke-virtual {v2, p1}, Lk5/w;->b(Ls5/a;)Ljava/lang/Object;

    move-result-object v2

    invoke-interface {v1, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_4

    goto :goto_1

    :cond_4
    new-instance p1, Lk5/r;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Lk5/r;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_5
    invoke-virtual {p1}, Ls5/a;->l()V

    :goto_2
    return-object v1
.end method

.method public g(Ls5/c;Ljava/util/Map;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls5/c;",
            "Ljava/util/Map<",
            "TK;TV;>;)V"
        }
    .end annotation

    if-nez p2, :cond_0

    invoke-virtual {p1}, Ls5/c;->y()Ls5/c;

    return-void

    :cond_0
    iget-object v0, p0, Ln5/h$a;->d:Ln5/h;

    iget-boolean v0, v0, Ln5/h;->f:Z

    if-nez v0, :cond_2

    invoke-virtual {p1}, Ls5/c;->g()Ls5/c;

    invoke-interface {p2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Ls5/c;->u(Ljava/lang/String;)Ls5/c;

    iget-object v1, p0, Ln5/h$a;->b:Lk5/w;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v1, p1, v0}, Lk5/w;->d(Ls5/c;Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    invoke-virtual {p1}, Ls5/c;->l()Ls5/c;

    return-void

    :cond_2
    new-instance v0, Ljava/util/ArrayList;

    invoke-interface {p2}, Ljava/util/Map;->size()I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    new-instance v1, Ljava/util/ArrayList;

    invoke-interface {p2}, Ljava/util/Map;->size()I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p2

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_5

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/Map$Entry;

    iget-object v5, p0, Ln5/h$a;->a:Lk5/w;

    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v5, v6}, Lk5/w;->c(Ljava/lang/Object;)Lk5/j;

    move-result-object v5

    invoke-interface {v0, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v5}, Lk5/j;->s()Z

    move-result v4

    if-nez v4, :cond_4

    invoke-virtual {v5}, Lk5/j;->v()Z

    move-result v4

    if-eqz v4, :cond_3

    goto :goto_2

    :cond_3
    const/4 v4, 0x0

    goto :goto_3

    :cond_4
    :goto_2
    const/4 v4, 0x1

    :goto_3
    or-int/2addr v3, v4

    goto :goto_1

    :cond_5
    if-eqz v3, :cond_7

    invoke-virtual {p1}, Ls5/c;->c()Ls5/c;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result p2

    :goto_4
    if-ge v2, p2, :cond_6

    invoke-virtual {p1}, Ls5/c;->c()Ls5/c;

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lk5/j;

    invoke-static {v3, p1}, Lm5/m;->b(Lk5/j;Ls5/c;)V

    iget-object v3, p0, Ln5/h$a;->b:Lk5/w;

    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v3, p1, v4}, Lk5/w;->d(Ls5/c;Ljava/lang/Object;)V

    invoke-virtual {p1}, Ls5/c;->i()Ls5/c;

    add-int/lit8 v2, v2, 0x1

    goto :goto_4

    :cond_6
    invoke-virtual {p1}, Ls5/c;->i()Ls5/c;

    goto :goto_6

    :cond_7
    invoke-virtual {p1}, Ls5/c;->g()Ls5/c;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result p2

    :goto_5
    if-ge v2, p2, :cond_8

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lk5/j;

    invoke-direct {p0, v3}, Ln5/h$a;->e(Lk5/j;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1, v3}, Ls5/c;->u(Ljava/lang/String;)Ls5/c;

    iget-object v3, p0, Ln5/h$a;->b:Lk5/w;

    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v3, p1, v4}, Lk5/w;->d(Ls5/c;Ljava/lang/Object;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_5

    :cond_8
    invoke-virtual {p1}, Ls5/c;->l()Ls5/c;

    :goto_6
    return-void
.end method
