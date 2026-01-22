.class final Lezg;
.super Lofb;
.source "PG"

# interfaces
.implements Lofx;


# instance fields
.field a:Ljava/lang/Object;

.field b:I

.field final synthetic c:Lezt;


# direct methods
.method public constructor <init>(Lezt;Loei;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lezg;->c:Lezt;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lofb;-><init>(ILoei;)V

    .line 5
    .line 6
    .line 7
    return-void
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
    check-cast p0, Lezg;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lezg;->b(Ljava/lang/Object;)Ljava/lang/Object;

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
    .locals 3

    .line 1
    sget-object v0, Loeq;->a:Loeq;

    .line 2
    .line 3
    iget v1, p0, Lezg;->b:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-eq v1, v2, :cond_0

    .line 9
    .line 10
    iget-object p0, p0, Lezg;->a:Ljava/lang/Object;

    .line 11
    .line 12
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lezg;->c:Lezt;

    .line 24
    .line 25
    iput v2, p0, Lezg;->b:I

    .line 26
    .line 27
    iget-object p1, p1, Lezt;->b:Lfck;

    .line 28
    .line 29
    invoke-interface {p1, p0}, Lfck;->a(Loei;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    if-eq p1, v0, :cond_2

    .line 34
    .line 35
    :goto_0
    iget-object p1, p0, Lezg;->c:Lezt;

    .line 36
    .line 37
    iget-object v1, p1, Lezt;->g:Ljava/util/List;

    .line 38
    .line 39
    iput-object v1, p0, Lezg;->a:Ljava/lang/Object;

    .line 40
    .line 41
    const/4 v2, 0x2

    .line 42
    iput v2, p0, Lezg;->b:I

    .line 43
    .line 44
    invoke-virtual {p1, p0}, Lezt;->q(Loei;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    if-eq p1, v0, :cond_2

    .line 49
    .line 50
    move-object p0, v1

    .line 51
    :goto_1
    check-cast p1, Ljava/util/Collection;

    .line 52
    .line 53
    invoke-interface {p0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 54
    .line 55
    .line 56
    sget-object p0, Locn;->a:Locn;

    .line 57
    .line 58
    return-object p0

    .line 59
    :cond_2
    return-object v0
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
    .locals 0

    .line 1
    new-instance p1, Lezg;

    .line 2
    .line 3
    iget-object p0, p0, Lezg;->c:Lezt;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lezg;-><init>(Lezt;Loei;)V

    .line 6
    .line 7
    .line 8
    return-object p1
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
