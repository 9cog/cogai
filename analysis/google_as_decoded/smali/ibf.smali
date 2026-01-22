.class public final Libf;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lhzw;


# instance fields
.field public final a:Ljava/util/concurrent/Executor;

.field public final b:Lkas;


# direct methods
.method public constructor <init>(Lkas;Ljava/util/concurrent/Executor;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Libf;->b:Lkas;

    .line 5
    .line 6
    iput-object p2, p0, Libf;->a:Ljava/util/concurrent/Executor;

    .line 7
    .line 8
    return-void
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
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method


# virtual methods
.method public final a(Lhvj;)Lman;
    .locals 4

    .line 1
    sget v0, Liey;->a:I

    .line 2
    .line 3
    invoke-static {}, Lhfc;->j()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    const-wide/16 v2, 0x3e8

    .line 8
    .line 9
    div-long/2addr v0, v2

    .line 10
    iget-wide v2, p1, Lhvj;->k:J

    .line 11
    .line 12
    add-long/2addr v0, v2

    .line 13
    invoke-static {p1, v0, v1}, Lhjl;->k(Lhvj;J)Lhvj;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    new-instance v0, Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, v0}, Libf;->m(Ljava/util/List;)Lman;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method public final b()Lman;
    .locals 2

    .line 1
    invoke-virtual {p0}, Libf;->k()Lman;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lihe;->d(Lman;)Lihe;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Libe;

    .line 10
    .line 11
    invoke-direct {v1, p0}, Libe;-><init>(Libf;)V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Libf;->a:Ljava/util/concurrent/Executor;

    .line 15
    .line 16
    invoke-virtual {v0, v1, p0}, Lihe;->f(Llzc;Ljava/util/concurrent/Executor;)Lihe;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method public final c()Lman;
    .locals 4

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Libb;

    .line 7
    .line 8
    const/4 v2, 0x7

    .line 9
    invoke-direct {v1, v0, v2}, Libb;-><init>(Ljava/lang/Object;I)V

    .line 10
    .line 11
    .line 12
    iget-object v2, p0, Libf;->a:Ljava/util/concurrent/Executor;

    .line 13
    .line 14
    iget-object v3, p0, Libf;->b:Lkas;

    .line 15
    .line 16
    invoke-virtual {v3, v1, v2}, Lkas;->b(Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-static {v1}, Lihe;->d(Lman;)Lihe;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    new-instance v2, Libb;

    .line 25
    .line 26
    const/16 v3, 0x8

    .line 27
    .line 28
    invoke-direct {v2, v0, v3}, Libb;-><init>(Ljava/lang/Object;I)V

    .line 29
    .line 30
    .line 31
    iget-object p0, p0, Libf;->a:Ljava/util/concurrent/Executor;

    .line 32
    .line 33
    invoke-virtual {v1, v2, p0}, Lihe;->e(Lkza;Ljava/util/concurrent/Executor;)Lihe;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method public final d()Lman;
    .locals 4

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Libb;

    .line 7
    .line 8
    const/4 v2, 0x3

    .line 9
    invoke-direct {v1, v0, v2}, Libb;-><init>(Ljava/lang/Object;I)V

    .line 10
    .line 11
    .line 12
    iget-object v2, p0, Libf;->a:Ljava/util/concurrent/Executor;

    .line 13
    .line 14
    iget-object v3, p0, Libf;->b:Lkas;

    .line 15
    .line 16
    invoke-virtual {v3, v1, v2}, Lkas;->b(Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-static {v1}, Lihe;->d(Lman;)Lihe;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    new-instance v2, Libb;

    .line 25
    .line 26
    const/4 v3, 0x4

    .line 27
    invoke-direct {v2, v0, v3}, Libb;-><init>(Ljava/lang/Object;I)V

    .line 28
    .line 29
    .line 30
    iget-object p0, p0, Libf;->a:Ljava/util/concurrent/Executor;

    .line 31
    .line 32
    invoke-virtual {v1, v2, p0}, Lihe;->e(Lkza;Ljava/util/concurrent/Executor;)Lihe;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method public final e()Lman;
    .locals 3

    .line 1
    iget-object v0, p0, Libf;->b:Lkas;

    .line 2
    .line 3
    invoke-virtual {v0}, Lkas;->a()Lman;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Libc;

    .line 8
    .line 9
    const/4 v2, 0x3

    .line 10
    invoke-direct {v1, v2}, Libc;-><init>(I)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Libf;->a:Ljava/util/concurrent/Executor;

    .line 14
    .line 15
    invoke-static {v0, v1, p0}, Lknj;->C(Lman;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method public final f()Lman;
    .locals 0

    .line 1
    sget-object p0, Lmai;->a:Lman;

    .line 2
    .line 3
    return-object p0
    .line 4
    .line 5
    .line 6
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
.end method

.method public final g(Lhvs;)Lman;
    .locals 3

    .line 1
    invoke-static {p1}, Lhjl;->g(Lhvs;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Libf;->b:Lkas;

    .line 6
    .line 7
    invoke-virtual {v0}, Lkas;->a()Lman;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Libb;

    .line 12
    .line 13
    const/4 v2, 0x5

    .line 14
    invoke-direct {v1, p1, v2}, Libb;-><init>(Ljava/lang/Object;I)V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, Libf;->a:Ljava/util/concurrent/Executor;

    .line 18
    .line 19
    invoke-static {v0, v1, p0}, Lknj;->C(Lman;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
    .line 24
    .line 25
.end method

.method public final h(Lhvs;)Lman;
    .locals 3

    .line 1
    invoke-static {p1}, Lhjl;->g(Lhvs;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Libf;->b:Lkas;

    .line 6
    .line 7
    invoke-virtual {v0}, Lkas;->a()Lman;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Libb;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-direct {v1, p1, v2}, Libb;-><init>(Ljava/lang/Object;I)V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, Libf;->a:Ljava/util/concurrent/Executor;

    .line 18
    .line 19
    invoke-static {v0, v1, p0}, Lknj;->C(Lman;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
    .line 24
    .line 25
.end method

.method public final i(Lhvs;)Lman;
    .locals 2

    .line 1
    invoke-static {p1}, Lhjl;->g(Lhvs;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Libb;

    .line 6
    .line 7
    const/4 v1, 0x6

    .line 8
    invoke-direct {v0, p1, v1}, Libb;-><init>(Ljava/lang/Object;I)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Libf;->a:Ljava/util/concurrent/Executor;

    .line 12
    .line 13
    iget-object v1, p0, Libf;->b:Lkas;

    .line 14
    .line 15
    invoke-virtual {v1, v0, p1}, Lkas;->b(Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-static {p1}, Lihe;->d(Lman;)Lihe;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    new-instance v0, Libc;

    .line 24
    .line 25
    const/16 v1, 0x9

    .line 26
    .line 27
    invoke-direct {v0, v1}, Libc;-><init>(I)V

    .line 28
    .line 29
    .line 30
    iget-object v1, p0, Libf;->a:Ljava/util/concurrent/Executor;

    .line 31
    .line 32
    invoke-virtual {p1, v0, v1}, Lihe;->e(Lkza;Ljava/util/concurrent/Executor;)Lihe;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    new-instance v0, Libc;

    .line 37
    .line 38
    const/16 v1, 0xa

    .line 39
    .line 40
    invoke-direct {v0, v1}, Libc;-><init>(I)V

    .line 41
    .line 42
    .line 43
    iget-object p0, p0, Libf;->a:Ljava/util/concurrent/Executor;

    .line 44
    .line 45
    const-class v1, Ljava/io/IOException;

    .line 46
    .line 47
    invoke-virtual {p1, v1, v0, p0}, Lihe;->a(Ljava/lang/Class;Lkza;Ljava/util/concurrent/Executor;)Lihe;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    return-object p0
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method public final j(Ljava/util/List;)Lman;
    .locals 3

    .line 1
    new-instance v0, Libb;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, p1, v1}, Libb;-><init>(Ljava/lang/Object;I)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Libf;->a:Ljava/util/concurrent/Executor;

    .line 8
    .line 9
    iget-object v2, p0, Libf;->b:Lkas;

    .line 10
    .line 11
    invoke-virtual {v2, v0, p1}, Lkas;->b(Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {p1}, Lihe;->d(Lman;)Lihe;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    new-instance v0, Libc;

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    invoke-direct {v0, v2}, Libc;-><init>(I)V

    .line 23
    .line 24
    .line 25
    iget-object v2, p0, Libf;->a:Ljava/util/concurrent/Executor;

    .line 26
    .line 27
    invoke-virtual {p1, v0, v2}, Lihe;->e(Lkza;Ljava/util/concurrent/Executor;)Lihe;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    new-instance v0, Libc;

    .line 32
    .line 33
    invoke-direct {v0, v1}, Libc;-><init>(I)V

    .line 34
    .line 35
    .line 36
    iget-object p0, p0, Libf;->a:Ljava/util/concurrent/Executor;

    .line 37
    .line 38
    const-class v1, Ljava/io/IOException;

    .line 39
    .line 40
    invoke-virtual {p1, v1, v0, p0}, Lihe;->a(Ljava/lang/Class;Lkza;Ljava/util/concurrent/Executor;)Lihe;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method public final k()Lman;
    .locals 2

    .line 1
    new-instance v0, Libc;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    invoke-direct {v0, v1}, Libc;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Libf;->a:Ljava/util/concurrent/Executor;

    .line 8
    .line 9
    iget-object p0, p0, Libf;->b:Lkas;

    .line 10
    .line 11
    invoke-virtual {p0, v0, v1}, Lkas;->b(Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
    .line 16
    .line 17
    .line 18
.end method

.method public final l(Lhvs;Lhvj;)Lman;
    .locals 1

    .line 1
    invoke-static {p1}, Lhjl;->g(Lhvs;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Libd;

    .line 6
    .line 7
    invoke-direct {v0, p1, p2}, Libd;-><init>(Ljava/lang/String;Lhvj;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Libf;->a:Ljava/util/concurrent/Executor;

    .line 11
    .line 12
    iget-object p2, p0, Libf;->b:Lkas;

    .line 13
    .line 14
    invoke-virtual {p2, v0, p1}, Lkas;->b(Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {p1}, Lihe;->d(Lman;)Lihe;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    new-instance p2, Libc;

    .line 23
    .line 24
    const/4 v0, 0x6

    .line 25
    invoke-direct {p2, v0}, Libc;-><init>(I)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Libf;->a:Ljava/util/concurrent/Executor;

    .line 29
    .line 30
    invoke-virtual {p1, p2, v0}, Lihe;->e(Lkza;Ljava/util/concurrent/Executor;)Lihe;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    new-instance p2, Libc;

    .line 35
    .line 36
    const/4 v0, 0x7

    .line 37
    invoke-direct {p2, v0}, Libc;-><init>(I)V

    .line 38
    .line 39
    .line 40
    iget-object p0, p0, Libf;->a:Ljava/util/concurrent/Executor;

    .line 41
    .line 42
    const-class v0, Ljava/io/IOException;

    .line 43
    .line 44
    invoke-virtual {p1, v0, p2, p0}, Lihe;->a(Ljava/lang/Class;Lkza;Ljava/util/concurrent/Executor;)Lihe;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0
    .line 49
    .line 50
.end method

.method public final m(Ljava/util/List;)Lman;
    .locals 2

    .line 1
    new-instance v0, Libb;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, p1, v1}, Libb;-><init>(Ljava/lang/Object;I)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Libf;->a:Ljava/util/concurrent/Executor;

    .line 8
    .line 9
    iget-object v1, p0, Libf;->b:Lkas;

    .line 10
    .line 11
    invoke-virtual {v1, v0, p1}, Lkas;->b(Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {p1}, Lihe;->d(Lman;)Lihe;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    new-instance v0, Libc;

    .line 20
    .line 21
    const/4 v1, 0x5

    .line 22
    invoke-direct {v0, v1}, Libc;-><init>(I)V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Libf;->a:Ljava/util/concurrent/Executor;

    .line 26
    .line 27
    invoke-virtual {p1, v0, v1}, Lihe;->e(Lkza;Ljava/util/concurrent/Executor;)Lihe;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    new-instance v0, Libc;

    .line 32
    .line 33
    const/16 v1, 0x8

    .line 34
    .line 35
    invoke-direct {v0, v1}, Libc;-><init>(I)V

    .line 36
    .line 37
    .line 38
    iget-object p0, p0, Libf;->a:Ljava/util/concurrent/Executor;

    .line 39
    .line 40
    const-class v1, Ljava/io/IOException;

    .line 41
    .line 42
    invoke-virtual {p1, v1, v0, p0}, Lihe;->a(Ljava/lang/Class;Lkza;Ljava/util/concurrent/Executor;)Lihe;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    return-object p0
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method
