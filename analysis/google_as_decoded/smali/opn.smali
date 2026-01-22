.class final Lopn;
.super Lofb;
.source "PG"

# interfaces
.implements Lofx;


# instance fields
.field a:I

.field final synthetic b:Loob;

.field final synthetic c:Lopp;

.field private synthetic d:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Loob;Lopp;Loei;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lopn;->b:Loob;

    .line 2
    .line 3
    iput-object p2, p0, Lopn;->c:Lopp;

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
    check-cast p0, Lopn;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lopn;->b(Ljava/lang/Object;)Ljava/lang/Object;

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
    .locals 8

    .line 1
    sget-object v0, Loeq;->a:Loeq;

    .line 2
    .line 3
    iget v1, p0, Lopn;->a:I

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
    iget-object p1, p0, Lopn;->d:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p1, Lokh;

    .line 14
    .line 15
    iget-object v1, p0, Lopn;->b:Loob;

    .line 16
    .line 17
    iget-object v2, p0, Lopn;->c:Lopp;

    .line 18
    .line 19
    sget-object v3, Loki;->c:Loki;

    .line 20
    .line 21
    new-instance v4, Lopo;

    .line 22
    .line 23
    const/4 v5, 0x0

    .line 24
    invoke-direct {v4, v2, v5}, Lopo;-><init>(Lopp;Loei;)V

    .line 25
    .line 26
    .line 27
    iget v5, v2, Lopp;->b:I

    .line 28
    .line 29
    iget v6, v2, Lopp;->c:I

    .line 30
    .line 31
    iget-object v2, v2, Lopp;->a:Loeo;

    .line 32
    .line 33
    const/4 v7, 0x4

    .line 34
    invoke-static {v5, v6, v7}, Logo;->B(III)Lond;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    invoke-static {p1, v2}, Lokb;->b(Lokh;Loeo;)Loeo;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    new-instance v2, Lonn;

    .line 43
    .line 44
    invoke-direct {v2, p1, v5}, Lonn;-><init>(Loeo;Lond;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v3, v4, v2, v2}, Loki;->a(Lofx;Ljava/lang/Object;Loei;)V

    .line 48
    .line 49
    .line 50
    const/4 p1, 0x1

    .line 51
    iput p1, p0, Lopn;->a:I

    .line 52
    .line 53
    invoke-static {v1, v2, p1, p0}, Logo;->x(Loob;Lonp;ZLoei;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    sget-object p1, Loeq;->a:Loeq;

    .line 58
    .line 59
    if-eq p0, p1, :cond_1

    .line 60
    .line 61
    sget-object p0, Locn;->a:Locn;

    .line 62
    .line 63
    :cond_1
    if-ne p0, v0, :cond_2

    .line 64
    .line 65
    return-object v0

    .line 66
    :cond_2
    :goto_0
    sget-object p0, Locn;->a:Locn;

    .line 67
    .line 68
    return-object p0
    .line 69
.end method

.method public final c(Ljava/lang/Object;Loei;)Loei;
    .locals 2

    .line 1
    new-instance v0, Lopn;

    .line 2
    .line 3
    iget-object v1, p0, Lopn;->b:Loob;

    .line 4
    .line 5
    iget-object p0, p0, Lopn;->c:Lopp;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Lopn;-><init>(Loob;Lopp;Loei;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lopn;->d:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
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
