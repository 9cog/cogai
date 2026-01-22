.class final Liwl;
.super Lofb;
.source "PG"

# interfaces
.implements Lofx;


# instance fields
.field a:Ljava/lang/Object;

.field b:I

.field final synthetic c:Liwp;

.field final synthetic d:Liwi;


# direct methods
.method public constructor <init>(Liwp;Liwi;Loei;)V
    .locals 0

    .line 1
    iput-object p1, p0, Liwl;->c:Liwp;

    .line 2
    .line 3
    iput-object p2, p0, Liwl;->d:Liwi;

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
    check-cast p0, Liwl;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Liwl;->b(Ljava/lang/Object;)Ljava/lang/Object;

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
    .locals 2

    .line 1
    sget-object v0, Loeq;->a:Loeq;

    .line 2
    .line 3
    iget v1, p0, Liwl;->b:I

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Liwl;->a:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Liwl;->c:Liwp;

    .line 17
    .line 18
    iput-object p1, p0, Liwl;->a:Ljava/lang/Object;

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    iput v1, p0, Liwl;->b:I

    .line 22
    .line 23
    iget-object v1, p1, Liwp;->b:Lokn;

    .line 24
    .line 25
    invoke-interface {v1, p0}, Lokn;->l(Loei;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    if-eq v1, v0, :cond_1

    .line 30
    .line 31
    move-object v0, p1

    .line 32
    move-object p1, v1

    .line 33
    :goto_0
    iget-object p0, p0, Liwl;->d:Liwi;

    .line 34
    .line 35
    check-cast p1, Liwa;

    .line 36
    .line 37
    sget-object v1, Liwp;->a:Llph;

    .line 38
    .line 39
    check-cast v0, Liwp;

    .line 40
    .line 41
    invoke-virtual {v0, p1, p0}, Liwp;->e(Liwa;Liwi;)V

    .line 42
    .line 43
    .line 44
    sget-object p0, Locn;->a:Locn;

    .line 45
    .line 46
    return-object p0

    .line 47
    :cond_1
    return-object v0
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

.method public final c(Ljava/lang/Object;Loei;)Loei;
    .locals 1

    .line 1
    new-instance p1, Liwl;

    .line 2
    .line 3
    iget-object v0, p0, Liwl;->c:Liwp;

    .line 4
    .line 5
    iget-object p0, p0, Liwl;->d:Liwi;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Liwl;-><init>(Liwp;Liwi;Loei;)V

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
