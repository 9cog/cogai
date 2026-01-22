.class public Liwp;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Llph;


# instance fields
.field public final b:Lokn;

.field public final c:Lokh;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Lilj;->e:Llph;

    .line 2
    .line 3
    const-string v1, "service(...)"

    .line 4
    .line 5
    invoke-static {v0, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Liwp;->a:Llph;

    .line 9
    .line 10
    return-void
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public constructor <init>(Loeo;Ljava/util/Set;Lokn;)V
    .locals 7

    .line 1
    const-string v0, "coroutineContext"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "configs"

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
    invoke-static {p1}, Logy;->U(Loeo;)Lokh;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Liwp;->c:Lokh;

    .line 19
    .line 20
    new-instance v6, Liwn;

    .line 21
    .line 22
    const/4 v4, 0x0

    .line 23
    const/4 v5, 0x1

    .line 24
    move-object v0, v6

    .line 25
    move-object v1, p3

    .line 26
    move-object v2, p2

    .line 27
    move-object v3, p0

    .line 28
    invoke-direct/range {v0 .. v5}, Liwn;-><init>(Lokn;Ljava/util/Set;Liwp;Loei;I)V

    .line 29
    .line 30
    .line 31
    invoke-static {p1, v6}, Logl;->r(Lokh;Lofx;)Lokn;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p0, Liwp;->b:Lokn;

    .line 36
    .line 37
    return-void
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

.method public static final g(Lofx;Loei;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, Liwo;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Liwo;-><init>(Lofx;Loei;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0, p1}, Logo;->D(Lofx;Loei;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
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
.method public a(Ljava/lang/String;Lijf;Lofx;)V
    .locals 9

    .line 1
    new-instance v8, Liwk;

    .line 2
    .line 3
    const/4 v6, 0x3

    .line 4
    const/4 v7, 0x0

    .line 5
    const/4 v5, 0x0

    .line 6
    move-object v0, v8

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move-object v4, p3

    .line 11
    invoke-direct/range {v0 .. v7}, Liwk;-><init>(Liwp;Ljava/lang/String;Lijf;Lofx;Loei;I[B)V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Liwp;->c:Lokh;

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    const/4 p2, 0x3

    .line 18
    invoke-static {p0, p1, p1, v8, p2}, Logl;->s(Lokh;Loeo;Loki;Lofx;I)Lolm;

    .line 19
    .line 20
    .line 21
    return-void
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

.method public final b(Ljava/lang/String;)Linv;
    .locals 7

    .line 1
    iget-object v0, p0, Liwp;->b:Lokn;

    .line 2
    .line 3
    invoke-interface {v0}, Lokn;->bS()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return-object p0

    .line 11
    :cond_0
    new-instance v6, Liwj;

    .line 12
    .line 13
    const/4 v4, 0x3

    .line 14
    const/4 v5, 0x0

    .line 15
    const/4 v3, 0x0

    .line 16
    move-object v0, v6

    .line 17
    move-object v1, p0

    .line 18
    move-object v2, p1

    .line 19
    invoke-direct/range {v0 .. v5}, Liwj;-><init>(Liwp;Ljava/lang/String;Loei;I[S)V

    .line 20
    .line 21
    .line 22
    invoke-static {v6}, Logl;->t(Lofx;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    check-cast p0, Linv;

    .line 27
    .line 28
    return-object p0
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

.method public final c(Ljava/lang/String;)V
    .locals 3

    .line 1
    new-instance v0, Liwj;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {v0, p0, p1, v2, v1}, Liwj;-><init>(Liwp;Ljava/lang/String;Loei;I)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Liwp;->c:Lokh;

    .line 9
    .line 10
    const/4 p1, 0x3

    .line 11
    invoke-static {p0, v2, v2, v0, p1}, Logl;->s(Lokh;Loeo;Loki;Lofx;I)Lolm;

    .line 12
    .line 13
    .line 14
    return-void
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

.method public final d(Linc;Limd;Lofx;)V
    .locals 8

    .line 1
    new-instance v7, Liwk;

    .line 2
    .line 3
    const/4 v5, 0x0

    .line 4
    const/4 v6, 0x0

    .line 5
    move-object v0, v7

    .line 6
    move-object v1, p0

    .line 7
    move-object v2, p1

    .line 8
    move-object v3, p2

    .line 9
    move-object v4, p3

    .line 10
    invoke-direct/range {v0 .. v6}, Liwk;-><init>(Liwp;Linc;Limd;Lofx;Loei;I)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Liwp;->c:Lokh;

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    const/4 p2, 0x3

    .line 17
    invoke-static {p0, p1, p1, v7, p2}, Logl;->s(Lokh;Loeo;Loki;Lofx;I)Lolm;

    .line 18
    .line 19
    .line 20
    return-void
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

.method public final e(Liwa;Liwi;)V
    .locals 2

    .line 1
    iget-object p0, p2, Liwi;->a:Ljava/lang/String;

    .line 2
    .line 3
    iget-wide v0, p2, Liwi;->b:J

    .line 4
    .line 5
    invoke-interface {p1, p0, v0, v1}, Liwa;->o(Ljava/lang/String;J)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p2, Liwi;->a:Ljava/lang/String;

    .line 9
    .line 10
    const/4 v0, 0x2

    .line 11
    invoke-interface {p1, p0, v0}, Liwa;->n(Ljava/lang/String;I)V

    .line 12
    .line 13
    .line 14
    iget-object p0, p2, Liwi;->a:Ljava/lang/String;

    .line 15
    .line 16
    iget-object p2, p2, Liwi;->c:Likz;

    .line 17
    .line 18
    invoke-interface {p1, p0, p2}, Liwa;->m(Ljava/lang/String;Likz;)V

    .line 19
    .line 20
    .line 21
    return-void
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

.method public final f(Ljava/util/List;Loft;)V
    .locals 8

    .line 1
    const-string v0, "superpackNames"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Liwn;

    .line 7
    .line 8
    const/4 v6, 0x2

    .line 9
    const/4 v7, 0x0

    .line 10
    const/4 v5, 0x0

    .line 11
    move-object v1, v0

    .line 12
    move-object v2, p0

    .line 13
    move-object v3, p1

    .line 14
    move-object v4, p2

    .line 15
    invoke-direct/range {v1 .. v7}, Liwn;-><init>(Liwp;Ljava/util/List;Loft;Loei;I[B)V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Liwp;->c:Lokh;

    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    const/4 p2, 0x3

    .line 22
    invoke-static {p0, p1, p1, v0, p2}, Logl;->s(Lokh;Loeo;Loki;Lofx;I)Lolm;

    .line 23
    .line 24
    .line 25
    return-void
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
