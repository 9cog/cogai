.class public final Lihj;
.super Laql;
.source "PG"


# instance fields
.field private final a:Lchy;


# direct methods
.method public constructor <init>(Lchy;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Laql;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lihj;->a:Lchy;

    .line 5
    .line 6
    return-void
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


# virtual methods
.method public final a(Landroid/content/Context;Ljava/lang/String;Landroidx/work/WorkerParameters;)Laps;
    .locals 0

    .line 1
    invoke-static {p3}, Logl;->U(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lihj;->a:Lchy;

    .line 5
    .line 6
    iput-object p3, p0, Lchy;->a:Ljava/lang/Object;

    .line 7
    .line 8
    iget-object p1, p0, Lchy;->a:Ljava/lang/Object;

    .line 9
    .line 10
    const-class p3, Landroidx/work/WorkerParameters;

    .line 11
    .line 12
    invoke-static {p1, p3}, Logl;->T(Ljava/lang/Object;Ljava/lang/Class;)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lchy;->b:Ljava/lang/Object;

    .line 16
    .line 17
    new-instance p3, Lfhq;

    .line 18
    .line 19
    iget-object p0, p0, Lchy;->a:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p1, Lbkc;

    .line 22
    .line 23
    check-cast p0, Landroidx/work/WorkerParameters;

    .line 24
    .line 25
    invoke-direct {p3, p1, p0}, Lfhq;-><init>(Lbkc;Landroidx/work/WorkerParameters;)V

    .line 26
    .line 27
    .line 28
    iget-object p0, p3, Lfhq;->d:Ljava/lang/Object;

    .line 29
    .line 30
    const-string p1, "com.google.android.libraries.mdi.download.workmanager.workers.PeriodicWorker"

    .line 31
    .line 32
    invoke-static {p1, p0}, Llgy;->j(Ljava/lang/Object;Ljava/lang/Object;)Llgy;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-interface {p0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    check-cast p0, Lobt;

    .line 41
    .line 42
    if-nez p0, :cond_0

    .line 43
    .line 44
    const/4 p0, 0x0

    .line 45
    return-object p0

    .line 46
    :cond_0
    invoke-interface {p0}, Lobt;->a()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    check-cast p0, Laps;

    .line 51
    .line 52
    return-object p0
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
