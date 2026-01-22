.class public final Leuj;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Leuc;


# instance fields
.field public final a:Lagp;

.field public final b:Lafr;

.field public final c:Lafp;


# direct methods
.method public constructor <init>(Lagp;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Leuj;->a:Lagp;

    .line 5
    .line 6
    new-instance p1, Leud;

    .line 7
    .line 8
    invoke-direct {p1}, Leud;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Leuj;->b:Lafr;

    .line 12
    .line 13
    new-instance p1, Leue;

    .line 14
    .line 15
    invoke-direct {p1}, Leue;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Leuj;->c:Lafp;

    .line 19
    .line 20
    return-void
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final synthetic a(Loft;Loei;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Ldph;->i(Leuc;Loft;Loei;)Ljava/lang/Object;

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

.method public final b(Loei;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, Leug;

    .line 2
    .line 3
    invoke-direct {v0}, Leug;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Leuj;->a:Lagp;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-static {p0, v1, v1, v0, p1}, Lwl;->o(Lagp;ZZLoft;Loei;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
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

.method public final c(Ljava/util/List;ILoei;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, Leui;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, p2, v1}, Leui;-><init>(Leuj;Ljava/util/List;ILoei;)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Leuj;->a:Lagp;

    .line 8
    .line 9
    invoke-virtual {p0}, Lagp;->t()Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_2

    .line 14
    .line 15
    new-instance p1, Laim;

    .line 16
    .line 17
    invoke-direct {p1, p0, v0, v1}, Laim;-><init>(Lagp;Loft;Loei;)V

    .line 18
    .line 19
    .line 20
    new-instance p2, Lags;

    .line 21
    .line 22
    invoke-direct {p2, p1, v1}, Lags;-><init>(Loft;Loei;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {p3}, Loei;->e()Loeo;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    sget-object v0, Laha;->c:Lomn;

    .line 30
    .line 31
    invoke-interface {p1, v0}, Loeo;->get(Loem;)Loel;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Laha;

    .line 36
    .line 37
    if-eqz p1, :cond_0

    .line 38
    .line 39
    iget-object v1, p1, Laha;->a:Loek;

    .line 40
    .line 41
    :cond_0
    if-eqz v1, :cond_1

    .line 42
    .line 43
    invoke-static {v1, p2, p3}, Logo;->u(Loeo;Lofx;Loei;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    invoke-interface {p3}, Loei;->e()Loeo;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-static {p0, p1, p2, p3}, Lxm;->b(Lagp;Loeo;Lofx;Loei;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    goto :goto_0

    .line 57
    :cond_2
    invoke-virtual {p0}, Lagp;->m()Lokh;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    check-cast p1, Loqt;

    .line 62
    .line 63
    iget-object p1, p1, Loqt;->a:Loeo;

    .line 64
    .line 65
    new-instance p2, Laip;

    .line 66
    .line 67
    invoke-direct {p2, p0, v0, v1}, Laip;-><init>(Lagp;Loft;Loei;)V

    .line 68
    .line 69
    .line 70
    invoke-static {p1, p2, p3}, Logo;->u(Loeo;Lofx;Loei;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    :goto_0
    return-object p0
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
