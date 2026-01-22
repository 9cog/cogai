.class public final Leew;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llqs;


# instance fields
.field private final a:Ljava/util/Set;

.field private final b:Lhdy;


# direct methods
.method public constructor <init>(Ljava/util/Set;Lhdy;)V
    .locals 1

    .line 1
    const-string v0, "configReader"

    .line 2
    .line 3
    invoke-static {p2, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Leew;->a:Ljava/util/Set;

    .line 10
    .line 11
    iput-object p2, p0, Leew;->b:Lhdy;

    .line 12
    .line 13
    return-void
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
.method public final a(Ljava/lang/String;)Llpp;
    .locals 3

    .line 1
    const-string v0, "loggingClassName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Leew;->a:Ljava/util/Set;

    .line 7
    .line 8
    new-instance v1, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-static {v0}, Lobr;->aC(Ljava/lang/Iterable;)I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 15
    .line 16
    .line 17
    check-cast v0, Llmy;

    .line 18
    .line 19
    invoke-virtual {v0}, Llmy;->br()Llnq;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Llqs;

    .line 34
    .line 35
    invoke-interface {v2, p1}, Llqs;->a(Ljava/lang/String;)Llpp;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    sget-object v0, Llrd;->c:Llrb;

    .line 44
    .line 45
    invoke-virtual {v0, p1}, Llrb;->a(Ljava/lang/String;)Llpp;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iget-object p0, p0, Leew;->b:Lhdy;

    .line 50
    .line 51
    new-instance v2, Leev;

    .line 52
    .line 53
    invoke-direct {v2, v1, v0, p0, p1}, Leev;-><init>(Ljava/util/List;Llpp;Lhdy;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    return-object v2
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
