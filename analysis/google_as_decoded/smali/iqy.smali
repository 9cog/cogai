.class public final synthetic Liqy;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llab;


# instance fields
.field public final synthetic a:Lirh;


# direct methods
.method public synthetic constructor <init>(Lirh;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Liqy;->a:Lirh;

    .line 5
    .line 6
    return-void
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object p0, p0, Liqy;->a:Lirh;

    .line 2
    .line 3
    iget-object v0, p0, Lirh;->b:Lino;

    .line 4
    .line 5
    invoke-virtual {v0}, Lino;->o()Lily;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Likq;

    .line 10
    .line 11
    iget-object v2, v0, Likq;->a:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v0, p0, Lirh;->b:Lino;

    .line 14
    .line 15
    invoke-virtual {v0}, Lino;->g()Llgq;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    monitor-enter p0

    .line 20
    :try_start_0
    iget v1, p0, Lirh;->f:I

    .line 21
    .line 22
    add-int/lit8 v3, v1, 0x1

    .line 23
    .line 24
    iput v3, p0, Lirh;->f:I

    .line 25
    .line 26
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    iget-object v3, p0, Lirh;->a:Lirk;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Llgq;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Ljava/lang/String;

    .line 34
    .line 35
    invoke-static {v0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iget-object v4, p0, Lirh;->d:Ljava/io/File;

    .line 39
    .line 40
    iget-object v5, p0, Lirh;->c:Linh;

    .line 41
    .line 42
    iget-object v6, p0, Lirh;->j:Lkbj;

    .line 43
    .line 44
    move-object v1, v3

    .line 45
    move-object v3, v0

    .line 46
    invoke-interface/range {v1 .. v6}, Lirk;->e(Ljava/lang/String;Ljava/lang/String;Ljava/io/File;Linh;Lkbj;)Lman;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0

    .line 51
    :catchall_0
    move-exception v0

    .line 52
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 53
    throw v0
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method
