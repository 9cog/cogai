.class final Ldqh;
.super Lofb;
.source "PG"

# interfaces
.implements Lofx;


# instance fields
.field a:Ljava/lang/Object;

.field b:Ljava/lang/Object;

.field c:I

.field final synthetic d:Ldqm;

.field final synthetic e:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ldqm;Ljava/lang/String;Loei;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ldqh;->d:Ldqm;

    .line 2
    .line 3
    iput-object p2, p0, Ldqh;->e:Ljava/lang/String;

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
    check-cast p0, Ldqh;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Ldqh;->b(Ljava/lang/Object;)Ljava/lang/Object;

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
    .locals 4

    .line 1
    sget-object v0, Loeq;->a:Loeq;

    .line 2
    .line 3
    iget v1, p0, Ldqh;->c:I

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Ldqh;->b:Ljava/lang/Object;

    .line 8
    .line 9
    iget-object v2, p0, Ldqh;->a:Ljava/lang/Object;

    .line 10
    .line 11
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Ldqh;->d:Ldqm;

    .line 19
    .line 20
    sget-object v1, Ldqm;->a:Llph;

    .line 21
    .line 22
    iget-object v2, p0, Ldqh;->e:Ljava/lang/String;

    .line 23
    .line 24
    iget-object p1, p1, Ldqm;->e:Ljava/util/Set;

    .line 25
    .line 26
    check-cast p1, Llmi;

    .line 27
    .line 28
    invoke-virtual {p1}, Llmi;->br()Llnq;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    :cond_1
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_2

    .line 37
    .line 38
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    check-cast p1, Ldqf;

    .line 43
    .line 44
    iput-object v2, p0, Ldqh;->a:Ljava/lang/Object;

    .line 45
    .line 46
    iput-object v1, p0, Ldqh;->b:Ljava/lang/Object;

    .line 47
    .line 48
    const/4 v3, 0x1

    .line 49
    iput v3, p0, Ldqh;->c:I

    .line 50
    .line 51
    invoke-interface {p1}, Ldqf;->a()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    if-ne p1, v0, :cond_1

    .line 56
    .line 57
    return-object v0

    .line 58
    :cond_2
    sget-object p0, Locn;->a:Locn;

    .line 59
    .line 60
    return-object p0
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
    new-instance p1, Ldqh;

    .line 2
    .line 3
    iget-object v0, p0, Ldqh;->d:Ldqm;

    .line 4
    .line 5
    iget-object p0, p0, Ldqh;->e:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Ldqh;-><init>(Ldqm;Ljava/lang/String;Loei;)V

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
