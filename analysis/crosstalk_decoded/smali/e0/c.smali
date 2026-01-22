.class public Le0/c;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method static a()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/a2;",
            ">;"
        }
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-static {}, Le0/d;->f()Z

    move-result v1

    if-eqz v1, :cond_0

    new-instance v1, Le0/d;

    invoke-direct {v1}, Le0/d;-><init>()V

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_0
    invoke-static {}, Le0/j;->a()Z

    move-result v1

    if-eqz v1, :cond_1

    new-instance v1, Le0/j;

    invoke-direct {v1}, Le0/j;-><init>()V

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_1
    invoke-static {}, Le0/a;->b()Z

    move-result v1

    if-eqz v1, :cond_2

    new-instance v1, Le0/a;

    invoke-direct {v1}, Le0/a;-><init>()V

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_2
    invoke-static {}, Le0/g;->a()Z

    move-result v1

    if-eqz v1, :cond_3

    new-instance v1, Le0/g;

    invoke-direct {v1}, Le0/g;-><init>()V

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_3
    invoke-static {}, Le0/f;->a()Z

    move-result v1

    if-eqz v1, :cond_4

    new-instance v1, Le0/f;

    invoke-direct {v1}, Le0/f;-><init>()V

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_4
    invoke-static {}, Le0/e;->e()Z

    move-result v1

    if-eqz v1, :cond_5

    new-instance v1, Le0/e;

    invoke-direct {v1}, Le0/e;-><init>()V

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_5
    return-object v0
.end method
