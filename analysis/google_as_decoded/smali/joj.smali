.class public final synthetic Ljoj;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/function/Function;


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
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


# virtual methods
.method public final synthetic andThen(Ljava/util/function/Function;)Ljava/util/function/Function;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lj$/util/function/Function$-CC;->$default$andThen(Ljava/util/function/Function;Ljava/util/function/Function;)Ljava/util/function/Function;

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

.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    check-cast p1, Lmdc;

    .line 2
    .line 3
    invoke-static {p1}, Ljna;->c(Lmdc;)Lmdc;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget-object p1, p0, Lmdc;->d:Ljava/lang/String;

    .line 8
    .line 9
    iget v2, p0, Lmdc;->f:I

    .line 10
    .line 11
    invoke-static {p0}, Ljna;->b(Lmdc;)Llhz;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-static {p0}, Ljna;->a(Lmdc;)Llgy;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    iget v0, p0, Lmdc;->g:I

    .line 20
    .line 21
    int-to-long v0, v0

    .line 22
    iget-object v3, p0, Lmdc;->e:Ljava/lang/String;

    .line 23
    .line 24
    iget-object p0, p0, Lmdc;->h:Ljava/lang/String;

    .line 25
    .line 26
    new-instance v10, Ljkw;

    .line 27
    .line 28
    invoke-static {p1}, Ljava/util/Locale;->forLanguageTag(Ljava/lang/String;)Ljava/util/Locale;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    new-instance v6, Ljkv;

    .line 33
    .line 34
    invoke-direct {v6, v3, p0}, Ljkv;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-static {v6}, Lkzi;->h(Ljava/lang/Object;)Lkzi;

    .line 38
    .line 39
    .line 40
    move-result-object v8

    .line 41
    const-wide/16 v6, 0x3e8

    .line 42
    .line 43
    mul-long/2addr v6, v0

    .line 44
    sget-object v9, Lkyi;->a:Lkyi;

    .line 45
    .line 46
    const/4 v3, 0x2

    .line 47
    move-object v0, v10

    .line 48
    move-object v1, p1

    .line 49
    invoke-direct/range {v0 .. v9}, Ljkw;-><init>(Ljava/util/Locale;IILlhz;Llgy;JLkzi;Lkzi;)V

    .line 50
    .line 51
    .line 52
    return-object v10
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

.method public final synthetic compose(Ljava/util/function/Function;)Ljava/util/function/Function;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lj$/util/function/Function$-CC;->$default$compose(Ljava/util/function/Function;Ljava/util/function/Function;)Ljava/util/function/Function;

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
