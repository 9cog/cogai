.class public Lcom/google/android/apps/miphone/aiai/screenshot/impl/ScreenshotInitializer;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lbnt;


# instance fields
.field private final a:Lehd;

.field private final b:Lhdy;


# direct methods
.method public constructor <init>(Lehd;Lhdy;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/apps/miphone/aiai/screenshot/impl/ScreenshotInitializer;->a:Lehd;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/google/android/apps/miphone/aiai/screenshot/impl/ScreenshotInitializer;->b:Lhdy;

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
.method public final k()V
    .locals 2

    .line 1
    sget-object v0, Lehc;->e:Lehc;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/android/apps/miphone/aiai/screenshot/impl/ScreenshotInitializer;->b:Lhdy;

    .line 4
    .line 5
    invoke-interface {v1}, Lhdy;->f()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Lgem;

    .line 10
    .line 11
    iget-boolean v1, v1, Lgem;->a:Z

    .line 12
    .line 13
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/screenshot/impl/ScreenshotInitializer;->a:Lehd;

    .line 14
    .line 15
    invoke-interface {p0, v0, v1}, Lehd;->a(Lehc;Z)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
