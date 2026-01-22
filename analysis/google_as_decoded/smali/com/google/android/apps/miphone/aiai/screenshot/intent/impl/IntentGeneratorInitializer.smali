.class public Lcom/google/android/apps/miphone/aiai/screenshot/intent/impl/IntentGeneratorInitializer;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lbnt;


# instance fields
.field public final a:Lnco;

.field private final b:Lhdy;


# direct methods
.method public constructor <init>(Lnco;Lhdy;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/apps/miphone/aiai/screenshot/intent/impl/IntentGeneratorInitializer;->a:Lnco;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/google/android/apps/miphone/aiai/screenshot/intent/impl/IntentGeneratorInitializer;->b:Lhdy;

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
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/screenshot/intent/impl/IntentGeneratorInitializer;->b:Lhdy;

    .line 2
    .line 3
    invoke-interface {v0}, Lhdy;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lgem;

    .line 8
    .line 9
    iget-boolean v0, v0, Lgem;->a:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/screenshot/intent/impl/IntentGeneratorInitializer;->a:Lnco;

    .line 14
    .line 15
    invoke-interface {v0}, Lnco;->a()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lnvp;

    .line 20
    .line 21
    invoke-virtual {v0}, Lnvp;->f()V

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/screenshot/intent/impl/IntentGeneratorInitializer;->b:Lhdy;

    .line 25
    .line 26
    new-instance v1, Lgey;

    .line 27
    .line 28
    invoke-direct {v1, p0}, Lgey;-><init>(Lcom/google/android/apps/miphone/aiai/screenshot/intent/impl/IntentGeneratorInitializer;)V

    .line 29
    .line 30
    .line 31
    invoke-interface {v0, v1}, Lhdy;->g(Lhel;)V

    .line 32
    .line 33
    .line 34
    return-void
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
