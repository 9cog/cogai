.class public final synthetic Lgjh;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Loft;


# instance fields
.field public final synthetic a:Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgjh;->a:Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;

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
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    move-object v6, p1

    .line 2
    check-cast v6, Ljava/lang/Throwable;

    .line 3
    .line 4
    if-eqz v6, :cond_0

    .line 5
    .line 6
    sget-object p0, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;->a:Llph;

    .line 7
    .line 8
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v3, "refreshSuperpacks"

    .line 13
    .line 14
    const/16 v4, 0xc5

    .line 15
    .line 16
    const-string v1, "Failed to release language resources"

    .line 17
    .line 18
    const-string v2, "com/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator"

    .line 19
    .line 20
    const-string v5, "SpeechSuperpackDirGenerator.java"

    .line 21
    .line 22
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object p0, p0, Lgjh;->a:Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;

    .line 27
    .line 28
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Lman;

    .line 36
    .line 37
    const/4 v0, 0x1

    .line 38
    if-eqz p1, :cond_1

    .line 39
    .line 40
    invoke-interface {p1, v0}, Lman;->cancel(Z)Z

    .line 41
    .line 42
    .line 43
    :cond_1
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p1}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p0, p1, v0}, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;->e(Ljava/lang/String;Z)Lman;

    .line 52
    .line 53
    .line 54
    :goto_0
    sget-object p0, Locn;->a:Locn;

    .line 55
    .line 56
    return-object p0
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
