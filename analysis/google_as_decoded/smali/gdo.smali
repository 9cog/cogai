.class public final synthetic Lgdo;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field private final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lgdo;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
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
.method public final a(Ljava/lang/Object;)Lman;
    .locals 4

    .line 1
    iget p0, p0, Lgdo;->a:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p0, :cond_0

    .line 5
    .line 6
    check-cast p1, Ljava/util/concurrent/CancellationException;

    .line 7
    .line 8
    sget-object p0, Lgdt;->a:Llph;

    .line 9
    .line 10
    invoke-static {v0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0

    .line 15
    :cond_0
    check-cast p1, Ljava/util/concurrent/TimeoutException;

    .line 16
    .line 17
    sget-object p0, Lgdt;->a:Llph;

    .line 18
    .line 19
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p0, Llpe;

    .line 24
    .line 25
    const-string p1, "tryGetAllInputSources"

    .line 26
    .line 27
    const/16 v1, 0x271

    .line 28
    .line 29
    const-string v2, "com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl"

    .line 30
    .line 31
    const-string v3, "ScreenProcessorManagerImpl.java"

    .line 32
    .line 33
    invoke-interface {p0, v2, p1, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    check-cast p0, Llpe;

    .line 38
    .line 39
    const-string p1, "tryGetAllInputSources timed out."

    .line 40
    .line 41
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-static {v0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0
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
