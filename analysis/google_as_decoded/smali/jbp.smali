.class public final Ljbp;
.super Lofb;
.source "PG"

# interfaces
.implements Lofx;


# instance fields
.field a:I

.field final synthetic b:Ljbq;

.field final synthetic c:Ljbo;


# direct methods
.method public constructor <init>(Ljbq;Ljbo;Loei;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ljbp;->b:Ljbq;

    .line 2
    .line 3
    iput-object p2, p0, Ljbp;->c:Ljbo;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lofb;-><init>(ILoei;)V

    .line 7
    .line 8
    .line 9
    return-void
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


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lokh;

    .line 2
    .line 3
    check-cast p2, Loei;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Loev;->c(Ljava/lang/Object;Loei;)Loei;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object p1, Locn;->a:Locn;

    .line 10
    .line 11
    check-cast p0, Ljbp;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Ljbp;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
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

.method public final b(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Loeq;->a:Loeq;

    .line 2
    .line 3
    iget v1, p0, Ljbp;->a:I

    .line 4
    .line 5
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object p1, p0, Ljbp;->b:Ljbq;

    .line 12
    .line 13
    iget-object v1, p0, Ljbp;->c:Ljbo;

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    iput v2, p0, Ljbp;->a:I

    .line 17
    .line 18
    new-instance v2, Ljbn;

    .line 19
    .line 20
    iget-object v3, v1, Ljbo;->c:Ljava/lang/String;

    .line 21
    .line 22
    const-string v4, "getPackageName(...)"

    .line 23
    .line 24
    invoke-static {v3, v4}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    check-cast p1, Ljco;

    .line 28
    .line 29
    iget-object v4, p1, Ljco;->a:Ljfy;

    .line 30
    .line 31
    invoke-interface {v4}, Ljfy;->a()Lj$/time/Instant;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    invoke-static {v3, v4}, Lhjl;->t(Ljava/lang/String;Lj$/time/Instant;)Ljbm;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-direct {v2, v3, v1}, Ljbn;-><init>(Ljbm;Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-static {v2}, Lobr;->N(Ljava/lang/Object;)Ljava/util/List;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    iget-object p1, p1, Ljco;->b:Lico;

    .line 47
    .line 48
    invoke-virtual {p1, v1, p0}, Lico;->i(Ljava/util/List;Loei;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    sget-object p1, Loeq;->a:Loeq;

    .line 53
    .line 54
    if-eq p0, p1, :cond_1

    .line 55
    .line 56
    sget-object p0, Locn;->a:Locn;

    .line 57
    .line 58
    :cond_1
    if-ne p0, v0, :cond_2

    .line 59
    .line 60
    return-object v0

    .line 61
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 62
    return-object p0
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method public final c(Ljava/lang/Object;Loei;)Loei;
    .locals 1

    .line 1
    new-instance p1, Ljbp;

    .line 2
    .line 3
    iget-object v0, p0, Ljbp;->b:Ljbq;

    .line 4
    .line 5
    iget-object p0, p0, Ljbp;->c:Ljbo;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Ljbp;-><init>(Ljbq;Ljbo;Loei;)V

    .line 8
    .line 9
    .line 10
    return-object p1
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
