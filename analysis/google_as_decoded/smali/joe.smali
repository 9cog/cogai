.class public final synthetic Ljoe;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Ljoh;

.field public final synthetic b:Lhuv;

.field public final synthetic c:Ljkr;


# direct methods
.method public synthetic constructor <init>(Ljoh;Lhuv;Ljkr;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ljoe;->a:Ljoh;

    .line 5
    .line 6
    iput-object p2, p0, Ljoe;->b:Lhuv;

    .line 7
    .line 8
    iput-object p3, p0, Ljoe;->c:Ljkr;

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
.method public final a(Ljava/lang/Object;)Lman;
    .locals 3

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    .line 3
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Ljoe;->a:Ljoh;

    .line 8
    .line 9
    iget-object v1, v0, Ljoh;->b:Landroid/content/Context;

    .line 10
    .line 11
    const v2, 0x7f130261

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, v2, p1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-static {p1}, Lkzi;->h(Ljava/lang/Object;)Lkzi;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iget-object v1, p0, Ljoe;->b:Lhuv;

    .line 23
    .line 24
    iput-object p1, v1, Lhuv;->a:Lkzi;

    .line 25
    .line 26
    const-string p1, ""

    .line 27
    .line 28
    invoke-static {p1}, Lkzi;->h(Ljava/lang/Object;)Lkzi;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iput-object p1, v1, Lhuv;->b:Lkzi;

    .line 33
    .line 34
    iget-object p0, p0, Ljoe;->c:Ljkr;

    .line 35
    .line 36
    iget-object p0, p0, Ljkr;->a:Lj$/util/Optional;

    .line 37
    .line 38
    const/4 p1, 0x0

    .line 39
    invoke-virtual {p0, p1}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    check-cast p0, Lhuq;

    .line 44
    .line 45
    invoke-static {p0}, Lkzi;->g(Ljava/lang/Object;)Lkzi;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    iput-object p0, v1, Lhuv;->c:Lkzi;

    .line 50
    .line 51
    iget-object p0, v0, Ljoh;->c:Lhwb;

    .line 52
    .line 53
    invoke-virtual {v1}, Lhuv;->a()Lhuw;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-interface {p0, p1}, Lhwb;->d(Lhuw;)Lman;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    return-object p0
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method
