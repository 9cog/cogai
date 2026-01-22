.class public final Lizc;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;

.field public final d:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lhzv;Lhzw;Liet;Ljava/util/concurrent/Executor;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lizc;->b:Ljava/lang/Object;

    iput-object p2, p0, Lizc;->c:Ljava/lang/Object;

    iput-object p3, p0, Lizc;->d:Ljava/lang/Object;

    iput-object p4, p0, Lizc;->a:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lilm;)V
    .locals 1

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Litz;

    invoke-direct {v0, p0}, Litz;-><init>(Lizc;)V

    iput-object v0, p0, Lizc;->c:Ljava/lang/Object;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lizc;->d:Ljava/lang/Object;

    new-instance v0, Ljava/util/HashMap;

    .line 5
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lizc;->b:Ljava/lang/Object;

    iput-object p1, p0, Lizc;->a:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lohn;)V
    .locals 0

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lizc;->a:Ljava/lang/Object;

    iput-object p2, p0, Lizc;->b:Ljava/lang/Object;

    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, Lizc;->c:Ljava/lang/Object;

    new-instance p1, Ljava/util/LinkedHashSet;

    .line 7
    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object p1, p0, Lizc;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/util/concurrent/Executor;Ligh;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lggp;

    const/4 v1, 0x0

    invoke-direct {v0, v1, v1}, Lggp;-><init>([B[B)V

    iput-object v0, p0, Lizc;->c:Ljava/lang/Object;

    new-instance v0, Ljava/util/HashMap;

    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lizc;->d:Ljava/lang/Object;

    iput-object p1, p0, Lizc;->a:Ljava/lang/Object;

    iput-object p2, p0, Lizc;->b:Ljava/lang/Object;

    return-void
.end method

.method public static j(Ljava/util/concurrent/Executor;)Lizc;
    .locals 2

    .line 1
    new-instance v0, Ligg;

    .line 2
    .line 3
    invoke-direct {v0}, Ligg;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lizc;

    .line 7
    .line 8
    invoke-direct {v1, p0, v0}, Lizc;-><init>(Ljava/util/concurrent/Executor;Ligh;)V

    .line 9
    .line 10
    .line 11
    return-object v1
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
.method public final a()Lizd;
    .locals 4

    .line 1
    iget-object v0, p0, Lizc;->a:Ljava/lang/Object;

    .line 2
    .line 3
    new-instance v1, Lizd;

    .line 4
    .line 5
    check-cast v0, Ljava/lang/String;

    .line 6
    .line 7
    iget-object v2, p0, Lizc;->c:Ljava/lang/Object;

    .line 8
    .line 9
    iget-object v3, p0, Lizc;->d:Ljava/lang/Object;

    .line 10
    .line 11
    iget-object p0, p0, Lizc;->b:Ljava/lang/Object;

    .line 12
    .line 13
    invoke-direct {v1, v0, v2, v3, p0}, Lizd;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Lohn;)V

    .line 14
    .line 15
    .line 16
    return-object v1
    .line 17
    .line 18
.end method

.method public final b()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lizc;->d:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    sget v0, Lina;->a:I

    .line 8
    .line 9
    new-instance v0, Limy;

    .line 10
    .line 11
    invoke-direct {v0}, Limy;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-static {p0, v0}, Lina;->h(Ljava/util/Collection;Lkza;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public final c(Limh;)Ljava/util/List;
    .locals 3

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lizc;->d:Ljava/lang/Object;

    .line 7
    .line 8
    invoke-interface {p0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Lity;

    .line 27
    .line 28
    iget-object v2, v1, Lity;->b:Limh;

    .line 29
    .line 30
    invoke-virtual {v2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_0

    .line 35
    .line 36
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    return-object v0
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

.method public final d(Livo;)V
    .locals 2

    .line 1
    iget-object v0, p1, Livo;->e:Limh;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lizc;->c(Limh;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-object p1, p1, Livo;->f:Ljava/lang/Runnable;

    .line 14
    .line 15
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Lizc;->b:Ljava/lang/Object;

    .line 19
    .line 20
    invoke-interface {p0, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
    .line 24
    .line 25
.end method

.method public final e(Ljava/lang/String;)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lizc;->d:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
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

.method public final f(Ljava/lang/String;Lman;)Lman;
    .locals 1

    .line 1
    sget v0, Liey;->a:I

    .line 2
    .line 3
    new-instance v0, Ligf;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1, p2}, Ligf;-><init>(Lizc;Ljava/lang/String;Lman;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lizc;->c:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p1, Lggp;

    .line 11
    .line 12
    iget-object p0, p0, Lizc;->a:Ljava/lang/Object;

    .line 13
    .line 14
    invoke-virtual {p1, v0, p0}, Lggp;->p(Llzb;Ljava/util/concurrent/Executor;)Lman;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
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

.method public final g(Ljava/lang/String;)Lman;
    .locals 2

    .line 1
    sget v0, Liey;->a:I

    .line 2
    .line 3
    new-instance v0, Ligd;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-direct {v0, p0, p1, v1}, Ligd;-><init>(Lizc;Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lizc;->c:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p1, Lggp;

    .line 12
    .line 13
    iget-object p0, p0, Lizc;->a:Ljava/lang/Object;

    .line 14
    .line 15
    invoke-virtual {p1, v0, p0}, Lggp;->o(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lman;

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
.end method

.method public final h(Ljava/lang/String;)Lman;
    .locals 2

    .line 1
    sget v0, Liey;->a:I

    .line 2
    .line 3
    new-instance v0, Ligd;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {v0, p0, p1, v1}, Ligd;-><init>(Lizc;Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lizc;->c:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p1, Lggp;

    .line 12
    .line 13
    iget-object p0, p0, Lizc;->a:Ljava/lang/Object;

    .line 14
    .line 15
    invoke-virtual {p1, v0, p0}, Lggp;->o(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lman;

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
.end method

.method public final i(Ljava/lang/String;)Lman;
    .locals 1

    .line 1
    sget v0, Liey;->a:I

    .line 2
    .line 3
    new-instance v0, Lige;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, Lige;-><init>(Lizc;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lizc;->c:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p1, Lggp;

    .line 11
    .line 12
    iget-object p0, p0, Lizc;->a:Ljava/lang/Object;

    .line 13
    .line 14
    invoke-virtual {p1, v0, p0}, Lggp;->p(Llzb;Ljava/util/concurrent/Executor;)Lman;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final k(Ljava/lang/String;Lohn;Loft;)Lhie;
    .locals 2

    .line 1
    new-instance v0, Lizc;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lizc;-><init>(Ljava/lang/String;Lohn;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p3, v0}, Loft;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Lizc;->a()Lizd;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget-object p2, p0, Lizc;->d:Ljava/lang/Object;

    .line 14
    .line 15
    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    .line 16
    .line 17
    .line 18
    move-result p3

    .line 19
    if-eqz p3, :cond_0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    :cond_1
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result p3

    .line 30
    if-eqz p3, :cond_3

    .line 31
    .line 32
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p3

    .line 36
    check-cast p3, Lizd;

    .line 37
    .line 38
    iget-object v0, p3, Lizd;->a:Ljava/lang/String;

    .line 39
    .line 40
    iget-object v1, p1, Lizd;->a:Ljava/lang/String;

    .line 41
    .line 42
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    invoke-static {p3, p1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result p3

    .line 52
    if-eqz p3, :cond_2

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    iget-object p0, p1, Lizd;->a:Ljava/lang/String;

    .line 56
    .line 57
    new-instance p1, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    const-string p2, "Duplicate inner type declared with name: "

    .line 60
    .line 61
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const-string p0, " and different contents"

    .line 68
    .line 69
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 77
    .line 78
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    throw p1

    .line 82
    :cond_3
    :goto_1
    iget-object p0, p0, Lizc;->d:Ljava/lang/Object;

    .line 83
    .line 84
    invoke-interface {p0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    iget-object p0, p1, Lizd;->a:Ljava/lang/String;

    .line 88
    .line 89
    new-instance p1, Lizs;

    .line 90
    .line 91
    invoke-direct {p1, p0}, Lizs;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    return-object p1
    .line 95
    .line 96
    .line 97
.end method

.method public final l(Ljava/lang/String;Lhie;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lizc;->c:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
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
