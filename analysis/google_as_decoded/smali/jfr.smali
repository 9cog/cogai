.class public final Ljfr;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Liyw;


# instance fields
.field private final a:Lizd;

.field private final b:Ljava/util/Map;

.field private final c:Lizb;

.field private final d:Lico;


# direct methods
.method public constructor <init>(Lizd;Ljes;Ljava/util/Map;)V
    .locals 2

    .line 1
    const-string v0, "dataTypeDescriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "entityStreamProvider"

    .line 7
    .line 8
    invoke-static {p2, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Ljfr;->a:Lizd;

    .line 15
    .line 16
    iput-object p3, p0, Ljfr;->b:Ljava/util/Map;

    .line 17
    .line 18
    new-instance v0, Lizz;

    .line 19
    .line 20
    sget-object v1, Ljaa;->c:Ljaa;

    .line 21
    .line 22
    invoke-interface {p3}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 23
    .line 24
    .line 25
    move-result-object p3

    .line 26
    invoke-direct {v0, p1, v1, p3}, Lizz;-><init>(Lizd;Lhie;Ljava/util/Set;)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Ljfr;->c:Lizb;

    .line 30
    .line 31
    iget-object p1, p1, Lizd;->d:Lohn;

    .line 32
    .line 33
    iget-object p3, p2, Ljes;->a:Ljava/lang/Object;

    .line 34
    .line 35
    monitor-enter p3

    .line 36
    :try_start_0
    iget-object p2, p2, Ljes;->b:Ljava/lang/Object;

    .line 37
    .line 38
    sget-object v0, Ljft;->a:Ljft;

    .line 39
    .line 40
    new-instance v1, Ljfs;

    .line 41
    .line 42
    invoke-direct {v1, v0}, Ljfs;-><init>(Loft;)V

    .line 43
    .line 44
    .line 45
    invoke-static {p2, p1, v1}, Lj$/util/Map$-EL;->computeIfAbsent(Ljava/util/Map;Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    check-cast p1, Lico;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    .line 51
    monitor-exit p3

    .line 52
    const-string p2, "synchronized(...)"

    .line 53
    .line 54
    invoke-static {p1, p2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    iput-object p1, p0, Ljfr;->d:Lico;

    .line 58
    .line 59
    return-void

    .line 60
    :catchall_0
    move-exception p0

    .line 61
    monitor-exit p3

    .line 62
    throw p0
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
.end method


# virtual methods
.method public final a(Liyx;)Liyt;
    .locals 2

    .line 1
    iget-object v0, p0, Ljfr;->b:Ljava/util/Map;

    .line 2
    .line 3
    iget-object v1, p1, Liyx;->c:Ljava/lang/Class;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Ljfr;->d:Lico;

    .line 12
    .line 13
    check-cast v0, Lofx;

    .line 14
    .line 15
    invoke-interface {v0, p1, p0}, Lofx;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Liyt;

    .line 20
    .line 21
    return-object p0

    .line 22
    :cond_0
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    const-string p1, "No connection builder found for "

    .line 30
    .line 31
    invoke-virtual {p1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 36
    .line 37
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw p1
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

.method public final synthetic b(Liyx;)Liyt;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lhie;->o(Liyw;Liyx;)Liyt;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final c()Lizb;
    .locals 0

    .line 1
    iget-object p0, p0, Ljfr;->c:Lizb;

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
