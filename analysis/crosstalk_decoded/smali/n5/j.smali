.class public final Ln5/j;
.super Lk5/w;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lk5/w<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# static fields
.field private static final c:Lk5/x;


# instance fields
.field private final a:Lk5/e;

.field private final b:Lk5/v;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, Lk5/u;->DOUBLE:Lk5/u;

    invoke-static {v0}, Ln5/j;->f(Lk5/v;)Lk5/x;

    move-result-object v0

    sput-object v0, Ln5/j;->c:Lk5/x;

    return-void
.end method

.method private constructor <init>(Lk5/e;Lk5/v;)V
    .locals 0

    invoke-direct {p0}, Lk5/w;-><init>()V

    iput-object p1, p0, Ln5/j;->a:Lk5/e;

    iput-object p2, p0, Ln5/j;->b:Lk5/v;

    return-void
.end method

.method synthetic constructor <init>(Lk5/e;Lk5/v;Ln5/j$a;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ln5/j;-><init>(Lk5/e;Lk5/v;)V

    return-void
.end method

.method public static e(Lk5/v;)Lk5/x;
    .locals 1

    sget-object v0, Lk5/u;->DOUBLE:Lk5/u;

    if-ne p0, v0, :cond_0

    sget-object p0, Ln5/j;->c:Lk5/x;

    return-object p0

    :cond_0
    invoke-static {p0}, Ln5/j;->f(Lk5/v;)Lk5/x;

    move-result-object p0

    return-object p0
.end method

.method private static f(Lk5/v;)Lk5/x;
    .locals 1

    new-instance v0, Ln5/j$a;

    invoke-direct {v0, p0}, Ln5/j$a;-><init>(Lk5/v;)V

    return-object v0
.end method

.method private g(Ls5/a;Ls5/b;)Ljava/lang/Object;
    .locals 2

    sget-object v0, Ln5/j$b;->a:[I

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v0, v0, v1

    const/4 v1, 0x3

    if-eq v0, v1, :cond_3

    const/4 v1, 0x4

    if-eq v0, v1, :cond_2

    const/4 v1, 0x5

    if-eq v0, v1, :cond_1

    const/4 v1, 0x6

    if-ne v0, v1, :cond_0

    invoke-virtual {p1}, Ls5/a;->K()V

    const/4 p1, 0x0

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
    invoke-virtual {p1}, Ls5/a;->B()Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :cond_2
    iget-object p2, p0, Ln5/j;->b:Lk5/v;

    invoke-interface {p2, p1}, Lk5/v;->g(Ls5/a;)Ljava/lang/Number;

    move-result-object p1

    return-object p1

    :cond_3
    invoke-virtual {p1}, Ls5/a;->O()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private h(Ls5/a;Ls5/b;)Ljava/lang/Object;
    .locals 1

    sget-object v0, Ln5/j$b;->a:[I

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result p2

    aget p2, v0, p2

    const/4 v0, 0x1

    if-eq p2, v0, :cond_1

    const/4 v0, 0x2

    if-eq p2, v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    invoke-virtual {p1}, Ls5/a;->b()V

    new-instance p1, Lm5/h;

    invoke-direct {p1}, Lm5/h;-><init>()V

    return-object p1

    :cond_1
    invoke-virtual {p1}, Ls5/a;->a()V

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    return-object p1
.end method


# virtual methods
.method public b(Ls5/a;)Ljava/lang/Object;
    .locals 6

    invoke-virtual {p1}, Ls5/a;->Q()Ls5/b;

    move-result-object v0

    invoke-direct {p0, p1, v0}, Ln5/j;->h(Ls5/a;Ls5/b;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_0

    invoke-direct {p0, p1, v0}, Ln5/j;->g(Ls5/a;Ls5/b;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_0
    new-instance v0, Ljava/util/ArrayDeque;

    invoke-direct {v0}, Ljava/util/ArrayDeque;-><init>()V

    :cond_1
    :goto_0
    invoke-virtual {p1}, Ls5/a;->u()Z

    move-result v2

    if-eqz v2, :cond_6

    const/4 v2, 0x0

    instance-of v3, v1, Ljava/util/Map;

    if-eqz v3, :cond_2

    invoke-virtual {p1}, Ls5/a;->I()Ljava/lang/String;

    move-result-object v2

    :cond_2
    invoke-virtual {p1}, Ls5/a;->Q()Ls5/b;

    move-result-object v3

    invoke-direct {p0, p1, v3}, Ln5/j;->h(Ls5/a;Ls5/b;)Ljava/lang/Object;

    move-result-object v4

    if-eqz v4, :cond_3

    const/4 v5, 0x1

    goto :goto_1

    :cond_3
    const/4 v5, 0x0

    :goto_1
    if-nez v4, :cond_4

    invoke-direct {p0, p1, v3}, Ln5/j;->g(Ls5/a;Ls5/b;)Ljava/lang/Object;

    move-result-object v4

    :cond_4
    instance-of v3, v1, Ljava/util/List;

    if-eqz v3, :cond_5

    move-object v2, v1

    check-cast v2, Ljava/util/List;

    invoke-interface {v2, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_5
    move-object v3, v1

    check-cast v3, Ljava/util/Map;

    invoke-interface {v3, v2, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_2
    if-eqz v5, :cond_1

    invoke-interface {v0, v1}, Ljava/util/Deque;->addLast(Ljava/lang/Object;)V

    move-object v1, v4

    goto :goto_0

    :cond_6
    instance-of v2, v1, Ljava/util/List;

    if-eqz v2, :cond_7

    invoke-virtual {p1}, Ls5/a;->i()V

    goto :goto_3

    :cond_7
    invoke-virtual {p1}, Ls5/a;->l()V

    :goto_3
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_8

    return-object v1

    :cond_8
    invoke-interface {v0}, Ljava/util/Deque;->removeLast()Ljava/lang/Object;

    move-result-object v1

    goto :goto_0
.end method

.method public d(Ls5/c;Ljava/lang/Object;)V
    .locals 2

    if-nez p2, :cond_0

    invoke-virtual {p1}, Ls5/c;->y()Ls5/c;

    return-void

    :cond_0
    iget-object v0, p0, Ln5/j;->a:Lk5/e;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v0, v1}, Lk5/e;->k(Ljava/lang/Class;)Lk5/w;

    move-result-object v0

    instance-of v1, v0, Ln5/j;

    if-eqz v1, :cond_1

    invoke-virtual {p1}, Ls5/c;->g()Ls5/c;

    invoke-virtual {p1}, Ls5/c;->l()Ls5/c;

    return-void

    :cond_1
    invoke-virtual {v0, p1, p2}, Lk5/w;->d(Ls5/c;Ljava/lang/Object;)V

    return-void
.end method
