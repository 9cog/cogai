.class public final Lgwq;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lned;


# direct methods
.method public static b(Liwp;Lhdy;Lbqt;)Lecy;
    .locals 4

    .line 1
    sget-object v0, Lgwp;->a:Llph;

    .line 2
    .line 3
    invoke-static {p0, p2}, Leea;->g(Liwp;Lbqt;)Leea;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string p2, "https://www.gstatic.com/device_personalization_services/models/manifest_viewsemantics_%d.json"

    .line 8
    .line 9
    invoke-interface {p0, p2}, Lecy;->b(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    sget-object p2, Lgwp;->a:Llph;

    .line 13
    .line 14
    invoke-virtual {p2}, Llpf;->l()Lloq;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    const-string v0, "provideModelSynchronizer"

    .line 19
    .line 20
    const/16 v1, 0x33

    .line 21
    .line 22
    const-string v2, "com/google/android/apps/miphone/aiai/viewsemantics/config/impl/ViewSemanticsModelSynchronizerModule"

    .line 23
    .line 24
    const-string v3, "ViewSemanticsModelSynchronizerModule.java"

    .line 25
    .line 26
    invoke-interface {p2, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    check-cast p2, Llpe;

    .line 31
    .line 32
    invoke-interface {p1}, Lhdy;->f()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Lgvy;

    .line 37
    .line 38
    iget v0, v0, Lgvy;->b:I

    .line 39
    .line 40
    const-string v1, "VS modelVersion: %s"

    .line 41
    .line 42
    invoke-interface {p2, v1, v0}, Llpe;->t(Ljava/lang/String;I)V

    .line 43
    .line 44
    .line 45
    invoke-interface {p1}, Lhdy;->f()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    check-cast p2, Lgvy;

    .line 50
    .line 51
    iget p2, p2, Lgvy;->b:I

    .line 52
    .line 53
    invoke-interface {p0, p2}, Lecy;->c(I)V

    .line 54
    .line 55
    .line 56
    new-instance p2, Lgwo;

    .line 57
    .line 58
    invoke-direct {p2, p0}, Lgwo;-><init>(Lecy;)V

    .line 59
    .line 60
    .line 61
    invoke-interface {p1, p2}, Lhdy;->g(Lhel;)V

    .line 62
    .line 63
    .line 64
    return-object p0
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
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    throw p0
    .line 3
    .line 4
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
