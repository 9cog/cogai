.class Ln5/o$t;
.super Lk5/w;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ln5/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lk5/w<",
        "Lk5/j;",
        ">;"
    }
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lk5/w;-><init>()V

    return-void
.end method

.method private f(Ls5/a;Ls5/b;)Lk5/j;
    .locals 2

    sget-object v0, Ln5/o$a0;->a:[I

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v0, v0, v1

    const/4 v1, 0x1

    if-eq v0, v1, :cond_3

    const/4 v1, 0x2

    if-eq v0, v1, :cond_2

    const/4 v1, 0x3

    if-eq v0, v1, :cond_1

    const/4 v1, 0x6

    if-ne v0, v1, :cond_0

    invoke-virtual {p1}, Ls5/a;->K()V

    sget-object p1, Lk5/l;->e:Lk5/l;

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Unexpected token: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    new-instance p2, Lk5/o;

    invoke-virtual {p1}, Ls5/a;->B()Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-direct {p2, p1}, Lk5/o;-><init>(Ljava/lang/Boolean;)V

    return-object p2

    :cond_2
    new-instance p2, Lk5/o;

    invoke-virtual {p1}, Ls5/a;->O()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lk5/o;-><init>(Ljava/lang/String;)V

    return-object p2

    :cond_3
    invoke-virtual {p1}, Ls5/a;->O()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Lk5/o;

    new-instance v0, Lm5/g;

    invoke-direct {v0, p1}, Lm5/g;-><init>(Ljava/lang/String;)V

    invoke-direct {p2, v0}, Lk5/o;-><init>(Ljava/lang/Number;)V

    return-object p2
.end method

.method private g(Ls5/a;Ls5/b;)Lk5/j;
    .locals 1

    sget-object v0, Ln5/o$a0;->a:[I

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result p2

    aget p2, v0, p2

    const/4 v0, 0x4

    if-eq p2, v0, :cond_1

    const/4 v0, 0x5

    if-eq p2, v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    invoke-virtual {p1}, Ls5/a;->b()V

    new-instance p1, Lk5/m;

    invoke-direct {p1}, Lk5/m;-><init>()V

    return-object p1

    :cond_1
    invoke-virtual {p1}, Ls5/a;->a()V

    new-instance p1, Lk5/g;

    invoke-direct {p1}, Lk5/g;-><init>()V

    return-object p1
.end method


# virtual methods
.method public bridge synthetic b(Ls5/a;)Ljava/lang/Object;
    .locals 0

    invoke-virtual {p0, p1}, Ln5/o$t;->e(Ls5/a;)Lk5/j;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic d(Ls5/c;Ljava/lang/Object;)V
    .locals 0

    check-cast p2, Lk5/j;

    invoke-virtual {p0, p1, p2}, Ln5/o$t;->h(Ls5/c;Lk5/j;)V

    return-void
.end method

.method public e(Ls5/a;)Lk5/j;
    .locals 6

    instance-of v0, p1, Ln5/f;

    if-eqz v0, :cond_0

    check-cast p1, Ln5/f;

    invoke-virtual {p1}, Ln5/f;->d0()Lk5/j;

    move-result-object p1

    return-object p1

    :cond_0
    invoke-virtual {p1}, Ls5/a;->Q()Ls5/b;

    move-result-object v0

    invoke-direct {p0, p1, v0}, Ln5/o$t;->g(Ls5/a;Ls5/b;)Lk5/j;

    move-result-object v1

    if-nez v1, :cond_1

    invoke-direct {p0, p1, v0}, Ln5/o$t;->f(Ls5/a;Ls5/b;)Lk5/j;

    move-result-object p1

    return-object p1

    :cond_1
    new-instance v0, Ljava/util/ArrayDeque;

    invoke-direct {v0}, Ljava/util/ArrayDeque;-><init>()V

    :cond_2
    :goto_0
    invoke-virtual {p1}, Ls5/a;->u()Z

    move-result v2

    if-eqz v2, :cond_7

    const/4 v2, 0x0

    instance-of v3, v1, Lk5/m;

    if-eqz v3, :cond_3

    invoke-virtual {p1}, Ls5/a;->I()Ljava/lang/String;

    move-result-object v2

    :cond_3
    invoke-virtual {p1}, Ls5/a;->Q()Ls5/b;

    move-result-object v3

    invoke-direct {p0, p1, v3}, Ln5/o$t;->g(Ls5/a;Ls5/b;)Lk5/j;

    move-result-object v4

    if-eqz v4, :cond_4

    const/4 v5, 0x1

    goto :goto_1

    :cond_4
    const/4 v5, 0x0

    :goto_1
    if-nez v4, :cond_5

    invoke-direct {p0, p1, v3}, Ln5/o$t;->f(Ls5/a;Ls5/b;)Lk5/j;

    move-result-object v4

    :cond_5
    instance-of v3, v1, Lk5/g;

    if-eqz v3, :cond_6

    move-object v2, v1

    check-cast v2, Lk5/g;

    invoke-virtual {v2, v4}, Lk5/g;->x(Lk5/j;)V

    goto :goto_2

    :cond_6
    move-object v3, v1

    check-cast v3, Lk5/m;

    invoke-virtual {v3, v2, v4}, Lk5/m;->x(Ljava/lang/String;Lk5/j;)V

    :goto_2
    if-eqz v5, :cond_2

    invoke-interface {v0, v1}, Ljava/util/Deque;->addLast(Ljava/lang/Object;)V

    move-object v1, v4

    goto :goto_0

    :cond_7
    instance-of v2, v1, Lk5/g;

    if-eqz v2, :cond_8

    invoke-virtual {p1}, Ls5/a;->i()V

    goto :goto_3

    :cond_8
    invoke-virtual {p1}, Ls5/a;->l()V

    :goto_3
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_9

    return-object v1

    :cond_9
    invoke-interface {v0}, Ljava/util/Deque;->removeLast()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lk5/j;

    goto :goto_0
.end method

.method public h(Ls5/c;Lk5/j;)V
    .locals 2

    if-eqz p2, :cond_8

    invoke-virtual {p2}, Lk5/j;->u()Z

    move-result v0

    if-eqz v0, :cond_0

    goto/16 :goto_2

    :cond_0
    invoke-virtual {p2}, Lk5/j;->w()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {p2}, Lk5/j;->o()Lk5/o;

    move-result-object p2

    invoke-virtual {p2}, Lk5/o;->F()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p2}, Lk5/o;->B()Ljava/lang/Number;

    move-result-object p2

    invoke-virtual {p1, p2}, Ls5/c;->R(Ljava/lang/Number;)Ls5/c;

    goto/16 :goto_3

    :cond_1
    invoke-virtual {p2}, Lk5/o;->D()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p2}, Lk5/o;->x()Z

    move-result p2

    invoke-virtual {p1, p2}, Ls5/c;->T(Z)Ls5/c;

    goto/16 :goto_3

    :cond_2
    invoke-virtual {p2}, Lk5/o;->C()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ls5/c;->S(Ljava/lang/String;)Ls5/c;

    goto/16 :goto_3

    :cond_3
    invoke-virtual {p2}, Lk5/j;->s()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-virtual {p1}, Ls5/c;->c()Ls5/c;

    invoke-virtual {p2}, Lk5/j;->g()Lk5/g;

    move-result-object p2

    invoke-virtual {p2}, Lk5/g;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk5/j;

    invoke-virtual {p0, p1, v0}, Ln5/o$t;->h(Ls5/c;Lk5/j;)V

    goto :goto_0

    :cond_4
    invoke-virtual {p1}, Ls5/c;->i()Ls5/c;

    goto :goto_3

    :cond_5
    invoke-virtual {p2}, Lk5/j;->v()Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-virtual {p1}, Ls5/c;->g()Ls5/c;

    invoke-virtual {p2}, Lk5/j;->m()Lk5/m;

    move-result-object p2

    invoke-virtual {p2}, Lk5/m;->y()Ljava/util/Set;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-virtual {p1, v1}, Ls5/c;->u(Ljava/lang/String;)Ls5/c;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk5/j;

    invoke-virtual {p0, p1, v0}, Ln5/o$t;->h(Ls5/c;Lk5/j;)V

    goto :goto_1

    :cond_6
    invoke-virtual {p1}, Ls5/c;->l()Ls5/c;

    goto :goto_3

    :cond_7
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Couldn\'t write "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p2

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_8
    :goto_2
    invoke-virtual {p1}, Ls5/c;->y()Ls5/c;

    :goto_3
    return-void
.end method
