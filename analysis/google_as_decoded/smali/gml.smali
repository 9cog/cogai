.class public final synthetic Lgml;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzb;


# instance fields
.field public final synthetic a:Lgmm;

.field public final synthetic b:Ljava/util/function/Consumer;


# direct methods
.method public synthetic constructor <init>(Lgmm;Ljava/util/function/Consumer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgml;->a:Lgmm;

    .line 5
    .line 6
    iput-object p2, p0, Lgml;->b:Ljava/util/function/Consumer;

    .line 7
    .line 8
    return-void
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
.method public final a()Lman;
    .locals 4

    .line 1
    new-instance v0, Lgmk;

    .line 2
    .line 3
    iget-object v1, p0, Lgml;->a:Lgmm;

    .line 4
    .line 5
    iget-object p0, p0, Lgml;->b:Ljava/util/function/Consumer;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0}, Lgmk;-><init>(Lgmm;Ljava/util/function/Consumer;)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lgmm;->a:Lj$/time/Duration;

    .line 11
    .line 12
    invoke-virtual {p0}, Lj$/time/Duration;->toMillis()J

    .line 13
    .line 14
    .line 15
    move-result-wide v2

    .line 16
    iget-object p0, v1, Lgmm;->c:Lmar;

    .line 17
    .line 18
    sget-object v1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 19
    .line 20
    invoke-interface {p0, v0, v2, v3, v1}, Lmar;->d(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Lmap;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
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
.end method
